// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.message;

import java.io.InputStream;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.result.CompleteResult;
import net.skinsrestorer.shadow.mariadb.client.result.StreamingResult;
import net.skinsrestorer.shadow.mariadb.client.result.UpdatableResult;
import net.skinsrestorer.shadow.mariadb.client.impl.StandardReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ColumnDecoder;
import net.skinsrestorer.shadow.mariadb.BasePreparedStatement;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import net.skinsrestorer.shadow.mariadb.message.server.ErrorPacket;
import net.skinsrestorer.shadow.mariadb.message.server.OkPacket;
import net.skinsrestorer.shadow.mariadb.client.Completion;
import java.util.concurrent.locks.ReentrantLock;
import net.skinsrestorer.shadow.mariadb.export.ExceptionFactory;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.Statement;
import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import java.util.regex.Pattern;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.util.Parameters;

public interface ClientMessage
{
    default boolean validateLocalFileName(final String sql, final Parameters parameters, final String fileName, final Context context) {
        final String reg = "^(\\s*/\\*([^*]|\\*[^/])*\\*/)*\\s*LOAD\\s+(DATA|XML)\\s+((LOW_PRIORITY|CONCURRENT)\\s+)?LOCAL\\s+INFILE\\s+'" + Pattern.quote(fileName.replace("\\", "\\\\")) + "'";
        Pattern pattern = Pattern.compile(reg, 2);
        if (pattern.matcher(sql).find()) {
            return true;
        }
        if (parameters != null) {
            pattern = Pattern.compile("^(\\s*/\\*([^*]|\\*[^/])*\\*/)*\\s*LOAD\\s+(DATA|XML)\\s+((LOW_PRIORITY|CONCURRENT)\\s+)?LOCAL\\s+INFILE\\s+\\?", 2);
            if (pattern.matcher(sql).find() && parameters.size() > 0) {
                final String paramString = parameters.get(0).bestEffortStringValue(context);
                return paramString == null || paramString.toLowerCase().equals("'" + fileName.replace("\\", "\\\\").toLowerCase() + "'");
            }
        }
        return false;
    }
    
    int encode(final Writer p0, final Context p1) throws IOException, SQLException;
    
    default int batchUpdateLength() {
        return 0;
    }
    
    default String description() {
        return null;
    }
    
    default boolean binaryProtocol() {
        return false;
    }
    
    default boolean canSkipMeta() {
        return false;
    }
    
    default Completion readPacket(final Statement stmt, final int fetchSize, final long maxRows, final int resultSetConcurrency, final int resultSetType, final boolean closeOnCompletion, final Reader reader, final Writer writer, final Context context, final ExceptionFactory exceptionFactory, final ReentrantLock lock, final boolean traceEnable, final ClientMessage message) throws IOException, SQLException {
        final ReadableByteBuf buf = reader.readReusablePacket(traceEnable);
        switch (buf.getByte()) {
            case 0: {
                return new OkPacket(buf, context);
            }
            case -1: {
                final ErrorPacket errorPacket = new ErrorPacket(buf, context);
                throw exceptionFactory.withSql(this.description()).create(errorPacket.getMessage(), errorPacket.getSqlState(), errorPacket.getErrorCode());
            }
            case -5: {
                buf.skip(1);
                SQLException exception = null;
                reader.getSequence().set((byte)1);
                InputStream is = this.getLocalInfileInputStream();
                if (is == null) {
                    final String fileName = buf.readStringNullEnd();
                    if (!message.validateLocalFileName(fileName, context)) {
                        exception = exceptionFactory.withSql(this.description()).create(String.format("LOAD DATA LOCAL INFILE asked for file '%s' that doesn't correspond to initial query %s. Possible malicious proxy changing server answer ! Command interrupted", fileName, this.description()), "HY000");
                    }
                    else {
                        try {
                            is = new FileInputStream(fileName);
                        }
                        catch (final FileNotFoundException f) {
                            exception = exceptionFactory.withSql(this.description()).create("Could not send file : " + f.getMessage(), "HY000", f);
                        }
                    }
                }
                if (is != null) {
                    try {
                        final byte[] fileBuf = new byte[8192];
                        int len;
                        while ((len = is.read(fileBuf)) > 0) {
                            writer.writeBytes(fileBuf, 0, len);
                            writer.flush();
                        }
                    }
                    finally {
                        is.close();
                    }
                }
                writer.writeEmptyPacket();
                final Completion completion = this.readPacket(stmt, fetchSize, maxRows, resultSetConcurrency, resultSetType, closeOnCompletion, reader, writer, context, exceptionFactory, lock, traceEnable, message);
                if (exception != null) {
                    throw exception;
                }
                return completion;
            }
            default: {
                final int fieldCount = buf.readIntLengthEncodedNotNull();
                ColumnDecoder[] ci;
                if (context.canSkipMeta() && this.canSkipMeta()) {
                    if (buf.readByte() == 0) {
                        ci = ((BasePreparedStatement)stmt).getMeta();
                    }
                    else {
                        ci = new ColumnDecoder[fieldCount];
                        for (int i = 0; i < fieldCount; ++i) {
                            ci[i] = context.getColumnDecoderFunction().apply(new StandardReadableByteBuf(reader.readPacket(traceEnable)));
                        }
                        ((BasePreparedStatement)stmt).updateMeta(ci);
                    }
                }
                else {
                    ci = new ColumnDecoder[fieldCount];
                    for (int i = 0; i < fieldCount; ++i) {
                        ci[i] = context.getColumnDecoderFunction().apply(new StandardReadableByteBuf(reader.readPacket(traceEnable)));
                    }
                }
                if (!context.isEofDeprecated()) {
                    reader.skipPacket();
                }
                if (resultSetConcurrency == 1008) {
                    return new UpdatableResult(stmt, this.binaryProtocol(), maxRows, ci, reader, context, resultSetType, closeOnCompletion, traceEnable);
                }
                if (fetchSize != 0) {
                    if ((context.getServerStatus() & 0x8) > 0) {
                        context.setServerStatus(context.getServerStatus() - 8);
                    }
                    return new StreamingResult(stmt, this.binaryProtocol(), maxRows, ci, reader, context, fetchSize, lock, resultSetType, closeOnCompletion, traceEnable);
                }
                return new CompleteResult(stmt, this.binaryProtocol(), maxRows, ci, reader, context, resultSetType, closeOnCompletion, traceEnable);
            }
        }
    }
    
    default InputStream getLocalInfileInputStream() {
        return null;
    }
    
    default boolean validateLocalFileName(final String fileName, final Context context) {
        return false;
    }
}
