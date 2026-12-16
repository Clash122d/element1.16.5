// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.schema;

import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.Value;

public final class Constant extends SchemaObject
{
    private Value value;
    private ValueExpression expression;
    
    public Constant(final Schema schema, final int n, final String s) {
        super(schema, n, s, 8);
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder sb = new StringBuilder("CREATE CONSTANT ");
        this.getSQL(sb, 0).append(" VALUE ");
        return this.value.getSQL(sb, 0).toString();
    }
    
    @Override
    public int getType() {
        return 11;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.database.removeMeta(sessionLocal, this.getId());
        this.invalidate();
    }
    
    public void setValue(final Value value) {
        this.value = value;
        this.expression = ValueExpression.get(value);
    }
    
    public ValueExpression getValue() {
        return this.expression;
    }
}
