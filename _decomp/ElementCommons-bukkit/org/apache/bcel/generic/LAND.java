// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class LAND extends ArithmeticInstruction
{
    public LAND() {
        super((short)127);
    }
    
    public void accept(final Visitor v) {
        v.visitTypedInstruction(this);
        v.visitStackProducer(this);
        v.visitStackConsumer(this);
        v.visitArithmeticInstruction(this);
        v.visitLAND(this);
    }
}
