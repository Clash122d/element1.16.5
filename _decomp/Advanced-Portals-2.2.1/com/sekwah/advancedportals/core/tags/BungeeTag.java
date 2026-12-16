// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

import com.sekwah.advancedportals.shadowed.guava.io.ByteArrayDataOutput;
import com.sekwah.advancedportals.shadowed.guava.io.ByteStreams;
import com.sekwah.advancedportals.core.warphandler.ActivationData;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.core.util.Lang;
import java.util.Random;
import com.sekwah.advancedportals.core.warphandler.Tag;

public class BungeeTag implements Tag.Activation
{
    public static final String PACKET_CHANNEL = "BungeeCord";
    public static String TAG_NAME;
    private final Tag.TagType[] tagTypes;
    private final Random random;
    
    public BungeeTag() {
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL };
        this.random = new Random();
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return BungeeTag.TAG_NAME;
    }
    
    @Override
    public String[] getAliases() {
        return null;
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.bungee.description");
    }
    
    @Override
    public boolean preActivated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        return true;
    }
    
    @Override
    public void postActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
    }
    
    @Override
    public boolean activated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        final String selectedArg = argData[this.random.nextInt(argData.length)];
        final ByteArrayDataOutput outForSend = ByteStreams.newDataOutput();
        outForSend.writeUTF("Connect");
        outForSend.writeUTF(selectedArg);
        player.sendPacket("BungeeCord", outForSend.toByteArray());
        activeData.setWarpStatus(ActivationData.WarpedStatus.WARPED);
        return true;
    }
    
    static {
        BungeeTag.TAG_NAME = "bungee";
    }
}
