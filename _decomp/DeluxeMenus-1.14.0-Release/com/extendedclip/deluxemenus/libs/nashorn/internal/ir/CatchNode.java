// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.annotations.Immutable;

@Immutable
public final class CatchNode extends Statement
{
    private static final long serialVersionUID = 1L;
    private final Expression exception;
    private final Expression exceptionCondition;
    private final Block body;
    private final boolean isSyntheticRethrow;
    
    public CatchNode(final int lineNumber, final long token, final int finish, final Expression exception, final Expression exceptionCondition, final Block body, final boolean isSyntheticRethrow) {
        super(lineNumber, token, finish);
        if (exception instanceof IdentNode) {
            this.exception = ((IdentNode)exception).setIsInitializedHere();
        }
        else {
            if (!(exception instanceof LiteralNode.ArrayLiteralNode) && !(exception instanceof ObjectNode)) {
                throw new IllegalArgumentException("invalid catch parameter");
            }
            this.exception = exception;
        }
        this.exceptionCondition = exceptionCondition;
        this.body = body;
        this.isSyntheticRethrow = isSyntheticRethrow;
    }
    
    private CatchNode(final CatchNode catchNode, final Expression exception, final Expression exceptionCondition, final Block body, final boolean isSyntheticRethrow) {
        super(catchNode);
        this.exception = exception;
        this.exceptionCondition = exceptionCondition;
        this.body = body;
        this.isSyntheticRethrow = isSyntheticRethrow;
    }
    
    @Override
    public Node accept(final NodeVisitor<? extends LexicalContext> visitor) {
        if (visitor.enterCatchNode(this)) {
            return visitor.leaveCatchNode(this.setException((Expression)this.exception.accept(visitor)).setExceptionCondition((this.exceptionCondition == null) ? null : ((Expression)this.exceptionCondition.accept(visitor))).setBody((Block)this.body.accept(visitor)));
        }
        return this;
    }
    
    @Override
    public boolean isTerminal() {
        return this.body.isTerminal();
    }
    
    @Override
    public void toString(final StringBuilder sb, final boolean printTypes) {
        sb.append(" catch (");
        this.exception.toString(sb, printTypes);
        if (this.exceptionCondition != null) {
            sb.append(" if ");
            this.exceptionCondition.toString(sb, printTypes);
        }
        sb.append(')');
    }
    
    public Expression getException() {
        return this.exception;
    }
    
    public IdentNode getExceptionIdentifier() {
        return (IdentNode)this.exception;
    }
    
    public Expression getExceptionCondition() {
        return this.exceptionCondition;
    }
    
    public CatchNode setExceptionCondition(final Expression exceptionCondition) {
        if (this.exceptionCondition == exceptionCondition) {
            return this;
        }
        return new CatchNode(this, this.exception, exceptionCondition, this.body, this.isSyntheticRethrow);
    }
    
    public Block getBody() {
        return this.body;
    }
    
    public CatchNode setException(final Expression exception) {
        if (this.exception == exception) {
            return this;
        }
        if (!(exception instanceof IdentNode) && !(exception instanceof LiteralNode.ArrayLiteralNode) && !(exception instanceof ObjectNode)) {
            throw new IllegalArgumentException("invalid catch parameter");
        }
        return new CatchNode(this, exception, this.exceptionCondition, this.body, this.isSyntheticRethrow);
    }
    
    private CatchNode setBody(final Block body) {
        if (this.body == body) {
            return this;
        }
        return new CatchNode(this, this.exception, this.exceptionCondition, body, this.isSyntheticRethrow);
    }
    
    public boolean isSyntheticRethrow() {
        return this.isSyntheticRethrow;
    }
}
