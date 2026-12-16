// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.operation;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.WorldEditException;

public final class Operations
{
    private Operations() {
    }
    
    public static void complete(Operation op) throws WorldEditException {
        while (op != null) {
            op = op.resume(new RunContext());
        }
    }
    
    public static void completeLegacy(Operation op) throws MaxChangedBlocksException {
        while (op != null) {
            try {
                op = op.resume(new RunContext());
                continue;
            }
            catch (final MaxChangedBlocksException e) {
                throw e;
            }
            catch (final WorldEditException e2) {
                throw new RuntimeException(e2);
            }
            break;
        }
    }
    
    public static void completeBlindly(Operation op) {
        while (op != null) {
            try {
                op = op.resume(new RunContext());
                continue;
            }
            catch (final WorldEditException e) {
                throw new RuntimeException(e);
            }
            break;
        }
    }
}
