// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.CallSite;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.ScriptUtils;
import java.lang.invoke.MethodHandle;
import com.extendedclip.deluxemenus.libs.nashorn.api.scripting.ScriptObjectMirror;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptFunction;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;
import java.lang.annotation.Annotation;
import java.security.AccessController;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import com.extendedclip.deluxemenus.libs.asm.Label;
import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;
import com.extendedclip.deluxemenus.libs.asm.commons.InstructionAdapter;
import java.util.Iterator;
import java.util.HashSet;
import java.security.AccessControlContext;
import com.extendedclip.deluxemenus.libs.asm.ClassWriter;
import java.util.Set;
import java.util.List;
import java.util.Collection;
import com.extendedclip.deluxemenus.libs.asm.Handle;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.CompilerConstants;
import com.extendedclip.deluxemenus.libs.asm.Type;

final class JavaAdapterBytecodeGenerator
{
    private static final String GLOBAL_FIELD_NAME = "global";
    private static final String DELEGATE_FIELD_NAME = "delegate";
    private static final String IS_FUNCTION_FIELD_NAME = "isFunction";
    private static final String CALL_THIS_FIELD_NAME = "callThis";
    private static final String INIT = "<init>";
    private static final String CLASS_INIT = "<clinit>";
    private static final Type OBJECT_TYPE;
    private static final Type SCRIPT_OBJECT_TYPE;
    private static final Type SCRIPT_FUNCTION_TYPE;
    private static final Type SCRIPT_OBJECT_MIRROR_TYPE;
    private static final CompilerConstants.Call CHECK_FUNCTION;
    private static final CompilerConstants.Call EXPORT_RETURN_VALUE;
    private static final CompilerConstants.Call GET_CALL_THIS;
    private static final CompilerConstants.Call GET_CLASS_OVERRIDES;
    private static final CompilerConstants.Call GET_NON_NULL_GLOBAL;
    private static final CompilerConstants.Call HAS_OWN_TO_STRING;
    private static final CompilerConstants.Call INVOKE_NO_PERMISSIONS;
    private static final CompilerConstants.Call NOT_AN_OBJECT;
    private static final CompilerConstants.Call SET_GLOBAL;
    private static final CompilerConstants.Call TO_CHAR_PRIMITIVE;
    private static final CompilerConstants.Call UNSUPPORTED;
    private static final CompilerConstants.Call WRAP_THROWABLE;
    private static final CompilerConstants.Call UNWRAP_MIRROR;
    private static final CompilerConstants.Call UNWRAP;
    private static final CompilerConstants.Call CHAR_VALUE_OF;
    private static final CompilerConstants.Call DOUBLE_VALUE_OF;
    private static final CompilerConstants.Call LONG_VALUE_OF;
    private static final CompilerConstants.Call RUN;
    private static final Handle BOOTSTRAP_HANDLE;
    private static final Handle CREATE_ARRAY_BOOTSTRAP_HANDLE;
    private static final String SCRIPT_OBJECT_TYPE_DESCRIPTOR;
    private static final String OBJECT_TYPE_DESCRIPTOR;
    private static final String BOOLEAN_TYPE_DESCRIPTOR;
    private static final String RUNTIME_EXCEPTION_TYPE_NAME;
    private static final String ERROR_TYPE_NAME;
    private static final String THROWABLE_TYPE_NAME;
    private static final String GET_METHOD_PROPERTY_METHOD_DESCRIPTOR;
    private static final String VOID_METHOD_DESCRIPTOR;
    private static final String ADAPTER_PACKAGE_INTERNAL = "com/extendedclip/deluxemenus/libs/nashorn/javaadapters/";
    private static final int MAX_GENERATED_TYPE_NAME_LENGTH = 255;
    static final String SUPER_PREFIX = "super$";
    private static final String FINALIZER_DELEGATE_NAME = "$$nashornFinalizerDelegate";
    private static final String FINALIZER_DELEGATE_METHOD_DESCRIPTOR;
    private static final String CALLER_SENSITIVE_CLASS_NAME = "jdk.internal.reflect.CallerSensitive";
    private static final Collection<MethodInfo> EXCLUDED;
    private final Class<?> superClass;
    private final List<Class<?>> interfaces;
    private final ClassLoader commonLoader;
    private final boolean classOverride;
    private final String superClassName;
    private final String generatedClassName;
    private final Set<String> abstractMethodNames;
    private final String samName;
    private final Set<MethodInfo> finalMethods;
    private final Set<MethodInfo> methodInfos;
    private final boolean autoConvertibleFromFunction;
    private boolean hasExplicitFinalizer;
    private final ClassWriter cw;
    private static final AccessControlContext GET_DECLARED_MEMBERS_ACC_CTXT;
    
    JavaAdapterBytecodeGenerator(final Class<?> superClass, final List<Class<?>> interfaces, final ClassLoader commonLoader, final boolean classOverride) {
        this.abstractMethodNames = new HashSet<String>();
        this.finalMethods = new HashSet<MethodInfo>(JavaAdapterBytecodeGenerator.EXCLUDED);
        this.methodInfos = new HashSet<MethodInfo>();
        this.hasExplicitFinalizer = false;
        assert superClass != null && !superClass.isInterface();
        assert interfaces != null;
        this.superClass = superClass;
        this.interfaces = interfaces;
        this.classOverride = classOverride;
        this.commonLoader = commonLoader;
        this.cw = new ClassWriter(3) {
            @Override
            protected String getCommonSuperClass(final String type1, final String type2) {
                return JavaAdapterBytecodeGenerator.this.getCommonSuperClass(type1, type2);
            }
        };
        this.superClassName = Type.getInternalName(superClass);
        this.generatedClassName = getGeneratedClassName(superClass, interfaces);
        this.cw.visit(52, 33, this.generatedClassName, null, this.superClassName, getInternalTypeNames(interfaces));
        this.generateField("global", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        this.generateField("delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        this.gatherMethods(superClass);
        this.gatherMethods(interfaces);
        if (this.abstractMethodNames.size() == 1) {
            this.samName = this.abstractMethodNames.iterator().next();
            this.generateField("callThis", JavaAdapterBytecodeGenerator.OBJECT_TYPE_DESCRIPTOR);
            this.generateField("isFunction", JavaAdapterBytecodeGenerator.BOOLEAN_TYPE_DESCRIPTOR);
        }
        else {
            this.samName = null;
        }
        if (classOverride) {
            this.generateClassInit();
        }
        this.autoConvertibleFromFunction = this.generateConstructors();
        this.generateMethods();
        this.generateSuperMethods();
        if (this.hasExplicitFinalizer) {
            this.generateFinalizerMethods();
        }
        this.cw.visitEnd();
    }
    
    private void generateField(final String name, final String fieldDesc) {
        this.cw.visitField(0x12 | (this.classOverride ? 8 : 0), name, fieldDesc, null, null).visitEnd();
    }
    
    JavaAdapterClassLoader createAdapterClassLoader() {
        return new JavaAdapterClassLoader(this.generatedClassName, this.cw.toByteArray());
    }
    
    boolean isAutoConvertibleFromFunction() {
        return this.autoConvertibleFromFunction;
    }
    
    private static String getGeneratedClassName(final Class<?> superType, final List<Class<?>> interfaces) {
        final Class<?> namingType = (superType == Object.class) ? (interfaces.isEmpty() ? Object.class : interfaces.get(0)) : superType;
        final String namingTypeName = Type.getInternalName(namingType);
        final StringBuilder buf = new StringBuilder();
        buf.append("com/extendedclip/deluxemenus/libs/nashorn/javaadapters/").append(namingTypeName.replace('/', '_'));
        final Iterator<Class<?>> it = interfaces.iterator();
        if (superType == Object.class && it.hasNext()) {
            it.next();
        }
        while (it.hasNext()) {
            buf.append("$$").append(it.next().getSimpleName());
        }
        return buf.substring();
    }
    
    private static String[] getInternalTypeNames(final List<Class<?>> classes) {
        final int interfaceCount = classes.size();
        final String[] interfaceNames = new String[interfaceCount];
        for (int i = 0; i < interfaceCount; ++i) {
            interfaceNames[i] = Type.getInternalName(classes.get(i));
        }
        return interfaceNames;
    }
    
    private void generateClassInit() {
        final InstructionAdapter mv = new InstructionAdapter(this.cw.visitMethod(8, "<clinit>", JavaAdapterBytecodeGenerator.VOID_METHOD_DESCRIPTOR, null, null));
        JavaAdapterBytecodeGenerator.GET_NON_NULL_GLOBAL.invoke(mv);
        mv.putstatic(this.generatedClassName, "global", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        JavaAdapterBytecodeGenerator.GET_CLASS_OVERRIDES.invoke(mv);
        if (this.samName != null) {
            mv.dup();
            mv.instanceOf(JavaAdapterBytecodeGenerator.SCRIPT_FUNCTION_TYPE);
            mv.dup();
            mv.putstatic(this.generatedClassName, "isFunction", JavaAdapterBytecodeGenerator.BOOLEAN_TYPE_DESCRIPTOR);
            final Label notFunction = new Label();
            mv.ifeq(notFunction);
            mv.dup();
            mv.checkcast(JavaAdapterBytecodeGenerator.SCRIPT_FUNCTION_TYPE);
            this.emitInitCallThis(mv);
            mv.visitLabel(notFunction);
        }
        mv.putstatic(this.generatedClassName, "delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        endInitMethod(mv);
    }
    
    private void emitInitCallThis(final InstructionAdapter mv) {
        this.loadField(mv, "global", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        JavaAdapterBytecodeGenerator.GET_CALL_THIS.invoke(mv);
        if (this.classOverride) {
            mv.putstatic(this.generatedClassName, "callThis", JavaAdapterBytecodeGenerator.OBJECT_TYPE_DESCRIPTOR);
        }
        else {
            mv.putfield(this.generatedClassName, "callThis", JavaAdapterBytecodeGenerator.OBJECT_TYPE_DESCRIPTOR);
        }
    }
    
    private boolean generateConstructors() {
        boolean gotCtor = false;
        boolean canBeAutoConverted = false;
        for (final Constructor<?> ctor : this.superClass.getDeclaredConstructors()) {
            final int modifier = ctor.getModifiers();
            if ((modifier & 0x5) != 0x0 && !isCallerSensitive(ctor)) {
                canBeAutoConverted |= this.generateConstructors(ctor);
                gotCtor = true;
            }
        }
        if (!gotCtor) {
            throw JavaAdapterFactory.adaptationException(JavaAdapterFactory.ErrorOutcome.NO_ACCESSIBLE_CONSTRUCTOR, this.superClass.getCanonicalName());
        }
        return canBeAutoConverted;
    }
    
    private boolean generateConstructors(final Constructor<?> ctor) {
        if (this.classOverride) {
            this.generateDelegatingConstructor(ctor);
            return false;
        }
        this.generateOverridingConstructor(ctor, false);
        if (this.samName == null) {
            return false;
        }
        this.generateOverridingConstructor(ctor, true);
        return ctor.getParameterTypes().length == 0;
    }
    
    private void generateDelegatingConstructor(final Constructor<?> ctor) {
        final Type originalCtorType = Type.getType(ctor);
        final Type[] argTypes = originalCtorType.getArgumentTypes();
        final InstructionAdapter mv = new InstructionAdapter(this.cw.visitMethod(0x1 | (ctor.isVarArgs() ? 128 : 0), "<init>", Type.getMethodDescriptor(originalCtorType.getReturnType(), argTypes), null, null));
        mv.visitCode();
        this.emitSuperConstructorCall(mv, originalCtorType.getDescriptor());
        endInitMethod(mv);
    }
    
    private void generateOverridingConstructor(final Constructor<?> ctor, final boolean fromFunction) {
        final Type originalCtorType = Type.getType(ctor);
        final Type[] originalArgTypes = originalCtorType.getArgumentTypes();
        final int argLen = originalArgTypes.length;
        final Type[] newArgTypes = new Type[argLen + 1];
        final Type extraArgumentType = fromFunction ? JavaAdapterBytecodeGenerator.SCRIPT_FUNCTION_TYPE : JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE;
        newArgTypes[argLen] = extraArgumentType;
        System.arraycopy(originalArgTypes, 0, newArgTypes, 0, argLen);
        final InstructionAdapter mv = new InstructionAdapter(this.cw.visitMethod(1, "<init>", Type.getMethodDescriptor(originalCtorType.getReturnType(), newArgTypes), null, null));
        mv.visitCode();
        final int extraArgOffset = this.emitSuperConstructorCall(mv, originalCtorType.getDescriptor());
        mv.visitVarInsn(25, 0);
        JavaAdapterBytecodeGenerator.GET_NON_NULL_GLOBAL.invoke(mv);
        mv.putfield(this.generatedClassName, "global", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        mv.visitVarInsn(25, 0);
        mv.visitVarInsn(25, extraArgOffset);
        mv.putfield(this.generatedClassName, "delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        if (fromFunction) {
            mv.visitVarInsn(25, 0);
            mv.iconst(1);
            mv.putfield(this.generatedClassName, "isFunction", JavaAdapterBytecodeGenerator.BOOLEAN_TYPE_DESCRIPTOR);
            mv.visitVarInsn(25, 0);
            mv.visitVarInsn(25, extraArgOffset);
            this.emitInitCallThis(mv);
        }
        endInitMethod(mv);
        if (!fromFunction) {
            newArgTypes[argLen] = JavaAdapterBytecodeGenerator.OBJECT_TYPE;
            final InstructionAdapter mv2 = new InstructionAdapter(this.cw.visitMethod(1, "<init>", Type.getMethodDescriptor(originalCtorType.getReturnType(), newArgTypes), null, null));
            this.generateOverridingConstructorWithObjectParam(mv2, originalCtorType.getDescriptor());
        }
    }
    
    private void generateOverridingConstructorWithObjectParam(final InstructionAdapter mv, final String ctorDescriptor) {
        mv.visitCode();
        final int extraArgOffset = this.emitSuperConstructorCall(mv, ctorDescriptor);
        mv.visitVarInsn(25, extraArgOffset);
        mv.instanceOf(JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_MIRROR_TYPE);
        final Label notMirror = new Label();
        mv.ifeq(notMirror);
        mv.visitVarInsn(25, 0);
        mv.visitVarInsn(25, extraArgOffset);
        mv.iconst(0);
        JavaAdapterBytecodeGenerator.UNWRAP_MIRROR.invoke(mv);
        mv.putfield(this.generatedClassName, "delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        mv.visitVarInsn(25, 0);
        mv.visitVarInsn(25, extraArgOffset);
        mv.iconst(1);
        JavaAdapterBytecodeGenerator.UNWRAP_MIRROR.invoke(mv);
        mv.putfield(this.generatedClassName, "global", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        final Label done = new Label();
        if (this.samName != null) {
            mv.visitVarInsn(25, 0);
            mv.getfield(this.generatedClassName, "delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
            mv.instanceOf(JavaAdapterBytecodeGenerator.SCRIPT_FUNCTION_TYPE);
            mv.ifeq(done);
            mv.visitVarInsn(25, 0);
            mv.iconst(1);
            mv.putfield(this.generatedClassName, "isFunction", JavaAdapterBytecodeGenerator.BOOLEAN_TYPE_DESCRIPTOR);
            mv.visitVarInsn(25, 0);
            mv.dup();
            mv.getfield(this.generatedClassName, "delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
            mv.checkcast(JavaAdapterBytecodeGenerator.SCRIPT_FUNCTION_TYPE);
            this.emitInitCallThis(mv);
            mv.goTo(done);
        }
        mv.visitLabel(notMirror);
        mv.visitVarInsn(25, extraArgOffset);
        JavaAdapterBytecodeGenerator.NOT_AN_OBJECT.invoke(mv);
        mv.visitLabel(done);
        endInitMethod(mv);
    }
    
    private static void endInitMethod(final InstructionAdapter mv) {
        mv.visitInsn(177);
        endMethod(mv);
    }
    
    private static void endMethod(final InstructionAdapter mv) {
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }
    
    private void generateMethods() {
        for (final MethodInfo mi : this.methodInfos) {
            this.generateMethod(mi);
        }
    }
    
    private void generateMethod(final MethodInfo mi) {
        final Method method = mi.method;
        final Class<?>[] exceptions = method.getExceptionTypes();
        final String[] exceptionNames = getExceptionNames(exceptions);
        final MethodType type = mi.type;
        final String methodDesc = type.toMethodDescriptorString();
        final String name = mi.getName();
        final Type asmType = Type.getMethodType(methodDesc);
        final Type[] asmArgTypes = asmType.getArgumentTypes();
        final InstructionAdapter mv = new InstructionAdapter(this.cw.visitMethod(getAccessModifiers(method), name, methodDesc, null, exceptionNames));
        mv.visitCode();
        final Class<?> returnType = type.returnType();
        final Type asmReturnType = Type.getType(returnType);
        int nextLocalVar = 1;
        for (final Type t : asmArgTypes) {
            nextLocalVar += t.getSize();
        }
        final int globalRestoringRunnableVar = nextLocalVar++;
        this.loadField(mv, "global", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        JavaAdapterBytecodeGenerator.SET_GLOBAL.invoke(mv);
        mv.visitVarInsn(58, globalRestoringRunnableVar);
        final Label tryBlockStart = new Label();
        mv.visitLabel(tryBlockStart);
        final Label callCallee = new Label();
        final Label defaultBehavior = new Label();
        if (this.samName != null) {
            this.loadField(mv, "isFunction", JavaAdapterBytecodeGenerator.BOOLEAN_TYPE_DESCRIPTOR);
            if (name.equals(this.samName)) {
                final Label notFunction = new Label();
                mv.ifeq(notFunction);
                this.loadField(mv, "delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
                this.loadField(mv, "callThis", JavaAdapterBytecodeGenerator.OBJECT_TYPE_DESCRIPTOR);
                mv.goTo(callCallee);
                mv.visitLabel(notFunction);
            }
            else {
                mv.ifne(defaultBehavior);
            }
        }
        if (name.equals("toString")) {
            this.loadField(mv, "delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
            JavaAdapterBytecodeGenerator.HAS_OWN_TO_STRING.invoke(mv);
            mv.ifeq(defaultBehavior);
        }
        this.loadField(mv, "delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        mv.ifnull(defaultBehavior);
        this.loadField(mv, "delegate", JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE_DESCRIPTOR);
        mv.dup();
        final String encodedName = NameCodec.encode(name);
        mv.visitInvokeDynamicInsn(encodedName, JavaAdapterBytecodeGenerator.GET_METHOD_PROPERTY_METHOD_DESCRIPTOR, JavaAdapterBytecodeGenerator.BOOTSTRAP_HANDLE, 2);
        mv.visitLdcInsn(name);
        JavaAdapterBytecodeGenerator.CHECK_FUNCTION.invoke(mv);
        final Label hasFunction = new Label();
        mv.dup();
        mv.ifnonnull(hasFunction);
        mv.pop2();
        mv.visitLabel(defaultBehavior);
        final Runnable emitFinally = () -> emitFinally(mv, globalRestoringRunnableVar);
        final Label normalFinally = new Label();
        if (Modifier.isAbstract(method.getModifiers())) {
            JavaAdapterBytecodeGenerator.UNSUPPORTED.invoke(mv);
            mv.athrow();
        }
        else {
            this.emitSuperCall(mv, method.getDeclaringClass(), name, methodDesc);
            mv.goTo(normalFinally);
        }
        mv.visitLabel(hasFunction);
        mv.swap();
        mv.visitLabel(callCallee);
        int varOffset = 1;
        final boolean isVarArgCall = getParamListLengthInSlots(asmArgTypes) > 253;
        for (final Type t2 : asmArgTypes) {
            mv.load(varOffset, t2);
            convertParam(mv, t2, isVarArgCall);
            varOffset += t2.getSize();
        }
        if (isVarArgCall) {
            mv.visitInvokeDynamicInsn(NameCodec.EMPTY_NAME, getArrayCreatorMethodType(type).toMethodDescriptorString(), JavaAdapterBytecodeGenerator.CREATE_ARRAY_BOOTSTRAP_HANDLE, new Object[0]);
        }
        mv.visitInvokeDynamicInsn(encodedName, getCallMethodType(isVarArgCall, type).toMethodDescriptorString(), JavaAdapterBytecodeGenerator.BOOTSTRAP_HANDLE, 8);
        convertReturnValue(mv, returnType);
        mv.visitLabel(normalFinally);
        emitFinally.run();
        mv.areturn(asmReturnType);
        final boolean throwableDeclared = isThrowableDeclared(exceptions);
        Label throwableHandler;
        if (!throwableDeclared) {
            throwableHandler = new Label();
            mv.visitLabel(throwableHandler);
            JavaAdapterBytecodeGenerator.WRAP_THROWABLE.invoke(mv);
        }
        else {
            throwableHandler = null;
        }
        final Label rethrowHandler = new Label();
        mv.visitLabel(rethrowHandler);
        emitFinally.run();
        mv.athrow();
        if (throwableDeclared) {
            mv.visitTryCatchBlock(tryBlockStart, normalFinally, rethrowHandler, JavaAdapterBytecodeGenerator.THROWABLE_TYPE_NAME);
            assert throwableHandler == null;
        }
        else {
            mv.visitTryCatchBlock(tryBlockStart, normalFinally, rethrowHandler, JavaAdapterBytecodeGenerator.RUNTIME_EXCEPTION_TYPE_NAME);
            mv.visitTryCatchBlock(tryBlockStart, normalFinally, rethrowHandler, JavaAdapterBytecodeGenerator.ERROR_TYPE_NAME);
            for (final String excName : exceptionNames) {
                mv.visitTryCatchBlock(tryBlockStart, normalFinally, rethrowHandler, excName);
            }
            mv.visitTryCatchBlock(tryBlockStart, normalFinally, throwableHandler, JavaAdapterBytecodeGenerator.THROWABLE_TYPE_NAME);
        }
        endMethod(mv);
    }
    
    private static MethodType getCallMethodType(final boolean isVarArgCall, final MethodType type) {
        Class<?>[] callParamTypes;
        if (isVarArgCall) {
            callParamTypes = new Class[] { Object.class, Object.class, Object[].class };
        }
        else {
            final Class<?>[] origParamTypes = type.parameterArray();
            callParamTypes = new Class[origParamTypes.length + 2];
            callParamTypes[1] = (callParamTypes[0] = Object.class);
            for (int i = 0; i < origParamTypes.length; ++i) {
                callParamTypes[i + 2] = getNashornParamType(origParamTypes[i], false);
            }
        }
        return MethodType.methodType(getNashornReturnType(type.returnType()), callParamTypes);
    }
    
    private static MethodType getArrayCreatorMethodType(final MethodType type) {
        final Class<?>[] callParamTypes = type.parameterArray();
        for (int i = 0; i < callParamTypes.length; ++i) {
            callParamTypes[i] = getNashornParamType(callParamTypes[i], true);
        }
        return MethodType.methodType(Object[].class, callParamTypes);
    }
    
    private static Class<?> getNashornParamType(final Class<?> clazz, final boolean varArg) {
        if (clazz == Byte.TYPE || clazz == Short.TYPE) {
            return Integer.TYPE;
        }
        if (clazz == Float.TYPE) {
            return (Class<?>)(varArg ? Object.class : Double.TYPE);
        }
        if (!clazz.isPrimitive() || clazz == Long.TYPE || clazz == Character.TYPE) {
            return Object.class;
        }
        return clazz;
    }
    
    private static Class<?> getNashornReturnType(final Class<?> clazz) {
        if (clazz == Byte.TYPE || clazz == Short.TYPE) {
            return Integer.TYPE;
        }
        if (clazz == Float.TYPE) {
            return Double.TYPE;
        }
        if (clazz == Void.TYPE || clazz == Character.TYPE) {
            return Object.class;
        }
        return clazz;
    }
    
    private void loadField(final InstructionAdapter mv, final String name, final String desc) {
        if (this.classOverride) {
            mv.getstatic(this.generatedClassName, name, desc);
        }
        else {
            mv.visitVarInsn(25, 0);
            mv.getfield(this.generatedClassName, name, desc);
        }
    }
    
    private static void convertReturnValue(final InstructionAdapter mv, final Class<?> origReturnType) {
        if (origReturnType == Void.TYPE) {
            mv.pop();
        }
        else if (origReturnType == Object.class) {
            JavaAdapterBytecodeGenerator.EXPORT_RETURN_VALUE.invoke(mv);
        }
        else if (origReturnType == Byte.TYPE) {
            mv.visitInsn(145);
        }
        else if (origReturnType == Short.TYPE) {
            mv.visitInsn(147);
        }
        else if (origReturnType == Float.TYPE) {
            mv.visitInsn(144);
        }
        else if (origReturnType == Character.TYPE) {
            JavaAdapterBytecodeGenerator.TO_CHAR_PRIMITIVE.invoke(mv);
        }
    }
    
    private static void convertParam(final InstructionAdapter mv, final Type t, final boolean varArg) {
        switch (t.getSort()) {
            case 2: {
                JavaAdapterBytecodeGenerator.CHAR_VALUE_OF.invoke(mv);
                break;
            }
            case 6: {
                mv.visitInsn(141);
                if (varArg) {
                    JavaAdapterBytecodeGenerator.DOUBLE_VALUE_OF.invoke(mv);
                    break;
                }
                break;
            }
            case 7: {
                JavaAdapterBytecodeGenerator.LONG_VALUE_OF.invoke(mv);
                break;
            }
            case 10: {
                if (t.equals(JavaAdapterBytecodeGenerator.OBJECT_TYPE)) {
                    JavaAdapterBytecodeGenerator.UNWRAP.invoke(mv);
                    break;
                }
                break;
            }
        }
    }
    
    private static int getParamListLengthInSlots(final Type[] paramTypes) {
        int len = paramTypes.length;
        for (final Type t : paramTypes) {
            final int sort = t.getSort();
            if (sort == 6 || sort == 8) {
                ++len;
            }
        }
        return len;
    }
    
    private static void emitFinally(final InstructionAdapter mv, final int globalRestoringRunnableVar) {
        mv.visitVarInsn(25, globalRestoringRunnableVar);
        JavaAdapterBytecodeGenerator.RUN.invoke(mv);
    }
    
    private static boolean isThrowableDeclared(final Class<?>[] exceptions) {
        for (final Class<?> exception : exceptions) {
            if (exception == Throwable.class) {
                return true;
            }
        }
        return false;
    }
    
    private void generateSuperMethods() {
        for (final MethodInfo mi : this.methodInfos) {
            if (!Modifier.isAbstract(mi.method.getModifiers())) {
                this.generateSuperMethod(mi);
            }
        }
    }
    
    private void generateSuperMethod(final MethodInfo mi) {
        final Method method = mi.method;
        final String methodDesc = mi.type.toMethodDescriptorString();
        final String name = mi.getName();
        final InstructionAdapter mv = new InstructionAdapter(this.cw.visitMethod(getAccessModifiers(method), "super$" + name, methodDesc, (String)null, getExceptionNames(method.getExceptionTypes())));
        mv.visitCode();
        this.emitSuperCall(mv, method.getDeclaringClass(), name, methodDesc);
        mv.areturn(Type.getType(mi.type.returnType()));
        endMethod(mv);
    }
    
    private Class<?> findInvokespecialOwnerFor(final Class<?> cl) {
        assert Modifier.isInterface(cl.getModifiers()) : cl + " is not an interface";
        if (cl.isAssignableFrom(this.superClass)) {
            return this.superClass;
        }
        for (final Class<?> iface : this.interfaces) {
            if (cl.isAssignableFrom(iface)) {
                return iface;
            }
        }
        throw new AssertionError("can't find the class/interface that extends " + cl);
    }
    
    private int emitSuperConstructorCall(final InstructionAdapter mv, final String methodDesc) {
        return this.emitSuperCall(mv, null, "<init>", methodDesc, true);
    }
    
    private void emitSuperCall(final InstructionAdapter mv, final Class<?> owner, final String name, final String methodDesc) {
        this.emitSuperCall(mv, owner, name, methodDesc, false);
    }
    
    private int emitSuperCall(final InstructionAdapter mv, final Class<?> owner, final String name, final String methodDesc, final boolean constructor) {
        mv.visitVarInsn(25, 0);
        int nextParam = 1;
        final Type methodType = Type.getMethodType(methodDesc);
        for (final Type t : methodType.getArgumentTypes()) {
            mv.load(nextParam, t);
            nextParam += t.getSize();
        }
        if (!constructor && Modifier.isInterface(owner.getModifiers())) {
            final Class<?> superType = this.findInvokespecialOwnerFor(owner);
            mv.visitMethodInsn(183, Type.getInternalName(superType), name, methodDesc, Modifier.isInterface(superType.getModifiers()));
        }
        else {
            mv.invokespecial(this.superClassName, name, methodDesc, false);
        }
        return nextParam;
    }
    
    private void generateFinalizerMethods() {
        this.generateFinalizerDelegate();
        this.generateFinalizerOverride();
    }
    
    private void generateFinalizerDelegate() {
        final InstructionAdapter mv = new InstructionAdapter(this.cw.visitMethod(10, "$$nashornFinalizerDelegate", JavaAdapterBytecodeGenerator.FINALIZER_DELEGATE_METHOD_DESCRIPTOR, null, null));
        mv.visitVarInsn(25, 0);
        mv.checkcast(Type.getType("L" + this.generatedClassName));
        mv.invokespecial(this.superClassName, "finalize", JavaAdapterBytecodeGenerator.VOID_METHOD_DESCRIPTOR, false);
        mv.visitInsn(177);
        endMethod(mv);
    }
    
    private void generateFinalizerOverride() {
        final InstructionAdapter mv = new InstructionAdapter(this.cw.visitMethod(1, "finalize", JavaAdapterBytecodeGenerator.VOID_METHOD_DESCRIPTOR, null, null));
        mv.aconst(new Handle(6, this.generatedClassName, "$$nashornFinalizerDelegate", JavaAdapterBytecodeGenerator.FINALIZER_DELEGATE_METHOD_DESCRIPTOR, false));
        mv.visitVarInsn(25, 0);
        JavaAdapterBytecodeGenerator.INVOKE_NO_PERMISSIONS.invoke(mv);
        mv.visitInsn(177);
        endMethod(mv);
    }
    
    private static String[] getExceptionNames(final Class<?>[] exceptions) {
        final String[] exceptionNames = new String[exceptions.length];
        for (int i = 0; i < exceptions.length; ++i) {
            exceptionNames[i] = Type.getInternalName(exceptions[i]);
        }
        return exceptionNames;
    }
    
    private static int getAccessModifiers(final Method method) {
        return 0x1 | (method.isVarArgs() ? 128 : 0);
    }
    
    private void gatherMethods(final Class<?> type) {
        if (Modifier.isPublic(type.getModifiers())) {
            final Method[] array;
            final Method[] typeMethods = array = (type.isInterface() ? type.getMethods() : type.getDeclaredMethods());
            for (final Method typeMethod : array) {
                final String name = typeMethod.getName();
                if (!name.startsWith("super$")) {
                    final int m = typeMethod.getModifiers();
                    if (!Modifier.isStatic(m)) {
                        if (Modifier.isPublic(m) || Modifier.isProtected(m)) {
                            if (name.equals("finalize") && typeMethod.getParameterCount() == 0) {
                                if (type != Object.class) {
                                    this.hasExplicitFinalizer = true;
                                    if (Modifier.isFinal(m)) {
                                        throw JavaAdapterFactory.adaptationException(JavaAdapterFactory.ErrorOutcome.FINAL_FINALIZER, type.getCanonicalName());
                                    }
                                }
                            }
                            else {
                                final MethodInfo mi = new MethodInfo(typeMethod);
                                if (Modifier.isFinal(m) || isCallerSensitive(typeMethod)) {
                                    this.finalMethods.add(mi);
                                }
                                else if (!this.finalMethods.contains(mi) && this.methodInfos.add(mi) && Modifier.isAbstract(m)) {
                                    this.abstractMethodNames.add(mi.getName());
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!type.isInterface()) {
            final Class<?> superType = type.getSuperclass();
            if (superType != null) {
                this.gatherMethods(superType);
            }
            for (final Class<?> itf : type.getInterfaces()) {
                this.gatherMethods(itf);
            }
        }
    }
    
    private void gatherMethods(final List<Class<?>> classes) {
        for (final Class<?> c : classes) {
            this.gatherMethods(c);
        }
    }
    
    private static Collection<MethodInfo> getExcludedMethods() {
        return AccessController.doPrivileged(() -> {
            try {
                return List.of(new MethodInfo(Object.class, "finalize", (Class<?>[])new Class[0]), new MethodInfo(Object.class, "clone", (Class<?>[])new Class[0]));
            }
            catch (final NoSuchMethodException e) {
                throw new AssertionError((Object)e);
            }
        }, JavaAdapterBytecodeGenerator.GET_DECLARED_MEMBERS_ACC_CTXT);
    }
    
    private String getCommonSuperClass(final String type1, final String type2) {
        try {
            final Class<?> c1 = Class.forName(type1.replace('/', '.'), false, this.commonLoader);
            final Class<?> c2 = Class.forName(type2.replace('/', '.'), false, this.commonLoader);
            if (c1.isAssignableFrom(c2)) {
                return type1;
            }
            if (c2.isAssignableFrom(c1)) {
                return type2;
            }
            if (c1.isInterface() || c2.isInterface()) {
                return JavaAdapterBytecodeGenerator.OBJECT_TYPE.getInternalName();
            }
            return assignableSuperClass(c1, c2).getName().replace('.', '/');
        }
        catch (final ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    
    private static Class<?> assignableSuperClass(final Class<?> c1, final Class<?> c2) {
        final Class<?> superClass = c1.getSuperclass();
        return superClass.isAssignableFrom(c2) ? superClass : assignableSuperClass(superClass, c2);
    }
    
    private static boolean isCallerSensitive(final Executable e) {
        for (final Annotation ann : e.getAnnotations()) {
            if ("jdk.internal.reflect.CallerSensitive".equals(ann.annotationType().getName())) {
                return true;
            }
        }
        return false;
    }
    
    private static CompilerConstants.Call lookupServiceMethod(final String name, final Class<?> rtype, final Class<?>... ptypes) {
        return CompilerConstants.staticCallNoLookup(JavaAdapterServices.class, name, rtype, ptypes);
    }
    
    static {
        OBJECT_TYPE = Type.getType(Object.class);
        SCRIPT_OBJECT_TYPE = Type.getType(ScriptObject.class);
        SCRIPT_FUNCTION_TYPE = Type.getType(ScriptFunction.class);
        SCRIPT_OBJECT_MIRROR_TYPE = Type.getType(ScriptObjectMirror.class);
        CHECK_FUNCTION = lookupServiceMethod("checkFunction", ScriptFunction.class, Object.class, String.class);
        EXPORT_RETURN_VALUE = lookupServiceMethod("exportReturnValue", Object.class, Object.class);
        GET_CALL_THIS = lookupServiceMethod("getCallThis", Object.class, ScriptFunction.class, Object.class);
        GET_CLASS_OVERRIDES = lookupServiceMethod("getClassOverrides", ScriptObject.class, (Class<?>[])new Class[0]);
        GET_NON_NULL_GLOBAL = lookupServiceMethod("getNonNullGlobal", ScriptObject.class, (Class<?>[])new Class[0]);
        HAS_OWN_TO_STRING = lookupServiceMethod("hasOwnToString", Boolean.TYPE, ScriptObject.class);
        INVOKE_NO_PERMISSIONS = lookupServiceMethod("invokeNoPermissions", Void.TYPE, MethodHandle.class, Object.class);
        NOT_AN_OBJECT = lookupServiceMethod("notAnObject", Void.TYPE, Object.class);
        SET_GLOBAL = lookupServiceMethod("setGlobal", Runnable.class, ScriptObject.class);
        TO_CHAR_PRIMITIVE = lookupServiceMethod("toCharPrimitive", Character.TYPE, Object.class);
        UNSUPPORTED = lookupServiceMethod("unsupported", UnsupportedOperationException.class, (Class<?>[])new Class[0]);
        WRAP_THROWABLE = lookupServiceMethod("wrapThrowable", RuntimeException.class, Throwable.class);
        UNWRAP_MIRROR = lookupServiceMethod("unwrapMirror", ScriptObject.class, Object.class, Boolean.TYPE);
        UNWRAP = CompilerConstants.staticCallNoLookup(ScriptUtils.class, "unwrap", Object.class, Object.class);
        CHAR_VALUE_OF = CompilerConstants.staticCallNoLookup(Character.class, "valueOf", Character.class, Character.TYPE);
        DOUBLE_VALUE_OF = CompilerConstants.staticCallNoLookup(Double.class, "valueOf", Double.class, Double.TYPE);
        LONG_VALUE_OF = CompilerConstants.staticCallNoLookup(Long.class, "valueOf", Long.class, Long.TYPE);
        RUN = CompilerConstants.interfaceCallNoLookup(Runnable.class, "run", Void.TYPE, (Class<?>[])new Class[0]);
        BOOTSTRAP_HANDLE = new Handle(6, Type.getInternalName(JavaAdapterServices.class), "bootstrap", MethodType.methodType(CallSite.class, MethodHandles.Lookup.class, String.class, MethodType.class, Integer.TYPE).toMethodDescriptorString(), false);
        CREATE_ARRAY_BOOTSTRAP_HANDLE = new Handle(6, Type.getInternalName(JavaAdapterServices.class), "createArrayBootstrap", MethodType.methodType(CallSite.class, MethodHandles.Lookup.class, String.class, MethodType.class).toMethodDescriptorString(), false);
        SCRIPT_OBJECT_TYPE_DESCRIPTOR = JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE.getDescriptor();
        OBJECT_TYPE_DESCRIPTOR = JavaAdapterBytecodeGenerator.OBJECT_TYPE.getDescriptor();
        BOOLEAN_TYPE_DESCRIPTOR = Type.BOOLEAN_TYPE.getDescriptor();
        RUNTIME_EXCEPTION_TYPE_NAME = Type.getInternalName(RuntimeException.class);
        ERROR_TYPE_NAME = Type.getInternalName(Error.class);
        THROWABLE_TYPE_NAME = Type.getInternalName(Throwable.class);
        GET_METHOD_PROPERTY_METHOD_DESCRIPTOR = Type.getMethodDescriptor(JavaAdapterBytecodeGenerator.OBJECT_TYPE, JavaAdapterBytecodeGenerator.SCRIPT_OBJECT_TYPE);
        VOID_METHOD_DESCRIPTOR = Type.getMethodDescriptor(Type.VOID_TYPE, new Type[0]);
        FINALIZER_DELEGATE_METHOD_DESCRIPTOR = Type.getMethodDescriptor(Type.VOID_TYPE, JavaAdapterBytecodeGenerator.OBJECT_TYPE);
        EXCLUDED = getExcludedMethods();
        GET_DECLARED_MEMBERS_ACC_CTXT = ClassAndLoader.createPermAccCtxt("accessDeclaredMembers");
    }
    
    private static class MethodInfo
    {
        private final Method method;
        private final MethodType type;
        
        private MethodInfo(final Class<?> clazz, final String name, final Class<?>... argTypes) throws NoSuchMethodException {
            this(clazz.getDeclaredMethod(name, argTypes));
        }
        
        private MethodInfo(final Method method) {
            this.method = method;
            this.type = Lookup.MH.type(method.getReturnType(), method.getParameterTypes());
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof MethodInfo && this.equals((MethodInfo)obj);
        }
        
        private boolean equals(final MethodInfo other) {
            return this.getName().equals(other.getName()) && this.type.equals((Object)other.type);
        }
        
        String getName() {
            return this.method.getName();
        }
        
        @Override
        public int hashCode() {
            return this.getName().hashCode() ^ this.type.hashCode();
        }
    }
}
