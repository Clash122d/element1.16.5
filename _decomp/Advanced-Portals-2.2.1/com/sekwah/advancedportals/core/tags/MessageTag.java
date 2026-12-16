// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

import com.sekwah.advancedportals.core.warphandler.ActivationData;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.core.util.Lang;
import java.util.Random;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.warphandler.Tag;

public class MessageTag implements Tag.Activation
{
    @Inject
    ConfigRepository configRepository;
    public static String TAG_NAME;
    private final Tag.TagType[] tagTypes;
    private final Random random;
    
    public MessageTag() {
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL, Tag.TagType.DESTINATION };
        this.random = new Random();
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return MessageTag.TAG_NAME;
    }
    
    @Override
    public String[] getAliases() {
        return null;
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.message.description");
    }
    
    @Override
    public boolean preActivated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        return true;
    }
    
    @Override
    public void postActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        String destination = activationData.getMetadata(DestiTag.TAG_NAME);
        final String message = activationData.getMetadata(MessageTag.TAG_NAME);
        if (destination == null) {
            destination = "";
        }
        else {
            destination = destination.replaceAll("_", " ");
        }
        this.sendMessage(player, message.replaceAll("@desti", destination).replaceAll("@player", player.getName()));
    }
    
    @Override
    public boolean activated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        final String selectedArg = argData[this.random.nextInt(argData.length)];
        activeData.setMetadata(MessageTag.TAG_NAME, selectedArg);
        activeData.setWarpStatus(ActivationData.WarpedStatus.ACTIVATED);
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
    
    static {
        MessageTag.TAG_NAME = "message";
    }
}
