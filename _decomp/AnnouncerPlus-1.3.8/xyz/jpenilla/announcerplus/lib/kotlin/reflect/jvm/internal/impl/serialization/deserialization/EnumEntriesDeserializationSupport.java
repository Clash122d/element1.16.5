// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface EnumEntriesDeserializationSupport
{
    @Nullable
    Boolean canSynthesizeEnumEntries();
    
    public static final class Default implements EnumEntriesDeserializationSupport
    {
        @NotNull
        public static final Default INSTANCE;
        
        private Default() {
        }
        
        @Nullable
        @Override
        public Boolean canSynthesizeEnumEntries() {
            return null;
        }
        
        static {
            INSTANCE = new Default();
        }
    }
}
