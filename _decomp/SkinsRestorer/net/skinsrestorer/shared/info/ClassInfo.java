// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.info;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shared.utils.ReflectionUtil;

public class ClassInfo
{
    private static final ClassInfo INSTANCE;
    private final boolean craftBukkit;
    private final boolean spigot;
    private final boolean paper;
    private final boolean folia;
    private final boolean bungeecord;
    private final boolean velocity;
    
    private ClassInfo() {
        this.spigot = ReflectionUtil.classExists("org.spigotmc.SpigotConfig");
        this.paper = ReflectionUtil.classExists("com.destroystokyo.paper.PaperConfig", "io.papermc.paper.configuration.Configuration");
        this.craftBukkit = ReflectionUtil.classExists("org.bukkit.Bukkit");
        this.folia = ReflectionUtil.classExists("io.papermc.paper.threadedregions.RegionizedServerInitEvent");
        this.bungeecord = ReflectionUtil.classExists("net.md_5.bungee.BungeeCord");
        this.velocity = ReflectionUtil.classExists("com.velocitypowered.proxy.Velocity");
    }
    
    public static ClassInfo get() {
        return ClassInfo.INSTANCE;
    }
    
    public boolean isCraftBukkit() {
        return this.craftBukkit;
    }
    
    public boolean isSpigot() {
        return this.spigot;
    }
    
    public boolean isPaper() {
        return this.paper;
    }
    
    public boolean isFolia() {
        return this.folia;
    }
    
    public boolean isBungeecord() {
        return this.bungeecord;
    }
    
    public boolean isVelocity() {
        return this.velocity;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ClassInfo)) {
            return false;
        }
        final ClassInfo other = (ClassInfo)o;
        return other.canEqual(this) && this.isCraftBukkit() == other.isCraftBukkit() && this.isSpigot() == other.isSpigot() && this.isPaper() == other.isPaper() && this.isFolia() == other.isFolia() && this.isBungeecord() == other.isBungeecord() && this.isVelocity() == other.isVelocity();
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof ClassInfo;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isCraftBukkit() ? 79 : 97);
        result = result * 59 + (this.isSpigot() ? 79 : 97);
        result = result * 59 + (this.isPaper() ? 79 : 97);
        result = result * 59 + (this.isFolia() ? 79 : 97);
        result = result * 59 + (this.isBungeecord() ? 79 : 97);
        result = result * 59 + (this.isVelocity() ? 79 : 97);
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ClassInfo(craftBukkit=" + this.isCraftBukkit() + ", spigot=" + this.isSpigot() + ", paper=" + this.isPaper() + ", folia=" + this.isFolia() + ", bungeecord=" + this.isBungeecord() + ", velocity=" + this.isVelocity() + ")";
    }
    
    static {
        INSTANCE = new ClassInfo();
    }
}
