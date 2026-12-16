// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import jdk.dynalink.SecureLookupSupplier;
import java.util.function.Supplier;
import jdk.dynalink.linker.ConversionComparator;
import java.lang.invoke.MethodHandles;
import jdk.dynalink.Namespace;
import jdk.dynalink.StandardNamespace;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.options.Options;
import jdk.dynalink.linker.support.DefaultInternalObjectFilter;
import jdk.dynalink.linker.MethodHandleTransformer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.annotation.Annotation;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.ScriptUtils;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import jdk.dynalink.linker.support.SimpleLinkRequest;
import jdk.dynalink.CallSiteDescriptor;
import jdk.dynalink.StandardOperation;
import jdk.dynalink.NamedOperation;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ConsString;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkerServices;
import jdk.dynalink.linker.LinkRequest;
import jdk.dynalink.beans.BeansLinker;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import jdk.dynalink.Operation;
import jdk.dynalink.linker.GuardingDynamicLinker;

public class NashornBeansLinker implements GuardingDynamicLinker
{
    private static final boolean MIRROR_ALWAYS;
    private static final Operation GET_METHOD;
    private static final MethodType GET_METHOD_TYPE;
    private static final MethodHandle EXPORT_ARGUMENT;
    private static final MethodHandle IMPORT_RESULT;
    private static final MethodHandle FILTER_CONSSTRING;
    private static final ClassValue<String> FUNCTIONAL_IFACE_METHOD_NAME;
    private final BeansLinker beansLinker;
    
    NashornBeansLinker(final BeansLinker beansLinker) {
        this.beansLinker = beansLinker;
    }
    
    @Override
    public GuardedInvocation getGuardedInvocation(final LinkRequest linkRequest, final LinkerServices linkerServices) throws Exception {
        final Object self = linkRequest.getReceiver();
        final CallSiteDescriptor desc = linkRequest.getCallSiteDescriptor();
        if (self instanceof ConsString) {
            final Object[] arguments = linkRequest.getArguments();
            arguments[0] = "";
            final LinkRequest forgedLinkRequest = linkRequest.replaceArguments(desc, arguments);
            final GuardedInvocation invocation = getGuardedInvocation(this.beansLinker, forgedLinkRequest, linkerServices);
            return (invocation == null) ? null : invocation.filterArguments(0, NashornBeansLinker.FILTER_CONSSTRING);
        }
        if (self != null && NamedOperation.getBaseOperation(desc.getOperation()) == StandardOperation.CALL) {
            final String name = getFunctionalInterfaceMethodName(self.getClass());
            if (name != null) {
                final CallSiteDescriptor getMethodDesc = new CallSiteDescriptor(NashornCallSiteDescriptor.getLookupInternal(desc), NashornBeansLinker.GET_METHOD.named(name), NashornBeansLinker.GET_METHOD_TYPE);
                final GuardedInvocation getMethodInv = linkerServices.getGuardedInvocation(new SimpleLinkRequest(getMethodDesc, false, new Object[] { self }));
                Object method;
                try {
                    method = getMethodInv.getInvocation().invokeExact(self);
                }
                catch (final Exception | Error e) {
                    throw e;
                }
                catch (final Throwable t) {
                    throw new RuntimeException(t);
                }
                final Object[] args = linkRequest.getArguments();
                args[1] = args[0];
                args[0] = method;
                final MethodType callType = desc.getMethodType();
                final CallSiteDescriptor newDesc = desc.changeMethodType(desc.getMethodType().changeParameterType(0, (Class<?>)Object.class).changeParameterType(1, callType.parameterType(0)));
                final GuardedInvocation gi = getGuardedInvocation(this.beansLinker, linkRequest.replaceArguments(newDesc, args), new NashornBeansLinkerServices(linkerServices));
                final MethodHandle inv = gi.getInvocation().bindTo(method);
                final MethodHandle calleeToThis = Lookup.MH.dropArguments(inv, 1, callType.parameterType(1));
                return gi.replaceMethods(calleeToThis, gi.getGuard());
            }
        }
        return getGuardedInvocation(this.beansLinker, linkRequest, linkerServices);
    }
    
    public static GuardedInvocation getGuardedInvocation(final GuardingDynamicLinker delegateLinker, final LinkRequest linkRequest, final LinkerServices linkerServices) throws Exception {
        return delegateLinker.getGuardedInvocation(linkRequest, new NashornBeansLinkerServices(linkerServices));
    }
    
    private static Object exportArgument(final Object arg) {
        return exportArgument(arg, NashornBeansLinker.MIRROR_ALWAYS);
    }
    
    static Object exportArgument(final Object arg, final boolean mirrorAlways) {
        if (arg instanceof ConsString) {
            return arg.toString();
        }
        if (mirrorAlways && arg instanceof ScriptObject) {
            return ScriptUtils.wrap(arg);
        }
        return arg;
    }
    
    private static Object importResult(final Object arg) {
        return ScriptUtils.unwrap(arg);
    }
    
    private static Object consStringFilter(final Object arg) {
        return (arg instanceof ConsString) ? arg.toString() : arg;
    }
    
    private static String findFunctionalInterfaceMethodName(final Class<?> clazz) {
        if (clazz == null) {
            return null;
        }
        for (final Class<?> iface : clazz.getInterfaces()) {
            if (Context.isAccessibleClass(iface)) {
                if (iface.isAnnotationPresent(FunctionalInterface.class)) {
                    for (final Method m : iface.getMethods()) {
                        if (Modifier.isAbstract(m.getModifiers()) && !isOverridableObjectMethod(m)) {
                            return m.getName();
                        }
                    }
                }
            }
        }
        return findFunctionalInterfaceMethodName(clazz.getSuperclass());
    }
    
    private static boolean isOverridableObjectMethod(final Method m) {
        final String name = m.getName();
        switch (name) {
            case "equals": {
                if (m.getReturnType() == Boolean.TYPE) {
                    final Class<?>[] params = m.getParameterTypes();
                    return params.length == 1 && params[0] == Object.class;
                }
                return false;
            }
            case "hashCode": {
                return m.getReturnType() == Integer.TYPE && m.getParameterCount() == 0;
            }
            case "toString": {
                return m.getReturnType() == String.class && m.getParameterCount() == 0;
            }
            default: {
                return false;
            }
        }
    }
    
    static String getFunctionalInterfaceMethodName(final Class<?> clazz) {
        return NashornBeansLinker.FUNCTIONAL_IFACE_METHOD_NAME.get(clazz);
    }
    
    static MethodHandleTransformer createHiddenObjectFilter() {
        return new DefaultInternalObjectFilter(NashornBeansLinker.EXPORT_ARGUMENT, NashornBeansLinker.MIRROR_ALWAYS ? NashornBeansLinker.IMPORT_RESULT : null);
    }
    
    static {
        MIRROR_ALWAYS = Options.getBooleanProperty("nashorn.mirror.always", true);
        GET_METHOD = StandardOperation.GET.withNamespace(StandardNamespace.METHOD);
        GET_METHOD_TYPE = MethodType.methodType(Object.class, Object.class);
        final jdk.dynalink.linker.support.Lookup lookup = new jdk.dynalink.linker.support.Lookup(MethodHandles.lookup());
        EXPORT_ARGUMENT = lookup.findOwnStatic("exportArgument", Object.class, Object.class);
        IMPORT_RESULT = lookup.findOwnStatic("importResult", Object.class, Object.class);
        FILTER_CONSSTRING = lookup.findOwnStatic("consStringFilter", Object.class, Object.class);
        FUNCTIONAL_IFACE_METHOD_NAME = new ClassValue<String>() {
            @Override
            protected String computeValue(final Class<?> type) {
                return NashornBeansLinker.findFunctionalInterfaceMethodName(type);
            }
        };
    }
    
    private static class NashornBeansLinkerServices implements LinkerServices
    {
        private final LinkerServices linkerServices;
        
        NashornBeansLinkerServices(final LinkerServices linkerServices) {
            this.linkerServices = linkerServices;
        }
        
        @Override
        public MethodHandle asType(final MethodHandle handle, final MethodType fromType) {
            return this.linkerServices.asType(handle, fromType);
        }
        
        @Override
        public MethodHandle getTypeConverter(final Class<?> sourceType, final Class<?> targetType) {
            return this.linkerServices.getTypeConverter(sourceType, targetType);
        }
        
        @Override
        public boolean canConvert(final Class<?> from, final Class<?> to) {
            return this.linkerServices.canConvert(from, to);
        }
        
        @Override
        public GuardedInvocation getGuardedInvocation(final LinkRequest linkRequest) throws Exception {
            return this.linkerServices.getGuardedInvocation(linkRequest);
        }
        
        @Override
        public ConversionComparator.Comparison compareConversion(final Class<?> sourceType, final Class<?> targetType1, final Class<?> targetType2) {
            if (sourceType == ConsString.class) {
                if (String.class == targetType1 || CharSequence.class == targetType1) {
                    return ConversionComparator.Comparison.TYPE_1_BETTER;
                }
                if (String.class == targetType2 || CharSequence.class == targetType2) {
                    return ConversionComparator.Comparison.TYPE_2_BETTER;
                }
            }
            return this.linkerServices.compareConversion(sourceType, targetType1, targetType2);
        }
        
        @Override
        public MethodHandle filterInternalObjects(final MethodHandle target) {
            return this.linkerServices.filterInternalObjects(target);
        }
        
        @Override
        public <T> T getWithLookup(final Supplier<T> operation, final SecureLookupSupplier lookupSupplier) {
            return this.linkerServices.getWithLookup(operation, lookupSupplier);
        }
    }
}
