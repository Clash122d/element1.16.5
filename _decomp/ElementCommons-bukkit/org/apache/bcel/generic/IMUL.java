// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class IMUL extends ArithmeticInstruction
{
    public IMUL() {
        super((short)104);
    }
    
    public void accept(final Visitor v) {
        v.visitTypedInstruction(this);
        v.visitStackProducer(this);
        v.visitStackConsumer(this);
        v.visitArithmeticInstruction(this);
        v.visitIMUL(this);
    }
}
