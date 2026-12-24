package dev.morphe.bytecode.builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LabelTest {

  @Test
  void createsUnmarkedLabel() {
    Label label = new Label();
    assertFalse(label.isMarked());
    assertNull(label.position());
  }

  @Test
  void marksLabelAtPosition() {
    Label label = new Label();
    label.mark(10);
    assertTrue(label.isMarked());
    assertEquals(10, label.position());
  }

  @Test
  void marksLabelAtZero() {
    Label label = new Label();
    label.mark(0);
    assertTrue(label.isMarked());
    assertEquals(0, label.position());
  }

  @Test
  void updatesMarkedPosition() {
    Label label = new Label();
    label.mark(10);
    label.mark(20);
    assertTrue(label.isMarked());
    assertEquals(20, label.position());
  }
}