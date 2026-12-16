// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.collection;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public class ArrayFactory implements CollectionFactory
{
    private final TypeDescription.Generic componentType;
    private final ArrayCreator arrayCreator;
    @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
    private final StackManipulation.Size sizeDecrease;
    
    protected ArrayFactory(final TypeDescription.Generic componentType, final ArrayCreator arrayCreator) {
        this.componentType = componentType;
        this.arrayCreator = arrayCreator;
        this.sizeDecrease = StackSize.DOUBLE.toDecreasingSize().aggregate(componentType.getStackSize().toDecreasingSize());
    }
    
    public static ArrayFactory forType(final TypeDescription.Generic componentType) {
        return new ArrayFactory(componentType, makeArrayCreatorFor(componentType));
    }
    
    private static ArrayCreator makeArrayCreatorFor(final TypeDefinition componentType) {
        if (!componentType.isPrimitive()) {
            return new ArrayCreator.ForReferenceType(componentType.asErasure());
        }
        if (componentType.represents(Boolean.TYPE)) {
            return ArrayCreator.ForPrimitiveType.BOOLEAN;
        }
        if (componentType.represents(Byte.TYPE)) {
            return ArrayCreator.ForPrimitiveType.BYTE;
        }
        if (componentType.represents(Short.TYPE)) {
            return ArrayCreator.ForPrimitiveType.SHORT;
        }
        if (componentType.represents(Character.TYPE)) {
            return ArrayCreator.ForPrimitiveType.CHARACTER;
        }
        if (componentType.represents(Integer.TYPE)) {
            return ArrayCreator.ForPrimitiveType.INTEGER;
        }
        if (componentType.represents(Long.TYPE)) {
            return ArrayCreator.ForPrimitiveType.LONG;
        }
        if (componentType.represents(Float.TYPE)) {
            return ArrayCreator.ForPrimitiveType.FLOAT;
        }
        if (componentType.represents(Double.TYPE)) {
            return ArrayCreator.ForPrimitiveType.DOUBLE;
        }
        throw new IllegalArgumentException("Cannot create array of type " + componentType);
    }
    
    public StackManipulation withValues(final List<? extends StackManipulation> stackManipulations) {
        return new ArrayStackManipulation(stackManipulations);
    }
    
    public TypeDescription.Generic getComponentType() {
        return this.componentType;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.componentType.equals(((ArrayFactory)o).componentType) && this.arrayCreator.equals(((ArrayFactory)o).arrayCreator));
    }
    
    @Override
    public int hashCode() {
        return (this.getClass().hashCode() * 31 + this.componentType.hashCode()) * 31 + this.arrayCreator.hashCode();
    }
    
    protected interface ArrayCreator extends StackManipulation
    {
        public static final Size ARRAY_CREATION_SIZE_CHANGE = StackSize.ZERO.toDecreasingSize();
        
        int getStorageOpcode();
        
        public enum ForPrimitiveType implements ArrayCreator
        {
            BOOLEAN(4, 84), 
            BYTE(8, 84), 
            SHORT(9, 86), 
            CHARACTER(5, 85), 
            INTEGER(10, 79), 
            LONG(11, 80), 
            FLOAT(6, 81), 
            DOUBLE(7, 82);
            
            private final int creationOpcode;
            private final int storageOpcode;
            
            private ForPrimitiveType(final int creationOpcode, final int storageOpcode) {
                this.creationOpcode = creationOpcode;
                this.storageOpcode = storageOpcode;
            }
            
            public boolean isValid() {
                return true;
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                methodVisitor.visitIntInsn(188, this.creationOpcode);
                return ForPrimitiveType.ARRAY_CREATION_SIZE_CHANGE;
            }
            
            public int getStorageOpcode() {
                return this.storageOpcode;
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class ForReferenceType extends AbstractBase implements ArrayCreator
        {
            private final String internalTypeName;
            
            protected ForReferenceType(final TypeDescription referenceType) {
                this.internalTypeName = referenceType.getInternalName();
            }
            
            public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
                methodVisitor.visitTypeInsn(189, this.internalTypeName);
                return ForReferenceType.ARRAY_CREATION_SIZE_CHANGE;
            }
            
            public int getStorageOpcode() {
                return 83;
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.internalTypeName.equals(((ForReferenceType)o).internalTypeName));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.internalTypeName.hashCode();
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance(includeSyntheticFields = true)
    protected class ArrayStackManipulation implements StackManipulation
    {
        private final List<? extends StackManipulation> stackManipulations;
        final /* synthetic */ ArrayFactory this$0;
        
        protected ArrayStackManipulation(final List<? extends StackManipulation> stackManipulations) {
            this.stackManipulations = stackManipulations;
        }
        
        public boolean isValid() {
            for (final StackManipulation stackManipulation : this.stackManipulations) {
                if (!stackManipulation.isValid()) {
                    return false;
                }
            }
            return ArrayFactory.this.arrayCreator.isValid();
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            Size size = IntegerConstant.forValue(this.stackManipulations.size()).apply(methodVisitor, implementationContext);
            size = size.aggregate(ArrayFactory.this.arrayCreator.apply(methodVisitor, implementationContext));
            int index = 0;
            for (final StackManipulation stackManipulation : this.stackManipulations) {
                methodVisitor.visitInsn(89);
                size = size.aggregate(StackSize.SINGLE.toIncreasingSize());
                size = size.aggregate(IntegerConstant.forValue(index++).apply(methodVisitor, implementationContext));
                size = size.aggregate(stackManipulation.apply(methodVisitor, implementationContext));
                methodVisitor.visitInsn(ArrayFactory.this.arrayCreator.getStorageOpcode());
                size = size.aggregate(ArrayFactory.this.sizeDecrease);
            }
            return size;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulations.equals(((ArrayStackManipulation)o).stackManipulations) && ArrayFactory.this.equals(((ArrayStackManipulation)o).this$0));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.stackManipulations.hashCode()) * 31 + ArrayFactory.this.hashCode();
        }
    }
}
