// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class LXOR extends ArithmeticInstruction
{
    public LXOR() {
        super((short)131);
    }
    
    public void accept(final Visitor v) {
        v.visitTypedInstruction(this);
        v.visitStackProducer(this);
        v.visitStackConsumer(this);
        v.visitArithmeticInstruction(this);
        v.visitLXOR(this);
    }
}
