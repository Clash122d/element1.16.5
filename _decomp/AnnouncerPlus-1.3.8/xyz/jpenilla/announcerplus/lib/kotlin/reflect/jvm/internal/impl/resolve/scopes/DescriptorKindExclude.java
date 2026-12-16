// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import org.jetbrains.annotations.NotNull;

public abstract class DescriptorKindExclude
{
    public abstract int getFullyExcludedDescriptorKinds();
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
    
    public static final class NonExtensions extends DescriptorKindExclude
    {
        @NotNull
        public static final NonExtensions INSTANCE;
        private static final int fullyExcludedDescriptorKinds;
        
        private NonExtensions() {
        }
        
        @Override
        public int getFullyExcludedDescriptorKinds() {
            return NonExtensions.fullyExcludedDescriptorKinds;
        }
        
        static {
            INSTANCE = new NonExtensions();
            fullyExcludedDescriptorKinds = (DescriptorKindFilter.Companion.getALL_KINDS_MASK() & ~(DescriptorKindFilter.Companion.getFUNCTIONS_MASK() | DescriptorKindFilter.Companion.getVARIABLES_MASK()));
        }
    }
    
    public static final class TopLevelPackages extends DescriptorKindExclude
    {
        @NotNull
        public static final TopLevelPackages INSTANCE;
        
        private TopLevelPackages() {
        }
        
        @Override
        public int getFullyExcludedDescriptorKinds() {
            return 0;
        }
        
        static {
            INSTANCE = new TopLevelPackages();
        }
    }
}
