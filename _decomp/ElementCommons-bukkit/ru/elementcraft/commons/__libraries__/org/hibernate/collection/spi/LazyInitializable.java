// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface LazyInitializable
{
    boolean wasInitialized();
    
    void forceInitialization();
}
