// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.session.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
@Import({ RedissonHttpSessionConfiguration.class })
@Configuration
@Deprecated
public @interface EnableRedissonHttpSession {
    int maxInactiveIntervalInSeconds() default 1800;
    
    String keyPrefix() default "";
}
