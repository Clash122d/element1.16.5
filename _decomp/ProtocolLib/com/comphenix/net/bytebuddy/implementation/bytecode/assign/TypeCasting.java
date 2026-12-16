// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.implementation.bytecode.assign;

import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackSize;
import com.comphenix.net.bytebuddy.implementation.Implementation;
import com.comphenix.net.bytebuddy.jar.asm.MethodVisitor;
import com.comphenix.net.bytebuddy.description.type.TypeDefinition;
import com.comphenix.net.bytebuddy.description.type.TypeDescription;
import com.comphenix.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import com.comphenix.net.bytebuddy.implementation.bytecode.StackManipulation;

@HashCodeAndEqualsPlugin.Enhance
public class TypeCasting extends StackManipulation.AbstractBase
{
    private final TypeDescription typeDescription;
    
    protected TypeCasting(final TypeDescription typeDescription) {
        this.typeDescription = typeDescription;
    }
    
    public static StackManipulation to(final TypeDefinition typeDefinition) {
        if (typeDefinition.isPrimitive()) {
            throw new IllegalArgumentException("Cannot cast to primitive type: " + typeDefinition);
        }
        return new TypeCasting(typeDefinition.asErasure());
    }
    
    public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitTypeInsn(192, this.typeDescription.getInternalName());
        return StackSize.ZERO.toIncreasingSize();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.typeDescription.equals(((TypeCasting)o).typeDescription));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
    }
}
