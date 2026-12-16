// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate;

import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util.ClassKey;
import java.util.HashMap;
import java.lang.annotation.Annotation;
import java.io.Serializable;

public abstract class AnnotationConfiguration implements Serializable
{
    public abstract AnnotationInclusion getInclusionForClass(final Class<? extends Annotation> p0);
    
    public abstract AnnotationInclusion getInclusionForConstructor(final Class<? extends Annotation> p0);
    
    public abstract AnnotationInclusion getInclusionForField(final Class<? extends Annotation> p0);
    
    public abstract AnnotationInclusion getInclusionForMethod(final Class<? extends Annotation> p0);
    
    public abstract AnnotationInclusion getInclusionForParameter(final Class<? extends Annotation> p0);
    
    public static class StdConfiguration extends AnnotationConfiguration implements Serializable
    {
        protected final AnnotationInclusion _defaultInclusion;
        protected final HashMap<ClassKey, AnnotationInclusion> _inclusions;
        
        public StdConfiguration(final AnnotationInclusion defaultBehavior) {
            this._inclusions = new HashMap<ClassKey, AnnotationInclusion>();
            this._defaultInclusion = defaultBehavior;
        }
        
        @Override
        public AnnotationInclusion getInclusionForClass(final Class<? extends Annotation> annotationType) {
            return this._inclusionFor(annotationType);
        }
        
        @Override
        public AnnotationInclusion getInclusionForConstructor(final Class<? extends Annotation> annotationType) {
            return this._inclusionFor(annotationType);
        }
        
        @Override
        public AnnotationInclusion getInclusionForField(final Class<? extends Annotation> annotationType) {
            return this.getInclusionForClass(annotationType);
        }
        
        @Override
        public AnnotationInclusion getInclusionForMethod(final Class<? extends Annotation> annotationType) {
            return this.getInclusionForClass(annotationType);
        }
        
        @Override
        public AnnotationInclusion getInclusionForParameter(final Class<? extends Annotation> annotationType) {
            return this.getInclusionForClass(annotationType);
        }
        
        public void setInclusion(final Class<? extends Annotation> annotationType, final AnnotationInclusion incl) {
            this._inclusions.put(new ClassKey(annotationType), incl);
        }
        
        protected AnnotationInclusion _inclusionFor(final Class<? extends Annotation> annotationType) {
            final ClassKey key = new ClassKey(annotationType);
            final AnnotationInclusion beh = this._inclusions.get(key);
            return (beh == null) ? this._defaultInclusion : beh;
        }
    }
}
