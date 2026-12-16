// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.sql.ResultSet;
import java.util.concurrent.ExecutorService;
import java.io.PipedWriter;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.io.Reader;
import java.sql.Connection;
import java.io.PipedReader;
import java.sql.Statement;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class CreateCluster extends Tool
{
    public static void main(final String... array) throws SQLException {
        new CreateCluster().runTool(array);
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
            if (s6.equals("-urlSource")) {
                s = array[++n];
            }
            else if (s6.equals("-urlTarget")) {
                s2 = array[++n];
            }
            else if (s6.equals("-user")) {
                s3 = array[++n];
            }
            else if (s6.equals("-password")) {
                s4 = array[++n];
            }
            else if (s6.equals("-serverList")) {
                s5 = array[++n];
            }
            else {
                if (s6.equals("-help") || s6.equals("-?")) {
                    this.showUsage();
                    return;
                }
                this.showUsageAndThrowUnsupportedOption(s6);
            }
        }
        if (s == null || s2 == null || s5 == null) {
            this.showUsage();
            throw new SQLException("Source URL, target URL, or server list not set");
        }
        process(s, s2, s3, s4, s5);
    }
    
    public void execute(final String s, final String s2, final String s3, final String s4, final String s5) throws SQLException {
        process(s, s2, s3, s4, s5);
    }
    
    private static void process(final String str, final String s, final String s2, final String s3, final String s4) throws SQLException {
        try (final JdbcConnection jdbcConnection = new JdbcConnection(str + ";CLUSTER=''", null, s2, s3, false);
             final Statement statement = jdbcConnection.createStatement()) {
            statement.execute("SET EXCLUSIVE 2");
            try {
                performTransfer(statement, s, s2, s3, s4);
            }
            finally {
                statement.execute("SET EXCLUSIVE FALSE");
            }
        }
    }
    
    private static void performTransfer(final Statement statement, final String str, final String s, final String s2, final String s3) throws SQLException {
        try (final JdbcConnection jdbcConnection = new JdbcConnection(str + ";CLUSTER=''", null, s, s2, false);
             final Statement statement2 = jdbcConnection.createStatement()) {
            statement2.execute("DROP ALL OBJECTS DELETE FILES");
        }
        try (final PipedReader pipedReader = new PipedReader()) {
            final Future<?> startWriter = startWriter(pipedReader, statement);
            try (final JdbcConnection jdbcConnection2 = new JdbcConnection(str, null, s, s2, false);
                 final Statement statement3 = jdbcConnection2.createStatement()) {
                RunScript.execute(jdbcConnection2, pipedReader);
                try {
                    startWriter.get();
                }
                catch (final ExecutionException ex) {
                    throw new SQLException(ex.getCause());
                }
                catch (final InterruptedException cause) {
                    throw new SQLException(cause);
                }
                statement.executeUpdate("SET CLUSTER '" + s3 + "'");
                statement3.executeUpdate("SET CLUSTER '" + s3 + "'");
            }
        }
        catch (final IOException cause2) {
            throw new SQLException(cause2);
        }
    }
    
    private static Future<?> startWriter(final PipedReader pipedReader, final Statement statement) throws IOException {
        final ExecutorService fixedThreadPool = Executors.newFixedThreadPool(1);
        final Future<?> submit = fixedThreadPool.submit(() -> {
            final Object o = new PipedWriter(snk);
            try {
                try {
                    statement2.executeQuery("SCRIPT");
                    try {
                        final ResultSet set;
                        while (set.next()) {
                            pipedWriter.write(set.getString(1) + "\n");
                        }
                    }
                    catch (final Throwable t) {
                        throw t;
                    }
                    finally {
                        final ResultSet set;
                        if (set != null) {
                            final Throwable t2;
                            if (t2 != null) {
                                try {
                                    set.close();
                                }
                                catch (final Throwable exception) {
                                    t2.addSuppressed(exception);
                                }
                            }
                            else {
                                set.close();
                            }
                        }
                    }
                }
                catch (final Throwable t3) {
                    throw t3;
                }
                finally {
                    if (pipedWriter != null) {
                        final Throwable t4;
                        if (t4 != null) {
                            try {
                                pipedWriter.close();
                            }
                            catch (final Throwable exception2) {
                                t4.addSuppressed(exception2);
                            }
                        }
                        else {
                            pipedWriter.close();
                        }
                    }
                }
            }
            catch (final SQLException | IOException cause) {
                throw new IllegalStateException("Producing script from the source DB is failing.", (Throwable)cause);
            }
            return;
        });
        fixedThreadPool.shutdown();
        return submit;
    }
}
