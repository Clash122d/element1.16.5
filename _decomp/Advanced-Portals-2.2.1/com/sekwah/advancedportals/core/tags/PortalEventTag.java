// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

import com.sekwah.advancedportals.core.warphandler.Tag.DenyBehavior;
import java.util.List;
import com.sekwah.advancedportals.core.warphandler.TriggerType;
import java.util.Objects;
import com.sekwah.advancedportals.core.connector.containers.GameMode;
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

public class PortalEventTag implements Tag.Activation, Tag.AutoComplete, Tag.DenyBehavior, Tag.OrderPriority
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
    
    public PortalEventTag() {
        this.aliases = new String[] { "delayed" };
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL };
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return PortalEventTag.TAG_NAME;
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
        return player.getGameMode() == GameMode.CREATIVE || !Objects.equals(argData[0], "true") || activeData.getTriggerType() == TriggerType.PORTAL;
    }
    
    @Override
    public void postActivated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
    }
    
    @Override
    public boolean activated(final TagTarget target, final PlayerContainer player, final ActivationData activationData, final String[] argData) {
        return true;
    }
    
    @Nullable
    @Override
    public List<String> autoComplete(final String argData) {
        return List.of("true", "false");
    }
    
    @Override
    public Behaviour getDenyBehavior() {
        return Behaviour.SILENT;
    }
    
    @Override
    public Tag.Priority getPriority() {
        return Tag.Priority.HIGHEST;
    }
    
    static {
        PortalEventTag.TAG_NAME = "portalEvent";
    }
}
