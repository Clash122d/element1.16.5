// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import java.util.LinkedHashSet;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;

public final class DescriptorResolverUtils
{
    @NotNull
    public static <D extends CallableMemberDescriptor> Collection<D> resolveOverridesForNonStaticMembers(@NotNull final Name name, @NotNull final Collection<D> membersFromSupertypes, @NotNull final Collection<D> membersFromCurrent, @NotNull final ClassDescriptor classDescriptor, @NotNull final ErrorReporter errorReporter, @NotNull final OverridingUtil overridingUtil) {
        if (name == null) {
            $$$reportNull$$$0(0);
        }
        if (membersFromSupertypes == null) {
            $$$reportNull$$$0(1);
        }
        if (membersFromCurrent == null) {
            $$$reportNull$$$0(2);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(3);
        }
        if (errorReporter == null) {
            $$$reportNull$$$0(4);
        }
        if (overridingUtil == null) {
            $$$reportNull$$$0(5);
        }
        return resolveOverrides(name, membersFromSupertypes, membersFromCurrent, classDescriptor, errorReporter, overridingUtil, false);
    }
    
    @NotNull
    public static <D extends CallableMemberDescriptor> Collection<D> resolveOverridesForStaticMembers(@NotNull final Name name, @NotNull final Collection<D> membersFromSupertypes, @NotNull final Collection<D> membersFromCurrent, @NotNull final ClassDescriptor classDescriptor, @NotNull final ErrorReporter errorReporter, @NotNull final OverridingUtil overridingUtil) {
        if (name == null) {
            $$$reportNull$$$0(6);
        }
        if (membersFromSupertypes == null) {
            $$$reportNull$$$0(7);
        }
        if (membersFromCurrent == null) {
            $$$reportNull$$$0(8);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(9);
        }
        if (errorReporter == null) {
            $$$reportNull$$$0(10);
        }
        if (overridingUtil == null) {
            $$$reportNull$$$0(11);
        }
        return resolveOverrides(name, membersFromSupertypes, membersFromCurrent, classDescriptor, errorReporter, overridingUtil, true);
    }
    
    @NotNull
    private static <D extends CallableMemberDescriptor> Collection<D> resolveOverrides(@NotNull final Name name, @NotNull final Collection<D> membersFromSupertypes, @NotNull final Collection<D> membersFromCurrent, @NotNull final ClassDescriptor classDescriptor, @NotNull final ErrorReporter errorReporter, @NotNull final OverridingUtil overridingUtil, final boolean isStaticContext) {
        if (name == null) {
            $$$reportNull$$$0(12);
        }
        if (membersFromSupertypes == null) {
            $$$reportNull$$$0(13);
        }
        if (membersFromCurrent == null) {
            $$$reportNull$$$0(14);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(15);
        }
        if (errorReporter == null) {
            $$$reportNull$$$0(16);
        }
        if (overridingUtil == null) {
            $$$reportNull$$$0(17);
        }
        final Set<D> result = new LinkedHashSet<D>();
        overridingUtil.generateOverridesInFunctionGroup(name, membersFromSupertypes, membersFromCurrent, classDescriptor, new NonReportingOverrideStrategy() {
            @Override
            public void addFakeOverride(@NotNull final CallableMemberDescriptor fakeOverride) {
                if (fakeOverride == null) {
                    $$$reportNull$$$0(0);
                }
                OverridingUtil.resolveUnknownVisibilityForMember(fakeOverride, new Function1<CallableMemberDescriptor, Unit>() {
                    @Override
                    public Unit invoke(@NotNull final CallableMemberDescriptor descriptor) {
                        if (descriptor == null) {
                            $$$reportNull$$$0(0);
                        }
                        errorReporter.reportCannotInferVisibility(descriptor);
                        return Unit.INSTANCE;
                    }
                    
                    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
                    }
                });
                result.add(fakeOverride);
            }
            
            public void conflict(@NotNull final CallableMemberDescriptor fromSuper, @NotNull final CallableMemberDescriptor fromCurrent) {
                if (fromSuper == null) {
                    $$$reportNull$$$0(1);
                }
                if (fromCurrent == null) {
                    $$$reportNull$$$0(2);
                }
            }
            
            @Override
            public void setOverriddenDescriptors(@NotNull final CallableMemberDescriptor member, @NotNull final Collection<? extends CallableMemberDescriptor> overridden) {
                if (member == null) {
                    $$$reportNull$$$0(3);
                }
                if (overridden == null) {
                    $$$reportNull$$$0(4);
                }
                if (isStaticContext && member.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                    return;
                }
                super.setOverriddenDescriptors(member, overridden);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                final Object[] args = new Object[3];
                switch (n) {
                    default: {
                        args[0] = "fakeOverride";
                        break;
                    }
                    case 1: {
                        args[0] = "fromSuper";
                        break;
                    }
                    case 2: {
                        args[0] = "fromCurrent";
                        break;
                    }
                    case 3: {
                        args[0] = "member";
                        break;
                    }
                    case 4: {
                        args[0] = "overridden";
                        break;
                    }
                }
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
                switch (n) {
                    default: {
                        args[2] = "addFakeOverride";
                        break;
                    }
                    case 1:
                    case 2: {
                        args[2] = "conflict";
                        break;
                    }
                    case 3:
                    case 4: {
                        args[2] = "setOverriddenDescriptors";
                        break;
                    }
                }
                throw new IllegalArgumentException(String.format(format, args));
            }
        });
        final Set<D> set = result;
        if (set == null) {
            $$$reportNull$$$0(18);
        }
        return set;
    }
    
    @Nullable
    public static ValueParameterDescriptor getAnnotationParameterByName(@NotNull final Name name, @NotNull final ClassDescriptor annotationClass) {
        if (name == null) {
            $$$reportNull$$$0(19);
        }
        if (annotationClass == null) {
            $$$reportNull$$$0(20);
        }
        final Collection<ClassConstructorDescriptor> constructors = annotationClass.getConstructors();
        if (constructors.size() != 1) {
            return null;
        }
        for (final ValueParameterDescriptor parameter : constructors.iterator().next().getValueParameters()) {
            if (parameter.getName().equals(name)) {
                return parameter;
            }
        }
        return null;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 18 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "name";
                break;
            }
            case 1:
            case 7:
            case 13: {
                args[0] = "membersFromSupertypes";
                break;
            }
            case 2:
            case 8:
            case 14: {
                args[0] = "membersFromCurrent";
                break;
            }
            case 3:
            case 9:
            case 15: {
                args[0] = "classDescriptor";
                break;
            }
            case 4:
            case 10:
            case 16: {
                args[0] = "errorReporter";
                break;
            }
            case 5:
            case 11:
            case 17: {
                args[0] = "overridingUtil";
                break;
            }
            case 18: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            }
            case 20: {
                args[0] = "annotationClass";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            }
            case 18: {
                args[1] = "resolveOverrides";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "resolveOverridesForNonStaticMembers";
                break;
            }
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11: {
                args[2] = "resolveOverridesForStaticMembers";
                break;
            }
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17: {
                args[2] = "resolveOverrides";
                break;
            }
            case 18: {
                break;
            }
            case 19:
            case 20: {
                args[2] = "getAnnotationParameterByName";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 18 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 18 -> new IllegalStateException(format2);
        };
    }
}
