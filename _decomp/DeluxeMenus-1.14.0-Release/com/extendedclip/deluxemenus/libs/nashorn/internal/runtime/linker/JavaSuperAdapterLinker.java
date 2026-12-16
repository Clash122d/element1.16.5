// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import jdk.dynalink.Namespace;
import jdk.dynalink.linker.support.Lookup;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import jdk.dynalink.linker.GuardingDynamicLinker;
import jdk.dynalink.CallSiteDescriptor;
import jdk.dynalink.StandardNamespace;
import jdk.dynalink.StandardOperation;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkerServices;
import jdk.dynalink.linker.LinkRequest;
import jdk.dynalink.beans.BeansLinker;
import jdk.dynalink.Operation;
import java.lang.invoke.MethodHandle;
import jdk.dynalink.linker.TypeBasedGuardingDynamicLinker;

final class JavaSuperAdapterLinker implements TypeBasedGuardingDynamicLinker
{
    private static final MethodHandle ADD_PREFIX_TO_METHOD_NAME;
    private static final MethodHandle BIND_DYNAMIC_METHOD;
    private static final MethodHandle GET_ADAPTER;
    private static final MethodHandle IS_ADAPTER_OF_CLASS;
    private static final Operation GET_METHOD;
    private final BeansLinker beansLinker;
    
    JavaSuperAdapterLinker(final BeansLinker beansLinker) {
        this.beansLinker = beansLinker;
    }
    
    @Override
    public boolean canLinkType(final Class<?> type) {
        return type == JavaSuperAdapter.class;
    }
    
    @Override
    public GuardedInvocation getGuardedInvocation(final LinkRequest linkRequest, final LinkerServices linkerServices) throws Exception {
        final Object objSuperAdapter = linkRequest.getReceiver();
        if (!(objSuperAdapter instanceof JavaSuperAdapter)) {
            return null;
        }
        final CallSiteDescriptor descriptor = linkRequest.getCallSiteDescriptor();
        if (!NashornCallSiteDescriptor.contains(descriptor, StandardOperation.GET, StandardNamespace.METHOD)) {
            return null;
        }
        final Object adapter = ((JavaSuperAdapter)objSuperAdapter).getAdapter();
        final Object[] args = linkRequest.getArguments();
        args[0] = adapter;
        final MethodType type = descriptor.getMethodType();
        final Class<?> adapterClass = adapter.getClass();
        final String name = NashornCallSiteDescriptor.getOperand(descriptor);
        final Operation newOp = (name == null) ? JavaSuperAdapterLinker.GET_METHOD : JavaSuperAdapterLinker.GET_METHOD.named("super$" + name);
        final CallSiteDescriptor newDescriptor = new CallSiteDescriptor(NashornCallSiteDescriptor.getLookupInternal(descriptor), newOp, type.changeParameterType(0, adapterClass));
        final GuardedInvocation guardedInv = NashornBeansLinker.getGuardedInvocation(this.beansLinker, linkRequest.replaceArguments(newDescriptor, args), linkerServices);
        assert guardedInv != null;
        final MethodHandle guard = JavaSuperAdapterLinker.IS_ADAPTER_OF_CLASS.bindTo(adapterClass);
        final MethodHandle invocation = guardedInv.getInvocation();
        final MethodType invType = invocation.type();
        final MethodHandle typedBinder = JavaSuperAdapterLinker.BIND_DYNAMIC_METHOD.asType(MethodType.methodType(Object.class, invType.returnType(), invType.parameterType(0)));
        final MethodHandle droppingBinder = MethodHandles.dropArguments(typedBinder, 2, invType.parameterList().subList(1, invType.parameterCount()));
        final MethodHandle bindingInvocation = MethodHandles.foldArguments(droppingBinder, invocation);
        final MethodHandle typedGetAdapter = asFilterType(JavaSuperAdapterLinker.GET_ADAPTER, 0, invType, type);
        MethodHandle adaptedInvocation;
        if (name != null) {
            adaptedInvocation = MethodHandles.filterArguments(bindingInvocation, 0, typedGetAdapter);
        }
        else {
            final MethodHandle typedAddPrefix = asFilterType(JavaSuperAdapterLinker.ADD_PREFIX_TO_METHOD_NAME, 1, invType, type);
            adaptedInvocation = MethodHandles.filterArguments(bindingInvocation, 0, typedGetAdapter, typedAddPrefix);
        }
        return guardedInv.replaceMethods(adaptedInvocation, guard).asType(descriptor);
    }
    
    private static MethodHandle asFilterType(final MethodHandle filter, final int pos, final MethodType targetType, final MethodType sourceType) {
        return filter.asType(MethodType.methodType(targetType.parameterType(pos), sourceType.parameterType(pos)));
    }
    
    private static Object addPrefixToMethodName(final Object name) {
        return "super$".concat(String.valueOf(name));
    }
    
    private static Object bindDynamicMethod(final Object dynamicMethod, final Object boundThis) {
        return (dynamicMethod == ScriptRuntime.UNDEFINED) ? ScriptRuntime.UNDEFINED : Bootstrap.bindCallable(dynamicMethod, boundThis, null);
    }
    
    private static boolean isAdapterOfClass(final Class<?> clazz, final Object obj) {
        return obj instanceof JavaSuperAdapter && clazz == ((JavaSuperAdapter)obj).getAdapter().getClass();
    }
    
    static {
        final Lookup lookup = new Lookup(MethodHandles.lookup());
        ADD_PREFIX_TO_METHOD_NAME = lookup.findOwnStatic("addPrefixToMethodName", Object.class, Object.class);
        BIND_DYNAMIC_METHOD = lookup.findOwnStatic("bindDynamicMethod", Object.class, Object.class, Object.class);
        GET_ADAPTER = lookup.findVirtual(JavaSuperAdapter.class, "getAdapter", MethodType.methodType(Object.class));
        IS_ADAPTER_OF_CLASS = lookup.findOwnStatic("isAdapterOfClass", Boolean.TYPE, Class.class, Object.class);
        GET_METHOD = StandardOperation.GET.withNamespace(StandardNamespace.METHOD);
    }
}
