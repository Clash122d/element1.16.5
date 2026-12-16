// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;

@SourceDebugExtension({ "SMAP\nErasedOverridabilityCondition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErasedOverridabilityCondition.kt\norg/jetbrains/kotlin/load/java/ErasedOverridabilityCondition\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,63:1\n1251#2,2:64\n*S KotlinDebug\n*F\n+ 1 ErasedOverridabilityCondition.kt\norg/jetbrains/kotlin/load/java/ErasedOverridabilityCondition\n*L\n44#1:64,2\n*E\n" })
public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition
{
    @NotNull
    @Override
    public Result isOverridable(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, @Nullable final ClassDescriptor subClassDescriptor) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof JavaMethodDescriptor) {
            final List<TypeParameterDescriptor> typeParameters = ((JavaMethodDescriptor)subDescriptor).getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            if (typeParameters.isEmpty()) {
                final OverridingUtil.OverrideCompatibilityInfo basicOverridabilityProblem = OverridingUtil.getBasicOverridabilityProblem(superDescriptor, subDescriptor);
                final OverridingUtil.OverrideCompatibilityInfo.Result basicOverridability = (basicOverridabilityProblem != null) ? basicOverridabilityProblem.getResult() : null;
                if (basicOverridability != null) {
                    return Result.UNKNOWN;
                }
                final List<ValueParameterDescriptor> valueParameters = ((JavaMethodDescriptor)subDescriptor).getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
                final Sequence<Object> map = SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable<?>)valueParameters), (Function1<? super Object, ?>)ErasedOverridabilityCondition$$Lambda$0.INSTANCE);
                final KotlinType returnType = ((JavaMethodDescriptor)subDescriptor).getReturnType();
                Intrinsics.checkNotNull(returnType);
                final Sequence<KotlinType> plus = SequencesKt___SequencesKt.plus((Sequence<? extends KotlinType>)map, returnType);
                final ReceiverParameterDescriptor extensionReceiverParameter = ((JavaMethodDescriptor)subDescriptor).getExtensionReceiverParameter();
                final Sequence $this$any$iv;
                final Sequence signatureTypes = $this$any$iv = SequencesKt___SequencesKt.plus((Sequence<?>)plus, (Iterable<?>)CollectionsKt__CollectionsKt.listOfNotNull((extensionReceiverParameter != null) ? extensionReceiverParameter.getType() : null));
                final int $i$f$any = 0;
                while (true) {
                    for (final Object element$iv : $this$any$iv) {
                        final KotlinType it = (KotlinType)element$iv;
                        final int n = 0;
                        if (!it.getArguments().isEmpty() && !(it.unwrap() instanceof RawTypeImpl)) {
                            final boolean b = true;
                            if (b) {
                                return Result.UNKNOWN;
                            }
                            final CallableDescriptor callableDescriptor = superDescriptor.substitute(new RawSubstitution(null, 1, null).buildSubstitutor());
                            if (callableDescriptor == null) {
                                return Result.UNKNOWN;
                            }
                            CallableDescriptor erasedSuper = callableDescriptor;
                            if (erasedSuper instanceof SimpleFunctionDescriptor) {
                                final List<TypeParameterDescriptor> typeParameters2 = erasedSuper.getTypeParameters();
                                Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
                                if (!typeParameters2.isEmpty()) {
                                    final SimpleFunctionDescriptor build = (SimpleFunctionDescriptor)((SimpleFunctionDescriptor)erasedSuper).newCopyBuilder().setTypeParameters(CollectionsKt__CollectionsKt.emptyList()).build();
                                    Intrinsics.checkNotNull(build);
                                    erasedSuper = build;
                                }
                            }
                            final OverridingUtil.OverrideCompatibilityInfo.Result result = OverridingUtil.DEFAULT.isOverridableByWithoutExternalConditions(erasedSuper, subDescriptor, false).getResult();
                            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                            final OverridingUtil.OverrideCompatibilityInfo.Result overridabilityResult = result;
                            return (WhenMappings.$EnumSwitchMapping$0[overridabilityResult.ordinal()] == 1) ? Result.OVERRIDABLE : Result.UNKNOWN;
                        }
                    }
                    final boolean b = false;
                    continue;
                }
            }
        }
        return Result.UNKNOWN;
    }
    
    @NotNull
    @Override
    public Contract getContract() {
        return Contract.SUCCESS_ONLY;
    }
    
    private static final KotlinType isOverridable$lambda$0(final ValueParameterDescriptor it) {
        return it.getType();
    }
}
