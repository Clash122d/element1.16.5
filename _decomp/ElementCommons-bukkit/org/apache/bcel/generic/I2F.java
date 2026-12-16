// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class I2F extends ConversionInstruction
{
    public I2F() {
        super((short)134);
    }
    
    public void accept(final Visitor v) {
        v.visitTypedInstruction(this);
        v.visitStackProducer(this);
        v.visitStackConsumer(this);
        v.visitConversionInstruction(this);
        v.visitI2F(this);
    }
}
