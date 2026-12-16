// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection.ReflectUtils;

public class FeatureSupport
{
    public static final boolean V1_8;
    public static final boolean V1_9;
    public static final boolean V1_10;
    public static final boolean V1_11;
    public static final boolean V1_12;
    public static final boolean V1_13;
    public static final boolean V1_14;
    public static final boolean V1_15;
    public static final boolean V1_16;
    public static final boolean LEGACY_MATERIAL_IDS;
    public static final boolean HEX_CHAT_COLORS;
    public static final boolean CHAT_COMPONENTS;
    
    static {
        V1_8 = ReflectUtils.isClassLoaded("org.bukkit.entity.Rabbit");
        V1_9 = ReflectUtils.isClassLoaded("org.bukkit.entity.Shulker");
        V1_10 = ReflectUtils.isClassLoaded("org.bukkit.entity.PolarBear");
        V1_11 = ReflectUtils.isClassLoaded("org.bukkit.entity.Llama");
        V1_12 = ReflectUtils.isClassLoaded("org.bukkit.entity.Parrot");
        V1_13 = ReflectUtils.isClassLoaded("org.bukkit.entity.Dolphin");
        V1_14 = ReflectUtils.isClassLoaded("org.bukkit.entity.Fox");
        V1_15 = ReflectUtils.isClassLoaded("org.bukkit.entity.Bee");
        V1_16 = ReflectUtils.isClassLoaded("org.bukkit.entity.Strider");
        LEGACY_MATERIAL_IDS = !FeatureSupport.V1_13;
        HEX_CHAT_COLORS = FeatureSupport.V1_16;
        CHAT_COMPONENTS = ReflectUtils.isClassLoaded("net.md_5.bungee.api.chat.ComponentBuilder");
    }
}
