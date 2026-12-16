// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client;

import java.util.Calendar;
import java.util.TimeZone;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import java.util.function.Function;

public interface Context
{
    long getThreadId();
    
    void setThreadId(final long p0);
    
    Long getAutoIncrement();
    
    void setAutoIncrement(final long p0);
    
    void setRedirectUrl(final String p0);
    
    String getRedirectUrl();
    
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
    
    boolean canUseTransactionIsolation();
    
    Integer getTransactionIsolationLevel();
    
    void setTransactionIsolationLevel(final Integer p0);
    
    Prepare getPrepareCacheCmd(final String p0, final BasePreparedStatement p1);
    
    Prepare putPrepareCacheCmd(final String p0, final Prepare p1, final BasePreparedStatement p2);
    
    void resetPrepareCache();
    
    int getStateFlag();
    
    void resetStateFlag();
    
    void addStateFlag(final int p0);
    
    void setTreadsConnected(final long p0);
    
    String getCharset();
    
    void setCharset(final String p0);
    
    TimeZone getConnectionTimeZone();
    
    void setConnectionTimeZone(final TimeZone p0);
    
    Calendar getDefaultCalendar();
}
