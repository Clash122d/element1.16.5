// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public enum MappingFlag
{
    NEEDS_MULTIPLE_PASSES, 
    NEEDS_HEADER_METADATA, 
    NEEDS_METADATA_UNIQUENESS, 
    NEEDS_ELEMENT_UNIQUENESS, 
    NEEDS_SRC_FIELD_DESC, 
    NEEDS_SRC_METHOD_DESC, 
    NEEDS_DST_FIELD_DESC, 
    NEEDS_DST_METHOD_DESC;
    
    public static final Set<MappingFlag> NONE;
    
    static {
        NONE = Collections.unmodifiableSet((Set<? extends MappingFlag>)EnumSet.noneOf(MappingFlag.class));
    }
}
