// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import jdk.dynalink.linker.support.Guards;
import java.lang.invoke.MethodHandles;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import jdk.dynalink.NamedOperation;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker.NashornCallSiteDescriptor;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.CallSiteDescriptor;
import java.lang.invoke.MethodHandle;

public final class Undefined extends DefaultPropertyAccess
{
    private static final Undefined UNDEFINED;
    private static final Undefined EMPTY;
    private static final MethodHandle UNDEFINED_GUARD;
    private static final MethodHandle GET_METHOD;
    private static final MethodHandle SET_METHOD;
    private static final MethodHandle DELETE_METHOD;
    
    private Undefined() {
    }
    
    public static Undefined getUndefined() {
        return Undefined.UNDEFINED;
    }
    
    public static Undefined getEmpty() {
        return Undefined.EMPTY;
    }
    
    public String getClassName() {
        return "Undefined";
    }
    
    @Override
    public String toString() {
        return "undefined";
    }
    
    public static GuardedInvocation lookup(final CallSiteDescriptor desc) {
        switch (NashornCallSiteDescriptor.getStandardOperation(desc)) {
            case CALL:
            case NEW: {
                final String name = NashornCallSiteDescriptor.getOperand(desc);
                final String msg = (name != null) ? "not.a.function" : "cant.call.undefined";
                throw ECMAErrors.typeError(msg, name);
            }
            case GET: {
                if (!(desc.getOperation() instanceof NamedOperation)) {
                    return findGetIndexMethod(desc);
                }
                return findGetMethod(desc);
            }
            case SET: {
                if (!(desc.getOperation() instanceof NamedOperation)) {
                    return findSetIndexMethod(desc);
                }
                return findSetMethod(desc);
            }
            case REMOVE: {
                if (!(desc.getOperation() instanceof NamedOperation)) {
                    return findDeleteIndexMethod(desc);
                }
                return findDeleteMethod(desc);
            }
            default: {
                return null;
            }
        }
    }
    
    private static ECMAException lookupTypeError(final String msg, final CallSiteDescriptor desc) {
        final String name = NashornCallSiteDescriptor.getOperand(desc);
        return ECMAErrors.typeError(msg, (name != null && !name.isEmpty()) ? name : null);
    }
    
    private static GuardedInvocation findGetMethod(final CallSiteDescriptor desc) {
        return new GuardedInvocation(Lookup.MH.insertArguments(Undefined.GET_METHOD, 1, NashornCallSiteDescriptor.getOperand(desc)), Undefined.UNDEFINED_GUARD).asType(desc);
    }
    
    private static GuardedInvocation findGetIndexMethod(final CallSiteDescriptor desc) {
        return new GuardedInvocation(Undefined.GET_METHOD, Undefined.UNDEFINED_GUARD).asType(desc);
    }
    
    private static GuardedInvocation findSetMethod(final CallSiteDescriptor desc) {
        return new GuardedInvocation(Lookup.MH.insertArguments(Undefined.SET_METHOD, 1, NashornCallSiteDescriptor.getOperand(desc)), Undefined.UNDEFINED_GUARD).asType(desc);
    }
    
    private static GuardedInvocation findSetIndexMethod(final CallSiteDescriptor desc) {
        return new GuardedInvocation(Undefined.SET_METHOD, Undefined.UNDEFINED_GUARD).asType(desc);
    }
    
    private static GuardedInvocation findDeleteMethod(final CallSiteDescriptor desc) {
        return new GuardedInvocation(Lookup.MH.insertArguments(Undefined.DELETE_METHOD, 1, NashornCallSiteDescriptor.getOperand(desc)), Undefined.UNDEFINED_GUARD).asType(desc);
    }
    
    private static GuardedInvocation findDeleteIndexMethod(final CallSiteDescriptor desc) {
        return new GuardedInvocation(Undefined.DELETE_METHOD, Undefined.UNDEFINED_GUARD).asType(desc);
    }
    
    @Override
    public Object get(final Object key) {
        throw ECMAErrors.typeError("cant.read.property.of.undefined", ScriptRuntime.safeToString(key));
    }
    
    @Override
    public void set(final Object key, final Object value, final int flags) {
        throw ECMAErrors.typeError("cant.set.property.of.undefined", ScriptRuntime.safeToString(key));
    }
    
    @Override
    public boolean delete(final Object key, final boolean strict) {
        throw ECMAErrors.typeError("cant.delete.property.of.undefined", ScriptRuntime.safeToString(key));
    }
    
    @Override
    public boolean has(final Object key) {
        return false;
    }
    
    @Override
    public boolean hasOwnProperty(final Object key) {
        return false;
    }
    
    private static MethodHandle findOwnMH(final String name, final Class<?> rtype, final Class<?>... types) {
        return Lookup.MH.findVirtual(MethodHandles.lookup(), Undefined.class, name, Lookup.MH.type(rtype, types));
    }
    
    static {
        UNDEFINED = new Undefined();
        EMPTY = new Undefined();
        UNDEFINED_GUARD = Guards.getIdentityGuard(Undefined.UNDEFINED);
        GET_METHOD = findOwnMH("get", Object.class, Object.class);
        SET_METHOD = Lookup.MH.insertArguments(findOwnMH("set", Void.TYPE, Object.class, Object.class, Integer.TYPE), 3, 32);
        DELETE_METHOD = Lookup.MH.insertArguments(findOwnMH("delete", Boolean.TYPE, Object.class, Boolean.TYPE), 2, false);
    }
}
