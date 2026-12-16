// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

import com.sekwah.advancedportals.core.network.Packet;
import com.sekwah.advancedportals.core.network.ProxyTransferDestiPacket;
import com.sekwah.advancedportals.core.network.ProxyTransferPacket;
import com.sekwah.advancedportals.core.warphandler.ActivationData;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.core.util.Lang;
import java.util.Random;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.warphandler.Tag;

public class ProxyTag implements Tag.Activation, Tag.OrderPriority, Tag.Split
{
    @Inject
    ConfigRepository configRepository;
    public static String TAG_NAME;
    private final Tag.TagType[] tagTypes;
    private final Random random;
    
    public ProxyTag() {
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL };
        this.random = new Random();
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return ProxyTag.TAG_NAME;
    }
    
    @Override
    public String[] getAliases() {
        return null;
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.proxy.description");
    }
    
    @Override
    public boolean preActivated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        final String selectedArg = argData[this.random.nextInt(argData.length)];
        activeData.setMetadata(ProxyTag.TAG_NAME, selectedArg);
        return true;
    }
    
    @Override
    public void postActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
    }
    
    @Override
    public boolean activated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        if (!this.configRepository.getEnableProxySupport()) {
            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.proxy.notenabled"));
            return false;
        }
        final String selectedArg = argData[this.random.nextInt(argData.length)];
        final String desti = activeData.getMetadata(DestiTag.TAG_NAME);
        final Packet packet = (desti == null) ? new ProxyTransferPacket(selectedArg) : new ProxyTransferDestiPacket(selectedArg, desti);
        player.sendPacket("advancedportals:message", packet.encode());
        activeData.setWarpStatus(ActivationData.WarpedStatus.WARPED);
        return true;
    }
    
    @Override
    public Tag.Priority getPriority() {
        return Tag.Priority.HIGHEST;
    }
    
    static {
        ProxyTag.TAG_NAME = "proxy";
    }
}
