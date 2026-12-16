// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class CompatibilitySequenceValueFunction extends Function1_2
{
    private final boolean current;
    
    public CompatibilitySequenceValueFunction(final Expression expression, final Expression expression2, final boolean current) {
        super(expression, expression2);
        this.current = current;
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2) {
        String s;
        String s2;
        if (value2 == null) {
            final Parser parser = new Parser(sessionLocal);
            final String string = value.getString();
            final Expression expression = parser.parseExpression(string);
            if (!(expression instanceof ExpressionColumn)) {
                throw DbException.getSyntaxError(string, 1);
            }
            final ExpressionColumn expressionColumn = (ExpressionColumn)expression;
            s = expressionColumn.getOriginalTableAliasName();
            if (s == null) {
                s = sessionLocal.getCurrentSchemaName();
                s2 = string;
            }
            else {
                s2 = expressionColumn.getColumnName(sessionLocal, -1);
            }
        }
        else {
            s = value.getString();
            s2 = value2.getString();
        }
        final Database database = sessionLocal.getDatabase();
        Schema schema = database.findSchema(s);
        if (schema == null) {
            schema = database.getSchema(StringUtils.toUpperEnglish(s));
        }
        Sequence sequence = schema.findSequence(s2);
        if (sequence == null) {
            sequence = schema.getSequence(StringUtils.toUpperEnglish(s2));
        }
        return (this.current ? sessionLocal.getCurrentValueFor(sequence) : sessionLocal.getNextValueFor(sequence, null)).convertTo(this.type);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.left = this.left.optimize(sessionLocal);
        if (this.right != null) {
            this.right = this.right.optimize(sessionLocal);
        }
        this.type = (sessionLocal.getMode().decimalSequences ? TypeInfo.TYPE_NUMERIC_BIGINT : TypeInfo.TYPE_BIGINT);
        return this;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 0:
            case 2:
            case 8: {
                return false;
            }
            case 5: {
                if (!this.current) {
                    return false;
                }
                break;
            }
        }
        return super.isEverything(expressionVisitor);
    }
    
    @Override
    public String getName() {
        return this.current ? "CURRVAL" : "NEXTVAL";
    }
}
