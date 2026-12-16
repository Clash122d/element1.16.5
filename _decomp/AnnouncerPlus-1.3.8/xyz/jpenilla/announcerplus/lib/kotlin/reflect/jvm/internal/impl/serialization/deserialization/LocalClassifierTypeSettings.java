// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;

public interface LocalClassifierTypeSettings
{
    @Nullable
    SimpleType getReplacementTypeForLocalClassifiers();
    
    public static final class Default implements LocalClassifierTypeSettings
    {
        @NotNull
        public static final Default INSTANCE;
        
        private Default() {
        }
        
        @Nullable
        @Override
        public SimpleType getReplacementTypeForLocalClassifiers() {
            return null;
        }
        
        static {
            INSTANCE = new Default();
        }
    }
}
