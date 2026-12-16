// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import org.jetbrains.annotations.NotNull;

public interface JavaResolverSettings
{
    @NotNull
    public static final Companion Companion = JavaResolverSettings.Companion.$$INSTANCE;
    
    boolean getCorrectNullabilityForNotNullTypeParameter();
    
    boolean getTypeEnhancementImprovementsInStrictMode();
    
    boolean getIgnoreNullabilityForErasedValueParameters();
    
    boolean getEnhancePrimitiveArrays();
    
    public static final class Default implements JavaResolverSettings
    {
        @NotNull
        public static final Default INSTANCE;
        
        private Default() {
        }
        
        @Override
        public boolean getCorrectNullabilityForNotNullTypeParameter() {
            return false;
        }
        
        @Override
        public boolean getTypeEnhancementImprovementsInStrictMode() {
            return false;
        }
        
        @Override
        public boolean getIgnoreNullabilityForErasedValueParameters() {
            return false;
        }
        
        @Override
        public boolean getEnhancePrimitiveArrays() {
            return false;
        }
        
        static {
            INSTANCE = new Default();
        }
    }
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        
        private Companion() {
        }
        
        static {
            $$INSTANCE = new Companion();
        }
    }
}
