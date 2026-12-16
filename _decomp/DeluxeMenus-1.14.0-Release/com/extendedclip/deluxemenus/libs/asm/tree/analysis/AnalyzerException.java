// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.tree.analysis;

import com.extendedclip.deluxemenus.libs.asm.tree.AbstractInsnNode;

public class AnalyzerException extends Exception
{
    private static final long serialVersionUID = 3154190448018943333L;
    public final transient AbstractInsnNode node;
    
    public AnalyzerException(final AbstractInsnNode insn, final String message) {
        super(message);
        this.node = insn;
    }
    
    public AnalyzerException(final AbstractInsnNode insn, final String message, final Throwable cause) {
        super(message, cause);
        this.node = insn;
    }
    
    public AnalyzerException(final AbstractInsnNode insn, final String message, final Object expected, final Value actual) {
        super(((message == null) ? "Expected " : (message + ": expected ")) + expected + ", but found " + actual);
        this.node = insn;
    }
}
