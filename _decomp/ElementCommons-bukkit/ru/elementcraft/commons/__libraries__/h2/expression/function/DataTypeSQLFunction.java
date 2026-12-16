// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.schema.Constant;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter2;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class DataTypeSQLFunction extends FunctionN
{
    public DataTypeSQLFunction(final Expression expression, final Expression expression2, final Expression expression3, final Expression expression4) {
        super(new Expression[] { expression, expression2, expression3, expression4 });
    }
    
    public Value getValue(final SessionLocal sessionLocal, final Value value, final Value value2, final Value value3) {
        final Schema schema = sessionLocal.getDatabase().findSchema(value.getString());
        if (schema == null) {
            return ValueNull.INSTANCE;
        }
        final String string = value2.getString();
        final String string2 = value3.getString();
        final String string3 = this.args[3].getValue(sessionLocal).getString();
        if (string3 == null) {
            return ValueNull.INSTANCE;
        }
        final String s = string2;
        TypeInfo typeInfo = null;
        switch (s) {
            case "CONSTANT": {
                final Constant constant = schema.findConstant(string);
                if (constant == null || !string3.equals("TYPE")) {
                    return ValueNull.INSTANCE;
                }
                typeInfo = constant.getValue().getType();
                break;
            }
            case "DOMAIN": {
                final Domain domain = schema.findDomain(string);
                if (domain == null || !string3.equals("TYPE")) {
                    return ValueNull.INSTANCE;
                }
                typeInfo = domain.getDataType();
                break;
            }
            case "ROUTINE": {
                final int lastIndex = string.lastIndexOf(95);
                if (lastIndex < 0) {
                    return ValueNull.INSTANCE;
                }
                final FunctionAlias function = schema.findFunction(string.substring(0, lastIndex));
                if (function == null) {
                    return ValueNull.INSTANCE;
                }
                int int1;
                try {
                    int1 = Integer.parseInt(string.substring(lastIndex + 1));
                }
                catch (final NumberFormatException ex) {
                    return ValueNull.INSTANCE;
                }
                FunctionAlias.JavaMethod[] javaMethods;
                try {
                    javaMethods = function.getJavaMethods();
                }
                catch (final DbException ex2) {
                    return ValueNull.INSTANCE;
                }
                if (int1 < 1 || int1 > javaMethods.length) {
                    return ValueNull.INSTANCE;
                }
                final FunctionAlias.JavaMethod javaMethod = javaMethods[int1 - 1];
                if (string3.equals("RESULT")) {
                    typeInfo = javaMethod.getDataType();
                    break;
                }
                int int2;
                try {
                    int2 = Integer.parseInt(string3);
                }
                catch (final NumberFormatException ex3) {
                    return ValueNull.INSTANCE;
                }
                if (int2 < 1) {
                    return ValueNull.INSTANCE;
                }
                if (!javaMethod.hasConnectionParam()) {
                    --int2;
                }
                final Class<?>[] columnClasses = javaMethod.getColumnClasses();
                if (int2 >= columnClasses.length) {
                    return ValueNull.INSTANCE;
                }
                typeInfo = ValueToObjectConverter2.classToType(columnClasses[int2]);
                break;
            }
            case "TABLE": {
                final Table tableOrView = schema.findTableOrView(sessionLocal, string);
                if (tableOrView == null) {
                    return ValueNull.INSTANCE;
                }
                int int3;
                try {
                    int3 = Integer.parseInt(string3);
                }
                catch (final NumberFormatException ex4) {
                    return ValueNull.INSTANCE;
                }
                final Column[] columns = tableOrView.getColumns();
                if (int3 < 1 || int3 > columns.length) {
                    return ValueNull.INSTANCE;
                }
                typeInfo = columns[int3 - 1].getType();
                break;
            }
            default: {
                return ValueNull.INSTANCE;
            }
        }
        return ValueVarchar.get(typeInfo.getSQL(0));
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.optimizeArguments(sessionLocal, false);
        this.type = TypeInfo.TYPE_VARCHAR;
        return this;
    }
    
    @Override
    public String getName() {
        return "DATA_TYPE_SQL";
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
}
