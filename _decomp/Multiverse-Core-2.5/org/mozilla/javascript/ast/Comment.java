// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

import org.mozilla.javascript.Token;

public class Comment extends AstNode
{
    private String value;
    private Token.CommentType commentType;
    
    public Comment(final int pos, final int len, final Token.CommentType type, final String value) {
        super(pos, len);
        this.type = 162;
        this.commentType = type;
        this.value = value;
    }
    
    public Token.CommentType getCommentType() {
        return this.commentType;
    }
    
    public void setCommentType(final Token.CommentType type) {
        this.commentType = type;
    }
    
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String toSource(final int depth) {
        final StringBuilder sb = new StringBuilder(this.getLength() + 10);
        sb.append(this.makeIndent(depth));
        sb.append(this.value);
        return sb.toString();
    }
    
    @Override
    public void visit(final NodeVisitor v) {
        v.visit(this);
    }
}
