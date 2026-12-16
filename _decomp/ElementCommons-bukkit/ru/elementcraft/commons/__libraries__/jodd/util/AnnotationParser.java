// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.lang.reflect.AnnotatedElement;
import java.lang.annotation.Annotation;

public class AnnotationParser
{
    protected final Annotation defaultAnnotation;
    protected final Class<? extends Annotation> annotationClass;
    
    public Class<? extends Annotation> getAnnotationType() {
        return this.annotationClass;
    }
    
    public AnnotationParser(final Class<? extends Annotation> annotationClass) {
        this(annotationClass, annotationClass);
    }
    
    public AnnotationParser(Class<? extends Annotation> annotationClass, final Class<? extends Annotation> defaultAnnotationClass) {
        if (annotationClass == null) {
            final Class[] genericSupertypes = ClassUtil.getGenericSupertypes(this.getClass());
            if (genericSupertypes != null) {
                annotationClass = genericSupertypes[0];
            }
            if (annotationClass == null || annotationClass == Annotation.class) {
                throw new IllegalArgumentException("Missing annotation from generics supertype");
            }
        }
        this.annotationClass = annotationClass;
        if (defaultAnnotationClass != null && defaultAnnotationClass != annotationClass) {
            Annotation defaultAnnotation = annotationClass.getAnnotation(defaultAnnotationClass);
            if (defaultAnnotation == null) {
                try {
                    defaultAnnotation = (Annotation)defaultAnnotationClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                }
                catch (final Exception ex) {}
            }
            this.defaultAnnotation = defaultAnnotation;
        }
        else {
            this.defaultAnnotation = null;
        }
    }
    
    public boolean hasAnnotationOn(final AnnotatedElement annotatedElement) {
        return annotatedElement.isAnnotationPresent(this.annotationClass);
    }
    
    public Reader of(final AnnotatedElement annotatedElement) {
        return new Reader(annotatedElement);
    }
    
    public class Reader
    {
        private final AnnotatedElement annotatedElement;
        
        private Reader(final AnnotatedElement annotatedElement) {
            this.annotatedElement = annotatedElement;
        }
        
        public Class<? extends Annotation> annotationType() {
            return AnnotationParser.this.annotationClass;
        }
        
        protected String readStringElement(final String name) {
            final Annotation annotation = this.annotatedElement.getAnnotation(AnnotationParser.this.annotationClass);
            Object annotationValue = ClassUtil.readAnnotationValue(annotation, name);
            if (annotationValue == null) {
                if (AnnotationParser.this.defaultAnnotation == null) {
                    return null;
                }
                annotationValue = ClassUtil.readAnnotationValue(AnnotationParser.this.defaultAnnotation, name);
                if (annotationValue == null) {
                    return null;
                }
            }
            final String value = StringUtil.toSafeString(annotationValue);
            return value.trim();
        }
        
        public Object readElement(final String name) {
            final Annotation annotation = this.annotatedElement.getAnnotation(AnnotationParser.this.annotationClass);
            Object annotationValue = ClassUtil.readAnnotationValue(annotation, name);
            if (annotationValue == null && AnnotationParser.this.defaultAnnotation != null) {
                annotationValue = ClassUtil.readAnnotationValue(AnnotationParser.this.defaultAnnotation, name);
            }
            return annotationValue;
        }
        
        public String readString(final String name, final String defaultValue) {
            String value = this.readStringElement(name);
            if (StringUtil.isEmpty(value)) {
                value = defaultValue;
            }
            return value;
        }
        
        public boolean readBoolean(final String name, final boolean defaultValue) {
            final Boolean value = (Boolean)this.readElement(name);
            if (value == null) {
                return defaultValue;
            }
            return value;
        }
        
        public int readInt(final String name, final int defaultValue) {
            final Integer value = (Integer)this.readElement(name);
            if (value == null) {
                return defaultValue;
            }
            return value;
        }
    }
}
