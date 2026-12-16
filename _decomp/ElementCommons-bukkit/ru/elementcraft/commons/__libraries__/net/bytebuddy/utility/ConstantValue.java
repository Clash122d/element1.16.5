// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.FieldAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.enumeration.EnumerationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public interface ConstantValue
{
    TypeDescription getTypeDescription();
    
    StackManipulation toStackManipulation();
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Simple implements ConstantValue
    {
        private final StackManipulation stackManipulation;
        private final TypeDescription typeDescription;
        
        protected Simple(final StackManipulation stackManipulation, final TypeDescription typeDescription) {
            this.stackManipulation = stackManipulation;
            this.typeDescription = typeDescription;
        }
        
        public static ConstantValue wrap(final Object value) {
            final ConstantValue constant = wrapOrNull(value);
            if (constant == null) {
                throw new IllegalArgumentException("Not a constant value: " + value);
            }
            return constant;
        }
        
        @MaybeNull
        public static ConstantValue wrapOrNull(final Object value) {
            if (value instanceof ConstantValue) {
                return (ConstantValue)value;
            }
            if (value instanceof TypeDescription) {
                return (ConstantValue)(((TypeDescription)value).isPrimitive() ? new Simple(ClassConstant.of((TypeDescription)value), TypeDescription.ForLoadedType.of(Class.class)) : JavaConstant.Simple.of((TypeDescription)value));
            }
            if (value instanceof EnumerationDescription) {
                return new Simple(FieldAccess.forEnumeration((EnumerationDescription)value), ((EnumerationDescription)value).getEnumerationType());
            }
            if (value instanceof Boolean) {
                return new Simple(IntegerConstant.forValue((boolean)value), TypeDescription.ForLoadedType.of(Boolean.TYPE));
            }
            if (value instanceof Byte) {
                return new Simple(IntegerConstant.forValue((byte)value), TypeDescription.ForLoadedType.of(Byte.TYPE));
            }
            if (value instanceof Short) {
                return new Simple(IntegerConstant.forValue((short)value), TypeDescription.ForLoadedType.of(Short.TYPE));
            }
            if (value instanceof Character) {
                return new Simple(IntegerConstant.forValue((char)value), TypeDescription.ForLoadedType.of(Character.TYPE));
            }
            if (value instanceof Class) {
                return (ConstantValue)(((Class)value).isPrimitive() ? new Simple(ClassConstant.of(TypeDescription.ForLoadedType.of((Class<?>)value)), TypeDescription.ForLoadedType.of(Class.class)) : JavaConstant.Simple.of(TypeDescription.ForLoadedType.of((Class<?>)value)));
            }
            if (value instanceof Enum) {
                return new Simple(FieldAccess.forEnumeration(new EnumerationDescription.ForLoadedEnumeration((Enum<?>)value)), TypeDescription.ForLoadedType.of(((Enum)value).getDeclaringClass()));
            }
            return JavaConstant.Simple.ofLoadedOrNull(value);
        }
        
        public TypeDescription getTypeDescription() {
            return this.typeDescription;
        }
        
        public StackManipulation toStackManipulation() {
            return this.stackManipulation;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.stackManipulation.equals(((Simple)o).stackManipulation) && this.typeDescription.equals(((Simple)o).typeDescription));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode();
        }
    }
}
