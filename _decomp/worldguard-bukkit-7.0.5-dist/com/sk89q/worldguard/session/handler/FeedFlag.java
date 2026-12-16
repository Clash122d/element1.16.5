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

public class FeedFlag extends Handler
{
    public static final Factory FACTORY;
    private long lastFeed;
    
    public FeedFlag(final Session session) {
        super(session);
        this.lastFeed = 0L;
    }
    
    @Override
    public void tick(final LocalPlayer player, final ApplicableRegionSet set) {
        final long now = System.currentTimeMillis();
        final Integer feedAmount = set.queryValue(player, (Flag<Integer>)Flags.FEED_AMOUNT);
        final Integer feedDelay = set.queryValue(player, (Flag<Integer>)Flags.FEED_DELAY);
        Integer minHunger = set.queryValue(player, (Flag<Integer>)Flags.MIN_FOOD);
        Integer maxHunger = set.queryValue(player, (Flag<Integer>)Flags.MAX_FOOD);
        if (feedAmount == null || feedDelay == null || feedAmount == 0 || feedDelay < 0) {
            return;
        }
        if (feedAmount < 0 && (this.getSession().isInvincible(player) || (player.getGameMode() != GameModes.SURVIVAL && player.getGameMode() != GameModes.ADVENTURE))) {
            return;
        }
        if (minHunger == null) {
            minHunger = 0;
        }
        if (maxHunger == null) {
            maxHunger = 20;
        }
        minHunger = Math.min(20, minHunger);
        maxHunger = Math.min(20, maxHunger);
        if (player.getFoodLevel() >= maxHunger && feedAmount > 0) {
            return;
        }
        if (feedDelay <= 0) {
            player.setFoodLevel((feedAmount > 0) ? maxHunger : minHunger);
            player.setSaturation(player.getFoodLevel());
            this.lastFeed = now;
        }
        else if (now - this.lastFeed > feedDelay * 1000) {
            player.setFoodLevel(Math.min(maxHunger, Math.max(minHunger, player.getFoodLevel() + feedAmount)));
            player.setSaturation(player.getFoodLevel());
            this.lastFeed = now;
        }
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<FeedFlag>
    {
        @Override
        public FeedFlag create(final Session session) {
            return new FeedFlag(session);
        }
    }
}
