// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.Location;
import ia.m.ad;
import ia.m.ag;

public class CustomPlayer extends CustomEntity
{
    private String playerName;
    
    CustomPlayer(final ag ag) {
        super(ag);
    }
    
    CustomPlayer(final ag ag, final String playerName) {
        this(ag);
        this.playerName = playerName;
    }
    
    public String getPlayerName() {
        return this.playerName;
    }
    
    @Override
    public boolean playAnimation(final String s) {
        return ad.a(this.renderer, s).fO;
    }
    
    @Override
    public void stopAnimation() {
        this.renderer.aA().ce();
    }
    
    public static CustomPlayer spawn(final String s, final Location location) {
        if (!ad.X() || !ad.Y().aa()) {
            throw new RuntimeException("Entities API not available. Check if it's disabled in config.yml of ItemsAdder");
        }
        return new CustomPlayer(ad.Y().a(null, s, location, "_iainternal:player", null), s);
    }
    
    @Nullable
    public static CustomPlayer byAlreadySpawned(final Entity entity) {
        if (!ad.X() || !ad.Y().aa()) {
            throw new RuntimeException("Entities API not available. Check if it's disabled in config.yml of ItemsAdder");
        }
        final ag e = ad.Y().e(entity);
        if (e == null || !e.fR.gU.iw) {
            return null;
        }
        return new CustomPlayer(e);
    }
    
    public static void playEmote(final Player player, final String s) {
        ad.Y().f(player, s);
    }
    
    public static void stopEmote(final Player player) {
        ad.Y().z(player);
    }
}
