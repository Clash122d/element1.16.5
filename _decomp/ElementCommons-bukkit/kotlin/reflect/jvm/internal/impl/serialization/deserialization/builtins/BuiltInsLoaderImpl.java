// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Set;
import java.io.InputStream;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader;

@SourceDebugExtension({ "SMAP\nBuiltInsLoaderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInsLoaderImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/builtins/BuiltInsLoaderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1557#2:94\n1628#2,3:95\n*S KotlinDebug\n*F\n+ 1 BuiltInsLoaderImpl.kt\norg/jetbrains/kotlin/serialization/deserialization/builtins/BuiltInsLoaderImpl\n*L\n57#1:94\n57#1:95,3\n*E\n" })
public final class BuiltInsLoaderImpl implements BuiltInsLoader
{
    @NotNull
    private final BuiltInsResourceLoader resourceLoader;
    
    public BuiltInsLoaderImpl() {
        this.resourceLoader = new BuiltInsResourceLoader();
    }
    
    @NotNull
    @Override
    public PackageFragmentProvider createPackageFragmentProvider(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor builtInsModule, @NotNull final Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, @NotNull final PlatformDependentDeclarationFilter platformDependentDeclarationFilter, @NotNull final AdditionalClassPartsProvider additionalClassPartsProvider, final boolean isFallback) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtInsModule, "builtInsModule");
        Intrinsics.checkNotNullParameter(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        return this.createBuiltInPackageFragmentProvider(storageManager, builtInsModule, StandardNames.BUILT_INS_PACKAGE_FQ_NAMES, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, isFallback, (Function1<? super String, ? extends InputStream>)new BuiltInsLoaderImpl$createPackageFragmentProvider.BuiltInsLoaderImpl$createPackageFragmentProvider$1((Object)this.resourceLoader));
    }
    
    @NotNull
    public final PackageFragmentProvider createBuiltInPackageFragmentProvider(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor module, @NotNull final Set<FqName> packageFqNames, @NotNull final Iterable<? extends ClassDescriptorFactory> classDescriptorFactories, @NotNull final PlatformDependentDeclarationFilter platformDependentDeclarationFilter, @NotNull final AdditionalClassPartsProvider additionalClassPartsProvider, final boolean isFallback, @NotNull final Function1<? super String, ? extends InputStream> loadResource) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "storageManager"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* module */
        //     7: ldc             "module"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* packageFqNames */
        //    13: ldc             "packageFqNames"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           classDescriptorFactories
        //    20: ldc             "classDescriptorFactories"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload           platformDependentDeclarationFilter
        //    27: ldc             "platformDependentDeclarationFilter"
        //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: aload           additionalClassPartsProvider
        //    34: ldc             "additionalClassPartsProvider"
        //    36: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    39: aload           loadResource
        //    41: ldc             "loadResource"
        //    43: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    46: aload_3         /* packageFqNames */
        //    47: checkcast       Ljava/lang/Iterable;
        //    50: astore          $this$map$iv
        //    52: iconst_0       
        //    53: istore          $i$f$map
        //    55: aload           $this$map$iv
        //    57: astore          12
        //    59: new             Ljava/util/ArrayList;
        //    62: dup            
        //    63: aload           $this$map$iv
        //    65: bipush          10
        //    67: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    70: invokespecial   java/util/ArrayList.<init>:(I)V
        //    73: checkcast       Ljava/util/Collection;
        //    76: astore          destination$iv$iv
        //    78: iconst_0       
        //    79: istore          $i$f$mapTo
        //    81: aload           $this$mapTo$iv$iv
        //    83: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    88: astore          15
        //    90: aload           15
        //    92: invokeinterface java/util/Iterator.hasNext:()Z
        //    97: ifeq            206
        //   100: aload           15
        //   102: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   107: astore          item$iv$iv
        //   109: aload           destination$iv$iv
        //   111: aload           item$iv$iv
        //   113: checkcast       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   116: astore          17
        //   118: astore          21
        //   120: iconst_0       
        //   121: istore          $i$a$-map-BuiltInsLoaderImpl$createBuiltInPackageFragmentProvider$packageFragments$1
        //   123: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol;
        //   126: aload           fqName
        //   128: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.getBuiltInsFilePath:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Ljava/lang/String;
        //   131: astore          resourcePath
        //   133: aload           loadResource
        //   135: aload           resourcePath
        //   137: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   142: checkcast       Ljava/io/InputStream;
        //   145: dup            
        //   146: ifnonnull       178
        //   149: pop            
        //   150: new             Ljava/lang/IllegalStateException;
        //   153: dup            
        //   154: new             Ljava/lang/StringBuilder;
        //   157: dup            
        //   158: invokespecial   java/lang/StringBuilder.<init>:()V
        //   161: ldc             "Resource not found in classpath: "
        //   163: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   166: aload           resourcePath
        //   168: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   171: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   174: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   177: athrow         
        //   178: astore          inputStream
        //   180: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl.Companion:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl$Companion;
        //   183: aload           fqName
        //   185: aload_1         /* storageManager */
        //   186: aload_2         /* module */
        //   187: aload           inputStream
        //   189: iload           isFallback
        //   191: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl$Companion.create:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Ljava/io/InputStream;Z)Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl;
        //   194: aload           21
        //   196: swap           
        //   197: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   202: pop            
        //   203: goto            90
        //   206: aload           destination$iv$iv
        //   208: checkcast       Ljava/util/List;
        //   211: nop            
        //   212: astore          packageFragments
        //   214: new             Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProviderImpl;
        //   217: dup            
        //   218: aload           packageFragments
        //   220: checkcast       Ljava/util/Collection;
        //   223: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProviderImpl.<init>:(Ljava/util/Collection;)V
        //   226: astore          provider
        //   228: new             Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses;
        //   231: dup            
        //   232: aload_1         /* storageManager */
        //   233: aload_2         /* module */
        //   234: invokespecial   kotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;)V
        //   237: astore          notFoundClasses
        //   239: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;
        //   242: dup            
        //   243: aload_1         /* storageManager */
        //   244: aload_2         /* module */
        //   245: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration$Default.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration$Default;
        //   248: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration;
        //   251: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializedClassDataFinder;
        //   254: dup            
        //   255: aload           provider
        //   257: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //   260: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializedClassDataFinder.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;)V
        //   263: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDataFinder;
        //   266: new             Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl;
        //   269: dup            
        //   270: aload_2         /* module */
        //   271: aload           notFoundClasses
        //   273: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol;
        //   276: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //   279: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoaderImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses;Lkotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;)V
        //   282: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoader;
        //   285: aload           provider
        //   287: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //   290: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/LocalClassifierTypeSettings$Default.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/LocalClassifierTypeSettings$Default;
        //   293: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/LocalClassifierTypeSettings;
        //   296: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter.DO_NOTHING:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;
        //   299: dup            
        //   300: ldc             "DO_NOTHING"
        //   302: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   305: getstatic       kotlin/reflect/jvm/internal/impl/incremental/components/LookupTracker$DO_NOTHING.INSTANCE:Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupTracker$DO_NOTHING;
        //   308: checkcast       Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupTracker;
        //   311: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/FlexibleTypeDeserializer$ThrowException.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/FlexibleTypeDeserializer$ThrowException;
        //   314: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/FlexibleTypeDeserializer;
        //   317: aload           classDescriptorFactories
        //   319: aload           notFoundClasses
        //   321: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer.Companion:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer$Companion;
        //   324: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer$Companion.getDEFAULT:()Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer;
        //   327: aload           additionalClassPartsProvider
        //   329: aload           platformDependentDeclarationFilter
        //   331: getstatic       kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.INSTANCE:Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol;
        //   334: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInSerializerProtocol.getExtensionRegistry:()Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;
        //   337: aconst_null    
        //   338: new             Lkotlin/reflect/jvm/internal/impl/resolve/sam/SamConversionResolverImpl;
        //   341: dup            
        //   342: aload_1         /* storageManager */
        //   343: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   346: checkcast       Ljava/lang/Iterable;
        //   349: invokespecial   kotlin/reflect/jvm/internal/impl/resolve/sam/SamConversionResolverImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Ljava/lang/Iterable;)V
        //   352: checkcast       Lkotlin/reflect/jvm/internal/impl/resolve/sam/SamConversionResolver;
        //   355: aconst_null    
        //   356: aconst_null    
        //   357: ldc_w           851968
        //   360: aconst_null    
        //   361: invokespecial   kotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents.<init>:(Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationConfiguration;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ClassDataFinder;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotationAndConstantLoader;Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/LocalClassifierTypeSettings;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter;Lkotlin/reflect/jvm/internal/impl/incremental/components/LookupTracker;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/FlexibleTypeDeserializer;Ljava/lang/Iterable;Lkotlin/reflect/jvm/internal/impl/descriptors/NotFoundClasses;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/ContractDeserializer;Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider;Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/PlatformDependentDeclarationFilter;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;Lkotlin/reflect/jvm/internal/impl/types/checker/NewKotlinTypeChecker;Lkotlin/reflect/jvm/internal/impl/resolve/sam/SamConversionResolver;Ljava/util/List;Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/EnumEntriesDeserializationSupport;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   364: astore          components
        //   366: aload           packageFragments
        //   368: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   373: astore          13
        //   375: aload           13
        //   377: invokeinterface java/util/Iterator.hasNext:()Z
        //   382: ifeq            407
        //   385: aload           13
        //   387: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   392: checkcast       Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl;
        //   395: astore          packageFragment
        //   397: aload           packageFragment
        //   399: aload           components
        //   401: invokevirtual   kotlin/reflect/jvm/internal/impl/serialization/deserialization/builtins/BuiltInsPackageFragmentImpl.initialize:(Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/DeserializationComponents;)V
        //   404: goto            375
        //   407: aload           provider
        //   409: checkcast       Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //   412: areturn        
        //    Signature:
        //  (Lkotlin/reflect/jvm/internal/impl/storage/StorageManager;Lkotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Ljava/util/Set<Lkotlin/reflect/jvm/internal/impl/name/FqName;>;Ljava/lang/Iterable<+Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/ClassDescriptorFactory;>;Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/PlatformDependentDeclarationFilter;Lkotlin/reflect/jvm/internal/impl/descriptors/deserialization/AdditionalClassPartsProvider;ZLkotlin/jvm/functions/Function1<-Ljava/lang/String;+Ljava/io/InputStream;>;)Lkotlin/reflect/jvm/internal/impl/descriptors/PackageFragmentProvider;
        //    StackMapTable: 00 05 FF 00 5A 00 10 00 07 00 80 07 00 82 00 07 00 6D 07 00 84 07 00 0E 01 07 00 59 00 00 00 00 07 00 7A 00 07 00 86 00 00 FF 00 57 00 16 00 07 00 80 07 00 82 00 07 00 6D 07 00 84 07 00 0E 01 07 00 59 00 00 00 00 07 00 7A 00 07 00 86 00 07 00 90 00 00 00 07 00 7A 00 01 07 00 A0 FF 00 1B 00 0E 00 07 00 80 07 00 82 00 07 00 6D 07 00 84 07 00 0E 00 00 00 00 00 00 07 00 7A 00 00 FF 00 A8 00 0E 00 00 00 00 00 00 00 00 00 00 07 00 C1 00 07 00 CB 07 00 86 00 00 F8 00 1F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
