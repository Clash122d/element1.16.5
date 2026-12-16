// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jmx;

import java.util.HashMap;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.Constants;
import javax.management.MBeanServer;
import java.lang.management.ManagementFactory;
import ru.elementcraft.commons.__libraries__.h2.engine.ConnectionInfo;
import javax.management.JMException;
import java.util.Hashtable;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import javax.management.ObjectName;
import java.util.Map;

public class DatabaseInfo implements DatabaseInfoMBean
{
    private static final Map<String, ObjectName> MBEANS;
    private final Database database;
    
    private DatabaseInfo(final Database database) {
        if (database == null) {
            throw new IllegalArgumentException("Argument 'database' must not be null");
        }
        this.database = database;
    }
    
    private static ObjectName getObjectName(String replace, String replace2) throws JMException {
        replace = replace.replace(':', '_');
        replace2 = replace2.replace(':', '_');
        final Hashtable table = new Hashtable();
        table.put("name", replace);
        table.put("path", replace2);
        return new ObjectName("ru.elementcraft.commons.__libraries__.h2", table);
    }
    
    public static void registerMBean(final ConnectionInfo connectionInfo, final Database database) throws JMException {
        final String name = connectionInfo.getName();
        if (!DatabaseInfo.MBEANS.containsKey(name)) {
            final MBeanServer platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
            final ObjectName objectName = getObjectName(database.getShortName(), name);
            DatabaseInfo.MBEANS.put(name, objectName);
            platformMBeanServer.registerMBean(new DocumentedMBean((T)new DatabaseInfo(database), (Class<T>)DatabaseInfoMBean.class), objectName);
        }
    }
    
    public static void unregisterMBean(final String s) throws Exception {
        final ObjectName objectName = DatabaseInfo.MBEANS.remove(s);
        if (objectName != null) {
            ManagementFactory.getPlatformMBeanServer().unregisterMBean(objectName);
        }
    }
    
    @Override
    public boolean isExclusive() {
        return this.database.getExclusiveSession() != null;
    }
    
    @Override
    public boolean isReadOnly() {
        return this.database.isReadOnly();
    }
    
    @Override
    public String getMode() {
        return this.database.getMode().getName();
    }
    
    @Override
    public int getTraceLevel() {
        return this.database.getTraceSystem().getLevelFile();
    }
    
    @Override
    public void setTraceLevel(final int levelFile) {
        this.database.getTraceSystem().setLevelFile(levelFile);
    }
    
    @Override
    public long getFileWriteCount() {
        if (this.database.isPersistent()) {
            return this.database.getStore().getMvStore().getFileStore().getWriteCount();
        }
        return 0L;
    }
    
    @Override
    public long getFileReadCount() {
        if (this.database.isPersistent()) {
            return this.database.getStore().getMvStore().getFileStore().getReadCount();
        }
        return 0L;
    }
    
    @Override
    public long getFileSize() {
        long size = 0L;
        if (this.database.isPersistent()) {
            size = this.database.getStore().getMvStore().getFileStore().size();
        }
        return size / 1024L;
    }
    
    @Override
    public int getCacheSizeMax() {
        if (this.database.isPersistent()) {
            return this.database.getStore().getMvStore().getCacheSize() * 1024;
        }
        return 0;
    }
    
    @Override
    public void setCacheSizeMax(final int cacheSize) {
        if (this.database.isPersistent()) {
            this.database.setCacheSize(cacheSize);
        }
    }
    
    @Override
    public int getCacheSize() {
        if (this.database.isPersistent()) {
            return this.database.getStore().getMvStore().getCacheSizeUsed() * 1024;
        }
        return 0;
    }
    
    @Override
    public String getVersion() {
        return Constants.FULL_VERSION;
    }
    
    @Override
    public String listSettings() {
        final StringBuilder sb = new StringBuilder();
        for (final Map.Entry<String, String> entry : this.database.getSettings().getSortedSettings()) {
            sb.append(entry.getKey()).append(" = ").append(entry.getValue()).append('\n');
        }
        return sb.toString();
    }
    
    @Override
    public String listSessions() {
        final StringBuilder sb = new StringBuilder();
        for (final SessionLocal sessionLocal : this.database.getSessions(false)) {
            sb.append("session id: ").append(sessionLocal.getId());
            sb.append(" user: ").append(sessionLocal.getUser().getName()).append('\n');
            final NetworkConnectionInfo networkConnectionInfo = sessionLocal.getNetworkConnectionInfo();
            if (networkConnectionInfo != null) {
                sb.append("server: ").append(networkConnectionInfo.getServer()).append('\n').append("clientAddr: ").append(networkConnectionInfo.getClient()).append('\n');
                final String clientInfo = networkConnectionInfo.getClientInfo();
                if (clientInfo != null) {
                    sb.append("clientInfo: ").append(clientInfo).append('\n');
                }
            }
            sb.append("connected: ").append(sessionLocal.getSessionStart().getString()).append('\n');
            final Command currentCommand = sessionLocal.getCurrentCommand();
            if (currentCommand != null) {
                sb.append("statement: ").append(currentCommand).append('\n').append("started: ").append(sessionLocal.getCommandStartOrEnd().getString()).append('\n');
            }
            for (final Table table : sessionLocal.getLocks()) {
                if (table.isLockedExclusivelyBy(sessionLocal)) {
                    sb.append("write lock on ");
                }
                else {
                    sb.append("read lock on ");
                }
                sb.append(table.getSchema().getName()).append('.').append(table.getName()).append('\n');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
    
    static {
        MBEANS = new HashMap<String, ObjectName>();
    }
}
