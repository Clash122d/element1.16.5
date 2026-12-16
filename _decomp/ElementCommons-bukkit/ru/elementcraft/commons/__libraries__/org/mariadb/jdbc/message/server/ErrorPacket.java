// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Loggers;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.log.Logger;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.ServerMessage;

public final class ErrorPacket implements ServerMessage
{
    private static final Logger logger;
    private final short errorCode;
    private final String message;
    private final String sqlState;
    
    public ErrorPacket(final ReadableByteBuf buf, final Context context) {
        buf.skip();
        this.errorCode = buf.readShort();
        final byte next = buf.getByte(buf.pos());
        if (next == 35) {
            buf.skip();
            this.sqlState = buf.readAscii(5);
            this.message = buf.readStringEof();
        }
        else {
            this.message = buf.readStringEof();
            this.sqlState = "HY000";
        }
        if (ErrorPacket.logger.isWarnEnabled()) {
            ErrorPacket.logger.warn("Error: {}-{}: {}", this.errorCode, this.sqlState, this.message);
        }
        if (context != null) {
            int serverStatus = context.getServerStatus();
            serverStatus |= 0x1;
            context.setServerStatus(serverStatus);
        }
    }
    
    public short getErrorCode() {
        return this.errorCode;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public String getSqlState() {
        return this.sqlState;
    }
    
    static {
        logger = Loggers.getLogger(ErrorPacket.class);
    }
}
