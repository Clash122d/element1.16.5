// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class DBObjectFunction extends FunctionN
{
    public static final int DB_OBJECT_ID = 0;
    public static final int DB_OBJECT_SQL = 1;
    private static final String[] NAMES;
    private final int function;
    
    public DBObjectFunction(final Expression expression, final Expression expression2, final Expression expression3, final int function) {
        super((expression3 == null) ? new Expression[] { expression, expression2 } : new Expression[] { expression, expression2, expression3 });
        this.function = function;
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2, final Value value3) {
        sessionLocal.getUser().checkAdmin();
        final String string = value.getString();
        DbObject dbObject = null;
        if (value3 != null) {
            final Schema schema = sessionLocal.getDatabase().findSchema(value2.getString());
            if (schema == null) {
                return ValueNull.INSTANCE;
            }
            final String string2 = value3.getString();
            final String s = string;
            switch (s) {
                case "CONSTANT": {
                    dbObject = schema.findConstant(string2);
                    break;
                }
                case "CONSTRAINT": {
                    dbObject = schema.findConstraint(sessionLocal, string2);
                    break;
                }
                case "DOMAIN": {
                    dbObject = schema.findDomain(string2);
                    break;
                }
                case "INDEX": {
                    dbObject = schema.findIndex(sessionLocal, string2);
                    break;
                }
                case "ROUTINE": {
                    dbObject = schema.findFunctionOrAggregate(string2);
                    break;
                }
                case "SEQUENCE": {
                    dbObject = schema.findSequence(string2);
                    break;
                }
                case "SYNONYM": {
                    dbObject = schema.getSynonym(string2);
                    break;
                }
                case "TABLE": {
                    dbObject = schema.findTableOrView(sessionLocal, string2);
                    break;
                }
                case "TRIGGER": {
                    dbObject = schema.findTrigger(string2);
                    break;
                }
                default: {
                    return ValueNull.INSTANCE;
                }
            }
        }
        else {
            final String string3 = value2.getString();
            final Database database = sessionLocal.getDatabase();
            final String s2 = string;
            switch (s2) {
                case "ROLE": {
                    dbObject = database.findRole(string3);
                    break;
                }
                case "SETTING": {
                    dbObject = database.findSetting(string3);
                    break;
                }
                case "SCHEMA": {
                    dbObject = database.findSchema(string3);
                    break;
                }
                case "USER": {
                    dbObject = database.findUser(string3);
                    break;
                }
                default: {
                    return ValueNull.INSTANCE;
                }
            }
        }
        if (dbObject == null) {
            return ValueNull.INSTANCE;
        }
        switch (this.function) {
            case 0: {
                return ValueInteger.get(dbObject.getId());
            }
            case 1: {
                final String createSQLForMeta = dbObject.getCreateSQLForMeta();
                return (createSQLForMeta != null) ? ValueVarchar.get(createSQLForMeta, sessionLocal) : ValueNull.INSTANCE;
            }
            default: {
                throw DbException.getInternalError("function=" + this.function);
            }
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.optimizeArguments(sessionLocal, false);
        this.type = ((this.function == 0) ? TypeInfo.TYPE_INTEGER : TypeInfo.TYPE_VARCHAR);
        return this;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2: {
                return false;
            }
            default: {
                return super.isEverything(expressionVisitor);
            }
        }
    }
    
    @Override
    public String getName() {
        return DBObjectFunction.NAMES[this.function];
    }
    
    static {
        NAMES = new String[] { "DB_OBJECT_ID", "DB_OBJECT_SQL" };
    }
}
