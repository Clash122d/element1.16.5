// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class ISHL extends ArithmeticInstruction
{
    public ISHL() {
        super((short)120);
    }
    
    public void accept(final Visitor v) {
        v.visitTypedInstruction(this);
        v.visitStackProducer(this);
        v.visitStackConsumer(this);
        v.visitArithmeticInstruction(this);
        v.visitISHL(this);
    }
}
