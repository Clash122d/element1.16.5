// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

public interface AttributeContainer
{
    void addProperty(final Property p0);
    
    boolean contains(final Property p0);
    
    Table getTable();
}
