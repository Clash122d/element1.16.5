// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.tags;

import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import com.sekwah.advancedportals.core.registry.TagTarget;
import java.util.List;
import com.sekwah.advancedportals.core.util.Lang;
import com.sekwah.advancedportals.core.warphandler.Tag;

public class NameTag implements Tag.AutoComplete, Tag.Creation
{
    public static String TAG_NAME;
    private final Tag.TagType[] tagTypes;
    
    public NameTag() {
        this.tagTypes = new Tag.TagType[] { Tag.TagType.PORTAL, Tag.TagType.DESTINATION };
    }
    
    @Override
    public Tag.TagType[] getTagTypes() {
        return this.tagTypes;
    }
    
    @Override
    public String getName() {
        return NameTag.TAG_NAME;
    }
    
    @Override
    public String[] getAliases() {
        return null;
    }
    
    @Override
    public String description() {
        return Lang.translate("tag.name.description");
    }
    
    @Override
    public List<String> autoComplete(final String argData) {
        return null;
    }
    
    @Override
    public boolean created(final TagTarget target, final PlayerContainer player, final String[] argData) {
        if (argData.length > 0) {
            final String name = argData[0];
            if (name.contains(" ")) {
                player.sendMessage(Lang.getNegativePrefix() + Lang.translate("tag.name.error.nospaces"));
                return false;
            }
        }
        return true;
    }
    
    @Override
    public void destroyed(final TagTarget target, final PlayerContainer player, final String[] argData) {
    }
    
    static {
        NameTag.TAG_NAME = "name";
    }
}
