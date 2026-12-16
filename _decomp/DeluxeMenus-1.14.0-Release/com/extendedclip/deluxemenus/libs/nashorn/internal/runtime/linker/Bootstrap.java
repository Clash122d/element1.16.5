// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.MethodHandleFactory;
import jdk.dynalink.linker.LinkRequest;
import jdk.dynalink.linker.support.TypeUtilities;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkerServices;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAException;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.JSObject;
import jdk.dynalink.beans.StaticClass;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import jdk.dynalink.linker.TypeBasedGuardingDynamicLinker;
import jdk.dynalink.CallSiteDescriptor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.OptimisticReturnFilters;
import jdk.dynalink.DynamicLinkerFactory;
import jdk.dynalink.DynamicLinker;
import java.util.Collections;
import java.util.List;
import jdk.dynalink.linker.GuardingDynamicLinker;
import jdk.dynalink.beans.BeansLinker;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.MethodHandleFunctionality;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.CompilerConstants;

public final class Bootstrap
{
    public static final CompilerConstants.Call BOOTSTRAP;
    private static final MethodHandleFunctionality MH;
    private static final MethodHandle VOID_TO_OBJECT;
    private static final BeansLinker beansLinker;
    private static final GuardingDynamicLinker[] prioritizedLinkers;
    private static final GuardingDynamicLinker[] fallbackLinkers;
    
    private Bootstrap() {
    }
    
    public static List<GuardingDynamicLinker> getExposedLinkers() {
        final NashornBeansLinker nbl = new NashornBeansLinker(new BeansLinker());
        final JSObjectLinker linker = new JSObjectLinker(nbl);
        return (List<GuardingDynamicLinker>)Collections.singletonList(linker);
    }
    
    public static DynamicLinker createDynamicLinker(final ClassLoader appLoader, final int unstableRelinkThreshold) {
        final DynamicLinkerFactory factory = new DynamicLinkerFactory();
        factory.setPrioritizedLinkers(Bootstrap.prioritizedLinkers);
        factory.setFallbackLinkers(Bootstrap.fallbackLinkers);
        factory.setSyncOnRelink(true);
        factory.setPrelinkTransformer((inv, request, linkerServices) -> {
            final CallSiteDescriptor desc = request.getCallSiteDescriptor();
            return OptimisticReturnFilters.filterOptimisticReturnValue(inv, desc).asType(linkerServices, desc.getMethodType());
        });
        factory.setAutoConversionStrategy(Bootstrap::unboxReturnType);
        factory.setInternalObjectsFilter(NashornBeansLinker.createHiddenObjectFilter());
        factory.setUnstableRelinkThreshold(unstableRelinkThreshold);
        factory.setClassLoader(appLoader);
        return factory.createLinker();
    }
    
    public static TypeBasedGuardingDynamicLinker getBeanLinkerForClass(final Class<?> clazz) {
        return Bootstrap.beansLinker.getLinkerForClass(clazz);
    }
    
    public static boolean isCallable(final Object obj) {
        return obj != ScriptRuntime.UNDEFINED && obj != null && (obj instanceof ScriptFunction || isJSObjectFunction(obj) || BeansLinker.isDynamicMethod(obj) || obj instanceof BoundCallable || isFunctionalInterfaceObject(obj) || obj instanceof StaticClass);
    }
    
    public static boolean isStrictCallable(final Object callable) {
        if (callable instanceof ScriptFunction) {
            return ((ScriptFunction)callable).isStrict();
        }
        if (isJSObjectFunction(callable)) {
            return ((JSObject)callable).isStrictFunction();
        }
        if (callable instanceof BoundCallable) {
            return isStrictCallable(((BoundCallable)callable).getCallable());
        }
        if (BeansLinker.isDynamicMethod(callable) || callable instanceof StaticClass || isFunctionalInterfaceObject(callable)) {
            return false;
        }
        throw notFunction(callable);
    }
    
    private static ECMAException notFunction(final Object obj) {
        return ECMAErrors.typeError("not.a.function", ScriptRuntime.safeToString(obj));
    }
    
    private static boolean isJSObjectFunction(final Object obj) {
        return obj instanceof JSObject && ((JSObject)obj).isFunction();
    }
    
    public static boolean isDynamicMethod(final Object obj) {
        return BeansLinker.isDynamicMethod((obj instanceof BoundCallable) ? ((BoundCallable)obj).getCallable() : obj);
    }
    
    public static boolean isFunctionalInterfaceObject(final Object obj) {
        return !JSType.isPrimitive(obj) && NashornBeansLinker.getFunctionalInterfaceMethodName(obj.getClass()) != null;
    }
    
    public static CallSite bootstrap(final MethodHandles.Lookup lookup, final String opDesc, final MethodType type, final int flags) {
        return Context.getDynamicLinker(lookup.lookupClass()).link(LinkerCallSite.newLinkerCallSite(lookup, opDesc, type, flags));
    }
    
    public static MethodHandle createDynamicInvoker(final String name, final int flags, final Class<?> rtype, final Class<?>... ptypes) {
        return bootstrap(MethodHandles.publicLookup(), name, MethodType.methodType(rtype, ptypes), flags).dynamicInvoker();
    }
    
    public static MethodHandle createDynamicCallInvoker(final Class<?> rtype, final Class<?>... ptypes) {
        return createDynamicInvoker("", 8, rtype, ptypes);
    }
    
    public static MethodHandle createDynamicInvoker(final String name, final int flags, final MethodType type) {
        return bootstrap(MethodHandles.publicLookup(), name, type, flags).dynamicInvoker();
    }
    
    public static Object bindCallable(final Object callable, final Object boundThis, final Object[] boundArgs) {
        if (callable instanceof ScriptFunction) {
            return ((ScriptFunction)callable).createBound(boundThis, boundArgs);
        }
        if (callable instanceof BoundCallable) {
            return ((BoundCallable)callable).bind(boundArgs);
        }
        if (isCallable(callable)) {
            return new BoundCallable(callable, boundThis, boundArgs);
        }
        throw notFunction(callable);
    }
    
    public static Object createSuperAdapter(final Object adapter) {
        return new JavaSuperAdapter(adapter);
    }
    
    public static void checkReflectionAccess(final Class<?> clazz, final boolean isStatic) {
        ReflectionCheckLinker.checkReflectionAccess(clazz, isStatic);
    }
    
    public static LinkerServices getLinkerServices() {
        return Context.getDynamicLinker().getLinkerServices();
    }
    
    static GuardedInvocation asTypeSafeReturn(final GuardedInvocation inv, final LinkerServices linkerServices, final CallSiteDescriptor desc) {
        return (inv == null) ? null : inv.asTypeSafeReturn(linkerServices, desc.getMethodType());
    }
    
    private static MethodHandle unboxReturnType(final MethodHandle target, final MethodType newType) {
        final MethodType targetType = target.type();
        final Class<?> oldReturnType = targetType.returnType();
        final Class<?> newReturnType = newType.returnType();
        if (TypeUtilities.isWrapperType(oldReturnType)) {
            if (newReturnType.isPrimitive()) {
                assert TypeUtilities.isMethodInvocationConvertible(oldReturnType, newReturnType);
                return MethodHandles.explicitCastArguments(target, targetType.changeReturnType(newReturnType));
            }
        }
        else if (oldReturnType == Void.TYPE && newReturnType == Object.class) {
            return MethodHandles.filterReturnValue(target, Bootstrap.VOID_TO_OBJECT);
        }
        return target;
    }
    
    private static MethodHandle createMissingMemberHandler(final LinkRequest linkRequest, final LinkerServices linkerServices) {
        if (BrowserJSObjectLinker.canLinkTypeStatic(linkRequest.getReceiver().getClass())) {
            return null;
        }
        return NashornBottomLinker.linkMissingBeanMember(linkRequest, linkerServices);
    }
    
    static {
        BOOTSTRAP = CompilerConstants.staticCallNoLookup(Bootstrap.class, "bootstrap", CallSite.class, MethodHandles.Lookup.class, String.class, MethodType.class, Integer.TYPE);
        MH = MethodHandleFactory.getFunctionality();
        VOID_TO_OBJECT = Bootstrap.MH.constant(Object.class, ScriptRuntime.UNDEFINED);
        beansLinker = new BeansLinker(Bootstrap::createMissingMemberHandler);
        final NashornBeansLinker nashornBeansLinker = new NashornBeansLinker(Bootstrap.beansLinker);
        prioritizedLinkers = new GuardingDynamicLinker[] { new NashornLinker(), new NashornPrimitiveLinker(), new BoundCallableLinker(), new JavaSuperAdapterLinker(Bootstrap.beansLinker), new JSObjectLinker(nashornBeansLinker), new BrowserJSObjectLinker(nashornBeansLinker), new ReflectionCheckLinker() };
        fallbackLinkers = new GuardingDynamicLinker[] { new NashornStaticClassLinker(Bootstrap.beansLinker), nashornBeansLinker, new NashornBottomLinker() };
    }
}
