// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.jvmti;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Collections;
import java.util.Map;
import java.lang.reflect.Method;

public final class Frame
{
    private Method method;
    private final LocalVariable[] locals;
    
    public Frame(final Method method, final LocalVariable[] locals) {
        this.method = method;
        this.locals = locals;
    }
    
    public Method getMethod() {
        return this.method;
    }
    
    public Map<String, Object> getLocals() {
        if (this.locals == null || this.locals.length == 0) {
            return Collections.emptyMap();
        }
        final Map<String, Object> localsMap = new HashMap<String, Object>();
        for (final LocalVariable localVariable : this.locals) {
            if (localVariable != null) {
                localsMap.put(localVariable.getName(), localVariable.getValue());
            }
        }
        return localsMap;
    }
    
    @Override
    public String toString() {
        return "Frame{, locals=" + Arrays.toString(this.locals) + '}';
    }
    
    public static final class LocalVariable
    {
        final String name;
        final Object value;
        
        public LocalVariable(final String name, final Object value) {
            this.name = name;
            this.value = value;
        }
        
        public String getName() {
            return this.name;
        }
        
        public Object getValue() {
            return this.value;
        }
        
        @Override
        public String toString() {
            return "LocalVariable{name='" + this.name + '\'' + ", value=" + this.value + '}';
        }
    }
}
