// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

public interface PropertyAccess
{
    int getInt(final Object key, final int programPoint);
    
    int getInt(final double key, final int programPoint);
    
    int getInt(final int key, final int programPoint);
    
    double getDouble(final Object key, final int programPoint);
    
    double getDouble(final double key, final int programPoint);
    
    double getDouble(final int key, final int programPoint);
    
    Object get(final Object key);
    
    Object get(final double key);
    
    Object get(final int key);
    
    void set(final Object key, final int value, final int flags);
    
    void set(final Object key, final double value, final int flags);
    
    void set(final Object key, final Object value, final int flags);
    
    void set(final double key, final int value, final int flags);
    
    void set(final double key, final double value, final int flags);
    
    void set(final double key, final Object value, final int flags);
    
    void set(final int key, final int value, final int flags);
    
    void set(final int key, final double value, final int flags);
    
    void set(final int key, final Object value, final int flags);
    
    boolean has(final Object key);
    
    boolean has(final int key);
    
    boolean has(final double key);
    
    boolean hasOwnProperty(final Object key);
    
    boolean hasOwnProperty(final int key);
    
    boolean hasOwnProperty(final double key);
    
    boolean delete(final int key, final boolean strict);
    
    boolean delete(final double key, final boolean strict);
    
    boolean delete(final Object key, final boolean strict);
}
