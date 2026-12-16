// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class ConstUtilKt
{
    public static final boolean canBeUsedForConstVal(@NotNull final KotlinType $this$canBeUsedForConstVal) {
        Intrinsics.checkNotNullParameter($this$canBeUsedForConstVal, "<this>");
        return ((KotlinBuiltIns.isPrimitiveType($this$canBeUsedForConstVal) || UnsignedTypes.isUnsignedType($this$canBeUsedForConstVal)) && !TypeUtils.isNullableType($this$canBeUsedForConstVal)) || KotlinBuiltIns.isString($this$canBeUsedForConstVal);
    }
}
