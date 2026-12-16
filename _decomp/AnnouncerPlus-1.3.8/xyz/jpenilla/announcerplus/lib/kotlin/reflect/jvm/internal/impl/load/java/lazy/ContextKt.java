// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ContextKt
{
    @NotNull
    public static final LazyJavaResolverContext child(@NotNull final LazyJavaResolverContext $this$child, @NotNull final TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkNotNullParameter($this$child, "<this>");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        return new LazyJavaResolverContext($this$child.getComponents(), typeParameterResolver, $this$child.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }
    
    @Nullable
    public static final JavaTypeQualifiersByElementType computeNewDefaultTypeQualifiers(@NotNull final LazyJavaResolverContext $this$computeNewDefaultTypeQualifiers, @NotNull final Annotations additionalAnnotations) {
        Intrinsics.checkNotNullParameter($this$computeNewDefaultTypeQualifiers, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return $this$computeNewDefaultTypeQualifiers.getComponents().getAnnotationTypeQualifierResolver().extractAndMergeDefaultQualifiers($this$computeNewDefaultTypeQualifiers.getDefaultTypeQualifiers(), additionalAnnotations);
    }
    
    @NotNull
    public static final LazyJavaResolverContext replaceComponents(@NotNull final LazyJavaResolverContext $this$replaceComponents, @NotNull final JavaResolverComponents components) {
        Intrinsics.checkNotNullParameter($this$replaceComponents, "<this>");
        Intrinsics.checkNotNullParameter(components, "components");
        return new LazyJavaResolverContext(components, $this$replaceComponents.getTypeParameterResolver(), $this$replaceComponents.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }
    
    private static final LazyJavaResolverContext child(final LazyJavaResolverContext $this$child, final DeclarationDescriptor containingDeclaration, final JavaTypeParameterListOwner typeParameterOwner, final int typeParametersIndexOffset, final Lazy<JavaTypeQualifiersByElementType> delegateForTypeQualifiers) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //     4: aload_2         /* typeParameterOwner */
        //     5: dup            
        //     6: ifnull          38
        //     9: astore          5
        //    11: astore          7
        //    13: iconst_0       
        //    14: istore          $i$a$-let-ContextKt$child$1
        //    16: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaTypeParameterResolver;
        //    19: dup            
        //    20: aload_0         /* $this$child */
        //    21: aload_1         /* containingDeclaration */
        //    22: aload           it
        //    24: iload_3         /* typeParametersIndexOffset */
        //    25: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaTypeParameterResolver.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;I)V
        //    28: aload           7
        //    30: swap           
        //    31: nop            
        //    32: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver;
        //    35: goto            43
        //    38: pop            
        //    39: aload_0         /* $this$child */
        //    40: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeParameterResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver;
        //    43: aload           delegateForTypeQualifiers
        //    45: astore          8
        //    47: astore          9
        //    49: astore          10
        //    51: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    54: dup            
        //    55: aload           10
        //    57: aload           9
        //    59: aload           8
        //    61: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;)V
        //    64: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;ILxyz/jpenilla/announcerplus/lib/kotlin/Lazy<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaTypeQualifiersByElementType;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    StackMapTable: 00 02 FF 00 26 00 05 07 00 14 00 00 00 07 00 51 00 02 07 00 2A 07 00 53 FF 00 04 00 05 00 00 00 00 07 00 51 00 02 07 00 2A 07 00 4F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final LazyJavaResolverContext childForMethod(@NotNull final LazyJavaResolverContext $this$childForMethod, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final JavaTypeParameterListOwner typeParameterOwner, final int typeParametersIndexOffset) {
        Intrinsics.checkNotNullParameter($this$childForMethod, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        return child($this$childForMethod, containingDeclaration, typeParameterOwner, typeParametersIndexOffset, $this$childForMethod.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }
    
    @NotNull
    public static final LazyJavaResolverContext childForClassOrPackage(@NotNull final LazyJavaResolverContext $this$childForClassOrPackage, @NotNull final ClassOrPackageFragmentDescriptor containingDeclaration, @Nullable final JavaTypeParameterListOwner typeParameterOwner, final int typeParametersIndexOffset) {
        Intrinsics.checkNotNullParameter($this$childForClassOrPackage, "<this>");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        return child($this$childForClassOrPackage, containingDeclaration, typeParameterOwner, typeParametersIndexOffset, LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0<? extends JavaTypeQualifiersByElementType>)new ContextKt$$Lambda$0($this$childForClassOrPackage, containingDeclaration)));
    }
    
    @NotNull
    public static final LazyJavaResolverContext copyWithNewDefaultTypeQualifiers(@NotNull final LazyJavaResolverContext $this$copyWithNewDefaultTypeQualifiers, @NotNull final Annotations additionalAnnotations) {
        Intrinsics.checkNotNullParameter($this$copyWithNewDefaultTypeQualifiers, "<this>");
        Intrinsics.checkNotNullParameter(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? $this$copyWithNewDefaultTypeQualifiers : new LazyJavaResolverContext($this$copyWithNewDefaultTypeQualifiers.getComponents(), $this$copyWithNewDefaultTypeQualifiers.getTypeParameterResolver(), LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0<? extends JavaTypeQualifiersByElementType>)new ContextKt$$Lambda$1($this$copyWithNewDefaultTypeQualifiers, additionalAnnotations)));
    }
    
    private static final JavaTypeQualifiersByElementType childForClassOrPackage$lambda$1(final LazyJavaResolverContext $this_childForClassOrPackage, final ClassOrPackageFragmentDescriptor $containingDeclaration) {
        Intrinsics.checkNotNullParameter($this_childForClassOrPackage, "$this_childForClassOrPackage");
        Intrinsics.checkNotNullParameter($containingDeclaration, "$containingDeclaration");
        return computeNewDefaultTypeQualifiers($this_childForClassOrPackage, $containingDeclaration.getAnnotations());
    }
    
    private static final JavaTypeQualifiersByElementType copyWithNewDefaultTypeQualifiers$lambda$2(final LazyJavaResolverContext $this_copyWithNewDefaultTypeQualifiers, final Annotations $additionalAnnotations) {
        Intrinsics.checkNotNullParameter($this_copyWithNewDefaultTypeQualifiers, "$this_copyWithNewDefaultTypeQualifiers");
        Intrinsics.checkNotNullParameter($additionalAnnotations, "$additionalAnnotations");
        return computeNewDefaultTypeQualifiers($this_copyWithNewDefaultTypeQualifiers, $additionalAnnotations);
    }
}
