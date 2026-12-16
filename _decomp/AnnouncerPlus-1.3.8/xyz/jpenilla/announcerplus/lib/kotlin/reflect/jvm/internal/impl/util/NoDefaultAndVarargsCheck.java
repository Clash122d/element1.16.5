// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nmodifierChecks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/NoDefaultAndVarargsCheck\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n1734#2,3:265\n*S KotlinDebug\n*F\n+ 1 modifierChecks.kt\norg/jetbrains/kotlin/util/NoDefaultAndVarargsCheck\n*L\n105#1:265,3\n*E\n" })
final class NoDefaultAndVarargsCheck implements Check
{
    @NotNull
    public static final NoDefaultAndVarargsCheck INSTANCE;
    @NotNull
    private static final String description;
    
    private NoDefaultAndVarargsCheck() {
    }
    
    @NotNull
    @Override
    public String getDescription() {
        return NoDefaultAndVarargsCheck.description;
    }
    
    @Override
    public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        final List<ValueParameterDescriptor> valueParameters = functionDescriptor.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        final Iterable $this$all$iv = valueParameters;
        final int $i$f$all = 0;
        boolean b;
        if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
            b = true;
        }
        else {
            for (final Object element$iv : $this$all$iv) {
                final ValueParameterDescriptor it = (ValueParameterDescriptor)element$iv;
                final int n = 0;
                Intrinsics.checkNotNull(it);
                if (DescriptorUtilsKt.declaresOrInheritsDefaultValue(it) || it.getVarargElementType() != null) {
                    b = false;
                    return b;
                }
            }
            b = true;
        }
        return b;
    }
    
    @Nullable
    @Override
    public String invoke(@NotNull final FunctionDescriptor functionDescriptor) {
        return DefaultImpls.invoke(this, functionDescriptor);
    }
    
    static {
        INSTANCE = new NoDefaultAndVarargsCheck();
        description = "should not have varargs or parameters with default values";
    }
}
