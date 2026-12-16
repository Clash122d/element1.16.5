// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;

public class FieldConstant extends StackManipulation.AbstractBase
{
    private final FieldDescription.InDefinedShape fieldDescription;
    
    public FieldConstant(final FieldDescription.InDefinedShape fieldDescription) {
        this.fieldDescription = fieldDescription;
    }
    
    public StackManipulation cached() {
        return new Cached(this);
    }
    
    public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        try {
            return new StackManipulation.Compound(new StackManipulation[] { ClassConstant.of(this.fieldDescription.getDeclaringType()), new TextConstant(this.fieldDescription.getInternalName()), MethodInvocation.invoke(new MethodDescription.ForLoadedMethod(Class.class.getMethod("getDeclaredField", String.class))) }).apply(methodVisitor, implementationContext);
        }
        catch (final NoSuchMethodException exception) {
            throw new IllegalStateException("Cannot locate Class::getDeclaredField", exception);
        }
    }
    
    @Override
    public int hashCode() {
        return this.fieldDescription.hashCode();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final FieldConstant fieldConstant = (FieldConstant)other;
        return this.fieldDescription.equals(fieldConstant.fieldDescription);
    }
    
    protected static class Cached implements StackManipulation
    {
        private final StackManipulation fieldConstant;
        
        public Cached(final StackManipulation fieldConstant) {
            this.fieldConstant = fieldConstant;
        }
        
        public boolean isValid() {
            return this.fieldConstant.isValid();
        }
        
        public Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
            return FieldAccess.forField(implementationContext.cache(this.fieldConstant, TypeDescription.ForLoadedType.of(Field.class))).read().apply(methodVisitor, implementationContext);
        }
        
        @Override
        public int hashCode() {
            return this.fieldConstant.hashCode();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final Cached cached = (Cached)other;
            return this.fieldConstant.equals(cached.fieldConstant);
        }
    }
}
