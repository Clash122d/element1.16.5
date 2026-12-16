// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.CollectionTracker;

public final class NoopCollectionTracker implements CollectionTracker
{
    public static final CollectionTracker INSTANCE;
    
    @Override
    public void add(final String name, final int size) {
    }
    
    @Override
    public int getSize(final String name) {
        return -1;
    }
    
    static {
        INSTANCE = new NoopCollectionTracker();
    }
}
