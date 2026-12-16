// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public class TypeParameterBoundTypeTarget extends TypeParameterTypeTarget
{
    private short boundPosition;
    private boolean adjusted;
    
    TypeParameterBoundTypeTarget(final AnnotationTarget enclosingTarget, final int position, final int boundPosition) {
        super(enclosingTarget, position);
        this.boundPosition = (short)boundPosition;
    }
    
    TypeParameterBoundTypeTarget(final AnnotationTarget enclosingTarget, final Type target, final int position, final int boundPosition) {
        super(enclosingTarget, target, position);
        this.boundPosition = (short)boundPosition;
    }
    
    public final int boundPosition() {
        return this.boundPosition & 0xFFFF;
    }
    
    void adjustBoundDown() {
        if (!this.adjusted) {
            --this.boundPosition;
            this.adjusted = true;
        }
    }
    
    @Override
    public final Usage usage() {
        return Usage.TYPE_PARAMETER_BOUND;
    }
    
    @Override
    public TypeParameterBoundTypeTarget asTypeParameterBound() {
        return this;
    }
}
