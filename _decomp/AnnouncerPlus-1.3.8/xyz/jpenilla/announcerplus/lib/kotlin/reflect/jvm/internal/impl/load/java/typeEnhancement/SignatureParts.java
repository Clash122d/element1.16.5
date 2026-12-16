// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

@SourceDebugExtension({ "SMAP\nsignatureEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 signatureEnhancement.kt\norg/jetbrains/kotlin/load/java/typeEnhancement/SignatureParts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n" })
final class SignatureParts extends AbstractSignatureParts<AnnotationDescriptor>
{
    @Nullable
    private final Annotated typeContainer;
    private final boolean isCovariant;
    @NotNull
    private final LazyJavaResolverContext containerContext;
    @NotNull
    private final AnnotationQualifierApplicabilityType containerApplicabilityType;
    private final boolean skipRawTypeArguments;
    
    public SignatureParts(@Nullable final Annotated typeContainer, final boolean isCovariant, @NotNull final LazyJavaResolverContext containerContext, @NotNull final AnnotationQualifierApplicabilityType containerApplicabilityType, final boolean skipRawTypeArguments) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        Intrinsics.checkNotNullParameter(containerApplicabilityType, "containerApplicabilityType");
        this.typeContainer = typeContainer;
        this.isCovariant = isCovariant;
        this.containerContext = containerContext;
        this.containerApplicabilityType = containerApplicabilityType;
        this.skipRawTypeArguments = skipRawTypeArguments;
    }
    
    @Override
    public boolean isCovariant() {
        return this.isCovariant;
    }
    
    @NotNull
    @Override
    public AnnotationQualifierApplicabilityType getContainerApplicabilityType() {
        return this.containerApplicabilityType;
    }
    
    @Override
    public boolean getSkipRawTypeArguments() {
        return this.skipRawTypeArguments;
    }
    
    @NotNull
    @Override
    public AnnotationTypeQualifierResolver getAnnotationTypeQualifierResolver() {
        return this.containerContext.getComponents().getAnnotationTypeQualifierResolver();
    }
    
    @Override
    public boolean getEnableImprovementsInStrictMode() {
        return this.containerContext.getComponents().getSettings().getTypeEnhancementImprovementsInStrictMode();
    }
    
    @NotNull
    @Override
    public Iterable<AnnotationDescriptor> getContainerAnnotations() {
        final Annotated typeContainer = this.typeContainer;
        if (typeContainer != null) {
            final Annotations annotations = typeContainer.getAnnotations();
            if (annotations != null) {
                return annotations;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Nullable
    @Override
    public JavaTypeQualifiersByElementType getContainerDefaultTypeQualifiers() {
        return this.containerContext.getDefaultTypeQualifiers();
    }
    
    @Override
    public boolean getContainerIsVarargParameter() {
        return this.typeContainer instanceof ValueParameterDescriptor && ((ValueParameterDescriptor)this.typeContainer).getVarargElementType() != null;
    }
    
    @NotNull
    @Override
    public TypeSystemInferenceExtensionContext getTypeSystem() {
        return SimpleClassicTypeSystemContext.INSTANCE;
    }
    
    @Override
    public boolean forceWarning(@NotNull final AnnotationDescriptor $this$forceWarning, @Nullable final KotlinTypeMarker unenhancedType) {
        Intrinsics.checkNotNullParameter($this$forceWarning, "<this>");
        return ($this$forceWarning instanceof PossiblyExternalAnnotationDescriptor && ((PossiblyExternalAnnotationDescriptor)$this$forceWarning).isIdeExternalAnnotation()) || ($this$forceWarning instanceof LazyJavaAnnotationDescriptor && !this.getEnableImprovementsInStrictMode() && (((LazyJavaAnnotationDescriptor)$this$forceWarning).isFreshlySupportedTypeUseAnnotation() || this.getContainerApplicabilityType() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS)) || (unenhancedType != null && KotlinBuiltIns.isPrimitiveArray((KotlinType)unenhancedType) && this.getAnnotationTypeQualifierResolver().isTypeUseAnnotation($this$forceWarning) && !this.containerContext.getComponents().getSettings().getEnhancePrimitiveArrays());
    }
    
    @NotNull
    @Override
    public Iterable<AnnotationDescriptor> getAnnotations(@NotNull final KotlinTypeMarker $this$annotations) {
        Intrinsics.checkNotNullParameter($this$annotations, "<this>");
        return ((KotlinType)$this$annotations).getAnnotations();
    }
    
    @Nullable
    @Override
    public KotlinType getEnhancedForWarnings(@NotNull final KotlinTypeMarker $this$enhancedForWarnings) {
        Intrinsics.checkNotNullParameter($this$enhancedForWarnings, "<this>");
        return TypeWithEnhancementKt.getEnhancement((KotlinType)$this$enhancedForWarnings);
    }
    
    @Nullable
    @Override
    public FqNameUnsafe getFqNameUnsafe(@NotNull final KotlinTypeMarker $this$fqNameUnsafe) {
        Intrinsics.checkNotNullParameter($this$fqNameUnsafe, "<this>");
        final ClassDescriptor classDescriptor = TypeUtils.getClassDescriptor((KotlinType)$this$fqNameUnsafe);
        FqNameUnsafe fqName;
        if (classDescriptor != null) {
            final ClassDescriptor it = classDescriptor;
            final int n = 0;
            fqName = DescriptorUtils.getFqName(it);
        }
        else {
            fqName = null;
        }
        return fqName;
    }
    
    @Override
    public boolean isNotNullTypeParameterCompat(@NotNull final KotlinTypeMarker $this$isNotNullTypeParameterCompat) {
        Intrinsics.checkNotNullParameter($this$isNotNullTypeParameterCompat, "<this>");
        return ((KotlinType)$this$isNotNullTypeParameterCompat).unwrap() instanceof NotNullTypeParameterImpl;
    }
    
    @Override
    public boolean isEqual(@NotNull final KotlinTypeMarker $this$isEqual, @NotNull final KotlinTypeMarker other) {
        Intrinsics.checkNotNullParameter($this$isEqual, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return this.containerContext.getComponents().getKotlinTypeChecker().equalTypes((KotlinType)$this$isEqual, (KotlinType)other);
    }
    
    @Override
    public boolean isArrayOrPrimitiveArray(@NotNull final KotlinTypeMarker $this$isArrayOrPrimitiveArray) {
        Intrinsics.checkNotNullParameter($this$isArrayOrPrimitiveArray, "<this>");
        return KotlinBuiltIns.isArrayOrPrimitiveArray((KotlinType)$this$isArrayOrPrimitiveArray);
    }
    
    @Override
    public boolean isFromJava(@NotNull final TypeParameterMarker $this$isFromJava) {
        Intrinsics.checkNotNullParameter($this$isFromJava, "<this>");
        return $this$isFromJava instanceof LazyJavaTypeParameterDescriptor;
    }
    
    @Nullable
    @Override
    protected NullabilityQualifierWithMigrationStatus getDefaultNullability(@Nullable final NullabilityQualifierWithMigrationStatus referencedParameterBoundsNullability, @Nullable final JavaDefaultQualifiers defaultTypeQualifiers) {
        NullabilityQualifierWithMigrationStatus copy$default;
        if (referencedParameterBoundsNullability == null || (copy$default = NullabilityQualifierWithMigrationStatus.copy$default(referencedParameterBoundsNullability, NullabilityQualifier.NOT_NULL, false, 2, null)) == null) {
            copy$default = ((defaultTypeQualifiers != null) ? defaultTypeQualifiers.getNullabilityQualifier() : null);
        }
        return copy$default;
    }
}
