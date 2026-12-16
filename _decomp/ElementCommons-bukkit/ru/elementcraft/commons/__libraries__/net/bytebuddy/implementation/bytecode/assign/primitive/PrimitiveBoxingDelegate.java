// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.primitive;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public enum PrimitiveBoxingDelegate
{
    BOOLEAN((Class<?>)Boolean.class, StackSize.ZERO, "valueOf", "(Z)Ljava/lang/Boolean;"), 
    BYTE((Class<?>)Byte.class, StackSize.ZERO, "valueOf", "(B)Ljava/lang/Byte;"), 
    SHORT((Class<?>)Short.class, StackSize.ZERO, "valueOf", "(S)Ljava/lang/Short;"), 
    CHARACTER((Class<?>)Character.class, StackSize.ZERO, "valueOf", "(C)Ljava/lang/Character;"), 
    INTEGER((Class<?>)Integer.class, StackSize.ZERO, "valueOf", "(I)Ljava/lang/Integer;"), 
    LONG((Class<?>)Long.class, StackSize.SINGLE, "valueOf", "(J)Ljava/lang/Long;"), 
    FLOAT((Class<?>)Float.class, StackSize.ZERO, "valueOf", "(F)Ljava/lang/Float;"), 
    DOUBLE((Class<?>)Double.class, StackSize.SINGLE, "valueOf", "(D)Ljava/lang/Double;");
    
    private final TypeDescription wrapperType;
    private final StackManipulation.Size size;
    private final String boxingMethodName;
    private final String boxingMethodDescriptor;
    
    private PrimitiveBoxingDelegate(final Class<?> wrapperType, final StackSize sizeDifference, final String boxingMethodName, final String boxingMethodDescriptor) {
        this.wrapperType = TypeDescription.ForLoadedType.of(wrapperType);
        this.size = sizeDifference.toDecreasingSize();
        this.boxingMethodName = boxingMethodName;
        this.boxingMethodDescriptor = boxingMethodDescriptor;
    }
    
    public static PrimitiveBoxingDelegate forPrimitive(final TypeDefinition typeDefinition) {
        if (typeDefinition.represents(Boolean.TYPE)) {
            return PrimitiveBoxingDelegate.BOOLEAN;
        }
        if (typeDefinition.represents(Byte.TYPE)) {
            return PrimitiveBoxingDelegate.BYTE;
        }
        if (typeDefinition.represents(Short.TYPE)) {
            return PrimitiveBoxingDelegate.SHORT;
        }
        if (typeDefinition.represents(Character.TYPE)) {
            return PrimitiveBoxingDelegate.CHARACTER;
        }
        if (typeDefinition.represents(Integer.TYPE)) {
            return PrimitiveBoxingDelegate.INTEGER;
        }
        if (typeDefinition.represents(Long.TYPE)) {
            return PrimitiveBoxingDelegate.LONG;
        }
        if (typeDefinition.represents(Float.TYPE)) {
            return PrimitiveBoxingDelegate.FLOAT;
        }
        if (typeDefinition.represents(Double.TYPE)) {
            return PrimitiveBoxingDelegate.DOUBLE;
        }
        throw new IllegalArgumentException("Not a non-void, primitive type: " + typeDefinition);
    }
    
    public StackManipulation assignBoxedTo(final TypeDescription.Generic target, final Assigner chainedAssigner, final Assigner.Typing typing) {
        return new BoxingStackManipulation(chainedAssigner.assign(this.wrapperType.asGenericType(), target, typing));
    }
    
    private class BoxingStackManipulation implements StackManipulation
    {
        private final StackManipulation stackManipulation;
        
        public BoxingStackManipulation(final StackManipulation stackManipulation) {
            this.stackManipulation = stackManipulation;
        }
        
        public boolean isValid() {
            return this.stackManipulation.isValid();
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitMethodInsn(184, PrimitiveBoxingDelegate.this.wrapperType.getInternalName(), PrimitiveBoxingDelegate.this.boxingMethodName, PrimitiveBoxingDelegate.this.boxingMethodDescriptor, false);
            return PrimitiveBoxingDelegate.this.size.aggregate(this.stackManipulation.apply(methodVisitor, implementationContext));
        }
    }
}
