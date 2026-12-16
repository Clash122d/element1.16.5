// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.api.event;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
public @interface Listener {
    EventPriority priority() default EventPriority.NORMAL;
}
