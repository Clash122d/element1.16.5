// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface PackagePartProvider
{
    @NotNull
    List<String> findPackageParts(@NotNull final String p0);
    
    public static final class Empty implements PackagePartProvider
    {
        @NotNull
        public static final Empty INSTANCE;
        
        private Empty() {
        }
        
        @NotNull
        @Override
        public List<String> findPackageParts(@NotNull final String packageFqName) {
            Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        
        static {
            INSTANCE = new Empty();
        }
    }
}
