// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import java.util.Comparator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.LinkedHashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nSealedClassInheritorsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SealedClassInheritorsProvider.kt\norg/jetbrains/kotlin/resolve/CliSealedClassInheritorsProvider\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n183#2,2:87\n1053#3:89\n*S KotlinDebug\n*F\n+ 1 SealedClassInheritorsProvider.kt\norg/jetbrains/kotlin/resolve/CliSealedClassInheritorsProvider\n*L\n73#1:87,2\n82#1:89\n*E\n" })
public final class CliSealedClassInheritorsProvider extends SealedClassInheritorsProvider
{
    @NotNull
    public static final CliSealedClassInheritorsProvider INSTANCE;
    
    private CliSealedClassInheritorsProvider() {
    }
    
    @NotNull
    public Collection<ClassDescriptor> computeSealedSubclasses(@NotNull final ClassDescriptor sealedClass, final boolean allowSealedInheritorsInDifferentFilesOfSamePackage) {
        Intrinsics.checkNotNullParameter(sealedClass, "sealedClass");
        if (sealedClass.getModality() != Modality.SEALED) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        final LinkedHashSet result = new LinkedHashSet();
        DeclarationDescriptor containingDeclaration = null;
        Label_0113: {
            if (allowSealedInheritorsInDifferentFilesOfSamePackage) {
                final Sequence $this$firstOrNull$iv = DescriptorUtilsKt.getParents(sealedClass);
                final int $i$f$firstOrNull = 0;
                while (true) {
                    for (final Object element$iv : $this$firstOrNull$iv) {
                        final DeclarationDescriptor it = (DeclarationDescriptor)element$iv;
                        final int n = 0;
                        if (it instanceof PackageFragmentDescriptor) {
                            final Object o = element$iv;
                            containingDeclaration = (DeclarationDescriptor)o;
                            break Label_0113;
                        }
                    }
                    final Object o = null;
                    continue;
                }
            }
            containingDeclaration = sealedClass.getContainingDeclaration();
        }
        final DeclarationDescriptor container = containingDeclaration;
        if (container instanceof PackageFragmentDescriptor) {
            computeSealedSubclasses$collectSubclasses(sealedClass, result, ((PackageFragmentDescriptor)container).getMemberScope(), allowSealedInheritorsInDifferentFilesOfSamePackage);
        }
        final LinkedHashSet result2 = result;
        final MemberScope unsubstitutedInnerClassesScope = sealedClass.getUnsubstitutedInnerClassesScope();
        Intrinsics.checkNotNullExpressionValue(unsubstitutedInnerClassesScope, "getUnsubstitutedInnerClassesScope(...)");
        computeSealedSubclasses$collectSubclasses(sealedClass, result2, unsubstitutedInnerClassesScope, true);
        final Iterable $this$sortedBy$iv = result;
        final int $i$f$sortedBy = 0;
        return (Collection)CollectionsKt___CollectionsKt.sortedWith((Iterable<?>)$this$sortedBy$iv, (Comparator<? super Object>)new Comparator<Object>() {
            @Override
            public final int compare(final T a, final T b) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
                //     4: astore_3        /* it */
                //     5: iconst_0       
                //     6: istore          $i$a$-sortedBy-CliSealedClassInheritorsProvider$computeSealedSubclasses$1
                //     8: aload_3         /* it */
                //     9: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
                //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
                //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
                //    18: checkcast       Ljava/lang/Comparable;
                //    21: aload_2         /* b */
                //    22: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
                //    25: astore_3       
                //    26: astore          5
                //    28: iconst_0       
                //    29: istore          $i$a$-sortedBy-CliSealedClassInheritorsProvider$computeSealedSubclasses$1
                //    31: aload_3         /* it */
                //    32: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
                //    35: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
                //    38: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
                //    41: aload           5
                //    43: swap           
                //    44: checkcast       Ljava/lang/Comparable;
                //    47: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/comparisons/ComparisonsKt.compareValues:(Ljava/lang/Comparable;Ljava/lang/Comparable;)I
                //    50: ireturn        
                //    Signature:
                //  (TT;TT;)I
                // 
                // The error that occurred was:
                // 
                // java.lang.NullPointerException
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        });
    }
    
    private static final void computeSealedSubclasses$collectSubclasses(final ClassDescriptor $sealedClass, final LinkedHashSet<ClassDescriptor> result, final MemberScope scope, final boolean collectNested) {
        for (final DeclarationDescriptor descriptor : ResolutionScope.DefaultImpls.getContributedDescriptors$default(scope, DescriptorKindFilter.CLASSIFIERS, null, 2, null)) {
            if (descriptor instanceof ClassDescriptor) {
                ClassDescriptor classDescriptor2;
                ClassDescriptor classDescriptor;
                if (((ClassDescriptor)descriptor).isExpect()) {
                    final Name name = descriptor.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    final ClassifierDescriptor actualDescriptor = scope.getContributedClassifier(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    classDescriptor = ((actualDescriptor instanceof ClassDescriptor) ? (classDescriptor2 = (ClassDescriptor)actualDescriptor) : ((actualDescriptor instanceof TypeAliasDescriptor) ? (classDescriptor2 = ((TypeAliasDescriptor)actualDescriptor).getClassDescriptor()) : (classDescriptor2 = null)));
                }
                else {
                    classDescriptor = (classDescriptor2 = (ClassDescriptor)descriptor);
                }
                if (classDescriptor2 == null) {
                    continue;
                }
                final ClassDescriptor refinedDescriptor = classDescriptor;
                if (DescriptorUtils.isDirectSubclass(refinedDescriptor, $sealedClass)) {
                    result.add(refinedDescriptor);
                }
                if (!collectNested) {
                    continue;
                }
                final MemberScope unsubstitutedInnerClassesScope = refinedDescriptor.getUnsubstitutedInnerClassesScope();
                Intrinsics.checkNotNullExpressionValue(unsubstitutedInnerClassesScope, "getUnsubstitutedInnerClassesScope(...)");
                computeSealedSubclasses$collectSubclasses($sealedClass, result, unsubstitutedInnerClassesScope, collectNested);
            }
        }
    }
    
    static {
        INSTANCE = new CliSealedClassInheritorsProvider();
    }
}
