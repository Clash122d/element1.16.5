// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.craftbukkit;

import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.ComponentSerializer;

@Deprecated
public final class MinecraftComponentSerializer implements ComponentSerializer<Component, Component, Object>
{
    private static final MinecraftComponentSerializer INSTANCE;
    private final com.extendedclip.deluxemenus.libs.adventure.adventure.platform.bukkit.MinecraftComponentSerializer realSerial;
    
    public MinecraftComponentSerializer() {
        this.realSerial = com.extendedclip.deluxemenus.libs.adventure.adventure.platform.bukkit.MinecraftComponentSerializer.get();
    }
    
    public static boolean isSupported() {
        return com.extendedclip.deluxemenus.libs.adventure.adventure.platform.bukkit.MinecraftComponentSerializer.isSupported();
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
