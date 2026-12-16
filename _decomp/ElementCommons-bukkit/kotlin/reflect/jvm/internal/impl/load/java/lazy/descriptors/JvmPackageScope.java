// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeKt;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.KProperty;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

@SourceDebugExtension({ "SMAP\nJvmPackageScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/JvmPackageScope\n+ 2 scopeUtils.kt\norg/jetbrains/kotlin/util/collectionUtils/ScopeUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,109:1\n92#2,14:110\n60#2,5:124\n60#2,5:129\n60#2,5:134\n10487#3,5:139\n10487#3,5:144\n1611#4,9:149\n1863#4:158\n1864#4:160\n1620#4:161\n1#5:159\n37#6:162\n36#6,3:163\n*S KotlinDebug\n*F\n+ 1 JvmPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/JvmPackageScope\n*L\n58#1:110,14\n63#1:124,5\n68#1:129,5\n74#1:134,5\n76#1:139,5\n80#1:144,5\n46#1:149,9\n46#1:158\n46#1:160\n46#1:161\n46#1:159\n49#1:162\n49#1:163,3\n*E\n" })
public final class JvmPackageScope implements MemberScope
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final LazyJavaResolverContext c;
    @NotNull
    private final LazyJavaPackageFragment packageFragment;
    @NotNull
    private final LazyJavaPackageScope javaScope;
    @NotNull
    private final NotNullLazyValue kotlinScopes$delegate;
    
    public JvmPackageScope(@NotNull final LazyJavaResolverContext c, @NotNull final JavaPackage jPackage, @NotNull final LazyJavaPackageFragment packageFragment) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(packageFragment, "packageFragment");
        this.c = c;
        this.packageFragment = packageFragment;
        this.javaScope = new LazyJavaPackageScope(this.c, jPackage, this.packageFragment);
        this.kotlinScopes$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new JvmPackageScope$$Lambda$0(this));
    }
    
    @NotNull
    public final LazyJavaPackageScope getJavaScope$descriptors_jvm() {
        return this.javaScope;
    }
    
    private final MemberScope[] getKotlinScopes() {
        return StorageKt.getValue((NotNullLazyValue<? extends MemberScope[]>)this.kotlinScopes$delegate, (Object)this, (KProperty<?>)JvmPackageScope.$$delegatedProperties[0]);
    }
    
    @Nullable
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        this.recordLookup(name, location);
        final ClassDescriptor contributedClassifier;
        final ClassDescriptor javaClassifier = contributedClassifier = this.javaScope.getContributedClassifier(name, location);
        if (contributedClassifier != null) {
            return contributedClassifier;
        }
        final Object[] scopes$iv = this.getKotlinScopes();
        final int $i$f$getFirstClassifierDiscriminateHeaders = 0;
        ClassifierDescriptor result$iv = null;
        for (int i = 0; i < scopes$iv.length; ++i) {
            final MemberScope it;
            final Object scope$iv = it = (MemberScope)scopes$iv[i];
            final int n = 0;
            final ClassifierDescriptor newResult$iv = it.getContributedClassifier(name, location);
            if (newResult$iv != null) {
                if (!(newResult$iv instanceof ClassifierDescriptorWithTypeParameters) || !((MemberDescriptor)newResult$iv).isExpect()) {
                    return newResult$iv;
                }
                if (result$iv == null) {
                    result$iv = newResult$iv;
                }
            }
        }
        return result$iv;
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
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_1         /* name */
        //    14: aload_2         /* location */
        //    15: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.recordLookup:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)V
        //    18: aload_0         /* this */
        //    19: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //    22: astore_3       
        //    23: aload_0         /* this */
        //    24: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()[Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    27: astore          restScopes$iv
        //    29: iconst_0       
        //    30: istore          $i$f$getFromAllScopes
        //    32: aload_3         /* firstScope$iv */
        //    33: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    36: astore          it
        //    38: iconst_0       
        //    39: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedVariables$1
        //    41: aload           it
        //    43: aload_1         /* name */
        //    44: aload_2         /* location */
        //    45: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedVariables:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    50: astore          result$iv
        //    52: iconst_0       
        //    53: istore          9
        //    55: aload           restScopes$iv
        //    57: arraylength    
        //    58: istore          6
        //    60: iload           9
        //    62: iload           6
        //    64: if_icmpge       108
        //    67: aload           restScopes$iv
        //    69: iload           9
        //    71: aaload         
        //    72: astore          scope$iv
        //    74: aload           result$iv
        //    76: aload           scope$iv
        //    78: astore          10
        //    80: astore          12
        //    82: iconst_0       
        //    83: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedVariables$1
        //    85: aload           it
        //    87: aload_1         /* name */
        //    88: aload_2         /* location */
        //    89: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedVariables:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    94: aload           12
        //    96: swap           
        //    97: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   100: astore          result$iv
        //   102: iinc            9, 1
        //   105: goto            60
        //   108: aload           result$iv
        //   110: dup            
        //   111: ifnonnull       121
        //   114: pop            
        //   115: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   118: checkcast       Ljava/util/Collection;
        //   121: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;>;
        //    StackMapTable: 00 03 FF 00 3C 00 0A 00 07 00 6C 07 00 6E 00 07 00 56 00 01 00 07 00 8F 01 00 00 FF 00 2F 00 09 00 00 00 00 00 00 00 00 07 00 8F 00 00 FF 00 0C 00 00 00 01 07 00 8F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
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
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* location */
        //     7: ldc             "location"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_1         /* name */
        //    14: aload_2         /* location */
        //    15: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.recordLookup:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)V
        //    18: aload_0         /* this */
        //    19: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //    22: astore_3       
        //    23: aload_0         /* this */
        //    24: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()[Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    27: astore          restScopes$iv
        //    29: iconst_0       
        //    30: istore          $i$f$getFromAllScopes
        //    32: aload_3         /* firstScope$iv */
        //    33: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    36: astore          it
        //    38: iconst_0       
        //    39: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedFunctions$1
        //    41: aload           it
        //    43: aload_1         /* name */
        //    44: aload_2         /* location */
        //    45: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    50: astore          result$iv
        //    52: iconst_0       
        //    53: istore          9
        //    55: aload           restScopes$iv
        //    57: arraylength    
        //    58: istore          6
        //    60: iload           9
        //    62: iload           6
        //    64: if_icmpge       108
        //    67: aload           restScopes$iv
        //    69: iload           9
        //    71: aaload         
        //    72: astore          scope$iv
        //    74: aload           result$iv
        //    76: aload           scope$iv
        //    78: astore          10
        //    80: astore          12
        //    82: iconst_0       
        //    83: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedFunctions$1
        //    85: aload           it
        //    87: aload_1         /* name */
        //    88: aload_2         /* location */
        //    89: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    94: aload           12
        //    96: swap           
        //    97: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //   100: astore          result$iv
        //   102: iinc            9, 1
        //   105: goto            60
        //   108: aload           result$iv
        //   110: dup            
        //   111: ifnonnull       121
        //   114: pop            
        //   115: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   118: checkcast       Ljava/util/Collection;
        //   121: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/name/Name;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 03 FF 00 3C 00 0A 00 07 00 6C 07 00 6E 00 07 00 56 00 01 00 07 00 8F 01 00 00 FF 00 2F 00 09 00 00 00 00 00 00 00 00 07 00 8F 00 00 FF 00 0C 00 00 00 01 07 00 8F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "kindFilter"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameFilter */
        //     7: ldc             "nameFilter"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //    16: astore_3       
        //    17: aload_0         /* this */
        //    18: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()[Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    21: astore          restScopes$iv
        //    23: iconst_0       
        //    24: istore          $i$f$getFromAllScopes
        //    26: aload_3         /* firstScope$iv */
        //    27: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //    30: astore          it
        //    32: iconst_0       
        //    33: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedDescriptors$1
        //    35: aload           it
        //    37: aload_1         /* kindFilter */
        //    38: aload_2         /* nameFilter */
        //    39: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    44: astore          result$iv
        //    46: iconst_0       
        //    47: istore          9
        //    49: aload           restScopes$iv
        //    51: arraylength    
        //    52: istore          6
        //    54: iload           9
        //    56: iload           6
        //    58: if_icmpge       102
        //    61: aload           restScopes$iv
        //    63: iload           9
        //    65: aaload         
        //    66: astore          scope$iv
        //    68: aload           result$iv
        //    70: aload           scope$iv
        //    72: astore          10
        //    74: astore          12
        //    76: iconst_0       
        //    77: istore          $i$a$-getFromAllScopes-JvmPackageScope$getContributedDescriptors$1
        //    79: aload           it
        //    81: aload_1         /* kindFilter */
        //    82: aload_2         /* nameFilter */
        //    83: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedDescriptors:(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //    88: aload           12
        //    90: swap           
        //    91: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.concat:(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;
        //    94: astore          result$iv
        //    96: iinc            9, 1
        //    99: goto            54
        //   102: aload           result$iv
        //   104: dup            
        //   105: ifnonnull       115
        //   108: pop            
        //   109: invokestatic    kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //   112: checkcast       Ljava/util/Collection;
        //   115: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lkotlin/jvm/functions/Function1<-Lkotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/Collection<Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 03 FF 00 36 00 0A 00 07 00 B0 07 00 B2 00 07 00 56 00 01 00 07 00 8F 01 00 00 FF 00 2F 00 09 00 00 00 00 00 00 00 00 07 00 8F 00 00 FF 00 0C 00 00 00 01 07 00 8F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()[Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //     4: astore_1       
        //     5: new             Ljava/util/LinkedHashSet;
        //     8: dup            
        //     9: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    12: checkcast       Ljava/util/Set;
        //    15: checkcast       Ljava/util/Collection;
        //    18: astore_2       
        //    19: nop            
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$flatMapTo */
        //    22: iconst_0       
        //    23: istore          4
        //    25: aload_1         /* $this$flatMapTo$iv */
        //    26: arraylength    
        //    27: istore          5
        //    29: iload           4
        //    31: iload           5
        //    33: if_icmpge       74
        //    36: aload_1         /* $this$flatMapTo$iv */
        //    37: iload           4
        //    39: aaload         
        //    40: astore          element$iv
        //    42: aload           element$iv
        //    44: astore          it
        //    46: iconst_0       
        //    47: istore          $i$a$-flatMapTo-JvmPackageScope$getFunctionNames$1
        //    49: aload           it
        //    51: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getFunctionNames:()Ljava/util/Set;
        //    56: checkcast       Ljava/lang/Iterable;
        //    59: astore          list$iv
        //    61: aload_2         /* destination$iv */
        //    62: aload           list$iv
        //    64: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    67: pop            
        //    68: iinc            4, 1
        //    71: goto            29
        //    74: aload_2         /* destination$iv */
        //    75: astore_1        /* $this$flatMapTo$iv */
        //    76: aload_1        
        //    77: checkcast       Ljava/util/Set;
        //    80: astore_2        /* $this$getFunctionNames_u24lambda_u247 */
        //    81: iconst_0       
        //    82: istore_3        /* $i$a$-apply-JvmPackageScope$getFunctionNames$2 */
        //    83: aload_2         /* $this$getFunctionNames_u24lambda_u247 */
        //    84: aload_0         /* this */
        //    85: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //    88: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope.getFunctionNames:()Ljava/util/Set;
        //    91: checkcast       Ljava/util/Collection;
        //    94: invokeinterface java/util/Set.addAll:(Ljava/util/Collection;)Z
        //    99: pop            
        //   100: nop            
        //   101: aload_1        
        //   102: checkcast       Ljava/util/Set;
        //   105: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 1D 00 06 07 00 02 07 00 56 07 00 8F 00 01 01 00 00 FF 00 2C 00 03 07 00 02 00 07 00 8F 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.getKotlinScopes:()[Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //     4: astore_1       
        //     5: new             Ljava/util/LinkedHashSet;
        //     8: dup            
        //     9: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    12: checkcast       Ljava/util/Set;
        //    15: checkcast       Ljava/util/Collection;
        //    18: astore_2       
        //    19: nop            
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$flatMapTo */
        //    22: iconst_0       
        //    23: istore          4
        //    25: aload_1         /* $this$flatMapTo$iv */
        //    26: arraylength    
        //    27: istore          5
        //    29: iload           4
        //    31: iload           5
        //    33: if_icmpge       74
        //    36: aload_1         /* $this$flatMapTo$iv */
        //    37: iload           4
        //    39: aaload         
        //    40: astore          element$iv
        //    42: aload           element$iv
        //    44: astore          it
        //    46: iconst_0       
        //    47: istore          $i$a$-flatMapTo-JvmPackageScope$getVariableNames$1
        //    49: aload           it
        //    51: invokeinterface kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getVariableNames:()Ljava/util/Set;
        //    56: checkcast       Ljava/lang/Iterable;
        //    59: astore          list$iv
        //    61: aload_2         /* destination$iv */
        //    62: aload           list$iv
        //    64: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //    67: pop            
        //    68: iinc            4, 1
        //    71: goto            29
        //    74: aload_2         /* destination$iv */
        //    75: astore_1        /* $this$flatMapTo$iv */
        //    76: aload_1        
        //    77: checkcast       Ljava/util/Set;
        //    80: astore_2        /* $this$getVariableNames_u24lambda_u249 */
        //    81: iconst_0       
        //    82: istore_3        /* $i$a$-apply-JvmPackageScope$getVariableNames$2 */
        //    83: aload_2         /* $this$getVariableNames_u24lambda_u249 */
        //    84: aload_0         /* this */
        //    85: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.javaScope:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope;
        //    88: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope.getVariableNames:()Ljava/util/Set;
        //    91: checkcast       Ljava/util/Collection;
        //    94: invokeinterface java/util/Set.addAll:(Ljava/util/Collection;)Z
        //    99: pop            
        //   100: nop            
        //   101: aload_1        
        //   102: checkcast       Ljava/util/Set;
        //   105: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 1D 00 06 07 00 02 07 00 56 07 00 8F 00 01 01 00 00 FF 00 2C 00 03 07 00 02 00 07 00 8F 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public Set<Name> getClassifierNames() {
        final Set<Name> flatMapClassifierNamesOrNull = MemberScopeKt.flatMapClassifierNamesOrNull(ArraysKt___ArraysKt.asIterable(this.getKotlinScopes()));
        Set<Name> set2;
        if (flatMapClassifierNamesOrNull != null) {
            final Set $this$getClassifierNames_u24lambda_u2410;
            final Set set = $this$getClassifierNames_u24lambda_u2410 = flatMapClassifierNamesOrNull;
            final int n = 0;
            $this$getClassifierNames_u24lambda_u2410.addAll(this.javaScope.getClassifierNames());
            set2 = set;
        }
        else {
            set2 = null;
        }
        return set2;
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        UtilsKt.record(this.c.getComponents().getLookupTracker(), location, this.packageFragment, name);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "scope for " + this.packageFragment;
    }
    
    private static final MemberScope[] kotlinScopes_delegate$lambda$1(final JvmPackageScope this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.packageFragment:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment;
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.getBinaryClasses$descriptors_jvm:()Ljava/util/Map;
        //     7: invokeinterface java/util/Map.values:()Ljava/util/Collection;
        //    12: checkcast       Ljava/lang/Iterable;
        //    15: astore_1        /* $this$mapNotNull$iv */
        //    16: iconst_0       
        //    17: istore_2        /* $i$f$mapNotNull */
        //    18: aload_1         /* $this$mapNotNull$iv */
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapNotNullTo
        //    35: aload_3         /* $this$mapNotNullTo$iv$iv */
        //    36: astore          $this$forEach$iv$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$forEach
        //    41: aload           $this$forEach$iv$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            135
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv$iv
        //    69: aload           element$iv$iv$iv
        //    71: astore          element$iv$iv
        //    73: iconst_0       
        //    74: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    76: aload           element$iv$iv
        //    78: checkcast       Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;
        //    81: astore          partClass
        //    83: iconst_0       
        //    84: istore          $i$a$-mapNotNull-JvmPackageScope$kotlinScopes$2$1
        //    86: aload_0         /* this$0 */
        //    87: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    90: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    93: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getDeserializedDescriptorResolver:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver;
        //    96: aload_0         /* this$0 */
        //    97: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/JvmPackageScope.packageFragment:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment;
        //   100: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;
        //   103: aload           partClass
        //   105: invokevirtual   kotlin/reflect/jvm/internal/impl/load/kotlin/DeserializedDescriptorResolver.createKotlinPackagePartScope:(Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentDescriptor;Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;)Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   108: dup            
        //   109: ifnull          130
        //   112: astore          it$iv$iv
        //   114: iconst_0       
        //   115: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   117: aload           destination$iv$iv
        //   119: aload           it$iv$iv
        //   121: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   126: pop            
        //   127: goto            131
        //   130: pop            
        //   131: nop            
        //   132: goto            50
        //   135: nop            
        //   136: aload           destination$iv$iv
        //   138: checkcast       Ljava/util/List;
        //   141: nop            
        //   142: checkcast       Ljava/lang/Iterable;
        //   145: invokestatic    kotlin/reflect/jvm/internal/impl/util/collectionUtils/ScopeUtilsKt.listOfNonEmptyScopes:(Ljava/lang/Iterable;)Lkotlin/reflect/jvm/internal/impl/utils/SmartList;
        //   148: checkcast       Ljava/util/Collection;
        //   151: astore_1       
        //   152: nop            
        //   153: iconst_0       
        //   154: istore_2        /* $i$f$toTypedArray */
        //   155: aload_1         /* $this$toTypedArray$iv */
        //   156: astore_3        /* thisCollection$iv */
        //   157: aload_3         /* thisCollection$iv */
        //   158: iconst_0       
        //   159: anewarray       Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   162: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   167: checkcast       [Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   170: areturn        
        //    StackMapTable: 00 04 FF 00 32 00 09 07 00 02 00 00 00 07 00 8F 00 00 00 07 01 25 00 00 F7 00 4F 07 00 06 00 FF 00 03 00 05 00 00 00 00 07 00 8F 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(JvmPackageScope.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0)) };
    }
}
