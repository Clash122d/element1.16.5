// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.InstrumentedType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EmbeddedId;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.asm.Advice;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;

final class InlineDirtyCheckingHandler implements Implementation, ByteCodeAppender
{
    private static final String HELPER_TYPE_NAME;
    private static final Type PE_INTERCEPTABLE_TYPE;
    private static final Type OBJECT_TYPE;
    private static final Type STRING_TYPE;
    private final Implementation delegate;
    private final TypeDescription managedCtClass;
    private final FieldDescription.InDefinedShape persistentField;
    private final boolean applyLazyCheck;
    
    private InlineDirtyCheckingHandler(final Implementation delegate, final TypeDescription managedCtClass, final FieldDescription.InDefinedShape persistentField, final boolean applyLazyCheck) {
        this.delegate = delegate;
        this.managedCtClass = managedCtClass;
        this.persistentField = persistentField;
        this.applyLazyCheck = applyLazyCheck;
    }
    
    static Implementation wrap(final TypeDescription managedCtClass, final ByteBuddyEnhancementContext enhancementContext, final EnhancerImpl.AnnotatedFieldDescription persistentField, Implementation implementation) {
        if (enhancementContext.doDirtyCheckingInline(managedCtClass)) {
            if (enhancementContext.isCompositeClass(managedCtClass)) {
                implementation = Advice.to(CodeTemplates.CompositeDirtyCheckingHandler.class).wrap(implementation);
            }
            else if (!persistentField.hasAnnotation(Id.class) && !persistentField.hasAnnotation(EmbeddedId.class) && (!persistentField.getType().asErasure().isAssignableTo(Collection.class) || !enhancementContext.isMappedCollection(persistentField))) {
                implementation = new InlineDirtyCheckingHandler(implementation, managedCtClass, persistentField.asDefined(), enhancementContext.hasLazyLoadableAttributes(managedCtClass));
            }
            if (enhancementContext.isCompositeField(persistentField) && !persistentField.hasAnnotation(EmbeddedId.class) && !persistentField.getType().isRecord()) {
                Advice.WithCustomMapping advice = Advice.withCustomMapping();
                advice = (persistentField.isVisibleTo(managedCtClass) ? advice.bind(CodeTemplates.FieldValue.class, persistentField.getFieldDescription()) : advice.bind(CodeTemplates.FieldValue.class, new CodeTemplates.GetterMapping(persistentField.getFieldDescription(), persistentField.getGetter().get().getReturnType())));
                implementation = advice.bind(CodeTemplates.FieldName.class, persistentField.getName()).to(CodeTemplates.CompositeFieldDirtyCheckingHandler.class).wrap(implementation);
            }
        }
        return implementation;
    }
    
    @Override
    public ByteCodeAppender appender(final Target implementationTarget) {
        return new ByteCodeAppender.Compound(new ByteCodeAppender[] { this, this.delegate.appender(implementationTarget) });
    }
    
    @Override
    public InstrumentedType prepare(final InstrumentedType instrumentedType) {
        return this.delegate.prepare(instrumentedType);
    }
    
    @Override
    public Size apply(final MethodVisitor methodVisitor, final Context implementationContext, final MethodDescription instrumentedMethod) {
        if (this.applyLazyCheck) {
            methodVisitor.visitVarInsn(25, 0);
            methodVisitor.visitLdcInsn(this.persistentField.getName());
        }
        methodVisitor.visitVarInsn(Type.getType(this.persistentField.getType().asErasure().getDescriptor()).getOpcode(21), 1);
        methodVisitor.visitVarInsn(25, 0);
        if (this.persistentField.getDeclaringType().asErasure().equals(this.managedCtClass)) {
            methodVisitor.visitFieldInsn(180, this.persistentField.getDeclaringType().asErasure().getInternalName(), this.persistentField.getName(), this.persistentField.getDescriptor());
        }
        else {
            methodVisitor.visitMethodInsn(182, this.persistentField.getDeclaringType().asErasure().getInternalName(), "$$_hibernate_read_" + this.persistentField.getName(), Type.getMethodDescriptor(Type.getType(this.persistentField.getDescriptor()), new Type[0]), false);
        }
        int branchCode;
        if (this.applyLazyCheck) {
            if (this.persistentField.getType().isPrimitive()) {
                final Type fieldType = Type.getType(this.persistentField.getDescriptor());
                methodVisitor.visitMethodInsn(184, InlineDirtyCheckingHandler.HELPER_TYPE_NAME, "areEquals", Type.getMethodDescriptor(Type.BOOLEAN_TYPE, InlineDirtyCheckingHandler.PE_INTERCEPTABLE_TYPE, InlineDirtyCheckingHandler.STRING_TYPE, fieldType, fieldType), false);
            }
            else {
                methodVisitor.visitMethodInsn(184, InlineDirtyCheckingHandler.HELPER_TYPE_NAME, "areEquals", Type.getMethodDescriptor(Type.BOOLEAN_TYPE, InlineDirtyCheckingHandler.PE_INTERCEPTABLE_TYPE, InlineDirtyCheckingHandler.STRING_TYPE, InlineDirtyCheckingHandler.OBJECT_TYPE, InlineDirtyCheckingHandler.OBJECT_TYPE), false);
            }
            branchCode = 154;
        }
        else if (this.persistentField.getType().isPrimitive()) {
            if (this.persistentField.getType().represents(Long.TYPE)) {
                methodVisitor.visitInsn(148);
            }
            else if (this.persistentField.getType().represents(Float.TYPE)) {
                methodVisitor.visitInsn(149);
            }
            else if (this.persistentField.getType().represents(Double.TYPE)) {
                methodVisitor.visitInsn(151);
            }
            else {
                methodVisitor.visitInsn(100);
            }
            branchCode = 153;
        }
        else {
            methodVisitor.visitMethodInsn(184, Type.getInternalName(Objects.class), "deepEquals", Type.getMethodDescriptor(Type.BOOLEAN_TYPE, InlineDirtyCheckingHandler.OBJECT_TYPE, InlineDirtyCheckingHandler.OBJECT_TYPE), false);
            branchCode = 154;
        }
        final Label skip = new Label();
        methodVisitor.visitJumpInsn(branchCode, skip);
        methodVisitor.visitVarInsn(25, 0);
        methodVisitor.visitLdcInsn(this.persistentField.getName());
        methodVisitor.visitMethodInsn(182, this.managedCtClass.getInternalName(), "$$_hibernate_trackChange", Type.getMethodDescriptor(Type.VOID_TYPE, InlineDirtyCheckingHandler.STRING_TYPE), false);
        methodVisitor.visitLabel(skip);
        if (implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V6)) {
            methodVisitor.visitFrame(3, 0, null, 0, null);
        }
        return new Size(3 + 2 * this.persistentField.getType().asErasure().getStackSize().getSize(), instrumentedMethod.getStackSize());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || InlineDirtyCheckingHandler.class != o.getClass()) {
            return false;
        }
        final InlineDirtyCheckingHandler that = (InlineDirtyCheckingHandler)o;
        return Objects.equals(this.delegate, that.delegate) && Objects.equals(this.managedCtClass, that.managedCtClass) && Objects.equals(this.persistentField, that.persistentField);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.delegate, this.managedCtClass, this.persistentField);
    }
    
    static {
        HELPER_TYPE_NAME = Type.getInternalName(InlineDirtyCheckerEqualsHelper.class);
        PE_INTERCEPTABLE_TYPE = Type.getType(PersistentAttributeInterceptable.class);
        OBJECT_TYPE = Type.getType(Object.class);
        STRING_TYPE = Type.getType(String.class);
    }
}
