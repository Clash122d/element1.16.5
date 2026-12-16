// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations;

import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.MinecraftVersion;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
public @interface AvailableSince {
    MinecraftVersion version();
}
