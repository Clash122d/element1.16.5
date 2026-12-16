// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;

public enum NoLookupLocation implements LookupLocation
{
    FROM_IDE, 
    FROM_BACKEND, 
    FROM_TEST, 
    FROM_BUILTINS, 
    WHEN_CHECK_DECLARATION_CONFLICTS, 
    WHEN_CHECK_OVERRIDES, 
    FOR_SCRIPT, 
    FROM_REFLECTION, 
    WHEN_RESOLVE_DECLARATION, 
    WHEN_GET_DECLARATION_SCOPE, 
    WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS, 
    FOR_ALREADY_TRACKED, 
    WHEN_GET_ALL_DESCRIPTORS, 
    WHEN_TYPING, 
    WHEN_GET_SUPER_MEMBERS, 
    FOR_NON_TRACKED_SCOPE, 
    FROM_SYNTHETIC_SCOPE, 
    FROM_DESERIALIZATION, 
    FROM_JAVA_LOADER, 
    WHEN_GET_LOCAL_VARIABLE, 
    WHEN_FIND_BY_FQNAME, 
    WHEN_GET_COMPANION_OBJECT, 
    FOR_DEFAULT_IMPORTS;
    
    private static final /* synthetic */ NoLookupLocation[] $VALUES;
    
    @Nullable
    @Override
    public LocationInfo getLocation() {
        return null;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])NoLookupLocation.$VALUES);
    }
}
