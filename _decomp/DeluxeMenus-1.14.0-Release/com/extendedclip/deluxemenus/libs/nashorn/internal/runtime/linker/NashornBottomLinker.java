// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import java.util.HashMap;
import jdk.dynalink.Operation;
import jdk.dynalink.NamedOperation;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import java.util.function.Supplier;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.UnwarrantedOptimismException;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types.Type;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAException;
import jdk.dynalink.beans.StaticClass;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import jdk.dynalink.CallSiteDescriptor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import jdk.dynalink.beans.BeansLinker;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkerServices;
import jdk.dynalink.linker.LinkRequest;
import java.util.Map;
import java.lang.invoke.MethodHandle;
import jdk.dynalink.linker.GuardingTypeConverterFactory;
import jdk.dynalink.linker.GuardingDynamicLinker;

final class NashornBottomLinker implements GuardingDynamicLinker, GuardingTypeConverterFactory
{
    private static final MethodHandle EMPTY_PROP_GETTER;
    private static final MethodHandle EMPTY_ELEM_GETTER;
    private static final MethodHandle EMPTY_PROP_SETTER;
    private static final MethodHandle EMPTY_ELEM_SETTER;
    private static final MethodHandle THROW_STRICT_PROPERTY_SETTER;
    private static final MethodHandle THROW_STRICT_PROPERTY_REMOVER;
    private static final MethodHandle THROW_OPTIMISTIC_UNDEFINED;
    private static final MethodHandle MISSING_PROPERTY_REMOVER;
    private static final MethodHandle IS_DYNAMIC_METHOD;
    private static final Map<Class<?>, MethodHandle> CONVERTERS;
    
    @Override
    public GuardedInvocation getGuardedInvocation(final LinkRequest linkRequest, final LinkerServices linkerServices) {
        final Object self = linkRequest.getReceiver();
        if (self == null) {
            return linkNull(linkRequest);
        }
        assert isExpectedObject(self) : "Couldn't link " + linkRequest.getCallSiteDescriptor() + " for " + self.getClass().getName();
        return linkBean(linkRequest, linkerServices);
    }
    
    private static GuardedInvocation linkBean(final LinkRequest linkRequest, final LinkerServices linkerServices) {
        final CallSiteDescriptor desc = linkRequest.getCallSiteDescriptor();
        final Object self = linkRequest.getReceiver();
        switch (NashornCallSiteDescriptor.getStandardOperation(desc)) {
            case NEW: {
                if (BeansLinker.isDynamicConstructor(self)) {
                    throw ECMAErrors.typeError("no.constructor.matches.args", ScriptRuntime.safeToString(self));
                }
                if (BeansLinker.isDynamicMethod(self)) {
                    throw ECMAErrors.typeError("method.not.constructor", ScriptRuntime.safeToString(self));
                }
                throw ECMAErrors.typeError("not.a.function", NashornCallSiteDescriptor.getFunctionErrorMessage(desc, self));
            }
            case CALL: {
                if (BeansLinker.isDynamicConstructor(self)) {
                    throw ECMAErrors.typeError("constructor.requires.new", ScriptRuntime.safeToString(self));
                }
                if (BeansLinker.isDynamicMethod(self)) {
                    throw ECMAErrors.typeError("no.method.matches.args", ScriptRuntime.safeToString(self));
                }
                throw ECMAErrors.typeError("not.a.function", NashornCallSiteDescriptor.getFunctionErrorMessage(desc, self));
            }
            default: {
                if (BeansLinker.isDynamicMethod(self)) {
                    return new GuardedInvocation(linkMissingBeanMember(linkRequest, linkerServices), NashornBottomLinker.IS_DYNAMIC_METHOD);
                }
                throw new AssertionError("unknown call type " + desc);
            }
        }
    }
    
    static MethodHandle linkMissingBeanMember(final LinkRequest linkRequest, final LinkerServices linkerServices) {
        final CallSiteDescriptor desc = linkRequest.getCallSiteDescriptor();
        final String operand = NashornCallSiteDescriptor.getOperand(desc);
        final boolean strict = NashornCallSiteDescriptor.isStrict(desc);
        switch (NashornCallSiteDescriptor.getStandardOperation(desc)) {
            case GET: {
                if (NashornCallSiteDescriptor.isOptimistic(desc)) {
                    return adaptThrower(MethodHandles.insertArguments(NashornBottomLinker.THROW_OPTIMISTIC_UNDEFINED, 0, NashornCallSiteDescriptor.getProgramPoint(desc)), desc);
                }
                if (operand != null) {
                    return getInvocation(NashornBottomLinker.EMPTY_PROP_GETTER, linkerServices, desc);
                }
                return getInvocation(NashornBottomLinker.EMPTY_ELEM_GETTER, linkerServices, desc);
            }
            case SET: {
                if (strict) {
                    return adaptThrower(bindOperand(NashornBottomLinker.THROW_STRICT_PROPERTY_SETTER, operand), desc);
                }
                if (operand != null) {
                    return getInvocation(NashornBottomLinker.EMPTY_PROP_SETTER, linkerServices, desc);
                }
                return getInvocation(NashornBottomLinker.EMPTY_ELEM_SETTER, linkerServices, desc);
            }
            case REMOVE: {
                if (strict) {
                    return adaptThrower(bindOperand(NashornBottomLinker.THROW_STRICT_PROPERTY_REMOVER, operand), desc);
                }
                return getInvocation(bindOperand(NashornBottomLinker.MISSING_PROPERTY_REMOVER, operand), linkerServices, desc);
            }
            default: {
                throw new AssertionError("unknown call type " + desc);
            }
        }
    }
    
    private static MethodHandle bindOperand(final MethodHandle handle, final String operand) {
        return (operand == null) ? handle : MethodHandles.insertArguments(handle, 1, operand);
    }
    
    private static MethodHandle adaptThrower(final MethodHandle handle, final CallSiteDescriptor desc) {
        final MethodType targetType = desc.getMethodType();
        final int paramCount = handle.type().parameterCount();
        return MethodHandles.dropArguments(handle, paramCount, targetType.parameterList().subList(paramCount, targetType.parameterCount())).asType(targetType);
    }
    
    private static void throwStrictPropertySetter(final Object self, final Object name) {
        throw createTypeError(self, name, "cant.set.property");
    }
    
    private static boolean throwStrictPropertyRemover(final Object self, final Object name) {
        if (isNonConfigurableProperty(self, name)) {
            throw createTypeError(self, name, "cant.delete.property");
        }
        return true;
    }
    
    private static boolean missingPropertyRemover(final Object self, final Object name) {
        return !isNonConfigurableProperty(self, name);
    }
    
    private static boolean isNonConfigurableProperty(final Object self, final Object name) {
        if (self instanceof StaticClass) {
            final Class<?> clazz = ((StaticClass)self).getRepresentedClass();
            return BeansLinker.getReadableStaticPropertyNames(clazz).contains(name) || BeansLinker.getWritableStaticPropertyNames(clazz).contains(name) || BeansLinker.getStaticMethodNames(clazz).contains(name);
        }
        final Class<?> clazz = self.getClass();
        return BeansLinker.getReadableInstancePropertyNames(clazz).contains(name) || BeansLinker.getWritableInstancePropertyNames(clazz).contains(name) || BeansLinker.getInstanceMethodNames(clazz).contains(name);
    }
    
    private static ECMAException createTypeError(final Object self, final Object name, final String msg) {
        return ECMAErrors.typeError(msg, String.valueOf(name), ScriptRuntime.safeToString(self));
    }
    
    private static Object throwOptimisticUndefined(final int programPoint) {
        throw new UnwarrantedOptimismException(ScriptRuntime.UNDEFINED, programPoint, Type.OBJECT);
    }
    
    @Override
    public GuardedInvocation convertToType(final Class<?> sourceType, final Class<?> targetType, final Supplier<MethodHandles.Lookup> lookupSupplier) {
        final GuardedInvocation gi = convertToTypeNoCast(targetType);
        return (gi == null) ? null : gi.asType(Lookup.MH.type(targetType, sourceType));
    }
    
    private static GuardedInvocation convertToTypeNoCast(final Class<?> targetType) {
        final MethodHandle mh = NashornBottomLinker.CONVERTERS.get(targetType);
        if (mh != null) {
            return new GuardedInvocation(mh);
        }
        return null;
    }
    
    private static MethodHandle getInvocation(final MethodHandle handle, final LinkerServices linkerServices, final CallSiteDescriptor desc) {
        return linkerServices.asTypeLosslessReturn(handle, desc.getMethodType());
    }
    
    private static boolean isExpectedObject(final Object obj) {
        return !NashornLinker.canLinkTypeStatic(obj.getClass());
    }
    
    private static GuardedInvocation linkNull(final LinkRequest linkRequest) {
        final CallSiteDescriptor desc = linkRequest.getCallSiteDescriptor();
        switch (NashornCallSiteDescriptor.getStandardOperation(desc)) {
            case NEW:
            case CALL: {
                throw ECMAErrors.typeError("not.a.function", "null");
            }
            case GET: {
                throw ECMAErrors.typeError(NashornCallSiteDescriptor.isMethodFirstOperation(desc) ? "no.such.function" : "cant.get.property", getArgument(linkRequest), "null");
            }
            case SET: {
                throw ECMAErrors.typeError("cant.set.property", getArgument(linkRequest), "null");
            }
            case REMOVE: {
                throw ECMAErrors.typeError("cant.delete.property", getArgument(linkRequest), "null");
            }
            default: {
                throw new AssertionError("unknown call type " + desc);
            }
        }
    }
    
    private static String getArgument(final LinkRequest linkRequest) {
        final Operation op = linkRequest.getCallSiteDescriptor().getOperation();
        if (op instanceof NamedOperation) {
            return ((NamedOperation)op).getName().toString();
        }
        return ScriptRuntime.safeToString(linkRequest.getArguments()[1]);
    }
    
    static {
        EMPTY_PROP_GETTER = Lookup.MH.dropArguments(Lookup.MH.constant(Object.class, ScriptRuntime.UNDEFINED), 0, Object.class);
        EMPTY_ELEM_GETTER = Lookup.MH.dropArguments(NashornBottomLinker.EMPTY_PROP_GETTER, 0, Object.class);
        EMPTY_PROP_SETTER = Lookup.MH.asType(NashornBottomLinker.EMPTY_ELEM_GETTER, NashornBottomLinker.EMPTY_ELEM_GETTER.type().changeReturnType((Class<?>)Void.TYPE));
        EMPTY_ELEM_SETTER = Lookup.MH.dropArguments(NashornBottomLinker.EMPTY_PROP_SETTER, 0, Object.class);
        final jdk.dynalink.linker.support.Lookup lookup = new jdk.dynalink.linker.support.Lookup(MethodHandles.lookup());
        THROW_STRICT_PROPERTY_SETTER = lookup.findOwnStatic("throwStrictPropertySetter", Void.TYPE, Object.class, Object.class);
        THROW_STRICT_PROPERTY_REMOVER = lookup.findOwnStatic("throwStrictPropertyRemover", Boolean.TYPE, Object.class, Object.class);
        THROW_OPTIMISTIC_UNDEFINED = lookup.findOwnStatic("throwOptimisticUndefined", Object.class, Integer.TYPE);
        MISSING_PROPERTY_REMOVER = lookup.findOwnStatic("missingPropertyRemover", Boolean.TYPE, Object.class, Object.class);
        IS_DYNAMIC_METHOD = lookup.findStatic(BeansLinker.class, "isDynamicMethod", MethodType.methodType(Boolean.TYPE, Object.class));
        (CONVERTERS = new HashMap<Class<?>, MethodHandle>()).put(Boolean.TYPE, JSType.TO_BOOLEAN.methodHandle());
        NashornBottomLinker.CONVERTERS.put(Double.TYPE, JSType.TO_NUMBER.methodHandle());
        NashornBottomLinker.CONVERTERS.put(Integer.TYPE, JSType.TO_INTEGER.methodHandle());
        NashornBottomLinker.CONVERTERS.put(Long.TYPE, JSType.TO_LONG.methodHandle());
        NashornBottomLinker.CONVERTERS.put(String.class, JSType.TO_STRING.methodHandle());
    }
}
