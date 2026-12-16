// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function.table;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;

public final class JavaTableFunction extends TableFunction
{
    private final FunctionAlias functionAlias;
    private final FunctionAlias.JavaMethod javaMethod;
    
    public JavaTableFunction(final FunctionAlias functionAlias, final Expression[] array) {
        super(array);
        this.functionAlias = functionAlias;
        this.javaMethod = functionAlias.findJavaMethod(array);
        if (this.javaMethod.getDataType() != null) {
            throw DbException.get(90000, this.getName());
        }
    }
    
    @Override
    public ResultInterface getValue(final SessionLocal sessionLocal) {
        return this.javaMethod.getTableValue(sessionLocal, this.args, false);
    }
    
    @Override
    public ResultInterface getValueTemplate(final SessionLocal sessionLocal) {
        return this.javaMethod.getTableValue(sessionLocal, this.args, true);
    }
    
    @Override
    public void optimize(final SessionLocal sessionLocal) {
        super.optimize(sessionLocal);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return Expression.writeExpressions(this.functionAlias.getSQL(sb, n).append('('), this.args, n).append(')');
    }
    
    @Override
    public String getName() {
        return this.functionAlias.getName();
    }
    
    @Override
    public boolean isDeterministic() {
        return this.functionAlias.isDeterministic();
    }
}
