// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class TypeEnhancementKt
{
    @NotNull
    private static final Annotations ENHANCED_NULLABILITY_ANNOTATIONS;
    @NotNull
    private static final EnhancedTypeAnnotations ENHANCED_MUTABILITY_ANNOTATIONS;
    
    public static final boolean hasEnhancedNullability(@NotNull final KotlinType $this$hasEnhancedNullability) {
        Intrinsics.checkNotNullParameter($this$hasEnhancedNullability, "<this>");
        return TypeEnhancementUtilsKt.hasEnhancedNullability(SimpleClassicTypeSystemContext.INSTANCE, $this$hasEnhancedNullability);
    }
    
    private static final Annotations compositeAnnotationsOrSingle(final List<? extends Annotations> $this$compositeAnnotationsOrSingle) {
        return switch ($this$compositeAnnotationsOrSingle.size()) {
            case 0 -> throw new IllegalStateException("At least one Annotations object expected".toString());
            case 1 -> CollectionsKt___CollectionsKt.single($this$compositeAnnotationsOrSingle);
            default -> new CompositeAnnotations(CollectionsKt___CollectionsKt.toList((Iterable<? extends Annotations>)$this$compositeAnnotationsOrSingle));
        };
    }
    
    private static final ClassifierDescriptor enhanceMutability(final ClassifierDescriptor $this$enhanceMutability, final JavaTypeQualifiers qualifiers, final TypeComponentPosition position) {
        final JavaToKotlinClassMapper mapper = JavaToKotlinClassMapper.INSTANCE;
        return TypeComponentPositionKt.shouldEnhance(position) ? (($this$enhanceMutability instanceof ClassDescriptor) ? ((qualifiers.getMutability() == MutabilityQualifier.READ_ONLY && position == TypeComponentPosition.FLEXIBLE_LOWER && mapper.isMutable((ClassDescriptor)$this$enhanceMutability)) ? mapper.convertMutableToReadOnly((ClassDescriptor)$this$enhanceMutability) : ((qualifiers.getMutability() == MutabilityQualifier.MUTABLE && position == TypeComponentPosition.FLEXIBLE_UPPER && mapper.isReadOnly((ClassDescriptor)$this$enhanceMutability)) ? ((ClassifierDescriptor)mapper.convertReadOnlyToMutable((ClassDescriptor)$this$enhanceMutability)) : null)) : null) : null;
    }
    
    private static final Boolean getEnhancedNullability(final JavaTypeQualifiers qualifiers, final TypeComponentPosition position) {
        if (!TypeComponentPositionKt.shouldEnhance(position)) {
            return null;
        }
        final NullabilityQualifier nullability = qualifiers.getNullability();
        return switch ((nullability == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[nullability.ordinal()]) {
            case 1 -> true;
            case 2 -> false;
            default -> null;
        };
    }
    
    @NotNull
    public static final Annotations getENHANCED_NULLABILITY_ANNOTATIONS() {
        return TypeEnhancementKt.ENHANCED_NULLABILITY_ANNOTATIONS;
    }
    
    static {
        final FqName enhanced_NULLABILITY_ANNOTATION = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(enhanced_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        ENHANCED_NULLABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(enhanced_NULLABILITY_ANNOTATION);
        final FqName enhanced_MUTABILITY_ANNOTATION = JvmAnnotationNames.ENHANCED_MUTABILITY_ANNOTATION;
        Intrinsics.checkNotNullExpressionValue(enhanced_MUTABILITY_ANNOTATION, "ENHANCED_MUTABILITY_ANNOTATION");
        ENHANCED_MUTABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(enhanced_MUTABILITY_ANNOTATION);
    }
}
