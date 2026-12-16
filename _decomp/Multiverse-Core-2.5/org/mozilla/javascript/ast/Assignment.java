// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.ast;

public class Assignment extends InfixExpression
{
    public Assignment() {
    }
    
    public Assignment(final int pos) {
        super(pos);
    }
    
    public Assignment(final int pos, final int len) {
        super(pos, len);
    }
    
    public Assignment(final int pos, final int len, final AstNode left, final AstNode right) {
        super(pos, len, left, right);
    }
    
    public Assignment(final AstNode left, final AstNode right) {
        super(left, right);
    }
    
    public Assignment(final int operator, final AstNode left, final AstNode right, final int operatorPos) {
        super(operator, left, right, operatorPos);
    }
}
