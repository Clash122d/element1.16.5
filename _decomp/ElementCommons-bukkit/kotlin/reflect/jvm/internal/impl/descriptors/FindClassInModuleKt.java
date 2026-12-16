// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.sequences.Sequence;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nfindClassInModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 findClassInModule.kt\norg/jetbrains/kotlin/descriptors/FindClassInModuleKt\n*L\n1#1,66:1\n43#1,2:67\n*S KotlinDebug\n*F\n+ 1 findClassInModule.kt\norg/jetbrains/kotlin/descriptors/FindClassInModuleKt\n*L\n23#1:67,2\n*E\n" })
public final class FindClassInModuleKt
{
    @Nullable
    public static final ClassifierDescriptor findClassifierAcrossModuleDependencies(@NotNull final ModuleDescriptor $this$findClassifierAcrossModuleDependencies, @NotNull final ClassId classId) {
        Intrinsics.checkNotNullParameter($this$findClassifierAcrossModuleDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        final ModuleDescriptor $this$withResolutionAnchor$iv = $this$findClassifierAcrossModuleDependencies;
        final int $i$f$withResolutionAnchor = 0;
        final ModuleDescriptor resolutionAnchorIfAny;
        final ModuleDescriptor anchor$iv = resolutionAnchorIfAny = ResolutionAnchorProviderKt.getResolutionAnchorIfAny($this$withResolutionAnchor$iv);
        ClassifierDescriptor classifierDescriptor = null;
        if (resolutionAnchorIfAny == null) {
            final ModuleDescriptor $this$findClassifierAcrossModuleDependencies_u24lambda_u240 = $this$withResolutionAnchor$iv;
            final int n = 0;
            final PackageViewDescriptor packageViewDescriptor = $this$findClassifierAcrossModuleDependencies_u24lambda_u240.getPackage(classId.getPackageFqName());
            final List segments = classId.getRelativeClassName().pathSegments();
            final ClassifierDescriptor contributedClassifier = packageViewDescriptor.getMemberScope().getContributedClassifier(CollectionsKt___CollectionsKt.first((List<? extends Name>)segments), NoLookupLocation.FROM_DESERIALIZATION);
            if (contributedClassifier == null) {
                classifierDescriptor = null;
            }
            else {
                ClassifierDescriptor result;
                final ClassifierDescriptor topLevelClass = result = contributedClassifier;
                for (final Name name : segments.subList(1, segments.size())) {
                    if (!(result instanceof ClassDescriptor)) {
                        classifierDescriptor = null;
                        return classifierDescriptor;
                    }
                    final ClassifierDescriptor contributedClassifier2 = ((ClassDescriptor)result).getUnsubstitutedInnerClassesScope().getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                    final ClassDescriptor classDescriptor = (contributedClassifier2 instanceof ClassDescriptor) ? ((ClassDescriptor)contributedClassifier2) : null;
                    if (classDescriptor == null) {
                        classifierDescriptor = null;
                        return classifierDescriptor;
                    }
                    result = classDescriptor;
                }
                classifierDescriptor = result;
            }
        }
        else {
            ModuleDescriptor $this$findClassifierAcrossModuleDependencies_u24lambda_u240 = resolutionAnchorIfAny;
            int n = 0;
            PackageViewDescriptor packageViewDescriptor = $this$findClassifierAcrossModuleDependencies_u24lambda_u240.getPackage(classId.getPackageFqName());
            List segments = classId.getRelativeClassName().pathSegments();
            final ClassifierDescriptor contributedClassifier3 = packageViewDescriptor.getMemberScope().getContributedClassifier(CollectionsKt___CollectionsKt.first((List<? extends Name>)segments), NoLookupLocation.FROM_DESERIALIZATION);
            ClassifierDescriptor classifierDescriptor2 = null;
            Label_0409: {
                if (contributedClassifier3 == null) {
                    classifierDescriptor = (classifierDescriptor2 = null);
                }
                else {
                    ClassifierDescriptor result;
                    final ClassifierDescriptor topLevelClass = result = contributedClassifier3;
                    for (final Name name : segments.subList(1, segments.size())) {
                        if (!(result instanceof ClassDescriptor)) {
                            classifierDescriptor = (classifierDescriptor2 = null);
                            break Label_0409;
                        }
                        final ClassifierDescriptor contributedClassifier4 = ((ClassDescriptor)result).getUnsubstitutedInnerClassesScope().getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                        final ClassDescriptor classDescriptor2 = (contributedClassifier4 instanceof ClassDescriptor) ? ((ClassDescriptor)contributedClassifier4) : null;
                        if (classDescriptor2 == null) {
                            classifierDescriptor = (classifierDescriptor2 = null);
                            break Label_0409;
                        }
                        result = classDescriptor2;
                    }
                    classifierDescriptor = (classifierDescriptor2 = result);
                }
            }
            if (classifierDescriptor2 == null) {
                $this$findClassifierAcrossModuleDependencies_u24lambda_u240 = $this$withResolutionAnchor$iv;
                n = 0;
                packageViewDescriptor = $this$findClassifierAcrossModuleDependencies_u24lambda_u240.getPackage(classId.getPackageFqName());
                segments = classId.getRelativeClassName().pathSegments();
                final ClassifierDescriptor contributedClassifier5 = packageViewDescriptor.getMemberScope().getContributedClassifier(CollectionsKt___CollectionsKt.first((List<? extends Name>)segments), NoLookupLocation.FROM_DESERIALIZATION);
                if (contributedClassifier5 == null) {
                    classifierDescriptor = null;
                }
                else {
                    ClassifierDescriptor result;
                    final ClassifierDescriptor topLevelClass = result = contributedClassifier5;
                    for (final Name name : segments.subList(1, segments.size())) {
                        if (!(result instanceof ClassDescriptor)) {
                            classifierDescriptor = null;
                            return classifierDescriptor;
                        }
                        final ClassifierDescriptor contributedClassifier6 = ((ClassDescriptor)result).getUnsubstitutedInnerClassesScope().getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                        final ClassDescriptor classDescriptor3 = (contributedClassifier6 instanceof ClassDescriptor) ? ((ClassDescriptor)contributedClassifier6) : null;
                        if (classDescriptor3 == null) {
                            classifierDescriptor = null;
                            return classifierDescriptor;
                        }
                        result = classDescriptor3;
                    }
                    classifierDescriptor = result;
                }
            }
        }
        return classifierDescriptor;
    }
    
    @Nullable
    public static final ClassDescriptor findClassAcrossModuleDependencies(@NotNull final ModuleDescriptor $this$findClassAcrossModuleDependencies, @NotNull final ClassId classId) {
        Intrinsics.checkNotNullParameter($this$findClassAcrossModuleDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        final ClassifierDescriptor classifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies($this$findClassAcrossModuleDependencies, classId);
        return (classifierAcrossModuleDependencies instanceof ClassDescriptor) ? ((ClassDescriptor)classifierAcrossModuleDependencies) : null;
    }
    
    @NotNull
    public static final ClassDescriptor findNonGenericClassAcrossDependencies(@NotNull final ModuleDescriptor $this$findNonGenericClassAcrossDependencies, @NotNull final ClassId classId, @NotNull final NotFoundClasses notFoundClasses) {
        Intrinsics.checkNotNullParameter($this$findNonGenericClassAcrossDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        final ClassDescriptor existingClass = findClassAcrossModuleDependencies($this$findNonGenericClassAcrossDependencies, classId);
        if (existingClass != null) {
            return existingClass;
        }
        final List typeParametersCount = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map((Sequence<?>)SequencesKt__SequencesKt.generateSequence((T)classId, (Function1<? super T, ? extends T>)FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1.INSTANCE), (Function1<? super Object, ?>)FindClassInModuleKt$$Lambda$0.INSTANCE));
        return notFoundClasses.getClass(classId, typeParametersCount);
    }
    
    @Nullable
    public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(@NotNull final ModuleDescriptor $this$findTypeAliasAcrossModuleDependencies, @NotNull final ClassId classId) {
        Intrinsics.checkNotNullParameter($this$findTypeAliasAcrossModuleDependencies, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        final ClassifierDescriptor classifierAcrossModuleDependencies = findClassifierAcrossModuleDependencies($this$findTypeAliasAcrossModuleDependencies, classId);
        return (classifierAcrossModuleDependencies instanceof TypeAliasDescriptor) ? ((TypeAliasDescriptor)classifierAcrossModuleDependencies) : null;
    }
    
    private static final int findNonGenericClassAcrossDependencies$lambda$1(final ClassId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }
}
