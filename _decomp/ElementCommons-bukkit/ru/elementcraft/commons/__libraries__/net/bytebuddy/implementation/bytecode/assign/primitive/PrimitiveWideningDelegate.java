// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.primitive;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;

public enum PrimitiveWideningDelegate
{
    BOOLEAN((StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE), 
    BYTE((StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize()), (StackManipulation)new WideningStackManipulation(134, StackSize.ZERO.toIncreasingSize()), (StackManipulation)new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize())), 
    SHORT((StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize()), (StackManipulation)new WideningStackManipulation(134, StackSize.ZERO.toIncreasingSize()), (StackManipulation)new WideningStackManipulation(135, StackSize.SINGLE.toIncreasingSize())), 
    CHARACTER((StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize()), (StackManipulation)new WideningStackManipulation(134, StackSize.ZERO.toIncreasingSize()), (StackManipulation)new WideningStackManipulation(135, StackSize.SINGLE.toIncreasingSize())), 
    INTEGER((StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize()), (StackManipulation)new WideningStackManipulation(134, StackSize.ZERO.toIncreasingSize()), (StackManipulation)new WideningStackManipulation(135, StackSize.SINGLE.toIncreasingSize())), 
    LONG((StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)new WideningStackManipulation(137, StackSize.SINGLE.toDecreasingSize()), (StackManipulation)new WideningStackManipulation(138, StackSize.ZERO.toIncreasingSize())), 
    FLOAT((StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE, (StackManipulation)new WideningStackManipulation(141, StackSize.SINGLE.toIncreasingSize())), 
    DOUBLE((StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Illegal.INSTANCE, (StackManipulation)StackManipulation.Trivial.INSTANCE);
    
    private final StackManipulation toBooleanStackManipulation;
    private final StackManipulation toByteStackManipulation;
    private final StackManipulation toShortStackManipulation;
    private final StackManipulation toCharacterStackManipulation;
    private final StackManipulation toIntegerStackManipulation;
    private final StackManipulation toLongStackManipulation;
    private final StackManipulation toFloatStackManipulation;
    private final StackManipulation toDoubleStackManipulation;
    
    private PrimitiveWideningDelegate(final StackManipulation toBooleanStackManipulation, final StackManipulation toByteStackManipulation, final StackManipulation toShortStackManipulation, final StackManipulation toCharacterStackManipulation, final StackManipulation toIntegerStackManipulation, final StackManipulation toLongStackManipulation, final StackManipulation toFloatStackManipulation, final StackManipulation toDoubleStackManipulation) {
        this.toBooleanStackManipulation = toBooleanStackManipulation;
        this.toByteStackManipulation = toByteStackManipulation;
        this.toShortStackManipulation = toShortStackManipulation;
        this.toCharacterStackManipulation = toCharacterStackManipulation;
        this.toIntegerStackManipulation = toIntegerStackManipulation;
        this.toLongStackManipulation = toLongStackManipulation;
        this.toFloatStackManipulation = toFloatStackManipulation;
        this.toDoubleStackManipulation = toDoubleStackManipulation;
    }
    
    public static PrimitiveWideningDelegate forPrimitive(final TypeDefinition typeDefinition) {
        if (typeDefinition.represents(Boolean.TYPE)) {
            return PrimitiveWideningDelegate.BOOLEAN;
        }
        if (typeDefinition.represents(Byte.TYPE)) {
            return PrimitiveWideningDelegate.BYTE;
        }
        if (typeDefinition.represents(Short.TYPE)) {
            return PrimitiveWideningDelegate.SHORT;
        }
        if (typeDefinition.represents(Character.TYPE)) {
            return PrimitiveWideningDelegate.CHARACTER;
        }
        if (typeDefinition.represents(Integer.TYPE)) {
            return PrimitiveWideningDelegate.INTEGER;
        }
        if (typeDefinition.represents(Long.TYPE)) {
            return PrimitiveWideningDelegate.LONG;
        }
        if (typeDefinition.represents(Float.TYPE)) {
            return PrimitiveWideningDelegate.FLOAT;
        }
        if (typeDefinition.represents(Double.TYPE)) {
            return PrimitiveWideningDelegate.DOUBLE;
        }
        throw new IllegalArgumentException("Not a primitive, non-void type: " + typeDefinition);
    }
    
    public StackManipulation widenTo(final TypeDefinition typeDefinition) {
        if (typeDefinition.represents(Boolean.TYPE)) {
            return this.toBooleanStackManipulation;
        }
        if (typeDefinition.represents(Byte.TYPE)) {
            return this.toByteStackManipulation;
        }
        if (typeDefinition.represents(Short.TYPE)) {
            return this.toShortStackManipulation;
        }
        if (typeDefinition.represents(Character.TYPE)) {
            return this.toCharacterStackManipulation;
        }
        if (typeDefinition.represents(Integer.TYPE)) {
            return this.toIntegerStackManipulation;
        }
        if (typeDefinition.represents(Long.TYPE)) {
            return this.toLongStackManipulation;
        }
        if (typeDefinition.represents(Float.TYPE)) {
            return this.toFloatStackManipulation;
        }
        if (typeDefinition.represents(Double.TYPE)) {
            return this.toDoubleStackManipulation;
        }
        throw new IllegalArgumentException("Not a primitive non-void type: " + typeDefinition);
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class WideningStackManipulation extends StackManipulation.AbstractBase
    {
        private final int conversionOpcode;
        private final StackManipulation.Size size;
        
        protected WideningStackManipulation(final int conversionOpcode, final StackManipulation.Size size) {
            this.conversionOpcode = conversionOpcode;
            this.size = size;
        }
        
        public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            methodVisitor.visitInsn(this.conversionOpcode);
            return this.size;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.conversionOpcode == ((WideningStackManipulation)o).conversionOpcode && this.size.equals(((WideningStackManipulation)o).size));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.conversionOpcode) * 31 + this.size.hashCode();
        }
    }
}
