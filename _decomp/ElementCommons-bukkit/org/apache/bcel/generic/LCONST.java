// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public class LCONST extends Instruction implements ConstantPushInstruction, TypedInstruction
{
    private long value;
    
    LCONST() {
    }
    
    public LCONST(final long l) {
        super((short)9, (short)1);
        if (l == 0L) {
            super.opcode = 9;
        }
        else {
            if (l != 1L) {
                throw new ClassGenException("LCONST can be used only for 0 and 1: " + l);
            }
            super.opcode = 10;
        }
        this.value = l;
    }
    
    public Number getValue() {
        return new Long(this.value);
    }
    
    public Type getType(final ConstantPoolGen cp) {
        return Type.LONG;
    }
    
    public void accept(final Visitor v) {
        v.visitPushInstruction(this);
        v.visitStackProducer(this);
        v.visitTypedInstruction(this);
        v.visitConstantPushInstruction(this);
        v.visitLCONST(this);
    }
}
