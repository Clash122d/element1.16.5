// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public class ThrowsTypeTarget extends PositionBasedTypeTarget
{
    ThrowsTypeTarget(final MethodInfo enclosingTarget, final int position) {
        super(enclosingTarget, position);
    }
    
    ThrowsTypeTarget(final AnnotationTarget enclosingTarget, final Type target, final int position) {
        super(enclosingTarget, target, position);
    }
    
    @Override
    public Usage usage() {
        return Usage.THROWS;
    }
    
    @Override
    public MethodInfo enclosingTarget() {
        return (MethodInfo)super.enclosingTarget();
    }
    
    @Override
    public ThrowsTypeTarget asThrows() {
        return this;
    }
}
