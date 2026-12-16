// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsonschema;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JacksonAnnotation;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@JacksonAnnotation
@Deprecated
public @interface JsonSerializableSchema {
    public static final String NO_VALUE = "##irrelevant";
    
    String id() default "";
    
    String schemaType() default "any";
    
    @Deprecated
    String schemaObjectPropertiesDefinition() default "##irrelevant";
    
    @Deprecated
    String schemaItemDefinition() default "##irrelevant";
}
