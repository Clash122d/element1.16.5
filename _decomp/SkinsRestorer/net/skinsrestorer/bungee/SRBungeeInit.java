// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.bungee.listeners.ProxyMessageListener;
import net.skinsrestorer.bungee.listeners.AdminInfoListener;
import net.skinsrestorer.bungee.listeners.LoginListener;
import net.md_5.bungee.api.plugin.Listener;
import java.util.Objects;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.skinsrestorer.shared.api.SkinApplierAccess;
import net.skinsrestorer.bungee.wrapper.WrapperBungee;
import net.md_5.bungee.api.ProxyServer;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shadow.injector.Injector;
import net.skinsrestorer.shared.plugin.SRProxyPlatformInit;

public class SRBungeeInit implements SRProxyPlatformInit
{
    private final Injector injector;
    private final SRBungeeAdapter adapter;
    private final SRPlugin plugin;
    private final ProxyServer proxy;
    private final WrapperBungee wrapper;
    
    @Override
    public void initSkinApplier() {
        final SRPlugin plugin = this.plugin;
        final SkinApplierAccess skinApplier = this.injector.getSingleton(SkinApplierBungee.class);
        final Class<ProxiedPlayer> playerClass = ProxiedPlayer.class;
        final WrapperBungee wrapper = this.wrapper;
        Objects.requireNonNull(wrapper);
        plugin.registerSkinApplier(skinApplier, playerClass, wrapper::player);
    }
    
    @Override
    public void initLoginProfileListener() {
        this.proxy.getPluginManager().registerListener(this.adapter.getPluginInstance(), (Listener)this.injector.newInstance((Class<Listener>)LoginListener.class));
    }
    
    @Override
    public void prePlatformInit() {
        this.plugin.getShutdownHooks().add(() -> this.adapter.getAdventure().close());
    }
    
    @Override
    public void initAdminInfoListener() {
        this.proxy.getPluginManager().registerListener(this.adapter.getPluginInstance(), (Listener)this.injector.newInstance((Class<Listener>)AdminInfoListener.class));
    }
    
    @Override
    public void initMessageChannel() {
        this.proxy.registerChannel("sr:messagechannel");
        this.proxy.getPluginManager().registerListener(this.adapter.getPluginInstance(), (Listener)this.injector.getSingleton((Class<Listener>)ProxyMessageListener.class));
    }
    
    @Inject
    public SRBungeeInit(final Injector injector, final SRBungeeAdapter adapter, final SRPlugin plugin, final ProxyServer proxy, final WrapperBungee wrapper) {
        this.injector = injector;
        this.adapter = adapter;
        this.plugin = plugin;
        this.proxy = proxy;
        this.wrapper = wrapper;
    }
}
