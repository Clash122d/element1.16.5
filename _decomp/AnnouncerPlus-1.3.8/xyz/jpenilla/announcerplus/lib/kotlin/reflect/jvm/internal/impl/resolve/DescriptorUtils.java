// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import java.util.LinkedHashSet;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public class DescriptorUtils
{
    public static final FqName JVM_NAME;
    
    private DescriptorUtils() {
    }
    
    @Nullable
    public static ReceiverParameterDescriptor getDispatchReceiverParameterIfNeeded(@NotNull final DeclarationDescriptor containingDeclaration) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (containingDeclaration instanceof ClassDescriptor) {
            final ClassDescriptor classDescriptor = (ClassDescriptor)containingDeclaration;
            return classDescriptor.getThisAsReceiverParameter();
        }
        return null;
    }
    
    public static boolean isLocal(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(1);
        }
        for (DeclarationDescriptor current = descriptor; current != null; current = current.getContainingDeclaration()) {
            if (isAnonymousObject(current) || isDescriptorWithLocalVisibility(current)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isDescriptorWithLocalVisibility(final DeclarationDescriptor current) {
        return current instanceof DeclarationDescriptorWithVisibility && ((DeclarationDescriptorWithVisibility)current).getVisibility() == DescriptorVisibilities.LOCAL;
    }
    
    @NotNull
    public static FqNameUnsafe getFqName(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(2);
        }
        final FqName safe = getFqNameSafeIfPossible(descriptor);
        return (safe != null) ? safe.toUnsafe() : getFqNameUnsafe(descriptor);
    }
    
    @NotNull
    public static FqName getFqNameSafe(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(3);
        }
        final FqName safe = getFqNameSafeIfPossible(descriptor);
        final FqName fqName = (safe != null) ? safe : getFqNameUnsafe(descriptor).toSafe();
        if (fqName == null) {
            $$$reportNull$$$0(4);
        }
        return fqName;
    }
    
    @Nullable
    private static FqName getFqNameSafeIfPossible(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(5);
        }
        if (descriptor instanceof ModuleDescriptor || ErrorUtils.isError(descriptor)) {
            return FqName.ROOT;
        }
        if (descriptor instanceof PackageViewDescriptor) {
            return ((PackageViewDescriptor)descriptor).getFqName();
        }
        if (descriptor instanceof PackageFragmentDescriptor) {
            return ((PackageFragmentDescriptor)descriptor).getFqName();
        }
        return null;
    }
    
    @NotNull
    private static FqNameUnsafe getFqNameUnsafe(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(6);
        }
        final DeclarationDescriptor containingDeclaration = descriptor.getContainingDeclaration();
        assert containingDeclaration != null : "Not package/module descriptor doesn't have containing declaration: " + descriptor;
        final FqNameUnsafe child = getFqName(containingDeclaration).child(descriptor.getName());
        if (child == null) {
            $$$reportNull$$$0(7);
        }
        return child;
    }
    
    public static boolean isTopLevelDeclaration(@Nullable final DeclarationDescriptor descriptor) {
        return descriptor != null && descriptor.getContainingDeclaration() instanceof PackageFragmentDescriptor;
    }
    
    public static boolean areInSameModule(@NotNull final DeclarationDescriptor first, @NotNull final DeclarationDescriptor second) {
        if (first == null) {
            $$$reportNull$$$0(16);
        }
        if (second == null) {
            $$$reportNull$$$0(17);
        }
        return getContainingModule(first).equals(getContainingModule(second));
    }
    
    @Nullable
    public static <D extends DeclarationDescriptor> D getParentOfType(@Nullable final DeclarationDescriptor descriptor, @NotNull final Class<D> aClass) {
        if (aClass == null) {
            $$$reportNull$$$0(18);
        }
        return getParentOfType(descriptor, aClass, true);
    }
    
    @Nullable
    public static <D extends DeclarationDescriptor> D getParentOfType(@Nullable DeclarationDescriptor descriptor, @NotNull final Class<D> aClass, final boolean strict) {
        if (aClass == null) {
            $$$reportNull$$$0(19);
        }
        if (descriptor == null) {
            return null;
        }
        if (strict) {
            descriptor = descriptor.getContainingDeclaration();
        }
        while (descriptor != null) {
            if (aClass.isInstance(descriptor)) {
                return (D)descriptor;
            }
            descriptor = descriptor.getContainingDeclaration();
        }
        return null;
    }
    
    @Nullable
    public static ModuleDescriptor getContainingModuleOrNull(@NotNull final KotlinType kotlinType) {
        if (kotlinType == null) {
            $$$reportNull$$$0(20);
        }
        final ClassifierDescriptor descriptor = kotlinType.getConstructor().getDeclarationDescriptor();
        if (descriptor == null) {
            return null;
        }
        return getContainingModuleOrNull(descriptor);
    }
    
    @NotNull
    public static ModuleDescriptor getContainingModule(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(21);
        }
        final ModuleDescriptor module = getContainingModuleOrNull(descriptor);
        assert module != null : "Descriptor without a containing module: " + descriptor;
        final ModuleDescriptor moduleDescriptor = module;
        if (moduleDescriptor == null) {
            $$$reportNull$$$0(22);
        }
        return moduleDescriptor;
    }
    
    @Nullable
    public static ModuleDescriptor getContainingModuleOrNull(@NotNull DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(23);
        }
        while (descriptor != null) {
            if (descriptor instanceof ModuleDescriptor) {
                return (ModuleDescriptor)descriptor;
            }
            if (descriptor instanceof PackageViewDescriptor) {
                return ((PackageViewDescriptor)descriptor).getModule();
            }
            descriptor = descriptor.getContainingDeclaration();
        }
        return null;
    }
    
    public static boolean isDirectSubclass(@NotNull final ClassDescriptor subClass, @NotNull final ClassDescriptor superClass) {
        if (subClass == null) {
            $$$reportNull$$$0(26);
        }
        if (superClass == null) {
            $$$reportNull$$$0(27);
        }
        for (final KotlinType superType : subClass.getTypeConstructor().getSupertypes()) {
            if (isSameClass(superType, superClass.getOriginal())) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isSubclass(@NotNull final ClassDescriptor subClass, @NotNull final ClassDescriptor superClass) {
        if (subClass == null) {
            $$$reportNull$$$0(28);
        }
        if (superClass == null) {
            $$$reportNull$$$0(29);
        }
        return isSubtypeOfClass(subClass.getDefaultType(), superClass.getOriginal());
    }
    
    private static boolean isSameClass(@NotNull final KotlinType type, @NotNull final DeclarationDescriptor other) {
        if (type == null) {
            $$$reportNull$$$0(30);
        }
        if (other == null) {
            $$$reportNull$$$0(31);
        }
        final DeclarationDescriptor descriptor = type.getConstructor().getDeclarationDescriptor();
        if (descriptor != null) {
            final DeclarationDescriptor originalDescriptor = descriptor.getOriginal();
            if (originalDescriptor instanceof ClassifierDescriptor && other instanceof ClassifierDescriptor && ((ClassifierDescriptor)other).getTypeConstructor().equals(((ClassifierDescriptor)originalDescriptor).getTypeConstructor())) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isSubtypeOfClass(@NotNull final KotlinType type, @NotNull final DeclarationDescriptor superClass) {
        if (type == null) {
            $$$reportNull$$$0(32);
        }
        if (superClass == null) {
            $$$reportNull$$$0(33);
        }
        if (isSameClass(type, superClass)) {
            return true;
        }
        for (final KotlinType superType : type.getConstructor().getSupertypes()) {
            if (isSubtypeOfClass(superType, superClass)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isCompanionObject(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.OBJECT) && ((ClassDescriptor)descriptor).isCompanionObject();
    }
    
    public static boolean isSealedClass(@Nullable final DeclarationDescriptor descriptor) {
        return (isKindOf(descriptor, ClassKind.CLASS) || isKindOf(descriptor, ClassKind.INTERFACE)) && ((ClassDescriptor)descriptor).getModality() == Modality.SEALED;
    }
    
    public static boolean isAnonymousObject(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(34);
        }
        return isClass(descriptor) && descriptor.getName().equals(SpecialNames.NO_NAME_PROVIDED);
    }
    
    public static boolean isEnumEntry(@NotNull final DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(36);
        }
        return isKindOf(descriptor, ClassKind.ENUM_ENTRY);
    }
    
    public static boolean isEnumClass(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.ENUM_CLASS);
    }
    
    public static boolean isAnnotationClass(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.ANNOTATION_CLASS);
    }
    
    public static boolean isInterface(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.INTERFACE);
    }
    
    public static boolean isClass(@Nullable final DeclarationDescriptor descriptor) {
        return isKindOf(descriptor, ClassKind.CLASS);
    }
    
    public static boolean isClassOrEnumClass(@Nullable final DeclarationDescriptor descriptor) {
        return isClass(descriptor) || isEnumClass(descriptor);
    }
    
    private static boolean isKindOf(@Nullable final DeclarationDescriptor descriptor, @NotNull final ClassKind classKind) {
        if (classKind == null) {
            $$$reportNull$$$0(37);
        }
        return descriptor instanceof ClassDescriptor && ((ClassDescriptor)descriptor).getKind() == classKind;
    }
    
    @Nullable
    public static ClassDescriptor getSuperClassDescriptor(@NotNull final ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            $$$reportNull$$$0(44);
        }
        final Collection<KotlinType> superclassTypes = classDescriptor.getTypeConstructor().getSupertypes();
        for (final KotlinType type : superclassTypes) {
            final ClassDescriptor superClassDescriptor = getClassDescriptorForType(type);
            if (superClassDescriptor.getKind() != ClassKind.INTERFACE) {
                return superClassDescriptor;
            }
        }
        return null;
    }
    
    @NotNull
    public static ClassDescriptor getClassDescriptorForType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(45);
        }
        return getClassDescriptorForTypeConstructor(type.getConstructor());
    }
    
    @NotNull
    public static ClassDescriptor getClassDescriptorForTypeConstructor(@NotNull final TypeConstructor typeConstructor) {
        if (typeConstructor == null) {
            $$$reportNull$$$0(46);
        }
        final ClassifierDescriptor descriptor = typeConstructor.getDeclarationDescriptor();
        assert descriptor instanceof ClassDescriptor : "Classifier descriptor of a type should be of type ClassDescriptor: " + typeConstructor;
        final ClassDescriptor classDescriptor = (ClassDescriptor)descriptor;
        if (classDescriptor == null) {
            $$$reportNull$$$0(47);
        }
        return classDescriptor;
    }
    
    @NotNull
    public static DescriptorVisibility getDefaultConstructorVisibility(@NotNull final ClassDescriptor classDescriptor, final boolean freedomForSealedInterfacesSupported) {
        if (classDescriptor == null) {
            $$$reportNull$$$0(48);
        }
        final ClassKind classKind = classDescriptor.getKind();
        if (classKind == ClassKind.ENUM_CLASS || classKind.isSingleton()) {
            final DescriptorVisibility private1 = DescriptorVisibilities.PRIVATE;
            if (private1 == null) {
                $$$reportNull$$$0(49);
            }
            return private1;
        }
        if (isSealedClass(classDescriptor)) {
            if (freedomForSealedInterfacesSupported) {
                final DescriptorVisibility protected1 = DescriptorVisibilities.PROTECTED;
                if (protected1 == null) {
                    $$$reportNull$$$0(50);
                }
                return protected1;
            }
            final DescriptorVisibility private2 = DescriptorVisibilities.PRIVATE;
            if (private2 == null) {
                $$$reportNull$$$0(51);
            }
            return private2;
        }
        else {
            if (isAnonymousObject(classDescriptor)) {
                final DescriptorVisibility default_VISIBILITY = DescriptorVisibilities.DEFAULT_VISIBILITY;
                if (default_VISIBILITY == null) {
                    $$$reportNull$$$0(52);
                }
                return default_VISIBILITY;
            }
            assert classKind == ClassKind.ANNOTATION_CLASS;
            final DescriptorVisibility public1 = DescriptorVisibilities.PUBLIC;
            if (public1 == null) {
                $$$reportNull$$$0(53);
            }
            return public1;
        }
    }
    
    @NotNull
    public static <D extends CallableMemberDescriptor> D unwrapFakeOverride(@NotNull D descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(59);
        }
        while (descriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            final Collection<? extends CallableMemberDescriptor> overridden = descriptor.getOverriddenDescriptors();
            if (overridden.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + descriptor);
            }
            descriptor = (D)overridden.iterator().next();
        }
        final CallableMemberDescriptor callableMemberDescriptor = descriptor;
        if (callableMemberDescriptor == null) {
            $$$reportNull$$$0(60);
        }
        return (D)callableMemberDescriptor;
    }
    
    @NotNull
    public static <D extends DeclarationDescriptorWithVisibility> D unwrapFakeOverrideToAnyDeclaration(@NotNull final D descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(64);
        }
        if (descriptor instanceof CallableMemberDescriptor) {
            return unwrapFakeOverride(descriptor);
        }
        if (descriptor == null) {
            $$$reportNull$$$0(65);
        }
        return descriptor;
    }
    
    public static boolean shouldRecordInitializerForProperty(@NotNull final VariableDescriptor variable, @NotNull final KotlinType type) {
        if (variable == null) {
            $$$reportNull$$$0(66);
        }
        if (type == null) {
            $$$reportNull$$$0(67);
        }
        if (variable.isVar() || KotlinTypeKt.isError(type)) {
            return false;
        }
        if (TypeUtils.acceptsNullable(type)) {
            return true;
        }
        final KotlinBuiltIns builtIns = DescriptorUtilsKt.getBuiltIns(variable);
        if (!KotlinBuiltIns.isPrimitiveType(type) && !KotlinTypeChecker.DEFAULT.equalTypes(builtIns.getStringType(), type) && !KotlinTypeChecker.DEFAULT.equalTypes(builtIns.getNumber().getDefaultType(), type) && !KotlinTypeChecker.DEFAULT.equalTypes(builtIns.getAnyType(), type)) {
            final UnsignedTypes instance = UnsignedTypes.INSTANCE;
            if (!UnsignedTypes.isUnsignedType(type)) {
                return false;
            }
        }
        return true;
    }
    
    @NotNull
    public static <D extends CallableDescriptor> Set<D> getAllOverriddenDescriptors(@NotNull final D f) {
        if (f == null) {
            $$$reportNull$$$0(71);
        }
        final Set<D> result = new LinkedHashSet<D>();
        collectAllOverriddenDescriptors(f.getOriginal(), (Set<CallableDescriptor>)result);
        final Set<D> set = result;
        if (set == null) {
            $$$reportNull$$$0(72);
        }
        return set;
    }
    
    private static <D extends CallableDescriptor> void collectAllOverriddenDescriptors(@NotNull final D current, @NotNull final Set<D> result) {
        if (current == null) {
            $$$reportNull$$$0(73);
        }
        if (result == null) {
            $$$reportNull$$$0(74);
        }
        if (result.contains(current)) {
            return;
        }
        for (final CallableDescriptor callableDescriptor : current.getOriginal().getOverriddenDescriptors()) {
            final D descriptor = (D)callableDescriptor.getOriginal();
            collectAllOverriddenDescriptors(descriptor, (Set<CallableDescriptor>)result);
            result.add(descriptor);
        }
    }
    
    @NotNull
    public static SourceFile getContainingSourceFile(@NotNull DeclarationDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(82);
        }
        if (descriptor instanceof PropertySetterDescriptor) {
            descriptor = ((PropertySetterDescriptor)descriptor).getCorrespondingProperty();
        }
        if (descriptor instanceof DeclarationDescriptorWithSource) {
            final SourceFile containingFile = ((DeclarationDescriptorWithSource)descriptor).getSource().getContainingFile();
            if (containingFile == null) {
                $$$reportNull$$$0(83);
            }
            return containingFile;
        }
        final SourceFile no_SOURCE_FILE = SourceFile.NO_SOURCE_FILE;
        if (no_SOURCE_FILE == null) {
            $$$reportNull$$$0(84);
        }
        return no_SOURCE_FILE;
    }
    
    static {
        JVM_NAME = new FqName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 4,  7,  9,  10,  12,  22,  40,  42,  43,  
                 47,  49,  50,  51,  52,  53,  60,  62,  
                 63,  65,  72,  76,  83,  84,  86,  89,  
                 94,  96 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97: {
                args[0] = "descriptor";
                break;
            }
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            }
            case 16: {
                args[0] = "first";
                break;
            }
            case 17: {
                args[0] = "second";
                break;
            }
            case 18:
            case 19: {
                args[0] = "aClass";
                break;
            }
            case 20: {
                args[0] = "xyz.jpenilla.announcerplus.lib.kotlinType";
                break;
            }
            case 25: {
                args[0] = "declarationDescriptor";
                break;
            }
            case 26:
            case 28: {
                args[0] = "subClass";
                break;
            }
            case 27:
            case 29:
            case 33: {
                args[0] = "superClass";
                break;
            }
            case 30:
            case 32:
            case 45:
            case 67: {
                args[0] = "type";
                break;
            }
            case 31: {
                args[0] = "other";
                break;
            }
            case 37: {
                args[0] = "classKind";
                break;
            }
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case 77:
            case 78: {
                args[0] = "classDescriptor";
                break;
            }
            case 46: {
                args[0] = "typeConstructor";
                break;
            }
            case 55: {
                args[0] = "innerClassName";
                break;
            }
            case 56: {
                args[0] = "location";
                break;
            }
            case 66: {
                args[0] = "variable";
                break;
            }
            case 71: {
                args[0] = "f";
                break;
            }
            case 73: {
                args[0] = "current";
                break;
            }
            case 74: {
                args[0] = "result";
                break;
            }
            case 75: {
                args[0] = "memberDescriptor";
                break;
            }
            case 79:
            case 80:
            case 81: {
                args[0] = "annotated";
                break;
            }
            case 85:
            case 87:
            case 90:
            case 92: {
                args[0] = "scope";
                break;
            }
            case 88:
            case 91:
            case 93: {
                args[0] = "name";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            }
            case 4: {
                args[1] = "getFqNameSafe";
                break;
            }
            case 7: {
                args[1] = "getFqNameUnsafe";
                break;
            }
            case 9:
            case 10: {
                args[1] = "getFqNameFromTopLevelClass";
                break;
            }
            case 12: {
                args[1] = "getClassIdForNonLocalClass";
                break;
            }
            case 22: {
                args[1] = "getContainingModule";
                break;
            }
            case 40: {
                args[1] = "getSuperclassDescriptors";
                break;
            }
            case 42:
            case 43: {
                args[1] = "getSuperClassType";
                break;
            }
            case 47: {
                args[1] = "getClassDescriptorForTypeConstructor";
                break;
            }
            case 49:
            case 50:
            case 51:
            case 52:
            case 53: {
                args[1] = "getDefaultConstructorVisibility";
                break;
            }
            case 60: {
                args[1] = "unwrapFakeOverride";
                break;
            }
            case 62:
            case 63: {
                args[1] = "unwrapSubstitutionOverride";
                break;
            }
            case 65: {
                args[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            }
            case 72: {
                args[1] = "getAllOverriddenDescriptors";
                break;
            }
            case 76: {
                args[1] = "getAllOverriddenDeclarations";
                break;
            }
            case 83:
            case 84: {
                args[1] = "getContainingSourceFile";
                break;
            }
            case 86: {
                args[1] = "getAllDescriptors";
                break;
            }
            case 89: {
                args[1] = "getFunctionByName";
                break;
            }
            case 94: {
                args[1] = "getPropertyByName";
                break;
            }
            case 96: {
                args[1] = "getDirectMember";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "getDispatchReceiverParameterIfNeeded";
                break;
            }
            case 1: {
                args[2] = "isLocal";
                break;
            }
            case 2: {
                args[2] = "getFqName";
                break;
            }
            case 3: {
                args[2] = "getFqNameSafe";
                break;
            }
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96: {
                break;
            }
            case 5: {
                args[2] = "getFqNameSafeIfPossible";
                break;
            }
            case 6: {
                args[2] = "getFqNameUnsafe";
                break;
            }
            case 8: {
                args[2] = "getFqNameFromTopLevelClass";
                break;
            }
            case 11: {
                args[2] = "getClassIdForNonLocalClass";
                break;
            }
            case 13: {
                args[2] = "isExtension";
                break;
            }
            case 14: {
                args[2] = "isOverride";
                break;
            }
            case 15: {
                args[2] = "isStaticDeclaration";
                break;
            }
            case 16:
            case 17: {
                args[2] = "areInSameModule";
                break;
            }
            case 18:
            case 19: {
                args[2] = "getParentOfType";
                break;
            }
            case 20:
            case 23: {
                args[2] = "getContainingModuleOrNull";
                break;
            }
            case 21: {
                args[2] = "getContainingModule";
                break;
            }
            case 24: {
                args[2] = "getContainingClass";
                break;
            }
            case 25: {
                args[2] = "isAncestor";
                break;
            }
            case 26:
            case 27: {
                args[2] = "isDirectSubclass";
                break;
            }
            case 28:
            case 29: {
                args[2] = "isSubclass";
                break;
            }
            case 30:
            case 31: {
                args[2] = "isSameClass";
                break;
            }
            case 32:
            case 33: {
                args[2] = "isSubtypeOfClass";
                break;
            }
            case 34: {
                args[2] = "isAnonymousObject";
                break;
            }
            case 35: {
                args[2] = "isAnonymousFunction";
                break;
            }
            case 36: {
                args[2] = "isEnumEntry";
                break;
            }
            case 37: {
                args[2] = "isKindOf";
                break;
            }
            case 38: {
                args[2] = "hasAbstractMembers";
                break;
            }
            case 39: {
                args[2] = "getSuperclassDescriptors";
                break;
            }
            case 41: {
                args[2] = "getSuperClassType";
                break;
            }
            case 44: {
                args[2] = "getSuperClassDescriptor";
                break;
            }
            case 45: {
                args[2] = "getClassDescriptorForType";
                break;
            }
            case 46: {
                args[2] = "getClassDescriptorForTypeConstructor";
                break;
            }
            case 48: {
                args[2] = "getDefaultConstructorVisibility";
                break;
            }
            case 54:
            case 55:
            case 56: {
                args[2] = "getInnerClassByName";
                break;
            }
            case 57: {
                args[2] = "isStaticNestedClass";
                break;
            }
            case 58: {
                args[2] = "isTopLevelOrInnerClass";
                break;
            }
            case 59: {
                args[2] = "unwrapFakeOverride";
                break;
            }
            case 61: {
                args[2] = "unwrapSubstitutionOverride";
                break;
            }
            case 64: {
                args[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            }
            case 66:
            case 67: {
                args[2] = "shouldRecordInitializerForProperty";
                break;
            }
            case 68: {
                args[2] = "classCanHaveAbstractFakeOverride";
                break;
            }
            case 69: {
                args[2] = "classCanHaveAbstractDeclaration";
                break;
            }
            case 70: {
                args[2] = "classCanHaveOpenMembers";
                break;
            }
            case 71: {
                args[2] = "getAllOverriddenDescriptors";
                break;
            }
            case 73:
            case 74: {
                args[2] = "collectAllOverriddenDescriptors";
                break;
            }
            case 75: {
                args[2] = "getAllOverriddenDeclarations";
                break;
            }
            case 77: {
                args[2] = "isSingletonOrAnonymousObject";
                break;
            }
            case 78: {
                args[2] = "canHaveDeclaredConstructors";
                break;
            }
            case 79: {
                args[2] = "getJvmName";
                break;
            }
            case 80: {
                args[2] = "findJvmNameAnnotation";
                break;
            }
            case 81: {
                args[2] = "hasJvmNameAnnotation";
                break;
            }
            case 82: {
                args[2] = "getContainingSourceFile";
                break;
            }
            case 85: {
                args[2] = "getAllDescriptors";
                break;
            }
            case 87:
            case 88: {
                args[2] = "getFunctionByName";
                break;
            }
            case 90:
            case 91: {
                args[2] = "getFunctionByNameOrNull";
                break;
            }
            case 92:
            case 93: {
                args[2] = "getPropertyByName";
                break;
            }
            case 95: {
                args[2] = "getDirectMember";
                break;
            }
            case 97: {
                args[2] = "isMethodOfAny";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  7,  9,  10,  12,  22,  40,  42,  43,  
                 47,  49,  50,  51,  52,  53,  60,  62,  
                 63,  65,  72,  76,  83,  84,  86,  89,  
                 94,  96 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 4,  7,  9,  10,  12,  22,  40,  42,  43,  
                 47,  49,  50,  51,  52,  53,  60,  62,  
                 63,  65,  72,  76,  83,  84,  86,  89,  
                 94,  96 -> new IllegalStateException(format2);
        };
    }
}
