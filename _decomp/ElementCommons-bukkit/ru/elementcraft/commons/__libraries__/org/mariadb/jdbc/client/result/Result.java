// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Column;
import java.util.Arrays;
import java.util.Locale;
import java.util.HashMap;
import java.sql.SQLType;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import java.sql.SQLXML;
import java.sql.NClob;
import java.sql.RowId;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.StringCodec;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.array.FloatArray;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.FloatArrayCodec;
import java.sql.Array;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ClobCodec;
import java.sql.Clob;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.BlobCodec;
import java.sql.Blob;
import java.sql.Ref;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ReaderCodec;
import java.sql.SQLWarning;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.StreamCodec;
import java.io.InputStream;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.ByteArrayCodec;
import java.math.RoundingMode;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.BigDecimalCodec;
import java.math.BigDecimal;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.codec.BigIntegerCodec;
import java.math.BigInteger;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.message.server.ErrorPacket;
import java.util.Map;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.StandardReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result.rowdecoder.RowDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.ExceptionFactory;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result.rowdecoder.TextRowDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result.rowdecoder.BinaryRowDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Completion;
import java.sql.ResultSet;

public abstract class Result implements ResultSet, Completion
{
    public static final int NULL_LENGTH = -1;
    private static final BinaryRowDecoder BINARY_ROW_DECODER;
    private static final TextRowDecoder TEXT_ROW_DECODER;
    protected final int resultSetType;
    protected final ExceptionFactory exceptionFactory;
    protected final Reader reader;
    protected final Context context;
    protected final ColumnDecoder[] metadataList;
    protected final RowDecoder rowDecoder;
    protected final StandardReadableByteBuf rowBuf;
    protected final boolean traceEnable;
    private final int maxIndex;
    private final MutableInt fieldLength;
    private final boolean forceAlias;
    private final byte[] nullBitmap;
    protected int dataSize;
    protected byte[][] data;
    protected MutableInt fieldIndex;
    protected boolean loaded;
    protected boolean outputParameter;
    protected int rowPointer;
    protected boolean closed;
    protected Statement statement;
    protected long maxRows;
    private boolean closeOnCompletion;
    private Map<String, Integer> mapper;
    private int fetchSize;
    
    public Result(final ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement stmt, final boolean binaryProtocol, final long maxRows, final ColumnDecoder[] metadataList, final Reader reader, final Context context, final int resultSetType, final boolean closeOnCompletion, final boolean traceEnable, final boolean forceAlias, final int fetchSize) {
        this.rowBuf = new StandardReadableByteBuf(null, 0);
        this.fieldLength = new MutableInt(0);
        this.dataSize = 0;
        this.fieldIndex = new MutableInt();
        this.rowPointer = -1;
        this.mapper = null;
        this.maxRows = maxRows;
        this.statement = stmt;
        this.closeOnCompletion = closeOnCompletion;
        this.metadataList = metadataList;
        this.maxIndex = this.metadataList.length;
        this.reader = reader;
        this.exceptionFactory = context.getExceptionFactory();
        this.context = context;
        this.resultSetType = resultSetType;
        this.traceEnable = traceEnable;
        this.forceAlias = forceAlias;
        this.fetchSize = fetchSize;
        if (binaryProtocol) {
            this.rowDecoder = Result.BINARY_ROW_DECODER;
            this.nullBitmap = new byte[(this.maxIndex + 9) / 8];
        }
        else {
            this.rowDecoder = Result.TEXT_ROW_DECODER;
            this.nullBitmap = null;
        }
    }
    
    protected Result(final ColumnDecoder[] metadataList, final Result prev) {
        this.rowBuf = new StandardReadableByteBuf(null, 0);
        this.fieldLength = new MutableInt(0);
        this.dataSize = 0;
        this.fieldIndex = new MutableInt();
        this.rowPointer = -1;
        this.mapper = null;
        this.maxRows = prev.maxRows;
        this.statement = prev.statement;
        this.closeOnCompletion = prev.closeOnCompletion;
        this.metadataList = metadataList;
        this.maxIndex = metadataList.length;
        this.reader = prev.reader;
        this.exceptionFactory = prev.exceptionFactory;
        this.context = prev.context;
        this.resultSetType = prev.resultSetType;
        this.traceEnable = prev.traceEnable;
        this.forceAlias = true;
        this.rowDecoder = prev.rowDecoder;
        this.nullBitmap = prev.nullBitmap;
        this.data = prev.data;
        this.dataSize = prev.dataSize;
        this.fetchSize = prev.fetchSize;
        this.loaded = prev.loaded;
        this.outputParameter = prev.outputParameter;
    }
    
    public Result(final ColumnDecoder[] metadataList, final byte[][] data, final Context context, final int resultSetType) {
        this.rowBuf = new StandardReadableByteBuf(null, 0);
        this.fieldLength = new MutableInt(0);
        this.dataSize = 0;
        this.fieldIndex = new MutableInt();
        this.rowPointer = -1;
        this.mapper = null;
        this.metadataList = metadataList;
        this.maxIndex = this.metadataList.length;
        this.reader = null;
        this.loaded = true;
        this.exceptionFactory = context.getExceptionFactory();
        this.context = context;
        this.data = data;
        this.dataSize = data.length;
        this.statement = null;
        this.resultSetType = resultSetType;
        this.closeOnCompletion = false;
        this.traceEnable = false;
        this.rowDecoder = Result.TEXT_ROW_DECODER;
        this.nullBitmap = null;
        this.forceAlias = false;
    }
    
    protected boolean readNext(final byte[] buf) throws IOException, SQLException {
        switch (buf[0]) {
            case -1: {
                this.loaded = true;
                final ErrorPacket errorPacket = new ErrorPacket(this.reader.readableBufFromArray(buf), this.context);
                throw this.exceptionFactory.create(errorPacket.getMessage(), errorPacket.getSqlState(), errorPacket.getErrorCode());
            }
            case -2: {
                if ((this.context.isEofDeprecated() && buf.length < 16777215) || (!this.context.isEofDeprecated() && buf.length < 8)) {
                    final ReadableByteBuf readBuf = this.reader.readableBufFromArray(buf);
                    readBuf.skip();
                    int warnings;
                    int serverStatus;
                    if (!this.context.isEofDeprecated()) {
                        warnings = readBuf.readUnsignedShort();
                        serverStatus = readBuf.readUnsignedShort();
                    }
                    else {
                        readBuf.readLongLengthEncodedNotNull();
                        readBuf.readLongLengthEncodedNotNull();
                        serverStatus = readBuf.readUnsignedShort();
                        warnings = readBuf.readUnsignedShort();
                    }
                    this.outputParameter = ((serverStatus & 0x1000) != 0x0);
                    if ((serverStatus & 0x8) == 0x0) {
                        this.setBulkResult();
                    }
                    this.context.setServerStatus(serverStatus);
                    this.context.setWarning(warnings);
                    this.loaded = true;
                    return false;
                }
                break;
            }
        }
        if (this.dataSize + 1 > this.data.length) {
            this.growDataArray();
        }
        this.data[this.dataSize++] = buf;
        return true;
    }
    
    public abstract void setBulkResult();
    
    public void closeOnCompletion() throws SQLException {
        this.closeOnCompletion = true;
    }
    
    protected void skipRemaining() throws IOException, SQLException {
        while (true) {
            final ReadableByteBuf buf = this.reader.readReusablePacket(this.traceEnable);
            switch (buf.getUnsignedByte()) {
                case 255: {
                    this.loaded = true;
                    final ErrorPacket errorPacket = new ErrorPacket(buf, this.context);
                    throw this.exceptionFactory.create(errorPacket.getMessage(), errorPacket.getSqlState(), errorPacket.getErrorCode());
                }
                case 254: {
                    if ((this.context.isEofDeprecated() && buf.readableBytes() < 16777215) || (!this.context.isEofDeprecated() && buf.readableBytes() < 8)) {
                        buf.skip();
                        int warnings;
                        int serverStatus;
                        if (!this.context.isEofDeprecated()) {
                            warnings = buf.readUnsignedShort();
                            serverStatus = buf.readUnsignedShort();
                        }
                        else {
                            buf.readLongLengthEncodedNotNull();
                            buf.readLongLengthEncodedNotNull();
                            serverStatus = buf.readUnsignedShort();
                            warnings = buf.readUnsignedShort();
                        }
                        this.outputParameter = ((serverStatus & 0x1000) != 0x0);
                        this.context.setServerStatus(serverStatus);
                        this.context.setWarning(warnings);
                        this.loaded = true;
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    private void growDataArray() {
        final int newCapacity = Math.max(10, this.data.length + (this.data.length >> 1));
        final byte[][] newData = new byte[newCapacity][];
        System.arraycopy(this.data, 0, newData, 0, this.data.length);
        this.data = newData;
    }
    
    @Override
    public abstract boolean next() throws SQLException;
    
    public abstract boolean streaming();
    
    public abstract boolean isBulkResult();
    
    public abstract void fetchRemaining() throws SQLException;
    
    public boolean loaded() {
        return this.loaded;
    }
    
    public boolean isOutputParameter() {
        return this.outputParameter;
    }
    
    @Override
    public void close() throws SQLException {
        if (!this.loaded) {
            try {
                this.skipRemaining();
            }
            catch (final IOException ioe) {
                throw this.exceptionFactory.create("Error while streaming resultSet data", "08000", ioe);
            }
        }
        this.closed = true;
        if (this.closeOnCompletion && (this.context.getServerStatus() & 0x8) == 0x0) {
            this.statement.close();
        }
    }
    
    public void closeFromStmtClose(final ClosableLock lock) throws SQLException {
        try (final ClosableLock ignore = lock.closeableLock()) {
            this.fetchRemaining();
            this.closed = true;
        }
    }
    
    public void abort() {
        this.closed = true;
    }
    
    protected byte[] getCurrentRowData() {
        return this.data[0];
    }
    
    protected void addRowData(final byte[] buf) {
        if (this.dataSize + 1 > this.data.length) {
            this.growDataArray();
        }
        this.data[this.dataSize++] = buf;
    }
    
    protected void updateRowData(final byte[] rawData) {
        this.data[this.rowPointer] = rawData;
        if (rawData == null) {
            this.setNullRowBuf();
        }
        else {
            this.setRow(rawData);
            this.fieldIndex.set(-1);
        }
    }
    
    private void checkIndex(final int index) throws SQLException {
        if (index < 1 || index > this.maxIndex) {
            throw new SQLException(String.format("Wrong index position. Is %s but must be in 1-%s range", index, this.maxIndex));
        }
        if (this.rowBuf.buf == null) {
            throw new SQLDataException("wrong row position", "22023");
        }
    }
    
    @Override
    public boolean wasNull() {
        return this.rowDecoder.wasNull(this.nullBitmap, this.fieldIndex, this.fieldLength);
    }
    
    @Override
    public String getString(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decodeString(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength, this.context);
    }
    
    @Override
    public boolean getBoolean(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        return this.fieldLength.get() != -1 && this.rowDecoder.decodeBoolean(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength);
    }
    
    @Override
    public byte getByte(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return 0;
        }
        return this.rowDecoder.decodeByte(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength);
    }
    
    @Override
    public short getShort(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return 0;
        }
        return this.rowDecoder.decodeShort(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength);
    }
    
    @Override
    public int getInt(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return 0;
        }
        return this.rowDecoder.decodeInt(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength);
    }
    
    @Override
    public long getLong(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return 0L;
        }
        return this.rowDecoder.decodeLong(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength);
    }
    
    public BigInteger getBigInteger(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<BigInteger>)BigIntegerCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    public BigInteger getBigInteger(final String columnLabel) throws SQLException {
        return this.getBigInteger(this.findColumn(columnLabel));
    }
    
    @Override
    public float getFloat(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return 0.0f;
        }
        return this.rowDecoder.decodeFloat(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength);
    }
    
    @Override
    public double getDouble(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return 0.0;
        }
        return this.rowDecoder.decodeDouble(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength);
    }
    
    @Deprecated
    @Override
    public BigDecimal getBigDecimal(final int columnIndex, final int scale) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        final BigDecimal d = this.rowDecoder.decode((Codec<BigDecimal>)BigDecimalCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
        if (d == null) {
            return null;
        }
        return d.setScale(scale, RoundingMode.HALF_DOWN);
    }
    
    @Override
    public byte[] getBytes(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<byte[]>)ByteArrayCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Override
    public Date getDate(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decodeDate(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength, null, this.context);
    }
    
    @Override
    public Time getTime(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decodeTime(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength, null, this.context);
    }
    
    @Override
    public Timestamp getTimestamp(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decodeTimestamp(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength, null, this.context);
    }
    
    @Override
    public InputStream getAsciiStream(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<InputStream>)StreamCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Deprecated
    @Override
    public InputStream getUnicodeStream(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<InputStream>)StreamCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Override
    public InputStream getBinaryStream(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<InputStream>)StreamCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Override
    public String getString(final String columnLabel) throws SQLException {
        return this.getString(this.findColumn(columnLabel));
    }
    
    @Override
    public boolean getBoolean(final String columnLabel) throws SQLException {
        return this.getBoolean(this.findColumn(columnLabel));
    }
    
    @Override
    public byte getByte(final String columnLabel) throws SQLException {
        return this.getByte(this.findColumn(columnLabel));
    }
    
    @Override
    public short getShort(final String columnLabel) throws SQLException {
        return this.getShort(this.findColumn(columnLabel));
    }
    
    @Override
    public int getInt(final String columnLabel) throws SQLException {
        return this.getInt(this.findColumn(columnLabel));
    }
    
    @Override
    public long getLong(final String columnLabel) throws SQLException {
        return this.getLong(this.findColumn(columnLabel));
    }
    
    @Override
    public float getFloat(final String columnLabel) throws SQLException {
        return this.getFloat(this.findColumn(columnLabel));
    }
    
    @Override
    public double getDouble(final String columnLabel) throws SQLException {
        return this.getDouble(this.findColumn(columnLabel));
    }
    
    @Deprecated
    @Override
    public BigDecimal getBigDecimal(final String columnLabel, final int scale) throws SQLException {
        return this.getBigDecimal(this.findColumn(columnLabel), scale);
    }
    
    @Override
    public byte[] getBytes(final String columnLabel) throws SQLException {
        return this.getBytes(this.findColumn(columnLabel));
    }
    
    @Override
    public Date getDate(final String columnLabel) throws SQLException {
        return this.getDate(this.findColumn(columnLabel));
    }
    
    @Override
    public Time getTime(final String columnLabel) throws SQLException {
        return this.getTime(this.findColumn(columnLabel));
    }
    
    @Override
    public Timestamp getTimestamp(final String columnLabel) throws SQLException {
        return this.getTimestamp(this.findColumn(columnLabel));
    }
    
    @Override
    public InputStream getAsciiStream(final String columnLabel) throws SQLException {
        return this.getAsciiStream(this.findColumn(columnLabel));
    }
    
    @Deprecated
    @Override
    public InputStream getUnicodeStream(final String columnLabel) throws SQLException {
        return this.getUnicodeStream(this.findColumn(columnLabel));
    }
    
    @Override
    public InputStream getBinaryStream(final String columnLabel) throws SQLException {
        return this.getBinaryStream(this.findColumn(columnLabel));
    }
    
    @Override
    public SQLWarning getWarnings() throws SQLException {
        if (this.statement == null) {
            return null;
        }
        return this.statement.getWarnings();
    }
    
    @Override
    public void clearWarnings() throws SQLException {
        if (this.statement != null) {
            this.statement.clearWarnings();
        }
    }
    
    @Override
    public String getCursorName() throws SQLException {
        throw this.exceptionFactory.notSupported("Cursors are not supported");
    }
    
    @Override
    public ResultSetMetaData getMetaData() {
        return new ResultSetMetaData(this.exceptionFactory, this.metadataList, this.context.getConf(), this.forceAlias);
    }
    
    @Override
    public Object getObject(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.defaultDecode(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength, this.context);
    }
    
    @Override
    public Object getObject(final String columnLabel) throws SQLException {
        return this.getObject(this.findColumn(columnLabel));
    }
    
    @Override
    public java.io.Reader getCharacterStream(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<java.io.Reader>)ReaderCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Override
    public java.io.Reader getCharacterStream(final String columnLabel) throws SQLException {
        return this.getCharacterStream(this.findColumn(columnLabel));
    }
    
    @Override
    public BigDecimal getBigDecimal(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<BigDecimal>)BigDecimalCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Override
    public BigDecimal getBigDecimal(final String columnLabel) throws SQLException {
        return this.getBigDecimal(this.findColumn(columnLabel));
    }
    
    protected void checkClose() throws SQLException {
        if (this.closed) {
            throw this.exceptionFactory.create("Operation not permit on a closed resultSet", "HY000");
        }
    }
    
    protected void checkNotForwardOnly() throws SQLException {
        if (this.resultSetType == 1003) {
            throw this.exceptionFactory.create("Operation not permit on TYPE_FORWARD_ONLY resultSet", "HY000");
        }
    }
    
    @Override
    public boolean isBeforeFirst() throws SQLException {
        this.checkClose();
        return this.rowPointer == -1 && this.dataSize > 0;
    }
    
    @Override
    public abstract boolean isAfterLast() throws SQLException;
    
    @Override
    public abstract boolean isFirst() throws SQLException;
    
    @Override
    public abstract boolean isLast() throws SQLException;
    
    @Override
    public abstract void beforeFirst() throws SQLException;
    
    @Override
    public abstract void afterLast() throws SQLException;
    
    @Override
    public abstract boolean first() throws SQLException;
    
    @Override
    public abstract boolean last() throws SQLException;
    
    @Override
    public abstract int getRow() throws SQLException;
    
    public void setRow(final byte[] row) {
        this.rowBuf.buf(row, row.length, 0);
        this.fieldIndex.set(-1);
    }
    
    @Override
    public abstract boolean absolute(final int p0) throws SQLException;
    
    @Override
    public abstract boolean relative(final int p0) throws SQLException;
    
    @Override
    public abstract boolean previous() throws SQLException;
    
    @Override
    public int getFetchDirection() {
        return 1002;
    }
    
    @Override
    public void setFetchDirection(final int direction) throws SQLException {
        if (direction == 1001) {
            throw this.exceptionFactory.create("Invalid operation. Allowed direction are ResultSet.FETCH_FORWARD and ResultSet.FETCH_UNKNOWN");
        }
    }
    
    @Override
    public int getType() {
        return this.resultSetType;
    }
    
    @Override
    public int getConcurrency() {
        return 1007;
    }
    
    @Override
    public boolean rowUpdated() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public boolean rowInserted() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public boolean rowDeleted() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNull(final int columnIndex) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBoolean(final int columnIndex, final boolean x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateByte(final int columnIndex, final byte x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateShort(final int columnIndex, final short x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateInt(final int columnIndex, final int x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateLong(final int columnIndex, final long x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateFloat(final int columnIndex, final float x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateDouble(final int columnIndex, final double x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBigDecimal(final int columnIndex, final BigDecimal x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateString(final int columnIndex, final String x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBytes(final int columnIndex, final byte[] x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateDate(final int columnIndex, final Date x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateTime(final int columnIndex, final Time x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateTimestamp(final int columnIndex, final Timestamp x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateAsciiStream(final int columnIndex, final InputStream x, final int length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBinaryStream(final int columnIndex, final InputStream x, final int length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateCharacterStream(final int columnIndex, final java.io.Reader x, final int length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateObject(final int columnIndex, final Object x, final int scaleOrLength) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateObject(final int columnIndex, final Object x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNull(final String columnLabel) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBoolean(final String columnLabel, final boolean x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateByte(final String columnLabel, final byte x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateShort(final String columnLabel, final short x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateInt(final String columnLabel, final int x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateLong(final String columnLabel, final long x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateFloat(final String columnLabel, final float x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateDouble(final String columnLabel, final double x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBigDecimal(final String columnLabel, final BigDecimal x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateString(final String columnLabel, final String x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBytes(final String columnLabel, final byte[] x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateDate(final String columnLabel, final Date x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateTime(final String columnLabel, final Time x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateTimestamp(final String columnLabel, final Timestamp x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateAsciiStream(final String columnLabel, final InputStream x, final int length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBinaryStream(final String columnLabel, final InputStream x, final int length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateCharacterStream(final String columnLabel, final java.io.Reader reader, final int length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateObject(final String columnLabel, final Object x, final int scaleOrLength) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateObject(final String columnLabel, final Object x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void insertRow() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateRow() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void deleteRow() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void refreshRow() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void cancelRowUpdates() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void moveToInsertRow() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void moveToCurrentRow() throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public Statement getStatement() {
        return this.statement;
    }
    
    public void setStatement(final Statement stmt) {
        this.statement = stmt;
    }
    
    @Override
    public Object getObject(final int columnIndex, final Map<String, Class<?>> map) throws SQLException {
        if (map == null || map.isEmpty()) {
            return this.getObject(columnIndex);
        }
        throw this.exceptionFactory.notSupported("Method ResultSet.getObject(int columnIndex, Map<String, Class<?>> map) not supported for non empty map");
    }
    
    @Override
    public Ref getRef(final int columnIndex) throws SQLException {
        throw this.exceptionFactory.notSupported("Method ResultSet.getRef not supported");
    }
    
    @Override
    public Blob getBlob(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<Blob>)BlobCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Override
    public Clob getClob(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<Clob>)ClobCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Override
    public Array getArray(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        final float[] val = this.rowDecoder.decode((Codec<float[]>)FloatArrayCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
        return new FloatArray(val, this.context);
    }
    
    @Override
    public Object getObject(final String columnLabel, final Map<String, Class<?>> map) throws SQLException {
        if (map == null || map.isEmpty()) {
            return this.getObject(columnLabel);
        }
        throw this.exceptionFactory.notSupported("Method ResultSet.getObject(String columnLabel, Map<String, Class<?>> map) not supported");
    }
    
    @Override
    public Ref getRef(final String columnLabel) throws SQLException {
        throw this.exceptionFactory.notSupported("Method ResultSet.getRef not supported");
    }
    
    @Override
    public Blob getBlob(final String columnLabel) throws SQLException {
        return this.getBlob(this.findColumn(columnLabel));
    }
    
    @Override
    public Clob getClob(final String columnLabel) throws SQLException {
        return this.getClob(this.findColumn(columnLabel));
    }
    
    @Override
    public Array getArray(final String columnLabel) throws SQLException {
        return this.getArray(this.findColumn(columnLabel));
    }
    
    @Override
    public Date getDate(final int columnIndex, final Calendar cal) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decodeDate(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength, cal, this.context);
    }
    
    @Override
    public Date getDate(final String columnLabel, final Calendar cal) throws SQLException {
        return this.getDate(this.findColumn(columnLabel), cal);
    }
    
    @Override
    public Time getTime(final int columnIndex, final Calendar cal) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decodeTime(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength, cal, this.context);
    }
    
    @Override
    public Time getTime(final String columnLabel, final Calendar cal) throws SQLException {
        return this.getTime(this.findColumn(columnLabel), cal);
    }
    
    @Override
    public Timestamp getTimestamp(final int columnIndex, final Calendar cal) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decodeTimestamp(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength, cal, this.context);
    }
    
    @Override
    public Timestamp getTimestamp(final String columnLabel, final Calendar cal) throws SQLException {
        return this.getTimestamp(this.findColumn(columnLabel), cal);
    }
    
    @Override
    public URL getURL(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        final String s = this.rowDecoder.decode((Codec<String>)StringCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
        if (s == null) {
            return null;
        }
        try {
            return new URI(s).toURL();
        }
        catch (final Exception e) {
            throw this.exceptionFactory.create(String.format("Could not parse '%s' as URL", s));
        }
    }
    
    @Override
    public URL getURL(final String columnLabel) throws SQLException {
        return this.getURL(this.findColumn(columnLabel));
    }
    
    @Override
    public void updateRef(final int columnIndex, final Ref x) throws SQLException {
        throw this.exceptionFactory.notSupported("Method ResultSet.updateRef not supported");
    }
    
    @Override
    public void updateRef(final String columnLabel, final Ref x) throws SQLException {
        throw this.exceptionFactory.notSupported("Method ResultSet.updateRef not supported");
    }
    
    @Override
    public void updateBlob(final int columnIndex, final Blob x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBlob(final String columnLabel, final Blob x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateClob(final int columnIndex, final Clob x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateClob(final String columnLabel, final Clob x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateArray(final int columnIndex, final Array x) throws SQLException {
        throw this.exceptionFactory.notSupported("Array are not supported");
    }
    
    @Override
    public void updateArray(final String columnLabel, final Array x) throws SQLException {
        this.updateArray(this.findColumn(columnLabel), x);
    }
    
    @Override
    public RowId getRowId(final int columnIndex) throws SQLException {
        throw this.exceptionFactory.notSupported("RowId are not supported");
    }
    
    @Override
    public RowId getRowId(final String columnLabel) throws SQLException {
        throw this.exceptionFactory.notSupported("RowId are not supported");
    }
    
    @Override
    public void updateRowId(final int columnIndex, final RowId x) throws SQLException {
        throw this.exceptionFactory.notSupported("RowId are not supported");
    }
    
    @Override
    public void updateRowId(final String columnLabel, final RowId x) throws SQLException {
        throw this.exceptionFactory.notSupported("RowId are not supported");
    }
    
    @Override
    public int getHoldability() {
        return 1;
    }
    
    @Override
    public boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public void updateNString(final int columnIndex, final String nString) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNString(final String columnLabel, final String nString) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNClob(final int columnIndex, final NClob nClob) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNClob(final String columnLabel, final NClob nClob) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public NClob getNClob(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<NClob>)ClobCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Override
    public NClob getNClob(final String columnLabel) throws SQLException {
        return this.getNClob(this.findColumn(columnLabel));
    }
    
    @Override
    public SQLXML getSQLXML(final int columnIndex) throws SQLException {
        throw this.exceptionFactory.notSupported("Method ResultSet.getSQLXML not supported");
    }
    
    @Override
    public SQLXML getSQLXML(final String columnLabel) throws SQLException {
        throw this.exceptionFactory.notSupported("Method ResultSet.getSQLXML not supported");
    }
    
    @Override
    public void updateSQLXML(final int columnIndex, final SQLXML xmlObject) throws SQLException {
        throw this.exceptionFactory.notSupported("Method ResultSet.updateSQLXML not supported");
    }
    
    @Override
    public void updateSQLXML(final String columnLabel, final SQLXML xmlObject) throws SQLException {
        throw this.exceptionFactory.notSupported("Method ResultSet.updateSQLXML not supported");
    }
    
    @Override
    public String getNString(final int columnIndex) throws SQLException {
        return this.getString(columnIndex);
    }
    
    @Override
    public String getNString(final String columnLabel) throws SQLException {
        return this.getString(columnLabel);
    }
    
    @Override
    public java.io.Reader getNCharacterStream(final int columnIndex) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.fieldLength.get() == -1) {
            return null;
        }
        return this.rowDecoder.decode((Codec<java.io.Reader>)ReaderCodec.INSTANCE, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
    }
    
    @Override
    public java.io.Reader getNCharacterStream(final String columnLabel) throws SQLException {
        return this.getNCharacterStream(this.findColumn(columnLabel));
    }
    
    @Override
    public void updateNCharacterStream(final int columnIndex, final java.io.Reader x, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNCharacterStream(final String columnLabel, final java.io.Reader reader, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateAsciiStream(final int columnIndex, final InputStream x, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBinaryStream(final int columnIndex, final InputStream x, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateCharacterStream(final int columnIndex, final java.io.Reader x, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateAsciiStream(final String columnLabel, final InputStream x, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBinaryStream(final String columnLabel, final InputStream x, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateCharacterStream(final String columnLabel, final java.io.Reader reader, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBlob(final int columnIndex, final InputStream inputStream, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBlob(final String columnLabel, final InputStream inputStream, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateClob(final int columnIndex, final java.io.Reader reader, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateClob(final String columnLabel, final java.io.Reader reader, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNClob(final int columnIndex, final java.io.Reader reader, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNClob(final String columnLabel, final java.io.Reader reader, final long length) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNCharacterStream(final int columnIndex, final java.io.Reader x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNCharacterStream(final String columnLabel, final java.io.Reader reader) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateAsciiStream(final int columnIndex, final InputStream x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBinaryStream(final int columnIndex, final InputStream x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateCharacterStream(final int columnIndex, final java.io.Reader x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateAsciiStream(final String columnLabel, final InputStream x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBinaryStream(final String columnLabel, final InputStream x) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateCharacterStream(final String columnLabel, final java.io.Reader reader) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBlob(final int columnIndex, final InputStream inputStream) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateBlob(final String columnLabel, final InputStream inputStream) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateClob(final int columnIndex, final java.io.Reader reader) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateClob(final String columnLabel, final java.io.Reader reader) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNClob(final int columnIndex, final java.io.Reader reader) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateNClob(final String columnLabel, final java.io.Reader reader) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public <T> T getObject(final int columnIndex, final Class<T> type) throws SQLException {
        this.checkIndex(columnIndex);
        this.fieldLength.set(this.rowDecoder.setPosition(columnIndex - 1, this.fieldIndex, this.maxIndex, this.rowBuf, this.nullBitmap, this.metadataList));
        if (this.wasNull()) {
            if (type.isPrimitive()) {
                throw new SQLException(String.format("Cannot return null for primitive %s", type.getName()));
            }
            return null;
        }
        else {
            final ColumnDecoder column = this.metadataList[columnIndex - 1];
            if (Object.class.equals(type) || type == null) {
                return (T)this.rowDecoder.defaultDecode(this.metadataList, this.fieldIndex, this.rowBuf, this.fieldLength, this.context);
            }
            final Configuration conf = this.context.getConf();
            for (final Codec<?> codec : conf.codecs()) {
                if (codec.canDecode(column, type)) {
                    return this.rowDecoder.decode(codec, null, this.rowBuf, this.fieldLength, this.metadataList, this.fieldIndex, this.context);
                }
            }
            this.rowBuf.skip(this.fieldLength.get());
            throw new SQLException(String.format("Type %s not supported type for %s type", type, column.getType().name()));
        }
    }
    
    @Override
    public <T> T getObject(final String columnLabel, final Class<T> type) throws SQLException {
        return this.getObject(this.findColumn(columnLabel), type);
    }
    
    @Override
    public <T> T unwrap(final Class<T> iface) throws SQLException {
        if (this.isWrapperFor(iface)) {
            return iface.cast(this);
        }
        throw new SQLException("The receiver is not a wrapper for " + iface.getName());
    }
    
    @Override
    public boolean isWrapperFor(final Class<?> iface) {
        return iface.isInstance(this);
    }
    
    @Override
    public void updateObject(final int columnIndex, final Object x, final SQLType targetSqlType, final int scaleOrLength) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateObject(final String columnLabel, final Object x, final SQLType targetSqlType, final int scaleOrLength) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateObject(final int columnIndex, final Object x, final SQLType targetSqlType) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    @Override
    public void updateObject(final String columnLabel, final Object x, final SQLType targetSqlType) throws SQLException {
        throw this.exceptionFactory.notSupported("Not supported when using CONCUR_READ_ONLY concurrency");
    }
    
    protected void setNullRowBuf() {
        this.rowBuf.buf(null, 0, 0);
    }
    
    @Override
    public int findColumn(final String label) throws SQLException {
        if (label == null) {
            throw new SQLException("null is not a valid label value");
        }
        if (this.mapper == null) {
            this.mapper = new HashMap<String, Integer>();
            for (int i = 0; i < this.maxIndex; ++i) {
                final Column ci = this.metadataList[i];
                String columnAlias = ci.getColumnAlias();
                if (columnAlias != null) {
                    columnAlias = columnAlias.toLowerCase(Locale.ROOT);
                    this.mapper.putIfAbsent(columnAlias, i + 1);
                    final String tableAlias = ci.getTableAlias();
                    final String tableLabel = (tableAlias != null) ? tableAlias : ci.getTable();
                    this.mapper.putIfAbsent(tableLabel.toLowerCase(Locale.ROOT) + "." + columnAlias, i + 1);
                }
            }
        }
        final Integer ind = this.mapper.get(label.toLowerCase(Locale.ROOT));
        if (ind == null) {
            final String keys = Arrays.toString(this.mapper.keySet().toArray(new String[0]));
            throw new SQLException(String.format("Unknown label '%s'. Possible value %s", label, keys));
        }
        return ind;
    }
    
    @Override
    public int getFetchSize() throws SQLException {
        return this.fetchSize;
    }
    
    @Override
    public void setFetchSize(final int fetchSize) throws SQLException {
        if (fetchSize < 0) {
            throw this.exceptionFactory.create(String.format("invalid fetch size %s", fetchSize));
        }
        this.fetchSize = fetchSize;
    }
    
    static {
        BINARY_ROW_DECODER = new BinaryRowDecoder();
        TEXT_ROW_DECODER = new TextRowDecoder();
    }
}
