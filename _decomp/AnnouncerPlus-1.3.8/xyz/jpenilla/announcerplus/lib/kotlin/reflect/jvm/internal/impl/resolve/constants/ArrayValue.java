// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.List;

public class ArrayValue extends ConstantValue<List<? extends ConstantValue<?>>>
{
    @NotNull
    private final Function1<ModuleDescriptor, KotlinType> computeType;
    
    public ArrayValue(@NotNull final List<? extends ConstantValue<?>> value, @NotNull final Function1<? super ModuleDescriptor, ? extends KotlinType> computeType) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(computeType, "computeType");
        super(value);
        this.computeType = (Function1<ModuleDescriptor, KotlinType>)computeType;
    }
    
    @NotNull
    @Override
    public KotlinType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        final KotlinType invoke = this.computeType.invoke(module);
        final KotlinType type = invoke;
        final int n = 0;
        final boolean b = KotlinBuiltIns.isArray(type) || KotlinBuiltIns.isPrimitiveArray(type) || KotlinBuiltIns.isUnsignedArrayType(type);
        if (_Assertions.ENABLED && !b) {
            final int n2 = 0;
            throw new AssertionError((Object)("Type should be an array, but was " + type + ": " + ((ConstantValue<Object>)this).getValue()));
        }
        return invoke;
    }
}
