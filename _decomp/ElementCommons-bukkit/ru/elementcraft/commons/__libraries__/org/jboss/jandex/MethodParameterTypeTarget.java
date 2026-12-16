// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public class MethodParameterTypeTarget extends PositionBasedTypeTarget
{
    MethodParameterTypeTarget(final MethodInfo enclosingTarget, final int position) {
        super(enclosingTarget, position);
    }
    
    MethodParameterTypeTarget(final AnnotationTarget enclosingTarget, final Type target, final int position) {
        super(enclosingTarget, target, position);
    }
    
    @Override
    public final Usage usage() {
        return Usage.METHOD_PARAMETER;
    }
    
    @Override
    public MethodInfo enclosingTarget() {
        return (MethodInfo)super.enclosingTarget();
    }
    
    @Override
    public MethodParameterTypeTarget asMethodParameterType() {
        return this;
    }
}
