// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker;

public interface DirtyTracker
{
    void add(final String p0);
    
    boolean contains(final String p0);
    
    void clear();
    
    boolean isEmpty();
    
    String[] get();
    
    void suspend(final boolean p0);
}
