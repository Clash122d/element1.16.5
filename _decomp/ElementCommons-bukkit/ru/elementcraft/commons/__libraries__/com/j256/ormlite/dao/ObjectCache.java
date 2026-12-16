// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

public interface ObjectCache
{
     <T> void registerClass(final Class<T> p0);
    
     <T, ID> T get(final Class<T> p0, final ID p1);
    
     <T, ID> void put(final Class<T> p0, final ID p1, final T p2);
    
     <T, ID> void remove(final Class<T> p0, final ID p1);
    
     <T, ID> T updateId(final Class<T> p0, final ID p1, final ID p2);
    
     <T> void clear(final Class<T> p0);
    
    void clearAll();
    
     <T> int size(final Class<T> p0);
    
    int sizeAll();
}
