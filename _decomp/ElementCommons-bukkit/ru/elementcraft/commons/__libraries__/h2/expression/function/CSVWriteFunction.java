// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.tools.Csv;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class CSVWriteFunction extends FunctionN
{
    public CSVWriteFunction() {
        super(new Expression[4]);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        sessionLocal.getUser().checkAdmin();
        final JdbcConnection connection = sessionLocal.createConnection(false);
        final Csv csv = new Csv();
        final String value = this.getValue(sessionLocal, 2);
        String setOptions;
        if (value != null && value.indexOf(61) >= 0) {
            setOptions = csv.setOptions(value);
        }
        else {
            setOptions = value;
            final String value2 = this.getValue(sessionLocal, 3);
            final String value3 = this.getValue(sessionLocal, 4);
            final String value4 = this.getValue(sessionLocal, 5);
            final String value5 = this.getValue(sessionLocal, 6);
            final String value6 = this.getValue(sessionLocal, 7);
            setCsvDelimiterEscape(csv, value2, value3, value4);
            csv.setNullString(value5);
            if (value6 != null) {
                csv.setLineSeparator(value6);
            }
        }
        try {
            return ValueInteger.get(csv.write(connection, this.args[0].getValue(sessionLocal).getString(), this.args[1].getValue(sessionLocal).getString(), setOptions));
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
    }
    
    private String getValue(final SessionLocal sessionLocal, final int n) {
        return (n < this.args.length) ? this.args[n].getValue(sessionLocal).getString() : null;
    }
    
    public static void setCsvDelimiterEscape(final Csv csv, final String fieldSeparatorWrite, final String s, final String s2) {
        if (fieldSeparatorWrite != null) {
            csv.setFieldSeparatorWrite(fieldSeparatorWrite);
            if (!fieldSeparatorWrite.isEmpty()) {
                csv.setFieldSeparatorRead(fieldSeparatorWrite.charAt(0));
            }
        }
        if (s != null) {
            csv.setFieldDelimiter(s.isEmpty() ? '\0' : s.charAt(0));
        }
        if (s2 != null) {
            csv.setEscapeCharacter(s2.isEmpty() ? '\0' : s2.charAt(0));
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        this.optimizeArguments(sessionLocal, false);
        final int length = this.args.length;
        if (length < 2 || length > 8) {
            throw DbException.get(7001, this.getName(), "2..8");
        }
        this.type = TypeInfo.TYPE_INTEGER;
        return this;
    }
    
    @Override
    public String getName() {
        return "CSVWRITE";
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        if (!super.isEverything(expressionVisitor)) {
            return false;
        }
        switch (expressionVisitor.getType()) {
            case 2:
            case 5:
            case 8: {
                return false;
            }
            default: {
                return true;
            }
        }
    }
}
