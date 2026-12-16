// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow.bukkit;

import me.lucko.shadow.ShadowFactory;

public class BukkitShadowFactory extends ShadowFactory
{
    private static final BukkitShadowFactory INSTANCE;
    
    public static BukkitShadowFactory global() {
        return BukkitShadowFactory.INSTANCE;
    }
    
    public BukkitShadowFactory() {
        this.registerTargetResolver(NmsClassTarget.RESOLVER);
        this.registerTargetResolver(ObcClassTarget.RESOLVER);
        this.registerTargetResolver(ObfuscatedTarget.RESOLVER);
    }
    
    static {
        INSTANCE = new BukkitShadowFactory();
    }
}
