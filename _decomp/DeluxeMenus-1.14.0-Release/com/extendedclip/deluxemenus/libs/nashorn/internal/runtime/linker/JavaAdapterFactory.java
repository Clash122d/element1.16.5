// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.security.PermissionCollection;
import java.net.URL;
import java.security.CodeSource;
import java.security.CodeSigner;
import java.security.Permission;
import java.security.Permissions;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAException;
import java.util.Iterator;
import java.util.Set;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.ArrayList;
import jdk.dynalink.linker.LinkRequest;
import jdk.dynalink.linker.support.SimpleLinkRequest;
import jdk.dynalink.Operation;
import jdk.dynalink.CallSiteDescriptor;
import java.lang.invoke.MethodType;
import jdk.dynalink.StandardOperation;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import java.lang.invoke.MethodHandle;
import java.security.AccessController;
import java.util.Objects;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import jdk.dynalink.beans.StaticClass;
import java.lang.invoke.MethodHandles;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;
import java.util.List;
import java.util.Map;
import java.security.AccessControlContext;
import java.security.ProtectionDomain;

public final class JavaAdapterFactory
{
    private static final ProtectionDomain MINIMAL_PERMISSION_DOMAIN;
    private static final AccessControlContext CREATE_ADAPTER_INFO_ACC_CTXT;
    private static final ClassValue<Map<List<Class<?>>, AdapterInfo>> ADAPTER_INFO_MAPS;
    private static final ClassValue<Boolean> AUTO_CONVERTIBLE_FROM_FUNCTION;
    
    public static StaticClass getAdapterClassFor(final Class<?>[] types, final ScriptObject classOverrides, final MethodHandles.Lookup lookup) {
        return getAdapterClassFor(types, classOverrides, getProtectionDomain(lookup));
    }
    
    private static StaticClass getAdapterClassFor(final Class<?>[] types, final ScriptObject classOverrides, final ProtectionDomain protectionDomain) {
        assert types != null && types.length > 0;
        final SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            for (final Class<?> type : types) {
                Context.checkPackageAccess(type);
                ReflectionCheckLinker.checkReflectionAccess(type, true);
            }
        }
        return getAdapterInfo(types).getAdapterClass(classOverrides, protectionDomain);
    }
    
    private static ProtectionDomain getProtectionDomain(final MethodHandles.Lookup lookup) {
        if ((lookup.lookupModes() & 0x2) == 0x0) {
            return JavaAdapterFactory.MINIMAL_PERMISSION_DOMAIN;
        }
        return getProtectionDomain(lookup.lookupClass());
    }
    
    private static ProtectionDomain getProtectionDomain(final Class<?> clazz) {
        Objects.requireNonNull(clazz);
        return AccessController.doPrivileged(clazz::getProtectionDomain);
    }
    
    public static MethodHandle getConstructor(final Class<?> sourceType, final Class<?> targetType, final MethodHandles.Lookup lookup) throws Exception {
        final StaticClass adapterClass = getAdapterClassFor(new Class[] { targetType }, null, lookup);
        return Lookup.MH.bindTo(Bootstrap.getLinkerServices().getGuardedInvocation(new SimpleLinkRequest(new CallSiteDescriptor(lookup, StandardOperation.NEW, MethodType.methodType(targetType, StaticClass.class, sourceType)), false, new Object[] { adapterClass, null })).getInvocation(), adapterClass);
    }
    
    static boolean isAutoConvertibleFromFunction(final Class<?> clazz) {
        return JavaAdapterFactory.AUTO_CONVERTIBLE_FROM_FUNCTION.get(clazz);
    }
    
    private static AdapterInfo getAdapterInfo(final Class<?>[] types) {
        final ClassAndLoader definingClassAndLoader = ClassAndLoader.getDefiningClassAndLoader(types);
        final Map<List<Class<?>>, AdapterInfo> adapterInfoMap = JavaAdapterFactory.ADAPTER_INFO_MAPS.get(definingClassAndLoader.getRepresentativeClass());
        return adapterInfoMap.computeIfAbsent(List.of(types), t -> createAdapterInfo(t, definingClassAndLoader));
    }
    
    private static AdapterInfo createAdapterInfo(final List<Class<?>> types, final ClassAndLoader definingClassAndLoader) {
        Class<?> superClass = null;
        final List<Class<?>> interfaces = new ArrayList<Class<?>>(types.size());
        final Set<Class<?>> interfacesDedup = new HashSet<Class<?>>(Math.max((int)(types.size() / 0.75f) + 1, 16));
        for (final Class<?> t : types) {
            final int mod = t.getModifiers();
            if (!t.isInterface()) {
                if (superClass == t) {
                    throw adaptationException(ErrorOutcome.DUPLICATE_TYPE, t.getCanonicalName());
                }
                if (superClass != null) {
                    throw adaptationException(ErrorOutcome.MULTIPLE_SUPERCLASSES, t.getCanonicalName() + " and " + superClass.getCanonicalName());
                }
                if (Modifier.isFinal(mod)) {
                    throw adaptationException(ErrorOutcome.FINAL_CLASS, t.getCanonicalName());
                }
                superClass = t;
            }
            else {
                if (interfaces.size() > 65535) {
                    throw adaptationException(ErrorOutcome.TOO_MANY_INTERFACES, "65535");
                }
                if (!interfacesDedup.add(t)) {
                    throw adaptationException(ErrorOutcome.DUPLICATE_TYPE, t.getCanonicalName());
                }
                interfaces.add(t);
            }
            if (!Modifier.isPublic(mod)) {
                throw adaptationException(ErrorOutcome.NON_PUBLIC_CLASS, t.getCanonicalName());
            }
        }
        final Class<?> effectiveSuperClass = (superClass == null) ? Object.class : superClass;
        return AccessController.doPrivileged(() -> new AdapterInfo(effectiveSuperClass, interfaces, definingClassAndLoader), JavaAdapterFactory.CREATE_ADAPTER_INFO_ACC_CTXT);
    }
    
    static ECMAException adaptationException(final ErrorOutcome outcome, final String... messageArgs) {
        return ECMAErrors.typeError("extend." + outcome, messageArgs);
    }
    
    private static ProtectionDomain createMinimalPermissionDomain() {
        final Permissions permissions = new Permissions();
        permissions.add(new RuntimePermission("accessClassInPackage.org.openjdk.nashorn.internal.runtime"));
        permissions.add(new RuntimePermission("accessClassInPackage.org.openjdk.nashorn.internal.runtime.linker"));
        return new ProtectionDomain(new CodeSource(null, (CodeSigner[])null), permissions);
    }
    
    static {
        MINIMAL_PERMISSION_DOMAIN = createMinimalPermissionDomain();
        CREATE_ADAPTER_INFO_ACC_CTXT = ClassAndLoader.createPermAccCtxt("createClassLoader", "getClassLoader", "accessDeclaredMembers", "accessClassInPackage.org.openjdk.nashorn.internal.runtime");
        ADAPTER_INFO_MAPS = new ClassValue<Map<List<Class<?>>, AdapterInfo>>() {
            @Override
            protected Map<List<Class<?>>, AdapterInfo> computeValue(final Class<?> type) {
                return new ConcurrentHashMap<List<Class<?>>, AdapterInfo>();
            }
        };
        AUTO_CONVERTIBLE_FROM_FUNCTION = new ClassValue<Boolean>() {
            @Override
            protected Boolean computeValue(final Class<?> type) {
                try {
                    return JavaAdapterFactory.getAdapterInfo(new Class[] { type }).autoConvertibleFromFunction;
                }
                catch (final Exception e) {
                    return false;
                }
            }
        };
    }
    
    enum ErrorOutcome
    {
        FINAL_CLASS, 
        NON_PUBLIC_CLASS, 
        NO_ACCESSIBLE_CONSTRUCTOR, 
        MULTIPLE_SUPERCLASSES, 
        DUPLICATE_TYPE, 
        TOO_MANY_INTERFACES, 
        NO_COMMON_LOADER, 
        FINAL_FINALIZER;
    }
    
    private static class AdapterInfo
    {
        private static final ClassAndLoader SCRIPT_OBJECT_LOADER;
        private static final VarHandle INSTANCE_ADAPTERS;
        private final ClassLoader commonLoader;
        private final JavaAdapterClassLoader classAdapterGenerator;
        private final JavaAdapterClassLoader instanceAdapterGenerator;
        private Map<CodeSource, StaticClass> instanceAdapters;
        final boolean autoConvertibleFromFunction;
        
        AdapterInfo(final Class<?> superClass, final List<Class<?>> interfaces, final ClassAndLoader definingLoader) {
            this.commonLoader = findCommonLoader(definingLoader);
            final JavaAdapterBytecodeGenerator gen = new JavaAdapterBytecodeGenerator(superClass, interfaces, this.commonLoader, false);
            this.autoConvertibleFromFunction = gen.isAutoConvertibleFromFunction();
            this.instanceAdapterGenerator = gen.createAdapterClassLoader();
            this.classAdapterGenerator = new JavaAdapterBytecodeGenerator(superClass, interfaces, this.commonLoader, true).createAdapterClassLoader();
        }
        
        StaticClass getAdapterClass(final ScriptObject classOverrides, final ProtectionDomain protectionDomain) {
            return (classOverrides == null) ? this.getInstanceAdapterClass(protectionDomain) : this.getClassAdapterClass(classOverrides, protectionDomain);
        }
        
        private StaticClass getInstanceAdapterClass(final ProtectionDomain protectionDomain) {
            CodeSource codeSource = protectionDomain.getCodeSource();
            if (codeSource == null) {
                codeSource = JavaAdapterFactory.MINIMAL_PERMISSION_DOMAIN.getCodeSource();
            }
            Map<CodeSource, StaticClass> ia = this.instanceAdapters;
            if (ia == null) {
                final ConcurrentHashMap<CodeSource, StaticClass> nia = new ConcurrentHashMap<CodeSource, StaticClass>();
                final Map<CodeSource, StaticClass> xia = AdapterInfo.INSTANCE_ADAPTERS.compareAndExchange(this, (Void)null, (ConcurrentHashMap)nia);
                ia = ((xia == null) ? nia : xia);
            }
            return ia.computeIfAbsent(codeSource, cs -> {
                final ProtectionDomain effectiveDomain = cs.equals(JavaAdapterFactory.MINIMAL_PERMISSION_DOMAIN.getCodeSource()) ? JavaAdapterFactory.MINIMAL_PERMISSION_DOMAIN : protectionDomain;
                return this.instanceAdapterGenerator.generateClass(this.commonLoader, effectiveDomain);
            });
        }
        
        private StaticClass getClassAdapterClass(final ScriptObject classOverrides, final ProtectionDomain protectionDomain) {
            JavaAdapterServices.setClassOverrides(classOverrides);
            try {
                return this.classAdapterGenerator.generateClass(this.commonLoader, protectionDomain);
            }
            finally {
                JavaAdapterServices.setClassOverrides(null);
            }
        }
        
        private static ClassLoader findCommonLoader(final ClassAndLoader classAndLoader) {
            if (classAndLoader.canSee(AdapterInfo.SCRIPT_OBJECT_LOADER)) {
                return classAndLoader.getLoader();
            }
            if (AdapterInfo.SCRIPT_OBJECT_LOADER.canSee(classAndLoader)) {
                return AdapterInfo.SCRIPT_OBJECT_LOADER.getLoader();
            }
            throw JavaAdapterFactory.adaptationException(ErrorOutcome.NO_COMMON_LOADER, classAndLoader.getRepresentativeClass().getCanonicalName());
        }
        
        static {
            SCRIPT_OBJECT_LOADER = new ClassAndLoader(ScriptFunction.class, true);
            try {
                INSTANCE_ADAPTERS = MethodHandles.lookup().findVarHandle(AdapterInfo.class, "instanceAdapters", Map.class);
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
