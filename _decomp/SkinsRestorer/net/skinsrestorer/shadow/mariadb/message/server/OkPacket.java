// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message.server;

import net.skinsrestorer.shadow.mariadb.util.log.Loggers;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.util.log.Logger;
import net.skinsrestorer.shadow.mariadb.client.Completion;

public class OkPacket implements Completion
{
    private static final Logger logger;
    private final long affectedRows;
    private final long lastInsertId;
    
    public OkPacket(final ReadableByteBuf buf, final Context context) {
        buf.skip();
        this.affectedRows = buf.readLongLengthEncodedNotNull();
        this.lastInsertId = buf.readLongLengthEncodedNotNull();
        context.setServerStatus(buf.readUnsignedShort());
        context.setWarning(buf.readUnsignedShort());
        if (buf.readableBytes() > 0 && context.hasClientCapability(8388608L)) {
            buf.skip(buf.readIntLengthEncodedNotNull());
            while (buf.readableBytes() > 0) {
                final ReadableByteBuf sessionStateBuf = buf.readLengthBuffer();
                while (sessionStateBuf.readableBytes() > 0) {
                    switch (sessionStateBuf.readByte()) {
                        case 0: {
                            ReadableByteBuf tmpBufsv;
                            do {
                                tmpBufsv = sessionStateBuf.readLengthBuffer();
                                final String variableSv = tmpBufsv.readString(tmpBufsv.readIntLengthEncodedNotNull());
                                final Integer lenSv = tmpBufsv.readLength();
                                final String valueSv = (lenSv == null) ? null : tmpBufsv.readString(lenSv);
                                OkPacket.logger.debug("System variable change:  {} = {}", variableSv, valueSv);
                                final String s = variableSv;
                                switch (s) {
                                    default: {
                                        continue;
                                    }
                                    case "character_set_client": {
                                        context.setCharset(valueSv);
                                        continue;
                                    }
                                    case "connection_id": {
                                        context.setThreadId(Long.parseLong(valueSv));
                                        continue;
                                    }
                                    case "threads_Connected": {
                                        context.setTreadsConnected(Long.parseLong(valueSv));
                                        continue;
                                    }
                                    case "auto_increment_increment": {
                                        context.setAutoIncrement(Long.parseLong(valueSv));
                                        continue;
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
    
    public long getAffectedRows() {
        return this.affectedRows;
    }
    
    public long getLastInsertId() {
        return this.lastInsertId;
    }
    
    static {
        logger = Loggers.getLogger(OkPacket.class);
    }
}
