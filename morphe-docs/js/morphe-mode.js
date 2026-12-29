CodeMirror.defineSimpleMode("morphe", {
  start: [
    // Comentarios de línea
    { regex: /\/\/.*/, token: "comment" },

    // Strings (con escapes)
    { regex: /"(?:[^\\"]|\\.)*"?/, token: "string" },

    // Acceso a propiedad: .foo (antes de keywords/punctuation)
    { regex: /\./, token: "punctuation", next: "property" },

    // Keywords y literales booleanos/nulos
    {
      regex:
        /\b(?:trait|type|func|match|new|if|else|while|do|for|attempt|onError|return|true|false|null|is)\b/,
      token: "keyword",
    },

    // Floats y enteros
    { regex: /\b\d+\.\d+(?:[eE][+-]?\d+)?\b/, token: "number-float" },
    { regex: /\b\d+(?:[eE][+-]?\d+)?\b/, token: "number" },

    // Operadores compuestos primero
    {
      regex: /=>|==|!=|<=|>=|\+=|-=|\*=|\/=|%=|\+\+|--|\.\.|~=/,
      token: "operator",
    },

    // Llamadas a función: nombre(
    { regex: /[a-z_][\w]*(?=\s*\()/, token: "def" },

    // Tipos / identificadores en PascalCase
    { regex: /\b[A-Z][\w]*\b/, token: "type" },

    // Variables
    { regex: /\b[a-z_$][\w$]*\b/, token: "variable" },

    // Operadores simples y puntuación
    { regex: /[+\-*/%=<>!|]/, token: "operator" },
    { regex: /[{}()[\];:,.#]/, token: "punctuation" },
  ],

  property: [
    { regex: /[a-zA-Z_][\w]*/, token: "property", next: "start" },
    { regex: /.*/, token: "punctuation", next: "start" },
  ],

  meta: {
    lineComment: "//",
    electricInput: /^\s*[{}]$/,
  },
});