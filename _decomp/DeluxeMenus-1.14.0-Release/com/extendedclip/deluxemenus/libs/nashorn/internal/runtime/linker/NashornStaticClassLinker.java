// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import java.lang.invoke.MethodHandles;
import jdk.dynalink.CallSiteDescriptor;
import jdk.dynalink.linker.support.Guards;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import java.lang.reflect.Modifier;
import jdk.dynalink.StandardOperation;
import jdk.dynalink.NamedOperation;
import jdk.dynalink.linker.GuardedInvocation;
import jdk.dynalink.linker.LinkerServices;
import jdk.dynalink.linker.LinkRequest;
import jdk.dynalink.beans.StaticClass;
import jdk.dynalink.beans.BeansLinker;
import jdk.dynalink.linker.GuardingDynamicLinker;
import jdk.dynalink.linker.TypeBasedGuardingDynamicLinker;

final class NashornStaticClassLinker implements TypeBasedGuardingDynamicLinker
{
    private final GuardingDynamicLinker staticClassLinker;
    
    NashornStaticClassLinker(final BeansLinker beansLinker) {
        this.staticClassLinker = beansLinker.getLinkerForClass(StaticClass.class);
    }
    
    @Override
    public boolean canLinkType(final Class<?> type) {
        return type == StaticClass.class;
    }
    
    @Override
    public GuardedInvocation getGuardedInvocation(final LinkRequest request, final LinkerServices linkerServices) throws Exception {
        final Object self = request.getReceiver();
        if (self == null || self.getClass() != StaticClass.class) {
            return null;
        }
        final Class<?> receiverClass = ((StaticClass)self).getRepresentedClass();
        Bootstrap.checkReflectionAccess(receiverClass, true);
        final CallSiteDescriptor desc = request.getCallSiteDescriptor();
        if (NamedOperation.getBaseOperation(desc.getOperation()) != StandardOperation.NEW) {
            return this.delegate(linkerServices, request);
        }
        if (!Modifier.isPublic(receiverClass.getModifiers())) {
            throw ECMAErrors.typeError("new.on.nonpublic.javatype", receiverClass.getName());
        }
        Context.checkPackageAccess(receiverClass);
        if (NashornLinker.isAbstractClass(receiverClass)) {
            final Object[] args = request.getArguments();
            final MethodHandles.Lookup lookup = NashornCallSiteDescriptor.getLookupInternal(request.getCallSiteDescriptor());
            args[0] = JavaAdapterFactory.getAdapterClassFor(new Class[] { receiverClass }, null, lookup);
            final LinkRequest adapterRequest = request.replaceArguments(request.getCallSiteDescriptor(), args);
            final GuardedInvocation gi = checkNullConstructor(this.delegate(linkerServices, adapterRequest), receiverClass);
            return gi.replaceMethods(gi.getInvocation(), Guards.getIdentityGuard(self));
        }
        return checkNullConstructor(this.delegate(linkerServices, request), receiverClass);
    }
    
    private GuardedInvocation delegate(final LinkerServices linkerServices, final LinkRequest request) throws Exception {
        return NashornBeansLinker.getGuardedInvocation(this.staticClassLinker, request, linkerServices);
    }
    
    private static GuardedInvocation checkNullConstructor(final GuardedInvocation ctorInvocation, final Class<?> receiverClass) {
        if (ctorInvocation == null) {
            throw ECMAErrors.typeError("no.constructor.matches.args", receiverClass.getName());
        }
        return ctorInvocation;
    }
}
