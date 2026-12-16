// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal.aop;

import java.lang.reflect.InvocationHandler;
import java.util.Arrays;
import java.lang.invoke.MethodHandle;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$MethodVisitor;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$Handle;
import java.util.Iterator;
import java.util.Set;
import java.lang.reflect.Constructor;
import java.util.HashSet;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$ClassWriter;
import java.lang.reflect.Executable;
import java.util.Collection;
import java.lang.reflect.Method;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.inject.internal.asm.$Type;

final class Enhancer extends AbstractGlueGenerator
{
    private static final String HANDLERS_NAME = "GUICE$HANDLERS";
    private static final String HANDLERS_DESCRIPTOR = "[Ljava/lang/reflect/InvocationHandler;";
    private static final String HANDLER_TYPE;
    private static final String HANDLER_ARRAY_TYPE;
    private static final String INVOKERS_NAME = "GUICE$INVOKERS";
    private static final String INVOKERS_DESCRIPTOR = "Ljava/lang/invoke/MethodHandle;";
    private static final String CALLBACK_DESCRIPTOR = "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;";
    private static final String METAFACTORY_DESCRIPTOR = "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;";
    private static final $Type INDEX_TO_INVOKER_METHOD_TYPE;
    private static final $Type RAW_INVOKER_METHOD_TYPE;
    private static final $Type INVOKER_METHOD_TYPE;
    private final Map<Method, Method> bridgeDelegates;
    private final String checkcastToProxy;
    
    Enhancer(final Class<?> hostClass, final Map<Method, Method> bridgeDelegates) {
        super(hostClass, "$$EnhancerByGuice$$");
        this.bridgeDelegates = bridgeDelegates;
        this.checkcastToProxy = (ClassDefining.isAnonymousHost(hostClass) ? this.hostName : this.proxyName);
    }
    
    @Override
    protected byte[] generateGlue(final Collection<Executable> members) {
        final $ClassWriter cw = new $ClassWriter(1);
        cw.visit(52, 33, this.proxyName, null, this.hostName, null);
        cw.visitSource("<generated>", null);
        cw.visitField(25, "GUICE$INVOKERS", "Ljava/lang/invoke/MethodHandle;", null, null).visitEnd();
        this.setupInvokerTable(cw);
        this.generateTrampoline(cw, members);
        cw.visitField(18, "GUICE$HANDLERS", "[Ljava/lang/reflect/InvocationHandler;", null, null).visitEnd();
        final Set<Method> remainingBridgeMethods = new HashSet<Method>(this.bridgeDelegates.keySet());
        int methodIndex = 0;
        for (final Executable member : members) {
            if (member instanceof Constructor) {
                this.enhanceConstructor(cw, (Constructor<?>)member);
            }
            else {
                this.enhanceMethod(cw, (Method)member, methodIndex++);
                remainingBridgeMethods.remove(member);
            }
        }
        for (final Method method : remainingBridgeMethods) {
            final Method target = this.bridgeDelegates.get(method);
            if (target != null) {
                this.generateVirtualBridge(cw, method, target);
            }
        }
        cw.visitEnd();
        return cw.toByteArray();
    }
    
    private void setupInvokerTable(final $ClassWriter cw) {
        final $MethodVisitor mv = cw.visitMethod(10, "<clinit>", "()V", null, null);
        mv.visitCode();
        final $Handle trampolineHandle = new $Handle(6, this.proxyName, "GUICE$TRAMPOLINE", "(ILjava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", false);
        if (ClassDefining.isAnonymousHost(this.hostClass)) {
            mv.visitLdcInsn(trampolineHandle);
        }
        else {
            mv.visitMethodInsn(184, "java/lang/invoke/MethodHandles", "lookup", "()Ljava/lang/invoke/MethodHandles$Lookup;", false);
            mv.visitLdcInsn("apply");
            mv.visitLdcInsn(Enhancer.INDEX_TO_INVOKER_METHOD_TYPE);
            mv.visitLdcInsn(Enhancer.RAW_INVOKER_METHOD_TYPE);
            mv.visitLdcInsn(trampolineHandle);
            mv.visitLdcInsn(Enhancer.INVOKER_METHOD_TYPE);
            mv.visitMethodInsn(184, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false);
            mv.visitMethodInsn(182, "java/lang/invoke/CallSite", "getTarget", "()Ljava/lang/invoke/MethodHandle;", false);
        }
        mv.visitFieldInsn(179, this.proxyName, "GUICE$INVOKERS", "Ljava/lang/invoke/MethodHandle;");
        mv.visitInsn(177);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }
    
    private void enhanceConstructor(final $ClassWriter cw, final Constructor<?> constructor) {
        final String descriptor = $Type.getConstructorDescriptor(constructor);
        final String value = String.valueOf("([Ljava/lang/reflect/InvocationHandler;");
        final String value2 = String.valueOf(descriptor.substring(1));
        final String enhancedDescriptor = (value2.length() != 0) ? value.concat(value2) : new String(value);
        final $MethodVisitor mv = cw.visitMethod(1, "<init>", enhancedDescriptor, null, exceptionNames(constructor));
        mv.visitCode();
        mv.visitVarInsn(25, 0);
        mv.visitInsn(89);
        mv.visitVarInsn(25, 1);
        mv.visitFieldInsn(181, this.proxyName, "GUICE$HANDLERS", "[Ljava/lang/reflect/InvocationHandler;");
        int slot = 2;
        for (final Class<?> parameterType : constructor.getParameterTypes()) {
            slot += BytecodeTasks.loadArgument(mv, parameterType, slot);
        }
        mv.visitMethodInsn(183, this.hostName, "<init>", descriptor, false);
        mv.visitInsn(177);
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }
    
    private void enhanceMethod(final $ClassWriter cw, final Method method, final int methodIndex) {
        final $MethodVisitor mv = cw.visitMethod(0x10 | (method.getModifiers() & 0xFFFFFADF), method.getName(), $Type.getMethodDescriptor(method), null, exceptionNames(method));
        mv.visitVarInsn(25, 0);
        mv.visitInsn(89);
        mv.visitFieldInsn(180, this.proxyName, "GUICE$HANDLERS", "[Ljava/lang/reflect/InvocationHandler;");
        BytecodeTasks.pushInteger(mv, methodIndex);
        mv.visitInsn(50);
        mv.visitInsn(95);
        mv.visitInsn(1);
        BytecodeTasks.packArguments(mv, method.getParameterTypes());
        mv.visitMethodInsn(185, Enhancer.HANDLER_TYPE, "invoke", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", true);
        final Class<?> returnType = method.getReturnType();
        if (returnType == Void.TYPE) {
            mv.visitInsn(177);
        }
        else if (returnType.isPrimitive()) {
            final $Type primitiveType = $Type.getType(returnType);
            BytecodeTasks.unbox(mv, primitiveType);
            mv.visitInsn(primitiveType.getOpcode(172));
        }
        else {
            mv.visitTypeInsn(192, $Type.getInternalName(returnType));
            mv.visitInsn(176);
        }
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }
    
    @Override
    protected void generateConstructorInvoker(final $MethodVisitor mv, final Constructor<?> constructor) {
        final String descriptor = $Type.getConstructorDescriptor(constructor);
        final String value = String.valueOf("([Ljava/lang/reflect/InvocationHandler;");
        final String value2 = String.valueOf(descriptor.substring(1));
        final String enhancedDescriptor = (value2.length() != 0) ? value.concat(value2) : new String(value);
        mv.visitTypeInsn(187, this.proxyName);
        mv.visitInsn(89);
        mv.visitVarInsn(25, 1);
        mv.visitTypeInsn(192, Enhancer.HANDLER_ARRAY_TYPE);
        BytecodeTasks.unpackArguments(mv, constructor.getParameterTypes());
        mv.visitMethodInsn(183, this.proxyName, "<init>", enhancedDescriptor, false);
    }
    
    @Override
    protected void generateMethodInvoker(final $MethodVisitor mv, final Method method) {
        final Method target = this.bridgeDelegates.getOrDefault(method, method);
        final int invokeOpcode = (target != method) ? 182 : 183;
        mv.visitVarInsn(25, 1);
        mv.visitTypeInsn(192, this.checkcastToProxy);
        BytecodeTasks.unpackArguments(mv, target.getParameterTypes());
        mv.visitMethodInsn(invokeOpcode, this.hostName, target.getName(), $Type.getMethodDescriptor(target), false);
        final Class<?> returnType = target.getReturnType();
        if (returnType == Void.TYPE) {
            mv.visitInsn(1);
        }
        else if (returnType.isPrimitive()) {
            BytecodeTasks.box(mv, $Type.getType(returnType));
        }
    }
    
    private void generateVirtualBridge(final $ClassWriter cw, final Method bridge, final Method target) {
        final $MethodVisitor mv = cw.visitMethod(0x10 | (bridge.getModifiers() & 0xFFFFFADF), bridge.getName(), $Type.getMethodDescriptor(bridge), null, exceptionNames(bridge));
        mv.visitVarInsn(25, 0);
        mv.visitTypeInsn(192, this.checkcastToProxy);
        final Class<?>[] bridgeParameterTypes = bridge.getParameterTypes();
        final Class<?>[] targetParameterTypes = target.getParameterTypes();
        int slot = 1;
        for (int i = 0, len = targetParameterTypes.length; i < len; ++i) {
            final Class<?> parameterType = targetParameterTypes[i];
            slot += BytecodeTasks.loadArgument(mv, parameterType, slot);
            if (parameterType != bridgeParameterTypes[i]) {
                mv.visitTypeInsn(192, $Type.getInternalName(parameterType));
            }
        }
        mv.visitMethodInsn(182, this.hostName, target.getName(), $Type.getMethodDescriptor(target), false);
        final $Type returnType = $Type.getType(bridge.getReturnType());
        if (target.getReturnType() != bridge.getReturnType()) {
            mv.visitTypeInsn(192, returnType.getInternalName());
        }
        mv.visitInsn(returnType.getOpcode(172));
        mv.visitMaxs(0, 0);
        mv.visitEnd();
    }
    
    @Override
    protected MethodHandle lookupInvokerTable(final Class<?> glueClass) throws Throwable {
        return (MethodHandle)glueClass.getField("GUICE$INVOKERS").get(null);
    }
    
    private static String[] exceptionNames(final Executable member) {
        final Class<?>[] exceptionClasses = member.getExceptionTypes();
        final String[] exceptionNames = new String[exceptionClasses.length];
        Arrays.setAll(exceptionNames, i -> $Type.getInternalName(exceptionClasses[i]));
        return exceptionNames;
    }
    
    static {
        HANDLER_TYPE = $Type.getInternalName(InvocationHandler.class);
        HANDLER_ARRAY_TYPE = $Type.getInternalName(InvocationHandler[].class);
        INDEX_TO_INVOKER_METHOD_TYPE = $Type.getMethodType("(I)Ljava/util/function/BiFunction;");
        RAW_INVOKER_METHOD_TYPE = $Type.getMethodType("(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
        INVOKER_METHOD_TYPE = $Type.getMethodType("(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;");
    }
}
