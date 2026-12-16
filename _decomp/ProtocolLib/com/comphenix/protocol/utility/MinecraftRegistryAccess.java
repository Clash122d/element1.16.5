// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.utility;

import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import org.bukkit.Bukkit;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public class MinecraftRegistryAccess
{
    private static MethodAccessor GET_SERVER;
    private static MethodAccessor REGISTRY_ACCESS;
    private static Object registryAccess;
    
    public static Object get() {
        if (MinecraftRegistryAccess.GET_SERVER == null || MinecraftRegistryAccess.REGISTRY_ACCESS == null) {
            return null;
        }
        if (MinecraftRegistryAccess.registryAccess == null) {
            final Object server = MinecraftRegistryAccess.GET_SERVER.invoke(Bukkit.getServer(), new Object[0]);
            MinecraftRegistryAccess.registryAccess = MinecraftRegistryAccess.REGISTRY_ACCESS.invoke(server, new Object[0]);
        }
        return MinecraftRegistryAccess.registryAccess;
    }
    
    static {
        MinecraftRegistryAccess.GET_SERVER = null;
        MinecraftRegistryAccess.REGISTRY_ACCESS = null;
        MinecraftRegistryAccess.registryAccess = null;
        if (MinecraftVersion.v1_20_5.atOrAbove()) {
            MinecraftRegistryAccess.GET_SERVER = Accessors.getMethodAccessor(FuzzyReflection.fromClass(MinecraftReflection.getCraftServer(), false).getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnDerivedOf(MinecraftReflection.getMinecraftServerClass()).build()));
            MinecraftRegistryAccess.REGISTRY_ACCESS = Accessors.getMethodAccessor(FuzzyReflection.fromClass(MinecraftReflection.getMinecraftServerClass(), false).getMethod(FuzzyMethodContract.newBuilder().banModifier(8).returnDerivedOf(MinecraftReflection.getRegistryAccessClass()).build()));
        }
    }
}
