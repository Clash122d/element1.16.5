// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public abstract class PositionBasedTypeTarget extends TypeTarget
{
    private final short position;
    
    PositionBasedTypeTarget(final AnnotationTarget enclosingTarget, final int position) {
        super(enclosingTarget);
        this.position = (short)position;
    }
    
    PositionBasedTypeTarget(final AnnotationTarget enclosingTarget, final Type target, final int position) {
        super(enclosingTarget, target);
        this.position = (short)position;
    }
    
    public final int position() {
        return this.position & 0xFFFF;
    }
}
