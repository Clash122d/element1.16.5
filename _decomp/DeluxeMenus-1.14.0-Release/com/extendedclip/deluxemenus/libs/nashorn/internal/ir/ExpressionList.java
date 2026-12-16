// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types.Type;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import java.util.Collections;
import java.util.List;

public final class ExpressionList extends Expression
{
    private static final long serialVersionUID = 1L;
    private final List<Expression> expressions;
    
    public ExpressionList(final long token, final int finish, final List<Expression> expressions) {
        super(token, finish);
        this.expressions = expressions;
    }
    
    public List<Expression> getExpressions() {
        return Collections.unmodifiableList((List<? extends Expression>)this.expressions);
    }
    
    @Override
    public Node accept(final NodeVisitor<? extends LexicalContext> visitor) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Type getType() {
        return null;
    }
    
    @Override
    public void toString(final StringBuilder sb, final boolean printType) {
        sb.append("(");
        boolean first = true;
        for (final Expression expression : this.expressions) {
            if (first) {
                first = false;
            }
            else {
                sb.append(", ");
            }
            expression.toString(sb, printType);
        }
        sb.append(")");
    }
}
