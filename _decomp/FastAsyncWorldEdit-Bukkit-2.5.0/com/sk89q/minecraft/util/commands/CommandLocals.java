// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.minecraft.util.commands;

import java.util.HashMap;
import java.util.Map;

public class CommandLocals
{
    private final Map<Object, Object> locals;
    
    public CommandLocals() {
        this.locals = new HashMap<Object, Object>();
    }
    
    public boolean containsKey(final Object key) {
        return this.locals.containsKey(key);
    }
    
    public boolean containsValue(final Object value) {
        return this.locals.containsValue(value);
    }
    
    public Object get(final Object key) {
        return this.locals.get(key);
    }
    
    public <T> T get(final Class<T> key) {
        return (T)this.locals.get(key);
    }
    
    public Object put(final Object key, final Object value) {
        return this.locals.put(key, value);
    }
}
