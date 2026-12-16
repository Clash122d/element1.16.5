// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.serializer.craftbukkit;

import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.Component;
import lonelibs.net.kyori.adventure.text.serializer.ComponentSerializer;

@Deprecated
public final class MinecraftComponentSerializer implements ComponentSerializer<Component, Component, Object>
{
    private static final MinecraftComponentSerializer INSTANCE;
    private final lonelibs.net.kyori.adventure.platform.bukkit.MinecraftComponentSerializer realSerial;
    
    public MinecraftComponentSerializer() {
        this.realSerial = lonelibs.net.kyori.adventure.platform.bukkit.MinecraftComponentSerializer.get();
    }
    
    public static boolean isSupported() {
        return lonelibs.net.kyori.adventure.platform.bukkit.MinecraftComponentSerializer.isSupported();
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
