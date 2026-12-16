// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public enum ParameterLengthResolver implements MethodDelegationBinder.AmbiguityResolver
{
    INSTANCE;
    
    public Resolution resolve(final MethodDescription source, final MethodDelegationBinder.MethodBinding left, final MethodDelegationBinder.MethodBinding right) {
        final int leftLength = left.getTarget().getParameters().size();
        final int rightLength = right.getTarget().getParameters().size();
        if (leftLength == rightLength) {
            return Resolution.AMBIGUOUS;
        }
        if (leftLength < rightLength) {
            return Resolution.RIGHT;
        }
        return Resolution.LEFT;
    }
}
