// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core;

public interface EnumLeafInfo<T, C> extends LeafInfo<T, C>
{
    C getClazz();
    
    NonElement<T, C> getBaseType();
    
    Iterable<? extends EnumConstant<?, ?>> getConstants();
}
