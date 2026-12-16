// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.walking.spi;

public interface AttributeSource
{
    default int getPropertyIndex(final String propertyName) {
        throw new UnsupportedOperationException();
    }
}
