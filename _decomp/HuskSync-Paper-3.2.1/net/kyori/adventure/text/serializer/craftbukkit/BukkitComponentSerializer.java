// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer.craftbukkit;

import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.william278.husksync.libraries.annotations.NotNull;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

@Deprecated
public final class BukkitComponentSerializer
{
    private BukkitComponentSerializer() {
    }
    
    @NotNull
    public static LegacyComponentSerializer legacy() {
        return net.kyori.adventure.platform.bukkit.BukkitComponentSerializer.legacy();
    }
    
    @NotNull
    public static GsonComponentSerializer gson() {
        return net.kyori.adventure.platform.bukkit.BukkitComponentSerializer.gson();
    }
}
