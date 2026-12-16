// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nGivenFunctionsMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GivenFunctionsMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/GivenFunctionsMemberScope\n+ 2 CollectionUtil.kt\norg/jetbrains/kotlin/utils/CollectionUtilKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,91:1\n32#2,2:92\n9#2,6:94\n32#2,2:100\n9#2,6:102\n1368#3:108\n1454#3,5:109\n808#3,11:114\n1485#3:125\n1510#3,3:126\n1513#3,3:136\n1485#3:139\n1510#3,3:140\n1513#3,3:150\n774#3:153\n865#3,2:154\n381#4,7:129\n381#4,7:143\n*S KotlinDebug\n*F\n+ 1 GivenFunctionsMemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/GivenFunctionsMemberScope\n*L\n51#1:92,2\n51#1:94,6\n55#1:100,2\n55#1:102,6\n61#1:108\n61#1:109,5\n62#1:114,11\n63#1:125\n63#1:126,3\n63#1:136,3\n64#1:139\n64#1:140,3\n64#1:150,3\n68#1:153\n68#1:154,2\n63#1:129,7\n64#1:143,7\n*E\n" })
public abstract class GivenFunctionsMemberScope extends MemberScopeImpl
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ClassDescriptor containingClass;
    @NotNull
    private final NotNullLazyValue allDescriptors$delegate;
    
    public GivenFunctionsMemberScope(@NotNull final StorageManager storageManager, @NotNull final ClassDescriptor containingClass) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.containingClass = containingClass;
        this.allDescriptors$delegate = storageManager.createLazyValue((Function0<?>)new GivenFunctionsMemberScope$$Lambda$0(this));
    }
    
    @NotNull
    protected final ClassDescriptor getContainingClass() {
        return this.containingClass;
    }
    
    private final List<DeclarationDescriptor> getAllDescriptors() {
        return StorageKt.getValue((NotNullLazyValue<? extends List<DeclarationDescriptor>>)this.allDescriptors$delegate, (Object)this, (KProperty<?>)GivenFunctionsMemberScope.$$delegatedProperties[0]);
    }
    
    @NotNull
    protected abstract List<FunctionDescriptor> computeDeclaredFunctions();
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        if (!kindFilter.acceptsKinds(DescriptorKindFilter.CALLABLES.getKindMask())) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        return this.getAllDescriptors();
    }
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope.getAllDescriptors:()Ljava/util/List;
        //    16: checkcast       Ljava/util/Collection;
        //    19: astore_3        /* $this$filterIsInstanceAnd$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$filterIsInstanceAnd
        //    23: aload_3         /* $this$filterIsInstanceAnd$iv */
        //    24: invokeinterface java/util/Collection.isEmpty:()Z
        //    29: ifeq            38
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    35: goto            138
        //    38: aload_3         /* $this$filterIsInstanceAnd$iv */
        //    39: checkcast       Ljava/lang/Iterable;
        //    42: astore          5
        //    44: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList;
        //    47: dup            
        //    48: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList.<init>:()V
        //    51: checkcast       Ljava/util/Collection;
        //    54: astore          destination$iv$iv
        //    56: iconst_0       
        //    57: istore          $i$f$filterIsInstanceAndTo
        //    59: aload           $this$filterIsInstanceAndTo$iv$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          8
        //    68: aload           8
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            132
        //    78: aload           8
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv$iv
        //    87: aload           element$iv$iv
        //    89: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    92: ifeq            68
        //    95: aload           element$iv$iv
        //    97: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   100: astore          it
        //   102: iconst_0       
        //   103: istore          $i$a$-filterIsInstanceAnd-GivenFunctionsMemberScope$getContributedFunctions$1
        //   105: aload           it
        //   107: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   112: aload_1         /* name */
        //   113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   116: ifeq            68
        //   119: aload           destination$iv$iv
        //   121: aload           element$iv$iv
        //   123: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   128: pop            
        //   129: goto            68
        //   132: aload           destination$iv$iv
        //   134: checkcast       Ljava/util/List;
        //   137: nop            
        //   138: checkcast       Ljava/util/Collection;
        //   141: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 04 FF 00 26 00 04 00 07 00 79 00 07 00 69 00 00 FF 00 1D 00 09 00 07 00 79 00 00 00 00 07 00 69 00 07 00 84 00 00 FF 00 3F 00 07 00 00 00 00 00 00 07 00 69 00 00 FF 00 05 00 00 00 01 07 00 4B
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
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope.getAllDescriptors:()Ljava/util/List;
        //    16: checkcast       Ljava/util/Collection;
        //    19: astore_3        /* $this$filterIsInstanceAnd$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$filterIsInstanceAnd
        //    23: aload_3         /* $this$filterIsInstanceAnd$iv */
        //    24: invokeinterface java/util/Collection.isEmpty:()Z
        //    29: ifeq            38
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    35: goto            138
        //    38: aload_3         /* $this$filterIsInstanceAnd$iv */
        //    39: checkcast       Ljava/lang/Iterable;
        //    42: astore          5
        //    44: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList;
        //    47: dup            
        //    48: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartList.<init>:()V
        //    51: checkcast       Ljava/util/Collection;
        //    54: astore          destination$iv$iv
        //    56: iconst_0       
        //    57: istore          $i$f$filterIsInstanceAndTo
        //    59: aload           $this$filterIsInstanceAndTo$iv$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          8
        //    68: aload           8
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            132
        //    78: aload           8
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv$iv
        //    87: aload           element$iv$iv
        //    89: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    92: ifeq            68
        //    95: aload           element$iv$iv
        //    97: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   100: astore          it
        //   102: iconst_0       
        //   103: istore          $i$a$-filterIsInstanceAnd-GivenFunctionsMemberScope$getContributedVariables$1
        //   105: aload           it
        //   107: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   112: aload_1         /* name */
        //   113: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   116: ifeq            68
        //   119: aload           destination$iv$iv
        //   121: aload           element$iv$iv
        //   123: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   128: pop            
        //   129: goto            68
        //   132: aload           destination$iv$iv
        //   134: checkcast       Ljava/util/List;
        //   137: nop            
        //   138: checkcast       Ljava/util/Collection;
        //   141: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 04 FF 00 26 00 04 00 07 00 79 00 07 00 69 00 00 FF 00 1D 00 09 00 07 00 79 00 00 00 00 07 00 69 00 07 00 84 00 00 FF 00 3F 00 07 00 00 00 00 00 00 07 00 69 00 00 FF 00 05 00 00 00 01 07 00 4B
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
    
    private final List<DeclarationDescriptor> createFakeOverrides(final List<? extends FunctionDescriptor> functionsFromCurrent) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: iconst_3       
        //     5: invokespecial   java/util/ArrayList.<init>:(I)V
        //     8: astore_2        /* result */
        //     9: aload_0         /* this */
        //    10: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope.containingClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    13: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    18: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    23: dup            
        //    24: ldc             "getSupertypes(...)"
        //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: checkcast       Ljava/lang/Iterable;
        //    32: astore          4
        //    34: nop            
        //    35: iconst_0       
        //    36: istore          $i$f$flatMap
        //    38: aload           $this$flatMap$iv
        //    40: astore          6
        //    42: new             Ljava/util/ArrayList;
        //    45: dup            
        //    46: invokespecial   java/util/ArrayList.<init>:()V
        //    49: checkcast       Ljava/util/Collection;
        //    52: astore          destination$iv$iv
        //    54: iconst_0       
        //    55: istore          $i$f$flatMapTo
        //    57: aload           $this$flatMapTo$iv$iv
        //    59: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    64: astore          9
        //    66: aload           9
        //    68: invokeinterface java/util/Iterator.hasNext:()Z
        //    73: ifeq            126
        //    76: aload           9
        //    78: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    83: astore          element$iv$iv
        //    85: aload           element$iv$iv
        //    87: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    90: astore          it
        //    92: iconst_0       
        //    93: istore          $i$a$-flatMap-GivenFunctionsMemberScope$createFakeOverrides$allSuperDescriptors$1
        //    95: aload           it
        //    97: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   100: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;
        //   103: aconst_null    
        //   104: aconst_null    
        //   105: iconst_3       
        //   106: aconst_null    
        //   107: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope$DefaultImpls.getContributedDescriptors$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/ResolutionScope;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/Collection;
        //   110: checkcast       Ljava/lang/Iterable;
        //   113: astore          list$iv$iv
        //   115: aload           destination$iv$iv
        //   117: aload           list$iv$iv
        //   119: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   122: pop            
        //   123: goto            66
        //   126: aload           destination$iv$iv
        //   128: checkcast       Ljava/util/List;
        //   131: nop            
        //   132: checkcast       Ljava/lang/Iterable;
        //   135: astore          4
        //   137: nop            
        //   138: iconst_0       
        //   139: istore          $i$f$filterIsInstance
        //   141: aload           $this$filterIsInstance$iv
        //   143: astore          6
        //   145: new             Ljava/util/ArrayList;
        //   148: dup            
        //   149: invokespecial   java/util/ArrayList.<init>:()V
        //   152: checkcast       Ljava/util/Collection;
        //   155: astore          destination$iv$iv
        //   157: iconst_0       
        //   158: istore          $i$f$filterIsInstanceTo
        //   160: aload           $this$filterIsInstanceTo$iv$iv
        //   162: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   167: astore          9
        //   169: aload           9
        //   171: invokeinterface java/util/Iterator.hasNext:()Z
        //   176: ifeq            209
        //   179: aload           9
        //   181: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   186: astore          element$iv$iv
        //   188: aload           element$iv$iv
        //   190: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   193: ifeq            169
        //   196: aload           destination$iv$iv
        //   198: aload           element$iv$iv
        //   200: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   205: pop            
        //   206: goto            169
        //   209: aload           destination$iv$iv
        //   211: checkcast       Ljava/util/List;
        //   214: nop            
        //   215: astore_3        /* allSuperDescriptors */
        //   216: aload_3         /* allSuperDescriptors */
        //   217: checkcast       Ljava/lang/Iterable;
        //   220: astore          $this$groupBy$iv
        //   222: iconst_0       
        //   223: istore          $i$f$groupBy
        //   225: aload           $this$groupBy$iv
        //   227: astore          7
        //   229: new             Ljava/util/LinkedHashMap;
        //   232: dup            
        //   233: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   236: checkcast       Ljava/util/Map;
        //   239: astore          destination$iv$iv
        //   241: iconst_0       
        //   242: istore          $i$f$groupByTo
        //   244: aload           $this$groupByTo$iv$iv
        //   246: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   251: astore          10
        //   253: aload           10
        //   255: invokeinterface java/util/Iterator.hasNext:()Z
        //   260: ifeq            367
        //   263: aload           10
        //   265: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   270: astore          element$iv$iv
        //   272: aload           element$iv$iv
        //   274: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   277: astore          it
        //   279: iconst_0       
        //   280: istore          $i$a$-groupBy-GivenFunctionsMemberScope$createFakeOverrides$1
        //   282: aload           it
        //   284: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   289: astore          key$iv$iv
        //   291: aload           destination$iv$iv
        //   293: astore          $this$getOrPut$iv$iv$iv
        //   295: iconst_0       
        //   296: istore          $i$f$getOrPut
        //   298: aload           $this$getOrPut$iv$iv$iv
        //   300: aload           key$iv$iv
        //   302: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   307: astore          value$iv$iv$iv
        //   309: aload           value$iv$iv$iv
        //   311: ifnonnull       346
        //   314: iconst_0       
        //   315: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   317: new             Ljava/util/ArrayList;
        //   320: dup            
        //   321: invokespecial   java/util/ArrayList.<init>:()V
        //   324: checkcast       Ljava/util/List;
        //   327: astore          answer$iv$iv$iv
        //   329: aload           $this$getOrPut$iv$iv$iv
        //   331: aload           key$iv$iv
        //   333: aload           answer$iv$iv$iv
        //   335: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   340: pop            
        //   341: aload           answer$iv$iv$iv
        //   343: goto            348
        //   346: aload           value$iv$iv$iv
        //   348: nop            
        //   349: checkcast       Ljava/util/List;
        //   352: astore          list$iv$iv
        //   354: aload           list$iv$iv
        //   356: aload           element$iv$iv
        //   358: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   363: pop            
        //   364: goto            253
        //   367: aload           destination$iv$iv
        //   369: nop            
        //   370: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   375: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   380: astore          4
        //   382: aload           4
        //   384: invokeinterface java/util/Iterator.hasNext:()Z
        //   389: ifeq            813
        //   392: aload           4
        //   394: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   399: checkcast       Ljava/util/Map$Entry;
        //   402: astore          5
        //   404: aload           5
        //   406: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   411: dup            
        //   412: ldc             "component1(...)"
        //   414: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   417: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   420: astore          name
        //   422: aload           5
        //   424: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   429: checkcast       Ljava/util/List;
        //   432: astore          group
        //   434: aload           group
        //   436: checkcast       Ljava/lang/Iterable;
        //   439: astore          $this$groupBy$iv
        //   441: iconst_0       
        //   442: istore          $i$f$groupBy
        //   444: aload           $this$groupBy$iv
        //   446: astore          11
        //   448: new             Ljava/util/LinkedHashMap;
        //   451: dup            
        //   452: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   455: checkcast       Ljava/util/Map;
        //   458: astore          destination$iv$iv
        //   460: iconst_0       
        //   461: istore          $i$f$groupByTo
        //   463: aload           $this$groupByTo$iv$iv
        //   465: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   470: astore          14
        //   472: aload           14
        //   474: invokeinterface java/util/Iterator.hasNext:()Z
        //   479: ifeq            587
        //   482: aload           14
        //   484: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   489: astore          element$iv$iv
        //   491: aload           element$iv$iv
        //   493: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   496: astore          it
        //   498: iconst_0       
        //   499: istore          $i$a$-groupBy-GivenFunctionsMemberScope$createFakeOverrides$2
        //   501: aload           it
        //   503: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   506: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   509: astore          key$iv$iv
        //   511: aload           destination$iv$iv
        //   513: astore          $this$getOrPut$iv$iv$iv
        //   515: iconst_0       
        //   516: istore          $i$f$getOrPut
        //   518: aload           $this$getOrPut$iv$iv$iv
        //   520: aload           key$iv$iv
        //   522: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   527: astore          value$iv$iv$iv
        //   529: aload           value$iv$iv$iv
        //   531: ifnonnull       566
        //   534: iconst_0       
        //   535: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   537: new             Ljava/util/ArrayList;
        //   540: dup            
        //   541: invokespecial   java/util/ArrayList.<init>:()V
        //   544: checkcast       Ljava/util/List;
        //   547: astore          answer$iv$iv$iv
        //   549: aload           $this$getOrPut$iv$iv$iv
        //   551: aload           key$iv$iv
        //   553: aload           answer$iv$iv$iv
        //   555: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   560: pop            
        //   561: aload           answer$iv$iv$iv
        //   563: goto            568
        //   566: aload           value$iv$iv$iv
        //   568: nop            
        //   569: checkcast       Ljava/util/List;
        //   572: astore          list$iv$iv
        //   574: aload           list$iv$iv
        //   576: aload           element$iv$iv
        //   578: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   583: pop            
        //   584: goto            472
        //   587: aload           destination$iv$iv
        //   589: nop            
        //   590: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   595: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   600: astore          8
        //   602: aload           8
        //   604: invokeinterface java/util/Iterator.hasNext:()Z
        //   609: ifeq            382
        //   612: aload           8
        //   614: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   619: checkcast       Ljava/util/Map$Entry;
        //   622: astore          9
        //   624: aload           9
        //   626: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   631: checkcast       Ljava/lang/Boolean;
        //   634: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   637: istore          isFunction
        //   639: aload           9
        //   641: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   646: checkcast       Ljava/util/List;
        //   649: astore          descriptors
        //   651: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil.DEFAULT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil;
        //   654: aload           name
        //   656: aload           descriptors
        //   658: checkcast       Ljava/util/Collection;
        //   661: iload           isFunction
        //   663: ifeq            785
        //   666: aload_1         /* functionsFromCurrent */
        //   667: checkcast       Ljava/lang/Iterable;
        //   670: astore          12
        //   672: astore          25
        //   674: astore          24
        //   676: astore          23
        //   678: iconst_0       
        //   679: istore          $i$f$filter
        //   681: aload           $this$filter$iv
        //   683: astore          14
        //   685: new             Ljava/util/ArrayList;
        //   688: dup            
        //   689: invokespecial   java/util/ArrayList.<init>:()V
        //   692: checkcast       Ljava/util/Collection;
        //   695: astore          destination$iv$iv
        //   697: iconst_0       
        //   698: istore          $i$f$filterTo
        //   700: aload           $this$filterTo$iv$iv
        //   702: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   707: astore          17
        //   709: aload           17
        //   711: invokeinterface java/util/Iterator.hasNext:()Z
        //   716: ifeq            766
        //   719: aload           17
        //   721: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   726: astore          element$iv$iv
        //   728: aload           element$iv$iv
        //   730: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   733: astore          it
        //   735: iconst_0       
        //   736: istore          $i$a$-filter-GivenFunctionsMemberScope$createFakeOverrides$3
        //   738: aload           it
        //   740: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   745: aload           name
        //   747: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   750: ifeq            709
        //   753: aload           destination$iv$iv
        //   755: aload           element$iv$iv
        //   757: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   762: pop            
        //   763: goto            709
        //   766: aload           destination$iv$iv
        //   768: checkcast       Ljava/util/List;
        //   771: nop            
        //   772: astore          26
        //   774: aload           23
        //   776: aload           24
        //   778: aload           25
        //   780: aload           26
        //   782: goto            788
        //   785: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   788: checkcast       Ljava/util/Collection;
        //   791: aload_0         /* this */
        //   792: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope.containingClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   795: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope$createFakeOverrides$4;
        //   798: dup            
        //   799: aload_2         /* result */
        //   800: aload_0         /* this */
        //   801: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope$createFakeOverrides$4.<init>:(Ljava/util/ArrayList;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/GivenFunctionsMemberScope;)V
        //   804: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingStrategy;
        //   807: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil.generateOverridesInFunctionGroup:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingStrategy;)V
        //   810: goto            602
        //   813: aload_2         /* result */
        //   814: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.compact:(Ljava/util/ArrayList;)Ljava/util/List;
        //   817: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;>;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 13 FF 00 42 00 0A 07 00 02 07 00 4B 07 00 B4 00 00 00 00 07 00 69 00 07 00 84 00 00 F9 00 3B FD 00 2A 00 07 00 84 F9 00 27 FF 00 2B 00 0B 07 00 02 07 00 4B 07 00 B4 00 00 00 00 00 07 00 0C 00 07 00 84 00 00 FF 00 5C 00 12 07 00 02 07 00 4B 07 00 B4 00 00 00 00 00 07 00 0C 00 07 00 84 07 00 E7 00 00 00 00 00 07 00 E7 00 00 FF 00 01 00 0C 07 00 02 07 00 4B 07 00 B4 00 00 00 00 00 07 00 0C 00 07 00 84 07 00 E7 00 01 07 00 E7 F8 00 12 FF 00 0E 00 05 07 00 02 07 00 4B 07 00 B4 00 07 00 84 00 00 FF 00 59 00 0F 07 00 02 07 00 4B 07 00 B4 00 07 00 84 00 07 00 79 00 00 00 00 00 07 00 0C 00 07 00 84 00 00 FF 00 5D 00 16 07 00 02 07 00 4B 07 00 B4 00 07 00 84 00 07 00 79 00 00 00 00 00 07 00 0C 00 07 00 84 07 00 E7 00 00 00 00 00 07 00 E7 00 00 FF 00 01 00 10 07 00 02 07 00 4B 07 00 B4 00 07 00 84 00 07 00 79 00 00 00 00 00 07 00 0C 00 07 00 84 07 00 E7 00 01 07 00 E7 F8 00 12 FF 00 0E 00 09 07 00 02 07 00 4B 07 00 B4 00 07 00 84 00 07 00 79 00 07 00 84 00 00 FF 00 6A 00 1A 07 00 02 07 00 4B 07 00 B4 00 07 00 84 00 07 00 79 00 07 00 84 00 00 00 00 00 00 07 00 69 00 07 00 84 00 00 00 00 00 07 01 03 07 00 79 07 00 69 00 00 FF 00 38 00 1A 07 00 02 07 00 4B 07 00 B4 00 07 00 84 00 07 00 79 00 07 00 84 00 00 00 00 00 00 07 00 69 00 00 00 00 00 00 00 07 01 03 07 00 79 07 00 69 00 00 FF 00 12 00 09 07 00 02 07 00 4B 07 00 B4 00 07 00 84 00 07 00 79 00 07 00 84 00 03 07 01 03 07 00 79 07 00 69 FF 00 02 00 09 07 00 02 07 00 4B 07 00 B4 00 07 00 84 00 07 00 79 00 07 00 84 00 04 07 01 03 07 00 79 07 00 69 07 00 4B FF 00 18 00 03 00 00 07 00 B4 00 00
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
    
    private static final List allDescriptors_delegate$lambda$0(final GivenFunctionsMemberScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final List fromCurrent = this$0.computeDeclaredFunctions();
        return CollectionsKt___CollectionsKt.plus((Collection<?>)fromCurrent, (Iterable<?>)this$0.createFakeOverrides(fromCurrent));
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;")) };
    }
}
