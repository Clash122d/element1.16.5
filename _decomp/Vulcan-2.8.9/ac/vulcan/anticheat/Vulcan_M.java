// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.SOURCE)
@Target({ ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE, ElementType.METHOD })
public @interface Vulcan_m {
    long[] Vulcan_O() default {};
    
    @Vulcan_e0
    String[] Vulcan_p() default {};
    
    long[] Vulcan_r() default {};
    
    Class Vulcan_c() default void.class;
    
    Class Vulcan_Y() default void.class;
}
