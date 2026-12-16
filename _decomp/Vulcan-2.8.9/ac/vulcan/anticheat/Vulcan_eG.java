// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.TYPE_USE })
public @interface Vulcan_eg {
    long Vulcan_u();
    
    long Vulcan_U();
}
