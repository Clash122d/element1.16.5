// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import java.util.Objects;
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

abstract class FieldReaderAppender implements ByteCodeAppender
{
    protected final TypeDescription managedCtClass;
    protected final EnhancerImpl.AnnotatedFieldDescription persistentField;
    protected final FieldDescription.InDefinedShape persistentFieldAsDefined;
    
    private FieldReaderAppender(final TypeDescription managedCtClass, final EnhancerImpl.AnnotatedFieldDescription persistentField) {
        this.managedCtClass = managedCtClass;
        this.persistentField = persistentField;
        this.persistentFieldAsDefined = persistentField.asDefined();
    }
    
    static ByteCodeAppender of(final TypeDescription managedCtClass, final EnhancerImpl.AnnotatedFieldDescription persistentField) {
        if (!persistentField.isVisibleTo(managedCtClass)) {
            return new MethodDispatching(managedCtClass, persistentField);
        }
        return new FieldWriting(managedCtClass, persistentField);
    }
    
    @Override
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final MethodDescription instrumentedMethod) {
        final TypeDescription dispatcherType = this.persistentFieldAsDefined.getType().isPrimitive() ? this.persistentFieldAsDefined.getType().asErasure() : TypeDescription.OBJECT;
        if (!this.persistentField.asDefined().isFinal()) {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, this.managedCtClass.getInternalName(), "$$_hibernate_getInterceptor", Type.getMethodDescriptor(Type.getType(PersistentAttributeInterceptor.class), new Type[0]), false);
            final Label skip = new Label();
            methodVisitor.visitJumpInsn(198, skip);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitMethodInsn(182, this.managedCtClass.getInternalName(), "$$_hibernate_getInterceptor", Type.getMethodDescriptor(Type.getType(PersistentAttributeInterceptor.class), new Type[0]), false);
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitLdcInsn(this.persistentFieldAsDefined.getName());
            methodVisitor.visitVarInsn(25, 0);
            this.fieldRead(methodVisitor);
            methodVisitor.visitMethodInsn(185, Type.getInternalName(PersistentAttributeInterceptor.class), "read" + EnhancerImpl.capitalize(dispatcherType.getSimpleName()), Type.getMethodDescriptor(Type.getType(dispatcherType.getDescriptor()), Type.getType(Object.class), Type.getType(String.class), Type.getType(dispatcherType.getDescriptor())), true);
            if (!dispatcherType.isPrimitive()) {
                methodVisitor.visitTypeInsn(192, this.persistentFieldAsDefined.getType().asErasure().getInternalName());
            }
            this.fieldWrite(methodVisitor);
            methodVisitor.visitLabel(skip);
            if (implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V6)) {
                methodVisitor.visitFrame(3, 0, null, 0, null);
            }
        }
        methodVisitor.visitVarInsn(25, 0);
        this.fieldRead(methodVisitor);
        if (!this.persistentField.getType().isPrimitive() && !this.persistentField.getType().asErasure().getInternalName().equals(this.persistentFieldAsDefined.getType().asErasure().getInternalName())) {
            methodVisitor.visitTypeInsn(192, this.persistentField.getType().asErasure().getInternalName());
        }
        methodVisitor.visitInsn(Type.getType(this.persistentFieldAsDefined.getType().asErasure().getDescriptor()).getOpcode(172));
        return new Size(4 + this.persistentFieldAsDefined.getType().getStackSize().getSize(), instrumentedMethod.getStackSize());
    }
    
    protected abstract void fieldRead(final MethodVisitor p0);
    
    protected abstract void fieldWrite(final MethodVisitor p0);
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FieldReaderAppender that = (FieldReaderAppender)o;
        return Objects.equals(this.managedCtClass, that.managedCtClass) && Objects.equals(this.persistentField, that.persistentField) && Objects.equals(this.persistentFieldAsDefined, that.persistentFieldAsDefined);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.managedCtClass, this.persistentField, this.persistentFieldAsDefined);
    }
    
    private static class FieldWriting extends FieldReaderAppender
    {
        private FieldWriting(final TypeDescription managedCtClass, final EnhancerImpl.AnnotatedFieldDescription persistentField) {
            super(managedCtClass, persistentField);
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
    
    private static class MethodDispatching extends FieldReaderAppender
    {
        private MethodDispatching(final TypeDescription managedCtClass, final EnhancerImpl.AnnotatedFieldDescription persistentField) {
            super(managedCtClass, persistentField);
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
