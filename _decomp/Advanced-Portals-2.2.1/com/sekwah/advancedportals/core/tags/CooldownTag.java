// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

import com.sekwah.advancedportals.core.serializeddata.PlayerData;
import java.util.Random;
import com.sekwah.advancedportals.core.portal.AdvancedPortal;
import com.sekwah.advancedportals.core.warphandler.ActivationData;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.shadowed.javax.annotation.Nullable;
import com.sekwah.advancedportals.core.util.InfoLogger;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.services.PlayerDataServices;
import com.sekwah.advancedportals.core.warphandler.Tag;

public class CooldownTag implements Tag.Activation, Tag.Creation
{
    @Inject
    PlayerDataServices playerDataServices;
    @Inject
    ConfigRepository configRepository;
    @Inject
    private InfoLogger infoLogger;
    public static String TAG_NAME;
    private final Tag.TagType[] tagTypes;
    
    public CooldownTag() {
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL };
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return CooldownTag.TAG_NAME;
    }
    
    @Nullable
    @Override
    public String[] getAliases() {
        return null;
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.cooldown.description");
    }
    
    @Override
    public boolean preActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        final PlayerData playerData = this.playerDataServices.getPlayerData(player);
        if (!(target instanceof AdvancedPortal)) {
            return false;
        }
        final AdvancedPortal portal = (AdvancedPortal)target;
        final String portalName = portal.getName();
        if (playerData.hasPortalCooldown(portalName)) {
            final int cooldown = (int)Math.ceil(playerData.getPortalCooldownLeft(portalName) / 1000.0);
            player.sendMessage(Lang.translateInsertVariables("portal.cooldown.individual", cooldown, Lang.translate((cooldown == 1) ? "time.second" : "time.seconds")));
            if (this.configRepository.playFailSound()) {
                player.playSound("block.portal.travel", 0.05f, new Random().nextFloat() * 0.4f + 0.8f);
            }
            return false;
        }
        return true;
    }
    
    @Override
    public void postActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        if (activationData.hasActivated() && target instanceof AdvancedPortal) {
            final AdvancedPortal portal = (AdvancedPortal)target;
            final PlayerData playerData = this.playerDataServices.getPlayerData(player);
            try {
                playerData.setPortalCooldown(portal.getName(), Integer.parseInt(argData[0]) * 1000);
            }
            catch (final NumberFormatException e) {
                this.infoLogger.warning("Cooldown tag failed to set cooldown for portal: " + portal.getName() + " with value: " + argData[0]);
            }
        }
    }
    
    @Override
    public boolean activated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        return true;
    }
    
    @Override
    public boolean created(final TagTarget target, final PlayerContainer player, final String[] argData) {
        try {
            Integer.parseInt(argData[0]);
        }
        catch (final NumberFormatException e) {
            player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.cooldown.fail"));
            return false;
        }
        return true;
    }
    
    @Override
    public void destroyed(final TagTarget target, final PlayerContainer player, final String[] argData) {
    }
    
    static {
        CooldownTag.TAG_NAME = "cooldown";
    }
}
