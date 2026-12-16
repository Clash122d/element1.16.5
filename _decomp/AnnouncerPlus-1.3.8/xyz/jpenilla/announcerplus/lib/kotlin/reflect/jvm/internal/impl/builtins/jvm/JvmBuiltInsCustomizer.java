// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KDeclarationContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Ref;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.DFS;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;

@SourceDebugExtension({ "SMAP\nJvmBuiltInsCustomizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmBuiltInsCustomizer.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,376:1\n1755#2,3:377\n1611#2,9:380\n1863#2:389\n1864#2:391\n1620#2:392\n1557#2:393\n1628#2,3:394\n774#2:397\n865#2:398\n1755#2,3:399\n866#2:402\n774#2:403\n865#2:404\n2632#2,3:405\n866#2:408\n1557#2:409\n1628#2,3:410\n1755#2,3:413\n1611#2,9:416\n1863#2:425\n1864#2:427\n1620#2:428\n1#3:390\n1#3:426\n*S KotlinDebug\n*F\n+ 1 JvmBuiltInsCustomizer.kt\norg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer\n*L\n120#1:377,3\n136#1:380,9\n136#1:389\n136#1:391\n136#1:392\n195#1:393\n195#1:394,3\n209#1:397\n209#1:398\n214#1:399,3\n209#1:402\n317#1:403\n317#1:404\n319#1:405,3\n317#1:408\n326#1:409\n326#1:410,3\n353#1:413,3\n257#1:416,9\n257#1:425\n257#1:427\n257#1:428\n136#1:390\n257#1:426\n*E\n" })
public final class JvmBuiltInsCustomizer implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final ModuleDescriptor moduleDescriptor;
    @NotNull
    private final JavaToKotlinClassMapper j2kClassMapper;
    @NotNull
    private final NotNullLazyValue settings$delegate;
    @NotNull
    private final KotlinType mockSerializableType;
    @NotNull
    private final NotNullLazyValue cloneableType$delegate;
    @NotNull
    private final CacheWithNotNullValues<FqName, ClassDescriptor> javaAnalogueClassesWithCustomSupertypeCache;
    @NotNull
    private final NotNullLazyValue notConsideredDeprecation$delegate;
    @NotNull
    private final MemoizedFunctionToNotNull<Pair<String, String>, Annotations> deprecationForSomeOfTheListMethods;
    
    public JvmBuiltInsCustomizer(@NotNull final ModuleDescriptor moduleDescriptor, @NotNull final StorageManager storageManager, @NotNull final Function0<JvmBuiltIns.Settings> settingsComputation) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(settingsComputation, "settingsComputation");
        this.moduleDescriptor = moduleDescriptor;
        this.j2kClassMapper = JavaToKotlinClassMapper.INSTANCE;
        this.settings$delegate = storageManager.createLazyValue((Function0<?>)settingsComputation);
        this.mockSerializableType = this.createMockJavaIoSerializableType(storageManager);
        this.cloneableType$delegate = storageManager.createLazyValue((Function0<?>)new JvmBuiltInsCustomizer$$Lambda$0(this, storageManager));
        this.javaAnalogueClassesWithCustomSupertypeCache = storageManager.createCacheWithNotNullValues();
        this.notConsideredDeprecation$delegate = storageManager.createLazyValue((Function0<?>)new JvmBuiltInsCustomizer$$Lambda$1(this));
        this.deprecationForSomeOfTheListMethods = storageManager.createMemoizedFunction((Function1<? super Pair<String, String>, ? extends Annotations>)new JvmBuiltInsCustomizer$$Lambda$2(this));
    }
    
    private final JvmBuiltIns.Settings getSettings() {
        return StorageKt.getValue((NotNullLazyValue<? extends JvmBuiltIns.Settings>)this.settings$delegate, (Object)this, (KProperty<?>)JvmBuiltInsCustomizer.$$delegatedProperties[0]);
    }
    
    private final SimpleType getCloneableType() {
        return StorageKt.getValue((NotNullLazyValue<? extends SimpleType>)this.cloneableType$delegate, (Object)this, (KProperty<?>)JvmBuiltInsCustomizer.$$delegatedProperties[1]);
    }
    
    private final Annotations getNotConsideredDeprecation() {
        return StorageKt.getValue((NotNullLazyValue<? extends Annotations>)this.notConsideredDeprecation$delegate, (Object)this, (KProperty<?>)JvmBuiltInsCustomizer.$$delegatedProperties[2]);
    }
    
    private final KotlinType createMockJavaIoSerializableType(final StorageManager $this$createMockJavaIoSerializableType) {
        final JvmBuiltInsCustomizer$createMockJavaIoSerializableType$mockJavaIoPackageFragment.JvmBuiltInsCustomizer$createMockJavaIoSerializableType$mockJavaIoPackageFragment$1 mockJavaIoPackageFragment = new JvmBuiltInsCustomizer$createMockJavaIoSerializableType$mockJavaIoPackageFragment.JvmBuiltInsCustomizer$createMockJavaIoSerializableType$mockJavaIoPackageFragment$1(this.moduleDescriptor, new FqName("java.io"));
        final List superTypes = CollectionsKt__CollectionsJVMKt.listOf(new LazyWrappedType($this$createMockJavaIoSerializableType, new JvmBuiltInsCustomizer$$Lambda$3(this)));
        final ClassDescriptorImpl mockSerializableClass = new ClassDescriptorImpl((DeclarationDescriptor)mockJavaIoPackageFragment, Name.identifier("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, superTypes, SourceElement.NO_SOURCE, false, $this$createMockJavaIoSerializableType);
        mockSerializableClass.initialize(MemberScope.Empty.INSTANCE, SetsKt__SetsKt.emptySet(), null);
        final SimpleType defaultType = mockSerializableClass.getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
        return defaultType;
    }
    
    @NotNull
    @Override
    public Collection<KotlinType> getSupertypes(@NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        final FqNameUnsafe fqName = DescriptorUtilsKt.getFqNameUnsafe(classDescriptor);
        return JvmBuiltInsSignatures.INSTANCE.isArrayOrPrimitiveArray(fqName) ? CollectionsKt__CollectionsKt.listOf(new KotlinType[] { this.getCloneableType(), this.mockSerializableType }) : (JvmBuiltInsSignatures.INSTANCE.isSerializableInJava(fqName) ? CollectionsKt__CollectionsJVMKt.listOf(this.mockSerializableType) : ((Collection)CollectionsKt__CollectionsKt.emptyList()));
    }
    
    @NotNull
    @Override
    public Collection<SimpleFunctionDescriptor> getFunctions(@NotNull final Name name, @NotNull final ClassDescriptor classDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "name"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* classDescriptor */
        //     8: ldc_w           "classDescriptor"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_1         /* name */
        //    15: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope$Companion;
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope$Companion.getCLONE_NAME:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    24: ifeq            213
        //    27: aload_2         /* classDescriptor */
        //    28: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //    31: ifeq            213
        //    34: aload_2         /* classDescriptor */
        //    35: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isArrayOrPrimitiveArray:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
        //    38: ifeq            213
        //    41: aload_2         /* classDescriptor */
        //    42: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //    45: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //    48: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFunctionList:()Ljava/util/List;
        //    51: dup            
        //    52: ldc_w           "getFunctionList(...)"
        //    55: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    58: checkcast       Ljava/lang/Iterable;
        //    61: astore_3        /* $this$any$iv */
        //    62: iconst_0       
        //    63: istore          $i$f$any
        //    65: aload_3         /* $this$any$iv */
        //    66: instanceof      Ljava/util/Collection;
        //    69: ifeq            88
        //    72: aload_3         /* $this$any$iv */
        //    73: checkcast       Ljava/util/Collection;
        //    76: invokeinterface java/util/Collection.isEmpty:()Z
        //    81: ifeq            88
        //    84: iconst_0       
        //    85: goto            160
        //    88: aload_3         /* $this$any$iv */
        //    89: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    94: astore          5
        //    96: aload           5
        //    98: invokeinterface java/util/Iterator.hasNext:()Z
        //   103: ifeq            159
        //   106: aload           5
        //   108: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   113: astore          element$iv
        //   115: aload           element$iv
        //   117: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //   120: astore          functionProto
        //   122: iconst_0       
        //   123: istore          $i$a$-any-JvmBuiltInsCustomizer$getFunctions$1
        //   125: aload_2         /* classDescriptor */
        //   126: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //   129: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor.getC:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext;
        //   132: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationContext.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   135: aload           functionProto
        //   137: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
        //   140: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   143: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope$Companion;
        //   146: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/CloneableClassScope$Companion.getCLONE_NAME:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   149: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   152: ifeq            96
        //   155: iconst_1       
        //   156: goto            160
        //   159: iconst_0       
        //   160: ifeq            170
        //   163: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   166: checkcast       Ljava/util/Collection;
        //   169: areturn        
        //   170: aload_0         /* this */
        //   171: aload_2         /* classDescriptor */
        //   172: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;
        //   175: aload_0         /* this */
        //   176: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getCloneableType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   179: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   182: aload_1         /* name */
        //   183: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.FROM_BUILTINS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //   186: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //   189: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope.getContributedFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //   194: checkcast       Ljava/lang/Iterable;
        //   197: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.single:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //   200: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   203: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.createCloneForArray:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   206: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   209: checkcast       Ljava/util/Collection;
        //   212: areturn        
        //   213: aload_0         /* this */
        //   214: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getSettings:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings;
        //   217: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings.isAdditionalBuiltInsFeatureSupported:()Z
        //   220: ifne            230
        //   223: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   226: checkcast       Ljava/util/Collection;
        //   229: areturn        
        //   230: aload_0         /* this */
        //   231: aload_2         /* classDescriptor */
        //   232: aload_1         /* name */
        //   233: astore          24
        //   235: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer$$Lambda$4;
        //   238: dup            
        //   239: aload           24
        //   241: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer$$Lambda$4.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)V
        //   244: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getAdditionalFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/util/Collection;
        //   247: checkcast       Ljava/lang/Iterable;
        //   250: astore_3       
        //   251: nop            
        //   252: iconst_0       
        //   253: istore          $i$f$mapNotNull
        //   255: aload_3         /* $this$mapNotNull$iv */
        //   256: astore          5
        //   258: new             Ljava/util/ArrayList;
        //   261: dup            
        //   262: invokespecial   java/util/ArrayList.<init>:()V
        //   265: checkcast       Ljava/util/Collection;
        //   268: astore          destination$iv$iv
        //   270: iconst_0       
        //   271: istore          $i$f$mapNotNullTo
        //   273: aload           $this$mapNotNullTo$iv$iv
        //   275: astore          $this$forEach$iv$iv$iv
        //   277: iconst_0       
        //   278: istore          $i$f$forEach
        //   280: aload           $this$forEach$iv$iv$iv
        //   282: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   287: astore          10
        //   289: aload           10
        //   291: invokeinterface java/util/Iterator.hasNext:()Z
        //   296: ifeq            716
        //   299: aload           10
        //   301: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   306: astore          element$iv$iv$iv
        //   308: aload           element$iv$iv$iv
        //   310: astore          element$iv$iv
        //   312: iconst_0       
        //   313: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //   315: aload           element$iv$iv
        //   317: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   320: astore          additionalMember
        //   322: iconst_0       
        //   323: istore          $i$a$-mapNotNull-JvmBuiltInsCustomizer$getFunctions$3
        //   325: aload           additionalMember
        //   327: aload           additionalMember
        //   329: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   334: dup            
        //   335: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
        //   338: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   341: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   344: aload_2         /* classDescriptor */
        //   345: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/MappingUtilKt.createMappedTypeParametersSubstitution:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
        //   348: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.buildSubstitutor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   351: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.substitute:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   356: astore          16
        //   358: aload           16
        //   360: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor"
        //   363: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   366: aload           16
        //   368: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   371: astore          substitutedWithKotlinTypeParameters
        //   373: aload           substitutedWithKotlinTypeParameters
        //   375: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.newCopyBuilder:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   380: astore          16
        //   382: aload           16
        //   384: astore          $this$getFunctions_u24lambda_u247_u24lambda_u246
        //   386: iconst_0       
        //   387: istore          $i$a$-apply-JvmBuiltInsCustomizer$getFunctions$3$1
        //   389: aload           $this$getFunctions_u24lambda_u247_u24lambda_u246
        //   391: aload_2         /* classDescriptor */
        //   392: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   395: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setOwner:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   400: pop            
        //   401: aload           $this$getFunctions_u24lambda_u247_u24lambda_u246
        //   403: aload_2         /* classDescriptor */
        //   404: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getThisAsReceiverParameter:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;
        //   409: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setDispatchReceiverParameter:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   414: pop            
        //   415: aload           $this$getFunctions_u24lambda_u247_u24lambda_u246
        //   417: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setPreserveSourceElement:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   422: pop            
        //   423: aload_0         /* this */
        //   424: aload           additionalMember
        //   426: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   429: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getJdkMethodStatus:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer$JDKMemberStatus;
        //   432: astore          memberStatus
        //   434: aload           memberStatus
        //   436: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer$WhenMappings.$EnumSwitchMapping$0:[I
        //   439: swap           
        //   440: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer$JDKMemberStatus.ordinal:()I
        //   443: iaload         
        //   444: tableswitch {
        //                2: 480
        //                3: 501
        //                4: 641
        //                5: 655
        //                6: 659
        //          default: 665
        //        }
        //   480: aload_2         /* classDescriptor */
        //   481: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModalityUtilsKt.isFinalClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
        //   484: ifeq            491
        //   487: aconst_null    
        //   488: goto            689
        //   491: aload           $this$getFunctions_u24lambda_u247_u24lambda_u246
        //   493: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setHiddenForResolutionEverywhereBesideSupercalls:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   498: goto            673
        //   501: aload           $this$getFunctions_u24lambda_u247_u24lambda_u246
        //   503: aload           additionalMember
        //   505: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   510: astore          21
        //   512: aload           21
        //   514: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizerKt.access$getGET_FIRST_LIST_NAME$p:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   517: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   520: ifeq            554
        //   523: aload_0         /* this */
        //   524: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.deprecationForSomeOfTheListMethods:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
        //   527: aload           additionalMember
        //   529: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   534: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   537: ldc_w           "first"
        //   540: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   543: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   548: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   551: goto            633
        //   554: aload           21
        //   556: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizerKt.access$getGET_LAST_LIST_NAME$p:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   559: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   562: ifeq            596
        //   565: aload_0         /* this */
        //   566: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.deprecationForSomeOfTheListMethods:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull;
        //   569: aload           additionalMember
        //   571: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   576: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   579: ldc_w           "last"
        //   582: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   585: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/MemoizedFunctionToNotNull.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   590: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   593: goto            633
        //   596: new             Ljava/lang/IllegalStateException;
        //   599: dup            
        //   600: new             Ljava/lang/StringBuilder;
        //   603: dup            
        //   604: invokespecial   java/lang/StringBuilder.<init>:()V
        //   607: ldc_w           "Unexpected name: "
        //   610: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   613: aload           additionalMember
        //   615: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   620: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   623: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   626: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   629: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   632: athrow         
        //   633: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setAdditionalAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   638: goto            673
        //   641: aload           $this$getFunctions_u24lambda_u247_u24lambda_u246
        //   643: aload_0         /* this */
        //   644: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getNotConsideredDeprecation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   647: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setAdditionalAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   652: goto            673
        //   655: aconst_null    
        //   656: goto            689
        //   659: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   662: goto            673
        //   665: new             Lxyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException;
        //   668: dup            
        //   669: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException.<init>:()V
        //   672: athrow         
        //   673: pop            
        //   674: nop            
        //   675: aload           16
        //   677: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.build:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   682: dup            
        //   683: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   686: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   689: dup            
        //   690: ifnull          711
        //   693: astore          it$iv$iv
        //   695: iconst_0       
        //   696: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   698: aload           destination$iv$iv
        //   700: aload           it$iv$iv
        //   702: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   707: pop            
        //   708: goto            712
        //   711: pop            
        //   712: nop            
        //   713: goto            289
        //   716: nop            
        //   717: aload           destination$iv$iv
        //   719: checkcast       Ljava/util/List;
        //   722: nop            
        //   723: checkcast       Ljava/util/Collection;
        //   726: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 17 FC 00 58 07 01 69 FF 00 07 00 06 07 00 02 07 00 E9 07 01 73 00 00 07 01 75 00 00 F8 00 3E 40 01 09 2A 10 FF 00 3A 00 0B 07 00 02 00 07 01 73 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 FF 00 BE 00 13 07 00 02 00 07 01 73 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 00 00 00 07 00 34 00 07 00 34 00 00 0A FF 00 09 00 13 07 00 02 00 07 01 73 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 00 07 01 A5 00 07 00 34 00 07 00 34 00 00 FF 00 34 00 16 07 00 02 00 07 01 73 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 00 07 01 A5 00 07 00 34 00 00 00 00 07 00 E9 00 01 07 00 34 FF 00 29 00 0F 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 01 A5 00 01 07 00 34 FF 00 24 00 11 07 00 02 00 07 01 73 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 00 00 00 07 00 34 00 02 07 00 34 07 00 3B FD 00 07 00 07 00 34 FF 00 0D 00 0B 07 00 02 00 07 01 73 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 FF 00 03 00 11 07 00 02 00 07 01 73 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 00 00 00 07 00 34 00 00 FF 00 05 00 00 00 00 FF 00 07 00 11 07 00 02 00 07 01 73 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 00 00 00 07 00 34 00 01 07 00 04 FF 00 0F 00 0B 07 00 02 00 07 01 73 00 00 00 07 00 FB 00 00 00 07 01 75 00 01 07 01 A5 55 07 01 A5 00 FF 00 03 00 07 00 00 00 00 00 00 07 00 FB 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionsNames(@NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (!this.getSettings().isAdditionalBuiltInsFeatureSupported()) {
            return SetsKt__SetsKt.emptySet();
        }
        final LazyJavaClassDescriptor javaAnalogue = this.getJavaAnalogue(classDescriptor);
        if (javaAnalogue != null) {
            final LazyJavaClassMemberScope unsubstitutedMemberScope = javaAnalogue.getUnsubstitutedMemberScope();
            final Object o;
            if (unsubstitutedMemberScope != null && (o = unsubstitutedMemberScope.getFunctionNames()) != null) {
                return (Set<Name>)o;
            }
        }
        Object o = SetsKt__SetsKt.emptySet();
        return (Set<Name>)o;
    }
    
    private final Collection<SimpleFunctionDescriptor> getAdditionalFunctions(final ClassDescriptor classDescriptor, final Function1<? super MemberScope, ? extends Collection<? extends SimpleFunctionDescriptor>> functionsByScope) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_1         /* classDescriptor */
        //     2: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getJavaAnalogue:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //     5: dup            
        //     6: ifnonnull       17
        //     9: pop            
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    13: checkcast       Ljava/util/Collection;
        //    16: areturn        
        //    17: astore_3        /* javaAnalogueDescriptor */
        //    18: aload_0         /* this */
        //    19: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.j2kClassMapper:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMapper;
        //    22: aload_3         /* javaAnalogueDescriptor */
        //    23: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    29: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns$Companion;
        //    32: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns$Companion.getInstance:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    35: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMapper.mapPlatformClass:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;)Ljava/util/Collection;
        //    38: astore          kotlinClassDescriptors
        //    40: aload           kotlinClassDescriptors
        //    42: checkcast       Ljava/lang/Iterable;
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.lastOrNull:(Ljava/lang/Iterable;)Ljava/lang/Object;
        //    48: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    51: dup            
        //    52: ifnonnull       63
        //    55: pop            
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    59: checkcast       Ljava/util/Collection;
        //    62: areturn        
        //    63: astore          kotlinMutableClassIfContainer
        //    65: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet$Companion;
        //    68: aload           kotlinClassDescriptors
        //    70: checkcast       Ljava/lang/Iterable;
        //    73: astore          7
        //    75: astore          25
        //    77: iconst_0       
        //    78: istore          $i$f$map
        //    80: aload           $this$map$iv
        //    82: astore          9
        //    84: new             Ljava/util/ArrayList;
        //    87: dup            
        //    88: aload           $this$map$iv
        //    90: bipush          10
        //    92: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    95: invokespecial   java/util/ArrayList.<init>:(I)V
        //    98: checkcast       Ljava/util/Collection;
        //   101: astore          destination$iv$iv
        //   103: iconst_0       
        //   104: istore          $i$f$mapTo
        //   106: aload           $this$mapTo$iv$iv
        //   108: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   113: astore          12
        //   115: aload           12
        //   117: invokeinterface java/util/Iterator.hasNext:()Z
        //   122: ifeq            168
        //   125: aload           12
        //   127: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   132: astore          item$iv$iv
        //   134: aload           destination$iv$iv
        //   136: aload           item$iv$iv
        //   138: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   141: astore          14
        //   143: astore          26
        //   145: iconst_0       
        //   146: istore          $i$a$-map-JvmBuiltInsCustomizer$getAdditionalFunctions$kotlinVersions$1
        //   148: aload           it
        //   150: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   153: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   156: aload           26
        //   158: swap           
        //   159: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   164: pop            
        //   165: goto            115
        //   168: aload           destination$iv$iv
        //   170: checkcast       Ljava/util/List;
        //   173: nop            
        //   174: aload           25
        //   176: swap           
        //   177: checkcast       Ljava/util/Collection;
        //   180: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet$Companion.create:(Ljava/util/Collection;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet;
        //   183: astore          kotlinVersions
        //   185: aload_0         /* this */
        //   186: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.j2kClassMapper:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMapper;
        //   189: aload_1         /* classDescriptor */
        //   190: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMapper.isMutable:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
        //   193: istore          isMutable
        //   195: aload_0         /* this */
        //   196: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.javaAnalogueClassesWithCustomSupertypeCache:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/CacheWithNotNullValues;
        //   199: aload_3         /* javaAnalogueDescriptor */
        //   200: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   203: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   206: aload_3         /* javaAnalogueDescriptor */
        //   207: aload           kotlinMutableClassIfContainer
        //   209: astore          27
        //   211: astore          28
        //   213: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer$$Lambda$5;
        //   216: dup            
        //   217: aload           28
        //   219: aload           27
        //   221: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer$$Lambda$5.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)V
        //   224: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/CacheWithNotNullValues.computeIfAbsent:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)Ljava/lang/Object;
        //   229: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   232: astore          fakeJavaClassDescriptor
        //   234: aload           fakeJavaClassDescriptor
        //   236: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getUnsubstitutedMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;
        //   241: dup            
        //   242: ldc_w           "getUnsubstitutedMemberScope(...)"
        //   245: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   248: astore          scope
        //   250: aload_2         /* functionsByScope */
        //   251: aload           scope
        //   253: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   258: checkcast       Ljava/lang/Iterable;
        //   261: astore          10
        //   263: nop            
        //   264: iconst_0       
        //   265: istore          $i$f$filter
        //   267: aload           $this$filter$iv
        //   269: astore          12
        //   271: new             Ljava/util/ArrayList;
        //   274: dup            
        //   275: invokespecial   java/util/ArrayList.<init>:()V
        //   278: checkcast       Ljava/util/Collection;
        //   281: astore          destination$iv$iv
        //   283: iconst_0       
        //   284: istore          $i$f$filterTo
        //   286: aload           $this$filterTo$iv$iv
        //   288: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   293: astore          15
        //   295: aload           15
        //   297: invokeinterface java/util/Iterator.hasNext:()Z
        //   302: ifeq            527
        //   305: aload           15
        //   307: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   312: astore          element$iv$iv
        //   314: aload           element$iv$iv
        //   316: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   319: astore          analogueMember
        //   321: iconst_0       
        //   322: istore          $i$a$-filter-JvmBuiltInsCustomizer$getAdditionalFunctions$1
        //   324: aload           analogueMember
        //   326: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //   331: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind.DECLARATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor$Kind;
        //   334: if_acmpeq       341
        //   337: iconst_0       
        //   338: goto            511
        //   341: aload           analogueMember
        //   343: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getVisibility:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   348: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility.isPublicAPI:()Z
        //   351: ifne            358
        //   354: iconst_0       
        //   355: goto            511
        //   358: aload           analogueMember
        //   360: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   363: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isDeprecated:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   366: ifeq            373
        //   369: iconst_0       
        //   370: goto            511
        //   373: aload           analogueMember
        //   375: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getOverriddenDescriptors:()Ljava/util/Collection;
        //   380: dup            
        //   381: ldc_w           "getOverriddenDescriptors(...)"
        //   384: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   387: checkcast       Ljava/lang/Iterable;
        //   390: astore          $this$any$iv
        //   392: iconst_0       
        //   393: istore          $i$f$any
        //   395: aload           $this$any$iv
        //   397: instanceof      Ljava/util/Collection;
        //   400: ifeq            420
        //   403: aload           $this$any$iv
        //   405: checkcast       Ljava/util/Collection;
        //   408: invokeinterface java/util/Collection.isEmpty:()Z
        //   413: ifeq            420
        //   416: iconst_0       
        //   417: goto            488
        //   420: aload           $this$any$iv
        //   422: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   427: astore          21
        //   429: aload           21
        //   431: invokeinterface java/util/Iterator.hasNext:()Z
        //   436: ifeq            487
        //   439: aload           21
        //   441: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   446: astore          element$iv
        //   448: aload           element$iv
        //   450: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   453: astore          it
        //   455: iconst_0       
        //   456: istore          $i$a$-any-JvmBuiltInsCustomizer$getAdditionalFunctions$1$1
        //   458: aload           kotlinVersions
        //   460: aload           it
        //   462: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor.getContainingDeclaration:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   467: dup            
        //   468: ldc_w           "getContainingDeclaration(...)"
        //   471: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   474: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   477: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/SmartSet.contains:(Ljava/lang/Object;)Z
        //   480: ifeq            429
        //   483: iconst_1       
        //   484: goto            488
        //   487: iconst_0       
        //   488: ifeq            495
        //   491: iconst_0       
        //   492: goto            511
        //   495: aload_0         /* this */
        //   496: aload           analogueMember
        //   498: iload           isMutable
        //   500: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.isMutabilityViolation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;Z)Z
        //   503: ifne            510
        //   506: iconst_1       
        //   507: goto            511
        //   510: iconst_0       
        //   511: ifeq            295
        //   514: aload           destination$iv$iv
        //   516: aload           element$iv$iv
        //   518: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   523: pop            
        //   524: goto            295
        //   527: aload           destination$iv$iv
        //   529: checkcast       Ljava/util/List;
        //   532: nop            
        //   533: checkcast       Ljava/util/Collection;
        //   536: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;+Ljava/util/Collection<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;>;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;>;
        //    StackMapTable: 00 10 51 07 02 70 FF 00 2D 00 05 07 00 02 07 01 73 07 02 90 07 02 70 07 00 FB 00 01 07 01 73 FF 00 33 00 1A 07 00 02 07 01 73 07 02 90 07 02 70 00 07 01 73 00 00 00 00 07 00 FB 00 07 01 75 00 00 00 00 00 00 00 00 00 00 00 00 07 00 5A 00 00 FF 00 34 00 1A 07 00 02 07 01 73 07 02 90 07 02 70 00 07 01 73 00 00 00 00 07 00 FB 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 5A 00 00 FF 00 7E 00 10 07 00 02 00 00 00 00 00 07 00 5C 01 00 00 00 00 00 07 00 FB 00 07 01 75 00 00 FD 00 2D 07 00 04 07 01 A5 10 0E FD 00 2E 00 07 01 69 FF 00 08 00 16 07 00 02 00 00 00 00 00 07 00 5C 01 00 00 00 00 00 07 00 FB 00 07 01 75 07 00 04 07 01 A5 00 00 00 07 01 75 00 00 FF 00 39 00 12 07 00 02 00 00 00 00 00 07 00 5C 01 00 00 00 00 00 07 00 FB 00 07 01 75 07 00 04 07 01 A5 00 00 40 01 06 FA 00 0E 40 01 FF 00 0F 00 0E 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 FB 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final SimpleFunctionDescriptor createCloneForArray(final DeserializedClassDescriptor arrayClassDescriptor, final SimpleFunctionDescriptor cloneFromCloneable) {
        final FunctionDescriptor.CopyBuilder $this$createCloneForArray_u24lambda_u2412;
        final FunctionDescriptor.CopyBuilder copyBuilder = $this$createCloneForArray_u24lambda_u2412 = cloneFromCloneable.newCopyBuilder();
        final int n = 0;
        $this$createCloneForArray_u24lambda_u2412.setOwner(arrayClassDescriptor);
        $this$createCloneForArray_u24lambda_u2412.setVisibility(DescriptorVisibilities.PUBLIC);
        $this$createCloneForArray_u24lambda_u2412.setReturnType(arrayClassDescriptor.getDefaultType());
        $this$createCloneForArray_u24lambda_u2412.setDispatchReceiverParameter(arrayClassDescriptor.getThisAsReceiverParameter());
        final FunctionDescriptor build = copyBuilder.build();
        Intrinsics.checkNotNull(build);
        return (SimpleFunctionDescriptor)build;
    }
    
    private final boolean isMutabilityViolation(final SimpleFunctionDescriptor $this$isMutabilityViolation, final boolean isMutable) {
        final DeclarationDescriptor containingDeclaration = $this$isMutabilityViolation.getContainingDeclaration();
        Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        final ClassDescriptor owner = (ClassDescriptor)containingDeclaration;
        final String jvmDescriptor = MethodSignatureMappingKt.computeJvmDescriptor$default($this$isMutabilityViolation, false, false, 3, null);
        if (JvmBuiltInsSignatures.INSTANCE.getMUTABLE_METHOD_SIGNATURES().contains(MethodSignatureBuildingUtilsKt.signature(SignatureBuildingComponents.INSTANCE, owner, jvmDescriptor)) ^ isMutable) {
            return true;
        }
        final Boolean ifAny = DFS.ifAny((Collection<Object>)CollectionsKt__CollectionsJVMKt.listOf($this$isMutabilityViolation), JvmBuiltInsCustomizer$$Lambda$6.INSTANCE, new JvmBuiltInsCustomizer$$Lambda$7(this));
        Intrinsics.checkNotNullExpressionValue(ifAny, "ifAny(...)");
        return ifAny;
    }
    
    private final JDKMemberStatus getJdkMethodStatus(final FunctionDescriptor $this$getJdkMethodStatus) {
        final DeclarationDescriptor containingDeclaration = $this$getJdkMethodStatus.getContainingDeclaration();
        Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        final ClassDescriptor owner = (ClassDescriptor)containingDeclaration;
        final String jvmDescriptor = MethodSignatureMappingKt.computeJvmDescriptor$default($this$getJdkMethodStatus, false, false, 3, null);
        final Ref.ObjectRef result = new Ref.ObjectRef();
        final JDKMemberStatus dfs = DFS.dfs((Collection<Object>)CollectionsKt__CollectionsJVMKt.listOf(owner), new JvmBuiltInsCustomizer$$Lambda$8(this), (DFS.NodeHandler<Object, JDKMemberStatus>)new JvmBuiltInsCustomizer$getJdkMethodStatus.JvmBuiltInsCustomizer$getJdkMethodStatus$2(jvmDescriptor, result));
        Intrinsics.checkNotNullExpressionValue(dfs, "dfs(...)");
        return dfs;
    }
    
    private final LazyJavaClassDescriptor getJavaAnalogue(final ClassDescriptor $this$getJavaAnalogue) {
        if (KotlinBuiltIns.isAny($this$getJavaAnalogue)) {
            return null;
        }
        if (!KotlinBuiltIns.isUnderKotlinPackage($this$getJavaAnalogue)) {
            return null;
        }
        final FqNameUnsafe fqName = DescriptorUtilsKt.getFqNameUnsafe($this$getJavaAnalogue);
        if (!fqName.isSafe()) {
            return null;
        }
        final ClassId mapKotlinToJava = JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(fqName);
        if (mapKotlinToJava != null) {
            final FqName singleFqName = mapKotlinToJava.asSingleFqName();
            if (singleFqName != null) {
                final FqName javaAnalogueFqName = singleFqName;
                final ClassDescriptor resolveClassByFqName = DescriptorUtilKt.resolveClassByFqName(this.getSettings().getOwnerModuleDescriptor(), javaAnalogueFqName, NoLookupLocation.FROM_BUILTINS);
                return (resolveClassByFqName instanceof LazyJavaClassDescriptor) ? ((LazyJavaClassDescriptor)resolveClassByFqName) : null;
            }
        }
        return null;
    }
    
    @NotNull
    @Override
    public Collection<ClassConstructorDescriptor> getConstructors(@NotNull final ClassDescriptor classDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "classDescriptor"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* classDescriptor */
        //     8: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //    13: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind.CLASS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassKind;
        //    16: if_acmpne       29
        //    19: aload_0         /* this */
        //    20: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getSettings:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings;
        //    23: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings.isAdditionalBuiltInsFeatureSupported:()Z
        //    26: ifne            36
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    32: checkcast       Ljava/util/Collection;
        //    35: areturn        
        //    36: aload_0         /* this */
        //    37: aload_1         /* classDescriptor */
        //    38: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getJavaAnalogue:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //    41: dup            
        //    42: ifnonnull       53
        //    45: pop            
        //    46: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    49: checkcast       Ljava/util/Collection;
        //    52: areturn        
        //    53: astore_2        /* javaAnalogueDescriptor */
        //    54: aload_0         /* this */
        //    55: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.j2kClassMapper:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMapper;
        //    58: aload_2         /* javaAnalogueDescriptor */
        //    59: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //    62: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/descriptorUtil/DescriptorUtilsKt.getFqNameSafe:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    65: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns$Companion;
        //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/FallbackBuiltIns$Companion.getInstance:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //    71: aconst_null    
        //    72: iconst_4       
        //    73: aconst_null    
        //    74: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMapper.mapJavaToKotlin$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMapper;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;Ljava/lang/Integer;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    77: dup            
        //    78: ifnonnull       89
        //    81: pop            
        //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    85: checkcast       Ljava/util/Collection;
        //    88: areturn        
        //    89: astore_3        /* defaultKotlinVersion */
        //    90: aload_3         /* defaultKotlinVersion */
        //    91: aload_2         /* javaAnalogueDescriptor */
        //    92: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //    95: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/MappingUtilKt.createMappedTypeParametersSubstitution:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
        //    98: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution.buildSubstitutor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   101: astore          substitutor
        //   103: aload_2         /* javaAnalogueDescriptor */
        //   104: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.getConstructors:()Ljava/util/List;
        //   107: checkcast       Ljava/lang/Iterable;
        //   110: astore          $this$filter$iv
        //   112: iconst_0       
        //   113: istore          $i$f$filter
        //   115: aload           $this$filter$iv
        //   117: astore          7
        //   119: new             Ljava/util/ArrayList;
        //   122: dup            
        //   123: invokespecial   java/util/ArrayList.<init>:()V
        //   126: checkcast       Ljava/util/Collection;
        //   129: astore          destination$iv$iv
        //   131: iconst_0       
        //   132: istore          $i$f$filterTo
        //   134: aload           $this$filterTo$iv$iv
        //   136: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   141: astore          10
        //   143: aload           10
        //   145: invokeinterface java/util/Iterator.hasNext:()Z
        //   150: ifeq            382
        //   153: aload           10
        //   155: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   160: astore          element$iv$iv
        //   162: aload           element$iv$iv
        //   164: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   167: astore          javaConstructor
        //   169: iconst_0       
        //   170: istore          $i$a$-filter-JvmBuiltInsCustomizer$getConstructors$1
        //   172: aload           javaConstructor
        //   174: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.getVisibility:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;
        //   179: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility.isPublicAPI:()Z
        //   182: ifeq            364
        //   185: aload_3         /* defaultKotlinVersion */
        //   186: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getConstructors:()Ljava/util/Collection;
        //   191: dup            
        //   192: ldc_w           "getConstructors(...)"
        //   195: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   198: checkcast       Ljava/lang/Iterable;
        //   201: astore          $this$none$iv
        //   203: iconst_0       
        //   204: istore          $i$f$none
        //   206: aload           $this$none$iv
        //   208: instanceof      Ljava/util/Collection;
        //   211: ifeq            231
        //   214: aload           $this$none$iv
        //   216: checkcast       Ljava/util/Collection;
        //   219: invokeinterface java/util/Collection.isEmpty:()Z
        //   224: ifeq            231
        //   227: iconst_1       
        //   228: goto            297
        //   231: aload           $this$none$iv
        //   233: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   238: astore          16
        //   240: aload           16
        //   242: invokeinterface java/util/Iterator.hasNext:()Z
        //   247: ifeq            296
        //   250: aload           16
        //   252: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   257: astore          element$iv
        //   259: aload           element$iv
        //   261: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   264: astore          it
        //   266: iconst_0       
        //   267: istore          $i$a$-none-JvmBuiltInsCustomizer$getConstructors$1$1
        //   269: aload           it
        //   271: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   274: aload           it
        //   276: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   279: aload           substitutor
        //   281: aload           javaConstructor
        //   283: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   286: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getConstructors$isEffectivelyTheSameAs:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;)Z
        //   289: ifeq            240
        //   292: iconst_0       
        //   293: goto            297
        //   296: iconst_1       
        //   297: ifeq            364
        //   300: aload_0         /* this */
        //   301: aload           javaConstructor
        //   303: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;
        //   306: aload_1         /* classDescriptor */
        //   307: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.isTrivialCopyConstructorFor:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Z
        //   310: ifne            364
        //   313: aload           javaConstructor
        //   315: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   318: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.isDeprecated:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Z
        //   321: ifne            364
        //   324: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSignatures.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSignatures;
        //   327: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSignatures.getHIDDEN_CONSTRUCTOR_SIGNATURES:()Ljava/util/Set;
        //   330: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //   333: aload_2         /* javaAnalogueDescriptor */
        //   334: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   337: aload           javaConstructor
        //   339: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   342: iconst_0       
        //   343: iconst_0       
        //   344: iconst_3       
        //   345: aconst_null    
        //   346: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //   349: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureBuildingUtilsKt.signature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/lang/String;)Ljava/lang/String;
        //   352: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //   357: ifne            364
        //   360: iconst_1       
        //   361: goto            365
        //   364: iconst_0       
        //   365: nop            
        //   366: ifeq            143
        //   369: aload           destination$iv$iv
        //   371: aload           element$iv$iv
        //   373: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   378: pop            
        //   379: goto            143
        //   382: aload           destination$iv$iv
        //   384: checkcast       Ljava/util/List;
        //   387: nop            
        //   388: checkcast       Ljava/lang/Iterable;
        //   391: astore          5
        //   393: nop            
        //   394: iconst_0       
        //   395: istore          $i$f$map
        //   397: aload           $this$map$iv
        //   399: astore          7
        //   401: new             Ljava/util/ArrayList;
        //   404: dup            
        //   405: aload           $this$map$iv
        //   407: bipush          10
        //   409: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   412: invokespecial   java/util/ArrayList.<init>:(I)V
        //   415: checkcast       Ljava/util/Collection;
        //   418: astore          destination$iv$iv
        //   420: iconst_0       
        //   421: istore          $i$f$mapTo
        //   423: aload           $this$mapTo$iv$iv
        //   425: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   430: astore          10
        //   432: aload           10
        //   434: invokeinterface java/util/Iterator.hasNext:()Z
        //   439: ifeq            615
        //   442: aload           10
        //   444: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   449: astore          item$iv$iv
        //   451: aload           destination$iv$iv
        //   453: aload           item$iv$iv
        //   455: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   458: astore          12
        //   460: astore          20
        //   462: iconst_0       
        //   463: istore          $i$a$-map-JvmBuiltInsCustomizer$getConstructors$2
        //   465: aload           javaConstructor
        //   467: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor.newCopyBuilder:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   472: astore          14
        //   474: aload           14
        //   476: astore          $this$getConstructors_u24lambda_u2420_u24lambda_u2419
        //   478: iconst_0       
        //   479: istore          $i$a$-apply-JvmBuiltInsCustomizer$getConstructors$2$1
        //   481: aload           $this$getConstructors_u24lambda_u2420_u24lambda_u2419
        //   483: aload_1         /* classDescriptor */
        //   484: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;
        //   487: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setOwner:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   492: pop            
        //   493: aload           $this$getConstructors_u24lambda_u2420_u24lambda_u2419
        //   495: aload_1         /* classDescriptor */
        //   496: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getDefaultType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   501: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   504: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setReturnType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   509: pop            
        //   510: aload           $this$getConstructors_u24lambda_u2420_u24lambda_u2419
        //   512: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setPreserveSourceElement:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   517: pop            
        //   518: aload           $this$getConstructors_u24lambda_u2420_u24lambda_u2419
        //   520: aload           substitutor
        //   522: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.getSubstitution:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
        //   525: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setSubstitution:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   530: pop            
        //   531: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSignatures.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSignatures;
        //   534: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsSignatures.getVISIBLE_CONSTRUCTOR_SIGNATURES:()Ljava/util/Set;
        //   537: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;
        //   540: aload_2         /* javaAnalogueDescriptor */
        //   541: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   544: aload           javaConstructor
        //   546: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   549: iconst_0       
        //   550: iconst_0       
        //   551: iconst_3       
        //   552: aconst_null    
        //   553: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //   556: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureBuildingUtilsKt.signature:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/SignatureBuildingComponents;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;Ljava/lang/String;)Ljava/lang/String;
        //   559: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //   564: ifne            579
        //   567: aload           $this$getConstructors_u24lambda_u2420_u24lambda_u2419
        //   569: aload_0         /* this */
        //   570: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getNotConsideredDeprecation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //   573: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.setAdditionalAnnotations:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder;
        //   578: pop            
        //   579: nop            
        //   580: aload           14
        //   582: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor$CopyBuilder.build:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   587: astore          17
        //   589: aload           17
        //   591: ldc_w           "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor"
        //   594: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   597: aload           17
        //   599: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;
        //   602: nop            
        //   603: aload           20
        //   605: swap           
        //   606: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   611: pop            
        //   612: goto            432
        //   615: aload           destination$iv$iv
        //   617: checkcast       Ljava/util/List;
        //   620: nop            
        //   621: checkcast       Ljava/util/Collection;
        //   624: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassConstructorDescriptor;>;
        //    StackMapTable: 00 0F F9 00 1D FD 00 06 07 00 02 07 01 73 50 07 02 70 FF 00 23 00 03 07 00 02 07 01 73 07 02 70 00 01 07 01 73 FF 00 35 00 0B 07 00 02 07 01 73 07 02 70 07 01 73 07 03 77 00 00 00 07 00 FB 00 07 01 75 00 00 FF 00 57 00 0F 07 00 02 07 01 73 07 02 70 07 01 73 07 03 77 00 00 00 07 00 FB 00 07 01 75 07 00 04 07 03 79 00 07 01 69 00 00 FF 00 08 00 11 07 00 02 07 01 73 07 02 70 07 01 73 07 03 77 00 00 00 07 00 FB 00 07 01 75 07 00 04 07 03 79 00 00 00 07 01 75 00 00 FF 00 37 00 0D 07 00 02 07 01 73 07 02 70 07 01 73 07 03 77 00 00 00 07 00 FB 00 07 01 75 07 00 04 07 03 79 00 00 40 01 FA 00 42 40 01 FF 00 10 00 09 07 00 02 07 01 73 07 02 70 00 07 03 77 00 00 00 07 00 FB 00 00 FD 00 31 00 07 01 75 FF 00 92 00 15 07 00 02 07 01 73 07 02 70 00 07 03 77 00 00 00 07 00 FB 00 07 01 75 00 00 00 07 00 34 00 00 00 00 00 07 00 FB 00 00 FF 00 23 00 09 00 00 00 00 00 00 00 00 07 00 FB 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isFunctionAvailable(@NotNull final ClassDescriptor classDescriptor, @NotNull final SimpleFunctionDescriptor functionDescriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "classDescriptor"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* functionDescriptor */
        //     8: ldc_w           "functionDescriptor"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* this */
        //    15: aload_1         /* classDescriptor */
        //    16: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getJavaAnalogue:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //    19: dup            
        //    20: ifnonnull       26
        //    23: pop            
        //    24: iconst_1       
        //    25: ireturn        
        //    26: astore_3        /* javaAnalogueClassDescriptor */
        //    27: aload_2         /* functionDescriptor */
        //    28: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getAnnotations:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations;
        //    33: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/deserialization/PlatformDependentDeclarationFilterKt.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    36: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.hasAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Z
        //    41: ifne            46
        //    44: iconst_1       
        //    45: ireturn        
        //    46: aload_0         /* this */
        //    47: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getSettings:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings;
        //    50: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltIns$Settings.isAdditionalBuiltInsFeatureSupported:()Z
        //    53: ifne            58
        //    56: iconst_0       
        //    57: ireturn        
        //    58: aload_2         /* functionDescriptor */
        //    59: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //    62: iconst_0       
        //    63: iconst_0       
        //    64: iconst_3       
        //    65: aconst_null    
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //    69: astore          jvmDescriptor
        //    71: aload_3         /* javaAnalogueClassDescriptor */
        //    72: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor.getUnsubstitutedMemberScope:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope;
        //    75: aload_2         /* functionDescriptor */
        //    76: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    81: dup            
        //    82: ldc_w           "getName(...)"
        //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    88: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation.FROM_BUILTINS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/NoLookupLocation;
        //    91: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;
        //    94: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassMemberScope.getContributedFunctions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/incremental/components/LookupLocation;)Ljava/util/Collection;
        //    97: checkcast       Ljava/lang/Iterable;
        //   100: astore          5
        //   102: nop            
        //   103: iconst_0       
        //   104: istore          $i$f$any
        //   106: aload           $this$any$iv
        //   108: instanceof      Ljava/util/Collection;
        //   111: ifeq            131
        //   114: aload           $this$any$iv
        //   116: checkcast       Ljava/util/Collection;
        //   119: invokeinterface java/util/Collection.isEmpty:()Z
        //   124: ifeq            131
        //   127: iconst_0       
        //   128: goto            194
        //   131: aload           $this$any$iv
        //   133: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   138: astore          7
        //   140: aload           7
        //   142: invokeinterface java/util/Iterator.hasNext:()Z
        //   147: ifeq            193
        //   150: aload           7
        //   152: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   157: astore          element$iv
        //   159: aload           element$iv
        //   161: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SimpleFunctionDescriptor;
        //   164: astore          it
        //   166: iconst_0       
        //   167: istore          $i$a$-any-JvmBuiltInsCustomizer$isFunctionAvailable$1
        //   169: aload           it
        //   171: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;
        //   174: iconst_0       
        //   175: iconst_0       
        //   176: iconst_3       
        //   177: aconst_null    
        //   178: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/kotlin/MethodSignatureMappingKt.computeJvmDescriptor$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;ZZILjava/lang/Object;)Ljava/lang/String;
        //   181: aload           jvmDescriptor
        //   183: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   186: ifeq            140
        //   189: iconst_1       
        //   190: goto            194
        //   193: iconst_0       
        //   194: ireturn        
        //    StackMapTable: 00 07 FF 00 1A 00 03 07 00 02 00 07 01 A5 00 01 07 02 70 FC 00 13 07 02 70 FF 00 0B 00 04 00 00 07 01 A5 07 02 70 00 00 FF 00 48 00 06 00 00 00 00 07 03 BB 07 01 69 00 00 FF 00 08 00 08 00 00 00 00 07 03 BB 00 00 07 01 75 00 00 FF 00 34 00 00 00 00 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final boolean isTrivialCopyConstructorFor(final ConstructorDescriptor $this$isTrivialCopyConstructorFor, final ClassDescriptor classDescriptor) {
        if ($this$isTrivialCopyConstructorFor.getValueParameters().size() == 1) {
            final List<ValueParameterDescriptor> valueParameters = $this$isTrivialCopyConstructorFor.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
            final ClassifierDescriptor declarationDescriptor = CollectionsKt___CollectionsKt.single((List<? extends ValueParameterDescriptor>)valueParameters).getType().getConstructor().getDeclarationDescriptor();
            if (Intrinsics.areEqual((declarationDescriptor != null) ? DescriptorUtilsKt.getFqNameUnsafe(declarationDescriptor) : null, DescriptorUtilsKt.getFqNameUnsafe(classDescriptor))) {
                return true;
            }
        }
        return false;
    }
    
    private static final SimpleType cloneableType_delegate$lambda$0(final JvmBuiltInsCustomizer this$0, final StorageManager $storageManager) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($storageManager, "$storageManager");
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this$0.getSettings().getOwnerModuleDescriptor(), JvmBuiltInClassDescriptorFactory.Companion.getCLONEABLE_CLASS_ID(), new NotFoundClasses($storageManager, this$0.getSettings().getOwnerModuleDescriptor())).getDefaultType();
    }
    
    private static final Annotations notConsideredDeprecation_delegate$lambda$1(final JvmBuiltInsCustomizer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final AnnotationDescriptor annotation = AnnotationUtilKt.createDeprecatedAnnotation$default(this$0.moduleDescriptor.getBuiltIns(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null);
        return Annotations.Companion.create(CollectionsKt__CollectionsJVMKt.listOf(annotation));
    }
    
    private static final Annotations deprecationForSomeOfTheListMethods$lambda$2(final JvmBuiltInsCustomizer this$0, final Pair value) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(value, "<destruct>");
        final String methodName = value.component1();
        final String extensionName = value.component2();
        final AnnotationDescriptor annotation = AnnotationUtilKt.createDeprecatedAnnotation(this$0.moduleDescriptor.getBuiltIns(), '\'' + methodName + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + extensionName + "()' stdlib extension instead", extensionName + "()", "HIDDEN", false);
        return Annotations.Companion.create(CollectionsKt__CollectionsJVMKt.listOf(annotation));
    }
    
    private static final KotlinType createMockJavaIoSerializableType$lambda$3(final JvmBuiltInsCustomizer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final SimpleType anyType = this$0.moduleDescriptor.getBuiltIns().getAnyType();
        Intrinsics.checkNotNullExpressionValue(anyType, "getAnyType(...)");
        return anyType;
    }
    
    private static final Collection getFunctions$lambda$5(final Name $name, final MemberScope it) {
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContributedFunctions($name, NoLookupLocation.FROM_BUILTINS);
    }
    
    private static final ClassDescriptor getAdditionalFunctions$lambda$9(final LazyJavaClassDescriptor $javaAnalogueDescriptor, final ClassDescriptor $kotlinMutableClassIfContainer) {
        Intrinsics.checkNotNullParameter($javaAnalogueDescriptor, "$javaAnalogueDescriptor");
        Intrinsics.checkNotNullParameter($kotlinMutableClassIfContainer, "$kotlinMutableClassIfContainer");
        final JavaResolverCache empty = JavaResolverCache.EMPTY;
        Intrinsics.checkNotNullExpressionValue(empty, "EMPTY");
        return $javaAnalogueDescriptor.copy$descriptors_jvm(empty, $kotlinMutableClassIfContainer);
    }
    
    private static final Iterable isMutabilityViolation$lambda$13(final CallableMemberDescriptor it) {
        return it.getOriginal().getOverriddenDescriptors();
    }
    
    private static final Boolean isMutabilityViolation$lambda$14(final JvmBuiltInsCustomizer this$0, final CallableMemberDescriptor overridden) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (overridden.getKind() == CallableMemberDescriptor.Kind.DECLARATION) {
            final JavaToKotlinClassMapper j2kClassMapper = this$0.j2kClassMapper;
            final DeclarationDescriptor containingDeclaration = overridden.getContainingDeclaration();
            Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (j2kClassMapper.isMutable((ClassDescriptor)containingDeclaration)) {
                return true;
            }
        }
        return false;
    }
    
    private static final Iterable getJdkMethodStatus$lambda$16(final JvmBuiltInsCustomizer this$0, final ClassDescriptor it) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* it */
        //     8: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    13: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    18: dup            
        //    19: ldc_w           "getSupertypes(...)"
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: checkcast       Ljava/lang/Iterable;
        //    28: astore_2        /* $this$mapNotNull$iv */
        //    29: iconst_0       
        //    30: istore_3        /* $i$f$mapNotNull */
        //    31: aload_2         /* $this$mapNotNull$iv */
        //    32: astore          4
        //    34: new             Ljava/util/ArrayList;
        //    37: dup            
        //    38: invokespecial   java/util/ArrayList.<init>:()V
        //    41: checkcast       Ljava/util/Collection;
        //    44: astore          destination$iv$iv
        //    46: iconst_0       
        //    47: istore          $i$f$mapNotNullTo
        //    49: aload           $this$mapNotNullTo$iv$iv
        //    51: astore          $this$forEach$iv$iv$iv
        //    53: iconst_0       
        //    54: istore          $i$f$forEach
        //    56: aload           $this$forEach$iv$iv$iv
        //    58: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    63: astore          9
        //    65: aload           9
        //    67: invokeinterface java/util/Iterator.hasNext:()Z
        //    72: ifeq            201
        //    75: aload           9
        //    77: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    82: astore          element$iv$iv$iv
        //    84: aload           element$iv$iv$iv
        //    86: astore          element$iv$iv
        //    88: iconst_0       
        //    89: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    91: aload           element$iv$iv
        //    93: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    96: astore          supertype
        //    98: iconst_0       
        //    99: istore          $i$a$-mapNotNull-JvmBuiltInsCustomizer$getJdkMethodStatus$1$1
        //   101: aload           supertype
        //   103: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   106: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   111: dup            
        //   112: ifnull          123
        //   115: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor.getOriginal:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   120: goto            125
        //   123: pop            
        //   124: aconst_null    
        //   125: astore          15
        //   127: aload           15
        //   129: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   132: ifeq            143
        //   135: aload           15
        //   137: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   140: goto            144
        //   143: aconst_null    
        //   144: dup            
        //   145: ifnonnull       153
        //   148: pop            
        //   149: aconst_null    
        //   150: goto            174
        //   153: astore          superClassDescriptor
        //   155: aload_0         /* this$0 */
        //   156: aload           superClassDescriptor
        //   158: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JvmBuiltInsCustomizer.getJavaAnalogue:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/LazyJavaClassDescriptor;
        //   161: dup            
        //   162: ifnull          171
        //   165: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;
        //   168: goto            174
        //   171: pop            
        //   172: aload           superClassDescriptor
        //   174: dup            
        //   175: ifnull          196
        //   178: astore          it$iv$iv
        //   180: iconst_0       
        //   181: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   183: aload           destination$iv$iv
        //   185: aload           it$iv$iv
        //   187: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   192: pop            
        //   193: goto            197
        //   196: pop            
        //   197: nop            
        //   198: goto            65
        //   201: nop            
        //   202: aload           destination$iv$iv
        //   204: checkcast       Ljava/util/List;
        //   207: nop            
        //   208: checkcast       Ljava/lang/Iterable;
        //   211: areturn        
        //    StackMapTable: 00 0B FF 00 41 00 0A 07 00 02 00 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 79 07 03 DA 41 07 03 DA 11 40 07 01 73 48 07 01 73 FF 00 11 00 11 07 00 02 00 00 00 00 07 00 FB 00 00 00 07 01 75 00 00 00 00 00 00 07 01 73 00 01 07 02 70 FF 00 02 00 0A 07 00 02 00 00 00 00 07 00 FB 00 00 00 07 01 75 00 01 07 01 73 55 07 01 73 00 FF 00 03 00 06 00 00 00 00 00 07 00 FB 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final boolean getConstructors$isEffectivelyTheSameAs(final ConstructorDescriptor $this$getConstructors_u24isEffectivelyTheSameAs, final TypeSubstitutor substitutor, final ConstructorDescriptor javaConstructor) {
        return OverridingUtil.getBothWaysOverridability($this$getConstructors_u24isEffectivelyTheSameAs, javaConstructor.substitute(substitutor)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltInsCustomizer.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltInsCustomizer.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JvmBuiltInsCustomizer.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;")) };
    }
    
    private enum JDKMemberStatus
    {
        HIDDEN, 
        VISIBLE, 
        DEPRECATED_LIST_METHODS, 
        NOT_CONSIDERED, 
        DROP;
        
        private static final /* synthetic */ JDKMemberStatus[] $VALUES;
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])JDKMemberStatus.$VALUES);
        }
    }
}
