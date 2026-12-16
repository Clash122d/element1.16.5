// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.session;

import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.LocalPlayer;
import java.util.HashMap;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.session.Session;
import org.bukkit.plugin.Plugin;
import java.util.Objects;
import org.bukkit.Bukkit;
import java.security.CodeSource;
import java.util.Map;
import com.sk89q.worldguard.bukkit.timingslib.MCTiming;
import com.sk89q.worldguard.bukkit.timingslib.TimingManager;
import com.sk89q.worldguard.session.handler.Handler;

class TimedHandlerFactory extends Handler.Factory<Handler>
{
    private static final TimingManager TIMINGS;
    private static final MCTiming UNKNOWN_SOURCE;
    private static final Map<CodeSource, TimingManager> PLUGIN_SOURCES;
    private final Handler.Factory<?> factory;
    private final MCTiming timing;
    
    TimedHandlerFactory(final Handler.Factory<?> factory) {
        this.factory = factory;
        this.timing = this.makeTiming();
    }
    
    private MCTiming makeTiming() {
        final CodeSource codeSource = this.factory.getClass().getProtectionDomain().getCodeSource();
        final TimingManager owner = TimedHandlerFactory.PLUGIN_SOURCES.computeIfAbsent(codeSource, source -> {
            Bukkit.getPluginManager().getPlugins();
            final Plugin[] array;
            final int length = array.length;
            int i = 0;
            while (i < length) {
                final Plugin plugin = array[i];
                final CodeSource pluginSource = plugin.getClass().getProtectionDomain().getCodeSource();
                if (Objects.equals(pluginSource, source)) {
                    return TimingManager.of(plugin);
                }
                else {
                    ++i;
                }
            }
            return null;
        });
        final String handlerName = this.factory.getClass().getEnclosingClass().getSimpleName();
        return (owner == null) ? TimedHandlerFactory.TIMINGS.of(handlerName, TimedHandlerFactory.UNKNOWN_SOURCE) : owner.of(handlerName, owner.of("Session Handlers"));
    }
    
    @Override
    public Handler create(final Session session) {
        return new TimedHandler((Handler)this.factory.create(session), session, this.timing);
    }
    
    static {
        TIMINGS = TimingManager.of((Plugin)WorldGuardPlugin.inst());
        UNKNOWN_SOURCE = TimedHandlerFactory.TIMINGS.of("Third-Party Session Handlers");
        PLUGIN_SOURCES = new HashMap<CodeSource, TimingManager>();
    }
    
    static class TimedHandler extends Handler
    {
        private final Handler handler;
        private final MCTiming timing;
        
        TimedHandler(final Handler innerHandler, final Session session, final MCTiming timing) {
            super(session);
            this.handler = innerHandler;
            this.timing = timing;
        }
        
        @Override
        public void initialize(final LocalPlayer player, final Location current, final ApplicableRegionSet set) {
            try (final MCTiming ignored = this.timing.startTiming()) {
                this.handler.initialize(player, current, set);
            }
        }
        
        @Override
        public boolean testMoveTo(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final MoveType moveType) {
            try (final MCTiming ignored = this.timing.startTiming()) {
                return this.handler.testMoveTo(player, from, to, toSet, moveType);
            }
        }
        
        @Override
        public boolean onCrossBoundary(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final Set<ProtectedRegion> entered, final Set<ProtectedRegion> exited, final MoveType moveType) {
            try (final MCTiming ignored = this.timing.startTiming()) {
                return this.handler.onCrossBoundary(player, from, to, toSet, entered, exited, moveType);
            }
        }
        
        @Override
        public void tick(final LocalPlayer player, final ApplicableRegionSet set) {
            try (final MCTiming ignored = this.timing.startTiming()) {
                this.handler.tick(player, set);
            }
        }
        
        @Nullable
        @Override
        public StateFlag.State getInvincibility(final LocalPlayer player) {
            try (final MCTiming ignored = this.timing.startTiming()) {
                return this.handler.getInvincibility(player);
            }
        }
        
        @Override
        public Handler getWrappedHandler() {
            return this.handler;
        }
    }
}
