// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import java.util.LinkedHashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Ref;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;

@SourceDebugExtension({ "SMAP\nLazyJavaScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,408:1\n1485#2:409\n1510#2,3:410\n1513#2,3:420\n1557#2:423\n1628#2,3:424\n1557#2:427\n1628#2,3:428\n381#3,7:413\n*S KotlinDebug\n*F\n+ 1 LazyJavaScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaScope\n*L\n129#1:409\n129#1:410,3\n129#1:420,3\n165#1:423\n165#1:424,3\n212#1:427\n212#1:428,3\n129#1:413,7\n*E\n" })
public abstract class LazyJavaScope extends MemberScopeImpl
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final LazyJavaResolverContext c;
    @Nullable
    private final LazyJavaScope mainScope;
    @NotNull
    private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
    @NotNull
    private final NotNullLazyValue<DeclaredMemberIndex> declaredMemberIndex;
    @NotNull
    private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> declaredFunctions;
    @NotNull
    private final MemoizedFunctionToNullable<Name, PropertyDescriptor> declaredField;
    @NotNull
    private final MemoizedFunctionToNotNull<Name, Collection<SimpleFunctionDescriptor>> functions;
    @NotNull
    private final NotNullLazyValue functionNamesLazy$delegate;
    @NotNull
    private final NotNullLazyValue propertyNamesLazy$delegate;
    @NotNull
    private final NotNullLazyValue classNamesLazy$delegate;
    @NotNull
    private final MemoizedFunctionToNotNull<Name, List<PropertyDescriptor>> properties;
    
    public LazyJavaScope(@NotNull final LazyJavaResolverContext c, @Nullable final LazyJavaScope mainScope) {
        Intrinsics.checkNotNullParameter(c, "c");
        this.c = c;
        this.mainScope = mainScope;
        this.allDescriptors = this.c.getStorageManager().createRecursionTolerantLazyValue(new LazyJavaScope$$Lambda$0(this), (Collection<DeclarationDescriptor>)CollectionsKt__CollectionsKt.emptyList());
        this.declaredMemberIndex = this.c.getStorageManager().createLazyValue((Function0<? extends DeclaredMemberIndex>)new LazyJavaScope$$Lambda$1(this));
        this.declaredFunctions = this.c.getStorageManager().createMemoizedFunction((Function1<? super Name, ? extends Collection<SimpleFunctionDescriptor>>)new LazyJavaScope$$Lambda$2(this));
        this.declaredField = this.c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super Name, ? extends PropertyDescriptor>)new LazyJavaScope$$Lambda$3(this));
        this.functions = this.c.getStorageManager().createMemoizedFunction((Function1<? super Name, ? extends Collection<SimpleFunctionDescriptor>>)new LazyJavaScope$$Lambda$4(this));
        this.functionNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaScope$$Lambda$5(this));
        this.propertyNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaScope$$Lambda$6(this));
        this.classNamesLazy$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaScope$$Lambda$7(this));
        this.properties = this.c.getStorageManager().createMemoizedFunction((Function1<? super Name, ? extends List<PropertyDescriptor>>)new LazyJavaScope$$Lambda$8(this));
    }
    
    @NotNull
    protected final LazyJavaResolverContext getC() {
        return this.c;
    }
    
    @Nullable
    protected final LazyJavaScope getMainScope() {
        return this.mainScope;
    }
    
    @NotNull
    protected abstract DeclarationDescriptor getOwnerDescriptor();
    
    @NotNull
    protected final NotNullLazyValue<Collection<DeclarationDescriptor>> getAllDescriptors() {
        return this.allDescriptors;
    }
    
    @NotNull
    protected final NotNullLazyValue<DeclaredMemberIndex> getDeclaredMemberIndex() {
        return this.declaredMemberIndex;
    }
    
    @NotNull
    protected abstract DeclaredMemberIndex computeMemberIndex();
    
    protected abstract void computeNonDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> p0, @NotNull final Name p1);
    
    protected void computeImplicitlyDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }
    
    @Nullable
    protected abstract ReceiverParameterDescriptor getDispatchReceiverParameter();
    
    private final void retainMostSpecificMethods(final Set<SimpleFunctionDescriptor> $this$retainMostSpecificMethods) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore_3        /* $this$groupBy$iv */
        //     5: iconst_0       
        //     6: istore          $i$f$groupBy
        //     8: aload_3         /* $this$groupBy$iv */
        //     9: astore          5
        //    11: new             Ljava/util/LinkedHashMap;
        //    14: dup            
        //    15: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    18: checkcast       Ljava/util/Map;
        //    21: astore          destination$iv$iv
        //    23: iconst_0       
        //    24: istore          $i$f$groupByTo
        //    26: aload           $this$groupByTo$iv$iv
        //    28: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    33: astore          8
        //    35: aload           8
        //    37: invokeinterface java/util/Iterator.hasNext:()Z
        //    42: ifeq            154
        //    45: aload           8
        //    47: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    52: astore          element$iv$iv
        //    54: aload           element$iv$iv
        //    56: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    59: astore          it
        //    61: iconst_0       
        //    62: istore          $i$a$-groupBy-LazyJavaScope$retainMostSpecificMethods$groups$1
        //    64: aload           it
        //    66: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    69: iconst_0       
        //    70: iconst_0       
        //    71: iconst_2       
        //    72: aconst_null    
        //    73: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //    76: astore          key$iv$iv
        //    78: aload           destination$iv$iv
        //    80: astore          $this$getOrPut$iv$iv$iv
        //    82: iconst_0       
        //    83: istore          $i$f$getOrPut
        //    85: aload           $this$getOrPut$iv$iv$iv
        //    87: aload           key$iv$iv
        //    89: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    94: astore          value$iv$iv$iv
        //    96: aload           value$iv$iv$iv
        //    98: ifnonnull       133
        //   101: iconst_0       
        //   102: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   104: new             Ljava/util/ArrayList;
        //   107: dup            
        //   108: invokespecial   java/util/ArrayList.<init>:()V
        //   111: checkcast       Ljava/util/List;
        //   114: astore          answer$iv$iv$iv
        //   116: aload           $this$getOrPut$iv$iv$iv
        //   118: aload           key$iv$iv
        //   120: aload           answer$iv$iv$iv
        //   122: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   127: pop            
        //   128: aload           answer$iv$iv$iv
        //   130: goto            135
        //   133: aload           value$iv$iv$iv
        //   135: nop            
        //   136: checkcast       Ljava/util/List;
        //   139: astore          list$iv$iv
        //   141: aload           list$iv$iv
        //   143: aload           element$iv$iv
        //   145: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   150: pop            
        //   151: goto            35
        //   154: aload           destination$iv$iv
        //   156: nop            
        //   157: invokeinterface java/util/Map.values:()Ljava/util/Collection;
        //   162: astore_2        /* groups */
        //   163: aload_2         /* groups */
        //   164: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //   169: astore_3       
        //   170: aload_3        
        //   171: invokeinterface java/util/Iterator.hasNext:()Z
        //   176: ifeq            238
        //   179: aload_3        
        //   180: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   185: checkcast       Ljava/util/List;
        //   188: astore          group
        //   190: aload           group
        //   192: invokeinterface java/util/List.size:()I
        //   197: iconst_1       
        //   198: if_icmpeq       170
        //   201: aload           group
        //   203: checkcast       Ljava/util/Collection;
        //   206: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$$Lambda$9.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$$Lambda$9;
        //   209: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtilsKt.selectMostSpecificInEachOverridableGroup:(Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //   212: astore          mostSpecificMethods
        //   214: aload_1         /* $this$retainMostSpecificMethods */
        //   215: aload           group
        //   217: checkcast       Ljava/util/Collection;
        //   220: invokeinterface java/util/Set.removeAll:(Ljava/util/Collection;)Z
        //   225: pop            
        //   226: aload_1         /* $this$retainMostSpecificMethods */
        //   227: aload           mostSpecificMethods
        //   229: invokeinterface java/util/Set.addAll:(Ljava/util/Collection;)Z
        //   234: pop            
        //   235: goto            170
        //   238: return         
        //    Signature:
        //  (Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;)V
        //    StackMapTable: 00 06 FF 00 23 00 09 00 07 00 D5 00 00 00 00 07 00 CF 00 07 00 D7 00 00 FF 00 61 00 10 00 07 00 D5 00 00 00 00 07 00 CF 00 07 00 D7 07 00 F8 00 00 00 00 00 07 00 F8 00 00 FF 00 01 00 0A 00 07 00 D5 00 00 00 00 07 00 CF 00 07 00 D7 07 00 F8 00 01 07 00 F8 F8 00 12 FF 00 0F 00 04 00 07 00 D5 00 07 00 D7 00 00 FF 00 43 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    protected boolean isVisibleAsFunction(@NotNull final JavaMethodDescriptor $this$isVisibleAsFunction) {
        Intrinsics.checkNotNullParameter($this$isVisibleAsFunction, "<this>");
        return true;
    }
    
    @NotNull
    protected abstract MethodSignatureData resolveMethodSignature(@NotNull final JavaMethod p0, @NotNull final List<? extends TypeParameterDescriptor> p1, @NotNull final KotlinType p2, @NotNull final List<? extends ValueParameterDescriptor> p3);
    
    @NotNull
    protected final JavaMethodDescriptor resolveMethodToFunctionDescriptor(@NotNull final JavaMethod method) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "method"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    11: aload_1         /* method */
        //    12: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaAnnotationsKt.resolveAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    18: astore_2        /* annotations */
        //    19: aload_0         /* this */
        //    20: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    23: aload_2         /* annotations */
        //    24: aload_1         /* method */
        //    25: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    30: aload_0         /* this */
        //    31: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    37: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSourceElementFactory:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory;
        //    40: aload_1         /* method */
        //    41: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //    44: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory.source:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //    49: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    52: aload_0         /* this */
        //    53: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.declaredMemberIndex:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //    56: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue.invoke:()Ljava/lang/Object;
        //    61: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex;
        //    64: aload_1         /* method */
        //    65: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    70: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex.findRecordComponentByName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaRecordComponent;
        //    75: ifnull          96
        //    78: aload_1         /* method */
        //    79: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getValueParameters:()Ljava/util/List;
        //    84: invokeinterface java/util/List.isEmpty:()Z
        //    89: ifeq            96
        //    92: iconst_1       
        //    93: goto            97
        //    96: iconst_0       
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.createJavaMethod:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //   100: dup            
        //   101: ldc_w           "createJavaMethod(...)"
        //   104: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   107: astore_3        /* functionDescriptorImpl */
        //   108: aload_0         /* this */
        //   109: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   112: aload_3         /* functionDescriptorImpl */
        //   113: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   116: aload_1         /* method */
        //   117: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;
        //   120: iconst_0       
        //   121: iconst_4       
        //   122: aconst_null    
        //   123: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.childForMethod$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;IILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   126: astore          c
        //   128: aload_1         /* method */
        //   129: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getTypeParameters:()Ljava/util/List;
        //   134: checkcast       Ljava/lang/Iterable;
        //   137: astore          $this$map$iv
        //   139: iconst_0       
        //   140: istore          $i$f$map
        //   142: aload           $this$map$iv
        //   144: astore          8
        //   146: new             Ljava/util/ArrayList;
        //   149: dup            
        //   150: aload           $this$map$iv
        //   152: bipush          10
        //   154: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   157: invokespecial   java/util/ArrayList.<init>:(I)V
        //   160: checkcast       Ljava/util/Collection;
        //   163: astore          destination$iv$iv
        //   165: iconst_0       
        //   166: istore          $i$f$mapTo
        //   168: aload           $this$mapTo$iv$iv
        //   170: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   175: astore          11
        //   177: aload           11
        //   179: invokeinterface java/util/Iterator.hasNext:()Z
        //   184: ifeq            238
        //   187: aload           11
        //   189: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   194: astore          item$iv$iv
        //   196: aload           destination$iv$iv
        //   198: aload           item$iv$iv
        //   200: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;
        //   203: astore          13
        //   205: astore          15
        //   207: iconst_0       
        //   208: istore          $i$a$-map-LazyJavaScope$resolveMethodToFunctionDescriptor$methodTypeParameters$1
        //   210: aload           c
        //   212: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeParameterResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver;
        //   215: aload           p
        //   217: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver.resolveTypeParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   222: dup            
        //   223: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   226: aload           15
        //   228: swap           
        //   229: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   234: pop            
        //   235: goto            177
        //   238: aload           destination$iv$iv
        //   240: checkcast       Ljava/util/List;
        //   243: nop            
        //   244: astore          methodTypeParameters
        //   246: aload_0         /* this */
        //   247: aload           c
        //   249: aload_3         /* functionDescriptorImpl */
        //   250: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   253: aload_1         /* method */
        //   254: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getValueParameters:()Ljava/util/List;
        //   259: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.resolveValueParameters:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters;
        //   262: astore          valueParameters
        //   264: aload_0         /* this */
        //   265: aload_1         /* method */
        //   266: aload           c
        //   268: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.computeMethodReturnType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   271: astore          returnType
        //   273: aload_0         /* this */
        //   274: aload_1         /* method */
        //   275: aload           methodTypeParameters
        //   277: aload           returnType
        //   279: aload           valueParameters
        //   281: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getDescriptors:()Ljava/util/List;
        //   284: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.resolveMethodSignature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData;
        //   287: astore          effectiveSignature
        //   289: aload_3         /* functionDescriptorImpl */
        //   290: aload           effectiveSignature
        //   292: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getReceiverType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   295: dup            
        //   296: ifnull          327
        //   299: astore          11
        //   301: astore          15
        //   303: iconst_0       
        //   304: istore          $i$a$-let-LazyJavaScope$resolveMethodToFunctionDescriptor$1
        //   306: aload_3         /* functionDescriptorImpl */
        //   307: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   310: aload           it
        //   312: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //   315: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   318: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createExtensionReceiverParameterForCallable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   321: aload           15
        //   323: swap           
        //   324: goto            329
        //   327: pop            
        //   328: aconst_null    
        //   329: aload_0         /* this */
        //   330: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope.getDispatchReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   333: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   336: aload           effectiveSignature
        //   338: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getTypeParameters:()Ljava/util/List;
        //   341: aload           effectiveSignature
        //   343: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getValueParameters:()Ljava/util/List;
        //   346: aload           effectiveSignature
        //   348: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getReturnType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   351: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality$Companion;
        //   354: iconst_0       
        //   355: aload_1         /* method */
        //   356: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.isAbstract:()Z
        //   361: aload_1         /* method */
        //   362: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.isFinal:()Z
        //   367: ifne            374
        //   370: iconst_1       
        //   371: goto            375
        //   374: iconst_0       
        //   375: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality$Companion.convertFromFlags:(ZZZ)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;
        //   378: aload_1         /* method */
        //   379: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getVisibility:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   384: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/UtilsKt.toDescriptorVisibility:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Visibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   387: aload           effectiveSignature
        //   389: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getReceiverType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   392: ifnull          415
        //   395: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //   398: aload           valueParameters
        //   400: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getDescriptors:()Ljava/util/List;
        //   403: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.first:(Ljava/util/List;)Ljava/lang/Object;
        //   406: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   409: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapOf:(Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;)Ljava/util/Map;
        //   412: goto            418
        //   415: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.emptyMap:()Ljava/util/Map;
        //   418: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.initialize:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Modality;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;Ljava/util/Map;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl;
        //   421: pop            
        //   422: aload_3         /* functionDescriptorImpl */
        //   423: aload           effectiveSignature
        //   425: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getHasStableParameterNames:()Z
        //   428: aload           valueParameters
        //   430: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getHasSynthesizedNames:()Z
        //   433: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.setParameterNamesStatus:(ZZ)V
        //   436: aload           effectiveSignature
        //   438: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getErrors:()Ljava/util/List;
        //   441: checkcast       Ljava/util/Collection;
        //   444: invokeinterface java/util/Collection.isEmpty:()Z
        //   449: ifne            456
        //   452: iconst_1       
        //   453: goto            457
        //   456: iconst_0       
        //   457: ifeq            482
        //   460: aload           c
        //   462: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   465: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSignaturePropagator:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator;
        //   468: aload_3         /* functionDescriptorImpl */
        //   469: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   472: aload           effectiveSignature
        //   474: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$MethodSignatureData.getErrors:()Ljava/util/List;
        //   477: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator.reportSignatureErrors:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;Ljava/util/List;)V
        //   482: aload_3         /* functionDescriptorImpl */
        //   483: areturn        
        //    StackMapTable: 00 0D FF 00 60 00 02 07 00 02 07 01 4D 00 04 07 01 78 07 00 1E 07 01 7A 07 01 65 FF 00 00 00 02 07 00 02 07 01 4D 00 05 07 01 78 07 00 1E 07 01 7A 07 01 65 01 FF 00 4F 00 0C 07 00 02 07 01 4D 00 07 01 7C 07 00 5D 00 00 00 00 07 01 02 00 07 00 D7 00 00 F9 00 3C FF 00 58 00 09 07 00 02 07 01 4D 00 07 01 7C 07 00 5D 00 07 00 23 00 07 00 20 00 02 07 01 7C 07 01 C8 FF 00 01 00 09 07 00 02 07 01 4D 00 07 01 7C 07 00 5D 00 07 00 23 00 07 00 20 00 02 07 01 7C 07 01 CA FF 00 2C 00 09 00 07 01 4D 00 07 01 7C 07 00 5D 00 07 00 23 00 07 00 20 00 0A 07 01 7C 07 01 CA 07 01 CA 07 00 F2 07 00 F2 07 00 F2 07 01 C8 07 00 17 01 01 FF 00 00 00 09 00 07 01 4D 00 07 01 7C 07 00 5D 00 07 00 23 00 07 00 20 00 0B 07 01 7C 07 01 CA 07 01 CA 07 00 F2 07 00 F2 07 00 F2 07 01 C8 07 00 17 01 01 01 FF 00 27 00 09 00 00 00 07 01 7C 07 00 5D 00 07 00 23 00 07 00 20 00 09 07 01 7C 07 01 CA 07 01 CA 07 00 F2 07 00 F2 07 00 F2 07 01 C8 07 00 19 07 01 FE FF 00 02 00 09 00 00 00 07 01 7C 07 00 5D 00 07 00 23 00 07 00 20 00 0A 07 01 7C 07 01 CA 07 01 CA 07 00 F2 07 00 F2 07 00 F2 07 01 C8 07 00 19 07 01 FE 07 00 CF FF 00 25 00 09 00 00 00 07 01 7C 07 00 5D 00 00 00 07 00 20 00 00 40 01 FF 00 18 00 04 00 00 00 07 01 7C 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    protected final KotlinType computeMethodReturnType(@NotNull final JavaMethod method, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(c, "c");
        final boolean annotationMethod = method.getContainingClass().isAnnotationType();
        final JavaTypeAttributes returnTypeAttrs = JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, annotationMethod, false, null, 6, null);
        return c.getTypeResolver().transformJavaType(method.getReturnType(), returnTypeAttrs);
    }
    
    @NotNull
    protected final ResolvedValueParameters resolveValueParameters(@NotNull final LazyJavaResolverContext c, @NotNull final FunctionDescriptor function, @NotNull final List<? extends JavaValueParameter> jValueParameters) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "c"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* function */
        //     7: ldc_w           "function"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_3         /* jValueParameters */
        //    14: ldc_w           "jValueParameters"
        //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: iconst_0       
        //    21: istore          synthesizedNames
        //    23: aload_3         /* jValueParameters */
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.withIndex:(Ljava/lang/Iterable;)Ljava/lang/Iterable;
        //    30: astore          $this$map$iv
        //    32: iconst_0       
        //    33: istore          $i$f$map
        //    35: aload           $this$map$iv
        //    37: astore          8
        //    39: new             Ljava/util/ArrayList;
        //    42: dup            
        //    43: aload           $this$map$iv
        //    45: bipush          10
        //    47: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    50: invokespecial   java/util/ArrayList.<init>:(I)V
        //    53: checkcast       Ljava/util/Collection;
        //    56: astore          destination$iv$iv
        //    58: iconst_0       
        //    59: istore          $i$f$mapTo
        //    61: aload           $this$mapTo$iv$iv
        //    63: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    68: astore          11
        //    70: aload           11
        //    72: invokeinterface java/util/Iterator.hasNext:()Z
        //    77: ifeq            475
        //    80: aload           11
        //    82: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    87: astore          item$iv$iv
        //    89: aload           destination$iv$iv
        //    91: aload           item$iv$iv
        //    93: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue;
        //    96: astore          13
        //    98: astore          25
        //   100: iconst_0       
        //   101: istore          $i$a$-map-LazyJavaScope$resolveValueParameters$descriptors$1
        //   103: aload           13
        //   105: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue.component1:()I
        //   108: istore          index
        //   110: aload           13
        //   112: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue.component2:()Ljava/lang/Object;
        //   115: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter;
        //   118: astore          javaParameter
        //   120: aload_1         /* c */
        //   121: aload           javaParameter
        //   123: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;
        //   126: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaAnnotationsKt.resolveAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   129: astore          annotations
        //   131: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage.COMMON:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;
        //   134: iconst_0       
        //   135: iconst_0       
        //   136: aconst_null    
        //   137: bipush          7
        //   139: aconst_null    
        //   140: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributesKt.toAttributes$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;ZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //   143: astore          typeUsage
        //   145: aload           javaParameter
        //   147: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter.isVararg:()Z
        //   152: ifeq            253
        //   155: aload           javaParameter
        //   157: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   162: astore          19
        //   164: aload           19
        //   166: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;
        //   169: ifeq            180
        //   172: aload           19
        //   174: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;
        //   177: goto            181
        //   180: aconst_null    
        //   181: dup            
        //   182: ifnonnull       215
        //   185: pop            
        //   186: new             Ljava/lang/AssertionError;
        //   189: dup            
        //   190: new             Ljava/lang/StringBuilder;
        //   193: dup            
        //   194: invokespecial   java/lang/StringBuilder.<init>:()V
        //   197: ldc_w           "Vararg parameter should be an array: "
        //   200: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   203: aload           javaParameter
        //   205: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   208: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   211: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   214: athrow         
        //   215: astore          paramType
        //   217: aload_1         /* c */
        //   218: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   221: aload           paramType
        //   223: aload           typeUsage
        //   225: iconst_1       
        //   226: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformArrayType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaArrayType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   229: astore          outType
        //   231: aload           outType
        //   233: aload_1         /* c */
        //   234: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   237: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   242: aload           outType
        //   244: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getArrayElementType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   247: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   250: goto            273
        //   253: aload_1         /* c */
        //   254: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;
        //   257: aload           javaParameter
        //   259: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   264: aload           typeUsage
        //   266: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformJavaType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   269: aconst_null    
        //   270: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   273: astore          22
        //   275: aload           22
        //   277: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
        //   280: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   283: astore          outType
        //   285: aload           22
        //   287: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
        //   290: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   293: astore          varargElementType
        //   295: aload_2         /* function */
        //   296: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   301: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   304: ldc_w           "equals"
        //   307: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   310: ifeq            352
        //   313: aload_3         /* jValueParameters */
        //   314: invokeinterface java/util/List.size:()I
        //   319: iconst_1       
        //   320: if_icmpne       352
        //   323: aload_1         /* c */
        //   324: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getModule:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;
        //   327: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   332: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getNullableAnyType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   335: aload           outType
        //   337: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   340: ifeq            352
        //   343: ldc_w           "other"
        //   346: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   349: goto            406
        //   352: aload           javaParameter
        //   354: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   359: astore          javaName
        //   361: aload           javaName
        //   363: ifnonnull       369
        //   366: iconst_1       
        //   367: istore          synthesizedNames
        //   369: aload           javaName
        //   371: dup            
        //   372: ifnonnull       406
        //   375: pop            
        //   376: new             Ljava/lang/StringBuilder;
        //   379: dup            
        //   380: invokespecial   java/lang/StringBuilder.<init>:()V
        //   383: bipush          112
        //   385: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   388: iload           index
        //   390: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   393: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   396: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   399: dup            
        //   400: ldc_w           "identifier(...)"
        //   403: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   406: astore          24
        //   408: aload           24
        //   410: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   413: aload           24
        //   415: astore          name
        //   417: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl;
        //   420: dup            
        //   421: aload_2         /* function */
        //   422: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   425: aconst_null    
        //   426: iload           index
        //   428: aload           annotations
        //   430: aload           name
        //   432: aload           outType
        //   434: iconst_0       
        //   435: iconst_0       
        //   436: iconst_0       
        //   437: aload           varargElementType
        //   439: aload_1         /* c */
        //   440: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   443: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSourceElementFactory:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory;
        //   446: aload           javaParameter
        //   448: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //   451: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory.source:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //   456: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   459: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;ZZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   462: nop            
        //   463: aload           25
        //   465: swap           
        //   466: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   471: pop            
        //   472: goto            70
        //   475: aload           destination$iv$iv
        //   477: checkcast       Ljava/util/List;
        //   480: nop            
        //   481: checkcast       Ljava/lang/Iterable;
        //   484: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   487: astore          descriptors
        //   489: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters;
        //   492: dup            
        //   493: aload           descriptors
        //   495: iload           synthesizedNames
        //   497: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.<init>:(Ljava/util/List;Z)V
        //   500: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaValueParameter;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters;
        //    StackMapTable: 00 0A FF 00 46 00 0C 00 07 00 5D 07 00 E3 07 00 F2 01 00 00 00 00 07 01 02 00 07 00 D7 00 00 FF 00 6D 00 1A 00 07 00 5D 07 00 E3 07 00 F2 01 00 00 00 00 07 01 02 00 07 00 D7 00 00 00 01 07 02 6D 07 00 1E 07 02 77 00 00 00 00 00 00 07 01 02 00 00 40 07 02 75 61 07 02 75 25 FF 00 13 00 1A 00 07 00 5D 07 00 E3 07 00 F2 01 00 00 00 00 07 01 02 00 07 00 D7 00 00 00 01 07 02 6D 07 00 1E 00 00 00 00 00 00 00 07 01 02 00 01 07 02 A1 FF 00 4E 00 1A 00 07 00 5D 07 00 E3 07 00 F2 01 00 00 00 00 07 01 02 00 07 00 D7 00 00 00 01 07 02 6D 07 00 1E 00 00 07 01 C8 07 01 C8 00 00 00 07 01 02 00 00 FF 00 10 00 1A 00 07 00 5D 07 00 E3 07 00 F2 01 00 00 00 00 07 01 02 00 07 00 D7 00 00 00 01 07 02 6D 07 00 1E 00 00 07 01 C8 07 01 C8 00 07 01 7A 00 07 01 02 00 00 FF 00 24 00 1A 00 07 00 5D 07 00 E3 07 00 F2 01 00 00 00 00 07 01 02 00 07 00 D7 00 00 00 01 07 02 6D 07 00 1E 00 00 07 01 C8 07 01 C8 00 00 00 07 01 02 00 01 07 01 7A FF 00 44 00 0A 00 00 00 00 01 00 00 00 00 07 01 02 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Set<Name> getFunctionNamesLazy() {
        return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.functionNamesLazy$delegate, (Object)this, (KProperty<?>)LazyJavaScope.$$delegatedProperties[0]);
    }
    
    private final Set<Name> getPropertyNamesLazy() {
        return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.propertyNamesLazy$delegate, (Object)this, (KProperty<?>)LazyJavaScope.$$delegatedProperties[1]);
    }
    
    private final Set<Name> getClassNamesLazy() {
        return StorageKt.getValue((NotNullLazyValue<? extends Set<Name>>)this.classNamesLazy$delegate, (Object)this, (KProperty<?>)LazyJavaScope.$$delegatedProperties[2]);
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        return this.getFunctionNamesLazy();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return this.getPropertyNamesLazy();
    }
    
    @NotNull
    @Override
    public Set<Name> getClassifierNames() {
        return this.getClassNamesLazy();
    }
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        if (!this.getFunctionNames().contains(name)) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        return this.functions.invoke(name);
    }
    
    @NotNull
    protected abstract Set<Name> computeFunctionNames(@NotNull final DescriptorKindFilter p0, @Nullable final Function1<? super Name, Boolean> p1);
    
    protected abstract void computeNonDeclaredProperties(@NotNull final Name p0, @NotNull final Collection<PropertyDescriptor> p1);
    
    @NotNull
    protected abstract Set<Name> computePropertyNames(@NotNull final DescriptorKindFilter p0, @Nullable final Function1<? super Name, Boolean> p1);
    
    private final PropertyDescriptor resolveProperty(final JavaField field) {
        final Ref.ObjectRef propertyDescriptor = new Ref.ObjectRef();
        propertyDescriptor.element = (T)this.createPropertyDescriptor(field);
        ((PropertyDescriptorImpl)propertyDescriptor.element).initialize(null, null, null, null);
        final KotlinType propertyType = this.getPropertyType(field);
        ((PropertyDescriptorImpl)propertyDescriptor.element).setType(propertyType, CollectionsKt__CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), null, CollectionsKt__CollectionsKt.emptyList());
        final DeclarationDescriptor ownerDescriptor = this.getOwnerDescriptor();
        final ClassDescriptor classDescriptor2 = (ownerDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)ownerDescriptor) : null;
        if (classDescriptor2 != null) {
            final ClassDescriptor classDescriptor = classDescriptor2;
            final int n = 0;
            propertyDescriptor.element = (T)this.c.getComponents().getSyntheticPartsProvider().modifyField(classDescriptor, (PropertyDescriptorImpl)propertyDescriptor.element, this.c);
        }
        if (DescriptorUtils.shouldRecordInitializerForProperty((VariableDescriptor)propertyDescriptor.element, ((PropertyDescriptorImpl)propertyDescriptor.element).getType())) {
            ((PropertyDescriptorImpl)propertyDescriptor.element).setCompileTimeInitializerFactory(new LazyJavaScope$$Lambda$10(this, field, propertyDescriptor));
        }
        this.c.getComponents().getJavaResolverCache().recordField(field, (PropertyDescriptor)propertyDescriptor.element);
        return (PropertyDescriptor)propertyDescriptor.element;
    }
    
    private final PropertyDescriptorImpl createPropertyDescriptor(final JavaField field) {
        final boolean isVar = !field.isFinal();
        final Annotations annotations = LazyJavaAnnotationsKt.resolveAnnotations(this.c, field);
        final JavaPropertyDescriptor create = JavaPropertyDescriptor.create(this.getOwnerDescriptor(), annotations, Modality.FINAL, UtilsKt.toDescriptorVisibility(field.getVisibility()), isVar, field.getName(), this.c.getComponents().getSourceElementFactory().source(field), this.isFinalStatic(field));
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
    
    private final boolean isFinalStatic(final JavaField $this$isFinalStatic) {
        return $this$isFinalStatic.isFinal() && $this$isFinalStatic.isStatic();
    }
    
    private final KotlinType getPropertyType(final JavaField field) {
        final KotlinType propertyType = this.c.getTypeResolver().transformJavaType(field.getType(), JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, false, false, null, 7, null));
        final boolean isNotNullable = (KotlinBuiltIns.isPrimitiveType(propertyType) || KotlinBuiltIns.isString(propertyType)) && this.isFinalStatic(field) && field.getHasConstantNotNullInitializer();
        if (isNotNullable) {
            final KotlinType notNullable = TypeUtils.makeNotNullable(propertyType);
            Intrinsics.checkNotNullExpressionValue(notNullable, "makeNotNullable(...)");
            return notNullable;
        }
        return propertyType;
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        if (!this.getVariableNames().contains(name)) {
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        return this.properties.invoke(name);
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return this.allDescriptors.invoke();
    }
    
    @NotNull
    protected final List<DeclarationDescriptor> computeDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        final NoLookupLocation location = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
        final LinkedHashSet result = new LinkedHashSet();
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK())) {
            for (final Name name : this.computeClassNames(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name)) {
                    CollectionsKt.addIfNotNull(result, this.getContributedClassifier(name, location));
                }
            }
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getFUNCTIONS_MASK()) && !kindFilter.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
            for (final Name name : this.computeFunctionNames(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name)) {
                    result.addAll(this.getContributedFunctions(name, location));
                }
            }
        }
        if (kindFilter.acceptsKinds(DescriptorKindFilter.Companion.getVARIABLES_MASK()) && !kindFilter.getExcludes().contains(DescriptorKindExclude.NonExtensions.INSTANCE)) {
            for (final Name name : this.computePropertyNames(kindFilter, nameFilter)) {
                if (nameFilter.invoke(name)) {
                    result.addAll(this.getContributedVariables(name, location));
                }
            }
        }
        return CollectionsKt___CollectionsKt.toList((Iterable<? extends DeclarationDescriptor>)result);
    }
    
    @NotNull
    protected abstract Set<Name> computeClassNames(@NotNull final DescriptorKindFilter p0, @Nullable final Function1<? super Name, Boolean> p1);
    
    @NotNull
    @Override
    public String toString() {
        return "Lazy scope for " + this.getOwnerDescriptor();
    }
    
    private static final Collection allDescriptors$lambda$0(final LazyJavaScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeDescriptors(DescriptorKindFilter.ALL, MemberScope.Companion.getALL_NAME_FILTER());
    }
    
    private static final DeclaredMemberIndex declaredMemberIndex$lambda$1(final LazyJavaScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeMemberIndex();
    }
    
    private static final Collection declaredFunctions$lambda$2(final LazyJavaScope this$0, final Name name) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(name, "name");
        if (this$0.mainScope != null) {
            return this$0.mainScope.declaredFunctions.invoke(name);
        }
        final List result = new ArrayList();
        for (final JavaMethod method : this$0.declaredMemberIndex.invoke().findMethodsByName(name)) {
            final JavaMethodDescriptor descriptor = this$0.resolveMethodToFunctionDescriptor(method);
            if (this$0.isVisibleAsFunction(descriptor)) {
                this$0.c.getComponents().getJavaResolverCache().recordMethod(method, descriptor);
                result.add(descriptor);
            }
        }
        this$0.computeImplicitlyDeclaredFunctions(result, name);
        return result;
    }
    
    private static final PropertyDescriptor declaredField$lambda$3(final LazyJavaScope this$0, final Name name) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(name, "name");
        if (this$0.mainScope != null) {
            return this$0.mainScope.declaredField.invoke(name);
        }
        final JavaField field = this$0.declaredMemberIndex.invoke().findFieldByName(name);
        return (field != null && !field.isEnumEntry()) ? this$0.resolveProperty(field) : null;
    }
    
    private static final Collection functions$lambda$4(final LazyJavaScope this$0, final Name name) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(name, "name");
        final LinkedHashSet result = new LinkedHashSet(this$0.declaredFunctions.invoke(name));
        this$0.retainMostSpecificMethods(result);
        this$0.computeNonDeclaredFunctions(result, name);
        return CollectionsKt___CollectionsKt.toList((Iterable<?>)this$0.c.getComponents().getSignatureEnhancement().enhanceSignatures(this$0.c, (Collection<? extends CallableMemberDescriptor>)result));
    }
    
    private static final CallableDescriptor retainMostSpecificMethods$lambda$6(final SimpleFunctionDescriptor $this$selectMostSpecificInEachOverridableGroup) {
        Intrinsics.checkNotNullParameter($this$selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return $this$selectMostSpecificInEachOverridableGroup;
    }
    
    private static final Set functionNamesLazy_delegate$lambda$10(final LazyJavaScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeFunctionNames(DescriptorKindFilter.FUNCTIONS, null);
    }
    
    private static final Set propertyNamesLazy_delegate$lambda$11(final LazyJavaScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computePropertyNames(DescriptorKindFilter.VARIABLES, null);
    }
    
    private static final Set classNamesLazy_delegate$lambda$12(final LazyJavaScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.computeClassNames(DescriptorKindFilter.CLASSIFIERS, null);
    }
    
    private static final List properties$lambda$13(final LazyJavaScope this$0, final Name name) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(name, "name");
        final ArrayList properties = new ArrayList();
        CollectionsKt.addIfNotNull(properties, this$0.declaredField.invoke(name));
        this$0.computeNonDeclaredProperties(name, properties);
        return DescriptorUtils.isAnnotationClass(this$0.getOwnerDescriptor()) ? CollectionsKt___CollectionsKt.toList((Iterable<?>)properties) : CollectionsKt___CollectionsKt.toList((Iterable<?>)this$0.c.getComponents().getSignatureEnhancement().enhanceSignatures(this$0.c, (Collection<? extends CallableMemberDescriptor>)properties));
    }
    
    private static final ConstantValue resolveProperty$lambda$16$lambda$15(final LazyJavaScope this$0, final JavaField $field, final Ref.ObjectRef $propertyDescriptor) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($field, "$field");
        Intrinsics.checkNotNullParameter($propertyDescriptor, "$propertyDescriptor");
        return this$0.c.getComponents().getJavaPropertyInitializerEvaluator().getInitializerConstant($field, (PropertyDescriptor)$propertyDescriptor.element);
    }
    
    private static final NullableLazyValue resolveProperty$lambda$16(final LazyJavaScope this$0, final JavaField $field, final Ref.ObjectRef $propertyDescriptor) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($field, "$field");
        Intrinsics.checkNotNullParameter($propertyDescriptor, "$propertyDescriptor");
        return this$0.c.getStorageManager().createNullableLazyValue((Function0<?>)new LazyJavaScope$$Lambda$11(this$0, $field, $propertyDescriptor));
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;")) };
    }
    
    protected static final class MethodSignatureData
    {
        @NotNull
        private final KotlinType returnType;
        @Nullable
        private final KotlinType receiverType;
        @NotNull
        private final List<ValueParameterDescriptor> valueParameters;
        @NotNull
        private final List<TypeParameterDescriptor> typeParameters;
        private final boolean hasStableParameterNames;
        @NotNull
        private final List<String> errors;
        
        public MethodSignatureData(@NotNull final KotlinType returnType, @Nullable final KotlinType receiverType, @NotNull final List<? extends ValueParameterDescriptor> valueParameters, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, final boolean hasStableParameterNames, @NotNull final List<String> errors) {
            Intrinsics.checkNotNullParameter(returnType, "returnType");
            Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
            Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.returnType = returnType;
            this.receiverType = receiverType;
            this.valueParameters = (List<ValueParameterDescriptor>)valueParameters;
            this.typeParameters = (List<TypeParameterDescriptor>)typeParameters;
            this.hasStableParameterNames = hasStableParameterNames;
            this.errors = errors;
        }
        
        @NotNull
        public final KotlinType getReturnType() {
            return this.returnType;
        }
        
        @Nullable
        public final KotlinType getReceiverType() {
            return this.receiverType;
        }
        
        @NotNull
        public final List<ValueParameterDescriptor> getValueParameters() {
            return this.valueParameters;
        }
        
        @NotNull
        public final List<TypeParameterDescriptor> getTypeParameters() {
            return this.typeParameters;
        }
        
        public final boolean getHasStableParameterNames() {
            return this.hasStableParameterNames;
        }
        
        @NotNull
        public final List<String> getErrors() {
            return this.errors;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "MethodSignatureData(returnType=" + this.returnType + ", receiverType=" + this.receiverType + ", valueParameters=" + this.valueParameters + ", typeParameters=" + this.typeParameters + ", hasStableParameterNames=" + this.hasStableParameterNames + ", errors=" + this.errors + ')';
        }
        
        @Override
        public int hashCode() {
            int result = this.returnType.hashCode();
            result = result * 31 + ((this.receiverType == null) ? 0 : this.receiverType.hashCode());
            result = result * 31 + this.valueParameters.hashCode();
            result = result * 31 + this.typeParameters.hashCode();
            result = result * 31 + Boolean.hashCode(this.hasStableParameterNames);
            result = result * 31 + this.errors.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MethodSignatureData)) {
                return false;
            }
            final MethodSignatureData methodSignatureData = (MethodSignatureData)other;
            return Intrinsics.areEqual(this.returnType, methodSignatureData.returnType) && Intrinsics.areEqual(this.receiverType, methodSignatureData.receiverType) && Intrinsics.areEqual(this.valueParameters, methodSignatureData.valueParameters) && Intrinsics.areEqual(this.typeParameters, methodSignatureData.typeParameters) && this.hasStableParameterNames == methodSignatureData.hasStableParameterNames && Intrinsics.areEqual(this.errors, methodSignatureData.errors);
        }
    }
    
    protected static final class ResolvedValueParameters
    {
        @NotNull
        private final List<ValueParameterDescriptor> descriptors;
        private final boolean hasSynthesizedNames;
        
        public ResolvedValueParameters(@NotNull final List<? extends ValueParameterDescriptor> descriptors, final boolean hasSynthesizedNames) {
            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
            this.descriptors = (List<ValueParameterDescriptor>)descriptors;
            this.hasSynthesizedNames = hasSynthesizedNames;
        }
        
        @NotNull
        public final List<ValueParameterDescriptor> getDescriptors() {
            return this.descriptors;
        }
        
        public final boolean getHasSynthesizedNames() {
            return this.hasSynthesizedNames;
        }
    }
}
