// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler.util;

import java.io.IOException;
import java.io.DataOutputStream;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.Visitor;
import org.apache.bcel.generic.Instruction;

abstract class MarkerInstruction extends Instruction
{
    public MarkerInstruction() {
        super((short)(-1), (short)0);
    }
    
    public void accept(final Visitor v) {
    }
    
    public final int consumeStack(final ConstantPoolGen cpg) {
        return 0;
    }
    
    public final int produceStack(final ConstantPoolGen cpg) {
        return 0;
    }
    
    public Instruction copy() {
        return this;
    }
    
    public final void dump(final DataOutputStream out) throws IOException {
    }
}
