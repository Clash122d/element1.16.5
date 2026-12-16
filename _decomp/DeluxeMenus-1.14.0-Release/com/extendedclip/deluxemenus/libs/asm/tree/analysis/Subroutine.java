// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.tree.analysis;

import java.util.Collection;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.asm.tree.JumpInsnNode;
import java.util.List;
import com.extendedclip.deluxemenus.libs.asm.tree.LabelNode;

final class Subroutine
{
    final LabelNode start;
    final boolean[] localsUsed;
    final List<JumpInsnNode> callers;
    
    Subroutine(final LabelNode start, final int maxLocals, final JumpInsnNode caller) {
        this.start = start;
        this.localsUsed = new boolean[maxLocals];
        (this.callers = new ArrayList<JumpInsnNode>()).add(caller);
    }
    
    Subroutine(final Subroutine subroutine) {
        this.start = subroutine.start;
        this.localsUsed = subroutine.localsUsed.clone();
        this.callers = new ArrayList<JumpInsnNode>(subroutine.callers);
    }
    
    public boolean merge(final Subroutine subroutine) {
        boolean changed = false;
        for (int i = 0; i < this.localsUsed.length; ++i) {
            if (subroutine.localsUsed[i] && !this.localsUsed[i]) {
                this.localsUsed[i] = true;
                changed = true;
            }
        }
        if (subroutine.start == this.start) {
            for (int i = 0; i < subroutine.callers.size(); ++i) {
                final JumpInsnNode caller = subroutine.callers.get(i);
                if (!this.callers.contains(caller)) {
                    this.callers.add(caller);
                    changed = true;
                }
            }
        }
        return changed;
    }
}
