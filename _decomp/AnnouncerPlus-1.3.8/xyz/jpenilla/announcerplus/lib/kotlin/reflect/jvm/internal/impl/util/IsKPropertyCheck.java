// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;

final class IsKPropertyCheck implements Check
{
    @NotNull
    public static final IsKPropertyCheck INSTANCE;
    @NotNull
    private static final String description;
    
    private IsKPropertyCheck() {
    }
    
    @NotNull
    @Override
    public String getDescription() {
        return IsKPropertyCheck.description;
    }
    
    @Override
    public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        final ValueParameterDescriptor secondParameter = functionDescriptor.getValueParameters().get(1);
        final ReflectionTypes.Companion companion = ReflectionTypes.Companion;
        Intrinsics.checkNotNull(secondParameter);
        final KotlinType kPropertyStarType = companion.createKPropertyStarType(DescriptorUtilsKt.getModule(secondParameter));
        boolean subtype;
        if (kPropertyStarType != null) {
            final KotlinType type = secondParameter.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            subtype = TypeUtilsKt.isSubtypeOf(kPropertyStarType, TypeUtilsKt.makeNotNullable(type));
        }
        else {
            subtype = false;
        }
        return subtype;
    }
    
    @Nullable
    @Override
    public String invoke(@NotNull final FunctionDescriptor functionDescriptor) {
        return DefaultImpls.invoke(this, functionDescriptor);
    }
    
    static {
        INSTANCE = new IsKPropertyCheck();
        description = "second parameter must be of type KProperty<*> or its supertype";
    }
}
