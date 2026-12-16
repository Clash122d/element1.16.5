// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import java.util.Collections;
import java.util.HashSet;
import java.util.Arrays;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.DumpBytecode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.logging.Loggable;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.Compiler;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import java.security.SecureClassLoader;
import java.security.AccessController;
import jdk.dynalink.beans.StaticClass;
import java.security.ProtectionDomain;
import java.util.Collection;
import java.security.AccessControlContext;

final class JavaAdapterClassLoader
{
    private static final Module NASHORN_MODULE;
    private static final AccessControlContext CREATE_LOADER_ACC_CTXT;
    private static final AccessControlContext GET_CONTEXT_ACC_CTXT;
    private static final Collection<String> VISIBLE_INTERNAL_CLASS_NAMES;
    private final String className;
    private final byte[] classBytes;
    
    JavaAdapterClassLoader(final String className, final byte[] classBytes) {
        this.className = className.replace('/', '.');
        this.classBytes = classBytes;
    }
    
    StaticClass generateClass(final ClassLoader parentLoader, final ProtectionDomain protectionDomain) {
        assert protectionDomain != null;
        return AccessController.doPrivileged(() -> {
            try {
                return StaticClass.forClass(Class.forName(this.className, true, this.createClassLoader(parentLoader, protectionDomain)));
            }
            catch (final ClassNotFoundException e) {
                throw new AssertionError((Object)e);
            }
        }, JavaAdapterClassLoader.CREATE_LOADER_ACC_CTXT);
    }
    
    private ClassLoader createClassLoader(final ClassLoader parentLoader, final ProtectionDomain protectionDomain) {
        return new SecureClassLoader(parentLoader) {
            private final ClassLoader myLoader = this.getClass().getClassLoader();
            private final Module adapterModule = this.getUnnamedModule();
            
            {
                JavaAdapterClassLoader.NASHORN_MODULE.addExports("com.extendedclip.deluxemenus.libs.nashorn.internal.runtime", this.adapterModule);
                JavaAdapterClassLoader.NASHORN_MODULE.addExports("com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker", this.adapterModule);
                JavaAdapterClassLoader.NASHORN_MODULE.addReads(this.adapterModule);
            }
            
            public Class<?> loadClass(final String name, final boolean resolve) throws ClassNotFoundException {
                try {
                    final int i = name.lastIndexOf(46);
                    if (i != -1) {
                        final String pkgName = name.substring(0, i);
                        Context.checkPackageAccess(pkgName);
                    }
                    return super.loadClass(name, resolve);
                }
                catch (final SecurityException se) {
                    if (JavaAdapterClassLoader.VISIBLE_INTERNAL_CLASS_NAMES.contains(name)) {
                        return (this.myLoader != null) ? this.myLoader.loadClass(name) : Class.forName(name, false, null);
                    }
                    throw se;
                }
            }
            
            @Override
            protected Class<?> findClass(final String name) throws ClassNotFoundException {
                if (!name.equals(JavaAdapterClassLoader.this.className)) {
                    throw new ClassNotFoundException(name);
                }
                assert JavaAdapterClassLoader.this.classBytes != null : "what? already cleared .class bytes!!";
                final Context ctx = AccessController.doPrivileged(Context::getContext, JavaAdapterClassLoader.GET_CONTEXT_ACC_CTXT);
                DumpBytecode.dumpBytecode(ctx.getEnv(), ctx.getLogger(Compiler.class), JavaAdapterClassLoader.this.classBytes, name);
                return this.defineClass(name, JavaAdapterClassLoader.this.classBytes, 0, JavaAdapterClassLoader.this.classBytes.length, protectionDomain);
            }
        };
    }
    
    static {
        NASHORN_MODULE = Context.class.getModule();
        CREATE_LOADER_ACC_CTXT = ClassAndLoader.createPermAccCtxt("createClassLoader");
        GET_CONTEXT_ACC_CTXT = ClassAndLoader.createPermAccCtxt("nashorn.getContext");
        VISIBLE_INTERNAL_CLASS_NAMES = Collections.unmodifiableCollection((Collection<? extends String>)new HashSet<String>(Arrays.asList(JavaAdapterServices.class.getName(), ScriptObject.class.getName(), ScriptFunction.class.getName(), JSType.class.getName())));
    }
}
