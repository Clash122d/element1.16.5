// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.annotation;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface ServiceImplementation {
    Class<? extends Service<?, ?>> value();
}
