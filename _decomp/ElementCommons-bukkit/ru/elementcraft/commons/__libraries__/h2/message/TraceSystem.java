// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.message;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.api.ErrorCode;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class TraceSystem implements TraceWriter
{
    public static final int PARENT = -1;
    public static final int OFF = 0;
    public static final int ERROR = 1;
    public static final int INFO = 2;
    public static final int DEBUG = 3;
    public static final int ADAPTER = 4;
    public static final int DEFAULT_TRACE_LEVEL_SYSTEM_OUT = 0;
    public static final int DEFAULT_TRACE_LEVEL_FILE = 1;
    private static final int DEFAULT_MAX_FILE_SIZE = 67108864;
    private static final int CHECK_SIZE_EACH_WRITES = 4096;
    private int levelSystemOut;
    private int levelFile;
    private int levelMax;
    private int maxFileSize;
    private String fileName;
    private final AtomicReferenceArray<Trace> traces;
    private SimpleDateFormat dateFormat;
    private Writer fileWriter;
    private PrintWriter printWriter;
    private int checkSize;
    private boolean closed;
    private boolean writingErrorLogged;
    private TraceWriter writer;
    private PrintStream sysOut;
    
    public TraceSystem(final String fileName) {
        this.levelSystemOut = 0;
        this.levelFile = 1;
        this.maxFileSize = 67108864;
        this.traces = new AtomicReferenceArray<Trace>(Trace.MODULE_NAMES.length);
        this.checkSize = -1;
        this.writer = this;
        this.sysOut = System.out;
        this.fileName = fileName;
        this.updateLevel();
    }
    
    private void updateLevel() {
        this.levelMax = Math.max(this.levelSystemOut, this.levelFile);
    }
    
    public void setSysOut(final PrintStream sysOut) {
        this.sysOut = sysOut;
    }
    
    public Trace getTrace(final int i) {
        Trace newValue = this.traces.get(i);
        if (newValue == null) {
            newValue = new Trace(this.writer, i);
            if (!this.traces.compareAndSet(i, null, newValue)) {
                newValue = this.traces.get(i);
            }
        }
        return newValue;
    }
    
    public Trace getTrace(final String s) {
        return new Trace(this.writer, s);
    }
    
    @Override
    public boolean isEnabled(final int n) {
        if (this.levelMax == 4) {
            return this.writer.isEnabled(n);
        }
        return n <= this.levelMax;
    }
    
    public void setFileName(final String fileName) {
        this.fileName = fileName;
    }
    
    public void setMaxFileSize(final int maxFileSize) {
        this.maxFileSize = maxFileSize;
    }
    
    public void setLevelSystemOut(final int levelSystemOut) {
        this.levelSystemOut = levelSystemOut;
        this.updateLevel();
    }
    
    public void setLevelFile(final int levelFile) {
        if (levelFile == 4) {
            final String className = "ru.elementcraft.commons.__libraries__.h2.message.TraceWriterAdapter";
            try {
                this.writer = (TraceWriter)Class.forName(className).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            }
            catch (final Throwable t) {
                this.write(1, 2, className, DbException.get(90086, t, className));
                return;
            }
            String name = this.fileName;
            if (name != null) {
                if (name.endsWith(".trace.db")) {
                    name = name.substring(0, name.length() - ".trace.db".length());
                }
                final int max = Math.max(name.lastIndexOf(47), name.lastIndexOf(92));
                if (max >= 0) {
                    name = name.substring(max + 1);
                }
                this.writer.setName(name);
            }
        }
        this.levelFile = levelFile;
        this.updateLevel();
    }
    
    public int getLevelFile() {
        return this.levelFile;
    }
    
    private synchronized String format(final String str, final String str2) {
        if (this.dateFormat == null) {
            this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ");
        }
        return this.dateFormat.format(System.currentTimeMillis()) + str + ": " + str2;
    }
    
    @Override
    public void write(final int n, final int n2, final String s, final Throwable t) {
        this.write(n, Trace.MODULE_NAMES[n2], s, t);
    }
    
    @Override
    public void write(final int n, final String s, final String s2, final Throwable t) {
        if (n <= this.levelSystemOut || n > this.levelMax) {
            this.sysOut.println(this.format(s, s2));
            if (t != null && this.levelSystemOut == 3) {
                t.printStackTrace(this.sysOut);
            }
        }
        if (this.fileName != null && n <= this.levelFile) {
            this.writeFile(this.format(s, s2), t);
        }
    }
    
    private synchronized void writeFile(final String x, final Throwable x2) {
        try {
            this.checkSize = (this.checkSize + 1) % 4096;
            if (this.checkSize == 0) {
                this.closeWriter();
                if (this.maxFileSize > 0 && FileUtils.size(this.fileName) > this.maxFileSize) {
                    final String string = this.fileName + ".old";
                    FileUtils.delete(string);
                    FileUtils.move(this.fileName, string);
                }
            }
            if (!this.openWriter()) {
                return;
            }
            this.printWriter.println(x);
            if (x2 != null) {
                if (this.levelFile == 1 && x2 instanceof JdbcException) {
                    if (ErrorCode.isCommon(((JdbcException)x2).getErrorCode())) {
                        this.printWriter.println(x2);
                    }
                    else {
                        x2.printStackTrace(this.printWriter);
                    }
                }
                else {
                    x2.printStackTrace(this.printWriter);
                }
            }
            this.printWriter.flush();
            if (this.closed) {
                this.closeWriter();
            }
        }
        catch (final Exception ex) {
            this.logWritingError(ex);
        }
    }
    
    private void logWritingError(final Exception ex) {
        if (this.writingErrorLogged) {
            return;
        }
        this.writingErrorLogged = true;
        final DbException value = DbException.get(90034, ex, this.fileName, ex.toString());
        this.fileName = null;
        this.sysOut.println(value);
        value.printStackTrace();
    }
    
    private boolean openWriter() {
        if (this.printWriter == null) {
            try {
                FileUtils.createDirectories(FileUtils.getParent(this.fileName));
                if (FileUtils.exists(this.fileName) && !FileUtils.canWrite(this.fileName)) {
                    return false;
                }
                this.fileWriter = IOUtils.getBufferedWriter(FileUtils.newOutputStream(this.fileName, true));
                this.printWriter = new PrintWriter(this.fileWriter, true);
            }
            catch (final Exception ex) {
                this.logWritingError(ex);
                return false;
            }
        }
        return true;
    }
    
    private synchronized void closeWriter() {
        if (this.printWriter != null) {
            this.printWriter.flush();
            this.printWriter.close();
            this.printWriter = null;
        }
        if (this.fileWriter != null) {
            try {
                this.fileWriter.close();
            }
            catch (final IOException ex) {}
            this.fileWriter = null;
        }
    }
    
    public void close() {
        this.closeWriter();
        this.closed = true;
    }
    
    @Override
    public void setName(final String s) {
    }
}
