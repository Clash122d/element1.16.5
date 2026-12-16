// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryPackageSourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;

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
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this$0 */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getPackagePartProvider:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/PackagePartProvider;
        //    17: aload_0         /* this$0 */
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.getFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    21: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.asString:()Ljava/lang/String;
        //    24: dup            
        //    25: ldc_w           "asString(...)"
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    31: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/PackagePartProvider.findPackageParts:(Ljava/lang/String;)Ljava/util/List;
        //    36: checkcast       Ljava/lang/Iterable;
        //    39: astore_1        /* $this$mapNotNull$iv */
        //    40: iconst_0       
        //    41: istore_2        /* $i$f$mapNotNull */
        //    42: aload_1         /* $this$mapNotNull$iv */
        //    43: astore_3       
        //    44: new             Ljava/util/ArrayList;
        //    47: dup            
        //    48: invokespecial   java/util/ArrayList.<init>:()V
        //    51: checkcast       Ljava/util/Collection;
        //    54: astore          destination$iv$iv
        //    56: iconst_0       
        //    57: istore          $i$f$mapNotNullTo
        //    59: aload_3         /* $this$mapNotNullTo$iv$iv */
        //    60: astore          $this$forEach$iv$iv$iv
        //    62: iconst_0       
        //    63: istore          $i$f$forEach
        //    65: aload           $this$forEach$iv$iv$iv
        //    67: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    72: astore          8
        //    74: aload           8
        //    76: invokeinterface java/util/Iterator.hasNext:()Z
        //    81: ifeq            200
        //    84: aload           8
        //    86: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    91: astore          element$iv$iv$iv
        //    93: aload           element$iv$iv$iv
        //    95: astore          element$iv$iv
        //    97: iconst_0       
        //    98: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   100: aload           element$iv$iv
        //   102: checkcast       Ljava/lang/String;
        //   105: astore          partName
        //   107: iconst_0       
        //   108: istore          $i$a$-mapNotNull-LazyJavaPackageFragment$binaryClasses$2$1
        //   110: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   113: aload           partName
        //   115: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.byInternalName:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName;
        //   118: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName.getFqNameForTopLevelClassMaybeWithDollars:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   121: dup            
        //   122: ldc_w           "getFqNameForTopLevelClassMaybeWithDollars(...)"
        //   125: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   128: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   131: astore          classId
        //   133: aload_0         /* this$0 */
        //   134: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   137: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getComponents:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents;
        //   140: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/JavaResolverComponents.getKotlinClassFinder:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinder;
        //   143: aload           classId
        //   145: aload_0         /* this$0 */
        //   146: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.jvmMetadataVersion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;
        //   149: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinderKt.findKotlinClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinClassFinder;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/KotlinJvmBinaryClass;
        //   152: dup            
        //   153: ifnull          171
        //   156: astore          it
        //   158: iconst_0       
        //   159: istore          $i$a$-let-LazyJavaPackageFragment$binaryClasses$2$1$1
        //   161: aload           partName
        //   163: aload           it
        //   165: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   168: goto            173
        //   171: pop            
        //   172: aconst_null    
        //   173: dup            
        //   174: ifnull          195
        //   177: astore          it$iv$iv
        //   179: iconst_0       
        //   180: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   182: aload           destination$iv$iv
        //   184: aload           it$iv$iv
        //   186: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   191: pop            
        //   192: goto            196
        //   195: pop            
        //   196: nop            
        //   197: goto            74
        //   200: nop            
        //   201: aload           destination$iv$iv
        //   203: checkcast       Ljava/util/List;
        //   206: nop            
        //   207: checkcast       Ljava/lang/Iterable;
        //   210: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   213: areturn        
        //    StackMapTable: 00 06 FF 00 4A 00 09 07 00 02 00 00 00 07 01 1F 00 00 00 07 01 25 00 00 F7 00 60 07 01 51 41 07 01 53 55 07 01 53 00 FF 00 03 00 05 00 00 00 00 07 01 1F 00 00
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
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this$0 */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaPackageFragment.jPackage:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage;
        //    11: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage.getSubPackages:()Ljava/util/Collection;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_1        /* $this$map$iv */
        //    20: iconst_0       
        //    21: istore_2        /* $i$f$map */
        //    22: aload_1         /* $this$map$iv */
        //    23: astore_3       
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: aload_1         /* $this$map$iv */
        //    29: bipush          10
        //    31: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    34: invokespecial   java/util/ArrayList.<init>:(I)V
        //    37: checkcast       Ljava/util/Collection;
        //    40: astore          destination$iv$iv
        //    42: iconst_0       
        //    43: istore          $i$f$mapTo
        //    45: aload_3         /* $this$mapTo$iv$iv */
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          6
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            105
        //    63: aload           6
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv
        //    72: aload           destination$iv$iv
        //    74: aload           item$iv$iv
        //    76: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage;
        //    79: astore          8
        //    81: astore          10
        //    83: iconst_0       
        //    84: istore          $i$a$-map-LazyJavaPackageFragment$subPackages$1$1
        //    86: aload           p0
        //    88: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaPackage.getFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    93: aload           10
        //    95: swap           
        //    96: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   101: pop            
        //   102: goto            53
        //   105: aload           destination$iv$iv
        //   107: checkcast       Ljava/util/List;
        //   110: nop            
        //   111: areturn        
        //    StackMapTable: 00 02 FF 00 35 00 07 00 00 00 00 07 01 1F 00 07 01 25 00 00 F9 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final HashMap partToFacade_delegate$lambda$4(final LazyJavaPackageFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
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
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaPackageFragment.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaPackageFragment.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;")) };
    }
}
