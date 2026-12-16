// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DelegatedDescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;

public class JavaDescriptorVisibilities
{
    @NotNull
    public static final DescriptorVisibility PACKAGE_VISIBILITY;
    @NotNull
    public static final DescriptorVisibility PROTECTED_STATIC_VISIBILITY;
    @NotNull
    public static final DescriptorVisibility PROTECTED_AND_PACKAGE;
    @NotNull
    private static final Map<Visibility, DescriptorVisibility> visibilitiesMapping;
    
    private static boolean isVisibleForProtectedAndPackage(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from) {
        if (what == null) {
            $$$reportNull$$$0(0);
        }
        if (from == null) {
            $$$reportNull$$$0(1);
        }
        return areInSamePackage(DescriptorUtils.unwrapFakeOverrideToAnyDeclaration(what), from) || DescriptorVisibilities.PROTECTED.isVisible(receiver, what, from, false);
    }
    
    private static boolean areInSamePackage(@NotNull final DeclarationDescriptor first, @NotNull final DeclarationDescriptor second) {
        if (first == null) {
            $$$reportNull$$$0(2);
        }
        if (second == null) {
            $$$reportNull$$$0(3);
        }
        final PackageFragmentDescriptor whatPackage = DescriptorUtils.getParentOfType(first, PackageFragmentDescriptor.class, false);
        final PackageFragmentDescriptor fromPackage = DescriptorUtils.getParentOfType(second, PackageFragmentDescriptor.class, false);
        return fromPackage != null && whatPackage != null && whatPackage.getFqName().equals(fromPackage.getFqName());
    }
    
    private static void recordVisibilityMapping(final DescriptorVisibility visibility) {
        JavaDescriptorVisibilities.visibilitiesMapping.put(visibility.getDelegate(), visibility);
    }
    
    @NotNull
    public static DescriptorVisibility toDescriptorVisibility(@NotNull final Visibility visibility) {
        if (visibility == null) {
            $$$reportNull$$$0(4);
        }
        final DescriptorVisibility correspondingVisibility = JavaDescriptorVisibilities.visibilitiesMapping.get(visibility);
        if (correspondingVisibility == null) {
            final DescriptorVisibility descriptorVisibility = DescriptorVisibilities.toDescriptorVisibility(visibility);
            if (descriptorVisibility == null) {
                $$$reportNull$$$0(5);
            }
            return descriptorVisibility;
        }
        final DescriptorVisibility descriptorVisibility2 = correspondingVisibility;
        if (descriptorVisibility2 == null) {
            $$$reportNull$$$0(6);
        }
        return descriptorVisibility2;
    }
    
    static {
        PACKAGE_VISIBILITY = new DelegatedDescriptorVisibility(JavaVisibilities.PackageVisibility.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return areInSamePackage(what, from);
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
                        args[0] = "fromPackage";
                        break;
                    }
                    case 3: {
                        args[0] = "myPackage";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
                switch (n) {
                    default: {
                        args[2] = "isVisible";
                        break;
                    }
                    case 2:
                    case 3: {
                        args[2] = "visibleFromPackage";
                        break;
                    }
                }
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        PROTECTED_STATIC_VISIBILITY = new DelegatedDescriptorVisibility(JavaVisibilities.ProtectedStaticVisibility.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return isVisibleForProtectedAndPackage(receiver, what, from);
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
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
                args[2] = "isVisible";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        PROTECTED_AND_PACKAGE = new DelegatedDescriptorVisibility(JavaVisibilities.ProtectedAndPackage.INSTANCE) {
            @Override
            public boolean isVisible(@Nullable final ReceiverValue receiver, @NotNull final DeclarationDescriptorWithVisibility what, @NotNull final DeclarationDescriptor from, final boolean useSpecialRulesForPrivateSealedConstructors) {
                if (what == null) {
                    $$$reportNull$$$0(0);
                }
                if (from == null) {
                    $$$reportNull$$$0(1);
                }
                return isVisibleForProtectedAndPackage(receiver, what, from);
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
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
                args[2] = "isVisible";
                throw new IllegalArgumentException(String.format(format, args));
            }
        };
        visibilitiesMapping = new HashMap<Visibility, DescriptorVisibility>();
        recordVisibilityMapping(JavaDescriptorVisibilities.PACKAGE_VISIBILITY);
        recordVisibilityMapping(JavaDescriptorVisibilities.PROTECTED_STATIC_VISIBILITY);
        recordVisibilityMapping(JavaDescriptorVisibilities.PROTECTED_AND_PACKAGE);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 5,  6 -> 2;
        }];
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
                args[0] = "first";
                break;
            }
            case 3: {
                args[0] = "second";
                break;
            }
            case 4: {
                args[0] = "visibility";
                break;
            }
            case 5:
            case 6: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            }
            case 5:
            case 6: {
                args[1] = "toDescriptorVisibility";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "isVisibleForProtectedAndPackage";
                break;
            }
            case 2:
            case 3: {
                args[2] = "areInSamePackage";
                break;
            }
            case 4: {
                args[2] = "toDescriptorVisibility";
                break;
            }
            case 5:
            case 6: {
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 5,  6 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 5,  6 -> new IllegalStateException(format2);
        };
    }
}
