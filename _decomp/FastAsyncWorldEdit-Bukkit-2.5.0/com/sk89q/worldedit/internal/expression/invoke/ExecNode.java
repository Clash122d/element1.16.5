// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression.invoke;

import java.lang.invoke.MethodHandle;
import com.sk89q.worldedit.antlr4.runtime.ParserRuleContext;

class ExecNode
{
    final ParserRuleContext ctx;
    final MethodHandle handle;
    
    ExecNode(final ParserRuleContext ctx, final MethodHandle handle) {
        this.ctx = ctx;
        this.handle = handle;
    }
}
