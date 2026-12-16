// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableSupplier;

public abstract class AbstractSupplier<T, B extends AbstractSupplier<T, B, E>, E extends Throwable> implements FailableSupplier<T, E>
{
    protected B asThis() {
        return (B)this;
    }
}
