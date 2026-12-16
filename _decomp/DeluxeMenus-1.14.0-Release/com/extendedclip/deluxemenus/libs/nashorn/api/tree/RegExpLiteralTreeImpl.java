// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.parser.Lexer;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Expression;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.LiteralNode;

final class RegExpLiteralTreeImpl extends ExpressionTreeImpl implements RegExpLiteralTree
{
    private final String pattern;
    private final String options;
    
    RegExpLiteralTreeImpl(final LiteralNode<?> node) {
        super(node);
        assert node.getValue() instanceof Lexer.RegexToken : "regexp expected";
        final Lexer.RegexToken regex = (Lexer.RegexToken)node.getValue();
        this.pattern = regex.getExpression();
        this.options = regex.getOptions();
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.REGEXP_LITERAL;
    }
    
    @Override
    public String getPattern() {
        return this.pattern;
    }
    
    @Override
    public String getOptions() {
        return this.options;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitRegExpLiteral(this, data);
    }
}
