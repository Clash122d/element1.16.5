// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.tree.analysis;

import com.extendedclip.deluxemenus.libs.asm.tree.AbstractInsnNode;
import java.util.Set;

public class SourceValue implements Value
{
    public final int size;
    public final Set<AbstractInsnNode> insns;
    
    public SourceValue(final int size) {
        this(size, new SmallSet<AbstractInsnNode>());
    }
    
    public SourceValue(final int size, final AbstractInsnNode insnNode) {
        this.size = size;
        this.insns = new SmallSet<AbstractInsnNode>(insnNode);
    }
    
    public SourceValue(final int size, final Set<AbstractInsnNode> insnSet) {
        this.size = size;
        this.insns = insnSet;
    }
    
    public int getSize() {
        return this.size;
    }
    
    @Override
    public boolean equals(final Object value) {
        if (!(value instanceof SourceValue)) {
            return false;
        }
        final SourceValue sourceValue = (SourceValue)value;
        return this.size == sourceValue.size && this.insns.equals(sourceValue.insns);
    }
    
    @Override
    public int hashCode() {
        return this.insns.hashCode();
    }
}
