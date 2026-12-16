// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import jdk.dynalink.Operation;
import jdk.dynalink.CallSiteDescriptor;
import jdk.dynalink.linker.support.Guards;
import java.lang.invoke.MethodHandles;
import java.util.Arrays;
import jdk.dynalink.StandardOperation;
import jdk.dynalink.NamedOperation;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkerServices;
import jdk.dynalink.linker.LinkRequest;
import jdk.dynalink.linker.TypeBasedGuardingDynamicLinker;

final class BoundCallableLinker implements TypeBasedGuardingDynamicLinker
{
    @Override
    public boolean canLinkType(final Class<?> type) {
        return type == BoundCallable.class;
    }
    
    @Override
    public GuardedInvocation getGuardedInvocation(final LinkRequest linkRequest, final LinkerServices linkerServices) throws Exception {
        final Object objBoundCallable = linkRequest.getReceiver();
        if (!(objBoundCallable instanceof BoundCallable)) {
            return null;
        }
        final CallSiteDescriptor descriptor = linkRequest.getCallSiteDescriptor();
        final Operation operation = NamedOperation.getBaseOperation(descriptor.getOperation());
        boolean isCall;
        if (operation == StandardOperation.NEW) {
            isCall = false;
        }
        else {
            if (operation != StandardOperation.CALL) {
                return null;
            }
            isCall = true;
        }
        final BoundCallable boundCallable = (BoundCallable)objBoundCallable;
        final Object callable = boundCallable.getCallable();
        final Object boundThis = boundCallable.getBoundThis();
        final Object[] args = linkRequest.getArguments();
        final Object[] boundArgs = boundCallable.getBoundArgs();
        final int argsLen = args.length;
        final int boundArgsLen = boundArgs.length;
        final Object[] newArgs = new Object[argsLen + boundArgsLen];
        newArgs[0] = callable;
        int firstArgIndex;
        if (isCall) {
            newArgs[1] = boundThis;
            firstArgIndex = 2;
        }
        else {
            firstArgIndex = 1;
        }
        System.arraycopy(boundArgs, 0, newArgs, firstArgIndex, boundArgsLen);
        System.arraycopy(args, firstArgIndex, newArgs, firstArgIndex + boundArgsLen, argsLen - firstArgIndex);
        final MethodType type = descriptor.getMethodType();
        MethodType newMethodType = descriptor.getMethodType().changeParameterType(0, callable.getClass());
        if (isCall) {
            newMethodType = newMethodType.changeParameterType(1, (boundThis == null) ? Object.class : boundThis.getClass());
        }
        int i = boundArgs.length;
        while (i-- > 0) {
            newMethodType = newMethodType.insertParameterTypes(firstArgIndex, (Class<?>[])new Class[] { (boundArgs[i] == null) ? Object.class : boundArgs[i].getClass() });
        }
        final CallSiteDescriptor newDescriptor = descriptor.changeMethodType(newMethodType);
        final GuardedInvocation inv = linkerServices.getGuardedInvocation(linkRequest.replaceArguments(newDescriptor, newArgs));
        if (inv == null) {
            return null;
        }
        final MethodHandle boundHandle = MethodHandles.insertArguments(inv.getInvocation(), 0, Arrays.copyOf(newArgs, firstArgIndex + boundArgs.length));
        final Class<?> p0Type = type.parameterType(0);
        MethodHandle droppingHandle;
        if (isCall) {
            droppingHandle = MethodHandles.dropArguments(boundHandle, 0, (Class<?>[])new Class[] { p0Type, type.parameterType(1) });
        }
        else {
            droppingHandle = MethodHandles.dropArguments(boundHandle, 0, (Class<?>[])new Class[] { p0Type });
        }
        final MethodHandle newGuard = Guards.getIdentityGuard(boundCallable);
        return inv.replaceMethods(droppingHandle, newGuard.asType(newGuard.type().changeParameterType(0, p0Type)));
    }
}
