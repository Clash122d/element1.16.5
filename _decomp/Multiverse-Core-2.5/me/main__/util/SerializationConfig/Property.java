// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Property {
    Class<? extends Serializor> serializor() default DefaultSerializor.class;
    
    Class<? extends Validator> validator() default Validator.class;
    
    Class<?> virtualType() default Object.class;
    
    boolean persistVirtual() default false;
    
    String description() default "<no description set>";
}
