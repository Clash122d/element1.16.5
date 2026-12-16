// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations;

import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.NbtApiException;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.MinecraftVersion;
import java.lang.reflect.Method;

public class CheckUtil
{
    public static boolean isAvaliable(final Method method) {
        if (MinecraftVersion.getVersion().getVersionId() < method.getAnnotation(AvailableSince.class).version().getVersionId()) {
            throw new NbtApiException("The Method '" + method.getName() + "' is only avaliable for the Versions " + method.getAnnotation(AvailableSince.class).version() + "+, but still got called!");
        }
        return true;
    }
}
