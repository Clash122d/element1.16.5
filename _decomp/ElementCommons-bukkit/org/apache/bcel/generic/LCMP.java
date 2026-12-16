// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class LCMP extends Instruction
{
    public LCMP() {
        super((short)148, (short)1);
    }
    
    public void accept(final Visitor v) {
        v.visitLCMP(this);
    }
}
