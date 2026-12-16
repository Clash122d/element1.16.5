// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.ANNOTATION_TYPE, ElementType.PACKAGE })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(ConverterRegistrations.class)
public @interface ConverterRegistration {
    Class<? extends AttributeConverter<?, ?>> converter();
    
    Class<?> domainType() default void.class;
    
    boolean autoApply() default true;
}
