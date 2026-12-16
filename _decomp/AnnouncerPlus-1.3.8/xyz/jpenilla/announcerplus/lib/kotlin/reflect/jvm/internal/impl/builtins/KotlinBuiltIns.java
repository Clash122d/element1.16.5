// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.List;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.EnumMap;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;

public abstract class KotlinBuiltIns
{
    private ModuleDescriptorImpl builtInsModule;
    private NotNullLazyValue<ModuleDescriptorImpl> postponedBuiltInsModule;
    private final NotNullLazyValue<Primitives> primitives;
    private final NotNullLazyValue<Collection<PackageViewDescriptor>> builtInPackagesImportedByDefault;
    private final MemoizedFunctionToNotNull<Name, ClassDescriptor> builtInClassesByName;
    private final StorageManager storageManager;
    public static final Name BUILTINS_MODULE_NAME;
    
    protected KotlinBuiltIns(@NotNull final StorageManager storageManager) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        this.storageManager = storageManager;
        this.builtInPackagesImportedByDefault = storageManager.createLazyValue((Function0<? extends Collection<PackageViewDescriptor>>)new Function0<Collection<PackageViewDescriptor>>() {
            @Override
            public Collection<PackageViewDescriptor> invoke() {
                return Arrays.asList(KotlinBuiltIns.this.getBuiltInsModule().getPackage(StandardNames.BUILT_INS_PACKAGE_FQ_NAME), KotlinBuiltIns.this.getBuiltInsModule().getPackage(StandardNames.COLLECTIONS_PACKAGE_FQ_NAME), KotlinBuiltIns.this.getBuiltInsModule().getPackage(StandardNames.RANGES_PACKAGE_FQ_NAME), KotlinBuiltIns.this.getBuiltInsModule().getPackage(StandardNames.ANNOTATION_PACKAGE_FQ_NAME));
            }
        });
        this.primitives = storageManager.createLazyValue((Function0<? extends Primitives>)new Function0<Primitives>() {
            @Override
            public Primitives invoke() {
                final Map<PrimitiveType, SimpleType> primitiveTypeToArrayKotlinType = new EnumMap<PrimitiveType, SimpleType>(PrimitiveType.class);
                final Map<KotlinType, SimpleType> primitiveKotlinTypeToKotlinArrayType = new HashMap<KotlinType, SimpleType>();
                final Map<SimpleType, SimpleType> kotlinArrayTypeToPrimitiveKotlinType = new HashMap<SimpleType, SimpleType>();
                for (final PrimitiveType primitive : PrimitiveType.values()) {
                    final SimpleType type = KotlinBuiltIns.this.getBuiltInTypeByClassName(primitive.getTypeName().asString());
                    final SimpleType arrayType = KotlinBuiltIns.this.getBuiltInTypeByClassName(primitive.getArrayTypeName().asString());
                    primitiveTypeToArrayKotlinType.put(primitive, arrayType);
                    primitiveKotlinTypeToKotlinArrayType.put(type, arrayType);
                    kotlinArrayTypeToPrimitiveKotlinType.put(arrayType, type);
                }
                return new Primitives((Map)primitiveTypeToArrayKotlinType, (Map)primitiveKotlinTypeToKotlinArrayType, (Map)kotlinArrayTypeToPrimitiveKotlinType);
            }
        });
        this.builtInClassesByName = storageManager.createMemoizedFunction((Function1<? super Name, ? extends ClassDescriptor>)new Function1<Name, ClassDescriptor>() {
            @Override
            public ClassDescriptor invoke(final Name name) {
                final ClassifierDescriptor classifier = KotlinBuiltIns.this.getBuiltInsPackageScope().getContributedClassifier(name, NoLookupLocation.FROM_BUILTINS);
                if (classifier == null) {
                    throw new AssertionError((Object)("Built-in class " + StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(name) + " is not found"));
                }
                if (!(classifier instanceof ClassDescriptor)) {
                    throw new AssertionError((Object)("Must be a class descriptor " + name + ", but was " + classifier));
                }
                return (ClassDescriptor)classifier;
            }
        });
    }
    
    protected void createBuiltInsModule(final boolean isFallback) {
        (this.builtInsModule = new ModuleDescriptorImpl(KotlinBuiltIns.BUILTINS_MODULE_NAME, this.storageManager, this, null)).initialize(BuiltInsLoader.Companion.getInstance().createPackageFragmentProvider(this.storageManager, this.builtInsModule, this.getClassDescriptorFactories(), this.getPlatformDependentDeclarationFilter(), this.getAdditionalClassPartsProvider(), isFallback));
        this.builtInsModule.setDependencies(this.builtInsModule);
    }
    
    public void setBuiltInsModule(@NotNull final ModuleDescriptorImpl module) {
        if (module == null) {
            $$$reportNull$$$0(1);
        }
        this.storageManager.compute((Function0<?>)new Function0<Void>() {
            @Override
            public Void invoke() {
                if (KotlinBuiltIns.this.builtInsModule != null) {
                    throw new AssertionError((Object)("Built-ins module is already set: " + KotlinBuiltIns.this.builtInsModule + " (attempting to reset to " + module + ")"));
                }
                KotlinBuiltIns.this.builtInsModule = module;
                return null;
            }
        });
    }
    
    @NotNull
    protected AdditionalClassPartsProvider getAdditionalClassPartsProvider() {
        final AdditionalClassPartsProvider.None instance = AdditionalClassPartsProvider.None.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(3);
        }
        return instance;
    }
    
    @NotNull
    protected PlatformDependentDeclarationFilter getPlatformDependentDeclarationFilter() {
        final PlatformDependentDeclarationFilter.NoPlatformDependent instance = PlatformDependentDeclarationFilter.NoPlatformDependent.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(4);
        }
        return instance;
    }
    
    @NotNull
    protected Iterable<ClassDescriptorFactory> getClassDescriptorFactories() {
        final List<BuiltInFictitiousFunctionClassFactory> singletonList = Collections.singletonList(new BuiltInFictitiousFunctionClassFactory(this.storageManager, this.getBuiltInsModule()));
        if (singletonList == null) {
            $$$reportNull$$$0(5);
        }
        return (Iterable<ClassDescriptorFactory>)singletonList;
    }
    
    @NotNull
    protected StorageManager getStorageManager() {
        final StorageManager storageManager = this.storageManager;
        if (storageManager == null) {
            $$$reportNull$$$0(6);
        }
        return storageManager;
    }
    
    @NotNull
    public ModuleDescriptorImpl getBuiltInsModule() {
        assert this.postponedBuiltInsModule != null : "Uninitialized built-ins module";
        if (this.builtInsModule == null) {
            this.builtInsModule = this.postponedBuiltInsModule.invoke();
        }
        final ModuleDescriptorImpl builtInsModule = this.builtInsModule;
        if (builtInsModule == null) {
            $$$reportNull$$$0(7);
        }
        return builtInsModule;
    }
    
    public static boolean isBuiltIn(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(9);
        }
        return DescriptorUtils.getParentOfType(descriptor, BuiltInsPackageFragment.class, false) != null;
    }
    
    public static boolean isUnderKotlinPackage(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(10);
        }
        for (DeclarationDescriptor current = descriptor; current != null; current = current.getContainingDeclaration()) {
            if (current instanceof PackageFragmentDescriptor) {
                return ((PackageFragmentDescriptor)current).getFqName().startsWith(StandardNames.BUILT_INS_PACKAGE_NAME);
            }
        }
        return false;
    }
    
    @NotNull
    public MemberScope getBuiltInsPackageScope() {
        final MemberScope memberScope = this.getBuiltInsModule().getPackage(StandardNames.BUILT_INS_PACKAGE_FQ_NAME).getMemberScope();
        if (memberScope == null) {
            $$$reportNull$$$0(11);
        }
        return memberScope;
    }
    
    @NotNull
    public ClassDescriptor getBuiltInClassByFqName(@NotNull final FqName fqName) {
        if (fqName == null) {
            $$$reportNull$$$0(12);
        }
        final ClassDescriptor descriptor = DescriptorUtilKt.resolveClassByFqName(this.getBuiltInsModule(), fqName, NoLookupLocation.FROM_BUILTINS);
        assert descriptor != null : "Can't find built-in class " + fqName;
        final ClassDescriptor classDescriptor = descriptor;
        if (classDescriptor == null) {
            $$$reportNull$$$0(13);
        }
        return classDescriptor;
    }
    
    @NotNull
    private ClassDescriptor getBuiltInClassByName(@NotNull final String simpleName) {
        if (simpleName == null) {
            $$$reportNull$$$0(14);
        }
        final ClassDescriptor classDescriptor = this.builtInClassesByName.invoke(Name.identifier(simpleName));
        if (classDescriptor == null) {
            $$$reportNull$$$0(15);
        }
        return classDescriptor;
    }
    
    @NotNull
    public ClassDescriptor getAny() {
        return this.getBuiltInClassByName("Any");
    }
    
    @NotNull
    public ClassDescriptor getNothing() {
        return this.getBuiltInClassByName("Nothing");
    }
    
    @NotNull
    private ClassDescriptor getPrimitiveClassDescriptor(@NotNull final PrimitiveType type) {
        if (type == null) {
            $$$reportNull$$$0(16);
        }
        return this.getBuiltInClassByName(type.getTypeName().asString());
    }
    
    @NotNull
    public ClassDescriptor getArray() {
        return this.getBuiltInClassByName("Array");
    }
    
    @NotNull
    public ClassDescriptor getNumber() {
        return this.getBuiltInClassByName("Number");
    }
    
    @NotNull
    public ClassDescriptor getUnit() {
        return this.getBuiltInClassByName("Unit");
    }
    
    @NotNull
    public ClassDescriptor getFunction(final int parameterCount) {
        return this.getBuiltInClassByName(StandardNames.getFunctionName(parameterCount));
    }
    
    @NotNull
    public ClassDescriptor getSuspendFunction(final int parameterCount) {
        final ClassDescriptor builtInClassByFqName = this.getBuiltInClassByFqName(StandardNames.COROUTINES_PACKAGE_FQ_NAME.child(Name.identifier(StandardNames.getSuspendFunctionName(parameterCount))));
        if (builtInClassByFqName == null) {
            $$$reportNull$$$0(18);
        }
        return builtInClassByFqName;
    }
    
    @NotNull
    public ClassDescriptor getString() {
        return this.getBuiltInClassByName("String");
    }
    
    @NotNull
    public ClassDescriptor getComparable() {
        return this.getBuiltInClassByName("Comparable");
    }
    
    @NotNull
    public ClassDescriptor getKClass() {
        final ClassDescriptor builtInClassByFqName = this.getBuiltInClassByFqName(StandardNames.FqNames.kClass.toSafe());
        if (builtInClassByFqName == null) {
            $$$reportNull$$$0(21);
        }
        return builtInClassByFqName;
    }
    
    @NotNull
    public ClassDescriptor getCollection() {
        final ClassDescriptor builtInClassByFqName = this.getBuiltInClassByFqName(StandardNames.FqNames.collection);
        if (builtInClassByFqName == null) {
            $$$reportNull$$$0(35);
        }
        return builtInClassByFqName;
    }
    
    @NotNull
    private SimpleType getBuiltInTypeByClassName(@NotNull final String classSimpleName) {
        if (classSimpleName == null) {
            $$$reportNull$$$0(47);
        }
        final SimpleType defaultType = this.getBuiltInClassByName(classSimpleName).getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(48);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getNothingType() {
        final SimpleType defaultType = this.getNothing().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(49);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getNullableNothingType() {
        final SimpleType nullableAsSpecified = this.getNothingType().makeNullableAsSpecified(true);
        if (nullableAsSpecified == null) {
            $$$reportNull$$$0(50);
        }
        return nullableAsSpecified;
    }
    
    @NotNull
    public SimpleType getAnyType() {
        final SimpleType defaultType = this.getAny().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(51);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getNullableAnyType() {
        final SimpleType nullableAsSpecified = this.getAnyType().makeNullableAsSpecified(true);
        if (nullableAsSpecified == null) {
            $$$reportNull$$$0(52);
        }
        return nullableAsSpecified;
    }
    
    @NotNull
    public SimpleType getDefaultBound() {
        final SimpleType nullableAnyType = this.getNullableAnyType();
        if (nullableAnyType == null) {
            $$$reportNull$$$0(53);
        }
        return nullableAnyType;
    }
    
    @NotNull
    public SimpleType getPrimitiveKotlinType(@NotNull final PrimitiveType type) {
        if (type == null) {
            $$$reportNull$$$0(54);
        }
        final SimpleType defaultType = this.getPrimitiveClassDescriptor(type).getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(55);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getNumberType() {
        final SimpleType defaultType = this.getNumber().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(56);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getByteType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.BYTE);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(57);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getShortType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.SHORT);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(58);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getIntType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.INT);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(59);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getLongType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.LONG);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(60);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getFloatType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.FLOAT);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(61);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getDoubleType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.DOUBLE);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(62);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getCharType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.CHAR);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(63);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getBooleanType() {
        final SimpleType primitiveKotlinType = this.getPrimitiveKotlinType(PrimitiveType.BOOLEAN);
        if (primitiveKotlinType == null) {
            $$$reportNull$$$0(64);
        }
        return primitiveKotlinType;
    }
    
    @NotNull
    public SimpleType getUnitType() {
        final SimpleType defaultType = this.getUnit().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(65);
        }
        return defaultType;
    }
    
    @NotNull
    public SimpleType getStringType() {
        final SimpleType defaultType = this.getString().getDefaultType();
        if (defaultType == null) {
            $$$reportNull$$$0(66);
        }
        return defaultType;
    }
    
    @NotNull
    public KotlinType getArrayElementType(@NotNull final KotlinType arrayType) {
        if (arrayType == null) {
            $$$reportNull$$$0(68);
        }
        if (isArray(arrayType)) {
            if (arrayType.getArguments().size() != 1) {
                throw new IllegalStateException();
            }
            final KotlinType type = arrayType.getArguments().get(0).getType();
            if (type == null) {
                $$$reportNull$$$0(69);
            }
            return type;
        }
        else {
            final KotlinType notNullArrayType = TypeUtils.makeNotNullable(arrayType);
            final KotlinType primitiveType = this.primitives.invoke().kotlinArrayTypeToPrimitiveKotlinType.get(notNullArrayType);
            if (primitiveType != null) {
                final KotlinType kotlinType = primitiveType;
                if (kotlinType == null) {
                    $$$reportNull$$$0(70);
                }
                return kotlinType;
            }
            final ModuleDescriptor module = DescriptorUtils.getContainingModuleOrNull(notNullArrayType);
            if (module != null) {
                final KotlinType unsignedType = getElementTypeForUnsignedArray(notNullArrayType, module);
                if (unsignedType != null) {
                    final KotlinType kotlinType2 = unsignedType;
                    if (kotlinType2 == null) {
                        $$$reportNull$$$0(71);
                    }
                    return kotlinType2;
                }
            }
            throw new IllegalStateException("not array: " + arrayType);
        }
    }
    
    @Nullable
    private static KotlinType getElementTypeForUnsignedArray(@NotNull final KotlinType notNullArrayType, @NotNull final ModuleDescriptor module) {
        if (notNullArrayType == null) {
            $$$reportNull$$$0(72);
        }
        if (module == null) {
            $$$reportNull$$$0(73);
        }
        final ClassifierDescriptor descriptor = notNullArrayType.getConstructor().getDeclarationDescriptor();
        if (descriptor == null) {
            return null;
        }
        if (!UnsignedTypes.INSTANCE.isShortNameOfUnsignedArray(descriptor.getName())) {
            return null;
        }
        final ClassId arrayClassId = DescriptorUtilsKt.getClassId(descriptor);
        if (arrayClassId == null) {
            return null;
        }
        final ClassId elementClassId = UnsignedTypes.INSTANCE.getUnsignedClassIdByArrayClassId(arrayClassId);
        if (elementClassId == null) {
            return null;
        }
        final ClassDescriptor elementClassDescriptor = FindClassInModuleKt.findClassAcrossModuleDependencies(module, elementClassId);
        if (elementClassDescriptor == null) {
            return null;
        }
        return elementClassDescriptor.getDefaultType();
    }
    
    @NotNull
    public SimpleType getPrimitiveArrayKotlinType(@NotNull final PrimitiveType primitiveType) {
        if (primitiveType == null) {
            $$$reportNull$$$0(74);
        }
        final SimpleType simpleType = this.primitives.invoke().primitiveTypeToArrayKotlinType.get(primitiveType);
        if (simpleType == null) {
            $$$reportNull$$$0(75);
        }
        return simpleType;
    }
    
    @Nullable
    public static PrimitiveType getPrimitiveType(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(77);
        }
        return StandardNames.FqNames.primitiveTypeShortNames.contains(descriptor.getName()) ? StandardNames.FqNames.fqNameToPrimitiveType.get(DescriptorUtils.getFqName(descriptor)) : null;
    }
    
    @Nullable
    public static PrimitiveType getPrimitiveArrayType(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(78);
        }
        return StandardNames.FqNames.primitiveArrayTypeShortNames.contains(descriptor.getName()) ? StandardNames.FqNames.arrayClassFqNameToPrimitiveType.get(DescriptorUtils.getFqName(descriptor)) : null;
    }
    
    @NotNull
    public SimpleType getArrayType(@NotNull final Variance projectionType, @NotNull final KotlinType argument, @NotNull final Annotations annotations) {
        if (projectionType == null) {
            $$$reportNull$$$0(79);
        }
        if (argument == null) {
            $$$reportNull$$$0(80);
        }
        if (annotations == null) {
            $$$reportNull$$$0(81);
        }
        final List<TypeProjectionImpl> types = Collections.singletonList(new TypeProjectionImpl(projectionType, argument));
        final SimpleType simpleNotNullType = KotlinTypeFactory.simpleNotNullType(TypeAttributesKt.toDefaultAttributes(annotations), this.getArray(), types);
        if (simpleNotNullType == null) {
            $$$reportNull$$$0(82);
        }
        return simpleNotNullType;
    }
    
    @NotNull
    public SimpleType getArrayType(@NotNull final Variance projectionType, @NotNull final KotlinType argument) {
        if (projectionType == null) {
            $$$reportNull$$$0(83);
        }
        if (argument == null) {
            $$$reportNull$$$0(84);
        }
        final SimpleType arrayType = this.getArrayType(projectionType, argument, Annotations.Companion.getEMPTY());
        if (arrayType == null) {
            $$$reportNull$$$0(85);
        }
        return arrayType;
    }
    
    public static boolean isArray(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(89);
        }
        return isConstructedFromGivenClass(type, StandardNames.FqNames.array);
    }
    
    public static boolean isArrayOrPrimitiveArray(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(90);
        }
        return classFqNameEquals(descriptor, StandardNames.FqNames.array) || getPrimitiveArrayType(descriptor) != null;
    }
    
    public static boolean isArrayOrPrimitiveArray(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(91);
        }
        return isArray(type) || isPrimitiveArray(type);
    }
    
    public static boolean isPrimitiveArray(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(92);
        }
        final ClassifierDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
        return descriptor != null && getPrimitiveArrayType(descriptor) != null;
    }
    
    @Nullable
    public static PrimitiveType getPrimitiveArrayElementType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(93);
        }
        final ClassifierDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
        return (descriptor == null) ? null : getPrimitiveArrayType(descriptor);
    }
    
    public static boolean isPrimitiveType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(95);
        }
        return !type.isMarkedNullable() && isPrimitiveTypeOrNullablePrimitiveType(type);
    }
    
    public static boolean isPrimitiveTypeOrNullablePrimitiveType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(96);
        }
        final ClassifierDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
        return descriptor instanceof ClassDescriptor && isPrimitiveClass((ClassDescriptor)descriptor);
    }
    
    public static boolean isPrimitiveClass(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(97);
        }
        return getPrimitiveType(descriptor) != null;
    }
    
    private static boolean isConstructedFromGivenClass(@NotNull final KotlinType type, @NotNull final FqNameUnsafe fqName) {
        if (type == null) {
            $$$reportNull$$$0(98);
        }
        if (fqName == null) {
            $$$reportNull$$$0(99);
        }
        return isTypeConstructorForGivenClass(type.getConstructor(), fqName);
    }
    
    public static boolean isTypeConstructorForGivenClass(@NotNull final TypeConstructor typeConstructor, @NotNull final FqNameUnsafe fqName) {
        if (typeConstructor == null) {
            $$$reportNull$$$0(102);
        }
        if (fqName == null) {
            $$$reportNull$$$0(103);
        }
        final ClassifierDescriptor descriptor = typeConstructor.getDeclarationDescriptor();
        return descriptor instanceof ClassDescriptor && classFqNameEquals(descriptor, fqName);
    }
    
    private static boolean classFqNameEquals(@NotNull final ClassifierDescriptor descriptor, @NotNull final FqNameUnsafe fqName) {
        if (descriptor == null) {
            $$$reportNull$$$0(104);
        }
        if (fqName == null) {
            $$$reportNull$$$0(105);
        }
        return descriptor.getName().equals(fqName.shortName()) && fqName.equals(DescriptorUtils.getFqName(descriptor));
    }
    
    private static boolean isNotNullConstructedFromGivenClass(@NotNull final KotlinType type, @NotNull final FqNameUnsafe fqName) {
        if (type == null) {
            $$$reportNull$$$0(106);
        }
        if (fqName == null) {
            $$$reportNull$$$0(107);
        }
        return !type.isMarkedNullable() && isConstructedFromGivenClass(type, fqName);
    }
    
    public static boolean isSpecialClassWithNoSupertypes(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(108);
        }
        return classFqNameEquals(descriptor, StandardNames.FqNames.any) || classFqNameEquals(descriptor, StandardNames.FqNames.nothing);
    }
    
    public static boolean isAny(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(109);
        }
        return classFqNameEquals(descriptor, StandardNames.FqNames.any);
    }
    
    public static boolean isBoolean(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(111);
        }
        return isConstructedFromGivenClassAndNotNullable(type, StandardNames.FqNames._boolean);
    }
    
    public static boolean isUByteArray(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(129);
        }
        return isConstructedFromGivenClassAndNotNullable(type, StandardNames.FqNames.uByteArrayFqName.toUnsafe());
    }
    
    public static boolean isUShortArray(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(130);
        }
        return isConstructedFromGivenClassAndNotNullable(type, StandardNames.FqNames.uShortArrayFqName.toUnsafe());
    }
    
    public static boolean isUIntArray(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(131);
        }
        return isConstructedFromGivenClassAndNotNullable(type, StandardNames.FqNames.uIntArrayFqName.toUnsafe());
    }
    
    public static boolean isULongArray(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(132);
        }
        return isConstructedFromGivenClassAndNotNullable(type, StandardNames.FqNames.uLongArrayFqName.toUnsafe());
    }
    
    public static boolean isUnsignedArrayType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(133);
        }
        return isUByteArray(type) || isUShortArray(type) || isUIntArray(type) || isULongArray(type);
    }
    
    private static boolean isConstructedFromGivenClassAndNotNullable(@NotNull final KotlinType type, @NotNull final FqNameUnsafe fqName) {
        if (type == null) {
            $$$reportNull$$$0(135);
        }
        if (fqName == null) {
            $$$reportNull$$$0(136);
        }
        return isConstructedFromGivenClass(type, fqName) && !type.isMarkedNullable();
    }
    
    public static boolean isNothing(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(137);
        }
        return isNothingOrNullableNothing(type) && !TypeUtils.isNullableType(type);
    }
    
    public static boolean isNothingOrNullableNothing(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(139);
        }
        return isConstructedFromGivenClass(type, StandardNames.FqNames.nothing);
    }
    
    public static boolean isAnyOrNullableAny(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(140);
        }
        return isConstructedFromGivenClass(type, StandardNames.FqNames.any);
    }
    
    public static boolean isNullableAny(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(141);
        }
        return isAnyOrNullableAny(type) && type.isMarkedNullable();
    }
    
    public static boolean isDefaultBound(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(142);
        }
        return isNullableAny(type);
    }
    
    public static boolean isUnit(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(143);
        }
        return isNotNullConstructedFromGivenClass(type, StandardNames.FqNames.unit);
    }
    
    public static boolean isString(@Nullable final KotlinType type) {
        return type != null && isNotNullConstructedFromGivenClass(type, StandardNames.FqNames.string);
    }
    
    public static boolean isKClass(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(159);
        }
        return classFqNameEquals(descriptor, StandardNames.FqNames.kClass);
    }
    
    public static boolean isDeprecated(@NotNull final DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            $$$reportNull$$$0(162);
        }
        if (declarationDescriptor.getOriginal().getAnnotations().hasAnnotation(StandardNames.FqNames.deprecated)) {
            return true;
        }
        if (declarationDescriptor instanceof PropertyDescriptor) {
            final boolean isVar = ((PropertyDescriptor)declarationDescriptor).isVar();
            final PropertyGetterDescriptor getter = ((PropertyDescriptor)declarationDescriptor).getGetter();
            final PropertySetterDescriptor setter = ((PropertyDescriptor)declarationDescriptor).getSetter();
            return getter != null && isDeprecated(getter) && (!isVar || (setter != null && isDeprecated(setter)));
        }
        return false;
    }
    
    static {
        BUILTINS_MODULE_NAME = Name.special("<built-ins module>");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 3,  4,  5,  6,  7,  8,  11,  13,  15,  
                 18,  19,  20,  21,  22,  23,  24,  25,  
                 26,  27,  28,  29,  30,  31,  32,  33,  
                 34,  35,  36,  37,  38,  39,  40,  41,  
                 42,  43,  44,  45,  46,  48,  49,  50,  
                 51,  52,  53,  55,  56,  57,  58,  59,  
                 60,  61,  62,  63,  64,  65,  66,  67,  
                 69,  70,  71,  75,  82,  85,  87,  88 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "storageManager";
                break;
            }
            case 1:
            case 73: {
                args[0] = "module";
                break;
            }
            case 2: {
                args[0] = "computation";
                break;
            }
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            }
            case 9:
            case 10:
            case 77:
            case 78:
            case 90:
            case 97:
            case 104:
            case 108:
            case 109:
            case 144:
            case 147:
            case 148:
            case 150:
            case 158:
            case 159:
            case 160:
            case 161: {
                args[0] = "descriptor";
                break;
            }
            case 12:
            case 99:
            case 101:
            case 103:
            case 105:
            case 107:
            case 136: {
                args[0] = "fqName";
                break;
            }
            case 14: {
                args[0] = "simpleName";
                break;
            }
            case 16:
            case 17:
            case 54:
            case 89:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 98:
            case 100:
            case 106:
            case 110:
            case 111:
            case 112:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 145:
            case 146:
            case 149:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 163: {
                args[0] = "type";
                break;
            }
            case 47: {
                args[0] = "classSimpleName";
                break;
            }
            case 68: {
                args[0] = "arrayType";
                break;
            }
            case 72: {
                args[0] = "notNullArrayType";
                break;
            }
            case 74: {
                args[0] = "primitiveType";
                break;
            }
            case 76: {
                args[0] = "xyz.jpenilla.announcerplus.lib.kotlinType";
                break;
            }
            case 79:
            case 83: {
                args[0] = "projectionType";
                break;
            }
            case 80:
            case 84:
            case 86: {
                args[0] = "argument";
                break;
            }
            case 81: {
                args[0] = "annotations";
                break;
            }
            case 102: {
                args[0] = "typeConstructor";
                break;
            }
            case 113: {
                args[0] = "classDescriptor";
                break;
            }
            case 162: {
                args[0] = "declarationDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            }
            case 3: {
                args[1] = "getAdditionalClassPartsProvider";
                break;
            }
            case 4: {
                args[1] = "getPlatformDependentDeclarationFilter";
                break;
            }
            case 5: {
                args[1] = "getClassDescriptorFactories";
                break;
            }
            case 6: {
                args[1] = "getStorageManager";
                break;
            }
            case 7: {
                args[1] = "getBuiltInsModule";
                break;
            }
            case 8: {
                args[1] = "getBuiltInPackagesImportedByDefault";
                break;
            }
            case 11: {
                args[1] = "getBuiltInsPackageScope";
                break;
            }
            case 13: {
                args[1] = "getBuiltInClassByFqName";
                break;
            }
            case 15: {
                args[1] = "getBuiltInClassByName";
                break;
            }
            case 18: {
                args[1] = "getSuspendFunction";
                break;
            }
            case 19: {
                args[1] = "getKFunction";
                break;
            }
            case 20: {
                args[1] = "getKSuspendFunction";
                break;
            }
            case 21: {
                args[1] = "getKClass";
                break;
            }
            case 22: {
                args[1] = "getKType";
                break;
            }
            case 23: {
                args[1] = "getKCallable";
                break;
            }
            case 24: {
                args[1] = "getKProperty";
                break;
            }
            case 25: {
                args[1] = "getKProperty0";
                break;
            }
            case 26: {
                args[1] = "getKProperty1";
                break;
            }
            case 27: {
                args[1] = "getKProperty2";
                break;
            }
            case 28: {
                args[1] = "getKMutableProperty0";
                break;
            }
            case 29: {
                args[1] = "getKMutableProperty1";
                break;
            }
            case 30: {
                args[1] = "getKMutableProperty2";
                break;
            }
            case 31: {
                args[1] = "getIterator";
                break;
            }
            case 32: {
                args[1] = "getIterable";
                break;
            }
            case 33: {
                args[1] = "getMutableIterable";
                break;
            }
            case 34: {
                args[1] = "getMutableIterator";
                break;
            }
            case 35: {
                args[1] = "getCollection";
                break;
            }
            case 36: {
                args[1] = "getMutableCollection";
                break;
            }
            case 37: {
                args[1] = "getList";
                break;
            }
            case 38: {
                args[1] = "getMutableList";
                break;
            }
            case 39: {
                args[1] = "getSet";
                break;
            }
            case 40: {
                args[1] = "getMutableSet";
                break;
            }
            case 41: {
                args[1] = "getMap";
                break;
            }
            case 42: {
                args[1] = "getMutableMap";
                break;
            }
            case 43: {
                args[1] = "getMapEntry";
                break;
            }
            case 44: {
                args[1] = "getMutableMapEntry";
                break;
            }
            case 45: {
                args[1] = "getListIterator";
                break;
            }
            case 46: {
                args[1] = "getMutableListIterator";
                break;
            }
            case 48: {
                args[1] = "getBuiltInTypeByClassName";
                break;
            }
            case 49: {
                args[1] = "getNothingType";
                break;
            }
            case 50: {
                args[1] = "getNullableNothingType";
                break;
            }
            case 51: {
                args[1] = "getAnyType";
                break;
            }
            case 52: {
                args[1] = "getNullableAnyType";
                break;
            }
            case 53: {
                args[1] = "getDefaultBound";
                break;
            }
            case 55: {
                args[1] = "getPrimitiveKotlinType";
                break;
            }
            case 56: {
                args[1] = "getNumberType";
                break;
            }
            case 57: {
                args[1] = "getByteType";
                break;
            }
            case 58: {
                args[1] = "getShortType";
                break;
            }
            case 59: {
                args[1] = "getIntType";
                break;
            }
            case 60: {
                args[1] = "getLongType";
                break;
            }
            case 61: {
                args[1] = "getFloatType";
                break;
            }
            case 62: {
                args[1] = "getDoubleType";
                break;
            }
            case 63: {
                args[1] = "getCharType";
                break;
            }
            case 64: {
                args[1] = "getBooleanType";
                break;
            }
            case 65: {
                args[1] = "getUnitType";
                break;
            }
            case 66: {
                args[1] = "getStringType";
                break;
            }
            case 67: {
                args[1] = "getIterableType";
                break;
            }
            case 69:
            case 70:
            case 71: {
                args[1] = "getArrayElementType";
                break;
            }
            case 75: {
                args[1] = "getPrimitiveArrayKotlinType";
                break;
            }
            case 82:
            case 85: {
                args[1] = "getArrayType";
                break;
            }
            case 87: {
                args[1] = "getEnumType";
                break;
            }
            case 88: {
                args[1] = "getAnnotationType";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 1: {
                args[2] = "setBuiltInsModule";
                break;
            }
            case 2: {
                args[2] = "setPostponedBuiltinsModuleComputation";
                break;
            }
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case 88: {
                break;
            }
            case 9: {
                args[2] = "isBuiltIn";
                break;
            }
            case 10: {
                args[2] = "isUnderKotlinPackage";
                break;
            }
            case 12: {
                args[2] = "getBuiltInClassByFqName";
                break;
            }
            case 14: {
                args[2] = "getBuiltInClassByName";
                break;
            }
            case 16: {
                args[2] = "getPrimitiveClassDescriptor";
                break;
            }
            case 17: {
                args[2] = "getPrimitiveArrayClassDescriptor";
                break;
            }
            case 47: {
                args[2] = "getBuiltInTypeByClassName";
                break;
            }
            case 54: {
                args[2] = "getPrimitiveKotlinType";
                break;
            }
            case 68: {
                args[2] = "getArrayElementType";
                break;
            }
            case 72:
            case 73: {
                args[2] = "getElementTypeForUnsignedArray";
                break;
            }
            case 74: {
                args[2] = "getPrimitiveArrayKotlinType";
                break;
            }
            case 76: {
                args[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            }
            case 77:
            case 94: {
                args[2] = "getPrimitiveType";
                break;
            }
            case 78: {
                args[2] = "getPrimitiveArrayType";
                break;
            }
            case 79:
            case 80:
            case 81:
            case 83:
            case 84: {
                args[2] = "getArrayType";
                break;
            }
            case 86: {
                args[2] = "getEnumType";
                break;
            }
            case 89: {
                args[2] = "isArray";
                break;
            }
            case 90:
            case 91: {
                args[2] = "isArrayOrPrimitiveArray";
                break;
            }
            case 92: {
                args[2] = "isPrimitiveArray";
                break;
            }
            case 93: {
                args[2] = "getPrimitiveArrayElementType";
                break;
            }
            case 95: {
                args[2] = "isPrimitiveType";
                break;
            }
            case 96: {
                args[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            }
            case 97: {
                args[2] = "isPrimitiveClass";
                break;
            }
            case 98:
            case 99:
            case 100:
            case 101: {
                args[2] = "isConstructedFromGivenClass";
                break;
            }
            case 102:
            case 103: {
                args[2] = "isTypeConstructorForGivenClass";
                break;
            }
            case 104:
            case 105: {
                args[2] = "classFqNameEquals";
                break;
            }
            case 106:
            case 107: {
                args[2] = "isNotNullConstructedFromGivenClass";
                break;
            }
            case 108: {
                args[2] = "isSpecialClassWithNoSupertypes";
                break;
            }
            case 109:
            case 110: {
                args[2] = "isAny";
                break;
            }
            case 111:
            case 113: {
                args[2] = "isBoolean";
                break;
            }
            case 112: {
                args[2] = "isBooleanOrNullableBoolean";
                break;
            }
            case 114: {
                args[2] = "isNumber";
                break;
            }
            case 115: {
                args[2] = "isChar";
                break;
            }
            case 116: {
                args[2] = "isCharOrNullableChar";
                break;
            }
            case 117: {
                args[2] = "isInt";
                break;
            }
            case 118: {
                args[2] = "isByte";
                break;
            }
            case 119: {
                args[2] = "isLong";
                break;
            }
            case 120: {
                args[2] = "isLongOrNullableLong";
                break;
            }
            case 121: {
                args[2] = "isShort";
                break;
            }
            case 122: {
                args[2] = "isFloat";
                break;
            }
            case 123: {
                args[2] = "isFloatOrNullableFloat";
                break;
            }
            case 124: {
                args[2] = "isDouble";
                break;
            }
            case 125: {
                args[2] = "isUByte";
                break;
            }
            case 126: {
                args[2] = "isUShort";
                break;
            }
            case 127: {
                args[2] = "isUInt";
                break;
            }
            case 128: {
                args[2] = "isULong";
                break;
            }
            case 129: {
                args[2] = "isUByteArray";
                break;
            }
            case 130: {
                args[2] = "isUShortArray";
                break;
            }
            case 131: {
                args[2] = "isUIntArray";
                break;
            }
            case 132: {
                args[2] = "isULongArray";
                break;
            }
            case 133: {
                args[2] = "isUnsignedArrayType";
                break;
            }
            case 134: {
                args[2] = "isDoubleOrNullableDouble";
                break;
            }
            case 135:
            case 136: {
                args[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            }
            case 137: {
                args[2] = "isNothing";
                break;
            }
            case 138: {
                args[2] = "isNullableNothing";
                break;
            }
            case 139: {
                args[2] = "isNothingOrNullableNothing";
                break;
            }
            case 140: {
                args[2] = "isAnyOrNullableAny";
                break;
            }
            case 141: {
                args[2] = "isNullableAny";
                break;
            }
            case 142: {
                args[2] = "isDefaultBound";
                break;
            }
            case 143: {
                args[2] = "isUnit";
                break;
            }
            case 144: {
                args[2] = "mayReturnNonUnitValue";
                break;
            }
            case 145: {
                args[2] = "isUnitOrNullableUnit";
                break;
            }
            case 146: {
                args[2] = "isBooleanOrSubtype";
                break;
            }
            case 147: {
                args[2] = "isMemberOfAny";
                break;
            }
            case 148:
            case 149: {
                args[2] = "isEnum";
                break;
            }
            case 150:
            case 151: {
                args[2] = "isComparable";
                break;
            }
            case 152: {
                args[2] = "isCollectionOrNullableCollection";
                break;
            }
            case 153: {
                args[2] = "isListOrNullableList";
                break;
            }
            case 154: {
                args[2] = "isSetOrNullableSet";
                break;
            }
            case 155: {
                args[2] = "isMapOrNullableMap";
                break;
            }
            case 156: {
                args[2] = "isIterableOrNullableIterable";
                break;
            }
            case 157: {
                args[2] = "isThrowableOrNullableThrowable";
                break;
            }
            case 158: {
                args[2] = "isThrowable";
                break;
            }
            case 159: {
                args[2] = "isKClass";
                break;
            }
            case 160: {
                args[2] = "isNonPrimitiveArray";
                break;
            }
            case 161: {
                args[2] = "isCloneable";
                break;
            }
            case 162: {
                args[2] = "isDeprecated";
                break;
            }
            case 163: {
                args[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 3,  4,  5,  6,  7,  8,  11,  13,  15,  
                 18,  19,  20,  21,  22,  23,  24,  25,  
                 26,  27,  28,  29,  30,  31,  32,  33,  
                 34,  35,  36,  37,  38,  39,  40,  41,  
                 42,  43,  44,  45,  46,  48,  49,  50,  
                 51,  52,  53,  55,  56,  57,  58,  59,  
                 60,  61,  62,  63,  64,  65,  66,  67,  
                 69,  70,  71,  75,  82,  85,  87,  88 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 3,  4,  5,  6,  7,  8,  11,  13,  15,  
                 18,  19,  20,  21,  22,  23,  24,  25,  
                 26,  27,  28,  29,  30,  31,  32,  33,  
                 34,  35,  36,  37,  38,  39,  40,  41,  
                 42,  43,  44,  45,  46,  48,  49,  50,  
                 51,  52,  53,  55,  56,  57,  58,  59,  
                 60,  61,  62,  63,  64,  65,  66,  67,  
                 69,  70,  71,  75,  82,  85,  87,  88 -> new IllegalStateException(format2);
        };
    }
    
    private static class Primitives
    {
        public final Map<PrimitiveType, SimpleType> primitiveTypeToArrayKotlinType;
        public final Map<KotlinType, SimpleType> primitiveKotlinTypeToKotlinArrayType;
        public final Map<SimpleType, SimpleType> kotlinArrayTypeToPrimitiveKotlinType;
        
        private Primitives(@NotNull final Map<PrimitiveType, SimpleType> primitiveTypeToArrayKotlinType, @NotNull final Map<KotlinType, SimpleType> primitiveKotlinTypeToKotlinArrayType, @NotNull final Map<SimpleType, SimpleType> kotlinArrayTypeToPrimitiveKotlinType) {
            if (primitiveTypeToArrayKotlinType == null) {
                $$$reportNull$$$0(0);
            }
            if (primitiveKotlinTypeToKotlinArrayType == null) {
                $$$reportNull$$$0(1);
            }
            if (kotlinArrayTypeToPrimitiveKotlinType == null) {
                $$$reportNull$$$0(2);
            }
            this.primitiveTypeToArrayKotlinType = primitiveTypeToArrayKotlinType;
            this.primitiveKotlinTypeToKotlinArrayType = primitiveKotlinTypeToKotlinArrayType;
            this.kotlinArrayTypeToPrimitiveKotlinType = kotlinArrayTypeToPrimitiveKotlinType;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "primitiveTypeToArrayKotlinType";
                    break;
                }
                case 1: {
                    args[0] = "primitiveKotlinTypeToKotlinArrayType";
                    break;
                }
                case 2: {
                    args[0] = "xyz.jpenilla.announcerplus.lib.kotlinArrayTypeToPrimitiveKotlinType";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            args[2] = "<init>";
            throw new IllegalArgumentException(String.format(format, args));
        }
    }
}
