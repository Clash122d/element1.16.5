// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import java.lang.invoke.ConstantCallSite;
import java.security.AccessController;
import java.security.PermissionCollection;
import java.security.ProtectionDomain;
import java.security.Permissions;
import java.net.URL;
import java.security.CodeSource;
import java.security.CodeSigner;
import java.security.SecureClassLoader;
import com.extendedclip.deluxemenus.libs.asm.commons.InstructionAdapter;
import com.extendedclip.deluxemenus.libs.asm.Type;
import com.extendedclip.deluxemenus.libs.asm.ClassWriter;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.ScriptObjectMirror;
import java.util.Objects;
import com.extendedclip.deluxemenus.libs.nashorn.internal.objects.Global;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;

public final class JavaAdapterServices
{
    private static final ThreadLocal<ScriptObject> classOverrides;
    private static final MethodHandle NO_PERMISSIONS_INVOKER;
    
    private JavaAdapterServices() {
    }
    
    public static Object getCallThis(final ScriptFunction delegate, final Object global) {
        return delegate.isStrict() ? ScriptRuntime.UNDEFINED : global;
    }
    
    public static void notAnObject(final Object obj) {
        throw ECMAErrors.typeError("not.an.object", ScriptRuntime.safeToString(obj));
    }
    
    public static ScriptFunction checkFunction(final Object callee, final String name) {
        if (callee instanceof ScriptFunction) {
            return (ScriptFunction)callee;
        }
        if (JSType.nullOrUndefined(callee)) {
            return null;
        }
        throw ECMAErrors.typeError("not.a.function.value", name, ScriptRuntime.safeToString(callee));
    }
    
    public static ScriptObject getClassOverrides() {
        final ScriptObject overrides = JavaAdapterServices.classOverrides.get();
        assert overrides != null;
        return overrides;
    }
    
    public static void invokeNoPermissions(final MethodHandle method, final Object arg) throws Throwable {
        JavaAdapterServices.NO_PERMISSIONS_INVOKER.invokeExact(method, arg);
    }
    
    public static Runnable setGlobal(final ScriptObject adapterGlobal) {
        final Global currentGlobal = Context.getGlobal();
        if (adapterGlobal != currentGlobal) {
            Context.setGlobal(adapterGlobal);
            return () -> Context.setGlobal(currentGlobal);
        }
        return () -> {};
    }
    
    public static ScriptObject getNonNullGlobal() {
        return Objects.requireNonNull(Context.getGlobal(), "Current global is null");
    }
    
    public static boolean hasOwnToString(final ScriptObject sobj) {
        return sobj.getMap().findProperty("toString") != null;
    }
    
    public static ScriptObject unwrapMirror(final Object mirror, final boolean getGlobal) {
        assert mirror instanceof ScriptObjectMirror;
        try {
            final Field field = getGlobal ? MirrorFieldHolder.GLOBAL_FIELD : MirrorFieldHolder.SOBJ_FIELD;
            return (ScriptObject)field.get(mirror);
        }
        catch (final IllegalAccessException x) {
            throw new RuntimeException(x);
        }
    }
    
    public static CallSite bootstrap(final MethodHandles.Lookup lookup, final String opDesc, final MethodType type, final int flags) {
        return Bootstrap.bootstrap(lookup, opDesc, type, flags);
    }
    
    static void setClassOverrides(final ScriptObject overrides) {
        JavaAdapterServices.classOverrides.set(overrides);
    }
    
    private static MethodHandle createNoPermissionsInvoker() {
        final String className = "NoPermissionsInvoker";
        final ClassWriter cw = new ClassWriter(3);
        cw.visit(51, 49, "NoPermissionsInvoker", null, "java/lang/Object", null);
        final Type objectType = Type.getType(Object.class);
        final Type methodHandleType = Type.getType(MethodHandle.class);
        final InstructionAdapter mv = new InstructionAdapter(cw.visitMethod(9, "invoke", Type.getMethodDescriptor(Type.VOID_TYPE, methodHandleType, objectType), null, null));
        mv.visitCode();
        mv.visitVarInsn(25, 0);
        mv.visitVarInsn(25, 1);
        mv.invokevirtual(methodHandleType.getInternalName(), "invokeExact", Type.getMethodDescriptor(Type.VOID_TYPE, objectType), false);
        mv.visitInsn(177);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
        cw.visitEnd();
        final byte[] bytes = cw.toByteArray();
        final ClassLoader loader = AccessController.doPrivileged(() -> new SecureClassLoader(null) {
            final /* synthetic */ byte[] val$bytes;
            
            @Override
            protected Class<?> findClass(final String name) throws ClassNotFoundException {
                if (name.equals("NoPermissionsInvoker")) {
                    return this.defineClass(name, this.val$bytes, 0, this.val$bytes.length, new ProtectionDomain(new CodeSource(null, (CodeSigner[])null), new Permissions()));
                }
                throw new ClassNotFoundException(name);
            }
        });
        try {
            return MethodHandles.publicLookup().findStatic(Class.forName("NoPermissionsInvoker", true, loader), "invoke", MethodType.methodType(Void.TYPE, MethodHandle.class, Object.class));
        }
        catch (final ReflectiveOperationException e) {
            throw new AssertionError(e.getMessage(), e);
        }
    }
    
    public static Object exportReturnValue(final Object obj) {
        return NashornBeansLinker.exportArgument(obj, true);
    }
    
    public static char toCharPrimitive(final Object obj) {
        return JavaArgumentConverters.toCharPrimitive(obj);
    }
    
    public static RuntimeException wrapThrowable(final Throwable t) {
        return new RuntimeException(t);
    }
    
    public static UnsupportedOperationException unsupported() {
        return new UnsupportedOperationException();
    }
    
    public static CallSite createArrayBootstrap(final MethodHandles.Lookup lookup, final String name, final MethodType type) {
        return new ConstantCallSite(MethodHandles.identity(Object[].class).asCollector(Object[].class, type.parameterCount()).asType(type));
    }
    
    static {
        classOverrides = new ThreadLocal<ScriptObject>();
        NO_PERMISSIONS_INVOKER = createNoPermissionsInvoker();
    }
    
    private static class MirrorFieldHolder
    {
        private static final Field SOBJ_FIELD;
        private static final Field GLOBAL_FIELD;
        
        private static Field getMirrorField(final String fieldName) {
            try {
                final Field field = ScriptObjectMirror.class.getDeclaredField(fieldName);
                AccessController.doPrivileged(() -> {
                    field.setAccessible(true);
                    return null;
                });
                return field;
            }
            catch (final NoSuchFieldException e) {
                throw new RuntimeException(e);
            }
        }
        
        static {
            SOBJ_FIELD = getMirrorField("sobj");
            GLOBAL_FIELD = getMirrorField("global");
        }
    }
}
