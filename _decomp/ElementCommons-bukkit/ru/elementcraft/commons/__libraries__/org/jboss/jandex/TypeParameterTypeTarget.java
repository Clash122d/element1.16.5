// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public class TypeParameterTypeTarget extends PositionBasedTypeTarget
{
    TypeParameterTypeTarget(final AnnotationTarget enclosingTarget, final int position) {
        super(enclosingTarget, position);
    }
    
    TypeParameterTypeTarget(final AnnotationTarget enclosingTarget, final Type target, final int position) {
        super(enclosingTarget, target, position);
    }
    
    @Override
    public Usage usage() {
        return Usage.TYPE_PARAMETER;
    }
    
    @Override
    public TypeParameterTypeTarget asTypeParameter() {
        return this;
    }
}
