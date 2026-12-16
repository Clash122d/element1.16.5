// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class TypedArrayValue extends ArrayValue
{
    @NotNull
    private final KotlinType type;
    
    public TypedArrayValue(@NotNull final List<? extends ConstantValue<?>> value, @NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        super(value, new TypedArrayValue$$Lambda$0(type));
        this.type = type;
    }
    
    @NotNull
    public final KotlinType getType() {
        return this.type;
    }
    
    private static final KotlinType _init_$lambda$0(final KotlinType $type, final ModuleDescriptor it) {
        Intrinsics.checkNotNullParameter($type, "$type");
        Intrinsics.checkNotNullParameter(it, "it");
        return $type;
    }
}
