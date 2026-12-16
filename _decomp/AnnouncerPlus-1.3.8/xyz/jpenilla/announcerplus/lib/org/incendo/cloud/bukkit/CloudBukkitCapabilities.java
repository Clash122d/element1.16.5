// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.CraftBukkitReflection;
import org.apiguardian.api.API;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CloudCapability;

public enum CloudBukkitCapabilities implements CloudCapability
{
    BRIGADIER(CraftBukkitReflection.classExists("com.mojang.brigadier.tree.CommandNode") && CraftBukkitReflection.findOBCClass("command.BukkitCommandWrapper") != null), 
    NATIVE_BRIGADIER(CraftBukkitReflection.classExists("com.destroystokyo.paper.event.brigadier.CommandRegisteredEvent")), 
    COMMODORE_BRIGADIER(CloudBukkitCapabilities.BRIGADIER.capable() && !CloudBukkitCapabilities.NATIVE_BRIGADIER.capable() && !CraftBukkitReflection.classExists("org.bukkit.entity.Warden")), 
    ASYNCHRONOUS_COMPLETION(CraftBukkitReflection.classExists("com.destroystokyo.paper.event.server.AsyncTabCompleteEvent"));
    
    @API(status = API.Status.INTERNAL)
    public static final Set<CloudBukkitCapabilities> CAPABLE;
    private final boolean capable;
    
    private CloudBukkitCapabilities(final boolean capable) {
        this.capable = capable;
    }
    
    boolean capable() {
        return this.capable;
    }
    
    @Override
    public String toString() {
        return this.name();
    }
    
    static {
        CAPABLE = Arrays.stream(values()).filter(CloudBukkitCapabilities::capable).collect((Collector<? super CloudBukkitCapabilities, ?, Set<CloudBukkitCapabilities>>)Collectors.toSet());
    }
}
