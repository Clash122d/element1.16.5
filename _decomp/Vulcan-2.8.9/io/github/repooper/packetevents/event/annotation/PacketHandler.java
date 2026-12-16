// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.event.annotation;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
@Deprecated
public @interface PacketHandler {
    byte Vulcan_U() default 2;
}
