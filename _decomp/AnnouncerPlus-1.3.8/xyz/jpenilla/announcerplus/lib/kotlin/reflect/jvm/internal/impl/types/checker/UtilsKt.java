// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.Collection;
import java.util.ArrayDeque;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\norg/jetbrains/kotlin/types/checker/UtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1755#2,3:109\n*S KotlinDebug\n*F\n+ 1 utils.kt\norg/jetbrains/kotlin/types/checker/UtilsKt\n*L\n51#1:109,3\n*E\n" })
public final class UtilsKt
{
    @Nullable
    public static final KotlinType findCorrespondingSupertype(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype, @NotNull final TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        Intrinsics.checkNotNullParameter(supertype, "supertype");
        Intrinsics.checkNotNullParameter(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        final ArrayDeque queue = new ArrayDeque();
        queue.add(new SubtypePathNode(subtype, null));
        final TypeConstructor supertypeConstructor = supertype.getConstructor();
        while (!queue.isEmpty()) {
            final SubtypePathNode lastPathNode = queue.poll();
            final KotlinType currentSubtype = lastPathNode.getType();
            final TypeConstructor constructor = currentSubtype.getConstructor();
            if (typeCheckingProcedureCallbacks.assertEqualTypeConstructors(constructor, supertypeConstructor)) {
                KotlinType substituted = currentSubtype;
                boolean isAnyMarkedNullable = currentSubtype.isMarkedNullable();
                for (SubtypePathNode currentPathNode = lastPathNode.getPrevious(); currentPathNode != null; currentPathNode = currentPathNode.getPrevious()) {
                    final KotlinType currentType = currentPathNode.getType();
                    final Iterable $this$any$iv = currentType.getArguments();
                    final int $i$f$any = 0;
                    boolean b = false;
                    Label_0221: {
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                            b = false;
                        }
                        else {
                            for (final Object element$iv : $this$any$iv) {
                                final TypeProjection it = (TypeProjection)element$iv;
                                final int n = 0;
                                if (it.getProjectionKind() != Variance.INVARIANT) {
                                    b = true;
                                    break Label_0221;
                                }
                            }
                            b = false;
                        }
                    }
                    KotlinType approximate;
                    if (b) {
                        final KotlinType safeSubstitute = CapturedTypeConstructorKt.wrapWithCapturingSubstitution$default(TypeConstructorSubstitution.Companion.create(currentType), false, 1, null).buildSubstitutor().safeSubstitute(substituted, Variance.INVARIANT);
                        Intrinsics.checkNotNullExpressionValue(safeSubstitute, "safeSubstitute(...)");
                        approximate = approximate(safeSubstitute);
                    }
                    else {
                        final KotlinType safeSubstitute2 = TypeConstructorSubstitution.Companion.create(currentType).buildSubstitutor().safeSubstitute(substituted, Variance.INVARIANT);
                        Intrinsics.checkNotNull(safeSubstitute2);
                        approximate = safeSubstitute2;
                    }
                    substituted = approximate;
                    isAnyMarkedNullable = (isAnyMarkedNullable || currentType.isMarkedNullable());
                }
                final TypeConstructor substitutedConstructor = substituted.getConstructor();
                if (!typeCheckingProcedureCallbacks.assertEqualTypeConstructors(substitutedConstructor, supertypeConstructor)) {
                    throw new AssertionError((Object)("Type constructors should be equals!\nsubstitutedSuperType: " + debugInfo(substitutedConstructor) + ", \n\nsupertype: " + debugInfo(supertypeConstructor) + " \n" + typeCheckingProcedureCallbacks.assertEqualTypeConstructors(substitutedConstructor, supertypeConstructor)));
                }
                return TypeUtils.makeNullableAsSpecified(substituted, isAnyMarkedNullable);
            }
            else {
                for (final KotlinType immediateSupertype : constructor.getSupertypes()) {
                    final ArrayDeque arrayDeque = queue;
                    Intrinsics.checkNotNull(immediateSupertype);
                    arrayDeque.add(new SubtypePathNode(immediateSupertype, lastPathNode));
                }
            }
        }
        return null;
    }
    
    private static final KotlinType approximate(final KotlinType $this$approximate) {
        return CapturedTypeApproximationKt.approximateCapturedTypes($this$approximate).getUpper();
    }
    
    private static final String debugInfo(final TypeConstructor $this$debugInfo) {
        final StringBuilder $this$debugInfo_u24lambda_u241;
        final StringBuilder sb = $this$debugInfo_u24lambda_u241 = new StringBuilder();
        final int n = 0;
        debugInfo$lambda$1$unaryPlus("type: " + $this$debugInfo, $this$debugInfo_u24lambda_u241);
        debugInfo$lambda$1$unaryPlus("hashCode: " + $this$debugInfo.hashCode(), $this$debugInfo_u24lambda_u241);
        debugInfo$lambda$1$unaryPlus("javaClass: " + $this$debugInfo.getClass().getCanonicalName(), $this$debugInfo_u24lambda_u241);
        for (DeclarationDescriptor declarationDescriptor = $this$debugInfo.getDeclarationDescriptor(); declarationDescriptor != null; declarationDescriptor = declarationDescriptor.getContainingDeclaration()) {
            debugInfo$lambda$1$unaryPlus("fqName: " + DescriptorRenderer.FQ_NAMES_IN_TYPES.render(declarationDescriptor), $this$debugInfo_u24lambda_u241);
            debugInfo$lambda$1$unaryPlus("javaClass: " + declarationDescriptor.getClass().getCanonicalName(), $this$debugInfo_u24lambda_u241);
        }
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    private static final StringBuilder debugInfo$lambda$1$unaryPlus(final String $this$debugInfo_u24lambda_u241_u24unaryPlus, final StringBuilder $this_buildString) {
        Intrinsics.checkNotNullParameter($this$debugInfo_u24lambda_u241_u24unaryPlus, "<this>");
        final StringBuilder append = $this_buildString.append($this$debugInfo_u24lambda_u241_u24unaryPlus);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        final StringBuilder append2 = append.append('\n');
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        return append2;
    }
}
