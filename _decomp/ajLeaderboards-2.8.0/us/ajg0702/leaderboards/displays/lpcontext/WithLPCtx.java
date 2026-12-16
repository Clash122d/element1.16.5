// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.displays.lpcontext;

import net.luckperms.api.context.ContextCalculator;
import org.bukkit.Bukkit;
import us.ajg0702.leaderboards.LeaderboardPlugin;
import net.luckperms.api.LuckPerms;
import org.bukkit.plugin.RegisteredServiceProvider;

public class WithLPCtx extends LuckpermsContextLoader
{
    RegisteredServiceProvider<LuckPerms> provider;
    LuckPerms api;
    PositionContext context;
    
    public WithLPCtx(final LeaderboardPlugin leaderboardPlugin) {
        super(leaderboardPlugin);
        this.provider = (RegisteredServiceProvider<LuckPerms>)Bukkit.getServicesManager().getRegistration((Class)LuckPerms.class);
        this.api = ((this.provider == null) ? null : ((LuckPerms)this.provider.getProvider()));
    }
    
    @Override
    public void load() {
        if (!Bukkit.getPluginManager().isPluginEnabled("LuckPerms")) {
            this.loaded = false;
            return;
        }
        if (this.provider == null || this.api == null) {
            this.plugin.getLogger().warning("LuckPerms is enabled on the server, but cannot load it's api provider! Position context cannot be registered!");
            this.loaded = false;
            return;
        }
        this.context = new PositionContext(this.plugin);
        this.api.getContextManager().registerCalculator((ContextCalculator)this.context);
        this.loaded = true;
        this.plugin.getLogger().info("LuckPerms position context calculator registered!");
    }
    
    @Override
    public void checkReload(final boolean register) {
        if (this.loaded && !register && this.context != null) {
            this.api.getContextManager().unregisterCalculator((ContextCalculator)this.context);
            this.context = null;
        }
        if (!this.loaded && register) {
            this.load();
        }
        if (this.context != null) {
            this.context.reloadConfig();
        }
    }
    
    @Override
    public void calculatePotentialContexts() {
        if (!this.loaded || this.context == null) {
            return;
        }
        this.context.calculatePotentialContexts();
    }
}
