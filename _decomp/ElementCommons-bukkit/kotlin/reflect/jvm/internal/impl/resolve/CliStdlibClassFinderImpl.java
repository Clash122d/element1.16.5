// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;

final class CliStdlibClassFinderImpl implements StdlibClassFinder
{
    @NotNull
    public static final CliStdlibClassFinderImpl INSTANCE;
    
    private CliStdlibClassFinderImpl() {
    }
    
    @Nullable
    @Override
    public ClassDescriptor findEnumEntriesClass(@NotNull final ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        return FindClassInModuleKt.findClassAcrossModuleDependencies(moduleDescriptor, StandardClassIds.INSTANCE.getEnumEntries());
    }
    
    static {
        INSTANCE = new CliStdlibClassFinderImpl();
    }
}
