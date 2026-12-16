// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;

public final class StdlibClassFinderKt
{
    @NotNull
    private static final ModuleCapability<StdlibClassFinder> STDLIB_CLASS_FINDER_CAPABILITY;
    
    @NotNull
    public static final StdlibClassFinder getStdlibClassFinder(@NotNull final ModuleDescriptor $this$getStdlibClassFinder) {
        Intrinsics.checkNotNullParameter($this$getStdlibClassFinder, "<this>");
        StdlibClassFinder stdlibClassFinder;
        if ((stdlibClassFinder = $this$getStdlibClassFinder.getCapability(StdlibClassFinderKt.STDLIB_CLASS_FINDER_CAPABILITY)) == null) {
            stdlibClassFinder = CliStdlibClassFinderImpl.INSTANCE;
        }
        return stdlibClassFinder;
    }
    
    static {
        STDLIB_CLASS_FINDER_CAPABILITY = new ModuleCapability<StdlibClassFinder>("StdlibClassFinder");
    }
}
