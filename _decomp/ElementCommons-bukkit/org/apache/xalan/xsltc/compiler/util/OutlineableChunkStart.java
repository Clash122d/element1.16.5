// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler.util;

import org.apache.bcel.generic.Instruction;

class OutlineableChunkStart extends MarkerInstruction
{
    public static final Instruction OUTLINEABLECHUNKSTART;
    
    private OutlineableChunkStart() {
    }
    
    public String getName() {
        return OutlineableChunkStart.class.getName();
    }
    
    public String toString() {
        return this.getName();
    }
    
    public String toString(final boolean verbose) {
        return this.getName();
    }
    
    static {
        OUTLINEABLECHUNKSTART = new OutlineableChunkStart();
    }
}
