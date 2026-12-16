// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate;

import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.ClassKey;
import java.util.List;
import java.io.Serializable;

public abstract class AnnotationOverrides implements Serializable
{
    public List<Class<?>> mixInsFor(final Class<?> beanClass) {
        return this.mixInsFor(new ClassKey(beanClass));
    }
    
    public abstract List<Class<?>> mixInsFor(final ClassKey p0);
    
    public static StdBuilder builder() {
        return new StdBuilder();
    }
    
    public static class StdBuilder
    {
        protected final HashMap<ClassKey, List<Class<?>>> _targetsToOverrides;
        
        public StdBuilder() {
            this._targetsToOverrides = new HashMap<ClassKey, List<Class<?>>>();
        }
        
        public StdBuilder add(final Class<?> target, final Class<?> mixin) {
            return this.add(new ClassKey(target), mixin);
        }
        
        public StdBuilder add(final ClassKey target, final Class<?> mixin) {
            List<Class<?>> mixins = this._targetsToOverrides.get(target);
            if (mixins == null) {
                mixins = new ArrayList<Class<?>>();
                this._targetsToOverrides.put(target, mixins);
            }
            mixins.add(mixin);
            return this;
        }
        
        public AnnotationOverrides build() {
            return new StdImpl(this._targetsToOverrides);
        }
    }
    
    public static class StdImpl extends AnnotationOverrides
    {
        protected final HashMap<ClassKey, List<Class<?>>> _targetsToOverrides;
        
        public StdImpl(final HashMap<ClassKey, List<Class<?>>> overrides) {
            this._targetsToOverrides = new HashMap<ClassKey, List<Class<?>>>(overrides);
        }
        
        @Override
        public List<Class<?>> mixInsFor(final ClassKey target) {
            return this._targetsToOverrides.get(target);
        }
    }
}
