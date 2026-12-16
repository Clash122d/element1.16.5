// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;

public enum DefaultValue implements StackManipulation
{
    INTEGER((StackManipulation)IntegerConstant.ZERO), 
    LONG((StackManipulation)LongConstant.ZERO), 
    FLOAT((StackManipulation)FloatConstant.ZERO), 
    DOUBLE((StackManipulation)DoubleConstant.ZERO), 
    VOID((StackManipulation)Trivial.INSTANCE), 
    REFERENCE((StackManipulation)NullConstant.INSTANCE);
    
    private final StackManipulation stackManipulation;
    
    private DefaultValue(final StackManipulation stackManipulation) {
        this.stackManipulation = stackManipulation;
    }
    
    public static StackManipulation of(final TypeDefinition typeDefinition) {
        if (!typeDefinition.isPrimitive()) {
            return DefaultValue.REFERENCE;
        }
        if (typeDefinition.represents(Long.TYPE)) {
            return DefaultValue.LONG;
        }
        if (typeDefinition.represents(Double.TYPE)) {
            return DefaultValue.DOUBLE;
        }
        if (typeDefinition.represents(Float.TYPE)) {
            return DefaultValue.FLOAT;
        }
        if (typeDefinition.represents(Void.TYPE)) {
            return DefaultValue.VOID;
        }
        return DefaultValue.INTEGER;
    }
    
    public boolean isValid() {
        return this.stackManipulation.isValid();
    }
    
    public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        return this.stackManipulation.apply(methodVisitor, implementationContext);
    }
}
