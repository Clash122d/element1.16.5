// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee.listeners;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.md_5.bungee.connection.InitialHandler;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.UUID;
import net.skinsrestorer.shared.listeners.event.SRLoginProfileEvent;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.api.event.LoginEvent;
import net.skinsrestorer.shared.listeners.LoginProfileListenerAdapter;
import net.skinsrestorer.bungee.SkinApplierBungee;
import net.skinsrestorer.bungee.SRBungeeAdapter;
import net.md_5.bungee.api.plugin.Listener;

public class LoginListener implements Listener
{
    final SRBungeeAdapter plugin;
    final SkinApplierBungee skinApplier;
    final LoginProfileListenerAdapter<Void> adapter;
    
    @EventHandler(priority = 32)
    public void onLogin(final LoginEvent event) {
        this.adapter.handleLogin(this.wrap(event));
    }
    
    SRLoginProfileEvent<Void> wrap(final LoginEvent event) {
        return new SRLoginProfileEvent<Void>() {
            @Override
            public boolean hasOnlineProperties() {
                return event.getConnection().isOnlineMode();
            }
            
            @Override
            public UUID getPlayerUniqueId() {
                return event.getConnection().getUniqueId();
            }
            
            @Override
            public String getPlayerName() {
                return event.getConnection().getName();
            }
            
            @Override
            public boolean isCancelled() {
                return event.isCancelled();
            }
            
            @Override
            public void setResultProperty(final SkinProperty property) {
                LoginListener.this.skinApplier.applySkin(property, (InitialHandler)event.getConnection());
            }
            
            @Override
            public Void runAsync(final Runnable runnable) {
                event.registerIntent(LoginListener.this.plugin.getPluginInstance());
                LoginListener.this.plugin.runAsync(() -> {
                    final Object val$event = event;
                    runnable.run();
                    event.completeIntent(LoginListener.this.plugin.getPluginInstance());
                    return;
                });
                return null;
            }
        };
    }
    
    @Inject
    public LoginListener(final SRBungeeAdapter plugin, final SkinApplierBungee skinApplier, final LoginProfileListenerAdapter<Void> adapter) {
        this.plugin = plugin;
        this.skinApplier = skinApplier;
        this.adapter = adapter;
    }
}
