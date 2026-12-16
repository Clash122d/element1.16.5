// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.MethodHandleFactory;
import java.lang.invoke.MethodHandles;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import jdk.dynalink.CallSiteDescriptor;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkerServices;
import jdk.dynalink.linker.LinkRequest;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.MethodHandleFunctionality;
import jdk.dynalink.linker.TypeBasedGuardingDynamicLinker;

final class BrowserJSObjectLinker implements TypeBasedGuardingDynamicLinker
{
    private static final String JSOBJECT_CLASS = "netscape.javascript.JSObject";
    private static final Class<?> jsObjectClass;
    private final NashornBeansLinker nashornBeansLinker;
    private static final MethodHandleFunctionality MH;
    private static final MethodHandle IS_JSOBJECT_GUARD;
    private static final MethodHandle JSOBJECTLINKER_GET;
    private static final MethodHandle JSOBJECTLINKER_PUT;
    
    BrowserJSObjectLinker(final NashornBeansLinker nashornBeansLinker) {
        this.nashornBeansLinker = nashornBeansLinker;
    }
    
    @Override
    public boolean canLinkType(final Class<?> type) {
        return canLinkTypeStatic(type);
    }
    
    static boolean canLinkTypeStatic(final Class<?> type) {
        return BrowserJSObjectLinker.jsObjectClass != null && BrowserJSObjectLinker.jsObjectClass.isAssignableFrom(type);
    }
    
    private static void checkJSObjectClass() {
        assert BrowserJSObjectLinker.jsObjectClass != null : "netscape.javascript.JSObject not found!";
    }
    
    @Override
    public GuardedInvocation getGuardedInvocation(final LinkRequest request, final LinkerServices linkerServices) throws Exception {
        final Object self = request.getReceiver();
        final CallSiteDescriptor desc = request.getCallSiteDescriptor();
        checkJSObjectClass();
        assert BrowserJSObjectLinker.jsObjectClass.isInstance(self);
        GuardedInvocation inv = this.lookup(desc, request, linkerServices);
        inv = inv.replaceMethods(linkerServices.filterInternalObjects(inv.getInvocation()), inv.getGuard());
        return Bootstrap.asTypeSafeReturn(inv, linkerServices, desc);
    }
    
    private GuardedInvocation lookup(final CallSiteDescriptor desc, final LinkRequest request, final LinkerServices linkerServices) {
        GuardedInvocation inv;
        try {
            inv = this.nashornBeansLinker.getGuardedInvocation(request, linkerServices);
        }
        catch (final Throwable th) {
            inv = null;
        }
        final String name = NashornCallSiteDescriptor.getOperand(desc);
        switch (NashornCallSiteDescriptor.getStandardOperation(desc)) {
            case GET: {
                return (name != null) ? findGetMethod(name, inv) : findGetIndexMethod(inv);
            }
            case SET: {
                return (name != null) ? findSetMethod(name, inv) : findSetIndexMethod();
            }
            case CALL: {
                return findCallMethod(desc);
            }
            default: {
                return null;
            }
        }
    }
    
    private static GuardedInvocation findGetMethod(final String name, final GuardedInvocation inv) {
        if (inv != null) {
            return inv;
        }
        final MethodHandle getter = BrowserJSObjectLinker.MH.insertArguments(JSObjectHandles.JSOBJECT_GETMEMBER, 1, name);
        return new GuardedInvocation(getter, BrowserJSObjectLinker.IS_JSOBJECT_GUARD);
    }
    
    private static GuardedInvocation findGetIndexMethod(final GuardedInvocation inv) {
        final MethodHandle getter = BrowserJSObjectLinker.MH.insertArguments(BrowserJSObjectLinker.JSOBJECTLINKER_GET, 0, inv.getInvocation());
        return inv.replaceMethods(getter, inv.getGuard());
    }
    
    private static GuardedInvocation findSetMethod(final String name, final GuardedInvocation inv) {
        if (inv != null) {
            return inv;
        }
        final MethodHandle getter = BrowserJSObjectLinker.MH.insertArguments(JSObjectHandles.JSOBJECT_SETMEMBER, 1, name);
        return new GuardedInvocation(getter, BrowserJSObjectLinker.IS_JSOBJECT_GUARD);
    }
    
    private static GuardedInvocation findSetIndexMethod() {
        return new GuardedInvocation(BrowserJSObjectLinker.JSOBJECTLINKER_PUT, BrowserJSObjectLinker.IS_JSOBJECT_GUARD);
    }
    
    private static GuardedInvocation findCallMethod(final CallSiteDescriptor desc) {
        final MethodHandle call = BrowserJSObjectLinker.MH.insertArguments(JSObjectHandles.JSOBJECT_CALL, 1, "call");
        return new GuardedInvocation(BrowserJSObjectLinker.MH.asCollector(call, Object[].class, desc.getMethodType().parameterCount() - 1), BrowserJSObjectLinker.IS_JSOBJECT_GUARD);
    }
    
    private static boolean isJSObject(final Object self) {
        return BrowserJSObjectLinker.jsObjectClass.isInstance(self);
    }
    
    private static Object get(final MethodHandle fallback, final Object jsobj, final Object key) throws Throwable {
        if (key instanceof Integer) {
            return JSObjectHandles.JSOBJECT_GETSLOT.invokeExact(jsobj, (int)key);
        }
        if (key instanceof Number) {
            final int index = getIndex((Number)key);
            if (index > -1) {
                return JSObjectHandles.JSOBJECT_GETSLOT.invokeExact(jsobj, index);
            }
        }
        else if (JSType.isString(key)) {
            final String name = key.toString();
            if (name.indexOf(40) != -1) {
                return fallback.invokeExact(jsobj, (Object)name);
            }
            return JSObjectHandles.JSOBJECT_GETMEMBER.invokeExact(jsobj, name);
        }
        return null;
    }
    
    private static void put(final Object jsobj, final Object key, final Object value) throws Throwable {
        if (key instanceof Integer) {
            JSObjectHandles.JSOBJECT_SETSLOT.invokeExact(jsobj, (int)key, value);
        }
        else if (key instanceof Number) {
            JSObjectHandles.JSOBJECT_SETSLOT.invokeExact(jsobj, getIndex((Number)key), value);
        }
        else if (JSType.isString(key)) {
            JSObjectHandles.JSOBJECT_SETMEMBER.invokeExact(jsobj, key.toString(), value);
        }
    }
    
    private static int getIndex(final Number n) {
        final double value = n.doubleValue();
        return JSType.isRepresentableAsInt(value) ? ((int)value) : -1;
    }
    
    private static MethodHandle findOwnMH_S(final String name, final Class<?> rtype, final Class<?>... types) {
        return BrowserJSObjectLinker.MH.findStatic(MethodHandles.lookup(), BrowserJSObjectLinker.class, name, BrowserJSObjectLinker.MH.type(rtype, types));
    }
    
    private static Class<?> findBrowserJSObjectClass() {
        ClassLoader extLoader = BrowserJSObjectLinker.class.getClassLoader();
        if (extLoader == null) {
            extLoader = ClassLoader.getSystemClassLoader().getParent();
        }
        try {
            return Class.forName("netscape.javascript.JSObject", false, extLoader);
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    static {
        jsObjectClass = findBrowserJSObjectClass();
        MH = MethodHandleFactory.getFunctionality();
        IS_JSOBJECT_GUARD = findOwnMH_S("isJSObject", Boolean.TYPE, Object.class);
        JSOBJECTLINKER_GET = findOwnMH_S("get", Object.class, MethodHandle.class, Object.class, Object.class);
        JSOBJECTLINKER_PUT = findOwnMH_S("put", Void.TYPE, Object.class, Object.class, Object.class);
    }
    
    static class JSObjectHandles
    {
        static final MethodHandle JSOBJECT_GETMEMBER;
        static final MethodHandle JSOBJECT_GETSLOT;
        static final MethodHandle JSOBJECT_SETMEMBER;
        static final MethodHandle JSOBJECT_SETSLOT;
        static final MethodHandle JSOBJECT_CALL;
        
        private static MethodHandle findJSObjectMH_V(final String name, final Class<?> rtype, final Class<?>... types) {
            BrowserJSObjectLinker.checkJSObjectClass();
            return BrowserJSObjectLinker.MH.findVirtual(MethodHandles.publicLookup(), BrowserJSObjectLinker.jsObjectClass, name, BrowserJSObjectLinker.MH.type(rtype, types));
        }
        
        static {
            JSOBJECT_GETMEMBER = findJSObjectMH_V("getMember", Object.class, String.class).asType(BrowserJSObjectLinker.MH.type(Object.class, Object.class, String.class));
            JSOBJECT_GETSLOT = findJSObjectMH_V("getSlot", Object.class, Integer.TYPE).asType(BrowserJSObjectLinker.MH.type(Object.class, Object.class, Integer.TYPE));
            JSOBJECT_SETMEMBER = findJSObjectMH_V("setMember", Void.TYPE, String.class, Object.class).asType(BrowserJSObjectLinker.MH.type(Void.TYPE, Object.class, String.class, Object.class));
            JSOBJECT_SETSLOT = findJSObjectMH_V("setSlot", Void.TYPE, Integer.TYPE, Object.class).asType(BrowserJSObjectLinker.MH.type(Void.TYPE, Object.class, Integer.TYPE, Object.class));
            JSOBJECT_CALL = findJSObjectMH_V("call", Object.class, String.class, Object[].class).asType(BrowserJSObjectLinker.MH.type(Object.class, Object.class, String.class, Object[].class));
        }
    }
}
