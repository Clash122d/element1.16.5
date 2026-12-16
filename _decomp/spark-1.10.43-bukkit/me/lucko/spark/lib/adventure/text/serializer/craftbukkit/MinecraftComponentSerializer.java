// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.text.serializer.craftbukkit;

import org.jetbrains.annotations.NotNull;
import me.lucko.spark.lib.adventure.text.Component;
import me.lucko.spark.lib.adventure.text.serializer.ComponentSerializer;

@Deprecated
public final class MinecraftComponentSerializer implements ComponentSerializer<Component, Component, Object>
{
    private static final MinecraftComponentSerializer INSTANCE;
    private final me.lucko.spark.lib.adventure.platform.bukkit.MinecraftComponentSerializer realSerial;
    
    public MinecraftComponentSerializer() {
        this.realSerial = me.lucko.spark.lib.adventure.platform.bukkit.MinecraftComponentSerializer.get();
    }
    
    public static boolean isSupported() {
        return me.lucko.spark.lib.adventure.platform.bukkit.MinecraftComponentSerializer.isSupported();
    }
    
    @NotNull
    public static MinecraftComponentSerializer get() {
        return MinecraftComponentSerializer.INSTANCE;
    }
    
    @NotNull
    @Override
    public Component deserialize(@NotNull final Object input) {
        return this.realSerial.deserialize(input);
    }
    
    @NotNull
    @Override
    public Object serialize(@NotNull final Component component) {
        return this.realSerial.serialize(component);
    }
    
    static {
        INSTANCE = new MinecraftComponentSerializer();
    }
}
