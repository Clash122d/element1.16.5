// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.NotNull;

public final class JvmEnumEntriesDeserializationSupport implements EnumEntriesDeserializationSupport
{
    @NotNull
    public static final JvmEnumEntriesDeserializationSupport INSTANCE;
    
    private JvmEnumEntriesDeserializationSupport() {
    }
    
    @NotNull
    @Override
    public Boolean canSynthesizeEnumEntries() {
        return true;
    }
    
    static {
        INSTANCE = new JvmEnumEntriesDeserializationSupport();
    }
}
