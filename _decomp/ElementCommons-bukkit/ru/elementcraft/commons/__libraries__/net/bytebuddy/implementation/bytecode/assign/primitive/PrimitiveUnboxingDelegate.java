// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.primitive;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;

public enum PrimitiveUnboxingDelegate implements StackManipulation
{
    BOOLEAN((Class<?>)Boolean.class, (Class<?>)Boolean.TYPE, StackSize.ZERO, "booleanValue", "()Z"), 
    BYTE((Class<?>)Byte.class, (Class<?>)Byte.TYPE, StackSize.ZERO, "byteValue", "()B"), 
    SHORT((Class<?>)Short.class, (Class<?>)Short.TYPE, StackSize.ZERO, "shortValue", "()S"), 
    CHARACTER((Class<?>)Character.class, (Class<?>)Character.TYPE, StackSize.ZERO, "charValue", "()C"), 
    INTEGER((Class<?>)Integer.class, (Class<?>)Integer.TYPE, StackSize.ZERO, "intValue", "()I"), 
    LONG((Class<?>)Long.class, (Class<?>)Long.TYPE, StackSize.SINGLE, "longValue", "()J"), 
    FLOAT((Class<?>)Float.class, (Class<?>)Float.TYPE, StackSize.ZERO, "floatValue", "()F"), 
    DOUBLE((Class<?>)Double.class, (Class<?>)Double.TYPE, StackSize.SINGLE, "doubleValue", "()D");
    
    private final TypeDescription wrapperType;
    private final TypeDescription primitiveType;
    private final Size size;
    private final String unboxingMethodName;
    private final String unboxingMethodDescriptor;
    
    private PrimitiveUnboxingDelegate(final Class<?> wrapperType, final Class<?> primitiveType, final StackSize sizeDifference, final String unboxingMethodName, final String unboxingMethodDescriptor) {
        this.size = sizeDifference.toIncreasingSize();
        this.wrapperType = TypeDescription.ForLoadedType.of(wrapperType);
        this.primitiveType = TypeDescription.ForLoadedType.of(primitiveType);
        this.unboxingMethodName = unboxingMethodName;
        this.unboxingMethodDescriptor = unboxingMethodDescriptor;
    }
    
    public static PrimitiveUnboxingDelegate forPrimitive(final TypeDefinition typeDefinition) {
        if (typeDefinition.represents(Boolean.TYPE)) {
            return PrimitiveUnboxingDelegate.BOOLEAN;
        }
        if (typeDefinition.represents(Byte.TYPE)) {
            return PrimitiveUnboxingDelegate.BYTE;
        }
        if (typeDefinition.represents(Short.TYPE)) {
            return PrimitiveUnboxingDelegate.SHORT;
        }
        if (typeDefinition.represents(Character.TYPE)) {
            return PrimitiveUnboxingDelegate.CHARACTER;
        }
        if (typeDefinition.represents(Integer.TYPE)) {
            return PrimitiveUnboxingDelegate.INTEGER;
        }
        if (typeDefinition.represents(Long.TYPE)) {
            return PrimitiveUnboxingDelegate.LONG;
        }
        if (typeDefinition.represents(Float.TYPE)) {
            return PrimitiveUnboxingDelegate.FLOAT;
        }
        if (typeDefinition.represents(Double.TYPE)) {
            return PrimitiveUnboxingDelegate.DOUBLE;
        }
        throw new IllegalArgumentException("Expected non-void primitive type instead of " + typeDefinition);
    }
    
    public static UnboxingResponsible forReferenceType(final TypeDefinition typeDefinition) {
        if (typeDefinition.isPrimitive()) {
            throw new IllegalArgumentException("Expected reference type instead of " + typeDefinition);
        }
        if (typeDefinition.represents(Boolean.class)) {
            return ExplicitlyTypedUnboxingResponsible.BOOLEAN;
        }
        if (typeDefinition.represents(Byte.class)) {
            return ExplicitlyTypedUnboxingResponsible.BYTE;
        }
        if (typeDefinition.represents(Short.class)) {
            return ExplicitlyTypedUnboxingResponsible.SHORT;
        }
        if (typeDefinition.represents(Character.class)) {
            return ExplicitlyTypedUnboxingResponsible.CHARACTER;
        }
        if (typeDefinition.represents(Integer.class)) {
            return ExplicitlyTypedUnboxingResponsible.INTEGER;
        }
        if (typeDefinition.represents(Long.class)) {
            return ExplicitlyTypedUnboxingResponsible.LONG;
        }
        if (typeDefinition.represents(Float.class)) {
            return ExplicitlyTypedUnboxingResponsible.FLOAT;
        }
        if (typeDefinition.represents(Double.class)) {
            return ExplicitlyTypedUnboxingResponsible.DOUBLE;
        }
        return new ImplicitlyTypedUnboxingResponsible(typeDefinition.asGenericType());
    }
    
    protected TypeDescription.Generic getWrapperType() {
        return this.wrapperType.asGenericType();
    }
    
    public boolean isValid() {
        return true;
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitMethodInsn(182, this.wrapperType.asErasure().getInternalName(), this.unboxingMethodName, this.unboxingMethodDescriptor, false);
        return this.size;
    }
    
    protected enum ExplicitlyTypedUnboxingResponsible implements UnboxingResponsible
    {
        BOOLEAN(PrimitiveUnboxingDelegate.BOOLEAN), 
        BYTE(PrimitiveUnboxingDelegate.BYTE), 
        SHORT(PrimitiveUnboxingDelegate.SHORT), 
        CHARACTER(PrimitiveUnboxingDelegate.CHARACTER), 
        INTEGER(PrimitiveUnboxingDelegate.INTEGER), 
        LONG(PrimitiveUnboxingDelegate.LONG), 
        FLOAT(PrimitiveUnboxingDelegate.FLOAT), 
        DOUBLE(PrimitiveUnboxingDelegate.DOUBLE);
        
        private final PrimitiveUnboxingDelegate primitiveUnboxingDelegate;
        
        private ExplicitlyTypedUnboxingResponsible(final PrimitiveUnboxingDelegate primitiveUnboxingDelegate) {
            this.primitiveUnboxingDelegate = primitiveUnboxingDelegate;
        }
        
        public StackManipulation assignUnboxedTo(final TypeDescription.Generic targetType, final Assigner assigner, final Assigner.Typing typing) {
            return new Compound(new StackManipulation[] { this.primitiveUnboxingDelegate, PrimitiveWideningDelegate.forPrimitive(this.primitiveUnboxingDelegate.primitiveType).widenTo(targetType) });
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class ImplicitlyTypedUnboxingResponsible implements UnboxingResponsible
    {
        private final TypeDescription.Generic originalType;
        
        protected ImplicitlyTypedUnboxingResponsible(final TypeDescription.Generic originalType) {
            this.originalType = originalType;
        }
        
        public StackManipulation assignUnboxedTo(final TypeDescription.Generic target, final Assigner assigner, final Assigner.Typing typing) {
            final PrimitiveUnboxingDelegate primitiveUnboxingDelegate = PrimitiveUnboxingDelegate.forPrimitive(target);
            return new Compound(new StackManipulation[] { assigner.assign(this.originalType, primitiveUnboxingDelegate.getWrapperType(), typing), primitiveUnboxingDelegate });
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.originalType.equals(((ImplicitlyTypedUnboxingResponsible)o).originalType));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.originalType.hashCode();
        }
    }
    
    public interface UnboxingResponsible
    {
        StackManipulation assignUnboxedTo(final TypeDescription.Generic p0, final Assigner p1, final Assigner.Typing p2);
    }
}
