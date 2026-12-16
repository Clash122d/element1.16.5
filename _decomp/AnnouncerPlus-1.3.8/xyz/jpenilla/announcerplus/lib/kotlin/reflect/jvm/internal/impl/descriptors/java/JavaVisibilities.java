// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.java;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import org.jetbrains.annotations.NotNull;

public final class JavaVisibilities
{
    @NotNull
    public static final JavaVisibilities INSTANCE;
    
    private JavaVisibilities() {
    }
    
    static {
        INSTANCE = new JavaVisibilities();
    }
    
    public static final class PackageVisibility extends Visibility
    {
        @NotNull
        public static final PackageVisibility INSTANCE;
        
        private PackageVisibility() {
            super("package", false);
        }
        
        @Nullable
        @Override
        public Integer compareTo(@NotNull final Visibility visibility) {
            Intrinsics.checkNotNullParameter(visibility, "visibility");
            if (this == visibility) {
                return 0;
            }
            if (Visibilities.INSTANCE.isPrivate(visibility)) {
                return 1;
            }
            return -1;
        }
        
        @NotNull
        @Override
        public Visibility normalize() {
            return Visibilities.Protected.INSTANCE;
        }
        
        @NotNull
        @Override
        public String getInternalDisplayName() {
            return "public/*package*/";
        }
        
        static {
            INSTANCE = new PackageVisibility();
        }
    }
    
    public static final class ProtectedStaticVisibility extends Visibility
    {
        @NotNull
        public static final ProtectedStaticVisibility INSTANCE;
        
        private ProtectedStaticVisibility() {
            super("protected_static", true);
        }
        
        @NotNull
        @Override
        public Visibility normalize() {
            return Visibilities.Protected.INSTANCE;
        }
        
        @NotNull
        @Override
        public String getInternalDisplayName() {
            return "protected/*protected static*/";
        }
        
        static {
            INSTANCE = new ProtectedStaticVisibility();
        }
    }
    
    public static final class ProtectedAndPackage extends Visibility
    {
        @NotNull
        public static final ProtectedAndPackage INSTANCE;
        
        private ProtectedAndPackage() {
            super("protected_and_package", true);
        }
        
        @Nullable
        @Override
        public Integer compareTo(@NotNull final Visibility visibility) {
            Intrinsics.checkNotNullParameter(visibility, "visibility");
            if (Intrinsics.areEqual(this, visibility)) {
                return 0;
            }
            if (visibility == Visibilities.Internal.INSTANCE) {
                return null;
            }
            return Visibilities.INSTANCE.isPrivate(visibility) ? Integer.valueOf(1) : Integer.valueOf(-1);
        }
        
        @NotNull
        @Override
        public Visibility normalize() {
            return Visibilities.Protected.INSTANCE;
        }
        
        @NotNull
        @Override
        public String getInternalDisplayName() {
            return "protected/*protected and package*/";
        }
        
        static {
            INSTANCE = new ProtectedAndPackage();
        }
    }
}
