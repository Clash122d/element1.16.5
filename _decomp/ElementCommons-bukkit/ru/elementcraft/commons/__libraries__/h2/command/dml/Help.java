// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import java.io.IOException;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.tools.Csv;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class Help extends Prepared
{
    private final String[] conditions;
    private final Expression[] expressions;
    
    public Help(final SessionLocal sessionLocal, final String[] conditions) {
        super(sessionLocal);
        this.conditions = conditions;
        final Database database = sessionLocal.getDatabase();
        this.expressions = new Expression[] { new ExpressionColumn(database, new Column("SECTION", TypeInfo.TYPE_VARCHAR)), new ExpressionColumn(database, new Column("TOPIC", TypeInfo.TYPE_VARCHAR)), new ExpressionColumn(database, new Column("SYNTAX", TypeInfo.TYPE_VARCHAR)), new ExpressionColumn(database, new Column("TEXT", TypeInfo.TYPE_VARCHAR)) };
    }
    
    @Override
    public ResultInterface queryMeta() {
        final LocalResult localResult = new LocalResult(this.session, this.expressions, 4, 4);
        localResult.done();
        return localResult;
    }
    
    @Override
    public ResultInterface query(final long n) {
        final LocalResult localResult = new LocalResult(this.session, this.expressions, 4, 4);
        try {
            final ResultSet table = getTable();
        Label_0023:
            while (table.next()) {
                final String trim = table.getString(2).trim();
                final String[] conditions = this.conditions;
                for (int length = conditions.length, i = 0; i < length; ++i) {
                    if (!trim.contains(conditions[i])) {
                        continue Label_0023;
                    }
                }
                localResult.addRow(ValueVarchar.get(table.getString(1).trim(), this.session), ValueVarchar.get(trim, this.session), ValueVarchar.get(stripAnnotationsFromSyntax(table.getString(3)), this.session), ValueVarchar.get(processHelpText(table.getString(4)), this.session));
            }
        }
        catch (final Exception ex) {
            throw DbException.convert(ex);
        }
        localResult.done();
        return localResult;
    }
    
    public static String stripAnnotationsFromSyntax(final String s) {
        return s.replaceAll("@c@ ", "").replaceAll("@h2@ ", "").replaceAll("@c@", "").replaceAll("@h2@", "").trim();
    }
    
    public static String processHelpText(String substring) {
        int length;
        int i;
        for (length = substring.length(), i = 0; i < length; ++i) {
            final char char1 = substring.charAt(i);
            if (char1 == '.') {
                ++i;
                break;
            }
            if (char1 == '\"') {
                while (++i < length && substring.charAt(i) != '\"') {}
            }
        }
        substring = substring.substring(0, i);
        return substring.trim();
    }
    
    public static ResultSet getTable() throws IOException {
        final InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(Utils.getResource("/ru/elementcraft/commons/__libraries__/h2/res/help.csv")), StandardCharsets.UTF_8);
        final Csv csv = new Csv();
        csv.setLineCommentCharacter('#');
        return csv.read(inputStreamReader, null);
    }
    
    @Override
    public boolean isQuery() {
        return true;
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    @Override
    public boolean isReadOnly() {
        return true;
    }
    
    @Override
    public int getType() {
        return 57;
    }
    
    @Override
    public boolean isCacheable() {
        return true;
    }
}
