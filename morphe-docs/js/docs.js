function highlightNumbersInPre(pre) {
  const walker = document.createTreeWalker(pre, NodeFilter.SHOW_TEXT);
  const textNodes = [];
  let current;

  while ((current = walker.nextNode())) {
    if (current.parentElement?.closest("span, a")) continue;
    if (/\b\d+(?:\.\d+)?\b/.test(current.nodeValue)) {
      textNodes.push(current);
    }
  }

  textNodes.forEach((node) => {
    const frag = document.createDocumentFragment();
    const parts = node.nodeValue.split(/(\b\d+\.\d+\b|\b\d+\b)/g);

    parts.forEach((part) => {
      if (/^\d+\.\d+$/.test(part)) {
        const span = document.createElement("span");
        span.className = "tok-float";
        span.textContent = part;
        frag.appendChild(span);
      } else if (/^\d+$/.test(part)) {
        const span = document.createElement("span");
        span.className = "tok-num";
        span.textContent = part;
        frag.appendChild(span);
      } else if (part) {
        frag.appendChild(document.createTextNode(part));
      }
    });

    node.replaceWith(frag);
  });
}

function renderDocs() {
  const toc = document.querySelector(".docs-toc");
  const content = document.querySelector(".docs-content");
  if (!toc || !content || typeof DOCS_SECTIONS === "undefined") return;

  const tocTitle = document.createElement("span");
  tocTitle.className = "docs-toc-title";
  tocTitle.textContent = "On this page";
  toc.appendChild(tocTitle);

  const fragmentSections = document.createDocumentFragment();
  const fragmentLinks = document.createDocumentFragment();

  DOCS_SECTIONS.forEach((section) => {
    const link = document.createElement("a");
    link.href = `#${section.id}`;
    link.dataset.sectionId = section.id;
    link.textContent = section.title;
    fragmentLinks.appendChild(link);

    const sectionEl = document.createElement("section");
    sectionEl.id = section.id;

    const h2 = document.createElement("h2");
    h2.textContent = section.title;
    sectionEl.appendChild(h2);

    if (section.intro) {
      const introEl = document.createElement("p");
      introEl.innerHTML = section.intro;
      sectionEl.appendChild(introEl);
    }

    const panel = document.createElement("div");
    panel.className = "panel";

    const header = document.createElement("div");
    header.className = "panel-header";
    header.innerHTML = `<span class="filename">${section.file}</span>`;
    panel.appendChild(header);

    const body = document.createElement("div");
    body.className = "panel-body";

    section.snippets.forEach((snippet) => {
      const snippetEl = document.createElement("div");
      snippetEl.className = "snippet";

      if (snippet.label) {
        const labelEl = document.createElement("span");
        labelEl.className = "snippet-label";
        labelEl.textContent = snippet.label;
        snippetEl.appendChild(labelEl);
      }

      if (snippet.code) {
        const pre = document.createElement("pre");
        pre.className = "code-block";
        pre.innerHTML = snippet.code;
        highlightNumbersInPre(pre);
        snippetEl.appendChild(pre);
      }

      if (snippet.note) {
        const noteEl = document.createElement("p");
        noteEl.className = "snippet-note";
        noteEl.innerHTML = snippet.note;
        snippetEl.appendChild(noteEl);
      }

      body.appendChild(snippetEl);
    });

    panel.appendChild(body);
    sectionEl.appendChild(panel);
    fragmentSections.appendChild(sectionEl);
  });

  toc.appendChild(fragmentLinks);
  content.appendChild(fragmentSections);
}

function setupDocsFilter() {
  const input = document.getElementById("docs-filter");
  const content = document.querySelector(".docs-content");
  if (!input || !content) return;

  const sections = [...content.querySelectorAll("section[id]")];
  const links = [...document.querySelectorAll(".docs-toc a[data-section-id]")];

  input.addEventListener("input", () => {
    const q = input.value.trim().toLowerCase();

    sections.forEach((sec) => {
      const matches = !q || sec.textContent.toLowerCase().includes(q);
      sec.hidden = !matches;
      const link = links.find((a) => a.dataset.sectionId === sec.id);
      if (link) link.hidden = !matches;
    });
  });
}

function setTocOffset() {
  const header = document.getElementById("site-header");
  const toc = document.querySelector(".docs-toc");
  const bar = document.getElementById("docs-active-bar");
  const height = header?.getBoundingClientRect().height || document.querySelector("nav")?.offsetHeight || 64;

  document.documentElement.style.setProperty("--header-height", `${Math.ceil(height)}px`);

  if (window.innerWidth <= 860) {
    if (toc) toc.style.top = "";
    if (bar) bar.style.top = `${Math.ceil(height)}px`;
    return;
  }

  if (toc) toc.style.top = `${Math.ceil(height + 24)}px`;
}

function setupScrollSpy() {
  const links = [...document.querySelectorAll(".docs-toc a[data-section-id]")];
  const sections = [...document.querySelectorAll(".docs-content section[id]")];
  if (!links.length || !sections.length) return;

  const linkMap = new Map(links.map((a) => [a.dataset.sectionId, a]));
  const barNum = document.getElementById("docs-active-num");
  const barLabel = document.getElementById("docs-active-label");
  const barPill = document.getElementById("docs-toc-toggle");
  let activeId = null;

  const observer = new IntersectionObserver(
    (entries) => {
      const visible = entries
        .filter((e) => e.isIntersecting)
        .sort((a, b) => a.boundingClientRect.top - b.boundingClientRect.top);

      const entry = visible[0];
      if (!entry) return;

      const secId = entry.target.id;
      const link = linkMap.get(secId);
      if (!link) return;

      links.forEach((l) => l.classList.remove("is-active"));
      link.classList.add("is-active");

      const currentLabel = document.querySelector(".docs-toc-current");
      if (currentLabel) currentLabel.textContent = link.textContent;

      if (secId !== activeId) {
        activeId = secId;
        const secIndex = sections.indexOf(entry.target);
        if (barNum) barNum.textContent = String(secIndex + 1).padStart(2, "0");
        if (barLabel) barLabel.textContent = link.textContent;

        if (barPill) {
          barPill.classList.remove("is-snapping");
          void barPill.offsetWidth;
          barPill.classList.add("is-snapping");
          setTimeout(() => barPill.classList.remove("is-snapping"), 160);
        }
      }

      const toc = link.parentElement;
      if (toc && toc.scrollWidth > toc.clientWidth) {
        toc.scrollTo({
          left: link.offsetLeft - toc.clientWidth / 2 + link.clientWidth / 2,
          behavior: "smooth",
        });
      }
    },
    { rootMargin: "-18% 0px -65% 0px", threshold: 0 },
  );

  sections.forEach((section) => observer.observe(section));
}

function setupMobileToc() {
  const toc = document.querySelector(".docs-toc");
  if (!toc) return;

  const barToggle = document.getElementById("docs-toc-toggle");
  const currentLabel = document.getElementById("docs-active-label");

  const setOpen = (open) => {
    toc.classList.toggle("is-open", open);
    if (barToggle) barToggle.setAttribute("aria-expanded", String(open));
  };

  if (barToggle) {
    barToggle.addEventListener("click", () => {
      const next = !toc.classList.contains("is-open");
      setOpen(next);
    });
  }

  toc.addEventListener("click", (e) => {
    const link = e.target.closest("a[href^='#']");
    if (!link) return;
    if (currentLabel) currentLabel.textContent = link.textContent;
    if (window.innerWidth <= 860) {
      setOpen(false);
    }
  });
}

function syncHeaderOffsets() {
  const header = document.getElementById("site-header");
  const toc = document.querySelector(".docs-toc");
  if (!header) return;
  const h = header.getBoundingClientRect().height;
  if (toc) toc.style.setProperty("--toc-top", `${Math.ceil(h + 10)}px`);
  document.documentElement.style.setProperty("--doc-scroll-margin", `${Math.ceil(h + 24)}px`);
}

window.addEventListener("DOMContentLoaded", () => {
  renderDocs();
  setupMobileToc();
  setupDocsFilter();
  setupScrollSpy();
  setTocOffset();
  syncHeaderOffsets();
  requestAnimationFrame(() => {
    setTocOffset();
    syncHeaderOffsets();
  });
});

window.addEventListener("resize", () => {
  setTocOffset();
  syncHeaderOffsets();
});