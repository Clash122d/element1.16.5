// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.command.query.Query;

public final class ArrayConstructorByQuery extends Expression
{
    private final Query query;
    private TypeInfo componentType;
    private TypeInfo type;
    
    public ArrayConstructorByQuery(final Query query) {
        this.query = query;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        return StringUtils.indent(sb.append("ARRAY ("), this.query.getPlanSQL(n), 4, false).append(')');
    }
    
    @Override
    public Value getValue(final SessionLocal session) {
        this.query.setSession(session);
        final ArrayList list = new ArrayList();
        try (final ResultInterface query = this.query.query(0L)) {
            while (query.next()) {
                list.add(query.currentRow()[0]);
            }
        }
        return ValueArray.get(this.componentType, list.toArray(new Value[0]), session);
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.query.mapColumns(columnResolver, n + 1);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.query.prepare();
        if (this.query.getColumnCount() != 1) {
            throw DbException.get(90052);
        }
        this.componentType = this.query.getExpressions().get(0).getType();
        this.type = TypeInfo.getTypeInfo(40, -1L, -1, this.componentType);
        return this;
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        this.query.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.query.updateAggregate(sessionLocal, n);
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        return this.query.isEverything(expressionVisitor);
    }
    
    @Override
    public int getCost() {
        return this.query.getCostAsExpression();
    }
}
