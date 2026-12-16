// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.serializer.craftbukkit;

import lonelibs.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

@Deprecated
public final class BukkitComponentSerializer
{
    private BukkitComponentSerializer() {
    }
    
    @NotNull
    public static LegacyComponentSerializer legacy() {
        return lonelibs.net.kyori.adventure.platform.bukkit.BukkitComponentSerializer.legacy();
    }
    
    @NotNull
    public static GsonComponentSerializer gson() {
        return lonelibs.net.kyori.adventure.platform.bukkit.BukkitComponentSerializer.gson();
    }
}
