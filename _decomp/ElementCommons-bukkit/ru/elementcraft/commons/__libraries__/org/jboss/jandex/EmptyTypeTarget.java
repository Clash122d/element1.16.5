// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public class EmptyTypeTarget extends TypeTarget
{
    private boolean receiver;
    
    EmptyTypeTarget(final AnnotationTarget enclosingTarget, final boolean receiver) {
        super(enclosingTarget);
        this.receiver = receiver;
    }
    
    EmptyTypeTarget(final AnnotationTarget enclosingTarget, final Type target, final boolean receiver) {
        super(enclosingTarget, target);
        this.receiver = receiver;
    }
    
    public boolean isReceiver() {
        return this.receiver;
    }
    
    @Override
    public final Usage usage() {
        return Usage.EMPTY;
    }
    
    @Override
    public EmptyTypeTarget asEmpty() {
        return this;
    }
}
