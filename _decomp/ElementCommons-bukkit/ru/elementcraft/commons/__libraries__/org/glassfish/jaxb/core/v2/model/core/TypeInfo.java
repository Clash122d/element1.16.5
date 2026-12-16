// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;

public interface TypeInfo<T, C> extends Locatable
{
    T getType();
    
    boolean canBeReferencedByIDREF();
}
