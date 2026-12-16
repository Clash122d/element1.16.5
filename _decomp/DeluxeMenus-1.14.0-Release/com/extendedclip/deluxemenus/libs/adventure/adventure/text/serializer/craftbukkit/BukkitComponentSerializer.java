// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.craftbukkit;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.gson.GsonComponentSerializer;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.legacy.LegacyComponentSerializer;

@Deprecated
public final class BukkitComponentSerializer
{
    private BukkitComponentSerializer() {
    }
    
    @NotNull
    public static LegacyComponentSerializer legacy() {
        return com.extendedclip.deluxemenus.libs.adventure.adventure.platform.bukkit.BukkitComponentSerializer.legacy();
    }
    
    @NotNull
    public static GsonComponentSerializer gson() {
        return com.extendedclip.deluxemenus.libs.adventure.adventure.platform.bukkit.BukkitComponentSerializer.gson();
    }
}
