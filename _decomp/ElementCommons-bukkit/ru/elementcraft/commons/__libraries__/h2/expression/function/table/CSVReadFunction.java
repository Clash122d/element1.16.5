// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.function.table;

import java.sql.ResultSet;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CSVWriteFunction;
import ru.elementcraft.commons.__libraries__.h2.tools.Csv;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public final class CSVReadFunction extends TableFunction
{
    public CSVReadFunction() {
        super(new Expression[4]);
    }
    
    @Override
    public ResultInterface getValue(final SessionLocal sessionLocal) {
        sessionLocal.getUser().checkAdmin();
        final String value = this.getValue(sessionLocal, 0);
        final String value2 = this.getValue(sessionLocal, 1);
        final Csv csv = new Csv();
        final String value3 = this.getValue(sessionLocal, 2);
        String setOptions;
        if (value3 != null && value3.indexOf(61) >= 0) {
            setOptions = csv.setOptions(value3);
        }
        else {
            setOptions = value3;
            final String value4 = this.getValue(sessionLocal, 3);
            final String value5 = this.getValue(sessionLocal, 4);
            final String value6 = this.getValue(sessionLocal, 5);
            final String value7 = this.getValue(sessionLocal, 6);
            CSVWriteFunction.setCsvDelimiterEscape(csv, value4, value5, value6);
            csv.setNullString(value7);
        }
        final String[] arraySplit = StringUtils.arraySplit(value2, csv.getFieldSeparatorRead(), true);
        try {
            return FunctionAlias.JavaMethod.resultSetToResult(sessionLocal, csv.read(value, arraySplit, setOptions), Integer.MAX_VALUE);
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
    }
    
    private String getValue(final SessionLocal sessionLocal, final int n) {
        return getValue(sessionLocal, this.args, n);
    }
    
    @Override
    public void optimize(final SessionLocal sessionLocal) {
        super.optimize(sessionLocal);
        final int length = this.args.length;
        if (length < 1 || length > 7) {
            throw DbException.get(7001, this.getName(), "1..7");
        }
    }
    
    @Override
    public ResultInterface getValueTemplate(final SessionLocal sessionLocal) {
        sessionLocal.getUser().checkAdmin();
        final String value = getValue(sessionLocal, this.args, 0);
        if (value == null) {
            throw DbException.get(90012, "fileName");
        }
        final String value2 = getValue(sessionLocal, this.args, 1);
        final Csv csv = new Csv();
        final String value3 = getValue(sessionLocal, this.args, 2);
        String setOptions;
        if (value3 != null && value3.indexOf(61) >= 0) {
            setOptions = csv.setOptions(value3);
        }
        else {
            setOptions = value3;
            final String value4 = getValue(sessionLocal, this.args, 3);
            final String value5 = getValue(sessionLocal, this.args, 4);
            final Object o = getValue(sessionLocal, this.args, 5);
            CSVWriteFunction.setCsvDelimiterEscape(csv, value4, value5, (String)o);
        }
        final String[] arraySplit = StringUtils.arraySplit(value2, csv.getFieldSeparatorRead(), true);
        Object o;
        try (final ResultSet read = csv.read(value, arraySplit, setOptions)) {
            o = FunctionAlias.JavaMethod.resultSetToResult(sessionLocal, read, 0);
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
        finally {
            csv.close();
        }
        return (ResultInterface)o;
    }
    
    private static String getValue(final SessionLocal sessionLocal, final Expression[] array, final int n) {
        return (n < array.length) ? array[n].getValue(sessionLocal).getString() : null;
    }
    
    @Override
    public String getName() {
        return "CSVREAD";
    }
    
    @Override
    public boolean isDeterministic() {
        return false;
    }
}
