// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class IAND extends ArithmeticInstruction
{
    public IAND() {
        super((short)126);
    }
    
    public void accept(final Visitor v) {
        v.visitTypedInstruction(this);
        v.visitStackProducer(this);
        v.visitStackConsumer(this);
        v.visitArithmeticInstruction(this);
        v.visitIAND(this);
    }
}
