// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public interface IdentifierSourceSimple extends IdentifierSource
{
    SingularAttributeSource getIdentifierAttributeSource();
    
    String getUnsavedValue();
}
