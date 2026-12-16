// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.incremental.components;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;

public enum ScopeKind
{
    PACKAGE, 
    CLASSIFIER;
    
    private static final /* synthetic */ ScopeKind[] $VALUES;
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ScopeKind.$VALUES);
    }
}
