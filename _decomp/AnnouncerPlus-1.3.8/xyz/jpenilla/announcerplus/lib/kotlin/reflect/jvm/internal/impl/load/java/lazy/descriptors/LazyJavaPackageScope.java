// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nLazyJavaPackageScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageScope\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1628#2,3:190\n1619#2:193\n1863#2:194\n1864#2:196\n1620#2:197\n774#2:198\n865#2,2:199\n1#3:195\n1#3:201\n*S KotlinDebug\n*F\n+ 1 LazyJavaPackageScope.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageScope\n*L\n160#1:190,3\n162#1:193\n162#1:194\n162#1:196\n162#1:197\n185#1:198\n185#1:199,2\n162#1:195\n*E\n" })
public final class LazyJavaPackageScope extends LazyJavaStaticScope
{
    @NotNull
    private final JavaPackage jPackage;
    @NotNull
    private final LazyJavaPackageFragment ownerDescriptor;
    @NotNull
    private final NullableLazyValue<Set<String>> knownClassNamesInPackage;
    @NotNull
    private final MemoizedFunctionToNullable<FindClassRequest, ClassDescriptor> classes;
    
    public LazyJavaPackageScope(@NotNull final LazyJavaResolverContext c, @NotNull final JavaPackage jPackage, @NotNull final LazyJavaPackageFragment ownerDescriptor) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        super(c);
        this.jPackage = jPackage;
        this.ownerDescriptor = ownerDescriptor;
        this.knownClassNamesInPackage = c.getStorageManager().createNullableLazyValue((Function0<? extends Set<String>>)new LazyJavaPackageScope$$Lambda$0(c, this));
        this.classes = c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super FindClassRequest, ? extends ClassDescriptor>)new LazyJavaPackageScope$$Lambda$1(this, c));
    }
    
    @NotNull
    @Override
    protected LazyJavaPackageFragment getOwnerDescriptor() {
        return this.ownerDescriptor;
    }
    
    private final JvmMetadataVersion getJvmMetadataVersion() {
        return DeserializationHelpersKt.jvmMetadataVersionOrDefault(this.getC().getComponents().getDeserializedDescriptorResolver().getComponents().getConfiguration());
    }
    
    private final KotlinClassLookupResult resolveKotlinBinaryClass(final KotlinJvmBinaryClass kotlinClass) {
        KotlinClassLookupResult kotlinClassLookupResult;
        if (kotlinClass == null) {
            kotlinClassLookupResult = KotlinClassLookupResult.NotFound.INSTANCE;
        }
        else if (kotlinClass.getClassHeader().getKind() == KotlinClassHeader.Kind.CLASS) {
            final ClassDescriptor descriptor = this.getC().getComponents().getDeserializedDescriptorResolver().resolveClass(kotlinClass);
            kotlinClassLookupResult = ((descriptor != null) ? new KotlinClassLookupResult.Found(descriptor) : ((KotlinClassLookupResult)KotlinClassLookupResult.NotFound.INSTANCE));
        }
        else {
            kotlinClassLookupResult = KotlinClassLookupResult.SyntheticClass.INSTANCE;
        }
        return kotlinClassLookupResult;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.findClassifier(name, null);
    }
    
    private final ClassDescriptor findClassifier(final Name name, final JavaClass javaClass) {
        if (!SpecialNames.INSTANCE.isSafeIdentifier(name)) {
            return null;
        }
        final Set knownClassNamesInPackage = this.knownClassNamesInPackage.invoke();
        if (javaClass == null && knownClassNamesInPackage != null && !knownClassNamesInPackage.contains(name.asString())) {
            return null;
        }
        return this.classes.invoke(new FindClassRequest(name, javaClass));
    }
    
    @Nullable
    public final ClassDescriptor findClassifierByJavaClass$descriptors_jvm(@NotNull final JavaClass javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        return this.findClassifier(javaClass.getName(), javaClass);
    }
    
    @NotNull
    @Override
    public Collection<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    protected DeclaredMemberIndex computeMemberIndex() {
        return DeclaredMemberIndex.Empty.INSTANCE;
    }
    
    @NotNull
    @Override
    protected Set<Name> computeClassNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "kindFilter"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* kindFilter */
        //     8: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getNON_SINGLETON_CLASSIFIERS_MASK:()I
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.acceptsKinds:(I)Z
        //    17: ifne            24
        //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //    23: areturn        
        //    24: aload_0         /* this */
        //    25: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope.knownClassNamesInPackage:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NullableLazyValue;
        //    28: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NullableLazyValue.invoke:()Ljava/lang/Object;
        //    33: checkcast       Ljava/util/Set;
        //    36: astore_3        /* knownClassNamesInPackage */
        //    37: aload_3         /* knownClassNamesInPackage */
        //    38: dup            
        //    39: ifnull          127
        //    42: checkcast       Ljava/lang/Iterable;
        //    45: astore          4
        //    47: new             Ljava/util/HashSet;
        //    50: dup            
        //    51: invokespecial   java/util/HashSet.<init>:()V
        //    54: checkcast       Ljava/util/Collection;
        //    57: astore          destination$iv
        //    59: iconst_0       
        //    60: istore          $i$f$mapTo
        //    62: aload           $this$mapTo$iv
        //    64: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    69: astore          7
        //    71: aload           7
        //    73: invokeinterface java/util/Iterator.hasNext:()Z
        //    78: ifeq            121
        //    81: aload           7
        //    83: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    88: astore          item$iv
        //    90: aload           destination$iv
        //    92: aload           item$iv
        //    94: checkcast       Ljava/lang/String;
        //    97: astore          9
        //    99: astore          17
        //   101: iconst_0       
        //   102: istore          $i$a$-mapTo-LazyJavaPackageScope$computeClassNames$1
        //   104: aload           it
        //   106: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   109: aload           17
        //   111: swap           
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            71
        //   121: aload           destination$iv
        //   123: checkcast       Ljava/util/Set;
        //   126: areturn        
        //   127: pop            
        //   128: aload_0         /* this */
        //   129: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope.jPackage:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage;
        //   132: aload_2         /* nameFilter */
        //   133: dup            
        //   134: ifnonnull       141
        //   137: pop            
        //   138: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/FunctionsKt.alwaysTrue:()Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   141: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage.getClasses:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //   146: checkcast       Ljava/lang/Iterable;
        //   149: astore          4
        //   151: new             Ljava/util/LinkedHashSet;
        //   154: dup            
        //   155: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   158: checkcast       Ljava/util/Collection;
        //   161: astore          5
        //   163: nop            
        //   164: iconst_0       
        //   165: istore          $i$f$mapNotNullTo
        //   167: aload           $this$mapNotNullTo$iv
        //   169: astore          $this$forEach$iv$iv
        //   171: iconst_0       
        //   172: istore          $i$f$forEach
        //   174: aload           $this$forEach$iv$iv
        //   176: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   181: astore          9
        //   183: aload           9
        //   185: invokeinterface java/util/Iterator.hasNext:()Z
        //   190: ifeq            270
        //   193: aload           9
        //   195: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   200: astore          element$iv$iv
        //   202: aload           element$iv$iv
        //   204: astore          element$iv
        //   206: iconst_0       
        //   207: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv
        //   209: aload           element$iv
        //   211: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //   214: astore          klass
        //   216: iconst_0       
        //   217: istore          $i$a$-mapNotNullTo-LazyJavaPackageScope$computeClassNames$2
        //   219: aload           klass
        //   221: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getLightClassOriginKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/LightClassOriginKind;
        //   226: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/LightClassOriginKind.SOURCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/LightClassOriginKind;
        //   229: if_acmpne       236
        //   232: aconst_null    
        //   233: goto            243
        //   236: aload           klass
        //   238: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   243: dup            
        //   244: ifnull          265
        //   247: astore          it$iv
        //   249: iconst_0       
        //   250: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv
        //   252: aload           destination$iv
        //   254: aload           it$iv
        //   256: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   261: pop            
        //   262: goto            266
        //   265: pop            
        //   266: nop            
        //   267: goto            183
        //   270: nop            
        //   271: aload           destination$iv
        //   273: checkcast       Ljava/util/Set;
        //   276: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 0B FF 00 18 00 03 07 00 02 00 07 01 1D 00 00 FF 00 2E 00 08 00 00 00 00 00 07 01 00 00 07 01 2A 00 00 F9 00 31 FF 00 05 00 03 07 00 02 00 07 01 1D 00 01 07 00 D5 FF 00 0D 00 00 00 02 07 01 42 07 01 1D FF 00 29 00 0A 00 00 00 00 00 07 01 00 00 00 00 07 01 2A 00 00 FF 00 34 00 0E 00 00 00 00 00 07 01 00 00 00 00 07 01 2A 00 00 00 07 00 F1 00 00 FF 00 06 00 0A 00 00 00 00 00 07 01 00 00 00 00 07 01 2A 00 01 07 00 D7 55 07 00 D7 00 FF 00 03 00 06 00 00 00 00 00 07 01 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    protected Set<Name> computeFunctionNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return SetsKt__SetsKt.emptySet();
    }
    
    @Override
    protected void computeNonDeclaredFunctions(@NotNull final Collection<SimpleFunctionDescriptor> result, @NotNull final Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }
    
    @NotNull
    @Override
    protected Set<Name> computePropertyNames(@NotNull final DescriptorKindFilter kindFilter, @Nullable final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return SetsKt__SetsKt.emptySet();
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "kindFilter"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* nameFilter */
        //     8: ldc_w           "nameFilter"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_1         /* kindFilter */
        //    15: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getCLASSIFIERS_MASK:()I
        //    21: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion;
        //    24: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter$Companion.getNON_SINGLETON_CLASSIFIERS_MASK:()I
        //    27: ior            
        //    28: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter.acceptsKinds:(I)Z
        //    31: ifne            43
        //    34: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    37: checkcast       Ljava/util/Collection;
        //    40: goto            185
        //    43: aload_0         /* this */
        //    44: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageScope.getAllDescriptors:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue;
        //    47: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/NotNullLazyValue.invoke:()Ljava/lang/Object;
        //    52: checkcast       Ljava/lang/Iterable;
        //    55: astore_3        /* $this$filter$iv */
        //    56: iconst_0       
        //    57: istore          $i$f$filter
        //    59: aload_3         /* $this$filter$iv */
        //    60: astore          5
        //    62: new             Ljava/util/ArrayList;
        //    65: dup            
        //    66: invokespecial   java/util/ArrayList.<init>:()V
        //    69: checkcast       Ljava/util/Collection;
        //    72: astore          destination$iv$iv
        //    74: iconst_0       
        //    75: istore          $i$f$filterTo
        //    77: aload           $this$filterTo$iv$iv
        //    79: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    84: astore          8
        //    86: aload           8
        //    88: invokeinterface java/util/Iterator.hasNext:()Z
        //    93: ifeq            176
        //    96: aload           8
        //    98: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   103: astore          element$iv$iv
        //   105: aload           element$iv$iv
        //   107: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   110: astore          it
        //   112: iconst_0       
        //   113: istore          $i$a$-filter-LazyJavaPackageScope$getContributedDescriptors$1
        //   115: aload           it
        //   117: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   120: ifeq            159
        //   123: aload_2         /* nameFilter */
        //   124: aload           it
        //   126: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   129: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   134: dup            
        //   135: ldc_w           "getName(...)"
        //   138: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   141: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   146: checkcast       Ljava/lang/Boolean;
        //   149: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   152: ifeq            159
        //   155: iconst_1       
        //   156: goto            160
        //   159: iconst_0       
        //   160: ifeq            86
        //   163: aload           destination$iv$iv
        //   165: aload           element$iv$iv
        //   167: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   172: pop            
        //   173: goto            86
        //   176: aload           destination$iv$iv
        //   178: checkcast       Ljava/util/List;
        //   181: nop            
        //   182: checkcast       Ljava/util/Collection;
        //   185: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/DescriptorKindFilter;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Ljava/lang/Boolean;>;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;>;
        //    StackMapTable: 00 06 FF 00 2B 00 03 07 00 02 00 07 01 1D 00 00 FF 00 2A 00 09 00 00 07 01 1D 00 00 00 07 01 00 00 07 01 2A 00 00 FC 00 48 07 01 94 40 01 FF 00 0F 00 07 00 00 00 00 00 00 07 01 00 00 00 FF 00 08 00 00 00 01 07 01 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Set knownClassNamesInPackage$lambda$0(final LazyJavaResolverContext $c, final LazyJavaPackageScope this$0) {
        Intrinsics.checkNotNullParameter($c, "$c");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return $c.getComponents().getFinder().knownClassNamesInPackage(this$0.getOwnerDescriptor().getFqName());
    }
    
    private static final ClassDescriptor classes$lambda$1(final LazyJavaPackageScope this$0, final LazyJavaResolverContext $c, final FindClassRequest request) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($c, "$c");
        Intrinsics.checkNotNullParameter(request, "request");
        final ClassId requestClassId = new ClassId(this$0.getOwnerDescriptor().getFqName(), request.getName());
        final KotlinClassFinder.Result result;
        final KotlinClassFinder.Result kotlinClassOrClassFileContent = result = ((request.getJavaClass() != null) ? $c.getComponents().getKotlinClassFinder().findKotlinClassOrContent(request.getJavaClass(), this$0.getJvmMetadataVersion()) : $c.getComponents().getKotlinClassFinder().findKotlinClassOrContent(requestClassId, this$0.getJvmMetadataVersion()));
        final KotlinJvmBinaryClass kotlinJvmBinaryClass;
        final KotlinJvmBinaryClass kotlinBinaryClass = kotlinJvmBinaryClass = ((result != null) ? result.toKotlinJvmBinaryClass() : null);
        final ClassId classId = (kotlinJvmBinaryClass != null) ? kotlinJvmBinaryClass.getClassId() : null;
        if (classId != null && (classId.isNestedClass() || classId.isLocal())) {
            return null;
        }
        final KotlinClassLookupResult kotlinResult = this$0.resolveKotlinBinaryClass(kotlinBinaryClass);
        ClassDescriptor descriptor;
        if (kotlinResult instanceof KotlinClassLookupResult.Found) {
            descriptor = ((KotlinClassLookupResult.Found)kotlinResult).getDescriptor();
        }
        else if (kotlinResult instanceof KotlinClassLookupResult.SyntheticClass) {
            descriptor = null;
        }
        else {
            if (!(kotlinResult instanceof KotlinClassLookupResult.NotFound)) {
                throw new NoWhenBranchMatchedException();
            }
            JavaClass javaClass2;
            if ((javaClass2 = request.getJavaClass()) == null) {
                final JavaClassFinder finder = $c.getComponents().getFinder();
                final ClassId classId2 = requestClassId;
                final KotlinClassFinder.Result.ClassFileContent classFileContent = (kotlinClassOrClassFileContent instanceof KotlinClassFinder.Result.ClassFileContent) ? ((KotlinClassFinder.Result.ClassFileContent)kotlinClassOrClassFileContent) : null;
                javaClass2 = finder.findClass(new JavaClassFinder.Request(classId2, (byte[])((classFileContent != null) ? classFileContent.getContent() : null), null, 4, null));
            }
            final JavaClass javaClass3;
            final JavaClass javaClass = javaClass3 = javaClass2;
            if (((javaClass3 != null) ? javaClass3.getLightClassOriginKind() : null) == LightClassOriginKind.BINARY) {
                throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + javaClass + "\nClassId: " + requestClassId + "\nfindKotlinClass(JavaClass) = " + KotlinClassFinderKt.findKotlinClass($c.getComponents().getKotlinClassFinder(), javaClass, this$0.getJvmMetadataVersion()) + "\nfindKotlinClass(ClassId) = " + KotlinClassFinderKt.findKotlinClass($c.getComponents().getKotlinClassFinder(), requestClassId, this$0.getJvmMetadataVersion()) + '\n');
            }
            final JavaClass javaClass4 = javaClass;
            final FqName actualFqName = (javaClass4 != null) ? javaClass4.getFqName() : null;
            JavaClassDescriptor javaClassDescriptor;
            if (actualFqName == null || actualFqName.isRoot() || !Intrinsics.areEqual(actualFqName.parent(), this$0.getOwnerDescriptor().getFqName())) {
                javaClassDescriptor = null;
            }
            else {
                final LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor($c, this$0.getOwnerDescriptor(), javaClass, null, 8, null);
                final JavaClassesTracker javaClassesTracker = $c.getComponents().getJavaClassesTracker();
                final JavaClassDescriptor p0 = lazyJavaClassDescriptor;
                final int n = 0;
                javaClassesTracker.reportClass(p0);
                javaClassDescriptor = lazyJavaClassDescriptor;
            }
            descriptor = javaClassDescriptor;
        }
        return descriptor;
    }
    
    private abstract static class KotlinClassLookupResult
    {
        public static final class Found extends KotlinClassLookupResult
        {
            @NotNull
            private final ClassDescriptor descriptor;
            
            public Found(@NotNull final ClassDescriptor descriptor) {
                Intrinsics.checkNotNullParameter(descriptor, "descriptor");
                super(null);
                this.descriptor = descriptor;
            }
            
            @NotNull
            public final ClassDescriptor getDescriptor() {
                return this.descriptor;
            }
        }
        
        public static final class NotFound extends KotlinClassLookupResult
        {
            @NotNull
            public static final NotFound INSTANCE;
            
            private NotFound() {
                super(null);
            }
            
            static {
                INSTANCE = new NotFound();
            }
        }
        
        public static final class SyntheticClass extends KotlinClassLookupResult
        {
            @NotNull
            public static final SyntheticClass INSTANCE;
            
            private SyntheticClass() {
                super(null);
            }
            
            static {
                INSTANCE = new SyntheticClass();
            }
        }
    }
    
    private static final class FindClassRequest
    {
        @NotNull
        private final Name name;
        @Nullable
        private final JavaClass javaClass;
        
        public FindClassRequest(@NotNull final Name name, @Nullable final JavaClass javaClass) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.javaClass = javaClass;
        }
        
        @NotNull
        public final Name getName() {
            return this.name;
        }
        
        @Nullable
        public final JavaClass getJavaClass() {
            return this.javaClass;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof FindClassRequest && Intrinsics.areEqual(this.name, ((FindClassRequest)other).name);
        }
        
        @Override
        public int hashCode() {
            return this.name.hashCode();
        }
    }
}
