// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.DFS;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nLazyJavaStaticClassScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaStaticClassScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaStaticClassScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,171:1\n1485#2:172\n1510#2,3:173\n1513#2,3:183\n1557#2:192\n1628#2,3:193\n381#3,7:176\n77#4:186\n97#4,5:187\n*S KotlinDebug\n*F\n+ 1 LazyJavaStaticClassScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaStaticClassScope\n*L\n112#1:172\n112#1:173,3\n112#1:183,3\n168#1:192\n168#1:193,3\n112#1:176,7\n114#1:186\n114#1:187,5\n*E\n" })
public final class LazyJavaStaticClassScope extends LazyJavaStaticScope
{
    @NotNull
    private final JavaClass jClass;
    @NotNull
    private final JavaClassDescriptor ownerDescriptor;
    
    public LazyJavaStaticClassScope(@NotNull final LazyJavaResolverContext c, @NotNull final JavaClass jClass, @NotNull final JavaClassDescriptor ownerDescriptor) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        super(c);
        this.jClass = jClass;
        this.ownerDescriptor = ownerDescriptor;
    }
    
    @NotNull
    @Override
    protected JavaClassDescriptor getOwnerDescriptor() {
        return this.ownerDescriptor;
    }
    
    @NotNull
    @Override
    protected ClassDeclaredMemberIndex computeMemberIndex() {
        return new ClassDeclaredMemberIndex(this.jClass, LazyJavaStaticClassScope$$Lambda$0.INSTANCE);
    }
    
    @NotNull
    @Override
    protected Set<Name> computeFunctionNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        final Set $this$computeFunctionNames_u24lambda_u241;
        final Set set = $this$computeFunctionNames_u24lambda_u241 = CollectionsKt___CollectionsKt.toMutableSet((Iterable<?>)this.getDeclaredMemberIndex().invoke().getMethodNames());
        final int n = 0;
        final Set set2 = $this$computeFunctionNames_u24lambda_u241;
        final LazyJavaStaticClassScope parentJavaStaticClassScope = UtilKt.getParentJavaStaticClassScope(this.getOwnerDescriptor());
        Object emptySet = (parentJavaStaticClassScope != null) ? parentJavaStaticClassScope.getFunctionNames() : null;
        if (emptySet == null) {
            emptySet = SetsKt__SetsKt.emptySet();
        }
        set2.addAll((Collection)emptySet);
        if (this.jClass.isEnum()) {
            $this$computeFunctionNames_u24lambda_u241.addAll(CollectionsKt__CollectionsKt.listOf(new Name[] { StandardNames.ENUM_VALUE_OF, StandardNames.ENUM_VALUES }));
        }
        $this$computeFunctionNames_u24lambda_u241.addAll(this.getC().getComponents().getSyntheticPartsProvider().getStaticFunctionNames(this.getOwnerDescriptor(), this.getC()));
        return set;
    }
    
    @NotNull
    @Override
    protected Set<Name> computePropertyNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        final Set $this$computePropertyNames_u24lambda_u243;
        final Set<Object> set = $this$computePropertyNames_u24lambda_u243 = CollectionsKt___CollectionsKt.toMutableSet((Iterable<?>)this.getDeclaredMemberIndex().invoke().getFieldNames());
        final int n = 0;
        this.flatMapJavaStaticSupertypesScopes(this.getOwnerDescriptor(), (Set<Object>)$this$computePropertyNames_u24lambda_u243, LazyJavaStaticClassScope$$Lambda$1.INSTANCE);
        if (this.jClass.isEnum()) {
            $this$computePropertyNames_u24lambda_u243.add(StandardNames.ENUM_ENTRIES);
        }
        return (Set<Name>)set;
    }
    
    @NotNull
    @Override
    protected Set<Name> computeClassNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return SetsKt__SetsKt.emptySet();
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }
    
    @Override
    protected void computeNonDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        final Set functionsFromSupertypes = this.getStaticFunctionsFromJavaSuperClasses(name, this.getOwnerDescriptor());
        final Collection<CallableMemberDescriptor> resolveOverridesForStaticMembers = DescriptorResolverUtils.resolveOverridesForStaticMembers(name, functionsFromSupertypes, (Collection<CallableMemberDescriptor>)result, this.getOwnerDescriptor(), this.getC().getComponents().getErrorReporter(), this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil());
        Intrinsics.checkNotNullExpressionValue(resolveOverridesForStaticMembers, "resolveOverridesForStaticMembers(...)");
        result.addAll((Collection<? extends CallableMemberDescriptor>)resolveOverridesForStaticMembers);
        if (this.jClass.isEnum()) {
            if (Intrinsics.areEqual(name, StandardNames.ENUM_VALUE_OF)) {
                final SimpleFunctionDescriptor enumValueOfMethod = DescriptorFactory.createEnumValueOfMethod(this.getOwnerDescriptor());
                Intrinsics.checkNotNullExpressionValue(enumValueOfMethod, "createEnumValueOfMethod(...)");
                result.add((D)enumValueOfMethod);
            }
            else if (Intrinsics.areEqual(name, StandardNames.ENUM_VALUES)) {
                final SimpleFunctionDescriptor enumValuesMethod = DescriptorFactory.createEnumValuesMethod(this.getOwnerDescriptor());
                Intrinsics.checkNotNullExpressionValue(enumValuesMethod, "createEnumValuesMethod(...)");
                result.add((D)enumValuesMethod);
            }
        }
    }
    
    @Override
    protected void computeImplicitlyDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        this.getC().getComponents().getSyntheticPartsProvider().generateStaticFunctions(this.getOwnerDescriptor(), name, result, this.getC());
    }
    
    @Override
    protected void computeNonDeclaredProperties(@NotNull final Name name, @NotNull final Collection<PropertyDescriptor> result) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "name"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* result */
        //     7: ldc             "result"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_0         /* this */
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassDescriptor;
        //    17: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    20: new             Ljava/util/LinkedHashSet;
        //    23: dup            
        //    24: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    27: checkcast       Ljava/util/Set;
        //    30: aload_1         /* name */
        //    31: astore          20
        //    33: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope$$Lambda$2;
        //    36: dup            
        //    37: aload           20
        //    39: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope$$Lambda$2.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)V
        //    42: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.flatMapJavaStaticSupertypesScopes:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/util/Set;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Set;
        //    45: astore_3        /* propertiesFromSupertypes */
        //    46: aload_2         /* result */
        //    47: invokeinterface java/util/Collection.isEmpty:()Z
        //    52: ifne            59
        //    55: iconst_1       
        //    56: goto            60
        //    59: iconst_0       
        //    60: ifeq            119
        //    63: aload_2         /* result */
        //    64: aload_1         /* name */
        //    65: aload_3         /* propertiesFromSupertypes */
        //    66: checkcast       Ljava/util/Collection;
        //    69: aload_2         /* result */
        //    70: aload_0         /* this */
        //    71: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassDescriptor;
        //    74: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    77: aload_0         /* this */
        //    78: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    81: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    84: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getErrorReporter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //    87: aload_0         /* this */
        //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    91: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    94: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getKotlinTypeChecker:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker;
        //    97: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker.getOverridingUtil:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil;
        //   102: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.resolveOverridesForStaticMembers:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil;)Ljava/util/Collection;
        //   105: dup            
        //   106: ldc             "resolveOverridesForStaticMembers(...)"
        //   108: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   111: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //   116: goto            434
        //   119: aload_2         /* result */
        //   120: aload_3         /* propertiesFromSupertypes */
        //   121: checkcast       Ljava/lang/Iterable;
        //   124: astore          4
        //   126: astore          19
        //   128: iconst_0       
        //   129: istore          $i$f$groupBy
        //   131: aload           $this$groupBy$iv
        //   133: astore          6
        //   135: new             Ljava/util/LinkedHashMap;
        //   138: dup            
        //   139: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   142: checkcast       Ljava/util/Map;
        //   145: astore          destination$iv$iv
        //   147: iconst_0       
        //   148: istore          $i$f$groupByTo
        //   150: aload           $this$groupByTo$iv$iv
        //   152: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   157: astore          9
        //   159: aload           9
        //   161: invokeinterface java/util/Iterator.hasNext:()Z
        //   166: ifeq            272
        //   169: aload           9
        //   171: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   176: astore          element$iv$iv
        //   178: aload           element$iv$iv
        //   180: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   183: astore          it
        //   185: iconst_0       
        //   186: istore          $i$a$-groupBy-LazyJavaStaticClassScope$computeNonDeclaredProperties$1
        //   188: aload_0         /* this */
        //   189: aload           it
        //   191: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getRealOriginal:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   194: astore          key$iv$iv
        //   196: aload           destination$iv$iv
        //   198: astore          $this$getOrPut$iv$iv$iv
        //   200: iconst_0       
        //   201: istore          $i$f$getOrPut
        //   203: aload           $this$getOrPut$iv$iv$iv
        //   205: aload           key$iv$iv
        //   207: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   212: astore          value$iv$iv$iv
        //   214: aload           value$iv$iv$iv
        //   216: ifnonnull       251
        //   219: iconst_0       
        //   220: istore          $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv
        //   222: new             Ljava/util/ArrayList;
        //   225: dup            
        //   226: invokespecial   java/util/ArrayList.<init>:()V
        //   229: checkcast       Ljava/util/List;
        //   232: astore          answer$iv$iv$iv
        //   234: aload           $this$getOrPut$iv$iv$iv
        //   236: aload           key$iv$iv
        //   238: aload           answer$iv$iv$iv
        //   240: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   245: pop            
        //   246: aload           answer$iv$iv$iv
        //   248: goto            253
        //   251: aload           value$iv$iv$iv
        //   253: nop            
        //   254: checkcast       Ljava/util/List;
        //   257: astore          list$iv$iv
        //   259: aload           list$iv$iv
        //   261: aload           element$iv$iv
        //   263: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   268: pop            
        //   269: goto            159
        //   272: aload           destination$iv$iv
        //   274: nop            
        //   275: aload           19
        //   277: swap           
        //   278: astore          4
        //   280: astore          19
        //   282: iconst_0       
        //   283: istore          $i$f$flatMap
        //   285: aload           $this$flatMap$iv
        //   287: astore          6
        //   289: new             Ljava/util/ArrayList;
        //   292: dup            
        //   293: invokespecial   java/util/ArrayList.<init>:()V
        //   296: checkcast       Ljava/util/Collection;
        //   299: astore          destination$iv$iv
        //   301: iconst_0       
        //   302: istore          $i$f$flatMapTo
        //   304: aload           $this$flatMapTo$iv$iv
        //   306: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   311: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   316: astore          9
        //   318: aload           9
        //   320: invokeinterface java/util/Iterator.hasNext:()Z
        //   325: ifeq            417
        //   328: aload           9
        //   330: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   335: checkcast       Ljava/util/Map$Entry;
        //   338: astore          element$iv$iv
        //   340: aload           element$iv$iv
        //   342: astore          it
        //   344: iconst_0       
        //   345: istore          $i$a$-flatMap-LazyJavaStaticClassScope$computeNonDeclaredProperties$2
        //   347: aload_1         /* name */
        //   348: aload           it
        //   350: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   355: checkcast       Ljava/util/Collection;
        //   358: aload_2         /* result */
        //   359: aload_0         /* this */
        //   360: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassDescriptor;
        //   363: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   366: aload_0         /* this */
        //   367: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   370: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   373: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getErrorReporter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //   376: aload_0         /* this */
        //   377: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   380: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   383: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getKotlinTypeChecker:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker;
        //   386: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker.getOverridingUtil:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil;
        //   391: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils.resolveOverridesForStaticMembers:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection;Ljava/util/Collection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil;)Ljava/util/Collection;
        //   394: dup            
        //   395: ldc             "resolveOverridesForStaticMembers(...)"
        //   397: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   400: checkcast       Ljava/lang/Iterable;
        //   403: nop            
        //   404: astore          list$iv$iv
        //   406: aload           destination$iv$iv
        //   408: aload           list$iv$iv
        //   410: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   413: pop            
        //   414: goto            318
        //   417: aload           destination$iv$iv
        //   419: checkcast       Ljava/util/List;
        //   422: nop            
        //   423: aload           19
        //   425: swap           
        //   426: checkcast       Ljava/util/Collection;
        //   429: invokeinterface java/util/Collection.addAll:(Ljava/util/Collection;)Z
        //   434: pop            
        //   435: aload_0         /* this */
        //   436: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //   439: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.isEnum:()Z
        //   444: ifeq            471
        //   447: aload_1         /* name */
        //   448: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.ENUM_ENTRIES:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   451: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   454: ifeq            471
        //   457: aload_2         /* result */
        //   458: aload_0         /* this */
        //   459: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getOwnerDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassDescriptor;
        //   462: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   465: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory.createEnumEntriesProperty:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   468: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.addIfNotNull:(Ljava/util/Collection;Ljava/lang/Object;)V
        //   471: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;)V
        //    StackMapTable: 00 0B FC 00 3B 07 00 73 40 01 3A FF 00 27 00 14 07 00 02 07 00 86 07 00 7A 00 00 00 00 07 00 0C 00 07 01 23 00 00 00 00 00 00 00 00 00 07 00 7A 00 00 FF 00 5B 00 14 07 00 02 07 00 86 07 00 7A 00 00 00 00 07 00 0C 00 07 01 23 07 01 3E 00 00 00 00 00 07 01 3E 00 00 07 00 7A 00 00 FF 00 01 00 14 07 00 02 07 00 86 07 00 7A 00 00 00 00 07 00 0C 00 07 01 23 07 01 3E 00 00 00 00 00 00 00 00 07 00 7A 00 01 07 01 3E FF 00 12 00 14 07 00 02 07 00 86 07 00 7A 00 00 00 00 07 00 0C 00 00 00 00 00 00 00 00 00 00 00 07 00 7A 00 00 FF 00 2D 00 14 07 00 02 07 00 86 07 00 7A 00 00 00 00 07 00 7A 00 07 01 23 00 00 00 00 00 00 00 00 00 07 00 7A 00 00 FF 00 62 00 14 07 00 02 07 00 86 07 00 7A 00 00 00 00 07 00 7A 00 00 00 00 00 00 00 00 00 00 00 07 00 7A 00 00 FF 00 10 00 03 07 00 02 07 00 86 07 00 7A 00 01 01 F8 00 24
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Set<SimpleFunctionDescriptor> getStaticFunctionsFromJavaSuperClasses(final Name name, final ClassDescriptor descriptor) {
        final LazyJavaStaticClassScope parentJavaStaticClassScope = UtilKt.getParentJavaStaticClassScope(descriptor);
        if (parentJavaStaticClassScope == null) {
            return SetsKt__SetsKt.emptySet();
        }
        final LazyJavaStaticClassScope staticScope = parentJavaStaticClassScope;
        return CollectionsKt___CollectionsKt.toSet((Iterable<? extends SimpleFunctionDescriptor>)staticScope.getContributedFunctions(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
    }
    
    private final <R> Set<R> flatMapJavaStaticSupertypesScopes(final ClassDescriptor root, final Set<R> result, final Function1<? super MemberScope, ? extends Collection<? extends R>> onJavaStaticScope) {
        DFS.dfs((Collection<Object>)CollectionsKt__CollectionsJVMKt.listOf(root), LazyJavaStaticClassScope$$Lambda$3.INSTANCE, (DFS.NodeHandler<Object, Object>)new LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes.LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$2(root, (Set)result, (Function1)onJavaStaticScope));
        return result;
    }
    
    private final PropertyDescriptor getRealOriginal(final PropertyDescriptor $this$realOriginal) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //     6: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.isReal:()Z
        //     9: ifeq            14
        //    12: aload_1         /* $this$realOriginal */
        //    13: areturn        
        //    14: aload_1         /* $this$realOriginal */
        //    15: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //    20: dup            
        //    21: ldc_w           "getOverriddenDescriptors(...)"
        //    24: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    27: checkcast       Ljava/lang/Iterable;
        //    30: astore_2        /* $this$map$iv */
        //    31: iconst_0       
        //    32: istore_3        /* $i$f$map */
        //    33: aload_2         /* $this$map$iv */
        //    34: astore          4
        //    36: new             Ljava/util/ArrayList;
        //    39: dup            
        //    40: aload_2         /* $this$map$iv */
        //    41: bipush          10
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    46: invokespecial   java/util/ArrayList.<init>:(I)V
        //    49: checkcast       Ljava/util/Collection;
        //    52: astore          destination$iv$iv
        //    54: iconst_0       
        //    55: istore          $i$f$mapTo
        //    57: aload           $this$mapTo$iv$iv
        //    59: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    64: astore          7
        //    66: aload           7
        //    68: invokeinterface java/util/Iterator.hasNext:()Z
        //    73: ifeq            122
        //    76: aload           7
        //    78: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    83: astore          item$iv$iv
        //    85: aload           destination$iv$iv
        //    87: aload           item$iv$iv
        //    89: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //    92: astore          9
        //    94: astore          11
        //    96: iconst_0       
        //    97: istore          $i$a$-map-LazyJavaStaticClassScope$realOriginal$1
        //    99: aload_0         /* this */
        //   100: aload           it
        //   102: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   105: aload           it
        //   107: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaStaticClassScope.getRealOriginal:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   110: aload           11
        //   112: swap           
        //   113: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   118: pop            
        //   119: goto            66
        //   122: aload           destination$iv$iv
        //   124: checkcast       Ljava/util/List;
        //   127: nop            
        //   128: checkcast       Ljava/lang/Iterable;
        //   131: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.distinct:(Ljava/lang/Iterable;)Ljava/util/List;
        //   134: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/util/List;)Ljava/lang/Object;
        //   137: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;
        //   140: areturn        
        //    StackMapTable: 00 03 0E FF 00 33 00 08 07 00 02 00 00 00 00 07 00 7A 00 07 01 23 00 00 FF 00 37 00 06 00 00 00 00 00 07 00 7A 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final boolean computeMemberIndex$lambda$0(final JavaMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isStatic();
    }
    
    private static final Collection computePropertyNames$lambda$3$lambda$2(final MemberScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getVariableNames();
    }
    
    private static final Collection computeNonDeclaredProperties$lambda$4(final Name $name, final MemberScope it) {
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContributedVariables($name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
    }
    
    private static final ClassDescriptor flatMapJavaStaticSupertypesScopes$lambda$8$lambda$7(final KotlinType supertype) {
        final ClassifierDescriptor declarationDescriptor = supertype.getConstructor().getDeclarationDescriptor();
        return (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
    }
    
    private static final Iterable flatMapJavaStaticSupertypesScopes$lambda$8(final ClassDescriptor it) {
        final Collection<KotlinType> supertypes = it.getTypeConstructor().getSupertypes();
        Intrinsics.checkNotNullExpressionValue(supertypes, "getSupertypes(...)");
        return SequencesKt___SequencesKt.asIterable((Sequence<?>)SequencesKt___SequencesKt.mapNotNull((Sequence<?>)CollectionsKt___CollectionsKt.asSequence((Iterable<?>)supertypes), (Function1<? super Object, ?>)LazyJavaStaticClassScope$$Lambda$4.INSTANCE));
    }
}
