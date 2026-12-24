package dev.morphe.runtime.value.composite;

import dev.morphe.runtime.type.composite.CompositeType;
import dev.morphe.runtime.value.IValue;

/**
 * Represents a composite runtime value.
 *
 * <p>Composite values are composed of multiple named fields and are
 * associated with a {@link CompositeType}
 * that defines their structure and expected field types.</p>
 */
public interface ICompositeValue extends IValue { }
