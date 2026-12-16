// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public interface ResolutionAnchorProvider
{
    @Nullable
    ModuleDescriptor getResolutionAnchor(@NotNull final ModuleDescriptor p0);
}
