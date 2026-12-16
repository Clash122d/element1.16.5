// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler.util;

import org.apache.bcel.generic.Instruction;

class OutlineableChunkEnd extends MarkerInstruction
{
    public static final Instruction OUTLINEABLECHUNKEND;
    
    private OutlineableChunkEnd() {
    }
    
    public String getName() {
        return OutlineableChunkEnd.class.getName();
    }
    
    public String toString() {
        return this.getName();
    }
    
    public String toString(final boolean verbose) {
        return this.getName();
    }
    
    static {
        OUTLINEABLECHUNKEND = new OutlineableChunkEnd();
    }
}
