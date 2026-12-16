// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public class ClassExtendsTypeTarget extends PositionBasedTypeTarget
{
    ClassExtendsTypeTarget(final ClassInfo enclosingTarget, final int position) {
        super(enclosingTarget, position);
    }
    
    public ClassExtendsTypeTarget(final AnnotationTarget enclosingTarget, final Type target, final int position) {
        super(enclosingTarget, target, position);
    }
    
    @Override
    public final Usage usage() {
        return Usage.CLASS_EXTENDS;
    }
    
    @Override
    public ClassInfo enclosingTarget() {
        return (ClassInfo)super.enclosingTarget();
    }
    
    @Override
    public ClassExtendsTypeTarget asClassExtends() {
        return this;
    }
}
