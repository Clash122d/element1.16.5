// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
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
