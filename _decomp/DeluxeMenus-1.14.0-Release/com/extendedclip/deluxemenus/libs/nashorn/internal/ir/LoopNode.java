// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.Label;

public abstract class LoopNode extends BreakableStatement
{
    private static final long serialVersionUID = 1L;
    protected final Label continueLabel;
    protected final JoinPredecessorExpression test;
    protected final Block body;
    protected final boolean controlFlowEscapes;
    
    protected LoopNode(final int lineNumber, final long token, final int finish, final Block body, final JoinPredecessorExpression test, final boolean controlFlowEscapes) {
        super(lineNumber, token, finish, new Label("while_break"));
        this.continueLabel = new Label("while_continue");
        this.body = body;
        this.controlFlowEscapes = controlFlowEscapes;
        this.test = test;
    }
    
    protected LoopNode(final LoopNode loopNode, final JoinPredecessorExpression test, final Block body, final boolean controlFlowEscapes, final LocalVariableConversion conversion) {
        super(loopNode, conversion);
        this.continueLabel = new Label(loopNode.continueLabel);
        this.test = test;
        this.body = body;
        this.controlFlowEscapes = controlFlowEscapes;
    }
    
    @Override
    public abstract Node ensureUniqueLabels(final LexicalContext lc);
    
    public boolean controlFlowEscapes() {
        return this.controlFlowEscapes;
    }
    
    @Override
    public boolean isTerminal() {
        return this.mustEnter() && !this.controlFlowEscapes && (this.body.isTerminal() || this.test == null);
    }
    
    public abstract boolean mustEnter();
    
    public Label getContinueLabel() {
        return this.continueLabel;
    }
    
    @Override
    public List<Label> getLabels() {
        return List.of(this.breakLabel, this.continueLabel);
    }
    
    @Override
    public boolean isLoop() {
        return true;
    }
    
    public abstract Block getBody();
    
    public abstract LoopNode setBody(final LexicalContext lc, final Block body);
    
    public final JoinPredecessorExpression getTest() {
        return this.test;
    }
    
    public abstract LoopNode setTest(final LexicalContext lc, final JoinPredecessorExpression test);
    
    public abstract LoopNode setControlFlowEscapes(final LexicalContext lc, final boolean controlFlowEscapes);
    
    public abstract boolean hasPerIterationScope();
}
