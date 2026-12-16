// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.jdbc.meta.DatabaseMeta;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.command.CommandInterface;
import java.util.ArrayList;

public abstract class Session implements CastDataProvider, AutoCloseable
{
    private ArrayList<String> sessionState;
    boolean sessionStateChanged;
    private boolean sessionStateUpdating;
    volatile StaticSettings staticSettings;
    
    Session() {
    }
    
    public abstract ArrayList<String> getClusterServers();
    
    public abstract CommandInterface prepareCommand(final String p0, final int p1);
    
    @Override
    public abstract void close();
    
    public abstract Trace getTrace();
    
    public abstract boolean isClosed();
    
    public abstract DataHandler getDataHandler();
    
    public abstract boolean hasPendingTransaction();
    
    public abstract void cancel();
    
    public abstract boolean getAutoCommit();
    
    public abstract void setAutoCommit(final boolean p0);
    
    public abstract ValueLob addTemporaryLob(final ValueLob p0);
    
    public abstract boolean isRemote();
    
    public abstract void setCurrentSchemaName(final String p0);
    
    public abstract String getCurrentSchemaName();
    
    public abstract void setNetworkConnectionInfo(final NetworkConnectionInfo p0);
    
    public abstract IsolationLevel getIsolationLevel();
    
    public abstract void setIsolationLevel(final IsolationLevel p0);
    
    public abstract StaticSettings getStaticSettings();
    
    public abstract DynamicSettings getDynamicSettings();
    
    public abstract DatabaseMeta getDatabaseMeta();
    
    public abstract boolean isOldInformationSchema();
    
    void recreateSessionState() {
        if (this.sessionState != null && !this.sessionState.isEmpty()) {
            this.sessionStateUpdating = true;
            try {
                final Iterator<String> iterator = this.sessionState.iterator();
                while (iterator.hasNext()) {
                    this.prepareCommand(iterator.next(), Integer.MAX_VALUE).executeUpdate(null);
                }
            }
            finally {
                this.sessionStateUpdating = false;
                this.sessionStateChanged = false;
            }
        }
    }
    
    public void readSessionState() {
        if (!this.sessionStateChanged || this.sessionStateUpdating) {
            return;
        }
        this.sessionStateChanged = false;
        this.sessionState = Utils.newSmallArrayList();
        final ResultInterface executeQuery = this.prepareCommand(this.isOldInformationSchema() ? "SELECT SQL FROM INFORMATION_SCHEMA.SESSION_STATE" : "SELECT STATE_COMMAND FROM INFORMATION_SCHEMA.SESSION_STATE", Integer.MAX_VALUE).executeQuery(0L, false);
        while (executeQuery.next()) {
            this.sessionState.add(executeQuery.currentRow()[0].getString());
        }
    }
    
    public Session setThreadLocalSession() {
        return null;
    }
    
    public void resetThreadLocalSession(final Session session) {
    }
    
    public static final class StaticSettings
    {
        public final boolean databaseToUpper;
        public final boolean databaseToLower;
        public final boolean caseInsensitiveIdentifiers;
        
        public StaticSettings(final boolean databaseToUpper, final boolean databaseToLower, final boolean caseInsensitiveIdentifiers) {
            this.databaseToUpper = databaseToUpper;
            this.databaseToLower = databaseToLower;
            this.caseInsensitiveIdentifiers = caseInsensitiveIdentifiers;
        }
    }
    
    public static final class DynamicSettings
    {
        public final Mode mode;
        public final TimeZoneProvider timeZone;
        
        public DynamicSettings(final Mode mode, final TimeZoneProvider timeZone) {
            this.mode = mode;
            this.timeZone = timeZone;
        }
    }
}
