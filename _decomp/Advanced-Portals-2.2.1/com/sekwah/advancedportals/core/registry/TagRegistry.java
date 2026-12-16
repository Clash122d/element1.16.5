// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.registry;

import java.util.List;
import java.util.Collection;
import java.util.Collections;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import com.sekwah.advancedportals.core.warphandler.Tag;
import java.util.ArrayList;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;

public class TagRegistry
{
    @Inject
    AdvancedPortalsCore portalsCore;
    private final ArrayList<String> literalTags;
    private final ArrayList<Tag> tags;
    private final Map<String, Tag> tagMap;
    private final Map<String, Tag.Activation> activationTags;
    private final Map<String, Tag.Creation> creationTags;
    private final Map<String, Tag.TagStatus> statusTags;
    @Inject
    private AdvancedPortalsCore pluginCore;
    
    public TagRegistry() {
        this.literalTags = new ArrayList<String>();
        this.tags = new ArrayList<Tag>();
        this.tagMap = new HashMap<String, Tag>();
        this.activationTags = new HashMap<String, Tag.Activation>();
        this.creationTags = new HashMap<String, Tag.Creation>();
        this.statusTags = new HashMap<String, Tag.TagStatus>();
    }
    
    public Tag.Activation getActivationHandler(final String arg, final Tag.TagType targetType) {
        final Tag.Activation tag = this.activationTags.get(arg);
        if (tag != null && Arrays.asList(tag.getTagTypes()).contains(targetType)) {
            return tag;
        }
        return null;
    }
    
    public Tag.Creation getCreationHandler(final String arg) {
        return this.creationTags.get(arg);
    }
    
    public Tag.TagStatus getStatusHandler(final String arg) {
        return this.statusTags.get(arg);
    }
    
    public boolean registerTag(final Tag tag) {
        this.pluginCore.getModule().getInjector().injectMembers(tag);
        final String tagName = tag.getName();
        this.tags.add(tag);
        if (this.literalTags.contains(tagName)) {
            this.portalsCore.getInfoLogger().warning("A tag with the name " + tagName + " already exists.");
            return false;
        }
        final String[] aliases = tag.getAliases();
        this.literalTags.add(tagName);
        if (aliases != null) {
            for (String alias : aliases) {
                if (this.literalTags.contains(alias)) {
                    this.portalsCore.getInfoLogger().warning("A tag with the alias " + alias + " already exists.");
                    return false;
                }
            }
            Collections.addAll(this.literalTags, aliases);
        }
        if (tagName == null) {
            this.portalsCore.getInfoLogger().warning("A tag cannot be null.");
            return false;
        }
        this.tagMap.put(tagName, tag);
        if (tag instanceof final Tag.Activation tagActivation) {
            this.activationTags.put(tagName, tagActivation);
        }
        if (tag instanceof final Tag.TagStatus tagStatus) {
            this.statusTags.put(tagName, tagStatus);
        }
        if (tag instanceof final Tag.Creation tagCreation) {
            this.creationTags.put(tagName, tagCreation);
        }
        return true;
    }
    
    public Tag getTag(final String tagName) {
        return this.tagMap.get(tagName);
    }
    
    public List<Tag> getTags() {
        return new ArrayList<Tag>(this.tags);
    }
}
