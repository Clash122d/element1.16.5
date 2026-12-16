// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.text.serializer.craftbukkit;

import me.lucko.spark.lib.adventure.text.serializer.gson.GsonComponentSerializer;
import org.jetbrains.annotations.NotNull;
import me.lucko.spark.lib.adventure.text.serializer.legacy.LegacyComponentSerializer;

@Deprecated
public final class BukkitComponentSerializer
{
    private BukkitComponentSerializer() {
    }
    
    @NotNull
    public static LegacyComponentSerializer legacy() {
        return me.lucko.spark.lib.adventure.platform.bukkit.BukkitComponentSerializer.legacy();
    }
    
    @NotNull
    public static GsonComponentSerializer gson() {
        return me.lucko.spark.lib.adventure.platform.bukkit.BukkitComponentSerializer.gson();
    }
}
