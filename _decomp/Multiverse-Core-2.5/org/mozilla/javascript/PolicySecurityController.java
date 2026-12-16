// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.security.SecureClassLoader;
import org.mozilla.classfile.ClassFileWriter;
import java.security.PrivilegedActionException;
import java.lang.reflect.UndeclaredThrowableException;
import java.security.PrivilegedExceptionAction;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.WeakHashMap;
import java.lang.ref.SoftReference;
import java.security.CodeSource;
import java.util.Map;

public class PolicySecurityController extends SecurityController
{
    private static final byte[] secureCallerImplBytecode;
    private static final Map<CodeSource, Map<ClassLoader, SoftReference<SecureCaller>>> callers;
    
    static {
        secureCallerImplBytecode = loadBytecode();
        callers = new WeakHashMap<CodeSource, Map<ClassLoader, SoftReference<SecureCaller>>>();
    }
    
    @Override
    public Class<?> getStaticSecurityDomainClassInternal() {
        return CodeSource.class;
    }
    
    @Override
    public GeneratedClassLoader createClassLoader(final ClassLoader parent, final Object securityDomain) {
        return AccessController.doPrivileged((PrivilegedAction<Loader>)new PrivilegedAction<Object>() {
            @Override
            public Object run() {
                return new Loader(parent, (CodeSource)securityDomain);
            }
        });
    }
    
    @Override
    public Object getDynamicSecurityDomain(final Object securityDomain) {
        return securityDomain;
    }
    
    @Override
    public Object callWithDomain(final Object securityDomain, final Context cx, final Callable callable, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        final ClassLoader classLoader = AccessController.doPrivileged((PrivilegedAction<ClassLoader>)new PrivilegedAction<Object>() {
            @Override
            public Object run() {
                return cx.getApplicationClassLoader();
            }
        });
        final CodeSource codeSource = (CodeSource)securityDomain;
        Map<ClassLoader, SoftReference<SecureCaller>> classLoaderMap;
        synchronized (PolicySecurityController.callers) {
            classLoaderMap = PolicySecurityController.callers.get(codeSource);
            if (classLoaderMap == null) {
                classLoaderMap = new WeakHashMap<ClassLoader, SoftReference<SecureCaller>>();
                PolicySecurityController.callers.put(codeSource, classLoaderMap);
            }
            monitorexit(PolicySecurityController.callers);
        }
        SecureCaller caller;
        synchronized (classLoaderMap) {
            final SoftReference<SecureCaller> ref = classLoaderMap.get(classLoader);
            if (ref != null) {
                caller = ref.get();
            }
            else {
                caller = null;
            }
            if (caller == null) {
                try {
                    caller = AccessController.doPrivileged((PrivilegedExceptionAction<SecureCaller>)new PrivilegedExceptionAction<Object>() {
                        @Override
                        public Object run() throws Exception {
                            final Loader loader = new Loader(classLoader, codeSource);
                            final Class<?> c = loader.defineClass(String.valueOf(SecureCaller.class.getName()) + "Impl", PolicySecurityController.secureCallerImplBytecode);
                            return c.newInstance();
                        }
                    });
                    classLoaderMap.put(classLoader, new SoftReference<SecureCaller>(caller));
                }
                catch (final PrivilegedActionException ex) {
                    throw new UndeclaredThrowableException(ex.getCause());
                }
            }
        }
        return caller.call(callable, cx, scope, thisObj, args);
    }
    
    private static byte[] loadBytecode() {
        final String secureCallerClassName = SecureCaller.class.getName();
        final ClassFileWriter cfw = new ClassFileWriter(String.valueOf(secureCallerClassName) + "Impl", secureCallerClassName, "<generated>");
        cfw.startMethod("<init>", "()V", (short)1);
        cfw.addALoad(0);
        cfw.addInvoke(183, secureCallerClassName, "<init>", "()V");
        cfw.add(177);
        cfw.stopMethod((short)1);
        final String callableCallSig = "Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;";
        cfw.startMethod("call", "(Lorg/mozilla/javascript/Callable;" + callableCallSig, (short)17);
        for (int i = 1; i < 6; ++i) {
            cfw.addALoad(i);
        }
        cfw.addInvoke(185, "org/mozilla/javascript/Callable", "call", "(" + callableCallSig);
        cfw.add(176);
        cfw.stopMethod((short)6);
        return cfw.toByteArray();
    }
    
    private static class Loader extends SecureClassLoader implements GeneratedClassLoader
    {
        private final CodeSource codeSource;
        
        Loader(final ClassLoader parent, final CodeSource codeSource) {
            super(parent);
            this.codeSource = codeSource;
        }
        
        @Override
        public Class<?> defineClass(final String name, final byte[] data) {
            return this.defineClass(name, data, 0, data.length, this.codeSource);
        }
        
        @Override
        public void linkClass(final Class<?> cl) {
            this.resolveClass(cl);
        }
    }
    
    public abstract static class SecureCaller
    {
        public abstract Object call(final Callable p0, final Context p1, final Scriptable p2, final Scriptable p3, final Object[] p4);
    }
}
