// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.GeneratedKeysMode;
import ru.elementcraft.commons.__libraries__.h2.result.ResultWithGeneratedKeys;
import ru.elementcraft.commons.__libraries__.h2.result.ResultRemote;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterRemote;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionRemote;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.expression.ParameterInterface;
import ru.elementcraft.commons.__libraries__.h2.value.Transfer;
import java.util.ArrayList;

public class CommandRemote implements CommandInterface
{
    private final ArrayList<Transfer> transferList;
    private final ArrayList<ParameterInterface> parameters;
    private final Trace trace;
    private final String sql;
    private final int fetchSize;
    private SessionRemote session;
    private int id;
    private boolean isQuery;
    private int cmdType;
    private boolean readonly;
    private final int created;
    
    public CommandRemote(final SessionRemote session, final ArrayList<Transfer> transferList, final String sql, final int fetchSize) {
        this.cmdType = 0;
        this.transferList = transferList;
        this.trace = session.getTrace();
        this.sql = sql;
        this.parameters = Utils.newSmallArrayList();
        this.prepare(session, true);
        this.session = session;
        this.fetchSize = fetchSize;
        this.created = session.getLastReconnect();
    }
    
    @Override
    public void stop() {
    }
    
    private void prepare(final SessionRemote sessionRemote, final boolean b) {
        this.id = sessionRemote.getNextId();
        int i = 0;
        int n = 0;
        while (i < this.transferList.size()) {
            try {
                final Transfer transfer = this.transferList.get(i);
                if (b) {
                    sessionRemote.traceOperation("SESSION_PREPARE_READ_PARAMS2", this.id);
                    transfer.writeInt(18).writeInt(this.id).writeString(this.sql);
                }
                else {
                    sessionRemote.traceOperation("SESSION_PREPARE", this.id);
                    transfer.writeInt(0).writeInt(this.id).writeString(this.sql);
                }
                sessionRemote.done(transfer);
                this.isQuery = transfer.readBoolean();
                this.readonly = transfer.readBoolean();
                this.cmdType = (b ? transfer.readInt() : 0);
                final int int1 = transfer.readInt();
                if (b) {
                    this.parameters.clear();
                    for (int j = 0; j < int1; ++j) {
                        final ParameterRemote e = new ParameterRemote(j);
                        e.readMetaData(transfer);
                        this.parameters.add(e);
                    }
                }
            }
            catch (final IOException ex) {
                sessionRemote.removeServer(ex, i--, ++n);
            }
            ++i;
        }
    }
    
    @Override
    public boolean isQuery() {
        return this.isQuery;
    }
    
    @Override
    public ArrayList<ParameterInterface> getParameters() {
        return this.parameters;
    }
    
    private void prepareIfRequired() {
        if (this.session.getLastReconnect() != this.created) {
            this.id = Integer.MIN_VALUE;
        }
        this.session.checkClosed();
        if (this.id <= this.session.getCurrentId() - SysProperties.SERVER_CACHED_OBJECTS) {
            this.prepare(this.session, false);
        }
    }
    
    @Override
    public ResultInterface getMetaData() {
        synchronized (this.session) {
            if (!this.isQuery) {
                return null;
            }
            final int nextId = this.session.getNextId();
            ResultInterface resultInterface = null;
            int i = 0;
            int n = 0;
            while (i < this.transferList.size()) {
                this.prepareIfRequired();
                final Transfer transfer = this.transferList.get(i);
                try {
                    this.session.traceOperation("COMMAND_GET_META_DATA", this.id);
                    transfer.writeInt(10).writeInt(this.id).writeInt(nextId);
                    this.session.done(transfer);
                    resultInterface = new ResultRemote(this.session, transfer, nextId, transfer.readInt(), Integer.MAX_VALUE);
                }
                catch (final IOException ex) {
                    this.session.removeServer(ex, i--, ++n);
                    ++i;
                    continue;
                }
                break;
            }
            this.session.autoCommitIfCluster();
            return resultInterface;
        }
    }
    
    @Override
    public ResultInterface executeQuery(final long n, final boolean b) {
        this.checkParameters();
        synchronized (this.session) {
            final int nextId = this.session.getNextId();
            ResultRemote resultRemote = null;
            int i = 0;
            int n2 = 0;
            while (i < this.transferList.size()) {
                this.prepareIfRequired();
                final Transfer transfer = this.transferList.get(i);
                try {
                    this.session.traceOperation("COMMAND_EXECUTE_QUERY", this.id);
                    transfer.writeInt(2).writeInt(this.id).writeInt(nextId);
                    transfer.writeRowCount(n);
                    int fetchSize;
                    if (this.session.isClustered() || b) {
                        fetchSize = Integer.MAX_VALUE;
                    }
                    else {
                        fetchSize = this.fetchSize;
                    }
                    transfer.writeInt(fetchSize);
                    this.sendParameters(transfer);
                    this.session.done(transfer);
                    final int int1 = transfer.readInt();
                    if (resultRemote != null) {
                        resultRemote.close();
                        resultRemote = null;
                    }
                    resultRemote = new ResultRemote(this.session, transfer, nextId, int1, fetchSize);
                    if (this.readonly) {
                        break;
                    }
                }
                catch (final IOException ex) {
                    this.session.removeServer(ex, i--, ++n2);
                }
                ++i;
            }
            this.session.autoCommitIfCluster();
            this.session.readSessionState();
            return resultRemote;
        }
    }
    
    @Override
    public ResultWithGeneratedKeys executeUpdate(final Object o) {
        this.checkParameters();
        final int value = GeneratedKeysMode.valueOf(o);
        final boolean b = value != 0;
        final int n = b ? this.session.getNextId() : 0;
        synchronized (this.session) {
            long rowCount = 0L;
            ResultRemote resultRemote = null;
            boolean boolean1 = false;
            int i = 0;
            int n2 = 0;
            while (i < this.transferList.size()) {
                this.prepareIfRequired();
                final Transfer transfer = this.transferList.get(i);
                try {
                    this.session.traceOperation("COMMAND_EXECUTE_UPDATE", this.id);
                    transfer.writeInt(3).writeInt(this.id);
                    this.sendParameters(transfer);
                    transfer.writeInt(value);
                    switch (value) {
                        case 2: {
                            final int[] array = (int[])o;
                            transfer.writeInt(array.length);
                            final int[] array2 = array;
                            for (int length = array2.length, j = 0; j < length; ++j) {
                                transfer.writeInt(array2[j]);
                            }
                            break;
                        }
                        case 3: {
                            final String[] array3 = (String[])o;
                            transfer.writeInt(array3.length);
                            final String[] array4 = array3;
                            for (int length2 = array4.length, k = 0; k < length2; ++k) {
                                transfer.writeString(array4[k]);
                            }
                            break;
                        }
                    }
                    this.session.done(transfer);
                    rowCount = transfer.readRowCount();
                    boolean1 = transfer.readBoolean();
                    if (b) {
                        final int int1 = transfer.readInt();
                        if (resultRemote != null) {
                            resultRemote.close();
                            resultRemote = null;
                        }
                        resultRemote = new ResultRemote(this.session, transfer, n, int1, Integer.MAX_VALUE);
                    }
                }
                catch (final IOException ex) {
                    this.session.removeServer(ex, i--, ++n2);
                }
                ++i;
            }
            this.session.setAutoCommitFromServer(boolean1);
            this.session.autoCommitIfCluster();
            this.session.readSessionState();
            if (resultRemote != null) {
                return new ResultWithGeneratedKeys.WithKeys(rowCount, resultRemote);
            }
            return ResultWithGeneratedKeys.of(rowCount);
        }
    }
    
    private void checkParameters() {
        if (this.cmdType != 60) {
            final Iterator<ParameterInterface> iterator = this.parameters.iterator();
            while (iterator.hasNext()) {
                iterator.next().checkSet();
            }
        }
    }
    
    private void sendParameters(final Transfer transfer) throws IOException {
        transfer.writeInt(this.parameters.size());
        final Iterator<ParameterInterface> iterator = this.parameters.iterator();
        while (iterator.hasNext()) {
            Value value = iterator.next().getParamValue();
            if (value == null && this.cmdType == 60) {
                value = ValueNull.INSTANCE;
            }
            transfer.writeValue(value);
        }
    }
    
    @Override
    public void close() {
        if (this.session == null || this.session.isClosed()) {
            return;
        }
        synchronized (this.session) {
            this.session.traceOperation("COMMAND_CLOSE", this.id);
            for (final Transfer transfer : this.transferList) {
                try {
                    transfer.writeInt(4).writeInt(this.id);
                }
                catch (final IOException ex) {
                    this.trace.error(ex, "close");
                }
            }
        }
        this.session = null;
        try {
            final Iterator<ParameterInterface> iterator2 = this.parameters.iterator();
            while (iterator2.hasNext()) {
                final Value paramValue = iterator2.next().getParamValue();
                if (paramValue instanceof ValueLob) {
                    ((ValueLob)paramValue).remove();
                }
            }
        }
        catch (final DbException ex2) {
            this.trace.error(ex2, "close");
        }
        this.parameters.clear();
    }
    
    @Override
    public void cancel() {
        this.session.cancelStatement(this.id);
    }
    
    @Override
    public String toString() {
        return this.sql + Trace.formatParams(this.getParameters());
    }
    
    @Override
    public int getCommandType() {
        return this.cmdType;
    }
}
