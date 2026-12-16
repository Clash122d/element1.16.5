// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public interface DeserializationConfiguration
{
    @Nullable
    BinaryVersion getBinaryVersion();
    
    boolean getSkipMetadataVersionCheck();
    
    boolean getSkipPrereleaseCheck();
    
    boolean getReportErrorsOnPreReleaseDependencies();
    
    boolean getAllowUnstableDependencies();
    
    boolean getTypeAliasesAllowed();
    
    boolean getPreserveDeclarationsOrdering();
    
    public static final class Default implements DeserializationConfiguration
    {
        @NotNull
        public static final Default INSTANCE;
        
        private Default() {
        }
        
        static {
            INSTANCE = new Default();
        }
        
        @Nullable
        @Override
        public BinaryVersion getBinaryVersion() {
            return null;
        }
        
        @Override
        public boolean getSkipMetadataVersionCheck() {
            return false;
        }
        
        @Override
        public boolean getSkipPrereleaseCheck() {
            return false;
        }
        
        @Override
        public boolean getReportErrorsOnPreReleaseDependencies() {
            return false;
        }
        
        @Override
        public boolean getAllowUnstableDependencies() {
            return false;
        }
        
        @Override
        public boolean getTypeAliasesAllowed() {
            return true;
        }
        
        @Override
        public boolean getPreserveDeclarationsOrdering() {
            return false;
        }
    }
}
