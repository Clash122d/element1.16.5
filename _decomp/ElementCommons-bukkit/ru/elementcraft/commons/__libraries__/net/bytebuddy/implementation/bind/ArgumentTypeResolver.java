// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public enum ArgumentTypeResolver implements MethodDelegationBinder.AmbiguityResolver
{
    INSTANCE;
    
    private static Resolution resolveRivalBinding(final TypeDescription sourceParameterType, final int leftParameterIndex, final MethodDelegationBinder.MethodBinding left, final int rightParameterIndex, final MethodDelegationBinder.MethodBinding right) {
        final TypeDescription leftParameterType = left.getTarget().getParameters().get(leftParameterIndex).getType().asErasure();
        final TypeDescription rightParameterType = right.getTarget().getParameters().get(rightParameterIndex).getType().asErasure();
        if (leftParameterType.equals(rightParameterType)) {
            return Resolution.UNKNOWN;
        }
        if (leftParameterType.isPrimitive() && rightParameterType.isPrimitive()) {
            return PrimitiveTypePrecedence.forPrimitive(leftParameterType).resolve(PrimitiveTypePrecedence.forPrimitive(rightParameterType));
        }
        if (leftParameterType.isPrimitive()) {
            return sourceParameterType.isPrimitive() ? Resolution.LEFT : Resolution.RIGHT;
        }
        if (rightParameterType.isPrimitive()) {
            return sourceParameterType.isPrimitive() ? Resolution.RIGHT : Resolution.LEFT;
        }
        if (leftParameterType.isAssignableFrom(rightParameterType)) {
            return Resolution.RIGHT;
        }
        if (rightParameterType.isAssignableFrom(leftParameterType)) {
            return Resolution.LEFT;
        }
        return Resolution.AMBIGUOUS;
    }
    
    private static Resolution resolveByScore(final int boundParameterScore) {
        if (boundParameterScore == 0) {
            return Resolution.AMBIGUOUS;
        }
        if (boundParameterScore > 0) {
            return Resolution.LEFT;
        }
        return Resolution.RIGHT;
    }
    
    public Resolution resolve(final MethodDescription source, final MethodDelegationBinder.MethodBinding left, final MethodDelegationBinder.MethodBinding right) {
        Resolution resolution = Resolution.UNKNOWN;
        final ParameterList<?> sourceParameters = source.getParameters();
        int leftExtra = 0;
        int rightExtra = 0;
        for (int sourceParameterIndex = 0; sourceParameterIndex < sourceParameters.size(); ++sourceParameterIndex) {
            final ParameterIndexToken parameterIndexToken = new ParameterIndexToken(sourceParameterIndex);
            final Integer leftParameterIndex = left.getTargetParameterIndex(parameterIndexToken);
            final Integer rightParameterIndex = right.getTargetParameterIndex(parameterIndexToken);
            if (leftParameterIndex != null && rightParameterIndex != null) {
                resolution = resolution.merge(resolveRivalBinding(sourceParameters.get(sourceParameterIndex).getType().asErasure(), leftParameterIndex, left, rightParameterIndex, right));
            }
            else if (leftParameterIndex != null) {
                ++leftExtra;
            }
            else if (rightParameterIndex != null) {
                ++rightExtra;
            }
        }
        return (resolution == Resolution.UNKNOWN) ? resolveByScore(leftExtra - rightExtra) : resolution;
    }
    
    protected enum PrimitiveTypePrecedence
    {
        BOOLEAN(0), 
        BYTE(1), 
        SHORT(2), 
        INTEGER(3), 
        CHARACTER(4), 
        LONG(5), 
        FLOAT(6), 
        DOUBLE(7);
        
        private final int score;
        
        private PrimitiveTypePrecedence(final int score) {
            this.score = score;
        }
        
        public static PrimitiveTypePrecedence forPrimitive(final TypeDescription typeDescription) {
            if (typeDescription.represents(Boolean.TYPE)) {
                return PrimitiveTypePrecedence.BOOLEAN;
            }
            if (typeDescription.represents(Byte.TYPE)) {
                return PrimitiveTypePrecedence.BYTE;
            }
            if (typeDescription.represents(Short.TYPE)) {
                return PrimitiveTypePrecedence.SHORT;
            }
            if (typeDescription.represents(Integer.TYPE)) {
                return PrimitiveTypePrecedence.INTEGER;
            }
            if (typeDescription.represents(Character.TYPE)) {
                return PrimitiveTypePrecedence.CHARACTER;
            }
            if (typeDescription.represents(Long.TYPE)) {
                return PrimitiveTypePrecedence.LONG;
            }
            if (typeDescription.represents(Float.TYPE)) {
                return PrimitiveTypePrecedence.FLOAT;
            }
            if (typeDescription.represents(Double.TYPE)) {
                return PrimitiveTypePrecedence.DOUBLE;
            }
            throw new IllegalArgumentException("Not a non-void, primitive type " + typeDescription);
        }
        
        public Resolution resolve(final PrimitiveTypePrecedence right) {
            if (this.score - right.score == 0) {
                return Resolution.UNKNOWN;
            }
            if (this.score - right.score > 0) {
                return Resolution.RIGHT;
            }
            return Resolution.LEFT;
        }
    }
    
    public static class ParameterIndexToken
    {
        private final int parameterIndex;
        
        public ParameterIndexToken(final int parameterIndex) {
            this.parameterIndex = parameterIndex;
        }
        
        @Override
        public int hashCode() {
            return this.parameterIndex;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final ParameterIndexToken parameterIndexToken = (ParameterIndexToken)other;
            return this.parameterIndex == parameterIndexToken.parameterIndex;
        }
    }
}
