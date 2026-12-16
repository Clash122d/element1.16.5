// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.session;

import com.google.common.collect.Sets;
import com.sk89q.worldguard.util.Locations;
import com.sk89q.worldguard.protection.flags.StateFlag;
import java.util.Iterator;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.LocalPlayer;
import javax.annotation.Nullable;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.util.concurrent.atomic.AtomicBoolean;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.session.handler.Handler;
import java.util.HashMap;

public class Session
{
    private final SessionManager manager;
    private boolean disableBypass;
    private final HashMap<Class<?>, Handler> handlers;
    private Location lastValid;
    private Set<ProtectedRegion> lastRegionSet;
    private final AtomicBoolean needRefresh;
    
    public Session(final SessionManager manager) {
        this.handlers = Maps.newLinkedHashMap();
        this.needRefresh = new AtomicBoolean(false);
        Preconditions.checkNotNull((Object)manager, (Object)"manager");
        this.manager = manager;
    }
    
    public void register(final Handler handler) {
        this.handlers.put(handler.getWrappedHandler().getClass(), handler);
    }
    
    public SessionManager getManager() {
        return this.manager;
    }
    
    @Nullable
    public <T extends Handler> T getHandler(final Class<T> type) {
        return (T)this.handlers.get(type).getWrappedHandler();
    }
    
    public void initialize(final LocalPlayer player) {
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final Location location = player.getLocation();
        final ApplicableRegionSet set = query.getApplicableRegions(location);
        this.lastValid = location;
        this.lastRegionSet = set.getRegions();
        final ConfigurationManager cfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        this.disableBypass = cfg.disableDefaultBypass;
        if (cfg.announceBypassStatus && player.hasPermission("worldguard.region.toggle-bypass")) {
            player.printInfo((Component)TextComponent.of("\u0412\u044b " + (this.disableBypass ? "not" : "") + " bypassing region protection. You can toggle this with /rg bypass", TextColor.DARK_PURPLE));
        }
        for (final Handler handler : this.handlers.values()) {
            handler.initialize(player, location, set);
        }
    }
    
    public void tick(final LocalPlayer player) {
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final Location location = player.getLocation();
        final ApplicableRegionSet set = query.getApplicableRegions(location);
        for (final Handler handler : this.handlers.values()) {
            handler.tick(player, set);
        }
    }
    
    public void resetState(final LocalPlayer player) {
        this.initialize(player);
        this.needRefresh.set(true);
    }
    
    public boolean isInvincible(final LocalPlayer player) {
        boolean invincible = false;
        for (final Handler handler : this.handlers.values()) {
            final StateFlag.State state = handler.getInvincibility(player);
            if (state != null) {
                switch (state) {
                    case DENY: {
                        return false;
                    }
                    case ALLOW: {
                        invincible = true;
                        continue;
                    }
                }
            }
        }
        return invincible;
    }
    
    @Nullable
    public Location testMoveTo(final LocalPlayer player, final Location to, final MoveType moveType) {
        return this.testMoveTo(player, to, moveType, false);
    }
    
    @Nullable
    public Location testMoveTo(final LocalPlayer player, final Location to, final MoveType moveType, boolean forced) {
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        if (!forced && this.needRefresh.getAndSet(false)) {
            forced = true;
        }
        if (forced || Locations.isDifferentBlock(this.lastValid, to)) {
            final ApplicableRegionSet toSet = query.getApplicableRegions(to);
            for (final Handler handler : this.handlers.values()) {
                if (!handler.testMoveTo(player, this.lastValid, to, toSet, moveType) && moveType.isCancellable()) {
                    return this.lastValid;
                }
            }
            final Set<ProtectedRegion> entered = (Set<ProtectedRegion>)Sets.difference((Set)toSet.getRegions(), (Set)this.lastRegionSet);
            final Set<ProtectedRegion> exited = (Set<ProtectedRegion>)Sets.difference((Set)this.lastRegionSet, (Set)toSet.getRegions());
            for (final Handler handler2 : this.handlers.values()) {
                if (!handler2.onCrossBoundary(player, this.lastValid, to, toSet, entered, exited, moveType) && moveType.isCancellable()) {
                    return this.lastValid;
                }
            }
            this.lastValid = to;
            this.lastRegionSet = toSet.getRegions();
        }
        return null;
    }
    
    public boolean hasBypassDisabled() {
        return this.disableBypass;
    }
    
    public void setBypassDisabled(final boolean disabled) {
        this.disableBypass = disabled;
    }
}
