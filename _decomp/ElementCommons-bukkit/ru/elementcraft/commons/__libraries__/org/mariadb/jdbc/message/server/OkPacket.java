// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server;

import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Completion;

public class OkPacket implements Completion
{
    private static final OkPacket BASIC_OK;
    private static final Logger logger;
    private final long affectedRows;
    private final long lastInsertId;
    private final byte[] info;
    static byte[] CHARACTER_SET_CLIENT;
    static byte[] CONNECTION_ID;
    static byte[] THREAD_CONNECTED;
    static byte[] AUTO_INCREMENT_INCREMENT;
    static byte[] REDIRECT_URL;
    static byte[] TX_ISOLATION;
    static byte[] TRANSACTION_ISOLATION;
    static byte[] REPEATABLE_READ;
    static byte[] READ_UNCOMMITTED;
    static byte[] READ_COMMITTED;
    static byte[] SERIALIZABLE;
    
    private OkPacket(final long affectedRows, final long lastInsertId, final byte[] info) {
        this.affectedRows = affectedRows;
        this.lastInsertId = lastInsertId;
        this.info = info;
    }
    
    public static OkPacket parse(final ReadableByteBuf buf, final Context context) {
        buf.skip();
        final long affectedRows = buf.readLongLengthEncodedNotNull();
        final long lastInsertId = buf.readLongLengthEncodedNotNull();
        context.setServerStatus(buf.readUnsignedShort());
        context.setWarning(buf.readUnsignedShort());
        if (buf.readableBytes() > 0) {
            buf.skip(buf.readIntLengthEncodedNotNull());
            if (context.hasClientCapability(8388608L)) {
                while (buf.readableBytes() > 0) {
                    final ReadableByteBuf sessionStateBuf = buf.readLengthBuffer();
                    while (sessionStateBuf.readableBytes() > 0) {
                        switch (sessionStateBuf.readByte()) {
                            case 0: {
                                ReadableByteBuf tmpBufsv;
                                do {
                                    tmpBufsv = sessionStateBuf.readLengthBuffer();
                                    final int len = tmpBufsv.readIntLengthEncodedNotNull();
                                    final byte[] variableBytes = new byte[len];
                                    tmpBufsv.readBytes(variableBytes);
                                    final Integer lenSv = tmpBufsv.readLength();
                                    byte[] valueBytes;
                                    if (lenSv == null) {
                                        valueBytes = null;
                                    }
                                    else {
                                        valueBytes = new byte[(int)lenSv];
                                        tmpBufsv.readBytes(valueBytes);
                                    }
                                    if (OkPacket.logger.isDebugEnabled()) {
                                        OkPacket.logger.debug("System variable change:  {} = {}", new String(variableBytes, 0, len), (valueBytes == null) ? "null" : new String(valueBytes, 0, lenSv));
                                    }
                                    if (Arrays.equals(OkPacket.CHARACTER_SET_CLIENT, variableBytes)) {
                                        context.setCharset(new String(valueBytes, 0, lenSv));
                                    }
                                    else if (Arrays.equals(OkPacket.CONNECTION_ID, variableBytes)) {
                                        context.setThreadId(Long.parseLong(new String(valueBytes, 0, lenSv)));
                                    }
                                    else if (Arrays.equals(OkPacket.THREAD_CONNECTED, variableBytes)) {
                                        context.setTreadsConnected(Long.parseLong(new String(valueBytes, 0, lenSv)));
                                    }
                                    else if (Arrays.equals(OkPacket.AUTO_INCREMENT_INCREMENT, variableBytes)) {
                                        context.setAutoIncrement(Long.parseLong(new String(valueBytes, 0, lenSv)));
                                    }
                                    else if (Arrays.equals(OkPacket.REDIRECT_URL, variableBytes)) {
                                        if (lenSv == null || lenSv <= 0) {
                                            continue;
                                        }
                                        context.setRedirectUrl(new String(valueBytes, 0, lenSv));
                                    }
                                    else {
                                        if (!Arrays.equals(OkPacket.TX_ISOLATION, variableBytes) && !Arrays.equals(OkPacket.TRANSACTION_ISOLATION, variableBytes)) {
                                            continue;
                                        }
                                        if (Arrays.equals(OkPacket.REPEATABLE_READ, valueBytes)) {
                                            context.setTransactionIsolationLevel(4);
                                        }
                                        else if (Arrays.equals(OkPacket.READ_UNCOMMITTED, valueBytes)) {
                                            context.setTransactionIsolationLevel(1);
                                        }
                                        else if (Arrays.equals(OkPacket.READ_COMMITTED, valueBytes)) {
                                            context.setTransactionIsolationLevel(2);
                                        }
                                        else if (Arrays.equals(OkPacket.SERIALIZABLE, valueBytes)) {
                                            context.setTransactionIsolationLevel(8);
                                        }
                                        else {
                                            context.setTransactionIsolationLevel(null);
                                        }
                                    }
                                } while (tmpBufsv.readableBytes() > 0);
                                continue;
                            }
                            case 1: {
                                sessionStateBuf.readIntLengthEncodedNotNull();
                                final Integer dbLen = sessionStateBuf.readLength();
                                final String database = (dbLen == null || dbLen == 0) ? null : sessionStateBuf.readString(dbLen);
                                context.setDatabase(database);
                                OkPacket.logger.debug("Database change: is '{}'", database);
                                continue;
                            }
                            default: {
                                buf.skip(buf.readIntLengthEncodedNotNull());
                                continue;
                            }
                        }
                    }
                }
            }
        }
        if (affectedRows == 0L && lastInsertId == 0L) {
            return OkPacket.BASIC_OK;
        }
        return new OkPacket(affectedRows, lastInsertId, null);
    }
    
    public static OkPacket parseWithInfo(final ReadableByteBuf buf, final Context context) {
        buf.skip();
        final long affectedRows = buf.readLongLengthEncodedNotNull();
        final long lastInsertId = buf.readLongLengthEncodedNotNull();
        context.setServerStatus(buf.readUnsignedShort());
        context.setWarning(buf.readUnsignedShort());
        byte[] info;
        if (buf.readableBytes() > 0) {
            info = new byte[buf.readIntLengthEncodedNotNull()];
            buf.readBytes(info);
            if (context.hasClientCapability(8388608L)) {
                while (buf.readableBytes() > 0) {
                    final ReadableByteBuf sessionStateBuf = buf.readLengthBuffer();
                    while (sessionStateBuf.readableBytes() > 0) {
                        switch (sessionStateBuf.readByte()) {
                            case 0: {
                                ReadableByteBuf tmpBufsv;
                                do {
                                    tmpBufsv = sessionStateBuf.readLengthBuffer();
                                    final int len = tmpBufsv.readIntLengthEncodedNotNull();
                                    final byte[] variableBytes = new byte[len];
                                    tmpBufsv.readBytes(variableBytes);
                                    final Integer lenSv = tmpBufsv.readLength();
                                    byte[] valueBytes;
                                    if (lenSv == null) {
                                        valueBytes = null;
                                    }
                                    else {
                                        valueBytes = new byte[(int)lenSv];
                                        tmpBufsv.readBytes(valueBytes);
                                    }
                                    if (OkPacket.logger.isDebugEnabled()) {
                                        OkPacket.logger.debug("System variable change:  {} = {}", new String(variableBytes, 0, len), (valueBytes == null) ? "null" : new String(valueBytes, 0, lenSv));
                                    }
                                    if (Arrays.equals(OkPacket.CHARACTER_SET_CLIENT, variableBytes)) {
                                        context.setCharset(new String(valueBytes, 0, lenSv));
                                    }
                                    else if (Arrays.equals(OkPacket.CONNECTION_ID, variableBytes)) {
                                        context.setThreadId(Long.parseLong(new String(valueBytes, 0, lenSv)));
                                    }
                                    else if (Arrays.equals(OkPacket.THREAD_CONNECTED, variableBytes)) {
                                        context.setTreadsConnected(Long.parseLong(new String(valueBytes, 0, lenSv)));
                                    }
                                    else if (Arrays.equals(OkPacket.AUTO_INCREMENT_INCREMENT, variableBytes)) {
                                        context.setAutoIncrement(Long.parseLong(new String(valueBytes, 0, lenSv)));
                                    }
                                    else if (Arrays.equals(OkPacket.REDIRECT_URL, variableBytes)) {
                                        if (lenSv == null || lenSv <= 0) {
                                            continue;
                                        }
                                        context.setRedirectUrl(new String(valueBytes, 0, lenSv));
                                    }
                                    else {
                                        if (!Arrays.equals(OkPacket.TX_ISOLATION, variableBytes) && !Arrays.equals(OkPacket.TRANSACTION_ISOLATION, variableBytes)) {
                                            continue;
                                        }
                                        if (Arrays.equals(OkPacket.REPEATABLE_READ, valueBytes)) {
                                            context.setTransactionIsolationLevel(4);
                                        }
                                        else if (Arrays.equals(OkPacket.READ_UNCOMMITTED, valueBytes)) {
                                            context.setTransactionIsolationLevel(1);
                                        }
                                        else if (Arrays.equals(OkPacket.READ_COMMITTED, valueBytes)) {
                                            context.setTransactionIsolationLevel(2);
                                        }
                                        else if (Arrays.equals(OkPacket.SERIALIZABLE, valueBytes)) {
                                            context.setTransactionIsolationLevel(8);
                                        }
                                        else {
                                            context.setTransactionIsolationLevel(null);
                                        }
                                    }
                                } while (tmpBufsv.readableBytes() > 0);
                                continue;
                            }
                            case 1: {
                                sessionStateBuf.readIntLengthEncodedNotNull();
                                final Integer dbLen = sessionStateBuf.readLength();
                                final String database = (dbLen == null || dbLen == 0) ? null : sessionStateBuf.readString(dbLen);
                                context.setDatabase(database);
                                OkPacket.logger.debug("Database change: is '{}'", database);
                                continue;
                            }
                            default: {
                                buf.skip(buf.readIntLengthEncodedNotNull());
                                continue;
                            }
                        }
                    }
                }
            }
        }
        else {
            info = new byte[0];
        }
        return new OkPacket(affectedRows, lastInsertId, info);
    }
    
    public long getAffectedRows() {
        return this.affectedRows;
    }
    
    public long getLastInsertId() {
        return this.lastInsertId;
    }
    
    public byte[] getInfo() {
        return this.info;
    }
    
    static {
        BASIC_OK = new OkPacket(0L, 0L, null);
        logger = Loggers.getLogger(OkPacket.class);
        OkPacket.CHARACTER_SET_CLIENT = "character_set_client".getBytes(StandardCharsets.UTF_8);
        OkPacket.CONNECTION_ID = "connection_id".getBytes(StandardCharsets.UTF_8);
        OkPacket.THREAD_CONNECTED = "threads_Connected".getBytes(StandardCharsets.UTF_8);
        OkPacket.AUTO_INCREMENT_INCREMENT = "auto_increment_increment".getBytes(StandardCharsets.UTF_8);
        OkPacket.REDIRECT_URL = "redirect_url".getBytes(StandardCharsets.UTF_8);
        OkPacket.TX_ISOLATION = "tx_isolation".getBytes(StandardCharsets.UTF_8);
        OkPacket.TRANSACTION_ISOLATION = "transaction_isolation".getBytes(StandardCharsets.UTF_8);
        OkPacket.REPEATABLE_READ = "REPEATABLE-READ".getBytes(StandardCharsets.UTF_8);
        OkPacket.READ_UNCOMMITTED = "READ-UNCOMMITTED".getBytes(StandardCharsets.UTF_8);
        OkPacket.READ_COMMITTED = "READ-COMMITTED".getBytes(StandardCharsets.UTF_8);
        OkPacket.SERIALIZABLE = "SERIALIZABLE".getBytes(StandardCharsets.UTF_8);
    }
}
