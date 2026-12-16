// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.libs.nbtapi.wrapper;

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
