// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE })
public @interface Vulcan__8 {
    @Vulcan_e0
    String value();
    
    @Vulcan_e0
    String Vulcan_G() default "";
    
    @Vulcan_e0
    String Vulcan_Q() default "";
}
