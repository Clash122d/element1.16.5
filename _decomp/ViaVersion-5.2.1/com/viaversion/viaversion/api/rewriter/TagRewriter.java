// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.rewriter;

import com.viaversion.viaversion.api.minecraft.TagData;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.RegistryType;

public interface TagRewriter extends MappingDataListener
{
    void removeTags(final String p0);
    
    void removeTag(final RegistryType p0, final String p1);
    
    void renameTag(final RegistryType p0, final String p1, final String p2);
    
    void addEmptyTag(final RegistryType p0, final String p1);
    
    void addEmptyTags(final RegistryType p0, final String... p1);
    
    void addEntityTag(final String p0, final EntityType... p1);
    
    void addTag(final RegistryType p0, final String p1, final int... p2);
    
    void addTagRaw(final RegistryType p0, final String p1, final int... p2);
    
    List<TagData> getNewTags(final RegistryType p0);
    
    List<TagData> getOrComputeNewTags(final RegistryType p0);
}
