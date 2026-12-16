// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.utils;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.UUID;
import net.skinsrestorer.shared.listeners.event.SRLoginProfileEvent;
import org.bukkit.event.player.PlayerEvent;
import net.skinsrestorer.bukkit.SkinApplierBukkit;
import net.skinsrestorer.bukkit.SRBukkitAdapter;

public class EventWrapper
{
    final SRBukkitAdapter plugin;
    final SkinApplierBukkit skinApplier;
    final SkinApplyBukkitAdapter applyAdapter;
    
    public SRLoginProfileEvent<Void> wrap(final PlayerEvent event) {
        return new SRLoginProfileEvent<Void>() {
            @Override
            public boolean hasOnlineProperties() {
                return EventWrapper.this.applyAdapter.getSkinProperty(event.getPlayer()).isPresent();
            }
            
            @Override
            public UUID getPlayerUniqueId() {
                return event.getPlayer().getUniqueId();
            }
            
            @Override
            public String getPlayerName() {
                return event.getPlayer().getName();
            }
            
            @Override
            public boolean isCancelled() {
                return false;
            }
            
            @Override
            public void setResultProperty(final SkinProperty property) {
                EventWrapper.this.skinApplier.applySkin(event.getPlayer(), property);
            }
            
            @Override
            public Void runAsync(final Runnable runnable) {
                EventWrapper.this.plugin.runAsync(runnable);
                return null;
            }
        };
    }
    
    @Inject
    public EventWrapper(final SRBukkitAdapter plugin, final SkinApplierBukkit skinApplier, final SkinApplyBukkitAdapter applyAdapter) {
        this.plugin = plugin;
        this.skinApplier = skinApplier;
        this.applyAdapter = applyAdapter;
    }
}
