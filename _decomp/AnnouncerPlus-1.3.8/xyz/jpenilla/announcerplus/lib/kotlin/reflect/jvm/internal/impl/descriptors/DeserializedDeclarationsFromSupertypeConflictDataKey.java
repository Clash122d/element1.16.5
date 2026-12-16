// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

public final class DeserializedDeclarationsFromSupertypeConflictDataKey implements CallableDescriptor.UserDataKey<CallableMemberDescriptor>
{
    @NotNull
    public static final DeserializedDeclarationsFromSupertypeConflictDataKey INSTANCE;
    
    private DeserializedDeclarationsFromSupertypeConflictDataKey() {
    }
    
    static {
        INSTANCE = new DeserializedDeclarationsFromSupertypeConflictDataKey();
    }
}
