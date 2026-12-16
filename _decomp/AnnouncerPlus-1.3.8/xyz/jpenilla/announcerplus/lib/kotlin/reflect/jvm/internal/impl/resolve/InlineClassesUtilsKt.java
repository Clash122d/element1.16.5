// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.MultiFieldValueClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ninlineClassesUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 inlineClassesUtils.kt\norg/jetbrains/kotlin/resolve/InlineClassesUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1557#2:101\n1628#2,3:102\n1557#2:106\n1628#2,3:107\n1755#2,3:110\n1#3:105\n*S KotlinDebug\n*F\n+ 1 inlineClassesUtils.kt\norg/jetbrains/kotlin/resolve/InlineClassesUtilsKt\n*L\n39#1:101\n39#1:102,3\n56#1:106\n56#1:107,3\n67#1:110,3\n*E\n" })
public final class InlineClassesUtilsKt
{
    @NotNull
    private static final FqName JVM_INLINE_ANNOTATION_FQ_NAME;
    @NotNull
    private static final ClassId JVM_INLINE_ANNOTATION_CLASS_ID;
    
    public static final boolean isInlineClass(@NotNull final DeclarationDescriptor $this$isInlineClass) {
        Intrinsics.checkNotNullParameter($this$isInlineClass, "<this>");
        return $this$isInlineClass instanceof ClassDescriptor && ((ClassDescriptor)$this$isInlineClass).getValueClassRepresentation() instanceof InlineClassRepresentation;
    }
    
    public static final boolean isMultiFieldValueClass(@NotNull final DeclarationDescriptor $this$isMultiFieldValueClass) {
        Intrinsics.checkNotNullParameter($this$isMultiFieldValueClass, "<this>");
        return $this$isMultiFieldValueClass instanceof ClassDescriptor && ((ClassDescriptor)$this$isMultiFieldValueClass).getValueClassRepresentation() instanceof MultiFieldValueClassRepresentation;
    }
    
    public static final boolean isValueClass(@NotNull final DeclarationDescriptor $this$isValueClass) {
        Intrinsics.checkNotNullParameter($this$isValueClass, "<this>");
        return isInlineClass($this$isValueClass) || isMultiFieldValueClass($this$isValueClass);
    }
    
    @Nullable
    public static final KotlinType unsubstitutedUnderlyingType(@NotNull final KotlinType $this$unsubstitutedUnderlyingType) {
        Intrinsics.checkNotNullParameter($this$unsubstitutedUnderlyingType, "<this>");
        final ClassifierDescriptor declarationDescriptor = $this$unsubstitutedUnderlyingType.getConstructor().getDeclarationDescriptor();
        final ClassDescriptor $this$inlineClassRepresentation = (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
        if ($this$inlineClassRepresentation != null) {
            final InlineClassRepresentation<SimpleType> inlineClassRepresentation = DescriptorUtilsKt.getInlineClassRepresentation($this$inlineClassRepresentation);
            if (inlineClassRepresentation != null) {
                return inlineClassRepresentation.getUnderlyingType();
            }
        }
        return null;
    }
    
    public static final boolean isInlineClassType(@NotNull final KotlinType $this$isInlineClassType) {
        Intrinsics.checkNotNullParameter($this$isInlineClassType, "<this>");
        final ClassifierDescriptor declarationDescriptor = $this$isInlineClassType.getConstructor().getDeclarationDescriptor();
        return declarationDescriptor != null && isInlineClass(declarationDescriptor);
    }
    
    public static final boolean isValueClassType(@NotNull final KotlinType $this$isValueClassType) {
        Intrinsics.checkNotNullParameter($this$isValueClassType, "<this>");
        final ClassifierDescriptor declarationDescriptor = $this$isValueClassType.getConstructor().getDeclarationDescriptor();
        return declarationDescriptor != null && isValueClass(declarationDescriptor);
    }
    
    public static final boolean needsMfvcFlattening(@NotNull final KotlinType $this$needsMfvcFlattening) {
        Intrinsics.checkNotNullParameter($this$needsMfvcFlattening, "<this>");
        final ClassifierDescriptor declarationDescriptor = $this$needsMfvcFlattening.getConstructor().getDeclarationDescriptor();
        boolean b;
        if (declarationDescriptor != null) {
            final ClassifierDescriptor $this$needsMfvcFlattening_u24lambda_u241 = declarationDescriptor;
            final int n = 0;
            b = (isMultiFieldValueClass($this$needsMfvcFlattening_u24lambda_u241) && !SimpleClassicTypeSystemContext.INSTANCE.isNullableType($this$needsMfvcFlattening));
        }
        else {
            b = false;
        }
        return b;
    }
    
    @Nullable
    public static final KotlinType substitutedUnderlyingType(@NotNull final KotlinType $this$substitutedUnderlyingType) {
        Intrinsics.checkNotNullParameter($this$substitutedUnderlyingType, "<this>");
        final KotlinType unsubstitutedUnderlyingType = unsubstitutedUnderlyingType($this$substitutedUnderlyingType);
        KotlinType substitute;
        if (unsubstitutedUnderlyingType != null) {
            final KotlinType it = unsubstitutedUnderlyingType;
            final int n = 0;
            substitute = TypeSubstitutor.create($this$substitutedUnderlyingType).substitute(it, Variance.INVARIANT);
        }
        else {
            substitute = null;
        }
        return substitute;
    }
    
    public static final boolean isGetterOfUnderlyingPropertyOfValueClass(@NotNull final CallableDescriptor $this$isGetterOfUnderlyingPropertyOfValueClass) {
        Intrinsics.checkNotNullParameter($this$isGetterOfUnderlyingPropertyOfValueClass, "<this>");
        if ($this$isGetterOfUnderlyingPropertyOfValueClass instanceof PropertyGetterDescriptor) {
            final PropertyDescriptor correspondingProperty = ((PropertyGetterDescriptor)$this$isGetterOfUnderlyingPropertyOfValueClass).getCorrespondingProperty();
            Intrinsics.checkNotNullExpressionValue(correspondingProperty, "getCorrespondingProperty(...)");
            if (isUnderlyingPropertyOfValueClass(correspondingProperty)) {
                return true;
            }
        }
        return false;
    }
    
    public static final boolean isUnderlyingPropertyOfInlineClass(@NotNull final VariableDescriptor $this$isUnderlyingPropertyOfInlineClass) {
        Intrinsics.checkNotNullParameter($this$isUnderlyingPropertyOfInlineClass, "<this>");
        if ($this$isUnderlyingPropertyOfInlineClass.getExtensionReceiverParameter() == null) {
            final DeclarationDescriptor containingDeclaration = $this$isUnderlyingPropertyOfInlineClass.getContainingDeclaration();
            final ClassDescriptor $this$inlineClassRepresentation = (containingDeclaration instanceof ClassDescriptor) ? ((ClassDescriptor)containingDeclaration) : null;
            Object underlyingPropertyName = null;
            Label_0056: {
                if ($this$inlineClassRepresentation != null) {
                    final InlineClassRepresentation<SimpleType> inlineClassRepresentation = DescriptorUtilsKt.getInlineClassRepresentation($this$inlineClassRepresentation);
                    if (inlineClassRepresentation != null) {
                        underlyingPropertyName = inlineClassRepresentation.getUnderlyingPropertyName();
                        break Label_0056;
                    }
                }
                underlyingPropertyName = null;
            }
            if (Intrinsics.areEqual(underlyingPropertyName, $this$isUnderlyingPropertyOfInlineClass.getName())) {
                return true;
            }
        }
        return false;
    }
    
    public static final boolean isUnderlyingPropertyOfValueClass(@NotNull final VariableDescriptor $this$isUnderlyingPropertyOfValueClass) {
        Intrinsics.checkNotNullParameter($this$isUnderlyingPropertyOfValueClass, "<this>");
        if ($this$isUnderlyingPropertyOfValueClass.getExtensionReceiverParameter() == null) {
            final DeclarationDescriptor containingDeclaration = $this$isUnderlyingPropertyOfValueClass.getContainingDeclaration();
            final ClassDescriptor classDescriptor = (containingDeclaration instanceof ClassDescriptor) ? ((ClassDescriptor)containingDeclaration) : null;
            boolean b = false;
            Label_0079: {
                if (classDescriptor != null) {
                    final ValueClassRepresentation<SimpleType> valueClassRepresentation = classDescriptor.getValueClassRepresentation();
                    if (valueClassRepresentation != null) {
                        final Name name = $this$isUnderlyingPropertyOfValueClass.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        b = valueClassRepresentation.containsPropertyWithName(name);
                        break Label_0079;
                    }
                }
                b = false;
            }
            if (b) {
                return true;
            }
        }
        return false;
    }
    
    static {
        JVM_INLINE_ANNOTATION_FQ_NAME = new FqName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmInline");
        JVM_INLINE_ANNOTATION_CLASS_ID = ClassId.Companion.topLevel(InlineClassesUtilsKt.JVM_INLINE_ANNOTATION_FQ_NAME);
    }
}
