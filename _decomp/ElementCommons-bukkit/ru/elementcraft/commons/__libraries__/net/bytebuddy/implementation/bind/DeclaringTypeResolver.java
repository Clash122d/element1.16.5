// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public enum DeclaringTypeResolver implements MethodDelegationBinder.AmbiguityResolver
{
    INSTANCE;
    
    public Resolution resolve(final MethodDescription source, final MethodDelegationBinder.MethodBinding left, final MethodDelegationBinder.MethodBinding right) {
        final TypeDescription leftType = left.getTarget().getDeclaringType().asErasure();
        final TypeDescription rightType = right.getTarget().getDeclaringType().asErasure();
        if (leftType.equals(rightType)) {
            return Resolution.AMBIGUOUS;
        }
        if (leftType.isAssignableFrom(rightType)) {
            return Resolution.RIGHT;
        }
        if (leftType.isAssignableTo(rightType)) {
            return Resolution.LEFT;
        }
        return Resolution.AMBIGUOUS;
    }
}
