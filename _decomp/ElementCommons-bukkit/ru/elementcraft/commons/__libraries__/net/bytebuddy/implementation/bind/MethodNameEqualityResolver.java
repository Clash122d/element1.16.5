// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public enum MethodNameEqualityResolver implements MethodDelegationBinder.AmbiguityResolver
{
    INSTANCE;
    
    public Resolution resolve(final MethodDescription source, final MethodDelegationBinder.MethodBinding left, final MethodDelegationBinder.MethodBinding right) {
        final boolean leftEquals = left.getTarget().getName().equals(source.getName());
        final boolean rightEquals = right.getTarget().getName().equals(source.getName());
        if (leftEquals ^ rightEquals) {
            return leftEquals ? Resolution.LEFT : Resolution.RIGHT;
        }
        return Resolution.AMBIGUOUS;
    }
}
