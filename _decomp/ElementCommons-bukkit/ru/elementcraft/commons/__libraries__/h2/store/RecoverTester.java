// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import ru.elementcraft.commons.__libraries__.h2.tools.Recover;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.engine.ConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.store.fs.rec.FilePathRec;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.store.fs.Recorder;

public class RecoverTester implements Recorder
{
    private static final RecoverTester instance;
    private String testDatabase;
    private int writeCount;
    private int testEvery;
    private final long maxFileSize;
    private int verifyCount;
    private final HashSet<String> knownErrors;
    private volatile boolean testing;
    
    public RecoverTester() {
        this.testDatabase = "memFS:reopen";
        this.writeCount = Utils.getProperty("h2.recoverTestOffset", 0);
        this.testEvery = Utils.getProperty("h2.recoverTest", 64);
        this.maxFileSize = Utils.getProperty("h2.recoverTestMaxFileSize", Integer.MAX_VALUE) * 1024L * 1024L;
        this.knownErrors = new HashSet<String>();
    }
    
    public static synchronized void init(final String s) {
        if (StringUtils.isNumber(s)) {
            RecoverTester.instance.setTestEvery(Integer.parseInt(s));
        }
        FilePathRec.setRecorder(RecoverTester.instance);
    }
    
    @Override
    public void log(final int n, final String str, final byte[] array, final long n2) {
        if (n != 8 && n != 7) {
            return;
        }
        if (!str.endsWith(".mv.db")) {
            return;
        }
        ++this.writeCount;
        if (this.writeCount % this.testEvery != 0) {
            return;
        }
        if (FileUtils.size(str) > this.maxFileSize) {
            return;
        }
        if (this.testing) {
            return;
        }
        this.testing = true;
        PrintWriter printWriter = null;
        try {
            printWriter = new PrintWriter(new OutputStreamWriter(FileUtils.newOutputStream(str + ".log", true)));
            this.testDatabase(str, printWriter);
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
        finally {
            IOUtils.closeSilently(printWriter);
            this.testing = false;
        }
    }
    
    private synchronized void testDatabase(final String s, final PrintWriter printWriter) {
        printWriter.println("+ write #" + this.writeCount + " verify #" + this.verifyCount);
        try {
            IOUtils.copyFiles(s, this.testDatabase + ".mv.db");
            ++this.verifyCount;
            final Database database = new Database(new ConnectionInfo("jdbc:h2:" + this.testDatabase + ";FILE_LOCK=NO;TRACE_LEVEL_FILE=0", null, "", ""), null);
            final SessionLocal systemSession = database.getSystemSession();
            systemSession.prepare("script to '" + this.testDatabase + ".sql'").query(0L);
            systemSession.prepare("shutdown immediately").update();
            database.removeSession(null);
            return;
        }
        catch (final DbException ex) {
            final int errorCode = DbException.toSQLException(ex).getErrorCode();
            if (errorCode == 28000) {
                return;
            }
            if (errorCode == 90049) {
                return;
            }
            ex.printStackTrace(System.out);
        }
        catch (final Exception ex2) {
            int errorCode2 = 0;
            if (ex2 instanceof SQLException) {
                errorCode2 = ((SQLException)ex2).getErrorCode();
            }
            if (errorCode2 == 28000) {
                return;
            }
            if (errorCode2 == 90049) {
                return;
            }
            ex2.printStackTrace(System.out);
        }
        printWriter.println("begin ------------------------------ " + this.writeCount);
        try {
            Recover.execute(s.substring(0, s.lastIndexOf(47)), null);
        }
        catch (final SQLException ex3) {}
        this.testDatabase += "X";
        try {
            IOUtils.copyFiles(s, this.testDatabase + ".mv.db");
            new Database(new ConnectionInfo("jdbc:h2:" + this.testDatabase + ";FILE_LOCK=NO", null, null, null), null).removeSession(null);
        }
        catch (final Exception sqlException) {
            int errorCode3 = 0;
            if (sqlException instanceof DbException) {
                sqlException = ((DbException)sqlException).getSQLException();
                errorCode3 = sqlException.getErrorCode();
            }
            if (errorCode3 == 28000) {
                return;
            }
            if (errorCode3 == 90049) {
                return;
            }
            final StringBuilder sb = new StringBuilder();
            final StackTraceElement[] stackTrace = sqlException.getStackTrace();
            for (int n = 0; n < 10 && n < stackTrace.length; ++n) {
                sb.append(stackTrace[n].toString()).append('\n');
            }
            final String string = sb.toString();
            if (!this.knownErrors.contains(string)) {
                printWriter.println(this.writeCount + " code: " + errorCode3 + " " + sqlException.toString());
                sqlException.printStackTrace(System.out);
                this.knownErrors.add(string);
            }
            else {
                printWriter.println(this.writeCount + " code: " + errorCode3);
            }
        }
    }
    
    public void setTestEvery(final int testEvery) {
        this.testEvery = testEvery;
    }
    
    static {
        instance = new RecoverTester();
    }
}
