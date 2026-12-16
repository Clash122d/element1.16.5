// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

public interface PropertyAccess
{
    PropertyAccessStrategy getPropertyAccessStrategy();
    
    Getter getGetter();
    
    Setter getSetter();
}
