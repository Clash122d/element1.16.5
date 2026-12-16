// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client;

import net.skinsrestorer.shadow.mariadb.HostAddress;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import java.util.concurrent.Executor;
import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.Statement;
import java.sql.SQLException;
import java.util.List;
import net.skinsrestorer.shadow.mariadb.message.ClientMessage;

public interface Client extends AutoCloseable
{
    List<Completion> execute(final ClientMessage p0, final boolean p1) throws SQLException;
    
    List<Completion> execute(final ClientMessage p0, final Statement p1, final boolean p2) throws SQLException;
    
    List<Completion> execute(final ClientMessage p0, final Statement p1, final int p2, final long p3, final int p4, final int p5, final boolean p6, final boolean p7) throws SQLException;
    
    List<Completion> executePipeline(final ClientMessage[] p0, final Statement p1, final int p2, final long p3, final int p4, final int p5, final boolean p6, final boolean p7) throws SQLException;
    
    void readStreamingResults(final List<Completion> p0, final int p1, final long p2, final int p3, final int p4, final boolean p5) throws SQLException;
    
    void closePrepare(final Prepare p0) throws SQLException;
    
    void abort(final Executor p0) throws SQLException;
    
    void close() throws SQLException;
    
    void setReadOnly(final boolean p0) throws SQLException;
    
    int getSocketTimeout();
    
    void setSocketTimeout(final int p0) throws SQLException;
    
    boolean isClosed();
    
    void reset();
    
    boolean isPrimary();
    
    Context getContext();
    
    ExceptionFactory getExceptionFactory();
    
    HostAddress getHostAddress();
    
    String getSocketIp();
}
