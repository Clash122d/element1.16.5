// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.annotation;

import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.RequiredIdResolver;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.RIdResolver;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD })
public @interface RId {
    Class<? extends RIdResolver<?>> generator() default RequiredIdResolver.class;
}
