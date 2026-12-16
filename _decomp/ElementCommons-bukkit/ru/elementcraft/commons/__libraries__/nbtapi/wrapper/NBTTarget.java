// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.wrapper;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
public @interface NBTTarget {
    String value();
    
    Type type() default Type.AUTOMATIC;
    
    public enum Type
    {
        AUTOMATIC, 
        GET, 
        SET, 
        HAS;
    }
}
