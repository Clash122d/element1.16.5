// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.message;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import java.util.ArrayList;
import java.text.MessageFormat;

public final class Trace
{
    public static final int COMMAND = 0;
    public static final int CONSTRAINT = 1;
    public static final int DATABASE = 2;
    public static final int FUNCTION = 3;
    public static final int FILE_LOCK = 4;
    public static final int INDEX = 5;
    public static final int JDBC = 6;
    public static final int LOCK = 7;
    public static final int SCHEMA = 8;
    public static final int SEQUENCE = 9;
    public static final int SETTING = 10;
    public static final int TABLE = 11;
    public static final int TRIGGER = 12;
    public static final int USER = 13;
    public static final int JDBCX = 14;
    static final String[] MODULE_NAMES;
    private final TraceWriter traceWriter;
    private final String module;
    private final String lineSeparator;
    private int traceLevel;
    
    Trace(final TraceWriter traceWriter, final int n) {
        this(traceWriter, Trace.MODULE_NAMES[n]);
    }
    
    Trace(final TraceWriter traceWriter, final String module) {
        this.traceLevel = -1;
        this.traceWriter = traceWriter;
        this.module = module;
        this.lineSeparator = System.lineSeparator();
    }
    
    public void setLevel(final int traceLevel) {
        this.traceLevel = traceLevel;
    }
    
    private boolean isEnabled(final int n) {
        if (this.traceLevel == -1) {
            return this.traceWriter.isEnabled(n);
        }
        return n <= this.traceLevel;
    }
    
    public boolean isInfoEnabled() {
        return this.isEnabled(2);
    }
    
    public boolean isDebugEnabled() {
        return this.isEnabled(3);
    }
    
    public void error(final Throwable t, final String s) {
        if (this.isEnabled(1)) {
            this.traceWriter.write(1, this.module, s, t);
        }
    }
    
    public void error(final Throwable t, String format, final Object... arguments) {
        if (this.isEnabled(1)) {
            format = MessageFormat.format(format, arguments);
            this.traceWriter.write(1, this.module, format, t);
        }
    }
    
    public void info(final String s) {
        if (this.isEnabled(2)) {
            this.traceWriter.write(2, this.module, s, null);
        }
    }
    
    public void info(String format, final Object... arguments) {
        if (this.isEnabled(2)) {
            format = MessageFormat.format(format, arguments);
            this.traceWriter.write(2, this.module, format, null);
        }
    }
    
    void info(final Throwable t, final String s) {
        if (this.isEnabled(2)) {
            this.traceWriter.write(2, this.module, s, t);
        }
    }
    
    public static String formatParams(final ArrayList<? extends ParameterInterface> list) {
        if (list.isEmpty()) {
            return "";
        }
        final StringBuilder sb = new StringBuilder();
        int n = 0;
        for (final ParameterInterface parameterInterface : list) {
            if (parameterInterface.isValueSet()) {
                sb.append((n == 0) ? " {" : ", ").append(++n).append(": ").append(parameterInterface.getParamValue().getTraceSQL());
            }
        }
        if (n != 0) {
            sb.append('}');
        }
        return sb.toString();
    }
    
    public void infoSQL(String string, final String s, final long lng, final long lng2) {
        if (!this.isEnabled(2)) {
            return;
        }
        final StringBuilder sb = new StringBuilder(string.length() + s.length() + 20);
        sb.append(this.lineSeparator).append("/*SQL");
        boolean b = false;
        if (s.length() > 0) {
            b = true;
            sb.append(" l:").append(string.length());
        }
        if (lng > 0L) {
            b = true;
            sb.append(" #:").append(lng);
        }
        if (lng2 > 0L) {
            b = true;
            sb.append(" t:").append(lng2);
        }
        if (!b) {
            sb.append(' ');
        }
        sb.append("*/");
        StringUtils.javaEncode(string, sb, false);
        StringUtils.javaEncode(s, sb, false);
        sb.append(';');
        string = sb.toString();
        this.traceWriter.write(2, this.module, string, null);
    }
    
    public void debug(String format, final Object... arguments) {
        if (this.isEnabled(3)) {
            format = MessageFormat.format(format, arguments);
            this.traceWriter.write(3, this.module, format, null);
        }
    }
    
    public void debug(final String s) {
        if (this.isEnabled(3)) {
            this.traceWriter.write(3, this.module, s, null);
        }
    }
    
    public void debug(final Throwable t, final String s) {
        if (this.isEnabled(3)) {
            this.traceWriter.write(3, this.module, s, t);
        }
    }
    
    public void infoCode(final String str) {
        if (this.isEnabled(2)) {
            this.traceWriter.write(2, this.module, this.lineSeparator + "/**/" + str, null);
        }
    }
    
    void debugCode(final String str) {
        if (this.isEnabled(3)) {
            this.traceWriter.write(3, this.module, this.lineSeparator + "/**/" + str, null);
        }
    }
    
    static {
        MODULE_NAMES = new String[] { "command", "constraint", "database", "function", "fileLock", "index", "jdbc", "lock", "schema", "sequence", "setting", "table", "trigger", "user", "JDBCX" };
    }
}
