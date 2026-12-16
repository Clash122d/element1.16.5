// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Annotation;
import com.comphenix.net.bytebuddy.implementation.bytecode.assign.Assigner;
import com.comphenix.net.bytebuddy.description.annotation.AnnotationSource;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER, ElementType.METHOD })
public @interface RuntimeType {
    public static final class Verifier
    {
        private Verifier() {
            throw new UnsupportedOperationException();
        }
        
        public static Assigner.Typing check(final AnnotationSource annotationSource) {
            return Assigner.Typing.of(annotationSource.getDeclaredAnnotations().isAnnotationPresent(RuntimeType.class));
        }
    }
}
