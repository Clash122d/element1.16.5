// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import java.util.Collections;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.visitor.NodeVisitor;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types.Type;
import java.util.List;

public final class TemplateLiteral extends Expression
{
    private static final long serialVersionUID = 1L;
    private final List<Expression> exprs;
    
    public TemplateLiteral(final List<Expression> exprs) {
        super(exprs.get(0).getToken(), exprs.get(exprs.size() - 1).finish);
        this.exprs = exprs;
    }
    
    @Override
    public Type getType() {
        return Type.STRING;
    }
    
    @Override
    public Node accept(final NodeVisitor<? extends LexicalContext> visitor) {
        if (visitor.enterTemplateLiteral(this)) {
            return visitor.leaveTemplateLiteral(this);
        }
        return this;
    }
    
    @Override
    public void toString(final StringBuilder sb, final boolean printType) {
        for (final Expression expr : this.exprs) {
            sb.append(expr);
        }
    }
    
    public List<Expression> getExpressions() {
        return Collections.unmodifiableList((List<? extends Expression>)this.exprs);
    }
}
