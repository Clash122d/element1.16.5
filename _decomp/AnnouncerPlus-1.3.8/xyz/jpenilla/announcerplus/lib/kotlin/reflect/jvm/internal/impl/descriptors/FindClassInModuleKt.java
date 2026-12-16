// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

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
            final List<Name> pathSegments = classId.getRelativeClassName().pathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "pathSegments(...)");
            final List segments = pathSegments;
            final MemberScope memberScope = packageViewDescriptor.getMemberScope();
            final Name first = CollectionsKt___CollectionsKt.first((List<? extends Name>)segments);
            Intrinsics.checkNotNullExpressionValue(first, "first(...)");
            final ClassifierDescriptor contributedClassifier = memberScope.getContributedClassifier(first, NoLookupLocation.FROM_DESERIALIZATION);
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
                    final MemberScope unsubstitutedInnerClassesScope = ((ClassDescriptor)result).getUnsubstitutedInnerClassesScope();
                    Intrinsics.checkNotNull(name);
                    final ClassifierDescriptor contributedClassifier2 = unsubstitutedInnerClassesScope.getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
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
            final List<Name> pathSegments2 = classId.getRelativeClassName().pathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments2, "pathSegments(...)");
            List segments = pathSegments2;
            final MemberScope memberScope2 = packageViewDescriptor.getMemberScope();
            final Name first2 = CollectionsKt___CollectionsKt.first((List<? extends Name>)segments);
            Intrinsics.checkNotNullExpressionValue(first2, "first(...)");
            final ClassifierDescriptor contributedClassifier3 = memberScope2.getContributedClassifier(first2, NoLookupLocation.FROM_DESERIALIZATION);
            ClassifierDescriptor classifierDescriptor2 = null;
            Label_0437: {
                if (contributedClassifier3 == null) {
                    classifierDescriptor = (classifierDescriptor2 = null);
                }
                else {
                    ClassifierDescriptor result;
                    final ClassifierDescriptor topLevelClass = result = contributedClassifier3;
                    for (final Name name : segments.subList(1, segments.size())) {
                        if (!(result instanceof ClassDescriptor)) {
                            classifierDescriptor = (classifierDescriptor2 = null);
                            break Label_0437;
                        }
                        final MemberScope unsubstitutedInnerClassesScope2 = ((ClassDescriptor)result).getUnsubstitutedInnerClassesScope();
                        Intrinsics.checkNotNull(name);
                        final ClassifierDescriptor contributedClassifier4 = unsubstitutedInnerClassesScope2.getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                        final ClassDescriptor classDescriptor2 = (contributedClassifier4 instanceof ClassDescriptor) ? ((ClassDescriptor)contributedClassifier4) : null;
                        if (classDescriptor2 == null) {
                            classifierDescriptor = (classifierDescriptor2 = null);
                            break Label_0437;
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
                final List<Name> pathSegments3 = classId.getRelativeClassName().pathSegments();
                Intrinsics.checkNotNullExpressionValue(pathSegments3, "pathSegments(...)");
                segments = pathSegments3;
                final MemberScope memberScope3 = packageViewDescriptor.getMemberScope();
                final Name first3 = CollectionsKt___CollectionsKt.first((List<? extends Name>)segments);
                Intrinsics.checkNotNullExpressionValue(first3, "first(...)");
                final ClassifierDescriptor contributedClassifier5 = memberScope3.getContributedClassifier(first3, NoLookupLocation.FROM_DESERIALIZATION);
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
                        final MemberScope unsubstitutedInnerClassesScope3 = ((ClassDescriptor)result).getUnsubstitutedInnerClassesScope();
                        Intrinsics.checkNotNull(name);
                        final ClassifierDescriptor contributedClassifier6 = unsubstitutedInnerClassesScope3.getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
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
