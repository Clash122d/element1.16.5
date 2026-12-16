// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class AALOAD extends ArrayInstruction implements StackProducer
{
    public AALOAD() {
        super((short)50);
    }
    
    public void accept(final Visitor v) {
        v.visitStackProducer(this);
        v.visitExceptionThrower(this);
        v.visitTypedInstruction(this);
        v.visitArrayInstruction(this);
        v.visitAALOAD(this);
    }
}
