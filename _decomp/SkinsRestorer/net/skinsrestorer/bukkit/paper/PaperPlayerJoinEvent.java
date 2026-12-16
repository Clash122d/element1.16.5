// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.paper;

import net.skinsrestorer.shadow.javax.inject.Inject;
import com.destroystokyo.paper.profile.ProfileProperty;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.UUID;
import net.skinsrestorer.shared.listeners.event.SRLoginProfileEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import net.skinsrestorer.shared.listeners.LoginProfileListenerAdapter;
import org.bukkit.event.Listener;

public class PaperPlayerJoinEvent implements Listener
{
    final LoginProfileListenerAdapter<Void> adapter;
    
    public static boolean isAvailable() {
        try {
            AsyncPlayerPreLoginEvent.class.getMethod("getPlayerProfile", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final ReflectiveOperationException e) {
            return false;
        }
    }
    
    @EventHandler
    public void onAsyncPreLogin(final AsyncPlayerPreLoginEvent event) {
        this.adapter.handleLogin(this.wrap(event));
    }
    
    SRLoginProfileEvent<Void> wrap(final AsyncPlayerPreLoginEvent event) {
        return new SRLoginProfileEvent<Void>() {
            @Override
            public boolean hasOnlineProperties() {
                return !event.getPlayerProfile().getProperties().isEmpty();
            }
            
            @Override
            public UUID getPlayerUniqueId() {
                return event.getUniqueId();
            }
            
            @Override
            public String getPlayerName() {
                return event.getName();
            }
            
            @Override
            public boolean isCancelled() {
                return event.getLoginResult() != AsyncPlayerPreLoginEvent.Result.ALLOWED;
            }
            
            @Override
            public void setResultProperty(final SkinProperty property) {
                event.getPlayerProfile().setProperty(new ProfileProperty("textures", property.getValue(), property.getSignature()));
            }
            
            @Override
            public Void runAsync(final Runnable runnable) {
                runnable.run();
                return null;
            }
        };
    }
    
    @Inject
    public PaperPlayerJoinEvent(final LoginProfileListenerAdapter<Void> adapter) {
        this.adapter = adapter;
    }
}
