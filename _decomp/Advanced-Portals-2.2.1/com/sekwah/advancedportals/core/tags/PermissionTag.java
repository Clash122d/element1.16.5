// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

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

public class PermissionTag implements Tag.Activation
{
    @Inject
    PlayerDataServices playerDataServices;
    @Inject
    ConfigRepository configRepository;
    @Inject
    private InfoLogger infoLogger;
    public static String TAG_NAME;
    private final String[] aliases;
    private final Tag.TagType[] tagTypes;
    
    public PermissionTag() {
        this.aliases = new String[] { "perm" };
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL, Tag.TagType.DESTINATION };
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return PermissionTag.TAG_NAME;
    }
    
    @Nullable
    @Override
    public String[] getAliases() {
        return this.aliases;
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.permission.description");
    }
    
    @Override
    public boolean preActivated(final TagTarget target, final PlayerContainer player, final ActivationData activeData, final String[] argData) {
        String permission = argData[0];
        if (permission.startsWith("!")) {
            permission = permission.substring(1);
            if (player.hasPermission(permission)) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("portal.error.nopermission"));
                return false;
            }
            return true;
        }
        else {
            if (!player.hasPermission(argData[0])) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("portal.error.nopermission"));
                return false;
            }
            return true;
        }
    }
    
    @Override
    public void postActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
    }
    
    @Override
    public boolean activated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        return true;
    }
    
    static {
        PermissionTag.TAG_NAME = "permission";
    }
}
