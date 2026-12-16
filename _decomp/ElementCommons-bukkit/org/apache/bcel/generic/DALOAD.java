// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class DALOAD extends ArrayInstruction implements StackProducer
{
    public DALOAD() {
        super((short)49);
    }
    
    public void accept(final Visitor v) {
        v.visitStackProducer(this);
        v.visitExceptionThrower(this);
        v.visitTypedInstruction(this);
        v.visitArrayInstruction(this);
        v.visitDALOAD(this);
    }
}
