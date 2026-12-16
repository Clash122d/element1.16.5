// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

import java.lang.annotation.Documented;
import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Inherited;

@Inherited
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface RestrictedBindingSource {
    String explanation();
    
    Class<? extends Annotation>[] permits();
    
    String exemptModules() default "";
    
    RestrictionLevel restrictionLevel() default RestrictionLevel.ERROR;
    
    public enum RestrictionLevel
    {
        WARNING, 
        ERROR;
    }
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.ANNOTATION_TYPE })
    public @interface Permit {
    }
}
