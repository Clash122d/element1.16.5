// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.repository;

import java.util.List;

public interface IJsonRepository<T>
{
    boolean save(final String p0, final T p1);
    
    boolean containsKey(final String p0);
    
    boolean delete(final String p0);
    
    T get(final String p0);
    
    List<String> getAllNames();
    
    List<T> getAll();
}
