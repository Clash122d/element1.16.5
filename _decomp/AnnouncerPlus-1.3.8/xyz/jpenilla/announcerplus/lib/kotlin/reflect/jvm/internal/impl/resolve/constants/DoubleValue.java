// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class DoubleValue extends ConstantValue<Double>
{
    public DoubleValue(final double value) {
        super(value);
    }
    
    @NotNull
    @Override
    public SimpleType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        final SimpleType doubleType = module.getBuiltIns().getDoubleType();
        Intrinsics.checkNotNullExpressionValue(doubleType, "getDoubleType(...)");
        return doubleType;
    }
    
    @NotNull
    @Override
    public String toString() {
        return ((ConstantValue<Number>)this).getValue().doubleValue() + ".toDouble()";
    }
}
