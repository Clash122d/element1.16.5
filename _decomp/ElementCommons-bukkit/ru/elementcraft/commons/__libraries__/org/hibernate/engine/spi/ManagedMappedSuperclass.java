// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

public interface ManagedMappedSuperclass extends Managed
{
    default ManagedMappedSuperclass asManagedMappedSuperclass() {
        return this;
    }
}
