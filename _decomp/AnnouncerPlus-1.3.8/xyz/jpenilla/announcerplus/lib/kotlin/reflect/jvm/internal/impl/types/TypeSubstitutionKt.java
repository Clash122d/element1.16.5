// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class TypeSubstitutionKt
{
    @JvmOverloads
    @NotNull
    public static final KotlinType replace(@NotNull final KotlinType $this$replace, @NotNull final List<? extends TypeProjection> newArguments, @NotNull final Annotations newAnnotations, @NotNull final List<? extends TypeProjection> newArgumentsForUpperBound) {
        Intrinsics.checkNotNullParameter($this$replace, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        Intrinsics.checkNotNullParameter(newArgumentsForUpperBound, "newArgumentsForUpperBound");
        if ((newArguments.isEmpty() || newArguments == $this$replace.getArguments()) && newAnnotations == $this$replace.getAnnotations()) {
            return $this$replace;
        }
        final TypeAttributes newAttributes = TypeAttributesKt.replaceAnnotations($this$replace.getAttributes(), (newAnnotations instanceof FilteredAnnotations && ((FilteredAnnotations)newAnnotations).isEmpty()) ? Annotations.Companion.getEMPTY() : newAnnotations);
        final UnwrappedType unwrapped = $this$replace.unwrap();
        KotlinType kotlinType;
        if (unwrapped instanceof FlexibleType) {
            kotlinType = KotlinTypeFactory.flexibleType(replace(((FlexibleType)unwrapped).getLowerBound(), newArguments, newAttributes), replace(((FlexibleType)unwrapped).getUpperBound(), newArgumentsForUpperBound, newAttributes));
        }
        else {
            if (!(unwrapped instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            kotlinType = replace((SimpleType)unwrapped, newArguments, newAttributes);
        }
        return kotlinType;
    }
    
    public static /* synthetic */ KotlinType replace$default(final KotlinType $this$replace, List arguments, Annotations annotations, List newArgumentsForUpperBound, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            arguments = $this$replace.getArguments();
        }
        if ((n & 0x2) != 0x0) {
            annotations = $this$replace.getAnnotations();
        }
        if ((n & 0x4) != 0x0) {
            newArgumentsForUpperBound = arguments;
        }
        return replace($this$replace, arguments, annotations, newArgumentsForUpperBound);
    }
    
    @JvmOverloads
    @NotNull
    public static final SimpleType replace(@NotNull final SimpleType $this$replace, @NotNull final List<? extends TypeProjection> newArguments, @NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter($this$replace, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        if (newArguments.isEmpty() && newAttributes == $this$replace.getAttributes()) {
            return $this$replace;
        }
        if (newArguments.isEmpty()) {
            return $this$replace.replaceAttributes(newAttributes);
        }
        if ($this$replace instanceof ErrorType) {
            return ((ErrorType)$this$replace).replaceArguments(newArguments);
        }
        return KotlinTypeFactory.simpleType$default(newAttributes, $this$replace.getConstructor(), newArguments, $this$replace.isMarkedNullable(), null, 16, null);
    }
    
    @NotNull
    public static final SimpleType asSimpleType(@NotNull final KotlinType $this$asSimpleType) {
        Intrinsics.checkNotNullParameter($this$asSimpleType, "<this>");
        final UnwrappedType unwrap = $this$asSimpleType.unwrap();
        final SimpleType simpleType = (unwrap instanceof SimpleType) ? ((SimpleType)unwrap) : null;
        if (simpleType == null) {
            throw new IllegalStateException(("This is should be simple type: " + $this$asSimpleType).toString());
        }
        return simpleType;
    }
    
    @JvmOverloads
    @NotNull
    public static final KotlinType replace(@NotNull final KotlinType $this$replace, @NotNull final List<? extends TypeProjection> newArguments, @NotNull final Annotations newAnnotations) {
        Intrinsics.checkNotNullParameter($this$replace, "<this>");
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        return replace$default($this$replace, newArguments, newAnnotations, null, 4, null);
    }
}
