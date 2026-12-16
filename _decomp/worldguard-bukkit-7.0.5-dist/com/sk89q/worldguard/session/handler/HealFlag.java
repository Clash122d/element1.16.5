// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session.handler;

import com.sk89q.worldedit.world.gamemode.GameModes;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.session.Session;

public class HealFlag extends Handler
{
    public static final Factory FACTORY;
    private long lastHeal;
    
    public HealFlag(final Session session) {
        super(session);
        this.lastHeal = 0L;
    }
    
    @Override
    public void tick(final LocalPlayer player, final ApplicableRegionSet set) {
        if (player.getHealth() <= 0.0) {
            return;
        }
        final long now = System.currentTimeMillis();
        final Integer healAmount = set.queryValue(player, (Flag<Integer>)Flags.HEAL_AMOUNT);
        final Integer healDelay = set.queryValue(player, (Flag<Integer>)Flags.HEAL_DELAY);
        Double minHealth = set.queryValue(player, (Flag<Double>)Flags.MIN_HEAL);
        Double maxHealth = set.queryValue(player, (Flag<Double>)Flags.MAX_HEAL);
        if (healAmount == null || healDelay == null || healAmount == 0 || healDelay < 0) {
            return;
        }
        if (healAmount < 0 && (this.getSession().isInvincible(player) || (player.getGameMode() != GameModes.SURVIVAL && player.getGameMode() != GameModes.ADVENTURE))) {
            return;
        }
        if (minHealth == null) {
            minHealth = 0.0;
        }
        if (maxHealth == null) {
            maxHealth = player.getMaxHealth();
        }
        minHealth = Math.min(player.getMaxHealth(), minHealth);
        maxHealth = Math.min(player.getMaxHealth(), maxHealth);
        if (player.getHealth() >= maxHealth && healAmount > 0) {
            return;
        }
        if (healDelay <= 0) {
            player.setHealth((healAmount > 0) ? maxHealth : minHealth);
            this.lastHeal = now;
        }
        else if (now - this.lastHeal > healDelay * 1000) {
            player.setHealth(Math.min(maxHealth, Math.max(minHealth, player.getHealth() + healAmount)));
            this.lastHeal = now;
        }
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<HealFlag>
    {
        @Override
        public HealFlag create(final Session session) {
            return new HealFlag(session);
        }
    }
}
