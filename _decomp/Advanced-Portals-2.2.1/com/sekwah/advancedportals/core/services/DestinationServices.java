// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.services;

import com.sekwah.advancedportals.core.effect.WarpEffect;
import com.sekwah.advancedportals.core.warphandler.Tag;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.serializeddata.DataTag;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import com.sekwah.advancedportals.core.destination.Destination;
import java.util.Map;
import com.sekwah.advancedportals.core.registry.TagRegistry;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.registry.WarpEffectRegistry;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.repository.IDestinationRepository;
import com.sekwah.advancedportals.shadowed.inject.Singleton;

@Singleton
public class DestinationServices
{
    @Inject
    private IDestinationRepository destinationRepository;
    @Inject
    private WarpEffectRegistry warpEffectRegistry;
    @Inject
    private ConfigRepository configRepository;
    @Inject
    TagRegistry tagRegistry;
    private final Map<String, Destination> destinationCache;
    
    public DestinationServices() {
        this.destinationCache = new HashMap<String, Destination>();
    }
    
    public List<String> getDestinationNames() {
        return this.destinationRepository.getAllNames();
    }
    
    public List<Destination> getDestinations() {
        return new ArrayList<Destination>(this.destinationCache.values());
    }
    
    public void loadDestinations() {
        final List<String> destinationNames = this.destinationRepository.getAllNames();
        this.destinationCache.clear();
        for (final String name : destinationNames) {
            final Destination destination = this.destinationRepository.get(name);
            this.destinationCache.put(name, destination);
        }
    }
    
    public Destination createDesti(final PlayerLocation playerLocation, final List<DataTag> tags) {
        return this.createDesti(null, playerLocation, tags);
    }
    
    public Destination createDesti(final PlayerContainer player, final PlayerLocation playerLocation, final List<DataTag> tags) {
        final DataTag nameTag = tags.stream().filter(tag -> tag.NAME.equals("name")).findFirst().orElse(null);
        final String name = (nameTag == null) ? null : nameTag.VALUES[0];
        if (nameTag == null) {
            if (player != null) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("desti.error.noname"));
            }
            return null;
        }
        if (name == null || name.equals("")) {
            if (player != null) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("command.error.noname"));
            }
            return null;
        }
        if (this.destinationRepository.containsKey(name)) {
            if (player != null) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("command.error.nametaken", name));
            }
            return null;
        }
        final Destination desti = new Destination(playerLocation);
        for (final DataTag portalTag : tags) {
            desti.setArgValues(portalTag);
        }
        for (final DataTag destiTag : tags) {
            final Tag.Creation creation = this.tagRegistry.getCreationHandler(destiTag.NAME);
            if (creation != null && !creation.created(desti, player, destiTag.VALUES)) {
                return null;
            }
        }
        try {
            if (!this.destinationRepository.save(name, desti)) {
                return null;
            }
            this.destinationCache.put(name, desti);
        }
        catch (final Exception e) {
            e.printStackTrace();
            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("desti.error.save"));
        }
        return desti;
    }
    
    public boolean removeDestination(final String name, final PlayerContainer playerContainer) {
        this.destinationCache.remove(name);
        if (this.destinationRepository.containsKey(name)) {
            this.destinationRepository.delete(name);
            return true;
        }
        return false;
    }
    
    public Destination getDestination(final String name) {
        return this.destinationCache.get(name);
    }
    
    public boolean teleportToDestination(final String name, final PlayerContainer playerContainer) {
        return this.teleportToDestination(name, playerContainer, false);
    }
    
    public boolean teleportToDestination(final String name, final PlayerContainer player, final boolean doEffect) {
        if (!this.destinationRepository.containsKey(name)) {
            return false;
        }
        if (player.getServer().getWorld(this.destinationRepository.get(name).getLoc().getWorldName()) == null) {
            player.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("desti.error.invalidworld", this.destinationRepository.get(name).getName(), this.destinationRepository.get(name).getLoc().getWorldName()));
            return false;
        }
        player.teleport(this.destinationRepository.get(name).getLoc());
        if (doEffect && this.configRepository.getWarpEffectEnabled()) {
            final WarpEffect.Visual warpEffectVisual = this.warpEffectRegistry.getVisualEffect(this.configRepository.getWarpVisual());
            if (warpEffectVisual != null) {
                warpEffectVisual.onWarpVisual(player, WarpEffect.Action.ENTER);
            }
            final WarpEffect.Sound warpEffectSound = this.warpEffectRegistry.getSoundEffect(this.configRepository.getWarpSound());
            if (warpEffectSound != null) {
                warpEffectSound.onWarpSound(player, WarpEffect.Action.ENTER);
            }
        }
        return true;
    }
}
