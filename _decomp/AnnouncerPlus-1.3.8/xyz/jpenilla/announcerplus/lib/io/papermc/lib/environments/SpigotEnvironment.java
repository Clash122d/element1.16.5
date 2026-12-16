// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.environments;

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
