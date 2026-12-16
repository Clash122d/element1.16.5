// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

import java.util.List;
import com.sekwah.advancedportals.core.effect.WarpEffect;
import java.util.Iterator;
import com.sekwah.advancedportals.core.destination.Destination;
import com.sekwah.advancedportals.core.serializeddata.DataTag;
import com.sekwah.advancedportals.core.warphandler.ActivationData;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.core.util.Lang;
import java.util.Random;
import com.sekwah.advancedportals.core.registry.TagRegistry;
import com.sekwah.advancedportals.core.connector.containers.ServerContainer;
import com.sekwah.advancedportals.core.registry.WarpEffectRegistry;
import com.sekwah.advancedportals.core.services.DestinationServices;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.warphandler.Tag;

public class DestiTag implements Tag.Activation, Tag.AutoComplete, Tag.Split
{
    public static String TAG_NAME;
    @Inject
    ConfigRepository configRepository;
    @Inject
    DestinationServices destinationServices;
    @Inject
    WarpEffectRegistry warpEffectRegistry;
    @Inject
    ServerContainer serverContainer;
    @Inject
    private transient TagRegistry tagRegistry;
    private final Tag.TagType[] tagTypes;
    private final Random random;
    
    public DestiTag() {
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL };
        this.random = new Random();
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return DestiTag.TAG_NAME;
    }
    
    @Override
    public String[] getAliases() {
        return new String[] { "desti" };
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.desti.description");
    }
    
    @Override
    public boolean preActivated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        if (argData.length == 0) {
            return false;
        }
        final String selectedArg = argData[this.random.nextInt(argData.length)];
        activeData.setMetadata(DestiTag.TAG_NAME, selectedArg);
        if (activeData.getMetadata(ProxyTag.TAG_NAME) != null) {
            return true;
        }
        if (this.destinationServices.getDestination(selectedArg) == null) {
            player.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("desti.error.notfound", selectedArg));
            return false;
        }
        final Destination destination = this.destinationServices.getDestination(selectedArg);
        if (destination != null) {
            for (final DataTag destiTag : destination.getArgs()) {
                final Tag.Activation activationHandler = this.tagRegistry.getActivationHandler(destiTag.NAME, Tag.TagType.DESTINATION);
                if (activationHandler != null && !activationHandler.preActivated(target, player, activeData, destiTag.VALUES)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public void postActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        if (activationData.getMetadata(ProxyTag.TAG_NAME) != null) {
            return;
        }
        final String selectedArg = activationData.getMetadata(DestiTag.TAG_NAME);
        final Destination destination = this.destinationServices.getDestination(selectedArg);
        if (destination != null) {
            for (final DataTag destiTag : destination.getArgs()) {
                final Tag.Activation activationHandler = this.tagRegistry.getActivationHandler(destiTag.NAME, Tag.TagType.DESTINATION);
                if (activationHandler != null) {
                    activationHandler.postActivated(target, player, activationData, argData);
                }
            }
            final String message = activationData.getMetadata(MessageTag.TAG_NAME);
            if (message == null) {
                this.sendMessage(player, Lang.translateInsertVariables("desti.warpdesti.warp", destination.getName().replaceAll("_", " ")));
            }
        }
    }
    
    @Override
    public boolean activated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        if (activationData.getMetadata(ProxyTag.TAG_NAME) != null) {
            return true;
        }
        final String selectedArg = activationData.getMetadata(DestiTag.TAG_NAME);
        final Destination destination = this.destinationServices.getDestination(selectedArg);
        if (this.serverContainer.getWorld(destination.getLoc().getWorldName()) == null) {
            player.sendMessage(Lang.getNegativePrefix() + Lang.translateInsertVariables("desti.error.invalidworld", destination.getName(), destination.getLoc().getWorldName()));
            return false;
        }
        if (destination != null) {
            final WarpEffect.Visual warpEffectVisual = this.warpEffectRegistry.getVisualEffect(this.configRepository.getWarpVisual());
            final WarpEffect.Sound warpEffectSound = this.warpEffectRegistry.getSoundEffect(this.configRepository.getWarpSound());
            if (this.configRepository.getWarpEffectEnabled()) {
                if (warpEffectVisual != null) {
                    warpEffectVisual.onWarpVisual(player, WarpEffect.Action.ENTER);
                }
                if (warpEffectSound != null) {
                    warpEffectSound.onWarpSound(player, WarpEffect.Action.ENTER);
                }
            }
            player.teleport(destination.getLoc());
            for (final DataTag destiTag : destination.getArgs()) {
                final Tag.Activation activationHandler = this.tagRegistry.getActivationHandler(destiTag.NAME, Tag.TagType.DESTINATION);
                if (activationHandler != null) {
                    activationHandler.activated(target, player, activationData, argData);
                }
            }
            if (this.configRepository.getWarpEffectEnabled()) {
                if (warpEffectVisual != null) {
                    warpEffectVisual.onWarpVisual(player, WarpEffect.Action.EXIT);
                }
                if (warpEffectSound != null) {
                    warpEffectSound.onWarpSound(player, WarpEffect.Action.EXIT);
                }
            }
            activationData.setWarpStatus(ActivationData.WarpedStatus.WARPED);
        }
        return true;
    }
    
    public void sendMessage(final PlayerContainer player, final String message) {
        if (this.configRepository.warpMessageOnActionBar()) {
            player.sendActionBar(Lang.convertColors(message));
        }
        else if (this.configRepository.warpMessageInChat()) {
            player.sendMessage(Lang.getPositivePrefix() + " " + Lang.convertColors(message));
        }
    }
    
    @Override
    public List<String> autoComplete(final String argData) {
        return this.destinationServices.getDestinationNames();
    }
    
    static {
        DestiTag.TAG_NAME = "destination";
    }
}
