// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.util.Iterator;
import java.sql.ResultSetMetaData;
import java.sql.ResultSet;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.server.web.ConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.util.SortedProperties;
import java.util.Properties;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.h2.engine.Constants;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.util.ScriptReader;
import java.io.StringReader;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.Connection;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.PrintStream;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class Shell extends Tool implements Runnable
{
    private static final int MAX_ROW_BUFFER = 5000;
    private static final int HISTORY_COUNT = 20;
    private static final char BOX_VERTICAL = '|';
    private PrintStream err;
    private InputStream in;
    private BufferedReader reader;
    private Connection conn;
    private Statement stat;
    private boolean listMode;
    private int maxColumnSize;
    private final ArrayList<String> history;
    private boolean stopHide;
    private String serverPropertiesDir;
    
    public Shell() {
        this.err = System.err;
        this.in = System.in;
        this.maxColumnSize = 100;
        this.history = new ArrayList<String>();
        this.serverPropertiesDir = "~";
    }
    
    public static void main(final String... array) throws SQLException {
        new Shell().runTool(array);
    }
    
    public void setErr(final PrintStream err) {
        this.err = err;
    }
    
    public void setIn(final InputStream in) {
        this.in = in;
    }
    
    public void setInReader(final BufferedReader reader) {
        this.reader = reader;
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        String s = null;
        String s2 = null;
        String s3 = "";
        String s4 = "";
        String s5 = null;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String s6 = array[n];
            if (s6.equals("-url")) {
                s2 = array[++n];
            }
            else if (s6.equals("-user")) {
                s3 = array[++n];
            }
            else if (s6.equals("-password")) {
                s4 = array[++n];
            }
            else if (s6.equals("-driver")) {
                s = array[++n];
            }
            else if (s6.equals("-sql")) {
                s5 = array[++n];
            }
            else if (s6.equals("-properties")) {
                this.serverPropertiesDir = array[++n];
            }
            else {
                if (s6.equals("-help") || s6.equals("-?")) {
                    this.showUsage();
                    return;
                }
                if (s6.equals("-list")) {
                    this.listMode = true;
                }
                else {
                    this.showUsageAndThrowUnsupportedOption(s6);
                }
            }
        }
        if (s2 != null) {
            this.conn = JdbcUtils.getConnection(s, s2, s3, s4);
            this.stat = this.conn.createStatement();
        }
        if (s5 == null) {
            this.promptLoop();
        }
        else {
            final ScriptReader scriptReader = new ScriptReader(new StringReader(s5));
            while (true) {
                final String statement = scriptReader.readStatement();
                if (statement == null) {
                    break;
                }
                this.execute(statement);
            }
            if (this.conn != null) {
                this.conn.close();
            }
        }
    }
    
    public void runTool(final Connection conn, final String... array) throws SQLException {
        this.conn = conn;
        this.stat = conn.createStatement();
        this.runTool(array);
    }
    
    private void showHelp() {
        this.println("Commands are case insensitive; SQL statements end with ';'");
        this.println("help or ?      Display this help");
        this.println("list           Toggle result list / stack trace mode");
        this.println("maxwidth       Set maximum column width (default is 100)");
        this.println("autocommit     Enable or disable autocommit");
        this.println("history        Show the last 20 statements");
        this.println("quit or exit   Close the connection and exit");
        this.println("");
    }
    
    private void promptLoop() {
        this.println("");
        this.println("Welcome to H2 Shell " + Constants.FULL_VERSION);
        this.println("Exit with Ctrl+C");
        if (this.conn != null) {
            this.showHelp();
        }
        String string = null;
        while (true) {
            if (this.reader != null) {
                break Label_0079;
            }
            this.reader = new BufferedReader(new InputStreamReader(this.in));
            try {
                while (true) {
                    if (this.conn == null) {
                        this.connect();
                        this.showHelp();
                    }
                    if (string == null) {
                        this.print("sql> ");
                    }
                    else {
                        this.print("...> ");
                    }
                    String s = this.readLine();
                    if (s == null) {
                        break;
                    }
                    String s2 = s.trim();
                    if (s2.isEmpty()) {
                        continue;
                    }
                    int endsWith = s2.endsWith(";") ? 1 : 0;
                    if (endsWith != 0) {
                        s = s.substring(0, s.lastIndexOf(59));
                        s2 = s2.substring(0, s2.length() - 1);
                    }
                    final String lowerEnglish = StringUtils.toLowerEnglish(s2);
                    if ("exit".equals(lowerEnglish) || "quit".equals(lowerEnglish)) {
                        break;
                    }
                    if ("help".equals(lowerEnglish) || "?".equals(lowerEnglish)) {
                        this.showHelp();
                    }
                    else if ("list".equals(lowerEnglish)) {
                        this.listMode = !this.listMode;
                        this.println("Result list mode is now " + (this.listMode ? "on" : "off"));
                    }
                    else if ("history".equals(lowerEnglish)) {
                        for (int i = 0; i < this.history.size(); ++i) {
                            this.println("#" + (1 + i) + ": " + this.history.get(i).replace('\n', ' ').replace('\r', ' '));
                        }
                        if (!this.history.isEmpty()) {
                            this.println("To re-run a statement, type the number and press and enter");
                        }
                        else {
                            this.println("No history");
                        }
                    }
                    else if (lowerEnglish.startsWith("autocommit")) {
                        final String trimSubstring = StringUtils.trimSubstring(lowerEnglish, "autocommit".length());
                        if ("true".equals(trimSubstring)) {
                            this.conn.setAutoCommit(true);
                        }
                        else if ("false".equals(trimSubstring)) {
                            this.conn.setAutoCommit(false);
                        }
                        else {
                            this.println("Usage: autocommit [true|false]");
                        }
                        this.println("Autocommit is now " + this.conn.getAutoCommit());
                    }
                    else if (lowerEnglish.startsWith("maxwidth")) {
                        final String trimSubstring2 = StringUtils.trimSubstring(lowerEnglish, "maxwidth".length());
                        try {
                            this.maxColumnSize = Integer.parseInt(trimSubstring2);
                        }
                        catch (final NumberFormatException ex) {
                            this.println("Usage: maxwidth <integer value>");
                        }
                        this.println("Maximum column width is now " + this.maxColumnSize);
                    }
                    else {
                        boolean b = true;
                        if (string == null) {
                            if (StringUtils.isNumber(s)) {
                                final int int1 = Integer.parseInt(s);
                                if (int1 == 0 || int1 > this.history.size()) {
                                    this.println("Not found");
                                }
                                else {
                                    string = this.history.get(int1 - 1);
                                    b = false;
                                    this.println(string);
                                    endsWith = 1;
                                }
                            }
                            else {
                                string = s;
                            }
                        }
                        else {
                            string = string + "\n" + s;
                        }
                        if (endsWith == 0) {
                            continue;
                        }
                        if (b) {
                            this.history.add(0, string);
                            if (this.history.size() > 20) {
                                this.history.remove(20);
                            }
                        }
                        this.execute(string);
                        string = null;
                    }
                }
            }
            catch (final SQLException ex2) {
                this.println("SQL Exception: " + ex2.getMessage());
                string = null;
                continue;
            }
            catch (final IOException ex3) {
                this.println(ex3.getMessage());
            }
            catch (final Exception ex4) {
                this.println("Exception: " + ex4.toString());
                ex4.printStackTrace(this.err);
            }
            break;
        }
        if (this.conn != null) {
            try {
                this.conn.close();
                this.println("Connection closed");
            }
            catch (final SQLException ex5) {
                this.println("SQL Exception: " + ex5.getMessage());
                ex5.printStackTrace(this.err);
            }
        }
    }
    
    private void connect() throws IOException, SQLException {
        String url = "jdbc:h2:~/test";
        String user = "";
        String str = null;
        try {
            Properties loadProperties;
            if ("null".equals(this.serverPropertiesDir)) {
                loadProperties = new Properties();
            }
            else {
                loadProperties = SortedProperties.loadProperties(this.serverPropertiesDir + "/" + ".h2.server.properties");
            }
            String s = null;
            boolean b = false;
            int i = 0;
            while (true) {
                final String property = loadProperties.getProperty(Integer.toString(i));
                if (property == null) {
                    break;
                }
                b = true;
                s = property;
                ++i;
            }
            if (b) {
                final ConnectionInfo connectionInfo = new ConnectionInfo(s);
                url = connectionInfo.url;
                user = connectionInfo.user;
                str = connectionInfo.driver;
            }
        }
        catch (final IOException ex) {}
        this.println("[Enter]   " + url);
        this.print("URL       ");
        final String trim = this.readLine(url).trim();
        if (str == null) {
            str = JdbcUtils.getDriver(trim);
        }
        if (str != null) {
            this.println("[Enter]   " + str);
        }
        this.print("Driver    ");
        final String trim2 = this.readLine(str).trim();
        this.println("[Enter]   " + user);
        this.print("User      ");
        final String line = this.readLine(user);
        this.conn = (trim.startsWith("jdbc:h2:") ? this.connectH2(trim2, trim, line) : JdbcUtils.getConnection(trim2, trim, line, this.readPassword()));
        this.stat = this.conn.createStatement();
        this.println("Connected");
    }
    
    private Connection connectH2(final String s, final String str, final String s2) throws IOException, SQLException {
        while (true) {
            final String password = this.readPassword();
            try {
                return JdbcUtils.getConnection(s, str + ";IFEXISTS=TRUE", s2, password);
            }
            catch (final SQLException ex) {
                if (ex.getErrorCode() != 90146) {
                    throw ex;
                }
                this.println("Type the same password again to confirm database creation.");
                if (password.equals(this.readPassword())) {
                    return JdbcUtils.getConnection(s, str, s2, password);
                }
                this.println("Passwords don't match. Try again.");
            }
        }
    }
    
    protected void print(final String s) {
        this.out.print(s);
        this.out.flush();
    }
    
    private void println(final String x) {
        this.out.println(x);
        this.out.flush();
    }
    
    private String readPassword() throws IOException {
        try {
            final Object callStaticMethod = Utils.callStaticMethod("java.lang.System.console", new Object[0]);
            this.print("Password  ");
            final char[] value = (char[])Utils.callMethod(callStaticMethod, "readPassword", new Object[0]);
            return (value == null) ? null : new String(value);
        }
        catch (final Exception ex) {
            final Thread thread = new Thread(this, "Password hider");
            this.stopHide = false;
            thread.start();
            this.print("Password  > ");
            final String line = this.readLine();
            this.stopHide = true;
            try {
                thread.join();
            }
            catch (final InterruptedException ex2) {}
            this.print("\b\b");
            return line;
        }
    }
    
    @Override
    public void run() {
        while (!this.stopHide) {
            this.print("\b\b><");
            try {
                Thread.sleep(10L);
            }
            catch (final InterruptedException ex) {}
        }
    }
    
    private String readLine(final String s) throws IOException {
        final String line = this.readLine();
        return line.isEmpty() ? s : line;
    }
    
    private String readLine() throws IOException {
        final String line = this.reader.readLine();
        if (line == null) {
            throw new IOException("Aborted");
        }
        return line;
    }
    
    private void execute(final String s) {
        if (StringUtils.isWhitespaceOrEmpty(s)) {
            return;
        }
        final long nanoTime = System.nanoTime();
        try {
            ResultSet set = null;
            try {
                if (s.startsWith("@")) {
                    set = JdbcUtils.getMetaResultSet(this.conn, s);
                    this.printResult(set, this.listMode);
                }
                else if (this.stat.execute(s)) {
                    set = this.stat.getResultSet();
                    final int printResult = this.printResult(set, this.listMode);
                    this.println("(" + printResult + ((printResult == 1) ? " row, " : " rows, ") + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime) + " ms)");
                }
                else {
                    long largeUpdateCount;
                    try {
                        largeUpdateCount = this.stat.getLargeUpdateCount();
                    }
                    catch (final UnsupportedOperationException ex) {
                        largeUpdateCount = this.stat.getUpdateCount();
                    }
                    this.println("(Update count: " + largeUpdateCount + ", " + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime) + " ms)");
                }
            }
            finally {
                JdbcUtils.closeSilently(set);
            }
        }
        catch (final SQLException ex2) {
            this.println("Error: " + ex2.toString());
            if (this.listMode) {
                ex2.printStackTrace(this.err);
            }
        }
    }
    
    private int printResult(final ResultSet set, final boolean b) throws SQLException {
        if (b) {
            return this.printResultAsList(set);
        }
        return this.printResultAsTable(set);
    }
    
    private int printResultAsTable(final ResultSet set) throws SQLException {
        final ResultSetMetaData metaData = set.getMetaData();
        final int columnCount = metaData.getColumnCount();
        boolean b = false;
        final ArrayList list = new ArrayList();
        final String[] e = new String[columnCount];
        for (int i = 0; i < columnCount; ++i) {
            final String columnLabel = metaData.getColumnLabel(i + 1);
            e[i] = ((columnLabel == null) ? "" : columnLabel);
        }
        list.add(e);
        int n = 0;
        while (set.next()) {
            ++n;
            b |= this.loadRow(set, columnCount, list);
            if (n > 5000) {
                this.printRows(list, columnCount);
                list.clear();
            }
        }
        this.printRows(list, columnCount);
        list.clear();
        if (b) {
            this.println("(data is partially truncated)");
        }
        return n;
    }
    
    private boolean loadRow(final ResultSet set, final int n, final ArrayList<String[]> list) throws SQLException {
        boolean b = false;
        final String[] e = new String[n];
        for (int i = 0; i < n; ++i) {
            String s = set.getString(i + 1);
            if (s == null) {
                s = "null";
            }
            if (n > 1 && s.length() > this.maxColumnSize) {
                s = s.substring(0, this.maxColumnSize);
                b = true;
            }
            e[i] = s;
        }
        list.add(e);
        return b;
    }
    
    private int[] printRows(final ArrayList<String[]> list, final int n) {
        final int[] array = new int[n];
        for (int i = 0; i < n; ++i) {
            int n2 = 0;
            final Iterator<String[]> iterator = list.iterator();
            while (iterator.hasNext()) {
                n2 = Math.max(n2, iterator.next()[i].length());
            }
            if (n > 1) {
                n2 = Math.min(this.maxColumnSize, n2);
            }
            array[i] = n2;
        }
        for (final String[] array2 : list) {
            final StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; ++j) {
                if (j > 0) {
                    sb.append(' ').append('|').append(' ');
                }
                final String str = array2[j];
                sb.append(str);
                if (j < n - 1) {
                    for (int k = str.length(); k < array[j]; ++k) {
                        sb.append(' ');
                    }
                }
            }
            this.println(sb.toString());
        }
        return array;
    }
    
    private int printResultAsList(final ResultSet set) throws SQLException {
        final ResultSetMetaData metaData = set.getMetaData();
        int max = 0;
        final int columnCount = metaData.getColumnCount();
        final String[] array = new String[columnCount];
        for (int i = 0; i < columnCount; ++i) {
            final String columnLabel = metaData.getColumnLabel(i + 1);
            array[i] = columnLabel;
            max = Math.max(max, columnLabel.length());
        }
        final StringBuilder sb = new StringBuilder();
        int n = 0;
        while (set.next()) {
            ++n;
            sb.setLength();
            if (n > 1) {
                this.println("");
            }
            for (int j = 0; j < columnCount; ++j) {
                if (j > 0) {
                    sb.append('\n');
                }
                final String str = array[j];
                sb.append(str);
                for (int k = str.length(); k < max; ++k) {
                    sb.append(' ');
                }
                sb.append(": ").append(set.getString(j + 1));
            }
            this.println(sb.toString());
        }
        if (n == 0) {
            for (int l = 0; l < columnCount; ++l) {
                if (l > 0) {
                    sb.append('\n');
                }
                sb.append(array[l]);
            }
            this.println(sb.toString());
        }
        return n;
    }
}
