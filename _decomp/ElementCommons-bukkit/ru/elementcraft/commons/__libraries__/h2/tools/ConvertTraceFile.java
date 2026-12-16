// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.io.PrintWriter;
import java.io.LineNumberReader;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.SQLException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class ConvertTraceFile extends Tool
{
    private final HashMap<String, Stat> stats;
    private long timeTotal;
    
    public ConvertTraceFile() {
        this.stats = new HashMap<String, Stat>();
    }
    
    public static void main(final String... array) throws SQLException {
        new ConvertTraceFile().runTool(array);
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        String s = "test.trace.db";
        String s2 = "Test";
        String s3 = "test.sql";
        for (int n = 0; array != null && n < array.length; ++n) {
            final String s4 = array[n];
            if (s4.equals("-traceFile")) {
                s = array[++n];
            }
            else if (s4.equals("-javaClass")) {
                s2 = array[++n];
            }
            else if (s4.equals("-script")) {
                s3 = array[++n];
            }
            else {
                if (s4.equals("-help") || s4.equals("-?")) {
                    this.showUsage();
                    return;
                }
                this.showUsageAndThrowUnsupportedOption(s4);
            }
        }
        try {
            this.convertFile(s, s2, s3);
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, s);
        }
    }
    
    private void convertFile(final String s, final String str, final String s2) throws IOException {
        final LineNumberReader lineNumberReader = new LineNumberReader(IOUtils.getReader(FileUtils.newInputStream(s)));
        final PrintWriter printWriter = new PrintWriter(IOUtils.getBufferedWriter(FileUtils.newOutputStream(str + ".java", false)));
        final PrintWriter printWriter2 = new PrintWriter(IOUtils.getBufferedWriter(FileUtils.newOutputStream(s2, false)));
        printWriter.println("import java.io.*;");
        printWriter.println("import java.sql.*;");
        printWriter.println("import java.math.*;");
        printWriter.println("import java.util.Calendar;");
        String str2 = str.replace('\\', '/');
        final int lastIndex = str2.lastIndexOf(47);
        if (lastIndex > 0) {
            str2 = str2.substring(lastIndex + 1);
        }
        printWriter.println("public class " + str2 + " {");
        printWriter.println("    public static void main(String... args) throws Exception {");
        printWriter.println("        Class.forName(\"org.h2.Driver\");");
        while (true) {
            final String line = lineNumberReader.readLine();
            if (line == null) {
                break;
            }
            if (line.startsWith("/**/")) {
                printWriter.println("        " + line.substring(4));
            }
            else {
                if (!line.startsWith("/*SQL")) {
                    continue;
                }
                final int index = line.indexOf("*/");
                final String javaDecode = StringUtils.javaDecode(line.substring(index + "*/".length()));
                final String substring = line.substring("/*SQL".length(), index);
                if (substring.length() > 0) {
                    String string = javaDecode;
                    int int1 = 0;
                    long long1 = 0L;
                    final String trim = substring.trim();
                    if (trim.length() > 0) {
                        final StringTokenizer stringTokenizer = new StringTokenizer(trim, " :");
                        while (stringTokenizer.hasMoreElements()) {
                            final String nextToken = stringTokenizer.nextToken();
                            if ("l".equals(nextToken)) {
                                string = javaDecode.substring(0, Integer.parseInt(stringTokenizer.nextToken())) + ";";
                            }
                            else if ("#".equals(nextToken)) {
                                int1 = Integer.parseInt(stringTokenizer.nextToken());
                            }
                            else {
                                if (!"t".equals(nextToken)) {
                                    continue;
                                }
                                long1 = Long.parseLong(stringTokenizer.nextToken());
                            }
                        }
                    }
                    this.addToStats(string, int1, long1);
                }
                printWriter2.println(javaDecode);
            }
        }
        printWriter.println("    }");
        printWriter.println('}');
        lineNumberReader.close();
        printWriter.close();
        if (this.stats.size() > 0) {
            printWriter2.println("-----------------------------------------");
            printWriter2.println("-- SQL Statement Statistics");
            printWriter2.println("-- time: total time in milliseconds (accumulated)");
            printWriter2.println("-- count: how many times the statement ran");
            printWriter2.println("-- result: total update count or row count");
            printWriter2.println("-----------------------------------------");
            printWriter2.println("-- self accu    time   count  result sql");
            int n = 0;
            final ArrayList<Stat> list = new ArrayList<Stat>(this.stats.values());
            Collections.sort((List<Comparable>)list);
            if (this.timeTotal == 0L) {
                this.timeTotal = 1L;
            }
            for (final Stat stat : list) {
                n += (int)stat.time;
                final StringBuilder sb = new StringBuilder(100);
                sb.append("-- ").append(padNumberLeft(100L * stat.time / this.timeTotal, 3)).append("% ").append(padNumberLeft(100 * n / this.timeTotal, 3)).append('%').append(padNumberLeft(stat.time, 8)).append(padNumberLeft(stat.executeCount, 8)).append(padNumberLeft(stat.resultCount, 8)).append(' ').append(removeNewlines(stat.sql));
                printWriter2.println(sb.toString());
            }
        }
        printWriter2.close();
    }
    
    private static String removeNewlines(final String s) {
        return (s == null) ? s : s.replace('\r', ' ').replace('\n', ' ');
    }
    
    private static String padNumberLeft(final long i, final int n) {
        return StringUtils.pad(Long.toString(i), n, " ", false);
    }
    
    private void addToStats(final String key, final int n, final long n2) {
        Stat value = this.stats.get(key);
        if (value == null) {
            value = new Stat();
            value.sql = key;
            this.stats.put(key, value);
        }
        final Stat stat = value;
        ++stat.executeCount;
        final Stat stat2 = value;
        stat2.resultCount += n;
        final Stat stat3 = value;
        stat3.time += n2;
        this.timeTotal += n2;
    }
    
    static class Stat implements Comparable<Stat>
    {
        String sql;
        int executeCount;
        long time;
        long resultCount;
        
        @Override
        public int compareTo(final Stat stat) {
            if (stat == this) {
                return 0;
            }
            int n = Long.compare(stat.time, this.time);
            if (n == 0) {
                n = Integer.compare(stat.executeCount, this.executeCount);
                if (n == 0) {
                    n = this.sql.compareTo(stat.sql);
                }
            }
            return n;
        }
    }
}
