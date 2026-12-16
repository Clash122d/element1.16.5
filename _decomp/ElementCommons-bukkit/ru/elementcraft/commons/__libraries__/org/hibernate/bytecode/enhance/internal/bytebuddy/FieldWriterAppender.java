// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;

abstract class FieldWriterAppender implements ByteCodeAppender
{
    protected final TypeDescription managedCtClass;
    protected final FieldDescription.InDefinedShape persistentFieldAsDefined;
    
    private FieldWriterAppender(final TypeDescription managedCtClass, final FieldDescription.InDefinedShape persistentFieldAsDefined) {
        this.managedCtClass = managedCtClass;
        this.persistentFieldAsDefined = persistentFieldAsDefined;
    }
    
    static ByteCodeAppender of(final TypeDescription managedCtClass, final EnhancerImpl.AnnotatedFieldDescription persistentField) {
        if (!persistentField.isVisibleTo(managedCtClass)) {
            return new MethodDispatching(managedCtClass, persistentField.asDefined());
        }
        return new FieldWriting(managedCtClass, persistentField.asDefined());
    }
    
    @Override
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
        final TypeDescription dispatcherType = this.persistentFieldAsDefined.getType().isPrimitive() ? this.persistentFieldAsDefined.getType().asErasure() : TypeDescription.OBJECT;
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitMethodInsn(182, this.managedCtClass.getInternalName(), "$$_hibernate_getInterceptor", Type.getMethodDescriptor(Type.getType(PersistentAttributeInterceptor.class), new Type[0]), false);
        final Label noInterceptor = new Label();
        methodVisitor.visitJumpInsn(198, noInterceptor);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitMethodInsn(182, this.managedCtClass.getInternalName(), "$$_hibernate_getInterceptor", Type.getMethodDescriptor(Type.getType(PersistentAttributeInterceptor.class), new Type[0]), false);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitLdcInsn(this.persistentFieldAsDefined.getName());
        methodVisitor.visitVarInsn(25, 0);
        this.fieldRead(methodVisitor);
        methodVisitor.visitVarInsn(Type.getType(dispatcherType.getDescriptor()).getOpcode(21), 1);
        methodVisitor.visitMethodInsn(185, Type.getInternalName(PersistentAttributeInterceptor.class), "write" + EnhancerImpl.capitalize(dispatcherType.getSimpleName()), Type.getMethodDescriptor(Type.getType(dispatcherType.getDescriptor()), Type.getType(Object.class), Type.getType(String.class), Type.getType(dispatcherType.getDescriptor()), Type.getType(dispatcherType.getDescriptor())), true);
        if (!dispatcherType.isPrimitive()) {
            methodVisitor.visitTypeInsn(192, this.persistentFieldAsDefined.getType().asErasure().getInternalName());
        }
        this.fieldWrite(methodVisitor);
        methodVisitor.visitInsn(177);
        methodVisitor.visitLabel(noInterceptor);
        if (implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V6)) {
            methodVisitor.visitFrame(3, 0, null, 0, null);
        }
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitVarInsn(Type.getType(dispatcherType.getDescriptor()).getOpcode(21), 1);
        if (!dispatcherType.isPrimitive()) {
            methodVisitor.visitTypeInsn(192, this.persistentFieldAsDefined.getType().asErasure().getInternalName());
        }
        this.fieldWrite(methodVisitor);
        methodVisitor.visitInsn(177);
        return new Size(4 + 2 * this.persistentFieldAsDefined.getType().getStackSize().getSize(), instrumentedMethod.getStackSize());
    }
    
    protected abstract void fieldRead(final MethodVisitor p0);
    
    protected abstract void fieldWrite(final MethodVisitor p0);
    
    private static class FieldWriting extends FieldWriterAppender
    {
        private FieldWriting(final TypeDescription managedCtClass, final FieldDescription.InDefinedShape persistentFieldAsDefined) {
            super(managedCtClass, persistentFieldAsDefined);
        }
        
        @Override
        protected void fieldRead(final MethodVisitor methodVisitor) {
            methodVisitor.visitFieldInsn(180, this.persistentFieldAsDefined.getDeclaringType().asErasure().getInternalName(), this.persistentFieldAsDefined.getInternalName(), this.persistentFieldAsDefined.getDescriptor());
        }
        
        @Override
        protected void fieldWrite(final MethodVisitor methodVisitor) {
            methodVisitor.visitFieldInsn(181, this.persistentFieldAsDefined.getDeclaringType().asErasure().getInternalName(), this.persistentFieldAsDefined.getInternalName(), this.persistentFieldAsDefined.getDescriptor());
        }
    }
    
    private static class MethodDispatching extends FieldWriterAppender
    {
        private MethodDispatching(final TypeDescription managedCtClass, final FieldDescription.InDefinedShape persistentFieldAsDefined) {
            super(managedCtClass, persistentFieldAsDefined);
        }
        
        @Override
        protected void fieldRead(final MethodVisitor methodVisitor) {
            methodVisitor.visitMethodInsn(183, this.managedCtClass.getSuperClass().asErasure().getInternalName(), "$$_hibernate_read_" + this.persistentFieldAsDefined.getName(), Type.getMethodDescriptor(Type.getType(this.persistentFieldAsDefined.getType().asErasure().getDescriptor()), new Type[0]), false);
        }
        
        @Override
        protected void fieldWrite(final MethodVisitor methodVisitor) {
            methodVisitor.visitMethodInsn(183, this.managedCtClass.getSuperClass().asErasure().getInternalName(), "$$_hibernate_write_" + this.persistentFieldAsDefined.getName(), Type.getMethodDescriptor(Type.getType(Void.TYPE), Type.getType(this.persistentFieldAsDefined.getType().asErasure().getDescriptor())), false);
        }
    }
}
