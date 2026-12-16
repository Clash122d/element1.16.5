// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryPackageSourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.KProperty;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;

@SourceDebugExtension({ "SMAP\nLazyJavaPackageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyJavaPackageFragment.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1611#2,9:98\n1863#2:107\n1864#2:110\n1620#2:111\n1557#2:112\n1628#2,3:113\n1#3:108\n1#3:109\n*S KotlinDebug\n*F\n+ 1 LazyJavaPackageFragment.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/LazyJavaPackageFragment\n*L\n47#1:98,9\n47#1:107\n47#1:110\n47#1:111\n56#1:112\n56#1:113,3\n47#1:109\n*E\n" })
public final class LazyJavaPackageFragment extends PackageFragmentDescriptorImpl
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final JavaPackage jPackage;
    @NotNull
    private final LazyJavaResolverContext c;
    @NotNull
    private final JvmMetadataVersion jvmMetadataVersion;
    @NotNull
    private final NotNullLazyValue binaryClasses$delegate;
    @NotNull
    private final JvmPackageScope scope;
    @NotNull
    private final NotNullLazyValue<List<FqName>> subPackages;
    @NotNull
    private final Annotations annotations;
    @NotNull
    private final NotNullLazyValue partToFacade$delegate;
    
    public LazyJavaPackageFragment(@NotNull final LazyJavaResolverContext outerContext, @NotNull final JavaPackage jPackage) {
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        super(outerContext.getModule(), jPackage.getFqName());
        this.jPackage = jPackage;
        this.c = ContextKt.childForClassOrPackage$default(outerContext, this, null, 0, 6, null);
        this.jvmMetadataVersion = DeserializationHelpersKt.jvmMetadataVersionOrDefault(outerContext.getComponents().getDeserializedDescriptorResolver().getComponents().getConfiguration());
        this.binaryClasses$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaPackageFragment$$Lambda$0(this));
        this.scope = new JvmPackageScope(this.c, this.jPackage, this);
        this.subPackages = this.c.getStorageManager().createRecursionTolerantLazyValue(new LazyJavaPackageFragment$$Lambda$1(this), CollectionsKt__CollectionsKt.emptyList());
        this.annotations = (this.c.getComponents().getJavaTypeEnhancementState().getDisabledDefaultAnnotations() ? Annotations.Companion.getEMPTY() : LazyJavaAnnotationsKt.resolveAnnotations(this.c, this.jPackage));
        this.partToFacade$delegate = this.c.getStorageManager().createLazyValue((Function0<?>)new LazyJavaPackageFragment$$Lambda$2(this));
    }
    
    @NotNull
    public final Map<String, KotlinJvmBinaryClass> getBinaryClasses$descriptors_jvm() {
        return StorageKt.getValue((NotNullLazyValue<? extends Map<String, KotlinJvmBinaryClass>>)this.binaryClasses$delegate, (Object)this, (KProperty<?>)LazyJavaPackageFragment.$$delegatedProperties[0]);
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.annotations;
    }
    
    @NotNull
    public final List<FqName> getSubPackageFqNames$descriptors_jvm() {
        return this.subPackages.invoke();
    }
    
    @Nullable
    public final ClassDescriptor findClassifierByJavaClass$descriptors_jvm(@NotNull final JavaClass jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        return this.scope.getJavaScope$descriptors_jvm().findClassifierByJavaClass$descriptors_jvm(jClass);
    }
    
    @NotNull
    @Override
    public JvmPackageScope getMemberScope() {
        return this.scope;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Lazy Java package fragment: " + this.getFqName() + " of module " + this.c.getComponents().getModule();
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        return new KotlinJvmBinaryPackageSourceElement(this);
    }
    
    private static final Map binaryClasses_delegate$lambda$2(final LazyJavaPackageFragment this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //     4: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //     7: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getPackagePartProvider:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/PackagePartProvider;
        //    10: aload_0         /* this$0 */
        //    11: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.getFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    14: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //    17: invokeinterface kotlin/reflect/jvm/internal/impl/load/kotlin/PackagePartProvider.findPackageParts:(Ljava/lang/String;)Ljava/util/List;
        //    22: checkcast       Ljava/lang/Iterable;
        //    25: astore_1        /* $this$mapNotNull$iv */
        //    26: iconst_0       
        //    27: istore_2        /* $i$f$mapNotNull */
        //    28: aload_1         /* $this$mapNotNull$iv */
        //    29: astore_3       
        //    30: new             Ljava/util/ArrayList;
        //    33: dup            
        //    34: invokespecial   java/util/ArrayList.<init>:()V
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore          destination$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$mapNotNullTo
        //    45: aload_3         /* $this$mapNotNullTo$iv$iv */
        //    46: astore          $this$forEach$iv$iv$iv
        //    48: iconst_0       
        //    49: istore          $i$f$forEach
        //    51: aload           $this$forEach$iv$iv$iv
        //    53: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    58: astore          8
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.hasNext:()Z
        //    67: ifeq            186
        //    70: aload           8
        //    72: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    77: astore          element$iv$iv$iv
        //    79: aload           element$iv$iv$iv
        //    81: astore          element$iv$iv
        //    83: iconst_0       
        //    84: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    86: aload           element$iv$iv
        //    88: checkcast       Ljava/lang/String;
        //    91: astore          partName
        //    93: iconst_0       
        //    94: istore          $i$a$-mapNotNull-LazyJavaPackageFragment$binaryClasses$2$1
        //    96: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //    99: aload           partName
        //   101: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.byInternalName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;
        //   104: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.getFqNameForTopLevelClassMaybeWithDollars:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   107: dup            
        //   108: ldc_w           "getFqNameForTopLevelClassMaybeWithDollars(...)"
        //   111: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   114: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   117: astore          classId
        //   119: aload_0         /* this$0 */
        //   120: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.c:Lkotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   123: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lkotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   126: invokevirtual   kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getKotlinClassFinder:()Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinder;
        //   129: aload           classId
        //   131: aload_0         /* this$0 */
        //   132: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.jvmMetadataVersion:Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;
        //   135: invokestatic    kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinderKt.findKotlinClass:(Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinder;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;)Lkotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;
        //   138: dup            
        //   139: ifnull          157
        //   142: astore          it
        //   144: iconst_0       
        //   145: istore          $i$a$-let-LazyJavaPackageFragment$binaryClasses$2$1$1
        //   147: aload           partName
        //   149: aload           it
        //   151: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   154: goto            159
        //   157: pop            
        //   158: aconst_null    
        //   159: dup            
        //   160: ifnull          181
        //   163: astore          it$iv$iv
        //   165: iconst_0       
        //   166: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   168: aload           destination$iv$iv
        //   170: aload           it$iv$iv
        //   172: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   177: pop            
        //   178: goto            182
        //   181: pop            
        //   182: nop            
        //   183: goto            60
        //   186: nop            
        //   187: aload           destination$iv$iv
        //   189: checkcast       Ljava/util/List;
        //   192: nop            
        //   193: checkcast       Ljava/lang/Iterable;
        //   196: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   199: areturn        
        //    StackMapTable: 00 06 FF 00 3C 00 09 07 00 02 00 00 00 07 01 18 00 00 00 07 01 1E 00 00 F7 00 60 07 01 4D 41 07 01 4F 55 07 01 4F 00 FF 00 03 00 05 00 00 00 00 07 01 18 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final List subPackages$lambda$3(final LazyJavaPackageFragment this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.jPackage:Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage;
        //     4: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage.getSubPackages:()Ljava/util/Collection;
        //     9: checkcast       Ljava/lang/Iterable;
        //    12: astore_1        /* $this$map$iv */
        //    13: iconst_0       
        //    14: istore_2        /* $i$f$map */
        //    15: aload_1         /* $this$map$iv */
        //    16: astore_3       
        //    17: new             Ljava/util/ArrayList;
        //    20: dup            
        //    21: aload_1         /* $this$map$iv */
        //    22: bipush          10
        //    24: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    27: invokespecial   java/util/ArrayList.<init>:(I)V
        //    30: checkcast       Ljava/util/Collection;
        //    33: astore          destination$iv$iv
        //    35: iconst_0       
        //    36: istore          $i$f$mapTo
        //    38: aload_3         /* $this$mapTo$iv$iv */
        //    39: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    44: astore          6
        //    46: aload           6
        //    48: invokeinterface java/util/Iterator.hasNext:()Z
        //    53: ifeq            98
        //    56: aload           6
        //    58: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    63: astore          item$iv$iv
        //    65: aload           destination$iv$iv
        //    67: aload           item$iv$iv
        //    69: checkcast       Lkotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage;
        //    72: astore          8
        //    74: astore          10
        //    76: iconst_0       
        //    77: istore          $i$a$-map-LazyJavaPackageFragment$subPackages$1$1
        //    79: aload           p0
        //    81: invokeinterface kotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage.getFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    86: aload           10
        //    88: swap           
        //    89: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    94: pop            
        //    95: goto            46
        //    98: aload           destination$iv$iv
        //   100: checkcast       Ljava/util/List;
        //   103: nop            
        //   104: areturn        
        //    StackMapTable: 00 02 FF 00 2E 00 07 00 00 00 00 07 01 18 00 07 01 1E 00 00 F9 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final HashMap partToFacade_delegate$lambda$4(final LazyJavaPackageFragment this$0) {
        final HashMap result = new HashMap();
        for (final Map.Entry entry : this$0.getBinaryClasses$descriptors_jvm().entrySet()) {
            final String partInternalName = (String)entry.getKey();
            final KotlinJvmBinaryClass kotlinClass = (KotlinJvmBinaryClass)entry.getValue();
            final JvmClassName byInternalName = JvmClassName.byInternalName(partInternalName);
            Intrinsics.checkNotNullExpressionValue(byInternalName, "byInternalName(...)");
            final JvmClassName partName = byInternalName;
            final KotlinClassHeader header = kotlinClass.getClassHeader();
            switch (WhenMappings.$EnumSwitchMapping$0[header.getKind().ordinal()]) {
                case 1: {
                    final Map map = result;
                    final String multifileClassName = header.getMultifileClassName();
                    if (multifileClassName == null) {
                        continue;
                    }
                    map.put(partName, JvmClassName.byInternalName(multifileClassName));
                    continue;
                }
                case 2: {
                    result.put(partName, partName);
                    continue;
                }
            }
        }
        return result;
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(LazyJavaPackageFragment.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0)), Reflection.property1(new PropertyReference1Impl(LazyJavaPackageFragment.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0)) };
    }
}
