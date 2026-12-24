package dev.morphe.runtime.value.callable;

import dev.morphe.runtime.value.IValue;

/**
 * Represents a callable runtime value in Morphe.
 *
 * <p>
 * Callable values are runtime values that can participate in function
 * invocation. They extend {@link IValue} so they can be represented,
 * stored, and manipulated through the general runtime value abstraction.
 * </p>
 *
 * <p>
 * This interface acts as a marker for the callable category of runtime
 * values. Concrete callable implementations define the information required
 * by the virtual machine to resolve and invoke the represented callable.
 * </p>
 */
public interface ICallableValue extends IValue { }