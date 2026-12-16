// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity.listener;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.UUID;
import net.skinsrestorer.shared.listeners.event.SRLoginProfileEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.GameProfileRequestEvent;
import com.velocitypowered.api.event.EventTask;
import net.skinsrestorer.shared.listeners.LoginProfileListenerAdapter;
import net.skinsrestorer.velocity.SkinApplierVelocity;

public class GameProfileRequest
{
    final SkinApplierVelocity skinApplier;
    final LoginProfileListenerAdapter<EventTask> adapter;
    
    @Subscribe
    public EventTask onGameProfileRequest(final GameProfileRequestEvent event) {
        return this.adapter.handleLogin(this.wrap(event));
    }
    
    SRLoginProfileEvent<EventTask> wrap(final GameProfileRequestEvent event) {
        return new SRLoginProfileEvent<EventTask>() {
            @Override
            public boolean hasOnlineProperties() {
                return event.isOnlineMode();
            }
            
            @Override
            public UUID getPlayerUniqueId() {
                return event.getGameProfile().getId();
            }
            
            @Override
            public String getPlayerName() {
                return event.getGameProfile().getName();
            }
            
            @Override
            public boolean isCancelled() {
                return false;
            }
            
            @Override
            public void setResultProperty(final SkinProperty property) {
                event.setGameProfile(GameProfileRequest.this.skinApplier.updateProfileSkin(event.getGameProfile(), property));
            }
            
            @Override
            public EventTask runAsync(final Runnable runnable) {
                return EventTask.async(runnable);
            }
        };
    }
    
    @Inject
    public GameProfileRequest(final SkinApplierVelocity skinApplier, final LoginProfileListenerAdapter<EventTask> adapter) {
        this.skinApplier = skinApplier;
        this.adapter = adapter;
    }
}
