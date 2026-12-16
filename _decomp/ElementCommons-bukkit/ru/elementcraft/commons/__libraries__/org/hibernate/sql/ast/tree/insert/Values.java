// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import java.util.List;

public class Values
{
    private final List<Expression> expressions;
    
    public Values(final List<Expression> expressions) {
        this.expressions = expressions;
    }
    
    public List<Expression> getExpressions() {
        return this.expressions;
    }
}
