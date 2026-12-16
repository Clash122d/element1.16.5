// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client;

import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import java.util.function.Function;

public interface Context
{
    long getThreadId();
    
    void setThreadId(final long p0);
    
    Long getAutoIncrement();
    
    void setAutoIncrement(final long p0);
    
    byte[] getSeed();
    
    boolean hasServerCapability(final long p0);
    
    boolean hasClientCapability(final long p0);
    
    boolean permitPipeline();
    
    int getServerStatus();
    
    void setServerStatus(final int p0);
    
    String getDatabase();
    
    void setDatabase(final String p0);
    
    ServerVersion getVersion();
    
    boolean isEofDeprecated();
    
    boolean canSkipMeta();
    
    Function<ReadableByteBuf, ColumnDecoder> getColumnDecoderFunction();
    
    int getWarning();
    
    void setWarning(final int p0);
    
    ExceptionFactory getExceptionFactory();
    
    Configuration getConf();
    
    Integer getTransactionIsolationLevel();
    
    void setTransactionIsolationLevel(final int p0);
    
    PrepareCache getPrepareCache();
    
    void resetPrepareCache();
    
    int getStateFlag();
    
    void resetStateFlag();
    
    void addStateFlag(final int p0);
    
    void setTreadsConnected(final long p0);
    
    String getCharset();
    
    void setCharset(final String p0);
}
