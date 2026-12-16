// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import java.util.List;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.connector.containers.ServerContainer;
import com.sekwah.advancedportals.core.warphandler.Tag;

public class TriggerBlockTag implements Tag.AutoComplete, Tag.Split, Tag.Creation
{
    @Inject
    private ServerContainer serverContainer;
    public static final String TAG_NAME = "triggerblock";
    private final Tag.TagType[] tagTypes;
    
    public TriggerBlockTag() {
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL };
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return "triggerblock";
    }
    
    @Override
    public String[] getAliases() {
        return null;
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.triggerblock.description");
    }
    
    @Override
    public List<String> autoComplete(final String argData) {
        final List<String> triggerBlocks = this.serverContainer.getCommonTriggerBlocks().stream().filter(block -> block.contains(argData)).toList();
        if (triggerBlocks.isEmpty()) {
            return this.serverContainer.getAllTriggerBlocks();
        }
        return triggerBlocks;
    }
    
    @Override
    public boolean created(final TagTarget target, final PlayerContainer player, final String[] argData) {
        for (int i = 0; i < argData.length; ++i) {
            final String material = this.serverContainer.matchMaterialName(argData[i]);
            if (material == null || !this.isValidMaterial(material)) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.triggerblock.error.invalidmaterial"));
                return false;
            }
            argData[i] = material;
        }
        return true;
    }
    
    @Override
    public void destroyed(final TagTarget target, final PlayerContainer player, final String[] argData) {
    }
    
    private boolean isValidMaterial(final String material) {
        return this.serverContainer.getAllTriggerBlocks().stream().anyMatch(validMaterial -> validMaterial.equalsIgnoreCase(material));
    }
}
