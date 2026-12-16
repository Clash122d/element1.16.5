// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server;

import ru.elementcraft.commons.__libraries__.h2.result.ResultWithGeneratedKeys;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.jdbc.meta.DatabaseMetaServer;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.result.ResultColumn;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterRemote;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcException;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import ru.elementcraft.commons.__libraries__.h2.engine.Engine;
import ru.elementcraft.commons.__libraries__.h2.util.NetworkConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.util.NetUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.ConnectionInfo;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.net.Socket;
import ru.elementcraft.commons.__libraries__.h2.util.SmallLRUCache;
import ru.elementcraft.commons.__libraries__.h2.util.SmallMap;
import ru.elementcraft.commons.__libraries__.h2.command.Command;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.Transfer;

public class TcpServerThread implements Runnable
{
    protected final Transfer transfer;
    private final TcpServer server;
    private SessionLocal session;
    private boolean stop;
    private Thread thread;
    private Command commit;
    private final SmallMap cache;
    private final SmallLRUCache<Long, CachedInputStream> lobs;
    private final int threadId;
    private int clientVersion;
    private String sessionId;
    private long lastRemoteSettingsId;
    
    TcpServerThread(final Socket socket, final TcpServer server, final int threadId) {
        this.cache = new SmallMap(SysProperties.SERVER_CACHED_OBJECTS);
        this.lobs = SmallLRUCache.newInstance(Math.max(SysProperties.SERVER_CACHED_OBJECTS, SysProperties.SERVER_RESULT_SET_FETCH_SIZE * 5));
        this.server = server;
        this.threadId = threadId;
        this.transfer = new Transfer(null, socket);
    }
    
    private void trace(final String str) {
        this.server.trace(this + " " + str);
    }
    
    @Override
    public void run() {
        try {
            this.transfer.init();
            this.trace("Connect");
            try {
                final Socket socket = this.transfer.getSocket();
                if (socket == null) {
                    return;
                }
                if (!this.server.allow(this.transfer.getSocket())) {
                    throw DbException.get(90117);
                }
                final int int1 = this.transfer.readInt();
                if (int1 < 6) {
                    throw DbException.get(90047, Integer.toString(int1), "17");
                }
                final int int2 = this.transfer.readInt();
                if (int2 < 17) {
                    throw DbException.get(90047, Integer.toString(int2), "17");
                }
                if (int1 > 20) {
                    throw DbException.get(90047, Integer.toString(int1), "20");
                }
                if (int2 >= 20) {
                    this.clientVersion = 20;
                }
                else {
                    this.clientVersion = int2;
                }
                this.transfer.setVersion(this.clientVersion);
                String anObject = this.transfer.readString();
                final String string = this.transfer.readString();
                if (anObject == null && string == null) {
                    final String string2 = this.transfer.readString();
                    final int int3 = this.transfer.readInt();
                    this.stop = true;
                    if (int3 == 13) {
                        this.server.cancelStatement(string2, this.transfer.readInt());
                    }
                    else if (int3 == 14) {
                        anObject = this.server.checkKeyAndGetDatabaseName(string2);
                        if (!string2.equals(anObject)) {
                            this.transfer.writeInt(1);
                        }
                        else {
                            this.transfer.writeInt(0);
                        }
                    }
                }
                String baseDir = this.server.getBaseDir();
                if (baseDir == null) {
                    baseDir = SysProperties.getBaseDir();
                }
                final ConnectionInfo connectionInfo = new ConnectionInfo(this.server.checkKeyAndGetDatabaseName(anObject));
                connectionInfo.setOriginalURL(string);
                connectionInfo.setUserName(this.transfer.readString());
                connectionInfo.setUserPasswordHash(this.transfer.readBytes());
                connectionInfo.setFilePasswordHash(this.transfer.readBytes());
                for (int int4 = this.transfer.readInt(), i = 0; i < int4; ++i) {
                    connectionInfo.setProperty(this.transfer.readString(), this.transfer.readString());
                }
                if (baseDir != null) {
                    connectionInfo.setBaseDir(baseDir);
                }
                if (this.server.getIfExists()) {
                    connectionInfo.setProperty("FORBID_CREATION", "TRUE");
                }
                this.transfer.writeInt(1);
                this.transfer.writeInt(this.clientVersion);
                this.transfer.flush();
                if (connectionInfo.getFilePasswordHash() != null) {
                    connectionInfo.setFileEncryptionKey(this.transfer.readBytes());
                }
                connectionInfo.setNetworkConnectionInfo(new NetworkConnectionInfo(NetUtils.ipToShortForm(new StringBuilder(this.server.getSSL() ? "ssl://" : "tcp://"), socket.getLocalAddress().getAddress(), true).append(':').append(socket.getLocalPort()).toString(), socket.getInetAddress().getAddress(), socket.getPort(), new StringBuilder().append('P').append(this.clientVersion).toString()));
                if (this.clientVersion < 20) {
                    connectionInfo.setProperty("OLD_INFORMATION_SCHEMA", "TRUE");
                    connectionInfo.setProperty("NON_KEYWORDS", "VALUE");
                }
                this.session = Engine.createSession(connectionInfo);
                this.transfer.setSession(this.session);
                this.server.addConnection(this.threadId, string, connectionInfo.getUserName());
                this.trace("Connected");
                this.lastRemoteSettingsId = this.session.getDatabase().getRemoteSettingsId();
            }
            catch (final OutOfMemoryError outOfMemoryError) {
                this.server.traceError(outOfMemoryError);
                this.sendError(outOfMemoryError, true);
                this.stop = true;
            }
            catch (final Throwable t) {
                this.sendError(t, true);
                this.stop = true;
            }
            while (!this.stop) {
                try {
                    this.process();
                }
                catch (final Throwable t2) {
                    this.sendError(t2, true);
                }
            }
            this.trace("Disconnect");
        }
        catch (final Throwable t3) {
            this.server.traceError(t3);
        }
        finally {
            this.close();
        }
    }
    
    private void closeSession() {
        if (this.session != null) {
            RuntimeException ex = null;
            try {
                this.session.close();
                this.server.removeConnection(this.threadId);
            }
            catch (final RuntimeException ex2) {
                ex = ex2;
                this.server.traceError(ex2);
            }
            catch (final Exception ex3) {
                this.server.traceError(ex3);
            }
            finally {
                this.session = null;
            }
            if (ex != null) {
                throw ex;
            }
        }
    }
    
    void close() {
        try {
            this.stop = true;
            this.closeSession();
        }
        catch (final Exception ex) {
            this.server.traceError(ex);
        }
        finally {
            this.transfer.close();
            this.trace("Close");
            this.server.remove(this);
        }
    }
    
    private void sendError(final Throwable t, final boolean b) {
        try {
            final SQLException sqlException = DbException.convert(t).getSQLException();
            final StringWriter out = new StringWriter();
            sqlException.printStackTrace(new PrintWriter(out));
            final String string = out.toString();
            String s;
            String sql;
            if (sqlException instanceof JdbcException) {
                final JdbcException ex = (JdbcException)sqlException;
                s = ex.getOriginalMessage();
                sql = ex.getSQL();
            }
            else {
                s = sqlException.getMessage();
                sql = null;
            }
            if (b) {
                this.transfer.writeInt(0);
            }
            this.transfer.writeString(sqlException.getSQLState()).writeString(s).writeString(sql).writeInt(sqlException.getErrorCode()).writeString(string).flush();
        }
        catch (final Exception ex2) {
            if (!this.transfer.isClosed()) {
                this.server.traceError(ex2);
            }
            this.stop = true;
        }
    }
    
    private void setParameters(final Command command) throws IOException {
        final int int1 = this.transfer.readInt();
        final ArrayList<? extends ParameterInterface> parameters = command.getParameters();
        for (int i = 0; i < int1; ++i) {
            ((Parameter)parameters.get(i)).setValue(this.transfer.readValue(null));
        }
    }
    
    private void process() throws IOException {
        final int int1 = this.transfer.readInt();
        switch (int1) {
            case 0:
            case 18: {
                final int int2 = this.transfer.readInt();
                final String string = this.transfer.readString();
                final int modificationId = this.session.getModificationId();
                final Command prepareLocal = this.session.prepareLocal(string);
                final boolean readOnly = prepareLocal.isReadOnly();
                this.cache.addObject(int2, prepareLocal);
                this.transfer.writeInt(this.getState(modificationId)).writeBoolean(prepareLocal.isQuery()).writeBoolean(readOnly);
                if (int1 != 0) {
                    this.transfer.writeInt(prepareLocal.getCommandType());
                }
                final ArrayList<? extends ParameterInterface> parameters = prepareLocal.getParameters();
                this.transfer.writeInt(parameters.size());
                if (int1 != 0) {
                    final Iterator iterator = parameters.iterator();
                    while (iterator.hasNext()) {
                        ParameterRemote.writeMetaData(this.transfer, (ParameterInterface)iterator.next());
                    }
                }
                this.transfer.flush();
                break;
            }
            case 1: {
                this.stop = true;
                this.closeSession();
                this.transfer.writeInt(1).flush();
                this.close();
                break;
            }
            case 8: {
                if (this.commit == null) {
                    this.commit = this.session.prepareLocal("COMMIT");
                }
                final int modificationId2 = this.session.getModificationId();
                this.commit.executeUpdate(null);
                this.transfer.writeInt(this.getState(modificationId2)).flush();
                break;
            }
            case 10: {
                final int int3 = this.transfer.readInt();
                final int int4 = this.transfer.readInt();
                final ResultInterface metaData = ((Command)this.cache.getObject(int3, false)).getMetaData();
                this.cache.addObject(int4, metaData);
                final int visibleColumnCount = metaData.getVisibleColumnCount();
                this.transfer.writeInt(1).writeInt(visibleColumnCount).writeRowCount(0L);
                for (int i = 0; i < visibleColumnCount; ++i) {
                    ResultColumn.writeColumn(this.transfer, metaData, i);
                }
                this.transfer.flush();
                break;
            }
            case 2: {
                final int int5 = this.transfer.readInt();
                final int int6 = this.transfer.readInt();
                final long rowCount = this.transfer.readRowCount();
                final int int7 = this.transfer.readInt();
                final Command parameters2 = (Command)this.cache.getObject(int5, false);
                this.setParameters(parameters2);
                final int modificationId3 = this.session.getModificationId();
                final ResultInterface executeQuery;
                synchronized (this.session) {
                    executeQuery = parameters2.executeQuery(rowCount, false);
                }
                this.cache.addObject(int6, executeQuery);
                final int visibleColumnCount2 = executeQuery.getVisibleColumnCount();
                this.transfer.writeInt(this.getState(modificationId3)).writeInt(visibleColumnCount2);
                final long a = executeQuery.isLazy() ? -1L : executeQuery.getRowCount();
                this.transfer.writeRowCount(a);
                for (int j = 0; j < visibleColumnCount2; ++j) {
                    ResultColumn.writeColumn(this.transfer, executeQuery, j);
                }
                this.sendRows(executeQuery, (a >= 0L) ? Math.min(a, int7) : ((long)int7));
                this.transfer.flush();
                break;
            }
            case 3: {
                final Command parameters3 = (Command)this.cache.getObject(this.transfer.readInt(), false);
                this.setParameters(parameters3);
                boolean b = true;
                final int int8 = this.transfer.readInt();
                Object o = null;
                switch (int8) {
                    case 0: {
                        o = false;
                        b = false;
                        break;
                    }
                    case 1: {
                        o = true;
                        break;
                    }
                    case 2: {
                        final int int9 = this.transfer.readInt();
                        final Object executeUpdate = new int[int9];
                        for (int k = 0; k < int9; ++k) {
                            executeUpdate[k] = this.transfer.readInt();
                        }
                        o = executeUpdate;
                        break;
                    }
                    case 3: {
                        final int int10 = this.transfer.readInt();
                        final Object executeUpdate = new String[int10];
                        for (int l = 0; l < int10; ++l) {
                            executeUpdate[l] = this.transfer.readString();
                        }
                        o = executeUpdate;
                        break;
                    }
                    default: {
                        throw DbException.get(90067, "Unsupported generated keys' mode " + int8);
                    }
                }
                final int modificationId4 = this.session.getModificationId();
                Object executeUpdate;
                synchronized (this.session) {
                    executeUpdate = parameters3.executeUpdate(o);
                }
                int state;
                if (this.session.isClosed()) {
                    state = 2;
                    this.stop = true;
                }
                else {
                    state = this.getState(modificationId4);
                }
                this.transfer.writeInt(state);
                this.transfer.writeRowCount(((ResultWithGeneratedKeys)executeUpdate).getUpdateCount());
                this.transfer.writeBoolean(this.session.getAutoCommit());
                if (b) {
                    final ResultInterface generatedKeys = ((ResultWithGeneratedKeys)executeUpdate).getGeneratedKeys();
                    final int visibleColumnCount3 = generatedKeys.getVisibleColumnCount();
                    this.transfer.writeInt(visibleColumnCount3);
                    final long rowCount2 = generatedKeys.getRowCount();
                    this.transfer.writeRowCount(rowCount2);
                    for (int n = 0; n < visibleColumnCount3; ++n) {
                        ResultColumn.writeColumn(this.transfer, generatedKeys, n);
                    }
                    this.sendRows(generatedKeys, rowCount2);
                    generatedKeys.close();
                }
                this.transfer.flush();
                break;
            }
            case 4: {
                final int int11 = this.transfer.readInt();
                final Command command = (Command)this.cache.getObject(int11, true);
                if (command != null) {
                    command.close();
                    this.cache.freeObject(int11);
                    break;
                }
                break;
            }
            case 5: {
                final int int12 = this.transfer.readInt();
                final int int13 = this.transfer.readInt();
                final ResultInterface resultInterface = (ResultInterface)this.cache.getObject(int12, false);
                this.transfer.writeInt(1);
                this.sendRows(resultInterface, int13);
                this.transfer.flush();
                break;
            }
            case 6: {
                ((ResultInterface)this.cache.getObject(this.transfer.readInt(), false)).reset();
                break;
            }
            case 7: {
                final int int14 = this.transfer.readInt();
                final ResultInterface resultInterface2 = (ResultInterface)this.cache.getObject(int14, true);
                if (resultInterface2 != null) {
                    resultInterface2.close();
                    this.cache.freeObject(int14);
                    break;
                }
                break;
            }
            case 9: {
                final int int15 = this.transfer.readInt();
                final int int16 = this.transfer.readInt();
                final Object object = this.cache.getObject(int15, false);
                this.cache.freeObject(int15);
                this.cache.addObject(int16, object);
                break;
            }
            case 12: {
                this.sessionId = this.transfer.readString();
                if (this.clientVersion >= 20) {
                    this.session.setTimeZone(TimeZoneProvider.ofId(this.transfer.readString()));
                }
                this.transfer.writeInt(1).writeBoolean(this.session.getAutoCommit()).flush();
                break;
            }
            case 15: {
                this.session.setAutoCommit(this.transfer.readBoolean());
                this.transfer.writeInt(1).flush();
                break;
            }
            case 16: {
                this.transfer.writeInt(1).writeInt(this.session.hasPendingTransaction() ? 1 : 0).flush();
                break;
            }
            case 17: {
                final long long1 = this.transfer.readLong();
                final byte[] bytes = this.transfer.readBytes();
                final long long2 = this.transfer.readLong();
                final int int17 = this.transfer.readInt();
                this.transfer.verifyLobMac(bytes, long1);
                CachedInputStream value = this.lobs.get(long1);
                if (value == null || value.getPos() != long2) {
                    final InputStream inputStream = this.session.getDataHandler().getLobStorage().getInputStream(long1, -1L);
                    value = new CachedInputStream(inputStream);
                    this.lobs.put(long1, value);
                    inputStream.skip(long2);
                }
                final int min = Math.min(65536, int17);
                final byte[] array = new byte[min];
                final int fully = IOUtils.readFully(value, array, min);
                this.transfer.writeInt(1);
                this.transfer.writeInt(fully);
                this.transfer.writeBytes(array, 0, fully);
                this.transfer.flush();
                break;
            }
            case 19: {
                final int int18 = this.transfer.readInt();
                final int int19 = this.transfer.readInt();
                final Value[] array2 = new Value[int19];
                for (int n2 = 0; n2 < int19; ++n2) {
                    array2[n2] = this.transfer.readValue(null);
                }
                final int modificationId5 = this.session.getModificationId();
                final ResultInterface process;
                synchronized (this.session) {
                    process = DatabaseMetaServer.process(this.session, int18, array2);
                }
                final int visibleColumnCount4 = process.getVisibleColumnCount();
                this.transfer.writeInt(this.getState(modificationId5)).writeInt(visibleColumnCount4);
                final long rowCount3 = process.getRowCount();
                this.transfer.writeRowCount(rowCount3);
                for (int n3 = 0; n3 < visibleColumnCount4; ++n3) {
                    ResultColumn.writeColumn(this.transfer, process, n3);
                }
                this.sendRows(process, rowCount3);
                this.transfer.flush();
                break;
            }
            default: {
                this.trace("Unknown operation: " + int1);
                this.close();
                break;
            }
        }
    }
    
    private int getState(final int n) {
        if (this.session == null) {
            return 2;
        }
        if (this.session.getModificationId() == n) {
            final long remoteSettingsId = this.session.getDatabase().getRemoteSettingsId();
            if (this.lastRemoteSettingsId == remoteSettingsId) {
                return 1;
            }
            this.lastRemoteSettingsId = remoteSettingsId;
        }
        return 3;
    }
    
    private void sendRows(final ResultInterface resultInterface, long n) throws IOException {
        final int visibleColumnCount = resultInterface.getVisibleColumnCount();
        final boolean lazy = resultInterface.isLazy();
        final Session session = lazy ? this.session.setThreadLocalSession() : null;
        try {
            while (n-- > 0L) {
                boolean next;
                try {
                    next = resultInterface.next();
                }
                catch (final Exception ex) {
                    this.transfer.writeByte((byte)(-1));
                    this.sendError(ex, false);
                    break;
                }
                if (!next) {
                    this.transfer.writeByte((byte)0);
                    break;
                }
                this.transfer.writeByte((byte)1);
                for (Value addTemporaryLob : resultInterface.currentRow()) {
                    if (lazy && addTemporaryLob instanceof ValueLob) {
                        final ValueLob copyToResult = ((ValueLob)addTemporaryLob).copyToResult();
                        if (copyToResult != addTemporaryLob) {
                            addTemporaryLob = this.session.addTemporaryLob(copyToResult);
                        }
                    }
                    this.transfer.writeValue(addTemporaryLob);
                }
            }
        }
        finally {
            if (lazy) {
                this.session.resetThreadLocalSession(session);
            }
        }
    }
    
    void setThread(final Thread thread) {
        this.thread = thread;
    }
    
    Thread getThread() {
        return this.thread;
    }
    
    void cancelStatement(final String a, final int n) {
        if (Objects.equals(a, this.sessionId)) {
            ((Command)this.cache.getObject(n, false)).cancel();
        }
    }
    
    static class CachedInputStream extends FilterInputStream
    {
        private static final ByteArrayInputStream DUMMY;
        private long pos;
        
        CachedInputStream(final InputStream inputStream) {
            super((inputStream == null) ? CachedInputStream.DUMMY : inputStream);
            if (inputStream == null) {
                this.pos = -1L;
            }
        }
        
        @Override
        public int read(final byte[] b, final int off, int read) throws IOException {
            read = super.read(b, off, read);
            if (read > 0) {
                this.pos += read;
            }
            return read;
        }
        
        @Override
        public int read() throws IOException {
            final int read = this.in.read();
            if (read >= 0) {
                ++this.pos;
            }
            return read;
        }
        
        @Override
        public long skip(long skip) throws IOException {
            skip = super.skip(skip);
            if (skip > 0L) {
                this.pos += skip;
            }
            return skip;
        }
        
        public long getPos() {
            return this.pos;
        }
        
        static {
            DUMMY = new ByteArrayInputStream(new byte[0]);
        }
    }
}
