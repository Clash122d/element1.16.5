// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

public interface PropertyDescriptor
{
    public static final int GENERIC = 0;
    public static final int DATA = 1;
    public static final int ACCESSOR = 2;
    public static final String CONFIGURABLE = "configurable";
    public static final String ENUMERABLE = "enumerable";
    public static final String WRITABLE = "writable";
    public static final String VALUE = "value";
    public static final String GET = "get";
    public static final String SET = "set";
    
    boolean isConfigurable();
    
    boolean isEnumerable();
    
    boolean isWritable();
    
    Object getValue();
    
    ScriptFunction getGetter();
    
    ScriptFunction getSetter();
    
    void setConfigurable(final boolean flag);
    
    void setEnumerable(final boolean flag);
    
    void setWritable(final boolean flag);
    
    void setValue(final Object value);
    
    void setGetter(final Object getter);
    
    void setSetter(final Object setter);
    
    PropertyDescriptor fillFrom(final ScriptObject obj);
    
    int type();
    
    boolean has(final Object key);
    
    boolean hasAndEquals(final PropertyDescriptor otherDesc);
}
