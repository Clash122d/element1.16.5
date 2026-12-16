// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api;

public abstract class RawAccessor<B, V>
{
    protected RawAccessor() {
    }
    
    public abstract V get(final B p0) throws AccessorException;
    
    public abstract void set(final B p0, final V p1) throws AccessorException;
}
