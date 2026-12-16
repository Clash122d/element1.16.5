// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaForKotlinOverridePropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaIncompatibilityRulesOverridabilityCondition;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.PropertiesConventionUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import java.util.LinkedHashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nLazyJavaClassMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaClassMemberScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassMemberScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 collections.kt\norg/jetbrains/kotlin/utils/CollectionsKt\n*L\n1#1,890:1\n1454#2,5:891\n1755#2,2:896\n1755#2,3:898\n1757#2:901\n1611#2,9:902\n1863#2:911\n1864#2:913\n1620#2:914\n1755#2,3:915\n1557#2:918\n1628#2,3:919\n827#2:922\n855#2,2:923\n774#2:925\n865#2,2:926\n1755#2,3:928\n1755#2,3:931\n2632#2,3:935\n774#2:938\n865#2,2:939\n774#2:941\n865#2,2:942\n1557#2:944\n1628#2,3:945\n2632#2,3:948\n295#2,2:951\n1557#2:953\n1628#2,3:954\n1454#2,5:957\n2632#2,3:962\n1368#2:965\n1454#2,2:966\n1557#2:968\n1628#2,3:969\n1456#2,3:972\n1557#2:975\n1628#2,3:976\n3193#2,10:979\n1454#2,5:989\n2632#2,3:994\n774#2:998\n865#2,2:999\n1202#2,2:1001\n1230#2,4:1003\n1#3:912\n1#3:934\n58#4:997\n*S KotlinDebug\n*F\n+ 1 LazyJavaClassMemberScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaClassMemberScope\n*L\n74#1:891,5\n160#1:896,2\n161#1:898,3\n160#1:901\n189#1:902,9\n189#1:911\n189#1:913\n189#1:914\n193#1:915,3\n199#1:918\n199#1:919,3\n202#1:922\n202#1:923,2\n211#1:925\n211#1:926,2\n216#1:928,3\n222#1:931,3\n322#1:935,3\n327#1:938\n327#1:939,2\n354#1:941\n354#1:942,2\n376#1:944\n376#1:945,3\n461#1:948,3\n470#1:951,2\n476#1:953\n476#1:954,3\n489#1:957,5\n495#1:962,3\n649#1:965\n649#1:966,2\n650#1:968\n650#1:969,3\n649#1:972,3\n698#1:975\n698#1:976,3\n749#1:979,10\n879#1:989,5\n95#1:994,3\n811#1:998\n811#1:999,2\n811#1:1001,2\n811#1:1003,4\n189#1:912\n105#1:997\n*E\n" })
public final class LazyJavaClassMemberScope extends LazyJavaScope
{
    @NotNull
    private final ClassDescriptor ownerDescriptor;
    @NotNull
    private final JavaClass jClass;
    private final boolean skipRefinement;
    @NotNull
    private final NotNullLazyValue<List<ClassConstructorDescriptor>> constructors;
    @NotNull
    private final NotNullLazyValue<Set<Name>> nestedClassIndex;
    @NotNull
    private final NotNullLazyValue<Set<Name>> generatedNestedClassNames;
    @NotNull
    private final NotNullLazyValue<Map<Name, JavaField>> enumEntryIndex;
    @NotNull
    private final MemoizedFunctionToNullable<Name, ClassDescriptor> nestedClasses;
    
    public LazyJavaClassMemberScope(@NotNull final LazyJavaResolverContext c, @NotNull final ClassDescriptor ownerDescriptor, @NotNull final JavaClass jClass, final boolean skipRefinement, @Nullable final LazyJavaClassMemberScope mainScope) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        super(c, mainScope);
        this.ownerDescriptor = ownerDescriptor;
        this.jClass = jClass;
        this.skipRefinement = skipRefinement;
        this.constructors = c.getStorageManager().createLazyValue((Function0<? extends List<ClassConstructorDescriptor>>)new LazyJavaClassMemberScope$$Lambda$0(this, c));
        this.nestedClassIndex = c.getStorageManager().createLazyValue((Function0<? extends Set<Name>>)new LazyJavaClassMemberScope$$Lambda$1(this));
        this.generatedNestedClassNames = c.getStorageManager().createLazyValue((Function0<? extends Set<Name>>)new LazyJavaClassMemberScope$$Lambda$2(c, this));
        this.enumEntryIndex = c.getStorageManager().createLazyValue((Function0<? extends Map<Name, JavaField>>)new LazyJavaClassMemberScope$$Lambda$3(this));
        this.nestedClasses = c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super Name, ? extends ClassDescriptor>)new LazyJavaClassMemberScope$$Lambda$4(this, c));
    }
    
    @NotNull
    @Override
    protected ClassDescriptor getOwnerDescriptor() {
        return this.ownerDescriptor;
    }
    
    @NotNull
    @Override
    protected ClassDeclaredMemberIndex computeMemberIndex() {
        return new ClassDeclaredMemberIndex(this.jClass, LazyJavaClassMemberScope$$Lambda$5.INSTANCE);
    }
    
    @NotNull
    @Override
    protected LinkedHashSet<Name> computeFunctionNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kindFilter"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    10: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    15: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    20: dup            
        //    21: ldc             "getSupertypes(...)"
        //    23: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: checkcast       Ljava/lang/Iterable;
        //    29: astore_3       
        //    30: new             Ljava/util/LinkedHashSet;
        //    33: dup            
        //    34: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore          4
        //    42: nop            
        //    43: iconst_0       
        //    44: istore          $i$f$flatMapTo
        //    46: aload_3         /* $this$flatMapTo$iv */
        //    47: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    52: astore          6
        //    54: aload           6
        //    56: invokeinterface java/util/Iterator.hasNext:()Z
        //    61: ifeq            109
        //    64: aload           6
        //    66: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    71: astore          element$iv
        //    73: aload           element$iv
        //    75: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    78: astore          it
        //    80: iconst_0       
        //    81: istore          $i$a$-flatMapTo-LazyJavaClassMemberScope$computeFunctionNames$1
        //    83: aload           it
        //    85: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    88: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getFunctionNames:()Ljava/util/Set;
        //    93: checkcast       Ljava/lang/Iterable;
        //    96: astore          list$iv
        //    98: aload           destination$iv
        //   100: aload           list$iv
        //   102: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   105: pop            
        //   106: goto            54
        //   109: aload           destination$iv
        //   111: astore_3        /* $this$flatMapTo$iv */
        //   112: aload_3        
        //   113: checkcast       Ljava/util/LinkedHashSet;
        //   116: astore          $this$computeFunctionNames_u24lambda_u242
        //   118: iconst_0       
        //   119: istore          $i$a$-apply-LazyJavaClassMemberScope$computeFunctionNames$2
        //   121: aload           $this$computeFunctionNames_u24lambda_u242
        //   123: aload_0         /* this */
        //   124: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getDeclaredMemberIndex:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   127: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue.invoke:()Ljava/lang/Object;
        //   132: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex;
        //   135: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex.getMethodNames:()Ljava/util/Set;
        //   140: checkcast       Ljava/util/Collection;
        //   143: invokevirtual   java/util/LinkedHashSet.addAll:(Ljava/util/Collection;)Z
        //   146: pop            
        //   147: aload           $this$computeFunctionNames_u24lambda_u242
        //   149: aload_0         /* this */
        //   150: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getDeclaredMemberIndex:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //   153: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue.invoke:()Ljava/lang/Object;
        //   158: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex;
        //   161: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex.getRecordComponentNames:()Ljava/util/Set;
        //   166: checkcast       Ljava/util/Collection;
        //   169: invokevirtual   java/util/LinkedHashSet.addAll:(Ljava/util/Collection;)Z
        //   172: pop            
        //   173: aload           $this$computeFunctionNames_u24lambda_u242
        //   175: aload_0         /* this */
        //   176: aload_1         /* kindFilter */
        //   177: aload_2         /* nameFilter */
        //   178: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.computeClassNames:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Set;
        //   181: checkcast       Ljava/util/Collection;
        //   184: invokevirtual   java/util/LinkedHashSet.addAll:(Ljava/util/Collection;)Z
        //   187: pop            
        //   188: aload           $this$computeFunctionNames_u24lambda_u242
        //   190: aload_0         /* this */
        //   191: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   194: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   197: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSyntheticPartsProvider:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider;
        //   200: aload_0         /* this */
        //   201: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   204: aload_0         /* this */
        //   205: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   208: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/SyntheticJavaPartsProvider.getMethodNames:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;)Ljava/util/List;
        //   213: checkcast       Ljava/util/Collection;
        //   216: invokevirtual   java/util/LinkedHashSet.addAll:(Ljava/util/Collection;)Z
        //   219: pop            
        //   220: nop            
        //   221: aload_3        
        //   222: checkcast       Ljava/util/LinkedHashSet;
        //   225: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/LinkedHashSet<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 36 00 07 07 00 02 07 00 D7 07 00 D9 00 07 00 D1 00 07 00 DB 00 00 F9 00 36
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final NotNullLazyValue<List<ClassConstructorDescriptor>> getConstructors$descriptors_jvm() {
        return this.constructors;
    }
    
    private final ClassConstructorDescriptor createDefaultRecordConstructor() {
        final ClassDescriptor classDescriptor = this.getOwnerDescriptor();
        final JavaClassConstructorDescriptor javaConstructor = JavaClassConstructorDescriptor.createJavaConstructor(classDescriptor, Annotations.Companion.getEMPTY(), true, this.getC().getComponents().getSourceElementFactory().source(this.jClass));
        Intrinsics.checkNotNullExpressionValue(javaConstructor, "createJavaConstructor(...)");
        final JavaClassConstructorDescriptor constructorDescriptor = javaConstructor;
        final List valueParameters = this.createRecordConstructorParameters(constructorDescriptor);
        constructorDescriptor.setHasSynthesizedParameterNames(false);
        constructorDescriptor.initialize(valueParameters, this.getConstructorVisibility(classDescriptor));
        constructorDescriptor.setHasStableParameterNames(false);
        constructorDescriptor.setReturnType(classDescriptor.getDefaultType());
        return constructorDescriptor;
    }
    
    private final List<ValueParameterDescriptor> createRecordConstructorParameters(final ClassConstructorDescriptorImpl constructor) {
        final Collection components = this.jClass.getRecordComponents();
        final ArrayList result = new ArrayList(components.size());
        final JavaTypeAttributes attr = JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, false, false, null, 6, null);
        final Iterator iterator = components.iterator();
        int n = 0;
        while (iterator.hasNext()) {
            final int index = n;
            ++n;
            final JavaRecordComponent component = (JavaRecordComponent)iterator.next();
            final KotlinType parameterType = this.getC().getTypeResolver().transformJavaType(component.getType(), attr);
            final KotlinType varargElementType = component.isVararg() ? this.getC().getComponents().getModule().getBuiltIns().getArrayElementType(parameterType) : null;
            result.add(new ValueParameterDescriptorImpl(constructor, null, index, Annotations.Companion.getEMPTY(), component.getName(), parameterType, false, false, false, varargElementType, this.getC().getComponents().getSourceElementFactory().source(component)));
        }
        return result;
    }
    
    @Override
    protected boolean isVisibleAsFunction(@NotNull final JavaMethodDescriptor $this$isVisibleAsFunction) {
        Intrinsics.checkNotNullParameter($this$isVisibleAsFunction, "<this>");
        return !this.jClass.isAnnotationType() && this.isVisibleAsFunctionInCurrentClass($this$isVisibleAsFunction);
    }
    
    private final boolean isVisibleAsFunctionInCurrentClass(final SimpleFunctionDescriptor function) {
        final Name name = function.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        final Iterable $this$any$iv = PropertiesConventionUtilKt.getPropertyNamesCandidatesByAccessorName(name);
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final Name propertyName = (Name)element$iv;
                final int n = 0;
                final Iterable $this$any$iv2 = this.getPropertiesFromSupertypes(propertyName);
                final int $i$f$any2 = 0;
                boolean b2 = false;
                Label_0230: {
                    if ($this$any$iv2 instanceof Collection && ((Collection)$this$any$iv2).isEmpty()) {
                        b2 = false;
                    }
                    else {
                        for (final Object element$iv2 : $this$any$iv2) {
                            final PropertyDescriptor property = (PropertyDescriptor)element$iv2;
                            final int n2 = 0;
                            boolean b3 = false;
                            Label_0222: {
                                Label_0221: {
                                    if (this.doesClassOverridesProperty(property, new LazyJavaClassMemberScope$$Lambda$6(function, this))) {
                                        if (!property.isVar()) {
                                            final String string = function.getName().asString();
                                            Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
                                            if (JvmAbi.isSetterName(string)) {
                                                break Label_0221;
                                            }
                                        }
                                        b3 = true;
                                        break Label_0222;
                                    }
                                }
                                b3 = false;
                            }
                            if (b3) {
                                b2 = true;
                                break Label_0230;
                            }
                        }
                        b2 = false;
                    }
                }
                if (b2) {
                    b = true;
                    return !b && !this.doesOverrideRenamedBuiltins(function) && !this.shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(function) && !this.doesOverrideSuspendFunction(function);
                }
            }
            b = false;
        }
        return !b && !this.doesOverrideRenamedBuiltins(function) && !this.shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(function) && !this.doesOverrideSuspendFunction(function);
    }
    
    private final boolean shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters(final SimpleFunctionDescriptor $this$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_1         /* $this$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters */
        //     4: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //     9: dup            
        //    10: ldc_w           "getName(...)"
        //    13: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.getSameAsBuiltinMethodWithErasedValueParameters:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Z
        //    19: ifne            24
        //    22: iconst_0       
        //    23: ireturn        
        //    24: aload_0         /* this */
        //    25: aload_1         /* $this$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters */
        //    26: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    31: dup            
        //    32: ldc_w           "getName(...)"
        //    35: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    38: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getFunctionsFromSupertypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set;
        //    41: checkcast       Ljava/lang/Iterable;
        //    44: astore_3        /* $this$mapNotNull$iv */
        //    45: iconst_0       
        //    46: istore          $i$f$mapNotNull
        //    48: aload_3         /* $this$mapNotNull$iv */
        //    49: astore          5
        //    51: new             Ljava/util/ArrayList;
        //    54: dup            
        //    55: invokespecial   java/util/ArrayList.<init>:()V
        //    58: checkcast       Ljava/util/Collection;
        //    61: astore          destination$iv$iv
        //    63: iconst_0       
        //    64: istore          $i$f$mapNotNullTo
        //    66: aload           $this$mapNotNullTo$iv$iv
        //    68: astore          $this$forEach$iv$iv$iv
        //    70: iconst_0       
        //    71: istore          $i$f$forEach
        //    73: aload           $this$forEach$iv$iv$iv
        //    75: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    80: astore          10
        //    82: aload           10
        //    84: invokeinterface java/util/Iterator.hasNext:()Z
        //    89: ifeq            153
        //    92: aload           10
        //    94: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    99: astore          element$iv$iv$iv
        //   101: aload           element$iv$iv$iv
        //   103: astore          element$iv$iv
        //   105: iconst_0       
        //   106: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   108: aload           element$iv$iv
        //   110: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   113: astore          it
        //   115: iconst_0       
        //   116: istore          $i$a$-mapNotNull-LazyJavaClassMemberScope$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters$candidatesToOverride$1
        //   118: aload           it
        //   120: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   123: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   126: dup            
        //   127: ifnull          148
        //   130: astore          it$iv$iv
        //   132: iconst_0       
        //   133: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   135: aload           destination$iv$iv
        //   137: aload           it$iv$iv
        //   139: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   144: pop            
        //   145: goto            149
        //   148: pop            
        //   149: nop            
        //   150: goto            82
        //   153: nop            
        //   154: aload           destination$iv$iv
        //   156: checkcast       Ljava/util/List;
        //   159: nop            
        //   160: astore_2        /* candidatesToOverride */
        //   161: aload_2         /* candidatesToOverride */
        //   162: checkcast       Ljava/lang/Iterable;
        //   165: astore_3        /* $this$any$iv */
        //   166: iconst_0       
        //   167: istore          $i$f$any
        //   169: aload_3         /* $this$any$iv */
        //   170: instanceof      Ljava/util/Collection;
        //   173: ifeq            192
        //   176: aload_3         /* $this$any$iv */
        //   177: checkcast       Ljava/util/Collection;
        //   180: invokeinterface java/util/Collection.isEmpty:()Z
        //   185: ifeq            192
        //   188: iconst_0       
        //   189: goto            244
        //   192: aload_3         /* $this$any$iv */
        //   193: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   198: astore          5
        //   200: aload           5
        //   202: invokeinterface java/util/Iterator.hasNext:()Z
        //   207: ifeq            243
        //   210: aload           5
        //   212: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   217: astore          element$iv
        //   219: aload           element$iv
        //   221: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   224: astore          candidate
        //   226: iconst_0       
        //   227: istore          $i$a$-any-LazyJavaClassMemberScope$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters$1
        //   229: aload_0         /* this */
        //   230: aload_1         /* $this$shouldBeVisibleAsOverrideOfBuiltInWithErasedValueParameters */
        //   231: aload           candidate
        //   233: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.hasSameJvmDescriptorButDoesNotOverride:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Z
        //   236: ifeq            200
        //   239: iconst_1       
        //   240: goto            244
        //   243: iconst_0       
        //   244: ireturn        
        //    StackMapTable: 00 09 18 FF 00 39 00 0B 07 00 02 07 01 DB 00 00 00 00 07 00 D1 00 00 00 07 00 DB 00 00 F7 00 41 07 00 11 00 FF 00 03 00 07 07 00 02 07 01 DB 00 00 00 00 07 00 D1 00 00 FF 00 26 00 04 07 00 02 07 01 DB 00 07 00 CA 00 00 FF 00 07 00 06 07 00 02 07 01 DB 00 00 00 07 00 DB 00 00 FF 00 2A 00 00 00 00 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Collection<SimpleFunctionDescriptor> searchMethodsByNameWithoutBuiltinMagic(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getDeclaredMemberIndex:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //     4: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue.invoke:()Ljava/lang/Object;
        //     9: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex;
        //    12: aload_1         /* name */
        //    13: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/DeclaredMemberIndex.findMethodsByName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore_2        /* $this$map$iv */
        //    22: iconst_0       
        //    23: istore_3        /* $i$f$map */
        //    24: aload_2         /* $this$map$iv */
        //    25: astore          4
        //    27: new             Ljava/util/ArrayList;
        //    30: dup            
        //    31: aload_2         /* $this$map$iv */
        //    32: bipush          10
        //    34: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    37: invokespecial   java/util/ArrayList.<init>:(I)V
        //    40: checkcast       Ljava/util/Collection;
        //    43: astore          destination$iv$iv
        //    45: iconst_0       
        //    46: istore          $i$f$mapTo
        //    48: aload           $this$mapTo$iv$iv
        //    50: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    55: astore          7
        //    57: aload           7
        //    59: invokeinterface java/util/Iterator.hasNext:()Z
        //    64: ifeq            108
        //    67: aload           7
        //    69: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    74: astore          item$iv$iv
        //    76: aload           destination$iv$iv
        //    78: aload           item$iv$iv
        //    80: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;
        //    83: astore          9
        //    85: astore          11
        //    87: iconst_0       
        //    88: istore          $i$a$-map-LazyJavaClassMemberScope$searchMethodsByNameWithoutBuiltinMagic$1
        //    90: aload_0         /* this */
        //    91: aload           it
        //    93: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.resolveMethodToFunctionDescriptor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor;
        //    96: aload           11
        //    98: swap           
        //    99: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   104: pop            
        //   105: goto            57
        //   108: aload           destination$iv$iv
        //   110: checkcast       Ljava/util/List;
        //   113: nop            
        //   114: checkcast       Ljava/util/Collection;
        //   117: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 02 FF 00 39 00 08 07 00 02 00 00 00 00 07 00 D1 00 07 00 DB 00 00 FF 00 32 00 06 00 00 00 00 00 07 00 D1 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Collection<SimpleFunctionDescriptor> searchMethodsInSupertypesWithoutBuiltinMagic(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* name */
        //     2: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getFunctionsFromSupertypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set;
        //     5: checkcast       Ljava/lang/Iterable;
        //     8: astore_2        /* $this$filterNot$iv */
        //     9: iconst_0       
        //    10: istore_3        /* $i$f$filterNot */
        //    11: aload_2         /* $this$filterNot$iv */
        //    12: astore          4
        //    14: new             Ljava/util/ArrayList;
        //    17: dup            
        //    18: invokespecial   java/util/ArrayList.<init>:()V
        //    21: checkcast       Ljava/util/Collection;
        //    24: astore          destination$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$filterNotTo
        //    29: aload           $this$filterNotTo$iv$iv
        //    31: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    36: astore          7
        //    38: aload           7
        //    40: invokeinterface java/util/Iterator.hasNext:()Z
        //    45: ifeq            110
        //    48: aload           7
        //    50: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    55: astore          element$iv$iv
        //    57: aload           element$iv$iv
        //    59: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    62: astore          it
        //    64: iconst_0       
        //    65: istore          $i$a$-filterNot-LazyJavaClassMemberScope$searchMethodsInSupertypesWithoutBuiltinMagic$1
        //    67: aload           it
        //    69: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z
        //    75: ifne            89
        //    78: aload           it
        //    80: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    83: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    86: ifnull          93
        //    89: iconst_1       
        //    90: goto            94
        //    93: iconst_0       
        //    94: ifne            38
        //    97: aload           destination$iv$iv
        //    99: aload           element$iv$iv
        //   101: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   106: pop            
        //   107: goto            38
        //   110: aload           destination$iv$iv
        //   112: checkcast       Ljava/util/List;
        //   115: nop            
        //   116: checkcast       Ljava/util/Collection;
        //   119: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 05 FF 00 26 00 08 00 00 00 00 00 07 00 D1 00 07 00 DB 00 00 FC 00 32 07 02 6B 03 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean doesOverrideRenamedBuiltins(final SimpleFunctionDescriptor $this$doesOverrideRenamedBuiltins) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_1         /* $this$doesOverrideRenamedBuiltins */
        //     4: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //     9: dup            
        //    10: ldc_w           "getName(...)"
        //    13: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.getBuiltinFunctionNamesByJvmName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    19: dup            
        //    20: ifnonnull       26
        //    23: pop            
        //    24: iconst_0       
        //    25: ireturn        
        //    26: astore_2        /* builtinName */
        //    27: aload_0         /* this */
        //    28: aload_2         /* builtinName */
        //    29: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getFunctionsFromSupertypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set;
        //    32: checkcast       Ljava/lang/Iterable;
        //    35: astore          $this$filter$iv
        //    37: iconst_0       
        //    38: istore          $i$f$filter
        //    40: aload           $this$filter$iv
        //    42: astore          6
        //    44: new             Ljava/util/ArrayList;
        //    47: dup            
        //    48: invokespecial   java/util/ArrayList.<init>:()V
        //    51: checkcast       Ljava/util/Collection;
        //    54: astore          destination$iv$iv
        //    56: iconst_0       
        //    57: istore          $i$f$filterTo
        //    59: aload           $this$filterTo$iv$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          9
        //    68: aload           9
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            121
        //    78: aload           9
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv$iv
        //    87: aload           element$iv$iv
        //    89: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    92: astore          it
        //    94: iconst_0       
        //    95: istore          $i$a$-filter-LazyJavaClassMemberScope$doesOverrideRenamedBuiltins$builtinSpecialFromSuperTypes$1
        //    97: aload           it
        //    99: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   102: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.doesOverrideBuiltinWithDifferentJvmName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z
        //   105: ifeq            68
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            68
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: astore_3        /* builtinSpecialFromSuperTypes */
        //   128: aload_3         /* builtinSpecialFromSuperTypes */
        //   129: invokeinterface java/util/List.isEmpty:()Z
        //   134: ifeq            139
        //   137: iconst_0       
        //   138: ireturn        
        //   139: aload_0         /* this */
        //   140: aload_1         /* $this$doesOverrideRenamedBuiltins */
        //   141: aload_2         /* builtinName */
        //   142: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.createRenamedCopy:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   145: astore          methodDescriptor
        //   147: aload_3         /* builtinSpecialFromSuperTypes */
        //   148: checkcast       Ljava/lang/Iterable;
        //   151: astore          $this$any$iv
        //   153: iconst_0       
        //   154: istore          $i$f$any
        //   156: aload           $this$any$iv
        //   158: instanceof      Ljava/util/Collection;
        //   161: ifeq            181
        //   164: aload           $this$any$iv
        //   166: checkcast       Ljava/util/Collection;
        //   169: invokeinterface java/util/Collection.isEmpty:()Z
        //   174: ifeq            181
        //   177: iconst_0       
        //   178: goto            238
        //   181: aload           $this$any$iv
        //   183: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   188: astore          7
        //   190: aload           7
        //   192: invokeinterface java/util/Iterator.hasNext:()Z
        //   197: ifeq            237
        //   200: aload           7
        //   202: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   207: astore          element$iv
        //   209: aload           element$iv
        //   211: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   214: astore          it
        //   216: iconst_0       
        //   217: istore          $i$a$-any-LazyJavaClassMemberScope$doesOverrideRenamedBuiltins$1
        //   219: aload_0         /* this */
        //   220: aload           it
        //   222: aload           methodDescriptor
        //   224: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   227: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.doesOverrideRenamedDescriptor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Z
        //   230: ifeq            190
        //   233: iconst_1       
        //   234: goto            238
        //   237: iconst_0       
        //   238: ireturn        
        //    StackMapTable: 00 08 5A 07 01 EF FF 00 29 00 0A 07 00 02 07 01 DB 07 01 EF 00 00 00 00 07 00 D1 00 07 00 DB 00 00 F9 00 34 FF 00 11 00 04 07 00 02 07 01 DB 07 01 EF 07 01 C6 00 00 FF 00 29 00 06 07 00 02 00 00 00 07 01 DB 07 00 CA 00 00 FF 00 08 00 08 07 00 02 00 00 00 07 01 DB 00 00 07 00 DB 00 00 FF 00 2E 00 00 00 00 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean doesOverrideSuspendFunction(final SimpleFunctionDescriptor $this$doesOverrideSuspendFunction) {
        final SimpleFunctionDescriptor suspendView2 = this.createSuspendView($this$doesOverrideSuspendFunction);
        if (suspendView2 == null) {
            return false;
        }
        final SimpleFunctionDescriptor suspendView = suspendView2;
        final Name name = $this$doesOverrideSuspendFunction.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        final Iterable $this$any$iv = this.getFunctionsFromSupertypes(name);
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final SimpleFunctionDescriptor overriddenCandidate = (SimpleFunctionDescriptor)element$iv;
                final int n = 0;
                if (overriddenCandidate.isSuspend() && this.doesOverride(suspendView, overriddenCandidate)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private final SimpleFunctionDescriptor createSuspendView(final SimpleFunctionDescriptor $this$createSuspendView) {
        final List<ValueParameterDescriptor> valueParameters = $this$createSuspendView.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        final ValueParameterDescriptor valueParameterDescriptor = CollectionsKt___CollectionsKt.lastOrNull((List<? extends ValueParameterDescriptor>)valueParameters);
        if (valueParameterDescriptor != null) {
            final ValueParameterDescriptor it = valueParameterDescriptor;
            final int n = 0;
            final ClassifierDescriptor declarationDescriptor = it.getType().getConstructor().getDeclarationDescriptor();
            FqName safe = null;
            Label_0110: {
                if (declarationDescriptor != null) {
                    final FqNameUnsafe fqNameUnsafe = DescriptorUtilsKt.getFqNameUnsafe(declarationDescriptor);
                    if (fqNameUnsafe != null) {
                        final FqNameUnsafe p0 = fqNameUnsafe;
                        final int n2 = 0;
                        final FqNameUnsafe fqNameUnsafe2 = p0.isSafe() ? p0 : null;
                        if (fqNameUnsafe2 != null) {
                            safe = fqNameUnsafe2.toSafe();
                            break Label_0110;
                        }
                    }
                }
                safe = null;
            }
            final ValueParameterDescriptor valueParameterDescriptor2 = Intrinsics.areEqual(safe, StandardNames.CONTINUATION_INTERFACE_FQ_NAME) ? it : null;
            if (valueParameterDescriptor2 != null) {
                final ValueParameterDescriptor continuationParameter = valueParameterDescriptor2;
                final FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> copyBuilder = $this$createSuspendView.newCopyBuilder();
                final List<ValueParameterDescriptor> valueParameters2 = $this$createSuspendView.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters2, "getValueParameters(...)");
                final SimpleFunctionDescriptor functionDescriptor = (SimpleFunctionDescriptor)copyBuilder.setValueParameters((List<ValueParameterDescriptor>)CollectionsKt___CollectionsKt.dropLast((List<?>)valueParameters2, 1)).setReturnType(continuationParameter.getType().getArguments().get(0).getType()).build();
                final SimpleFunctionDescriptorImpl simpleFunctionDescriptorImpl = (SimpleFunctionDescriptorImpl)functionDescriptor;
                if (simpleFunctionDescriptorImpl != null) {
                    simpleFunctionDescriptorImpl.setSuspend(true);
                }
                return functionDescriptor;
            }
        }
        return null;
    }
    
    private final SimpleFunctionDescriptor createRenamedCopy(final SimpleFunctionDescriptor $this$createRenamedCopy, final Name builtinName) {
        final FunctionDescriptor.CopyBuilder $this$createRenamedCopy_u24lambda_u2417;
        final FunctionDescriptor.CopyBuilder copyBuilder = $this$createRenamedCopy_u24lambda_u2417 = $this$createRenamedCopy.newCopyBuilder();
        final int n = 0;
        $this$createRenamedCopy_u24lambda_u2417.setName(builtinName);
        $this$createRenamedCopy_u24lambda_u2417.setSignatureChange();
        $this$createRenamedCopy_u24lambda_u2417.setPreserveSourceElement();
        final FunctionDescriptor build = copyBuilder.build();
        Intrinsics.checkNotNull(build);
        return (SimpleFunctionDescriptor)build;
    }
    
    private final boolean doesOverrideRenamedDescriptor(final SimpleFunctionDescriptor superDescriptor, final FunctionDescriptor subDescriptor) {
        final FunctionDescriptor object = BuiltinMethodsWithDifferentJvmName.INSTANCE.isRemoveAtByIndex(superDescriptor) ? subDescriptor.getOriginal() : subDescriptor;
        Intrinsics.checkNotNull(object);
        final FunctionDescriptor subDescriptorToCheck = object;
        return this.doesOverride(subDescriptorToCheck, superDescriptor);
    }
    
    private final boolean doesOverride(final CallableDescriptor $this$doesOverride, final CallableDescriptor superDescriptor) {
        final OverridingUtil.OverrideCompatibilityInfo.Result result = OverridingUtil.DEFAULT.isOverridableByWithoutExternalConditions(superDescriptor, $this$doesOverride, true).getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        final OverridingUtil.OverrideCompatibilityInfo.Result commonOverridabilityResult = result;
        return commonOverridabilityResult == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && !JavaIncompatibilityRulesOverridabilityCondition.Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(superDescriptor, $this$doesOverride);
    }
    
    private final SimpleFunctionDescriptor findGetterOverride(final PropertyDescriptor $this$findGetterOverride, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        final PropertyGetterDescriptor getter = $this$findGetterOverride.getGetter();
        final PropertyGetterDescriptor propertyGetterDescriptor;
        final PropertyGetterDescriptor overriddenBuiltinProperty = propertyGetterDescriptor = ((getter != null) ? SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(getter) : null);
        final String specialGetterName = (propertyGetterDescriptor != null) ? ClassicBuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName(propertyGetterDescriptor) : null;
        if (specialGetterName != null && !SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(this.getOwnerDescriptor(), overriddenBuiltinProperty)) {
            return this.findGetterByName($this$findGetterOverride, specialGetterName, functions);
        }
        final String string = $this$findGetterOverride.getName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        return this.findGetterByName($this$findGetterOverride, JvmAbi.getterName(string), functions);
    }
    
    private final SimpleFunctionDescriptor findGetterByName(final PropertyDescriptor $this$findGetterByName, final String getterName, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        final Name identifier = Name.identifier(getterName);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        for (final SimpleFunctionDescriptor descriptor : (Iterable)functions.invoke(identifier)) {
            final int n = 0;
            SimpleFunctionDescriptor simpleFunctionDescriptor;
            if (descriptor.getValueParameters().size() != 0) {
                simpleFunctionDescriptor = null;
            }
            else {
                final SimpleFunctionDescriptor it = descriptor;
                final int n2 = 0;
                final KotlinTypeChecker default1 = KotlinTypeChecker.DEFAULT;
                final KotlinType returnType = descriptor.getReturnType();
                simpleFunctionDescriptor = ((returnType != null && default1.isSubtypeOf(returnType, $this$findGetterByName.getType())) ? it : null);
            }
            final SimpleFunctionDescriptor simpleFunctionDescriptor2 = simpleFunctionDescriptor;
            if (simpleFunctionDescriptor2 != null) {
                return simpleFunctionDescriptor2;
            }
        }
        return null;
    }
    
    private final SimpleFunctionDescriptor findSetterOverride(final PropertyDescriptor $this$findSetterOverride, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        final String string = $this$findSetterOverride.getName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final Name identifier = Name.identifier(JvmAbi.setterName(string));
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        for (final SimpleFunctionDescriptor descriptor : (Iterable)functions.invoke(identifier)) {
            final int n = 0;
            SimpleFunctionDescriptor simpleFunctionDescriptor;
            if (descriptor.getValueParameters().size() != 1) {
                simpleFunctionDescriptor = null;
            }
            else {
                final KotlinType returnType = descriptor.getReturnType();
                if (returnType == null) {
                    simpleFunctionDescriptor = null;
                }
                else if (!KotlinBuiltIns.isUnit(returnType)) {
                    simpleFunctionDescriptor = null;
                }
                else {
                    final SimpleFunctionDescriptor it = descriptor;
                    final int n2 = 0;
                    final KotlinTypeChecker default1 = KotlinTypeChecker.DEFAULT;
                    final List<ValueParameterDescriptor> valueParameters = descriptor.getValueParameters();
                    Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
                    simpleFunctionDescriptor = (default1.equalTypes(((ValueParameterDescriptor)CollectionsKt___CollectionsKt.single((List<?>)valueParameters)).getType(), $this$findSetterOverride.getType()) ? it : null);
                }
            }
            final SimpleFunctionDescriptor simpleFunctionDescriptor2 = simpleFunctionDescriptor;
            if (simpleFunctionDescriptor2 != null) {
                return simpleFunctionDescriptor2;
            }
        }
        return null;
    }
    
    private final boolean doesClassOverridesProperty(final PropertyDescriptor property, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        if (JavaDescriptorUtilKt.isJavaField(property)) {
            return false;
        }
        final SimpleFunctionDescriptor getter = this.findGetterOverride(property, functions);
        final SimpleFunctionDescriptor setter = this.findSetterOverride(property, functions);
        return getter != null && (!property.isVar() || (setter != null && setter.getModality() == getter.getModality()));
    }
    
    @Override
    protected void computeNonDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "result"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* name */
        //     8: ldc_w           "name"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* this */
        //    15: aload_2         /* name */
        //    16: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getFunctionsFromSupertypes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set;
        //    19: astore_3        /* functionsFromSupertypes */
        //    20: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion;
        //    23: aload_2         /* name */
        //    24: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/SpecialGenericSignatures$Companion.getSameAsRenamedInJvmBuiltin:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Z
        //    27: ifne            251
        //    30: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature;
        //    33: aload_2         /* name */
        //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/BuiltinMethodsWithSpecialGenericSignature.getSameAsBuiltinMethodWithErasedValueParameters:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Z
        //    37: ifne            251
        //    40: aload_3         /* functionsFromSupertypes */
        //    41: checkcast       Ljava/lang/Iterable;
        //    44: astore          $this$none$iv
        //    46: iconst_0       
        //    47: istore          $i$f$none
        //    49: aload           $this$none$iv
        //    51: instanceof      Ljava/util/Collection;
        //    54: ifeq            74
        //    57: aload           $this$none$iv
        //    59: checkcast       Ljava/util/Collection;
        //    62: invokeinterface java/util/Collection.isEmpty:()Z
        //    67: ifeq            74
        //    70: iconst_1       
        //    71: goto            127
        //    74: aload           $this$none$iv
        //    76: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    81: astore          6
        //    83: aload           6
        //    85: invokeinterface java/util/Iterator.hasNext:()Z
        //    90: ifeq            126
        //    93: aload           6
        //    95: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   100: astore          element$iv
        //   102: aload           element$iv
        //   104: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   107: astore          p0
        //   109: iconst_0       
        //   110: istore          $i$a$-none-LazyJavaClassMemberScope$computeNonDeclaredFunctions$1
        //   112: aload           p0
        //   114: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.isSuspend:()Z
        //   119: ifeq            83
        //   122: iconst_0       
        //   123: goto            127
        //   126: iconst_1       
        //   127: ifeq            251
        //   130: aload_0         /* this */
        //   131: aload_1         /* result */
        //   132: aload_2         /* name */
        //   133: aload_3         /* functionsFromSupertypes */
        //   134: checkcast       Ljava/lang/Iterable;
        //   137: astore          4
        //   139: astore          18
        //   141: astore          17
        //   143: astore          16
        //   145: iconst_0       
        //   146: istore          $i$f$filter
        //   148: aload           $this$filter$iv
        //   150: astore          6
        //   152: new             Ljava/util/ArrayList;
        //   155: dup            
        //   156: invokespecial   java/util/ArrayList.<init>:()V
        //   159: checkcast       Ljava/util/Collection;
        //   162: astore          destination$iv$iv
        //   164: iconst_0       
        //   165: istore          $i$f$filterTo
        //   167: aload           $this$filterTo$iv$iv
        //   169: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   174: astore          9
        //   176: aload           9
        //   178: invokeinterface java/util/Iterator.hasNext:()Z
        //   183: ifeq            227
        //   186: aload           9
        //   188: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   193: astore          element$iv$iv
        //   195: aload           element$iv$iv
        //   197: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   200: astore          it
        //   202: iconst_0       
        //   203: istore          $i$a$-filter-LazyJavaClassMemberScope$computeNonDeclaredFunctions$2
        //   205: aload_0         /* this */
        //   206: aload           it
        //   208: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.isVisibleAsFunctionInCurrentClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;)Z
        //   211: ifeq            176
        //   214: aload           destination$iv$iv
        //   216: aload           element$iv$iv
        //   218: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   223: pop            
        //   224: goto            176
        //   227: aload           destination$iv$iv
        //   229: checkcast       Ljava/util/List;
        //   232: nop            
        //   233: astore          19
        //   235: aload           16
        //   237: aload           17
        //   239: aload           18
        //   241: aload           19
        //   243: checkcast       Ljava/util/Collection;
        //   246: iconst_0       
        //   247: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addFunctionFromSupertypes:(Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Z)V
        //   250: return         
        //   251: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet$Companion;
        //   254: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet$Companion.create:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet;
        //   257: astore          specialBuiltinsFromSuperTypes
        //   259: aload_2         /* name */
        //   260: aload_3         /* functionsFromSupertypes */
        //   261: checkcast       Ljava/util/Collection;
        //   264: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   267: checkcast       Ljava/util/Collection;
        //   270: aload_0         /* this */
        //   271: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   274: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter.DO_NOTHING:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //   277: aload_0         /* this */
        //   278: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   281: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   284: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getKotlinTypeChecker:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker;
        //   287: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker.getOverridingUtil:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil;
        //   292: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.resolveOverridesForNonStaticMembers:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil;)Ljava/util/Collection;
        //   295: dup            
        //   296: ldc_w           "resolveOverridesForNonStaticMembers(...)"
        //   299: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   302: astore          mergedFunctionFromSuperTypes
        //   304: aload_0         /* this */
        //   305: aload_2         /* name */
        //   306: aload_1         /* result */
        //   307: aload           mergedFunctionFromSuperTypes
        //   309: aload_1         /* result */
        //   310: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope$computeNonDeclaredFunctions$3;
        //   313: dup            
        //   314: aload_0         /* this */
        //   315: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope$computeNonDeclaredFunctions$3.<init>:(Ljava/lang/Object;)V
        //   318: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   321: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addOverriddenSpecialMethods:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   324: aload_0         /* this */
        //   325: aload_2         /* name */
        //   326: aload_1         /* result */
        //   327: aload           mergedFunctionFromSuperTypes
        //   329: aload           specialBuiltinsFromSuperTypes
        //   331: checkcast       Ljava/util/Collection;
        //   334: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope$computeNonDeclaredFunctions$4;
        //   337: dup            
        //   338: aload_0         /* this */
        //   339: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope$computeNonDeclaredFunctions$4.<init>:(Ljava/lang/Object;)V
        //   342: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   345: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addOverriddenSpecialMethods:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   348: aload_3         /* functionsFromSupertypes */
        //   349: checkcast       Ljava/lang/Iterable;
        //   352: astore          $this$filter$iv
        //   354: iconst_0       
        //   355: istore          $i$f$filter
        //   357: aload           $this$filter$iv
        //   359: astore          9
        //   361: new             Ljava/util/ArrayList;
        //   364: dup            
        //   365: invokespecial   java/util/ArrayList.<init>:()V
        //   368: checkcast       Ljava/util/Collection;
        //   371: astore          destination$iv$iv
        //   373: iconst_0       
        //   374: istore          $i$f$filterTo
        //   376: aload           $this$filterTo$iv$iv
        //   378: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   383: astore          12
        //   385: aload           12
        //   387: invokeinterface java/util/Iterator.hasNext:()Z
        //   392: ifeq            436
        //   395: aload           12
        //   397: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   402: astore          element$iv$iv
        //   404: aload           element$iv$iv
        //   406: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   409: astore          it
        //   411: iconst_0       
        //   412: istore          $i$a$-filter-LazyJavaClassMemberScope$computeNonDeclaredFunctions$visibleFunctionsFromSupertypes$1
        //   414: aload_0         /* this */
        //   415: aload           it
        //   417: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.isVisibleAsFunctionInCurrentClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;)Z
        //   420: ifeq            385
        //   423: aload           destination$iv$iv
        //   425: aload           element$iv$iv
        //   427: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   432: pop            
        //   433: goto            385
        //   436: aload           destination$iv$iv
        //   438: checkcast       Ljava/util/List;
        //   441: nop            
        //   442: checkcast       Ljava/util/Collection;
        //   445: aload           specialBuiltinsFromSuperTypes
        //   447: checkcast       Ljava/lang/Iterable;
        //   450: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   453: astore          visibleFunctionsFromSupertypes
        //   455: aload_0         /* this */
        //   456: aload_1         /* result */
        //   457: aload_2         /* name */
        //   458: aload           visibleFunctionsFromSupertypes
        //   460: checkcast       Ljava/util/Collection;
        //   463: iconst_1       
        //   464: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.addFunctionFromSupertypes:(Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Z)V
        //   467: return         
        //    Signature:
        //  (Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)V
        //    StackMapTable: 00 09 FD 00 4A 07 03 A3 07 00 CA FF 00 08 00 07 07 00 02 07 00 D1 07 01 EF 07 03 A3 00 00 07 00 DB 00 00 F8 00 2A 40 01 FF 00 30 00 13 07 00 02 00 00 00 00 00 00 07 00 D1 00 07 00 DB 00 00 00 00 00 00 07 00 02 07 00 D1 07 01 EF 00 00 FF 00 32 00 13 00 00 00 00 00 00 00 07 00 D1 00 00 00 00 00 00 00 00 07 00 02 07 00 D1 07 01 EF 00 00 FF 00 17 00 04 07 00 02 07 00 D1 07 01 EF 07 03 A3 00 00 FF 00 85 00 0D 07 00 02 07 00 D1 07 01 EF 00 07 00 43 00 00 00 00 00 07 00 D1 00 07 00 DB 00 00 F9 00 32
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void addFunctionFromSupertypes(final Collection<SimpleFunctionDescriptor> result, final Name name, final Collection<? extends SimpleFunctionDescriptor> functionsFromSupertypes, final boolean isSpecialBuiltinName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_3         /* functionsFromSupertypes */
        //     2: aload_1         /* result */
        //     3: aload_0         /* this */
        //     4: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     7: aload_0         /* this */
        //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getErrorReporter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //    17: aload_0         /* this */
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    21: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    24: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getKotlinTypeChecker:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker;
        //    27: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker.getOverridingUtil:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil;
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.resolveOverridesForNonStaticMembers:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil;)Ljava/util/Collection;
        //    35: dup            
        //    36: ldc_w           "resolveOverridesForNonStaticMembers(...)"
        //    39: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    42: astore          additionalOverrides
        //    44: iload           isSpecialBuiltinName
        //    46: ifne            60
        //    49: aload_1         /* result */
        //    50: aload           additionalOverrides
        //    52: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //    57: goto            230
        //    60: aload_1         /* result */
        //    61: aload           additionalOverrides
        //    63: checkcast       Ljava/lang/Iterable;
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //    69: astore          allDescriptors
        //    71: aload_1         /* result */
        //    72: aload           additionalOverrides
        //    74: checkcast       Ljava/lang/Iterable;
        //    77: astore          7
        //    79: astore          17
        //    81: iconst_0       
        //    82: istore          $i$f$map
        //    84: aload           $this$map$iv
        //    86: astore          9
        //    88: new             Ljava/util/ArrayList;
        //    91: dup            
        //    92: aload           $this$map$iv
        //    94: bipush          10
        //    96: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    99: invokespecial   java/util/ArrayList.<init>:(I)V
        //   102: checkcast       Ljava/util/Collection;
        //   105: astore          destination$iv$iv
        //   107: iconst_0       
        //   108: istore          $i$f$mapTo
        //   110: aload           $this$mapTo$iv$iv
        //   112: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   117: astore          12
        //   119: aload           12
        //   121: invokeinterface java/util/Iterator.hasNext:()Z
        //   126: ifeq            213
        //   129: aload           12
        //   131: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   136: astore          item$iv$iv
        //   138: aload           destination$iv$iv
        //   140: aload           item$iv$iv
        //   142: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   145: astore          14
        //   147: astore          18
        //   149: iconst_0       
        //   150: istore          $i$a$-map-LazyJavaClassMemberScope$addFunctionFromSupertypes$1
        //   152: aload           resolvedOverride
        //   154: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   157: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/SpecialBuiltinMembers.getOverriddenSpecialBuiltin:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;
        //   160: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   163: dup            
        //   164: ifnonnull       178
        //   167: pop            
        //   168: aload           resolvedOverride
        //   170: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   173: aload           resolvedOverride
        //   175: goto            201
        //   178: astore          overriddenBuiltin
        //   180: aload_0         /* this */
        //   181: aload           resolvedOverride
        //   183: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   186: aload           resolvedOverride
        //   188: aload           overriddenBuiltin
        //   190: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   193: aload           allDescriptors
        //   195: checkcast       Ljava/util/Collection;
        //   198: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Ljava/util/Collection;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   201: aload           18
        //   203: swap           
        //   204: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   209: pop            
        //   210: goto            119
        //   213: aload           destination$iv$iv
        //   215: checkcast       Ljava/util/List;
        //   218: nop            
        //   219: aload           17
        //   221: swap           
        //   222: checkcast       Ljava/util/Collection;
        //   225: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //   230: pop            
        //   231: return         
        //    Signature:
        //  (Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;Z)V
        //    StackMapTable: 00 06 FF 00 3C 00 06 07 00 02 07 00 D1 00 00 00 07 00 D1 00 00 FF 00 3A 00 12 07 00 02 00 00 00 00 00 07 01 C6 00 00 00 07 00 D1 00 07 00 DB 00 00 00 00 07 00 D1 00 00 FF 00 3A 00 13 07 00 02 00 00 00 00 00 07 01 C6 00 00 00 07 00 D1 00 07 00 DB 00 07 01 DB 00 00 07 00 D1 07 00 D1 00 01 07 01 DB FF 00 16 00 13 07 00 02 00 00 00 00 00 07 01 C6 00 00 00 07 00 D1 00 07 00 DB 00 00 00 00 07 00 D1 07 00 D1 00 01 07 01 DB FF 00 0B 00 12 00 00 00 00 00 00 00 00 00 00 07 00 D1 00 00 00 00 00 00 07 00 D1 00 00 FF 00 10 00 00 00 01 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void addOverriddenSpecialMethods(final Name name, final Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions, final Collection<? extends SimpleFunctionDescriptor> candidatesForOverride, final Collection<SimpleFunctionDescriptor> result, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        for (final SimpleFunctionDescriptor descriptor : candidatesForOverride) {
            CollectionsKt.addIfNotNull(result, this.obtainOverrideForBuiltinWithDifferentJvmName(descriptor, functions, name, alreadyDeclaredFunctions));
            CollectionsKt.addIfNotNull(result, this.obtainOverrideForBuiltInWithErasedValueParametersInJava(descriptor, functions, alreadyDeclaredFunctions));
            CollectionsKt.addIfNotNull(result, this.obtainOverrideForSuspend(descriptor, functions));
        }
    }
    
    private final SimpleFunctionDescriptor obtainOverrideForBuiltInWithErasedValueParametersInJava(final SimpleFunctionDescriptor descriptor, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions, final Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions) {
        final FunctionDescriptor overriddenBuiltinFunctionWithErasedValueParametersInJava = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(descriptor);
        if (overriddenBuiltinFunctionWithErasedValueParametersInJava == null) {
            return null;
        }
        final FunctionDescriptor overriddenBuiltin = overriddenBuiltinFunctionWithErasedValueParametersInJava;
        final SimpleFunctionDescriptor overrideForBuiltinFunctionWithErasedParameterIfNeeded = this.createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(overriddenBuiltin, functions);
        if (overrideForBuiltinFunctionWithErasedParameterIfNeeded != null) {
            final SimpleFunctionDescriptor p0 = overrideForBuiltinFunctionWithErasedParameterIfNeeded;
            final int n = 0;
            final SimpleFunctionDescriptor $this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden = this.isVisibleAsFunctionInCurrentClass(p0) ? p0 : null;
            if ($this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden != null) {
                return this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden($this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden, overriddenBuiltin, alreadyDeclaredFunctions);
            }
        }
        return null;
    }
    
    private final SimpleFunctionDescriptor obtainOverrideForBuiltinWithDifferentJvmName(final SimpleFunctionDescriptor descriptor, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions, final Name name, final Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions) {
        final SimpleFunctionDescriptor simpleFunctionDescriptor = SpecialBuiltinMembers.getOverriddenBuiltinWithDifferentJvmName(descriptor);
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        final SimpleFunctionDescriptor overriddenBuiltin = simpleFunctionDescriptor;
        final String jvmMethodNameIfSpecial = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(overriddenBuiltin);
        Intrinsics.checkNotNull(jvmMethodNameIfSpecial);
        final String nameInJava = jvmMethodNameIfSpecial;
        final Name identifier = Name.identifier(nameInJava);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        for (final SimpleFunctionDescriptor method : (Collection)functions.invoke(identifier)) {
            final SimpleFunctionDescriptor renamedCopy = this.createRenamedCopy(method, name);
            if (this.doesOverrideRenamedDescriptor(overriddenBuiltin, renamedCopy)) {
                return this.createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(renamedCopy, overriddenBuiltin, alreadyDeclaredFunctions);
            }
        }
        return null;
    }
    
    private final SimpleFunctionDescriptor obtainOverrideForSuspend(final SimpleFunctionDescriptor descriptor, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        if (!descriptor.isSuspend()) {
            return null;
        }
        final Name name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        for (final SimpleFunctionDescriptor overrideCandidate : (Iterable)functions.invoke(name)) {
            final int n = 0;
            final SimpleFunctionDescriptor suspendView2 = this.createSuspendView(overrideCandidate);
            SimpleFunctionDescriptor simpleFunctionDescriptor;
            if (suspendView2 != null) {
                final SimpleFunctionDescriptor suspendView = suspendView2;
                final int n2 = 0;
                simpleFunctionDescriptor = (this.doesOverride(suspendView, descriptor) ? suspendView : null);
            }
            else {
                simpleFunctionDescriptor = null;
            }
            final SimpleFunctionDescriptor simpleFunctionDescriptor2 = simpleFunctionDescriptor;
            if (simpleFunctionDescriptor2 != null) {
                return simpleFunctionDescriptor2;
            }
        }
        return null;
    }
    
    private final SimpleFunctionDescriptor createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden(final SimpleFunctionDescriptor $this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden, final CallableDescriptor specialBuiltin, final Collection<? extends SimpleFunctionDescriptor> alreadyDeclaredFunctions) {
        final Iterable $this$none$iv = alreadyDeclaredFunctions;
        final int $i$f$none = 0;
        boolean b = false;
        Label_0117: {
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                b = true;
            }
            else {
                for (final Object element$iv : $this$none$iv) {
                    final SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv;
                    final int n = 0;
                    if (!Intrinsics.areEqual($this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden, it) && it.getInitialSignatureDescriptor() == null && this.doesOverride(it, specialBuiltin)) {
                        b = false;
                        break Label_0117;
                    }
                }
                b = true;
            }
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        if (b) {
            simpleFunctionDescriptor = $this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden;
        }
        else {
            final SimpleFunctionDescriptor build = (SimpleFunctionDescriptor)$this$createHiddenCopyIfBuiltinAlreadyAccidentallyOverridden.newCopyBuilder().setHiddenToOvercomeSignatureClash().build();
            Intrinsics.checkNotNull(build);
            simpleFunctionDescriptor = build;
        }
        return simpleFunctionDescriptor;
    }
    
    private final SimpleFunctionDescriptor createOverrideForBuiltinFunctionWithErasedParameterIfNeeded(final FunctionDescriptor overridden, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* overridden */
        //     2: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //     7: dup            
        //     8: ldc_w           "getName(...)"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    19: checkcast       Ljava/lang/Iterable;
        //    22: astore          $this$firstOrNull$iv
        //    24: iconst_0       
        //    25: istore          $i$f$firstOrNull
        //    27: aload           $this$firstOrNull$iv
        //    29: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    34: astore          6
        //    36: aload           6
        //    38: invokeinterface java/util/Iterator.hasNext:()Z
        //    43: ifeq            80
        //    46: aload           6
        //    48: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    53: astore          element$iv
        //    55: aload           element$iv
        //    57: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    60: astore          it
        //    62: iconst_0       
        //    63: istore          $i$a$-firstOrNull-LazyJavaClassMemberScope$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded$1
        //    65: aload_0         /* this */
        //    66: aload           it
        //    68: aload_1         /* overridden */
        //    69: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.hasSameJvmDescriptorButDoesNotOverride:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Z
        //    72: ifeq            36
        //    75: aload           element$iv
        //    77: goto            81
        //    80: aconst_null    
        //    81: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    84: astore_3       
        //    85: aload_3        
        //    86: ifnull          310
        //    89: aload_3        
        //    90: astore          override
        //    92: iconst_0       
        //    93: istore          $i$a$-let-LazyJavaClassMemberScope$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded$2
        //    95: aload           override
        //    97: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.newCopyBuilder:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   102: astore          7
        //   104: aload           7
        //   106: astore          $this$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded_u24lambda_u2433_u24lambda_u2432
        //   108: iconst_0       
        //   109: istore          $i$a$-apply-LazyJavaClassMemberScope$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded$2$1
        //   111: aload           $this$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded_u24lambda_u2433_u24lambda_u2432
        //   113: aload_1         /* overridden */
        //   114: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getValueParameters:()Ljava/util/List;
        //   119: dup            
        //   120: ldc_w           "getValueParameters(...)"
        //   123: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   126: checkcast       Ljava/lang/Iterable;
        //   129: astore          10
        //   131: astore          11
        //   133: iconst_0       
        //   134: istore          $i$f$map
        //   136: aload           $this$map$iv
        //   138: astore          13
        //   140: new             Ljava/util/ArrayList;
        //   143: dup            
        //   144: aload           $this$map$iv
        //   146: bipush          10
        //   148: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   151: invokespecial   java/util/ArrayList.<init>:(I)V
        //   154: checkcast       Ljava/util/Collection;
        //   157: astore          destination$iv$iv
        //   159: iconst_0       
        //   160: istore          $i$f$mapTo
        //   162: aload           $this$mapTo$iv$iv
        //   164: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   169: astore          16
        //   171: aload           16
        //   173: invokeinterface java/util/Iterator.hasNext:()Z
        //   178: ifeq            223
        //   181: aload           16
        //   183: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   188: astore          item$iv$iv
        //   190: aload           destination$iv$iv
        //   192: aload           item$iv$iv
        //   194: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;
        //   197: astore          18
        //   199: astore          19
        //   201: iconst_0       
        //   202: istore          $i$a$-map-LazyJavaClassMemberScope$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded$2$1$1
        //   204: aload           p0
        //   206: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   211: aload           19
        //   213: swap           
        //   214: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   219: pop            
        //   220: goto            171
        //   223: aload           destination$iv$iv
        //   225: checkcast       Ljava/util/List;
        //   228: nop            
        //   229: aload           11
        //   231: swap           
        //   232: checkcast       Ljava/util/Collection;
        //   235: aload           override
        //   237: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getValueParameters:()Ljava/util/List;
        //   242: dup            
        //   243: ldc_w           "getValueParameters(...)"
        //   246: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   249: checkcast       Ljava/util/Collection;
        //   252: aload_1         /* overridden */
        //   253: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //   256: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/UtilKt.copyValueParameters:(Ljava/util/Collection;Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;)Ljava/util/List;
        //   259: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setValueParameters:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   264: pop            
        //   265: aload           $this$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded_u24lambda_u2433_u24lambda_u2432
        //   267: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setSignatureChange:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   272: pop            
        //   273: aload           $this$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded_u24lambda_u2433_u24lambda_u2432
        //   275: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setPreserveSourceElement:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   280: pop            
        //   281: aload           $this$createOverrideForBuiltinFunctionWithErasedParameterIfNeeded_u24lambda_u2433_u24lambda_u2432
        //   283: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor.HAS_ERASED_VALUE_PARAMETERS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;
        //   286: iconst_1       
        //   287: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   290: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.putUserData:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor$UserDataKey;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   295: pop            
        //   296: nop            
        //   297: aload           7
        //   299: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.build:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   304: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   307: goto            311
        //   310: aconst_null    
        //   311: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;+Ljava/util/Collection<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //    StackMapTable: 00 07 FF 00 24 00 07 07 00 02 07 00 11 00 00 00 00 07 00 DB 00 00 FF 00 2B 00 02 00 07 00 11 00 00 40 07 02 6B FF 00 59 00 11 00 07 00 11 00 00 00 07 01 DB 00 07 00 0F 07 00 0F 00 00 07 00 0F 00 00 07 00 D1 00 07 00 DB 00 00 F9 00 33 FF 00 56 00 00 00 00 40 07 01 DB
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Set<SimpleFunctionDescriptor> getFunctionsFromSupertypes(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.computeSupertypes:()Ljava/util/Collection;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_2       
        //     8: new             Ljava/util/LinkedHashSet;
        //    11: dup            
        //    12: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    15: checkcast       Ljava/util/Collection;
        //    18: astore_3        /* destination$iv */
        //    19: iconst_0       
        //    20: istore          $i$f$flatMapTo
        //    22: aload_2         /* $this$flatMapTo$iv */
        //    23: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    28: astore          5
        //    30: aload           5
        //    32: invokeinterface java/util/Iterator.hasNext:()Z
        //    37: ifeq            91
        //    40: aload           5
        //    42: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    47: astore          element$iv
        //    49: aload           element$iv
        //    51: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    54: astore          it
        //    56: iconst_0       
        //    57: istore          $i$a$-flatMapTo-LazyJavaClassMemberScope$getFunctionsFromSupertypes$1
        //    59: aload           it
        //    61: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    64: aload_1         /* name */
        //    65: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.WHEN_GET_SUPER_MEMBERS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //    68: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //    71: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    76: checkcast       Ljava/lang/Iterable;
        //    79: astore          list$iv
        //    81: aload_3         /* destination$iv */
        //    82: aload           list$iv
        //    84: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    87: pop            
        //    88: goto            30
        //    91: aload_3         /* destination$iv */
        //    92: checkcast       Ljava/util/Set;
        //    95: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 02 FF 00 1E 00 06 00 07 01 EF 00 07 00 D1 00 07 00 DB 00 00 FF 00 3C 00 04 00 00 00 07 00 D1 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    protected void computeImplicitlyDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.jClass.isRecord() && this.getDeclaredMemberIndex().invoke().findRecordComponentByName(name) != null) {
            final Iterable $this$none$iv = result;
            final int $i$f$none = 0;
            boolean b = false;
            Label_0128: {
                if (((Collection)$this$none$iv).isEmpty()) {
                    b = true;
                }
                else {
                    for (final Object element$iv : $this$none$iv) {
                        final SimpleFunctionDescriptor it = (SimpleFunctionDescriptor)element$iv;
                        final int n = 0;
                        if (it.getValueParameters().isEmpty()) {
                            b = false;
                            break Label_0128;
                        }
                    }
                    b = true;
                }
            }
            if (b) {
                final JavaRecordComponent recordComponentByName = this.getDeclaredMemberIndex().invoke().findRecordComponentByName(name);
                Intrinsics.checkNotNull(recordComponentByName);
                result.add(this.resolveRecordComponentToFunctionDescriptor(recordComponentByName));
            }
        }
        this.getC().getComponents().getSyntheticPartsProvider().generateMethods(this.getOwnerDescriptor(), name, result, this.getC());
    }
    
    private final JavaMethodDescriptor resolveRecordComponentToFunctionDescriptor(final JavaRecordComponent recordComponent) {
        final Annotations annotations = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), recordComponent);
        final JavaMethodDescriptor javaMethod = JavaMethodDescriptor.createJavaMethod(this.getOwnerDescriptor(), annotations, recordComponent.getName(), this.getC().getComponents().getSourceElementFactory().source(recordComponent), true);
        Intrinsics.checkNotNullExpressionValue(javaMethod, "createJavaMethod(...)");
        final JavaMethodDescriptor functionDescriptorImpl = javaMethod;
        final JavaTypeAttributes returnTypeAttrs = JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, false, false, null, 6, null);
        final KotlinType returnType = this.getC().getTypeResolver().transformJavaType(recordComponent.getType(), returnTypeAttrs);
        functionDescriptorImpl.initialize(null, this.getDispatchReceiverParameter(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), returnType, Modality.Companion.convertFromFlags(false, false, true), DescriptorVisibilities.PUBLIC, null);
        functionDescriptorImpl.setParameterNamesStatus(false, false);
        this.getC().getComponents().getJavaResolverCache().recordMethod(recordComponent, functionDescriptorImpl);
        return functionDescriptorImpl;
    }
    
    @Override
    protected void computeNonDeclaredProperties(@NotNull final Name name, @NotNull final Collection<PropertyDescriptor> result) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.jClass.isAnnotationType()) {
            this.computeAnnotationProperties(name, result);
        }
        final Set propertiesFromSupertypes = this.getPropertiesFromSupertypes(name);
        if (propertiesFromSupertypes.isEmpty()) {
            return;
        }
        final SmartSet handledProperties = SmartSet.Companion.create();
        final SmartSet propertiesOverridesFromSuperTypes = SmartSet.Companion.create();
        this.addPropertyOverrideByMethod(propertiesFromSupertypes, result, handledProperties, new LazyJavaClassMemberScope$$Lambda$7(this));
        this.addPropertyOverrideByMethod(SetsKt___SetsKt.minus((Set<? extends PropertyDescriptor>)propertiesFromSupertypes, (Iterable<? extends PropertyDescriptor>)handledProperties), propertiesOverridesFromSuperTypes, null, new LazyJavaClassMemberScope$$Lambda$8(this));
        final Collection<CallableMemberDescriptor> resolveOverridesForNonStaticMembers = DescriptorResolverUtils.resolveOverridesForNonStaticMembers(name, (Collection<CallableMemberDescriptor>)SetsKt___SetsKt.plus((Set<?>)propertiesFromSupertypes, (Iterable<?>)propertiesOverridesFromSuperTypes), (Collection<CallableMemberDescriptor>)result, this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter(), this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil());
        Intrinsics.checkNotNullExpressionValue(resolveOverridesForNonStaticMembers, "resolveOverridesForNonStaticMembers(...)");
        result.addAll((Collection<? extends CallableMemberDescriptor>)resolveOverridesForNonStaticMembers);
    }
    
    private final void addPropertyOverrideByMethod(final Set<? extends PropertyDescriptor> propertiesFromSupertypes, final Collection<PropertyDescriptor> result, final Set<PropertyDescriptor> handledProperties, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        for (final PropertyDescriptor property : propertiesFromSupertypes) {
            final JavaPropertyDescriptor newProperty = this.createPropertyDescriptorByMethods(property, functions);
            if (newProperty != null) {
                result.add(newProperty);
                if (handledProperties != null) {
                    handledProperties.add(property);
                }
                break;
            }
        }
    }
    
    private final void computeAnnotationProperties(final Name name, final Collection<PropertyDescriptor> result) {
        final JavaMethod javaMethod = CollectionsKt___CollectionsKt.singleOrNull((Iterable<? extends JavaMethod>)this.getDeclaredMemberIndex().invoke().findMethodsByName(name));
        if (javaMethod == null) {
            return;
        }
        final JavaMethod method = javaMethod;
        result.add(createPropertyDescriptorWithDefaultGetter$default(this, method, null, Modality.FINAL, 2, null));
    }
    
    private final JavaPropertyDescriptor createPropertyDescriptorWithDefaultGetter(final JavaMethod method, final KotlinType givenType, final Modality modality) {
        final Annotations annotations = LazyJavaAnnotationsKt.resolveAnnotations(this.getC(), method);
        final JavaPropertyDescriptor create = JavaPropertyDescriptor.create(this.getOwnerDescriptor(), annotations, modality, UtilsKt.toDescriptorVisibility(method.getVisibility()), false, method.getName(), this.getC().getComponents().getSourceElementFactory().source(method), false);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        final JavaPropertyDescriptor propertyDescriptor = create;
        final PropertyGetterDescriptorImpl defaultGetter = DescriptorFactory.createDefaultGetter(propertyDescriptor, Annotations.Companion.getEMPTY());
        Intrinsics.checkNotNullExpressionValue(defaultGetter, "createDefaultGetter(...)");
        final PropertyGetterDescriptorImpl getter = defaultGetter;
        propertyDescriptor.initialize(getter, null);
        KotlinType computeMethodReturnType = givenType;
        if (givenType == null) {
            computeMethodReturnType = this.computeMethodReturnType(method, ContextKt.childForMethod$default(this.getC(), propertyDescriptor, method, 0, 4, null));
        }
        final KotlinType returnType = computeMethodReturnType;
        propertyDescriptor.setType(returnType, CollectionsKt__CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), null, CollectionsKt__CollectionsKt.emptyList());
        getter.initialize(returnType);
        return propertyDescriptor;
    }
    
    static /* synthetic */ JavaPropertyDescriptor createPropertyDescriptorWithDefaultGetter$default(final LazyJavaClassMemberScope lazyJavaClassMemberScope, final JavaMethod method, KotlinType givenType, final Modality modality, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            givenType = null;
        }
        return lazyJavaClassMemberScope.createPropertyDescriptorWithDefaultGetter(method, givenType, modality);
    }
    
    private final JavaPropertyDescriptor createPropertyDescriptorByMethods(final PropertyDescriptor overriddenProperty, final Function1<? super Name, ? extends Collection<? extends SimpleFunctionDescriptor>> functions) {
        if (!this.doesClassOverridesProperty(overriddenProperty, functions)) {
            return null;
        }
        final SimpleFunctionDescriptor getterOverride = this.findGetterOverride(overriddenProperty, functions);
        Intrinsics.checkNotNull(getterOverride);
        final SimpleFunctionDescriptor getterMethod = getterOverride;
        SimpleFunctionDescriptor setterOverride;
        if (overriddenProperty.isVar()) {
            Intrinsics.checkNotNull(setterOverride = this.findSetterOverride(overriddenProperty, functions));
        }
        else {
            setterOverride = null;
        }
        final SimpleFunctionDescriptor simpleFunctionDescriptor;
        final SimpleFunctionDescriptor setterMethod = simpleFunctionDescriptor = setterOverride;
        boolean b;
        if (simpleFunctionDescriptor != null) {
            final SimpleFunctionDescriptor it = simpleFunctionDescriptor;
            final int n = 0;
            b = (it.getModality() == getterMethod.getModality());
        }
        else {
            b = true;
        }
        final boolean b2 = b;
        if (_Assertions.ENABLED && !b2) {
            final int n2 = 0;
            final StringBuilder append = new StringBuilder().append("Different accessors modalities when creating overrides for ").append(overriddenProperty).append(" in ").append(this.getOwnerDescriptor()).append("for getter is ").append(getterMethod.getModality()).append(", but for setter is ");
            final SimpleFunctionDescriptor simpleFunctionDescriptor2 = setterMethod;
            throw new AssertionError((Object)append.append((simpleFunctionDescriptor2 != null) ? simpleFunctionDescriptor2.getModality() : null).toString());
        }
        final JavaForKotlinOverridePropertyDescriptor javaForKotlinOverridePropertyDescriptor;
        final JavaForKotlinOverridePropertyDescriptor propertyDescriptor = javaForKotlinOverridePropertyDescriptor = new JavaForKotlinOverridePropertyDescriptor(this.getOwnerDescriptor(), getterMethod, setterMethod, overriddenProperty);
        final KotlinType returnType = getterMethod.getReturnType();
        Intrinsics.checkNotNull(returnType);
        javaForKotlinOverridePropertyDescriptor.setType(returnType, CollectionsKt__CollectionsKt.emptyList(), this.getDispatchReceiverParameter(), null, CollectionsKt__CollectionsKt.emptyList());
        final PropertyGetterDescriptorImpl $this$createPropertyDescriptorByMethods_u24lambda_u2440;
        final PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = $this$createPropertyDescriptorByMethods_u24lambda_u2440 = DescriptorFactory.createGetter(propertyDescriptor, getterMethod.getAnnotations(), (boolean)(0 != 0), (boolean)(0 != 0), (boolean)(0 != 0), getterMethod.getSource());
        final int n3 = 0;
        $this$createPropertyDescriptorByMethods_u24lambda_u2440.setInitialSignatureDescriptor(getterMethod);
        $this$createPropertyDescriptorByMethods_u24lambda_u2440.initialize(propertyDescriptor.getType());
        final PropertyGetterDescriptorImpl value = propertyGetterDescriptorImpl;
        Intrinsics.checkNotNullExpressionValue(value, "apply(...)");
        final PropertyGetterDescriptorImpl getter = value;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        if (setterMethod != null) {
            final List<ValueParameterDescriptor> valueParameters = setterMethod.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
            final ValueParameterDescriptor valueParameterDescriptor = CollectionsKt___CollectionsKt.firstOrNull((List<? extends ValueParameterDescriptor>)valueParameters);
            if (valueParameterDescriptor == null) {
                throw new AssertionError((Object)("No parameter found for " + setterMethod));
            }
            final ValueParameterDescriptor parameter = valueParameterDescriptor;
            final PropertySetterDescriptorImpl $this$createPropertyDescriptorByMethods_u24lambda_u2441 = DescriptorFactory.createSetter(propertyDescriptor, setterMethod.getAnnotations(), parameter.getAnnotations(), false, false, false, setterMethod.getVisibility(), setterMethod.getSource());
            final int n4 = 0;
            $this$createPropertyDescriptorByMethods_u24lambda_u2441.setInitialSignatureDescriptor(setterMethod);
            propertySetterDescriptorImpl = $this$createPropertyDescriptorByMethods_u24lambda_u2441;
        }
        else {
            propertySetterDescriptorImpl = null;
        }
        final PropertySetterDescriptorImpl setter = propertySetterDescriptorImpl;
        final JavaForKotlinOverridePropertyDescriptor $this$createPropertyDescriptorByMethods_u24lambda_u2442 = propertyDescriptor;
        final int n5 = 0;
        $this$createPropertyDescriptorByMethods_u24lambda_u2442.initialize(getter, setter);
        return $this$createPropertyDescriptorByMethods_u24lambda_u2442;
    }
    
    private final Set<PropertyDescriptor> getPropertiesFromSupertypes(final Name name) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.computeSupertypes:()Ljava/util/Collection;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_2        /* $this$flatMap$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$flatMap */
        //    10: aload_2         /* $this$flatMap$iv */
        //    11: astore          4
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: invokespecial   java/util/ArrayList.<init>:()V
        //    20: checkcast       Ljava/util/Collection;
        //    23: astore          destination$iv$iv
        //    25: iconst_0       
        //    26: istore          $i$f$flatMapTo
        //    28: aload           $this$flatMapTo$iv$iv
        //    30: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    35: astore          7
        //    37: aload           7
        //    39: invokeinterface java/util/Iterator.hasNext:()Z
        //    44: ifeq            196
        //    47: aload           7
        //    49: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    54: astore          element$iv$iv
        //    56: aload           element$iv$iv
        //    58: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    61: astore          it
        //    63: iconst_0       
        //    64: istore          $i$a$-flatMap-LazyJavaClassMemberScope$getPropertiesFromSupertypes$1
        //    66: aload           it
        //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    71: aload_1         /* name */
        //    72: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.WHEN_GET_SUPER_MEMBERS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //    75: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //    78: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedVariables:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    83: checkcast       Ljava/lang/Iterable;
        //    86: astore          $this$map$iv
        //    88: iconst_0       
        //    89: istore          $i$f$map
        //    91: aload           $this$map$iv
        //    93: astore          13
        //    95: new             Ljava/util/ArrayList;
        //    98: dup            
        //    99: aload           $this$map$iv
        //   101: bipush          10
        //   103: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   106: invokespecial   java/util/ArrayList.<init>:(I)V
        //   109: checkcast       Ljava/util/Collection;
        //   112: astore          destination$iv$iv
        //   114: iconst_0       
        //   115: istore          $i$f$mapTo
        //   117: aload           $this$mapTo$iv$iv
        //   119: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   124: astore          16
        //   126: aload           16
        //   128: invokeinterface java/util/Iterator.hasNext:()Z
        //   133: ifeq            173
        //   136: aload           16
        //   138: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   143: astore          item$iv$iv
        //   145: aload           destination$iv$iv
        //   147: aload           item$iv$iv
        //   149: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   152: astore          18
        //   154: astore          19
        //   156: iconst_0       
        //   157: istore          $i$a$-map-LazyJavaClassMemberScope$getPropertiesFromSupertypes$1$1
        //   159: aload           p
        //   161: aload           19
        //   163: swap           
        //   164: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   169: pop            
        //   170: goto            126
        //   173: aload           destination$iv$iv
        //   175: checkcast       Ljava/util/List;
        //   178: nop            
        //   179: checkcast       Ljava/lang/Iterable;
        //   182: nop            
        //   183: astore          list$iv$iv
        //   185: aload           destination$iv$iv
        //   187: aload           list$iv$iv
        //   189: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   192: pop            
        //   193: goto            37
        //   196: aload           destination$iv$iv
        //   198: checkcast       Ljava/util/List;
        //   201: nop            
        //   202: checkcast       Ljava/lang/Iterable;
        //   205: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //   208: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 04 FF 00 25 00 08 00 07 01 EF 00 00 00 07 00 D1 00 07 00 DB 00 00 FF 00 58 00 11 00 07 01 EF 00 00 00 07 00 D1 00 07 00 DB 00 00 00 00 00 00 07 00 D1 00 07 00 DB 00 00 F9 00 2E FF 00 16 00 06 00 00 00 00 00 07 00 D1 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Collection<KotlinType> computeSupertypes() {
        if (this.skipRefinement) {
            final Collection<KotlinType> supertypes = this.getOwnerDescriptor().getTypeConstructor().getSupertypes();
            Intrinsics.checkNotNullExpressionValue(supertypes, "getSupertypes(...)");
            return supertypes;
        }
        return this.getC().getComponents().getKotlinTypeChecker().getKotlinTypeRefiner().refineSupertypes(this.getOwnerDescriptor());
    }
    
    @NotNull
    @Override
    protected MethodSignatureData resolveMethodSignature(@NotNull final JavaMethod method, @NotNull final List<? extends TypeParameterDescriptor> methodTypeParameters, @NotNull final KotlinType returnType, @NotNull final List<? extends ValueParameterDescriptor> valueParameters) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
        final SignaturePropagator.PropagatedSignature resolvePropagatedSignature = this.getC().getComponents().getSignaturePropagator().resolvePropagatedSignature(method, this.getOwnerDescriptor(), returnType, null, (List<ValueParameterDescriptor>)valueParameters, (List<TypeParameterDescriptor>)methodTypeParameters);
        Intrinsics.checkNotNullExpressionValue(resolvePropagatedSignature, "resolvePropagatedSignature(...)");
        final SignaturePropagator.PropagatedSignature propagated = resolvePropagatedSignature;
        final KotlinType returnType2 = propagated.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType2, "getReturnType(...)");
        final KotlinType receiverType = propagated.getReceiverType();
        final List<ValueParameterDescriptor> valueParameters2 = propagated.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters2, "getValueParameters(...)");
        final List<TypeParameterDescriptor> typeParameters = propagated.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        final boolean hasStableParameterNames = propagated.hasStableParameterNames();
        final List<String> errors = propagated.getErrors();
        Intrinsics.checkNotNullExpressionValue(errors, "getErrors(...)");
        return new MethodSignatureData(returnType2, receiverType, valueParameters2, typeParameters, hasStableParameterNames, errors);
    }
    
    private final boolean hasSameJvmDescriptorButDoesNotOverride(final SimpleFunctionDescriptor $this$hasSameJvmDescriptorButDoesNotOverride, final FunctionDescriptor builtinWithErasedParameters) {
        final String computeJvmDescriptor$default = MethodSignatureMappingKt.computeJvmDescriptor$default($this$hasSameJvmDescriptorButDoesNotOverride, false, false, 2, null);
        final FunctionDescriptor original = builtinWithErasedParameters.getOriginal();
        Intrinsics.checkNotNullExpressionValue(original, "getOriginal(...)");
        return Intrinsics.areEqual(computeJvmDescriptor$default, MethodSignatureMappingKt.computeJvmDescriptor$default(original, false, false, 2, null)) && !this.doesOverride($this$hasSameJvmDescriptorButDoesNotOverride, builtinWithErasedParameters);
    }
    
    private final JavaClassConstructorDescriptor resolveConstructor(final JavaConstructor constructor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //     4: astore_2        /* classDescriptor */
        //     5: aload_2         /* classDescriptor */
        //     6: aload_0         /* this */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    10: aload_1         /* constructor */
        //    11: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;
        //    14: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaAnnotationsKt.resolveAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationOwner;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    17: iconst_0       
        //    18: aload_0         /* this */
        //    19: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    22: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    25: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSourceElementFactory:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory;
        //    28: aload_1         /* constructor */
        //    29: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //    32: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory.source:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //    37: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.createJavaConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;ZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor;
        //    43: dup            
        //    44: ldc_w           "createJavaConstructor(...)"
        //    47: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    50: astore_3        /* constructorDescriptor */
        //    51: aload_0         /* this */
        //    52: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    55: aload_3         /* constructorDescriptor */
        //    56: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    59: aload_1         /* constructor */
        //    60: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;
        //    63: aload_2         /* classDescriptor */
        //    64: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //    69: invokeinterface java/util/List.size:()I
        //    74: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/ContextKt.childForMethod:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameterListOwner;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    77: astore          c
        //    79: aload_0         /* this */
        //    80: aload           c
        //    82: aload_3         /* constructorDescriptor */
        //    83: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    86: aload_1         /* constructor */
        //    87: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaConstructor.getValueParameters:()Ljava/util/List;
        //    92: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.resolveValueParameters:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters;
        //    95: astore          valueParameters
        //    97: aload_2         /* classDescriptor */
        //    98: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDeclaredTypeParameters:()Ljava/util/List;
        //   103: dup            
        //   104: ldc_w           "getDeclaredTypeParameters(...)"
        //   107: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   110: checkcast       Ljava/util/Collection;
        //   113: aload_1         /* constructor */
        //   114: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaConstructor.getTypeParameters:()Ljava/util/List;
        //   119: checkcast       Ljava/lang/Iterable;
        //   122: astore          7
        //   124: astore          16
        //   126: iconst_0       
        //   127: istore          $i$f$map
        //   129: aload           $this$map$iv
        //   131: astore          9
        //   133: new             Ljava/util/ArrayList;
        //   136: dup            
        //   137: aload           $this$map$iv
        //   139: bipush          10
        //   141: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   144: invokespecial   java/util/ArrayList.<init>:(I)V
        //   147: checkcast       Ljava/util/Collection;
        //   150: astore          destination$iv$iv
        //   152: iconst_0       
        //   153: istore          $i$f$mapTo
        //   155: aload           $this$mapTo$iv$iv
        //   157: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   162: astore          12
        //   164: aload           12
        //   166: invokeinterface java/util/Iterator.hasNext:()Z
        //   171: ifeq            225
        //   174: aload           12
        //   176: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   181: astore          item$iv$iv
        //   183: aload           destination$iv$iv
        //   185: aload           item$iv$iv
        //   187: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;
        //   190: astore          14
        //   192: astore          17
        //   194: iconst_0       
        //   195: istore          $i$a$-map-LazyJavaClassMemberScope$resolveConstructor$constructorTypeParameters$1
        //   197: aload           c
        //   199: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getTypeParameterResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver;
        //   202: aload           p
        //   204: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/TypeParameterResolver.resolveTypeParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaTypeParameter;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   209: dup            
        //   210: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   213: aload           17
        //   215: swap           
        //   216: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   221: pop            
        //   222: goto            164
        //   225: aload           destination$iv$iv
        //   227: checkcast       Ljava/util/List;
        //   230: nop            
        //   231: aload           16
        //   233: swap           
        //   234: checkcast       Ljava/lang/Iterable;
        //   237: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   240: astore          constructorTypeParameters
        //   242: aload_3         /* constructorDescriptor */
        //   243: aload           valueParameters
        //   245: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getDescriptors:()Ljava/util/List;
        //   248: aload_1         /* constructor */
        //   249: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaConstructor.getVisibility:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Visibility;
        //   254: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/UtilsKt.toDescriptorVisibility:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/Visibility;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   257: aload           constructorTypeParameters
        //   259: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.initialize:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl;
        //   262: pop            
        //   263: aload_3         /* constructorDescriptor */
        //   264: iconst_0       
        //   265: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.setHasStableParameterNames:(Z)V
        //   268: aload_3         /* constructorDescriptor */
        //   269: aload           valueParameters
        //   271: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaScope$ResolvedValueParameters.getHasSynthesizedNames:()Z
        //   274: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.setHasSynthesizedParameterNames:(Z)V
        //   277: aload_3         /* constructorDescriptor */
        //   278: aload_2         /* classDescriptor */
        //   279: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   284: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   287: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor.setReturnType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   290: aload           c
        //   292: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   295: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getJavaResolverCache:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache;
        //   298: aload_1         /* constructor */
        //   299: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //   302: aload_3         /* constructorDescriptor */
        //   303: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   306: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache.recordConstructor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;)V
        //   311: aload_3         /* constructorDescriptor */
        //   312: areturn        
        //    StackMapTable: 00 02 FF 00 A4 00 11 00 07 05 BB 07 00 B9 07 01 4D 07 00 6D 07 00 36 00 00 00 00 07 00 D1 00 07 00 DB 00 00 00 07 00 D1 00 00 FF 00 3C 00 11 00 07 05 BB 07 00 B9 07 01 4D 07 00 6D 07 00 36 00 00 00 00 07 00 D1 00 00 00 00 00 07 00 D1 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final ClassConstructorDescriptor createDefaultConstructor() {
        final boolean isAnnotation = this.jClass.isAnnotationType();
        if ((this.jClass.isInterface() || !this.jClass.hasDefaultConstructor()) && !isAnnotation) {
            return null;
        }
        final ClassDescriptor classDescriptor = this.getOwnerDescriptor();
        final JavaClassConstructorDescriptor javaConstructor = JavaClassConstructorDescriptor.createJavaConstructor(classDescriptor, Annotations.Companion.getEMPTY(), true, this.getC().getComponents().getSourceElementFactory().source(this.jClass));
        Intrinsics.checkNotNullExpressionValue(javaConstructor, "createJavaConstructor(...)");
        final JavaClassConstructorDescriptor constructorDescriptor = javaConstructor;
        final List valueParameters = isAnnotation ? this.createAnnotationConstructorParameters(constructorDescriptor) : Collections.emptyList();
        constructorDescriptor.setHasSynthesizedParameterNames(false);
        constructorDescriptor.initialize(valueParameters, this.getConstructorVisibility(classDescriptor));
        constructorDescriptor.setHasStableParameterNames(true);
        constructorDescriptor.setReturnType(classDescriptor.getDefaultType());
        this.getC().getComponents().getJavaResolverCache().recordConstructor(this.jClass, constructorDescriptor);
        return constructorDescriptor;
    }
    
    private final DescriptorVisibility getConstructorVisibility(final ClassDescriptor classDescriptor) {
        final DescriptorVisibility visibility2 = classDescriptor.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility2, "getVisibility(...)");
        final DescriptorVisibility visibility = visibility2;
        if (Intrinsics.areEqual(visibility, JavaDescriptorVisibilities.PROTECTED_STATIC_VISIBILITY)) {
            final DescriptorVisibility protected_AND_PACKAGE = JavaDescriptorVisibilities.PROTECTED_AND_PACKAGE;
            Intrinsics.checkNotNullExpressionValue(protected_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
            return protected_AND_PACKAGE;
        }
        return visibility;
    }
    
    private final List<ValueParameterDescriptor> createAnnotationConstructorParameters(final ClassConstructorDescriptorImpl constructor) {
        final Collection methods = this.jClass.getMethods();
        final ArrayList result = new ArrayList(methods.size());
        final JavaTypeAttributes attr = JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, true, false, null, 6, null);
        final Iterable $this$partition$iv = methods;
        final int $i$f$partition = 0;
        final ArrayList first$iv = new ArrayList();
        final ArrayList second$iv = new ArrayList();
        for (final Object element$iv : $this$partition$iv) {
            final JavaMethod it = (JavaMethod)element$iv;
            final int n = 0;
            if (Intrinsics.areEqual(it.getName(), JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME)) {
                first$iv.add(element$iv);
            }
            else {
                second$iv.add(element$iv);
            }
        }
        final Pair pair = new Pair(first$iv, second$iv);
        final List methodsNamedValue = (List)pair.component1();
        final List otherMethods = (List)pair.component2();
        final boolean b = methodsNamedValue.size() <= 1;
        if (_Assertions.ENABLED && !b) {
            final int n2 = 0;
            throw new AssertionError((Object)("There can't be more than one method named 'value' in annotation class: " + this.jClass));
        }
        final JavaMethod methodNamedValue = CollectionsKt___CollectionsKt.firstOrNull((List<? extends JavaMethod>)methodsNamedValue);
        if (methodNamedValue != null) {
            final JavaType parameterNamedValueJavaType = methodNamedValue.getReturnType();
            final Pair pair2 = (parameterNamedValueJavaType instanceof JavaArrayType) ? new Pair(this.getC().getTypeResolver().transformArrayType((JavaArrayType)parameterNamedValueJavaType, attr, true), this.getC().getTypeResolver().transformJavaType(((JavaArrayType)parameterNamedValueJavaType).getComponentType(), attr)) : new Pair(this.getC().getTypeResolver().transformJavaType(parameterNamedValueJavaType, attr), null);
            final KotlinType parameterType = (KotlinType)pair2.component1();
            final KotlinType varargType = (KotlinType)pair2.component2();
            this.addAnnotationValueParameter(result, constructor, 0, methodNamedValue, parameterType, varargType);
        }
        final int startIndex = (methodNamedValue != null) ? 1 : 0;
        final Iterator iterator2 = otherMethods.iterator();
        int n3 = 0;
        while (iterator2.hasNext()) {
            final int index = n3;
            ++n3;
            final JavaMethod method = (JavaMethod)iterator2.next();
            final KotlinType parameterType2 = this.getC().getTypeResolver().transformJavaType(method.getReturnType(), attr);
            this.addAnnotationValueParameter(result, constructor, index + startIndex, method, parameterType2, null);
        }
        return result;
    }
    
    private final void addAnnotationValueParameter(final List<ValueParameterDescriptor> $this$addAnnotationValueParameter, final ConstructorDescriptor constructor, final int index, final JavaMethod method, final KotlinType returnType, final KotlinType varargElementType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_2         /* constructor */
        //     2: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;
        //     5: aconst_null    
        //     6: iload_3         /* index */
        //     7: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion;
        //    10: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations$Companion.getEMPTY:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    13: aload           method
        //    15: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    20: aload           returnType
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeNotNullable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    25: dup            
        //    26: ldc_w           "makeNotNullable(...)"
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: aload           method
        //    34: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getHasAnnotationParameterDefaultValue:()Z
        //    39: iconst_0       
        //    40: iconst_0       
        //    41: aload           varargElementType
        //    43: dup            
        //    44: ifnull          104
        //    47: astore          7
        //    49: istore          18
        //    51: istore          17
        //    53: istore          16
        //    55: astore          15
        //    57: astore          14
        //    59: astore          13
        //    61: istore          12
        //    63: astore          11
        //    65: astore          10
        //    67: astore          9
        //    69: iconst_0       
        //    70: istore          $i$a$-let-LazyJavaClassMemberScope$addAnnotationValueParameter$1
        //    72: aload           it
        //    74: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeNotNullable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    77: astore          19
        //    79: aload           9
        //    81: aload           10
        //    83: aload           11
        //    85: iload           12
        //    87: aload           13
        //    89: aload           14
        //    91: aload           15
        //    93: iload           16
        //    95: iload           17
        //    97: iload           18
        //    99: aload           19
        //   101: goto            106
        //   104: pop            
        //   105: aconst_null    
        //   106: aload_0         /* this */
        //   107: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   110: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   113: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getSourceElementFactory:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory;
        //   116: aload           method
        //   118: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;
        //   121: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElementFactory.source:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaElement;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/sources/JavaSourceElement;
        //   126: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;
        //   129: astore          20
        //   131: astore          21
        //   133: istore          22
        //   135: istore          23
        //   137: istore          24
        //   139: astore          25
        //   141: astore          26
        //   143: astore          27
        //   145: istore          28
        //   147: astore          29
        //   149: astore          30
        //   151: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl;
        //   154: dup            
        //   155: aload           30
        //   157: aload           29
        //   159: iload           28
        //   161: aload           27
        //   163: aload           26
        //   165: aload           25
        //   167: iload           24
        //   169: iload           23
        //   171: iload           22
        //   173: aload           21
        //   175: aload           20
        //   177: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ValueParameterDescriptorImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;ZZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;)V
        //   180: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   185: pop            
        //   186: return         
        //    Signature:
        //  (Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ValueParameterDescriptor;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //    StackMapTable: 00 02 FF 00 68 00 05 07 00 02 00 00 00 07 02 54 00 0B 07 01 C6 07 00 0C 05 01 07 00 1B 07 01 EF 07 00 E5 01 01 01 07 00 E5 FF 00 01 00 05 07 00 02 00 00 00 07 02 54 00 0B 07 01 C6 07 00 0C 05 01 07 00 1B 07 01 EF 07 00 E5 01 01 01 07 00 E5
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    protected ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return DescriptorUtils.getDispatchReceiverParameterIfNeeded(this.getOwnerDescriptor());
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        this.recordLookup(name, location);
        final LazyJavaClassMemberScope lazyJavaClassMemberScope = (LazyJavaClassMemberScope)this.getMainScope();
        if (lazyJavaClassMemberScope != null) {
            final MemoizedFunctionToNullable<Name, ClassDescriptor> nestedClasses = lazyJavaClassMemberScope.nestedClasses;
            if (nestedClasses != null) {
                final ClassDescriptor classDescriptor = nestedClasses.invoke(name);
                if (classDescriptor != null) {
                    return classDescriptor;
                }
            }
        }
        return this.nestedClasses.invoke(name);
    }
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        this.recordLookup(name, location);
        return super.getContributedFunctions(name, location);
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        this.recordLookup(name, location);
        return super.getContributedVariables(name, location);
    }
    
    @NotNull
    @Override
    protected Set<Name> computeClassNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return SetsKt___SetsKt.plus((Set<? extends Name>)this.nestedClassIndex.invoke(), (Iterable<? extends Name>)this.enumEntryIndex.invoke().keySet());
    }
    
    @NotNull
    @Override
    protected Set<Name> computePropertyNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        if (this.jClass.isAnnotationType()) {
            return this.getFunctionNames();
        }
        final LinkedHashSet result = new LinkedHashSet((Collection<? extends E>)this.getDeclaredMemberIndex().invoke().getFieldNames());
        final Collection<KotlinType> supertypes = this.getOwnerDescriptor().getTypeConstructor().getSupertypes();
        Intrinsics.checkNotNullExpressionValue(supertypes, "getSupertypes(...)");
        final Iterable $this$flatMapTo$iv = supertypes;
        final int $i$f$flatMapTo = 0;
        for (final Object element$iv : $this$flatMapTo$iv) {
            final KotlinType supertype = (KotlinType)element$iv;
            final int n = 0;
            final Iterable list$iv = supertype.getMemberScope().getVariableNames();
            CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)result, (Iterable<?>)list$iv);
        }
        return result;
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.UtilsKt.record(this.getC().getComponents().getLookupTracker(), location, this.getOwnerDescriptor(), name);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Lazy Java member scope for " + this.jClass.getFqName();
    }
    
    private static final boolean computeMemberIndex$lambda$0(final JavaMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isStatic();
    }
    
    private static final List constructors$lambda$5(final LazyJavaClassMemberScope this$0, final LazyJavaResolverContext $c) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($c, "$c");
        final Collection constructors = this$0.jClass.getConstructors();
        final ArrayList result = new ArrayList(constructors.size());
        for (final JavaConstructor constructor : constructors) {
            final JavaClassConstructorDescriptor descriptor = this$0.resolveConstructor(constructor);
            result.add(descriptor);
        }
        if (this$0.jClass.isRecord()) {
            final ClassConstructorDescriptor defaultConstructor = this$0.createDefaultRecordConstructor();
            final String jvmDescriptor = MethodSignatureMappingKt.computeJvmDescriptor$default(defaultConstructor, false, false, 2, null);
            final Iterable $this$none$iv = result;
            final int $i$f$none = 0;
            boolean b = false;
            Label_0215: {
                if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                    b = true;
                }
                else {
                    for (final Object element$iv : $this$none$iv) {
                        final ClassConstructorDescriptor it = (ClassConstructorDescriptor)element$iv;
                        final int n = 0;
                        if (Intrinsics.areEqual(MethodSignatureMappingKt.computeJvmDescriptor$default(it, false, false, 2, null), jvmDescriptor)) {
                            b = false;
                            break Label_0215;
                        }
                    }
                    b = true;
                }
            }
            if (b) {
                result.add(defaultConstructor);
                $c.getComponents().getJavaResolverCache().recordConstructor(this$0.jClass, defaultConstructor);
            }
        }
        $c.getComponents().getSyntheticPartsProvider().generateConstructors(this$0.getOwnerDescriptor(), result, $c);
        final SignatureEnhancement signatureEnhancement = $c.getComponents().getSignatureEnhancement();
        LazyJavaResolverContext c = $c;
        final Collection $this$ifEmpty$iv = result;
        final int $i$f$ifEmpty = 0;
        Collection<? extends D> platformSignatures;
        if ($this$ifEmpty$iv.isEmpty()) {
            final int n2 = 0;
            final List<ClassConstructorDescriptor> listOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull(this$0.createDefaultConstructor());
            c = $c;
            platformSignatures = (Collection<? extends D>)listOfNotNull;
        }
        else {
            platformSignatures = $this$ifEmpty$iv;
        }
        return CollectionsKt___CollectionsKt.toList((Iterable<?>)signatureEnhancement.enhanceSignatures(c, (Collection<? extends CallableMemberDescriptor>)platformSignatures));
    }
    
    private static final Collection isVisibleAsFunctionInCurrentClass$lambda$8$lambda$7$lambda$6(final SimpleFunctionDescriptor $function, final LazyJavaClassMemberScope this$0, final Name accessorName) {
        Intrinsics.checkNotNullParameter($function, "$function");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(accessorName, "accessorName");
        return Intrinsics.areEqual($function.getName(), accessorName) ? CollectionsKt__CollectionsJVMKt.listOf($function) : ((Collection)CollectionsKt___CollectionsKt.plus((Collection<?>)this$0.searchMethodsByNameWithoutBuiltinMagic(accessorName), (Iterable<?>)this$0.searchMethodsInSupertypesWithoutBuiltinMagic(accessorName)));
    }
    
    private static final Collection computeNonDeclaredProperties$lambda$36(final LazyJavaClassMemberScope this$0, final Name it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.searchMethodsByNameWithoutBuiltinMagic(it);
    }
    
    private static final Collection computeNonDeclaredProperties$lambda$37(final LazyJavaClassMemberScope this$0, final Name it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.searchMethodsInSupertypesWithoutBuiltinMagic(it);
    }
    
    private static final Set nestedClassIndex$lambda$49(final LazyJavaClassMemberScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return CollectionsKt___CollectionsKt.toSet((Iterable<?>)this$0.jClass.getInnerClassNames());
    }
    
    private static final Set generatedNestedClassNames$lambda$50(final LazyJavaResolverContext $c, final LazyJavaClassMemberScope this$0) {
        Intrinsics.checkNotNullParameter($c, "$c");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return CollectionsKt___CollectionsKt.toSet((Iterable<?>)$c.getComponents().getSyntheticPartsProvider().getNestedClassNames(this$0.getOwnerDescriptor(), $c));
    }
    
    private static final Map enumEntryIndex$lambda$53(final LazyJavaClassMemberScope this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this$0 */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //    11: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getFields:()Ljava/util/Collection;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_1        /* $this$filter$iv */
        //    20: iconst_0       
        //    21: istore_2        /* $i$f$filter */
        //    22: aload_1         /* $this$filter$iv */
        //    23: astore_3       
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: invokespecial   java/util/ArrayList.<init>:()V
        //    31: checkcast       Ljava/util/Collection;
        //    34: astore          destination$iv$iv
        //    36: iconst_0       
        //    37: istore          $i$f$filterTo
        //    39: aload_3         /* $this$filterTo$iv$iv */
        //    40: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    45: astore          6
        //    47: aload           6
        //    49: invokeinterface java/util/Iterator.hasNext:()Z
        //    54: ifeq            99
        //    57: aload           6
        //    59: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    64: astore          element$iv$iv
        //    66: aload           element$iv$iv
        //    68: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField;
        //    71: astore          it
        //    73: iconst_0       
        //    74: istore          $i$a$-filter-LazyJavaClassMemberScope$enumEntryIndex$1$1
        //    76: aload           it
        //    78: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField.isEnumEntry:()Z
        //    83: ifeq            47
        //    86: aload           destination$iv$iv
        //    88: aload           element$iv$iv
        //    90: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    95: pop            
        //    96: goto            47
        //    99: aload           destination$iv$iv
        //   101: checkcast       Ljava/util/List;
        //   104: nop            
        //   105: checkcast       Ljava/lang/Iterable;
        //   108: astore_1       
        //   109: nop            
        //   110: iconst_0       
        //   111: istore_2        /* $i$f$associateBy */
        //   112: aload_1         /* $this$associateBy$iv */
        //   113: bipush          10
        //   115: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   118: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //   121: bipush          16
        //   123: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //   126: istore_3        /* capacity$iv */
        //   127: aload_1         /* $this$associateBy$iv */
        //   128: astore          4
        //   130: new             Ljava/util/LinkedHashMap;
        //   133: dup            
        //   134: iload_3         /* capacity$iv */
        //   135: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   138: checkcast       Ljava/util/Map;
        //   141: astore          destination$iv$iv
        //   143: iconst_0       
        //   144: istore          $i$f$associateByTo
        //   146: aload           $this$associateByTo$iv$iv
        //   148: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   153: astore          7
        //   155: aload           7
        //   157: invokeinterface java/util/Iterator.hasNext:()Z
        //   162: ifeq            209
        //   165: aload           7
        //   167: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   172: astore          element$iv$iv
        //   174: aload           destination$iv$iv
        //   176: aload           element$iv$iv
        //   178: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField;
        //   181: astore          9
        //   183: astore          11
        //   185: iconst_0       
        //   186: istore          $i$a$-associateBy-LazyJavaClassMemberScope$enumEntryIndex$1$2
        //   188: aload           f
        //   190: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   195: aload           11
        //   197: swap           
        //   198: aload           element$iv$iv
        //   200: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   205: pop            
        //   206: goto            155
        //   209: aload           destination$iv$iv
        //   211: nop            
        //   212: areturn        
        //    StackMapTable: 00 04 FF 00 2F 00 07 00 00 00 00 07 00 D1 00 07 00 DB 00 00 F9 00 33 FF 00 37 00 08 00 00 00 00 00 07 06 63 00 07 00 DB 00 00 F9 00 35
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Set nestedClasses$lambda$59$lambda$58(final LazyJavaClassMemberScope this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return SetsKt___SetsKt.plus((Set<?>)this$0.getFunctionNames(), (Iterable<?>)this$0.getVariableNames());
    }
    
    private static final ClassDescriptor nestedClasses$lambda$59(final LazyJavaClassMemberScope this$0, final LazyJavaResolverContext $c, final Name name) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($c, "$c");
        Intrinsics.checkNotNullParameter(name, "name");
        ClassDescriptor classDescriptor = null;
        if (this$0.nestedClassIndex.invoke().contains(name)) {
            final JavaClassFinder finder = $c.getComponents().getFinder();
            final ClassId classId = DescriptorUtilsKt.getClassId(this$0.getOwnerDescriptor());
            Intrinsics.checkNotNull(classId);
            final JavaClass class1 = finder.findClass(new JavaClassFinder.Request(classId.createNestedClassId(name), null, this$0.jClass, 2, null));
            LazyJavaClassDescriptor lazyJavaClassDescriptor2;
            if (class1 != null) {
                final JavaClass it = class1;
                final int n = 0;
                final LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor($c, this$0.getOwnerDescriptor(), it, null, 8, null);
                final JavaClassesTracker javaClassesTracker = $c.getComponents().getJavaClassesTracker();
                final JavaClassDescriptor p0 = lazyJavaClassDescriptor;
                final int n2 = 0;
                javaClassesTracker.reportClass(p0);
                lazyJavaClassDescriptor2 = lazyJavaClassDescriptor;
            }
            else {
                lazyJavaClassDescriptor2 = null;
            }
            classDescriptor = lazyJavaClassDescriptor2;
        }
        else if (this$0.generatedNestedClassNames.invoke().contains(name)) {
            final LazyJavaResolverContext $this$nestedClasses_u24lambda_u2459_u24lambda_u2457 = $c;
            final int n3 = 0;
            final List $this$nestedClasses_u24lambda_u2459_u24lambda_u2457_u24lambda_u2456;
            final List builder = $this$nestedClasses_u24lambda_u2459_u24lambda_u2457_u24lambda_u2456 = CollectionsKt__CollectionsJVMKt.createListBuilder();
            final int n4 = 0;
            $c.getComponents().getSyntheticPartsProvider().generateNestedClass(this$0.getOwnerDescriptor(), name, $this$nestedClasses_u24lambda_u2459_u24lambda_u2457_u24lambda_u2456, $c);
            final List classes = CollectionsKt__CollectionsJVMKt.build((List<Object>)builder);
            classDescriptor = switch (classes.size()) {
                case 0 -> null;
                case 1 -> CollectionsKt___CollectionsKt.single((List<? extends ClassDescriptor>)classes);
                default -> throw new IllegalStateException(("Multiple classes with same name are generated: " + classes).toString());
            };
        }
        else {
            final JavaField field = (JavaField)this$0.enumEntryIndex.invoke().get(name);
            EnumEntrySyntheticClassDescriptor create;
            if (field != null) {
                final NotNullLazyValue enumMemberNames = $c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaClassMemberScope$$Lambda$9(this$0));
                create = EnumEntrySyntheticClassDescriptor.create($c.getStorageManager(), this$0.getOwnerDescriptor(), name, enumMemberNames, LazyJavaAnnotationsKt.resolveAnnotations($c, field), $c.getComponents().getSourceElementFactory().source(field));
            }
            else {
                create = null;
            }
            classDescriptor = create;
        }
        return classDescriptor;
    }
}
