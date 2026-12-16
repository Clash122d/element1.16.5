// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class I2B extends ConversionInstruction
{
    public I2B() {
        super((short)145);
    }
    
    public void accept(final Visitor v) {
        v.visitTypedInstruction(this);
        v.visitStackProducer(this);
        v.visitStackConsumer(this);
        v.visitConversionInstruction(this);
        v.visitI2B(this);
    }
}
