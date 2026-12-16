// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.CompositePackageFragmentProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsPackageFragmentProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JavaDescriptorResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.ModuleClassResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.SingleModuleClassResolver;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.JvmEnumEntriesDeserializationSupport;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.EnumEntriesDeserializationSupport;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.extensions.TypeAttributeTranslators;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import org.jetbrains.annotations.NotNull;

public final class DeserializationComponentsForJava
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final DeserializationComponents components;
    
    public DeserializationComponentsForJava(@NotNull final StorageManager storageManager, @NotNull final ModuleDescriptor moduleDescriptor, @NotNull final DeserializationConfiguration configuration, @NotNull final JavaClassDataFinder classDataFinder, @NotNull final BinaryClassAnnotationAndConstantLoaderImpl annotationAndConstantLoader, @NotNull final LazyJavaPackageFragmentProvider packageFragmentProvider, @NotNull final NotFoundClasses notFoundClasses, @NotNull final ErrorReporter errorReporter, @NotNull final LookupTracker lookupTracker, @NotNull final ContractDeserializer contractDeserializer, @NotNull final NewKotlinTypeChecker kotlinTypeChecker, @NotNull final TypeAttributeTranslators typeAttributeTranslators) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(classDataFinder, "classDataFinder");
        Intrinsics.checkNotNullParameter(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(contractDeserializer, "contractDeserializer");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "xyz.jpenilla.announcerplus.lib.kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(typeAttributeTranslators, "typeAttributeTranslators");
        final KotlinBuiltIns builtIns = moduleDescriptor.getBuiltIns();
        final JvmBuiltIns jvmBuiltIns = (builtIns instanceof JvmBuiltIns) ? ((JvmBuiltIns)builtIns) : null;
        final ClassDataFinder classDataFinder2 = classDataFinder;
        final AnnotationAndConstantLoader annotationAndConstantLoader2 = annotationAndConstantLoader;
        final PackageFragmentProvider packageFragmentProvider2 = packageFragmentProvider;
        final LocalClassifierTypeSettings localClassifierTypeSettings = LocalClassifierTypeSettings.Default.INSTANCE;
        final FlexibleTypeDeserializer flexibleTypeDeserializer = JavaFlexibleTypeDeserializer.INSTANCE;
        final Iterable fictitiousClassDescriptorFactories = CollectionsKt__CollectionsKt.emptyList();
        final JvmBuiltIns jvmBuiltIns2 = jvmBuiltIns;
        AdditionalClassPartsProvider additionalClassPartsProvider = null;
        Label_0188: {
            if (jvmBuiltIns2 != null) {
                final JvmBuiltInsCustomizer customizer = jvmBuiltIns2.getCustomizer();
                if (customizer != null) {
                    additionalClassPartsProvider = customizer;
                    break Label_0188;
                }
            }
            additionalClassPartsProvider = AdditionalClassPartsProvider.None.INSTANCE;
        }
        final JvmBuiltIns jvmBuiltIns3 = jvmBuiltIns;
        PlatformDependentDeclarationFilter platformDependentDeclarationFilter = null;
        Label_0214: {
            if (jvmBuiltIns3 != null) {
                final JvmBuiltInsCustomizer customizer2 = jvmBuiltIns3.getCustomizer();
                if (customizer2 != null) {
                    platformDependentDeclarationFilter = customizer2;
                    break Label_0214;
                }
            }
            platformDependentDeclarationFilter = PlatformDependentDeclarationFilter.NoPlatformDependent.INSTANCE;
        }
        this.components = new DeserializationComponents(storageManager, moduleDescriptor, configuration, classDataFinder2, annotationAndConstantLoader2, packageFragmentProvider2, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, fictitiousClassDescriptorFactories, notFoundClasses, contractDeserializer, additionalClassPartsProvider, platformDependentDeclarationFilter, JvmProtoBufUtil.INSTANCE.getEXTENSION_REGISTRY(), kotlinTypeChecker, new SamConversionResolverImpl(storageManager, CollectionsKt__CollectionsKt.emptyList()), typeAttributeTranslators.getTranslators(), JvmEnumEntriesDeserializationSupport.INSTANCE);
    }
    
    @NotNull
    public final DeserializationComponents getComponents() {
        return this.components;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final ModuleData createModuleData(@NotNull final KotlinClassFinder kotlinClassFinder, @NotNull final KotlinClassFinder jvmBuiltInsKotlinClassFinder, @NotNull final JavaClassFinder javaClassFinder, @NotNull final String moduleName, @NotNull final ErrorReporter errorReporter, @NotNull final JavaSourceElementFactory javaSourceElementFactory) {
            Intrinsics.checkNotNullParameter(kotlinClassFinder, "xyz.jpenilla.announcerplus.lib.kotlinClassFinder");
            Intrinsics.checkNotNullParameter(jvmBuiltInsKotlinClassFinder, "jvmBuiltInsKotlinClassFinder");
            Intrinsics.checkNotNullParameter(javaClassFinder, "javaClassFinder");
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
            Intrinsics.checkNotNullParameter(javaSourceElementFactory, "javaSourceElementFactory");
            final LockBasedStorageManager storageManager = new LockBasedStorageManager("DeserializationComponentsForJava.ModuleData");
            final JvmBuiltIns builtIns = new JvmBuiltIns(storageManager, JvmBuiltIns.Kind.FROM_DEPENDENCIES);
            final Name special = Name.special('<' + moduleName + '>');
            Intrinsics.checkNotNullExpressionValue(special, "special(...)");
            final ModuleDescriptorImpl module = new ModuleDescriptorImpl(special, storageManager, builtIns, null, null, null, 56, null);
            builtIns.setBuiltInsModule(module);
            builtIns.initialize(module, true);
            final DeserializedDescriptorResolver deserializedDescriptorResolver = new DeserializedDescriptorResolver();
            final SingleModuleClassResolver singleModuleClassResolver = new SingleModuleClassResolver();
            final NotFoundClasses notFoundClasses = new NotFoundClasses(storageManager, module);
            final LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider = DeserializationComponentsForJavaKt.makeLazyJavaPackageFragmentProvider$default(javaClassFinder, module, storageManager, notFoundClasses, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, javaSourceElementFactory, singleModuleClassResolver, null, 512, null);
            final DeserializationComponentsForJava deserializationComponentsForJava = DeserializationComponentsForJavaKt.makeDeserializationComponentsForJava(module, storageManager, notFoundClasses, lazyJavaPackageFragmentProvider, kotlinClassFinder, deserializedDescriptorResolver, errorReporter, JvmMetadataVersion.INSTANCE);
            deserializedDescriptorResolver.setComponents(deserializationComponentsForJava);
            final LazyJavaPackageFragmentProvider packageFragmentProvider = lazyJavaPackageFragmentProvider;
            final JavaResolverCache empty = JavaResolverCache.EMPTY;
            Intrinsics.checkNotNullExpressionValue(empty, "EMPTY");
            final JavaDescriptorResolver javaDescriptorResolver = new JavaDescriptorResolver(packageFragmentProvider, empty);
            singleModuleClassResolver.setResolver(javaDescriptorResolver);
            final JvmBuiltInsPackageFragmentProvider builtinsProvider = new JvmBuiltInsPackageFragmentProvider(storageManager, jvmBuiltInsKotlinClassFinder, module, notFoundClasses, builtIns.getCustomizer(), builtIns.getCustomizer(), DeserializationConfiguration.Default.INSTANCE, NewKotlinTypeChecker.Companion.getDefault(), new SamConversionResolverImpl(storageManager, CollectionsKt__CollectionsKt.emptyList()));
            module.setDependencies(module);
            module.initialize(new CompositePackageFragmentProvider(CollectionsKt__CollectionsKt.listOf(new PackageFragmentProviderOptimized[] { javaDescriptorResolver.getPackageFragmentProvider(), builtinsProvider }), "CompositeProvider@RuntimeModuleData for " + module));
            return new ModuleData(deserializationComponentsForJava, deserializedDescriptorResolver);
        }
        
        public static final class ModuleData
        {
            @NotNull
            private final DeserializationComponentsForJava deserializationComponentsForJava;
            @NotNull
            private final DeserializedDescriptorResolver deserializedDescriptorResolver;
            
            public ModuleData(@NotNull final DeserializationComponentsForJava deserializationComponentsForJava, @NotNull final DeserializedDescriptorResolver deserializedDescriptorResolver) {
                Intrinsics.checkNotNullParameter(deserializationComponentsForJava, "deserializationComponentsForJava");
                Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                this.deserializationComponentsForJava = deserializationComponentsForJava;
                this.deserializedDescriptorResolver = deserializedDescriptorResolver;
            }
            
            @NotNull
            public final DeserializationComponentsForJava getDeserializationComponentsForJava() {
                return this.deserializationComponentsForJava;
            }
            
            @NotNull
            public final DeserializedDescriptorResolver getDeserializedDescriptorResolver() {
                return this.deserializedDescriptorResolver;
            }
        }
    }
}
