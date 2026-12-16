// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.javax.annotation;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifierValidator;
import ru.elementcraft.commons.__libraries__.javax.annotation.meta.When;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifier;
import java.lang.annotation.Documented;

@Documented
@TypeQualifier
@Retention(RetentionPolicy.RUNTIME)
public @interface Nonnull {
    When when() default When.ALWAYS;
    
    public static class Checker implements TypeQualifierValidator<Nonnull>
    {
        public When forConstantValue(final Nonnull qualifierArgument, final Object value) {
            if (value == null) {
                return When.NEVER;
            }
            return When.ALWAYS;
        }
    }
}
