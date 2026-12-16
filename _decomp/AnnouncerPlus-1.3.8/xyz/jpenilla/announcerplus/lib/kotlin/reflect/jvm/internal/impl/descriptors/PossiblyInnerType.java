// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class PossiblyInnerType
{
    @NotNull
    private final ClassifierDescriptorWithTypeParameters classifierDescriptor;
    @NotNull
    private final List<TypeProjection> arguments;
    @Nullable
    private final PossiblyInnerType outerType;
    
    public PossiblyInnerType(@NotNull final ClassifierDescriptorWithTypeParameters classifierDescriptor, @NotNull final List<? extends TypeProjection> arguments, @Nullable final PossiblyInnerType outerType) {
        Intrinsics.checkNotNullParameter(classifierDescriptor, "classifierDescriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.classifierDescriptor = classifierDescriptor;
        this.arguments = (List<TypeProjection>)arguments;
        this.outerType = outerType;
    }
    
    @NotNull
    public final ClassifierDescriptorWithTypeParameters getClassifierDescriptor() {
        return this.classifierDescriptor;
    }
    
    @NotNull
    public final List<TypeProjection> getArguments() {
        return this.arguments;
    }
    
    @Nullable
    public final PossiblyInnerType getOuterType() {
        return this.outerType;
    }
}
