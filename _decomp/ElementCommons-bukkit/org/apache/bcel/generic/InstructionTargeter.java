// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.bcel.generic;

public interface InstructionTargeter
{
    boolean containsTarget(final InstructionHandle p0);
    
    void updateTarget(final InstructionHandle p0, final InstructionHandle p1);
}
