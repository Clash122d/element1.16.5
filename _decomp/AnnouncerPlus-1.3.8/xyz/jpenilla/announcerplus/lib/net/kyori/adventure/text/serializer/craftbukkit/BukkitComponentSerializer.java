// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.craftbukkit;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

@Deprecated
public final class BukkitComponentSerializer
{
    private BukkitComponentSerializer() {
    }
    
    @NotNull
    public static LegacyComponentSerializer legacy() {
        return xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.bukkit.BukkitComponentSerializer.legacy();
    }
    
    @NotNull
    public static GsonComponentSerializer gson() {
        return xyz.jpenilla.announcerplus.lib.net.kyori.adventure.platform.bukkit.BukkitComponentSerializer.gson();
    }
}
