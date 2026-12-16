// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bytecode.constant;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.ClassFileVersion;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackSize;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.jar.asm.Type;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;

public enum ClassConstant implements StackManipulation
{
    VOID((Class<?>)Void.class), 
    BOOLEAN((Class<?>)Boolean.class), 
    BYTE((Class<?>)Byte.class), 
    SHORT((Class<?>)Short.class), 
    CHARACTER((Class<?>)Character.class), 
    INTEGER((Class<?>)Integer.class), 
    LONG((Class<?>)Long.class), 
    FLOAT((Class<?>)Float.class), 
    DOUBLE((Class<?>)Double.class);
    
    private static final Size SIZE;
    private static final String PRIMITIVE_TYPE_FIELD = "TYPE";
    private static final String CLASS_TYPE_INTERNAL_NAME = "Ljava/lang/Class;";
    private final String fieldOwnerInternalName;
    
    private ClassConstant(final Class<?> type) {
        this.fieldOwnerInternalName = Type.getInternalName(type);
    }
    
    public static StackManipulation of(final TypeDescription typeDescription) {
        if (!typeDescription.isPrimitive()) {
            return new ForReferenceType(typeDescription);
        }
        if (typeDescription.represents(Boolean.TYPE)) {
            return ClassConstant.BOOLEAN;
        }
        if (typeDescription.represents(Byte.TYPE)) {
            return ClassConstant.BYTE;
        }
        if (typeDescription.represents(Short.TYPE)) {
            return ClassConstant.SHORT;
        }
        if (typeDescription.represents(Character.TYPE)) {
            return ClassConstant.CHARACTER;
        }
        if (typeDescription.represents(Integer.TYPE)) {
            return ClassConstant.INTEGER;
        }
        if (typeDescription.represents(Long.TYPE)) {
            return ClassConstant.LONG;
        }
        if (typeDescription.represents(Float.TYPE)) {
            return ClassConstant.FLOAT;
        }
        if (typeDescription.represents(Double.TYPE)) {
            return ClassConstant.DOUBLE;
        }
        return ClassConstant.VOID;
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitFieldInsn(178, this.fieldOwnerInternalName, "TYPE", "Ljava/lang/Class;");
        return ClassConstant.SIZE;
    }
    
    static {
        SIZE = StackSize.SINGLE.toIncreasingSize();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ForReferenceType implements StackManipulation
    {
        private final TypeDescription typeDescription;
        
        protected ForReferenceType(final TypeDescription typeDescription) {
            this.typeDescription = typeDescription;
        }
        
        public boolean isValid() {
            return true;
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            if (implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V5) && this.typeDescription.isVisibleTo(implementationContext.getInstrumentedType())) {
                methodVisitor.visitLdcInsn(Type.getType(this.typeDescription.getDescriptor()));
            }
            else {
                methodVisitor.visitLdcInsn(this.typeDescription.getName());
                methodVisitor.visitMethodInsn(184, "java/lang/Class", "forName", "(Ljava/lang/String;)Ljava/lang/Class;", false);
            }
            return ClassConstant.SIZE;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((ForReferenceType)o).typeDescription));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
        }
    }
}
