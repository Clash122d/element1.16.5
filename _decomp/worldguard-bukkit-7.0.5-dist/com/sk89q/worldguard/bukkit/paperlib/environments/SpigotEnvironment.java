// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.paperlib.environments;

public class SpigotEnvironment extends CraftBukkitEnvironment
{
    @Override
    public String getName() {
        return "Spigot";
    }
    
    @Override
    public boolean isSpigot() {
        return true;
    }
}
