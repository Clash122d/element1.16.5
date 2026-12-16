// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ndescriptorUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 descriptorUtil.kt\norg/jetbrains/kotlin/descriptors/DescriptorUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n*L\n1#1,115:1\n1#2:116\n19#3:117\n*S KotlinDebug\n*F\n+ 1 descriptorUtil.kt\norg/jetbrains/kotlin/descriptors/DescriptorUtilKt\n*L\n38#1:117\n*E\n" })
public final class DescriptorUtilKt
{
    @Nullable
    public static final ClassDescriptor resolveClassByFqName(@NotNull final ModuleDescriptor $this$resolveClassByFqName, @NotNull final FqName fqName, @NotNull final LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter($this$resolveClassByFqName, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(lookupLocation, "lookupLocation");
        if (fqName.isRoot()) {
            return null;
        }
        final ClassifierDescriptor contributedClassifier = $this$resolveClassByFqName.getPackage(fqName.parent()).getMemberScope().getContributedClassifier(fqName.shortName(), lookupLocation);
        final ClassDescriptor classDescriptor = (contributedClassifier instanceof ClassDescriptor) ? ((ClassDescriptor)contributedClassifier) : null;
        if (classDescriptor != null) {
            final ClassDescriptor it = classDescriptor;
            final int n = 0;
            return it;
        }
        final ClassDescriptor resolveClassByFqName = resolveClassByFqName($this$resolveClassByFqName, fqName.parent(), lookupLocation);
        ClassifierDescriptor contributedClassifier2 = null;
        Label_0131: {
            if (resolveClassByFqName != null) {
                final MemberScope unsubstitutedInnerClassesScope = resolveClassByFqName.getUnsubstitutedInnerClassesScope();
                if (unsubstitutedInnerClassesScope != null) {
                    contributedClassifier2 = unsubstitutedInnerClassesScope.getContributedClassifier(fqName.shortName(), lookupLocation);
                    break Label_0131;
                }
            }
            contributedClassifier2 = null;
        }
        final ClassifierDescriptor classifierDescriptor = contributedClassifier2;
        return (classifierDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)classifierDescriptor) : null;
    }
    
    public static final boolean isTopLevelInPackage(@NotNull final DeclarationDescriptor $this$isTopLevelInPackage) {
        Intrinsics.checkNotNullParameter($this$isTopLevelInPackage, "<this>");
        return $this$isTopLevelInPackage.getContainingDeclaration() instanceof PackageFragmentDescriptor;
    }
    
    @Nullable
    public static final ClassifierDescriptor getTopLevelContainingClassifier(@NotNull final DeclarationDescriptor $this$getTopLevelContainingClassifier) {
        Intrinsics.checkNotNullParameter($this$getTopLevelContainingClassifier, "<this>");
        final DeclarationDescriptor containingDeclaration = $this$getTopLevelContainingClassifier.getContainingDeclaration();
        if (containingDeclaration == null || $this$getTopLevelContainingClassifier instanceof PackageFragmentDescriptor) {
            return null;
        }
        return isTopLevelInPackage(containingDeclaration) ? ((containingDeclaration instanceof ClassifierDescriptor) ? ((ClassifierDescriptor)containingDeclaration) : null) : getTopLevelContainingClassifier(containingDeclaration);
    }
    
    public static final boolean isTypedEqualsInValueClass(@NotNull final FunctionDescriptor $this$isTypedEqualsInValueClass) {
        Intrinsics.checkNotNullParameter($this$isTypedEqualsInValueClass, "<this>");
        final DeclarationDescriptor containingDeclaration = $this$isTypedEqualsInValueClass.getContainingDeclaration();
        final ClassDescriptor classDescriptor = (containingDeclaration instanceof ClassDescriptor) ? ((ClassDescriptor)containingDeclaration) : null;
        if (classDescriptor != null) {
            final ClassDescriptor it = classDescriptor;
            final int n = 0;
            final ClassDescriptor classDescriptor2 = InlineClassesUtilsKt.isValueClass(it) ? it : null;
            if (classDescriptor2 != null) {
                final SimpleType defaultType = classDescriptor2.getDefaultType();
                if (defaultType != null) {
                    final KotlinType replaceArgumentsWithStarProjections = TypeUtilsKt.replaceArgumentsWithStarProjections(defaultType);
                    if (replaceArgumentsWithStarProjections != null) {
                        final KotlinType valueClassStarProjection = replaceArgumentsWithStarProjections;
                        final KotlinType returnType2 = $this$isTypedEqualsInValueClass.getReturnType();
                        if (returnType2 == null) {
                            return false;
                        }
                        final KotlinType returnType = returnType2;
                        if (Intrinsics.areEqual($this$isTypedEqualsInValueClass.getName(), OperatorNameConventions.EQUALS) && (TypeUtilsKt.isBoolean(returnType) || TypeUtilsKt.isNothing(returnType)) && $this$isTypedEqualsInValueClass.getValueParameters().size() == 1) {
                            final KotlinType type = $this$isTypedEqualsInValueClass.getValueParameters().get(0).getType();
                            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                            if (Intrinsics.areEqual(TypeUtilsKt.replaceArgumentsWithStarProjections(type), valueClassStarProjection) && $this$isTypedEqualsInValueClass.getContextReceiverParameters().isEmpty() && $this$isTypedEqualsInValueClass.getExtensionReceiverParameter() == null) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
            }
        }
        return false;
    }
}
