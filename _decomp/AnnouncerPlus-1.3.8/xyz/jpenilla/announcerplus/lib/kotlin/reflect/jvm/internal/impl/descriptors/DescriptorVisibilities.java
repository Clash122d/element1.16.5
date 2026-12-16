// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Iterator;
import java.util.HashMap;
import java.util.ServiceLoader;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.SuperCallReceiverValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public class DescriptorVisibilities
{
    @NotNull
    public static final DescriptorVisibility PRIVATE;
    @NotNull
    public static final DescriptorVisibility PRIVATE_TO_THIS;
    @NotNull
    public static final DescriptorVisibility PROTECTED;
    @NotNull
    public static final DescriptorVisibility INTERNAL;
    @NotNull
    public static final DescriptorVisibility PUBLIC;
    @NotNull
    public static final DescriptorVisibility LOCAL;
    @NotNull
    public static final DescriptorVisibility INHERITED;
    @NotNull
    public static final DescriptorVisibility INVISIBLE_FAKE;
    @NotNull
    public static final DescriptorVisibility UNKNOWN;
    public static final Set<DescriptorVisibility> INVISIBLE_FROM_OTHER_MODULES;
    private static final Map<DescriptorVisibility, Integer> ORDERED_VISIBILITIES;
    public static final DescriptorVisibility DEFAULT_VISIBILITY;
    private static final ReceiverValue IRRELEVANT_RECEIVER;
    public static final ReceiverValue ALWAYS_SUITABLE_RECEIVER;
    @Deprecated
    public static final ReceiverValue FALSE_IF_PROTECTED;
    @NotNull
    private static final ModuleVisibilityHelper MODULE_VISIBILITY_HELPER;
    @NotNull
    private static final Map<Visibility, DescriptorVisibility> visibilitiesMapping;
    
    public static boolean isVisibleIgnoringReceiver(@NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
        if (what == null) {
            $$$reportNull$$$0(2);
        }
        if (from == null) {
            $$$reportNull$$$0(3);
        }
        return findInvisibleMember(DescriptorVisibilities.ALWAYS_SUITABLE_RECEIVER, what, from, useSpecialRulesForPrivateSealedConstructors) == null;
    }
    
    public static boolean inSameFile(@NotNull final DeclarationDescriptor what, @NotNull final DeclarationDescriptor from) {
        if (what == null) {
            $$$reportNull$$$0(6);
        }
        if (from == null) {
            $$$reportNull$$$0(7);
        }
        final SourceFile fromContainingFile = DescriptorUtils.getContainingSourceFile(from);
        return fromContainingFile != SourceFile.NO_SOURCE_FILE && fromContainingFile.equals(DescriptorUtils.getContainingSourceFile(what));
    }
    
    @Nullable
    public static DeclarationDescriptorWithVisibility findInvisibleMember(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
        if (what == null) {
            $$$reportNull$$$0(8);
        }
        if (from == null) {
            $$$reportNull$$$0(9);
        }
        for (DeclarationDescriptorWithVisibility parent = (DeclarationDescriptorWithVisibility)what.getOriginal(); parent != null && parent.getVisibility() != DescriptorVisibilities.LOCAL; parent = DescriptorUtils.getParentOfType(parent, DeclarationDescriptorWithVisibility.class)) {
            if (!parent.getVisibility().isVisible(receiver, parent, from, useSpecialRulesForPrivateSealedConstructors)) {
                return parent;
            }
        }
        if (what instanceof TypeAliasConstructorDescriptor) {
            final DeclarationDescriptorWithVisibility invisibleUnderlying = findInvisibleMember(receiver, ((TypeAliasConstructorDescriptor)what).getUnderlyingConstructorDescriptor(), from, useSpecialRulesForPrivateSealedConstructors);
            if (invisibleUnderlying != null) {
                return invisibleUnderlying;
            }
        }
        return null;
    }
    
    @Nullable
    public static Integer compare(@NotNull final DescriptorVisibility first, @NotNull final DescriptorVisibility second) {
        if (first == null) {
            $$$reportNull$$$0(12);
        }
        if (second == null) {
            $$$reportNull$$$0(13);
        }
        final Integer result = first.compareTo(second);
        if (result != null) {
            return result;
        }
        final Integer oppositeResult = second.compareTo(first);
        if (oppositeResult != null) {
            return -oppositeResult;
        }
        return null;
    }
    
    public static boolean isPrivate(@NotNull final DescriptorVisibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(14);
        }
        return visibility == DescriptorVisibilities.PRIVATE || visibility == DescriptorVisibilities.PRIVATE_TO_THIS;
    }
    
    private static void recordVisibilityMapping(final DescriptorVisibility visibility) {
        DescriptorVisibilities.visibilitiesMapping.put(visibility.getDelegate(), visibility);
    }
    
    @NotNull
    public static DescriptorVisibility toDescriptorVisibility(@NotNull final Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(15);
        }
        final DescriptorVisibility correspondingVisibility = DescriptorVisibilities.visibilitiesMapping.get(visibility);
        if (correspondingVisibility == null) {
            throw new IllegalArgumentException("Inapplicable visibility: " + visibility);
        }
        final DescriptorVisibility descriptorVisibility = correspondingVisibility;
        if (descriptorVisibility == null) {
            $$$reportNull$$$0(16);
        }
        return descriptorVisibility;
    }
    
    static {
        PRIVATE = new DelegatedDescriptorVisibility(Visibilities.Private.INSTANCE) {
            private boolean hasContainingSourceFile(@NotNull final DeclarationDescriptor descriptor) {
                if (descriptor == null) {
                    $$$reportNull$$$0(0);
                }
                return DescriptorUtils.getContainingSourceFile(descriptor) != SourceFile.NO_SOURCE_FILE;
            }
            
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(1);
                }
                if (from == null) {
                    $$$reportNull$$$0(2);
                }
                if (DescriptorUtils.isTopLevelDeclaration(what) && this.hasContainingSourceFile(from)) {
                    return DescriptorVisibilities.inSameFile(what, from);
                }
                if (what instanceof ConstructorDescriptor) {
                    final ClassifierDescriptorWithTypeParameters classDescriptor = ((ConstructorDescriptor)what).getContainingDeclaration();
                    if (useSpecialRulesForPrivateSealedConstructors && DescriptorUtils.isSealedClass(classDescriptor) && DescriptorUtils.isTopLevelDeclaration(classDescriptor) && from instanceof ConstructorDescriptor && DescriptorUtils.isTopLevelDeclaration(from.getContainingDeclaration()) && DescriptorVisibilities.inSameFile(what, from)) {
                        return true;
                    }
                }
                DeclarationDescriptor parent = what;
                while (parent != null) {
                    parent = parent.getContainingDeclaration();
                    if ((parent instanceof ClassDescriptor && !DescriptorUtils.isCompanionObject(parent)) || parent instanceof PackageFragmentDescriptor) {
                        break;
                    }
                }
                if (parent == null) {
                    return false;
                }
                for (DeclarationDescriptor fromParent = from; fromParent != null; fromParent = fromParent.getContainingDeclaration()) {
                    if (parent == fromParent) {
                        return true;
                    }
                    if (fromParent instanceof PackageFragmentDescriptor) {
                        return parent instanceof PackageFragmentDescriptor && ((PackageFragmentDescriptor)parent).getFqName().equals(((PackageFragmentDescriptor)fromParent).getFqName()) && DescriptorUtils.areInSameModule(fromParent, parent);
                    }
                }
                return false;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "descriptor";
                        break;
                    }
                    case 1: {
                        args[0] = "what";
                        break;
                    }
                    case 2: {
                        args[0] = "from";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
                switch (n) {
                    default: {
                        args[2] = "hasContainingSourceFile";
                        break;
                    }
                    case 1:
                    case 2: {
                        args[2] = "isVisible";
                        break;
                    }
                }
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        PRIVATE_TO_THIS = new DelegatedDescriptorVisibility(Visibilities.PrivateToThis.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue thisObject, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                if (DescriptorVisibilities.PRIVATE.isVisible(thisObject, what, from, useSpecialRulesForPrivateSealedConstructors)) {
                    if (thisObject == DescriptorVisibilities.ALWAYS_SUITABLE_RECEIVER) {
                        return true;
                    }
                    if (thisObject == DescriptorVisibilities.IRRELEVANT_RECEIVER) {
                        return false;
                    }
                    final DeclarationDescriptor classDescriptor = DescriptorUtils.getParentOfType(what, ClassDescriptor.class);
                    if (classDescriptor != null && thisObject instanceof ThisClassReceiver) {
                        return ((ThisClassReceiver)thisObject).getClassDescriptor().getOriginal().equals(classDescriptor.getOriginal());
                    }
                }
                return false;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "what";
                        break;
                    }
                    case 1: {
                        args[0] = "from";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
                args[2] = "isVisible";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        PROTECTED = new DelegatedDescriptorVisibility(Visibilities.Protected.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                final ClassDescriptor givenDescriptorContainingClass = DescriptorUtils.getParentOfType(what, ClassDescriptor.class);
                final ClassDescriptor fromClass = DescriptorUtils.getParentOfType(from, ClassDescriptor.class, false);
                if (fromClass == null) {
                    return false;
                }
                if (givenDescriptorContainingClass != null && DescriptorUtils.isCompanionObject(givenDescriptorContainingClass)) {
                    final ClassDescriptor companionOwner = DescriptorUtils.getParentOfType(givenDescriptorContainingClass, ClassDescriptor.class);
                    if (companionOwner != null && DescriptorUtils.isSubclass(fromClass, companionOwner)) {
                        return true;
                    }
                }
                final DeclarationDescriptorWithVisibility whatDeclaration = DescriptorUtils.unwrapFakeOverrideToAnyDeclaration(what);
                final ClassDescriptor classDescriptor = DescriptorUtils.getParentOfType(whatDeclaration, ClassDescriptor.class);
                return classDescriptor != null && ((DescriptorUtils.isSubclass(fromClass, classDescriptor) && this.doesReceiverFitForProtectedVisibility(receiver, whatDeclaration, fromClass)) || this.isVisible(receiver, what, fromClass.getContainingDeclaration(), useSpecialRulesForPrivateSealedConstructors));
            }
            
            private boolean doesReceiverFitForProtectedVisibility(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility whatDeclaration, @NotNull final ClassDescriptor fromClass) {
                if (whatDeclaration == null) {
                    $$$reportNull$$$0(2);
                }
                if (fromClass == null) {
                    $$$reportNull$$$0(3);
                }
                if (receiver == DescriptorVisibilities.FALSE_IF_PROTECTED) {
                    return false;
                }
                if (!(whatDeclaration instanceof CallableMemberDescriptor)) {
                    return true;
                }
                if (whatDeclaration instanceof ConstructorDescriptor) {
                    return true;
                }
                if (receiver == DescriptorVisibilities.ALWAYS_SUITABLE_RECEIVER) {
                    return true;
                }
                if (receiver == DescriptorVisibilities.IRRELEVANT_RECEIVER || receiver == null) {
                    return false;
                }
                final KotlinType actualReceiverType = (receiver instanceof SuperCallReceiverValue) ? ((SuperCallReceiverValue)receiver).getThisType() : receiver.getType();
                return DescriptorUtils.isSubtypeOfClass(actualReceiverType, fromClass) || DynamicTypesKt.isDynamic(actualReceiverType);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "what";
                        break;
                    }
                    case 1: {
                        args[0] = "from";
                        break;
                    }
                    case 2: {
                        args[0] = "whatDeclaration";
                        break;
                    }
                    case 3: {
                        args[0] = "fromClass";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
                switch (n) {
                    default: {
                        args[2] = "isVisible";
                        break;
                    }
                    case 2:
                    case 3: {
                        args[2] = "doesReceiverFitForProtectedVisibility";
                        break;
                    }
                }
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        INTERNAL = new DelegatedDescriptorVisibility(Visibilities.Internal.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                final ModuleDescriptor whatModule = DescriptorUtils.getContainingModule(what);
                final ModuleDescriptor fromModule = DescriptorUtils.getContainingModule(from);
                return fromModule.shouldSeeInternalsOf(whatModule) && DescriptorVisibilities.MODULE_VISIBILITY_HELPER.isInFriendModule(what, from);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "what";
                        break;
                    }
                    case 1: {
                        args[0] = "from";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
                args[2] = "isVisible";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        PUBLIC = new DelegatedDescriptorVisibility(Visibilities.Public.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return true;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "what";
                        break;
                    }
                    case 1: {
                        args[0] = "from";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
                args[2] = "isVisible";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        LOCAL = new DelegatedDescriptorVisibility(Visibilities.Local.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "what";
                        break;
                    }
                    case 1: {
                        args[0] = "from";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
                args[2] = "isVisible";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        INHERITED = new DelegatedDescriptorVisibility(Visibilities.Inherited.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                throw new IllegalStateException("Visibility is unknown yet");
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "what";
                        break;
                    }
                    case 1: {
                        args[0] = "from";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
                args[2] = "isVisible";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        INVISIBLE_FAKE = new DelegatedDescriptorVisibility(Visibilities.InvisibleFake.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return false;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "what";
                        break;
                    }
                    case 1: {
                        args[0] = "from";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
                args[2] = "isVisible";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        UNKNOWN = new DelegatedDescriptorVisibility(Visibilities.Unknown.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return false;
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "what";
                        break;
                    }
                    case 1: {
                        args[0] = "from";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
                args[2] = "isVisible";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        INVISIBLE_FROM_OTHER_MODULES = Collections.unmodifiableSet((Set<? extends DescriptorVisibility>)SetsKt__SetsKt.setOf((T[])new DescriptorVisibility[] { DescriptorVisibilities.PRIVATE, DescriptorVisibilities.PRIVATE_TO_THIS, DescriptorVisibilities.INTERNAL, DescriptorVisibilities.LOCAL }));
        final Map<DescriptorVisibility, Integer> visibilities = (Map<DescriptorVisibility, Integer>)CollectionsKt.newHashMapWithExpectedSize(4);
        visibilities.put(DescriptorVisibilities.PRIVATE_TO_THIS, 0);
        visibilities.put(DescriptorVisibilities.PRIVATE, 0);
        visibilities.put(DescriptorVisibilities.INTERNAL, 1);
        visibilities.put(DescriptorVisibilities.PROTECTED, 1);
        visibilities.put(DescriptorVisibilities.PUBLIC, 2);
        ORDERED_VISIBILITIES = Collections.unmodifiableMap((Map<? extends DescriptorVisibility, ? extends Integer>)visibilities);
        DEFAULT_VISIBILITY = DescriptorVisibilities.PUBLIC;
        IRRELEVANT_RECEIVER = new ReceiverValue() {
            @NotNull
            @Override
            public KotlinType getType() {
                throw new IllegalStateException("This method should not be called");
            }
        };
        ALWAYS_SUITABLE_RECEIVER = new ReceiverValue() {
            @NotNull
            @Override
            public KotlinType getType() {
                throw new IllegalStateException("This method should not be called");
            }
        };
        FALSE_IF_PROTECTED = new ReceiverValue() {
            @NotNull
            @Override
            public KotlinType getType() {
                throw new IllegalStateException("This method should not be called");
            }
        };
        final Iterator<ModuleVisibilityHelper> iterator = ServiceLoader.load(ModuleVisibilityHelper.class, ModuleVisibilityHelper.class.getClassLoader()).iterator();
        MODULE_VISIBILITY_HELPER = (iterator.hasNext() ? iterator.next() : ModuleVisibilityHelper.EMPTY.INSTANCE);
        visibilitiesMapping = new HashMap<Visibility, DescriptorVisibility>();
        recordVisibilityMapping(DescriptorVisibilities.PRIVATE);
        recordVisibilityMapping(DescriptorVisibilities.PRIVATE_TO_THIS);
        recordVisibilityMapping(DescriptorVisibilities.PROTECTED);
        recordVisibilityMapping(DescriptorVisibilities.INTERNAL);
        recordVisibilityMapping(DescriptorVisibilities.PUBLIC);
        recordVisibilityMapping(DescriptorVisibilities.LOCAL);
        recordVisibilityMapping(DescriptorVisibilities.INHERITED);
        recordVisibilityMapping(DescriptorVisibilities.INVISIBLE_FAKE);
        recordVisibilityMapping(DescriptorVisibilities.UNKNOWN);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 16 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "what";
                break;
            }
            case 1:
            case 3:
            case 5:
            case 7:
            case 9: {
                args[0] = "from";
                break;
            }
            case 10:
            case 12: {
                args[0] = "first";
                break;
            }
            case 11:
            case 13: {
                args[0] = "second";
                break;
            }
            case 14:
            case 15: {
                args[0] = "visibility";
                break;
            }
            case 16: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                break;
            }
            case 16: {
                args[1] = "toDescriptorVisibility";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "isVisible";
                break;
            }
            case 2:
            case 3: {
                args[2] = "isVisibleIgnoringReceiver";
                break;
            }
            case 4:
            case 5: {
                args[2] = "isVisibleWithAnyReceiver";
                break;
            }
            case 6:
            case 7: {
                args[2] = "inSameFile";
                break;
            }
            case 8:
            case 9: {
                args[2] = "findInvisibleMember";
                break;
            }
            case 10:
            case 11: {
                args[2] = "compareLocal";
                break;
            }
            case 12:
            case 13: {
                args[2] = "compare";
                break;
            }
            case 14: {
                args[2] = "isPrivate";
                break;
            }
            case 15: {
                args[2] = "toDescriptorVisibility";
                break;
            }
            case 16: {
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 16 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 16 -> new IllegalStateException(format2);
        };
    }
}
