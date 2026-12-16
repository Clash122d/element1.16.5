// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.File;
import java.io.IOException;
import java.io.BufferedReader;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.ScriptReader;
import java.sql.ResultSet;
import java.io.Reader;
import java.sql.Connection;
import java.util.concurrent.TimeUnit;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class RunScript extends Tool
{
    private boolean showResults;
    private boolean checkResults;
    
    public static void main(final String... array) throws SQLException {
        new RunScript().runTool(array);
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        String s = null;
        String s2 = "";
        String s3 = "";
        String s4 = "backup.sql";
        String string = null;
        boolean b = false;
        boolean b2 = false;
        for (int i = 0; array != null && i < array.length; ++i) {
            final String s5 = array[i];
            if (s5.equals("-url")) {
                s = array[++i];
            }
            else if (s5.equals("-user")) {
                s2 = array[++i];
            }
            else if (s5.equals("-password")) {
                s3 = array[++i];
            }
            else if (s5.equals("-continueOnError")) {
                b = true;
            }
            else if (s5.equals("-checkResults")) {
                this.checkResults = true;
            }
            else if (s5.equals("-showResults")) {
                this.showResults = true;
            }
            else if (s5.equals("-script")) {
                s4 = array[++i];
            }
            else if (s5.equals("-time")) {
                b2 = true;
            }
            else if (s5.equals("-driver")) {
                JdbcUtils.loadUserClass(array[++i]);
            }
            else if (s5.equals("-options")) {
                final StringBuilder sb = new StringBuilder();
                ++i;
                while (i < array.length) {
                    sb.append(' ').append(array[i]);
                    ++i;
                }
                string = sb.toString();
            }
            else {
                if (s5.equals("-help") || s5.equals("-?")) {
                    this.showUsage();
                    return;
                }
                this.showUsageAndThrowUnsupportedOption(s5);
            }
        }
        if (s == null) {
            this.showUsage();
            throw new SQLException("URL not set");
        }
        final long nanoTime = System.nanoTime();
        if (string != null) {
            processRunscript(s, s2, s3, s4, string);
        }
        else {
            this.process(s, s2, s3, s4, null, b);
        }
        if (b2) {
            this.out.println("Done in " + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime) + " ms");
        }
    }
    
    public static ResultSet execute(final Connection connection, final Reader reader) throws SQLException {
        final Statement statement = connection.createStatement();
        ResultSet resultSet = null;
        final ScriptReader scriptReader = new ScriptReader(reader);
        while (true) {
            final String statement2 = scriptReader.readStatement();
            if (statement2 == null) {
                break;
            }
            if (StringUtils.isWhitespaceOrEmpty(statement2)) {
                continue;
            }
            if (!statement.execute(statement2)) {
                continue;
            }
            if (resultSet != null) {
                resultSet.close();
            }
            resultSet = statement.getResultSet();
        }
        return resultSet;
    }
    
    private void process(final Connection connection, final String s, final boolean b, final Charset charset) throws SQLException, IOException {
        final BufferedReader bufferedReader = FileUtils.newBufferedReader(s, charset);
        try {
            this.process(connection, b, FileUtils.getParent(s), bufferedReader, charset);
        }
        finally {
            IOUtils.closeSilently(bufferedReader);
        }
    }
    
    private void process(final Connection connection, final boolean b, final String str, final Reader reader, final Charset charset) throws SQLException, IOException {
        final Statement statement = connection.createStatement();
        final ScriptReader scriptReader = new ScriptReader(reader);
        while (true) {
            final String statement2 = scriptReader.readStatement();
            if (statement2 == null) {
                break;
            }
            final String trim = statement2.trim();
            if (trim.isEmpty()) {
                continue;
            }
            if (trim.startsWith("@") && StringUtils.toUpperEnglish(trim).startsWith("@INCLUDE")) {
                String str2 = StringUtils.trimSubstring(statement2, "@INCLUDE".length());
                if (!FileUtils.isAbsolute(str2)) {
                    str2 = str + File.separatorChar + str2;
                }
                this.process(connection, str2, b, charset);
            }
            else {
                try {
                    if (this.showResults && !trim.startsWith("-->")) {
                        this.out.print(statement2 + ";");
                    }
                    if (this.showResults || this.checkResults) {
                        if (!statement.execute(statement2)) {
                            continue;
                        }
                        final ResultSet resultSet = statement.getResultSet();
                        final int columnCount = resultSet.getMetaData().getColumnCount();
                        final StringBuilder sb = new StringBuilder();
                        while (resultSet.next()) {
                            sb.append("\n-->");
                            for (int i = 0; i < columnCount; ++i) {
                                String str3 = resultSet.getString(i + 1);
                                if (str3 != null) {
                                    str3 = StringUtils.replaceAll(StringUtils.replaceAll(StringUtils.replaceAll(str3, "\r\n", "\n"), "\n", "\n-->    "), "\r", "\r-->    ");
                                }
                                sb.append(' ').append(str3);
                            }
                        }
                        sb.append("\n;");
                        final String string = sb.toString();
                        if (this.showResults) {
                            this.out.print(string);
                        }
                        if (!this.checkResults) {
                            continue;
                        }
                        final String replaceAll = StringUtils.replaceAll(StringUtils.replaceAll(scriptReader.readStatement() + ";", "\r\n", "\n"), "\r", "\n");
                        if (!replaceAll.equals(string)) {
                            throw new SQLException("Unexpected output for:\n" + statement2.trim() + "\nGot:\n" + StringUtils.replaceAll(string, " ", "+") + "\nExpected:\n" + StringUtils.replaceAll(replaceAll, " ", "+"));
                        }
                        continue;
                    }
                    else {
                        statement.execute(statement2);
                    }
                }
                catch (final Exception ex) {
                    if (!b) {
                        throw DbException.toSQLException(ex);
                    }
                    ex.printStackTrace(this.out);
                }
            }
        }
    }
    
    private static void processRunscript(final String s, final String s2, final String s3, final String str, final String str2) throws SQLException {
        try (final Connection connection = JdbcUtils.getConnection(null, s, s2, s3);
             final Statement statement = connection.createStatement()) {
            statement.execute("RUNSCRIPT FROM '" + str + "' " + str2);
        }
    }
    
    public static void execute(final String s, final String s2, final String s3, final String s4, final Charset charset, final boolean b) throws SQLException {
        new RunScript().process(s, s2, s3, s4, charset, b);
    }
    
    void process(final String s, final String s2, final String s3, final String s4, Charset utf_8, final boolean b) throws SQLException {
        if (utf_8 == null) {
            utf_8 = StandardCharsets.UTF_8;
        }
        try (final Connection connection = JdbcUtils.getConnection(null, s, s2, s3)) {
            this.process(connection, s4, b, utf_8);
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, s4);
        }
    }
}
