// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nSyntheticJavaPartsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyntheticJavaPartsProvider.kt\norg/jetbrains/kotlin/resolve/jvm/CompositeSyntheticJavaPartsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1368#2:109\n1454#2,5:110\n1863#2,2:115\n1368#2:117\n1454#2,5:118\n1863#2,2:123\n1863#2,2:125\n1368#2:127\n1454#2,5:128\n1863#2,2:133\n1797#2,3:135\n*S KotlinDebug\n*F\n+ 1 SyntheticJavaPartsProvider.kt\norg/jetbrains/kotlin/resolve/jvm/CompositeSyntheticJavaPartsProvider\n*L\n55#1:109\n55#1:110,5\n64#1:115,2\n68#1:117\n68#1:118,5\n76#1:123,2\n84#1:125,2\n88#1:127\n88#1:128,5\n97#1:133,2\n105#1:135,3\n*E\n" })
public final class CompositeSyntheticJavaPartsProvider implements SyntheticJavaPartsProvider
{
    @NotNull
    private final List<SyntheticJavaPartsProvider> inner;
    
    public CompositeSyntheticJavaPartsProvider(@NotNull final List<? extends SyntheticJavaPartsProvider> inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.inner = (List<SyntheticJavaPartsProvider>)inner;
    }
    
    @NotNull
    @Override
    public List<Name> getMethodNames(@NotNull final ClassDescriptor thisDescriptor, @NotNull final LazyJavaResolverContext c) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "thisDescriptor"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* c */
        //     7: ldc             "c"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/CompositeSyntheticJavaPartsProvider.inner:Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3        /* $this$flatMap$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$flatMap
        //    23: aload_3         /* $this$flatMap$iv */
        //    24: astore          5
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$flatMapTo
        //    41: aload           $this$flatMapTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            104
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv
        //    69: aload           element$iv$iv
        //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider;
        //    74: astore          it
        //    76: iconst_0       
        //    77: istore          $i$a$-flatMap-CompositeSyntheticJavaPartsProvider$getMethodNames$1
        //    79: aload           it
        //    81: aload_1         /* thisDescriptor */
        //    82: aload_2         /* c */
        //    83: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider.getMethodNames:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Ljava/util/List;
        //    88: checkcast       Ljava/lang/Iterable;
        //    91: astore          list$iv$iv
        //    93: aload           destination$iv$iv
        //    95: aload           list$iv$iv
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   100: pop            
        //   101: goto            50
        //   104: aload           destination$iv$iv
        //   106: checkcast       Ljava/util/List;
        //   109: nop            
        //   110: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 32 00 09 00 07 00 33 07 00 35 00 00 00 07 00 2D 00 07 00 37 00 00 FF 00 35 00 07 00 00 00 00 00 00 07 00 2D 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void generateMethods(@NotNull final ClassDescriptor thisDescriptor, @NotNull final Name name, @NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c, "c");
        final Iterable $this$forEach$iv = this.inner;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final SyntheticJavaPartsProvider it = (SyntheticJavaPartsProvider)element$iv;
            final int n = 0;
            it.generateMethods(thisDescriptor, name, result, c);
        }
    }
    
    @NotNull
    @Override
    public List<Name> getStaticFunctionNames(@NotNull final ClassDescriptor thisDescriptor, @NotNull final LazyJavaResolverContext c) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "thisDescriptor"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* c */
        //     7: ldc             "c"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/CompositeSyntheticJavaPartsProvider.inner:Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3        /* $this$flatMap$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$flatMap
        //    23: aload_3         /* $this$flatMap$iv */
        //    24: astore          5
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$flatMapTo
        //    41: aload           $this$flatMapTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            104
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv
        //    69: aload           element$iv$iv
        //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider;
        //    74: astore          it
        //    76: iconst_0       
        //    77: istore          $i$a$-flatMap-CompositeSyntheticJavaPartsProvider$getStaticFunctionNames$1
        //    79: aload           it
        //    81: aload_1         /* thisDescriptor */
        //    82: aload_2         /* c */
        //    83: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider.getStaticFunctionNames:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Ljava/util/List;
        //    88: checkcast       Ljava/lang/Iterable;
        //    91: astore          list$iv$iv
        //    93: aload           destination$iv$iv
        //    95: aload           list$iv$iv
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   100: pop            
        //   101: goto            50
        //   104: aload           destination$iv$iv
        //   106: checkcast       Ljava/util/List;
        //   109: nop            
        //   110: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 32 00 09 00 07 00 33 07 00 35 00 00 00 07 00 2D 00 07 00 37 00 00 FF 00 35 00 07 00 00 00 00 00 00 07 00 2D 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void generateStaticFunctions(@NotNull final ClassDescriptor thisDescriptor, @NotNull final Name name, @NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c, "c");
        final Iterable $this$forEach$iv = this.inner;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final SyntheticJavaPartsProvider it = (SyntheticJavaPartsProvider)element$iv;
            final int n = 0;
            it.generateStaticFunctions(thisDescriptor, name, result, c);
        }
    }
    
    @Override
    public void generateConstructors(@NotNull final ClassDescriptor thisDescriptor, @NotNull final List<ClassConstructorDescriptor> result, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c, "c");
        final Iterable $this$forEach$iv = this.inner;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final SyntheticJavaPartsProvider it = (SyntheticJavaPartsProvider)element$iv;
            final int n = 0;
            it.generateConstructors(thisDescriptor, result, c);
        }
    }
    
    @NotNull
    @Override
    public List<Name> getNestedClassNames(@NotNull final ClassDescriptor thisDescriptor, @NotNull final LazyJavaResolverContext c) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "thisDescriptor"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* c */
        //     7: ldc             "c"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/CompositeSyntheticJavaPartsProvider.inner:Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_3        /* $this$flatMap$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$flatMap
        //    23: aload_3         /* $this$flatMap$iv */
        //    24: astore          5
        //    26: new             Ljava/util/ArrayList;
        //    29: dup            
        //    30: invokespecial   java/util/ArrayList.<init>:()V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$flatMapTo
        //    41: aload           $this$flatMapTo$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            104
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv
        //    69: aload           element$iv$iv
        //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider;
        //    74: astore          it
        //    76: iconst_0       
        //    77: istore          $i$a$-flatMap-CompositeSyntheticJavaPartsProvider$getNestedClassNames$1
        //    79: aload           it
        //    81: aload_1         /* thisDescriptor */
        //    82: aload_2         /* c */
        //    83: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider.getNestedClassNames:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Ljava/util/List;
        //    88: checkcast       Ljava/lang/Iterable;
        //    91: astore          list$iv$iv
        //    93: aload           destination$iv$iv
        //    95: aload           list$iv$iv
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   100: pop            
        //   101: goto            50
        //   104: aload           destination$iv$iv
        //   106: checkcast       Ljava/util/List;
        //   109: nop            
        //   110: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 32 00 09 00 07 00 33 07 00 35 00 00 00 07 00 2D 00 07 00 37 00 00 FF 00 35 00 07 00 00 00 00 00 00 07 00 2D 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void generateNestedClass(@NotNull final ClassDescriptor thisDescriptor, @NotNull final Name name, @NotNull final List<ClassDescriptor> result, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c, "c");
        final Iterable $this$forEach$iv = this.inner;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final SyntheticJavaPartsProvider it = (SyntheticJavaPartsProvider)element$iv;
            final int n = 0;
            it.generateNestedClass(thisDescriptor, name, result, c);
        }
    }
    
    @NotNull
    @Override
    public PropertyDescriptorImpl modifyField(@NotNull final ClassDescriptor thisDescriptor, @NotNull final PropertyDescriptorImpl propertyDescriptor, @NotNull final LazyJavaResolverContext c) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "thisDescriptor"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* propertyDescriptor */
        //     7: ldc             "propertyDescriptor"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* c */
        //    13: ldc             "c"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* this */
        //    19: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/CompositeSyntheticJavaPartsProvider.inner:Ljava/util/List;
        //    22: checkcast       Ljava/lang/Iterable;
        //    25: astore          $this$fold$iv
        //    27: iconst_0       
        //    28: istore          $i$f$fold
        //    30: aload_2         /* propertyDescriptor */
        //    31: astore          accumulator$iv
        //    33: aload           $this$fold$iv
        //    35: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    40: astore          7
        //    42: aload           7
        //    44: invokeinterface java/util/Iterator.hasNext:()Z
        //    49: ifeq            91
        //    52: aload           7
        //    54: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    59: astore          element$iv
        //    61: aload           accumulator$iv
        //    63: aload           element$iv
        //    65: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider;
        //    68: astore          9
        //    70: astore          property
        //    72: iconst_0       
        //    73: istore          $i$a$-fold-CompositeSyntheticJavaPartsProvider$modifyField$1
        //    75: aload           provider
        //    77: aload_1         /* thisDescriptor */
        //    78: aload           property
        //    80: aload_3         /* c */
        //    81: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider.modifyField:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl;
        //    86: astore          accumulator$iv
        //    88: goto            42
        //    91: aload           accumulator$iv
        //    93: areturn        
        //    StackMapTable: 00 02 FF 00 2A 00 08 00 07 00 33 00 07 00 35 00 00 07 00 87 07 00 37 00 00 FF 00 30 00 07 00 00 00 00 00 00 07 00 87 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
