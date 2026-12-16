// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.security.SHA256;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.util.NetUtils;
import ru.elementcraft.commons.__libraries__.h2.api.IntervalQualifier;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.store.DataReader;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataFetchOnDemand;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobData;
import ru.elementcraft.commons.__libraries__.h2.store.Data;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataDatabase;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import java.io.DataOutputStream;
import java.io.DataInputStream;
import java.net.Socket;

public final class Transfer
{
    private static final int BUFFER_SIZE = 65536;
    private static final int LOB_MAGIC = 4660;
    private static final int LOB_MAC_SALT_LENGTH = 16;
    private static final int NULL = 0;
    private static final int BOOLEAN = 1;
    private static final int TINYINT = 2;
    private static final int SMALLINT = 3;
    private static final int INTEGER = 4;
    private static final int BIGINT = 5;
    private static final int NUMERIC = 6;
    private static final int DOUBLE = 7;
    private static final int REAL = 8;
    private static final int TIME = 9;
    private static final int DATE = 10;
    private static final int TIMESTAMP = 11;
    private static final int VARBINARY = 12;
    private static final int VARCHAR = 13;
    private static final int VARCHAR_IGNORECASE = 14;
    private static final int BLOB = 15;
    private static final int CLOB = 16;
    private static final int ARRAY = 17;
    private static final int JAVA_OBJECT = 19;
    private static final int UUID = 20;
    private static final int CHAR = 21;
    private static final int GEOMETRY = 22;
    private static final int TIMESTAMP_TZ = 24;
    private static final int ENUM = 25;
    private static final int INTERVAL = 26;
    private static final int ROW = 27;
    private static final int JSON = 28;
    private static final int TIME_TZ = 29;
    private static final int BINARY = 30;
    private static final int DECFLOAT = 31;
    private static final int[] VALUE_TO_TI;
    private static final int[] TI_TO_VALUE;
    private Socket socket;
    private DataInputStream in;
    private DataOutputStream out;
    private Session session;
    private boolean ssl;
    private int version;
    private byte[] lobMacSalt;
    
    private static void addType(final int n, final int n2) {
        Transfer.VALUE_TO_TI[n2 + 1] = n;
        Transfer.TI_TO_VALUE[n + 1] = n2;
    }
    
    public Transfer(final Session session, final Socket socket) {
        this.session = session;
        this.socket = socket;
    }
    
    public synchronized void init() throws IOException {
        if (this.socket != null) {
            this.in = new DataInputStream(new BufferedInputStream(this.socket.getInputStream(), 65536));
            this.out = new DataOutputStream(new BufferedOutputStream(this.socket.getOutputStream(), 65536));
        }
    }
    
    public void flush() throws IOException {
        this.out.flush();
    }
    
    public Transfer writeBoolean(final boolean b) throws IOException {
        this.out.writeByte((byte)(byte)(b ? 1 : 0));
        return this;
    }
    
    public boolean readBoolean() throws IOException {
        return this.in.readByte() != 0;
    }
    
    public Transfer writeByte(final byte v) throws IOException {
        this.out.writeByte(v);
        return this;
    }
    
    public byte readByte() throws IOException {
        return this.in.readByte();
    }
    
    private Transfer writeShort(final short v) throws IOException {
        this.out.writeShort(v);
        return this;
    }
    
    private short readShort() throws IOException {
        return this.in.readShort();
    }
    
    public Transfer writeInt(final int v) throws IOException {
        this.out.writeInt(v);
        return this;
    }
    
    public int readInt() throws IOException {
        return this.in.readInt();
    }
    
    public Transfer writeLong(final long v) throws IOException {
        this.out.writeLong(v);
        return this;
    }
    
    public long readLong() throws IOException {
        return this.in.readLong();
    }
    
    private Transfer writeDouble(final double v) throws IOException {
        this.out.writeDouble(v);
        return this;
    }
    
    private Transfer writeFloat(final float v) throws IOException {
        this.out.writeFloat(v);
        return this;
    }
    
    private double readDouble() throws IOException {
        return this.in.readDouble();
    }
    
    private float readFloat() throws IOException {
        return this.in.readFloat();
    }
    
    public Transfer writeString(final String s) throws IOException {
        if (s == null) {
            this.out.writeInt(-1);
        }
        else {
            this.out.writeInt(s.length());
            this.out.writeChars(s);
        }
        return this;
    }
    
    public String readString() throws IOException {
        final int int1 = this.in.readInt();
        if (int1 == -1) {
            return null;
        }
        final StringBuilder sb = new StringBuilder(int1);
        for (int i = 0; i < int1; ++i) {
            sb.append(this.in.readChar());
        }
        return StringUtils.cache(sb.toString());
    }
    
    public Transfer writeBytes(final byte[] b) throws IOException {
        if (b == null) {
            this.writeInt(-1);
        }
        else {
            this.writeInt(b.length);
            this.out.write(b);
        }
        return this;
    }
    
    public Transfer writeBytes(final byte[] b, final int off, final int len) throws IOException {
        this.out.write(b, off, len);
        return this;
    }
    
    public byte[] readBytes() throws IOException {
        final int int1 = this.readInt();
        if (int1 == -1) {
            return null;
        }
        final byte[] bytes = Utils.newBytes(int1);
        this.in.readFully(bytes);
        return bytes;
    }
    
    public void readBytes(final byte[] b, final int off, final int len) throws IOException {
        this.in.readFully(b, off, len);
    }
    
    public synchronized void close() {
        if (this.socket != null) {
            try {
                if (this.out != null) {
                    this.out.flush();
                }
                this.socket.close();
            }
            catch (final IOException ex) {
                DbException.traceThrowable(ex);
            }
            finally {
                this.socket = null;
            }
        }
    }
    
    public Transfer writeTypeInfo(final TypeInfo typeInfo) throws IOException {
        if (this.version >= 20) {
            this.writeTypeInfo20(typeInfo);
        }
        else {
            this.writeTypeInfo19(typeInfo);
        }
        return this;
    }
    
    private void writeTypeInfo20(final TypeInfo typeInfo) throws IOException {
        final int valueType = typeInfo.getValueType();
        this.writeInt(Transfer.VALUE_TO_TI[valueType + 1]);
        switch (valueType) {
            case -1:
            case 0:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 17:
            case 39: {
                break;
            }
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 16:
            case 35:
            case 38: {
                this.writeInt((int)typeInfo.getDeclaredPrecision());
                break;
            }
            case 3:
            case 7: {
                this.writeLong(typeInfo.getDeclaredPrecision());
                break;
            }
            case 13: {
                this.writeInt((int)typeInfo.getDeclaredPrecision());
                this.writeInt(typeInfo.getDeclaredScale());
                this.writeBoolean(typeInfo.getExtTypeInfo() != null);
                break;
            }
            case 14:
            case 15:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 29:
            case 30:
            case 32: {
                this.writeBytePrecisionWithDefault(typeInfo.getDeclaredPrecision());
                break;
            }
            case 18:
            case 19:
            case 20:
            case 21: {
                this.writeByteScaleWithDefault(typeInfo.getDeclaredScale());
                break;
            }
            case 27:
            case 31:
            case 33:
            case 34: {
                this.writeBytePrecisionWithDefault(typeInfo.getDeclaredPrecision());
                this.writeByteScaleWithDefault(typeInfo.getDeclaredScale());
                break;
            }
            case 36: {
                this.writeTypeInfoEnum(typeInfo);
                break;
            }
            case 37: {
                this.writeTypeInfoGeometry(typeInfo);
                break;
            }
            case 40: {
                this.writeInt((int)typeInfo.getDeclaredPrecision());
                this.writeTypeInfo((TypeInfo)typeInfo.getExtTypeInfo());
                break;
            }
            case 41: {
                this.writeTypeInfoRow(typeInfo);
                break;
            }
            default: {
                throw DbException.getUnsupportedException("value type " + valueType);
            }
        }
    }
    
    private void writeBytePrecisionWithDefault(final long n) throws IOException {
        this.writeByte((byte)((n >= 0L) ? ((byte)n) : -1));
    }
    
    private void writeByteScaleWithDefault(final int n) throws IOException {
        this.writeByte((byte)((n >= 0) ? ((byte)n) : -1));
    }
    
    private void writeTypeInfoEnum(final TypeInfo typeInfo) throws IOException {
        final ExtTypeInfoEnum extTypeInfoEnum = (ExtTypeInfoEnum)typeInfo.getExtTypeInfo();
        if (extTypeInfoEnum != null) {
            final int count = extTypeInfoEnum.getCount();
            this.writeInt(count);
            for (int i = 0; i < count; ++i) {
                this.writeString(extTypeInfoEnum.getEnumerator(i));
            }
        }
        else {
            this.writeInt(0);
        }
    }
    
    private void writeTypeInfoGeometry(final TypeInfo typeInfo) throws IOException {
        final ExtTypeInfoGeometry extTypeInfoGeometry = (ExtTypeInfoGeometry)typeInfo.getExtTypeInfo();
        if (extTypeInfoGeometry == null) {
            this.writeByte((byte)0);
        }
        else {
            final int type = extTypeInfoGeometry.getType();
            final Integer srid = extTypeInfoGeometry.getSrid();
            if (type == 0) {
                if (srid == null) {
                    this.writeByte((byte)0);
                }
                else {
                    this.writeByte((byte)2);
                    this.writeInt(srid);
                }
            }
            else if (srid == null) {
                this.writeByte((byte)1);
                this.writeShort((short)type);
            }
            else {
                this.writeByte((byte)3);
                this.writeShort((short)type);
                this.writeInt(srid);
            }
        }
    }
    
    private void writeTypeInfoRow(final TypeInfo typeInfo) throws IOException {
        final Set<Map.Entry<String, TypeInfo>> fields = ((ExtTypeInfoRow)typeInfo.getExtTypeInfo()).getFields();
        this.writeInt(fields.size());
        for (final Map.Entry entry : fields) {
            this.writeString((String)entry.getKey()).writeTypeInfo((TypeInfo)entry.getValue());
        }
    }
    
    private void writeTypeInfo19(final TypeInfo typeInfo) throws IOException {
        int valueType = typeInfo.getValueType();
        switch (valueType) {
            case 5: {
                valueType = 6;
                break;
            }
            case 16: {
                valueType = 13;
                break;
            }
        }
        this.writeInt(Transfer.VALUE_TO_TI[valueType + 1]).writeLong(typeInfo.getPrecision()).writeInt(typeInfo.getScale());
    }
    
    public TypeInfo readTypeInfo() throws IOException {
        if (this.version >= 20) {
            return this.readTypeInfo20();
        }
        return this.readTypeInfo19();
    }
    
    private TypeInfo readTypeInfo20() throws IOException {
        final int i = Transfer.TI_TO_VALUE[this.readInt() + 1];
        long long1 = -1L;
        int n = -1;
        ExtTypeInfo extTypeInfo = null;
        switch (i) {
            case -1:
            case 0:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 17:
            case 39: {
                break;
            }
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 16:
            case 35:
            case 38: {
                long1 = this.readInt();
                break;
            }
            case 3:
            case 7: {
                long1 = this.readLong();
                break;
            }
            case 13: {
                long1 = this.readInt();
                n = this.readInt();
                if (this.readBoolean()) {
                    extTypeInfo = ExtTypeInfoNumeric.DECIMAL;
                    break;
                }
                break;
            }
            case 14:
            case 15:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 29:
            case 30:
            case 32: {
                long1 = this.readByte();
                break;
            }
            case 18:
            case 19:
            case 20:
            case 21: {
                n = this.readByte();
                break;
            }
            case 27:
            case 31:
            case 33:
            case 34: {
                long1 = this.readByte();
                n = this.readByte();
                break;
            }
            case 36: {
                extTypeInfo = this.readTypeInfoEnum();
                break;
            }
            case 37: {
                extTypeInfo = this.readTypeInfoGeometry();
                break;
            }
            case 40: {
                long1 = this.readInt();
                extTypeInfo = this.readTypeInfo();
                break;
            }
            case 41: {
                extTypeInfo = this.readTypeInfoRow();
                break;
            }
            default: {
                throw DbException.getUnsupportedException("value type " + i);
            }
        }
        return TypeInfo.getTypeInfo(i, long1, n, extTypeInfo);
    }
    
    private ExtTypeInfo readTypeInfoEnum() throws IOException {
        final int int1 = this.readInt();
        ExtTypeInfoEnum extTypeInfoEnum;
        if (int1 > 0) {
            final String[] array = new String[int1];
            for (int i = 0; i < int1; ++i) {
                array[i] = this.readString();
            }
            extTypeInfoEnum = new ExtTypeInfoEnum(array);
        }
        else {
            extTypeInfoEnum = null;
        }
        return extTypeInfoEnum;
    }
    
    private ExtTypeInfo readTypeInfoGeometry() throws IOException {
        final byte byte1 = this.readByte();
        ExtTypeInfo extTypeInfo = null;
        switch (byte1) {
            case 0: {
                extTypeInfo = null;
                break;
            }
            case 1: {
                extTypeInfo = new ExtTypeInfoGeometry(this.readShort(), null);
                break;
            }
            case 2: {
                extTypeInfo = new ExtTypeInfoGeometry(0, this.readInt());
                break;
            }
            case 3: {
                extTypeInfo = new ExtTypeInfoGeometry(this.readShort(), this.readInt());
                break;
            }
            default: {
                throw DbException.getUnsupportedException("GEOMETRY type encoding " + byte1);
            }
        }
        return extTypeInfo;
    }
    
    private ExtTypeInfo readTypeInfoRow() throws IOException {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < this.readInt(); ++i) {
            final String string = this.readString();
            if (linkedHashMap.putIfAbsent(string, this.readTypeInfo()) != null) {
                throw DbException.get(42121, string);
            }
        }
        return new ExtTypeInfoRow(linkedHashMap);
    }
    
    private TypeInfo readTypeInfo19() throws IOException {
        return TypeInfo.getTypeInfo(Transfer.TI_TO_VALUE[this.readInt() + 1], this.readLong(), this.readInt(), null);
    }
    
    public void writeValue(final Value value) throws IOException {
        final int valueType = value.getValueType();
        switch (valueType) {
            case 0: {
                this.writeInt(0);
                break;
            }
            case 5: {
                if (this.version >= 20) {
                    this.writeInt(30);
                    this.writeBytes(value.getBytesNoCopy());
                    break;
                }
            }
            case 6: {
                this.writeInt(12);
                this.writeBytes(value.getBytesNoCopy());
                break;
            }
            case 35: {
                this.writeInt(19);
                this.writeBytes(value.getBytesNoCopy());
                break;
            }
            case 39: {
                this.writeInt(20);
                final ValueUuid valueUuid = (ValueUuid)value;
                this.writeLong(valueUuid.getHigh());
                this.writeLong(valueUuid.getLow());
                break;
            }
            case 8: {
                this.writeInt(1);
                this.writeBoolean(value.getBoolean());
                break;
            }
            case 9: {
                this.writeInt(2);
                this.writeByte(value.getByte());
                break;
            }
            case 18: {
                this.writeInt(9);
                this.writeLong(((ValueTime)value).getNanos());
                break;
            }
            case 19: {
                final ValueTimeTimeZone valueTimeTimeZone = (ValueTimeTimeZone)value;
                if (this.version >= 19) {
                    this.writeInt(29);
                    this.writeLong(valueTimeTimeZone.getNanos());
                    this.writeInt(valueTimeTimeZone.getTimeZoneOffsetSeconds());
                    break;
                }
                this.writeInt(9);
                this.writeLong(DateTimeUtils.normalizeNanosOfDay(valueTimeTimeZone.getNanos() + (valueTimeTimeZone.getTimeZoneOffsetSeconds() - (this.session.isRemote() ? DateTimeUtils.currentTimestamp(DateTimeUtils.getTimeZone()) : this.session.currentTimestamp()).getTimeZoneOffsetSeconds()) * 86400000000000L));
                break;
            }
            case 17: {
                this.writeInt(10);
                this.writeLong(((ValueDate)value).getDateValue());
                break;
            }
            case 20: {
                this.writeInt(11);
                final ValueTimestamp valueTimestamp = (ValueTimestamp)value;
                this.writeLong(valueTimestamp.getDateValue());
                this.writeLong(valueTimestamp.getTimeNanos());
                break;
            }
            case 21: {
                this.writeInt(24);
                final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value;
                this.writeLong(valueTimestampTimeZone.getDateValue());
                this.writeLong(valueTimestampTimeZone.getTimeNanos());
                final int timeZoneOffsetSeconds = valueTimestampTimeZone.getTimeZoneOffsetSeconds();
                this.writeInt((this.version >= 19) ? timeZoneOffsetSeconds : (timeZoneOffsetSeconds / 60));
                break;
            }
            case 16: {
                if (this.version >= 20) {
                    this.writeInt(31);
                    this.writeString(value.getString());
                    break;
                }
            }
            case 13: {
                this.writeInt(6);
                this.writeString(value.getString());
                break;
            }
            case 15: {
                this.writeInt(7);
                this.writeDouble(value.getDouble());
                break;
            }
            case 14: {
                this.writeInt(8);
                this.writeFloat(value.getFloat());
                break;
            }
            case 11: {
                this.writeInt(4);
                this.writeInt(value.getInt());
                break;
            }
            case 12: {
                this.writeInt(5);
                this.writeLong(value.getLong());
                break;
            }
            case 10: {
                this.writeInt(3);
                if (this.version >= 20) {
                    this.writeShort(value.getShort());
                    break;
                }
                this.writeInt(value.getShort());
                break;
            }
            case 2: {
                this.writeInt(13);
                this.writeString(value.getString());
                break;
            }
            case 4: {
                this.writeInt(14);
                this.writeString(value.getString());
                break;
            }
            case 1: {
                this.writeInt(21);
                this.writeString(value.getString());
                break;
            }
            case 7: {
                this.writeInt(15);
                final ValueBlob valueBlob = (ValueBlob)value;
                final LobData lobData = valueBlob.getLobData();
                final long octetLength = valueBlob.octetLength();
                if (lobData instanceof LobDataDatabase) {
                    final LobDataDatabase lobDataDatabase = (LobDataDatabase)lobData;
                    this.writeLong(-1L);
                    this.writeInt(lobDataDatabase.getTableId());
                    this.writeLong(lobDataDatabase.getLobId());
                    this.writeBytes(this.calculateLobMac(lobDataDatabase.getLobId()));
                    this.writeLong(octetLength);
                    break;
                }
                if (octetLength < 0L) {
                    throw DbException.get(90067, "length=" + octetLength);
                }
                this.writeLong(octetLength);
                final long copyAndCloseInput = IOUtils.copyAndCloseInput(valueBlob.getInputStream(), this.out);
                if (copyAndCloseInput != octetLength) {
                    throw DbException.get(90067, "length:" + octetLength + " written:" + copyAndCloseInput);
                }
                this.writeInt(4660);
                break;
            }
            case 3: {
                this.writeInt(16);
                final ValueClob valueClob = (ValueClob)value;
                final LobData lobData2 = valueClob.getLobData();
                final long charLength = valueClob.charLength();
                if (lobData2 instanceof LobDataDatabase) {
                    final LobDataDatabase lobDataDatabase2 = (LobDataDatabase)lobData2;
                    this.writeLong(-1L);
                    this.writeInt(lobDataDatabase2.getTableId());
                    this.writeLong(lobDataDatabase2.getLobId());
                    this.writeBytes(this.calculateLobMac(lobDataDatabase2.getLobId()));
                    if (this.version >= 20) {
                        this.writeLong(valueClob.octetLength());
                    }
                    this.writeLong(charLength);
                    break;
                }
                if (charLength < 0L) {
                    throw DbException.get(90067, "length=" + charLength);
                }
                this.writeLong(charLength);
                Data.copyString(valueClob.getReader(), this.out);
                this.writeInt(4660);
                break;
            }
            case 40: {
                this.writeInt(17);
                final Value[] list = ((ValueArray)value).getList();
                this.writeInt(list.length);
                final Value[] array = list;
                for (int length = array.length, i = 0; i < length; ++i) {
                    this.writeValue(array[i]);
                }
                break;
            }
            case 41: {
                this.writeInt((this.version >= 18) ? 27 : 17);
                final Value[] list2 = ((ValueRow)value).getList();
                this.writeInt(list2.length);
                final Value[] array2 = list2;
                for (int length2 = array2.length, j = 0; j < length2; ++j) {
                    this.writeValue(array2[j]);
                }
                break;
            }
            case 36: {
                this.writeInt(25);
                this.writeInt(value.getInt());
                if (this.version < 20) {
                    this.writeString(value.getString());
                    break;
                }
                break;
            }
            case 37: {
                this.writeInt(22);
                this.writeBytes(value.getBytesNoCopy());
                break;
            }
            case 22:
            case 23:
            case 24:
            case 25:
            case 26: {
                if (this.version >= 18) {
                    final ValueInterval valueInterval = (ValueInterval)value;
                    int n = valueType - 22;
                    if (valueInterval.isNegative()) {
                        n ^= -1;
                    }
                    this.writeInt(26);
                    this.writeByte((byte)n);
                    this.writeLong(valueInterval.getLeading());
                    break;
                }
                this.writeInt(13);
                this.writeString(value.getString());
                break;
            }
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34: {
                if (this.version >= 18) {
                    final ValueInterval valueInterval2 = (ValueInterval)value;
                    int n2 = valueType - 22;
                    if (valueInterval2.isNegative()) {
                        n2 ^= -1;
                    }
                    this.writeInt(26);
                    this.writeByte((byte)n2);
                    this.writeLong(valueInterval2.getLeading());
                    this.writeLong(valueInterval2.getRemaining());
                    break;
                }
                this.writeInt(13);
                this.writeString(value.getString());
                break;
            }
            case 38: {
                this.writeInt(28);
                this.writeBytes(value.getBytesNoCopy());
                break;
            }
            default: {
                throw DbException.get(90067, "type=" + valueType);
            }
        }
    }
    
    public Value readValue(final TypeInfo typeInfo) throws IOException {
        final int int1 = this.readInt();
        switch (int1) {
            case 0: {
                return ValueNull.INSTANCE;
            }
            case 12: {
                return ValueVarbinary.getNoCopy(this.readBytes());
            }
            case 30: {
                return ValueBinary.getNoCopy(this.readBytes());
            }
            case 20: {
                return ValueUuid.get(this.readLong(), this.readLong());
            }
            case 19: {
                return ValueJavaObject.getNoCopy(this.readBytes());
            }
            case 1: {
                return ValueBoolean.get(this.readBoolean());
            }
            case 2: {
                return ValueTinyint.get(this.readByte());
            }
            case 10: {
                return ValueDate.fromDateValue(this.readLong());
            }
            case 9: {
                return ValueTime.fromNanos(this.readLong());
            }
            case 29: {
                return ValueTimeTimeZone.fromNanos(this.readLong(), this.readInt());
            }
            case 11: {
                return ValueTimestamp.fromDateValueAndNanos(this.readLong(), this.readLong());
            }
            case 24: {
                final long long1 = this.readLong();
                final long long2 = this.readLong();
                final int int2 = this.readInt();
                return ValueTimestampTimeZone.fromDateValueAndNanos(long1, long2, (this.version >= 19) ? int2 : (int2 * 60));
            }
            case 6: {
                return ValueNumeric.get(new BigDecimal(this.readString()));
            }
            case 7: {
                return ValueDouble.get(this.readDouble());
            }
            case 8: {
                return ValueReal.get(this.readFloat());
            }
            case 25: {
                final int int3 = this.readInt();
                if (this.version >= 20) {
                    return ((ExtTypeInfoEnum)typeInfo.getExtTypeInfo()).getValue(int3, this.session);
                }
                return ValueEnumBase.get(this.readString(), int3);
            }
            case 4: {
                return ValueInteger.get(this.readInt());
            }
            case 5: {
                return ValueBigint.get(this.readLong());
            }
            case 3: {
                if (this.version >= 20) {
                    return ValueSmallint.get(this.readShort());
                }
                return ValueSmallint.get((short)this.readInt());
            }
            case 13: {
                return ValueVarchar.get(this.readString());
            }
            case 14: {
                return ValueVarcharIgnoreCase.get(this.readString());
            }
            case 21: {
                return ValueChar.get(this.readString());
            }
            case 15: {
                final long long3 = this.readLong();
                if (long3 == -1L) {
                    return new ValueBlob(new LobDataFetchOnDemand(this.session.getDataHandler(), this.readInt(), this.readLong(), this.readBytes()), this.readLong());
                }
                final ValueBlob blob = this.session.getDataHandler().getLobStorage().createBlob(this.in, long3);
                final int int4 = this.readInt();
                if (int4 != 4660) {
                    throw DbException.get(90067, "magic=" + int4);
                }
                return blob;
            }
            case 16: {
                final long long4 = this.readLong();
                if (long4 == -1L) {
                    return new ValueClob(new LobDataFetchOnDemand(this.session.getDataHandler(), this.readInt(), this.readLong(), this.readBytes()), (this.version >= 20) ? this.readLong() : -1L, this.readLong());
                }
                if (long4 < 0L) {
                    throw DbException.get(90067, "length=" + long4);
                }
                final ValueClob clob = this.session.getDataHandler().getLobStorage().createClob(new DataReader(this.in), long4);
                final int int5 = this.readInt();
                if (int5 != 4660) {
                    throw DbException.get(90067, "magic=" + int5);
                }
                return clob;
            }
            case 17: {
                int int6 = this.readInt();
                if (int6 < 0) {
                    int6 ^= -1;
                    this.readString();
                }
                if (typeInfo != null) {
                    final TypeInfo typeInfo2 = (TypeInfo)typeInfo.getExtTypeInfo();
                    return ValueArray.get(typeInfo2, this.readArrayElements(int6, typeInfo2), this.session);
                }
                return ValueArray.get(this.readArrayElements(int6, null), this.session);
            }
            case 27: {
                final int int7 = this.readInt();
                final Value[] array = new Value[int7];
                if (typeInfo != null) {
                    final Iterator<Map.Entry<String, TypeInfo>> iterator = ((ExtTypeInfoRow)typeInfo.getExtTypeInfo()).getFields().iterator();
                    for (int i = 0; i < int7; ++i) {
                        array[i] = this.readValue(((Map.Entry<K, TypeInfo>)iterator.next()).getValue());
                    }
                    return ValueRow.get(typeInfo, array);
                }
                for (int j = 0; j < int7; ++j) {
                    array[j] = this.readValue(null);
                }
                return ValueRow.get(array);
            }
            case 22: {
                return ValueGeometry.get(this.readBytes());
            }
            case 26: {
                int byte1 = this.readByte();
                final boolean b = byte1 < 0;
                if (b) {
                    byte1 ^= -1;
                }
                return ValueInterval.from(IntervalQualifier.valueOf(byte1), b, this.readLong(), (byte1 < 5) ? 0L : this.readLong());
            }
            case 28: {
                return ValueJson.fromJson(this.readBytes());
            }
            case 31: {
                final String string;
                final String val = string = this.readString();
                switch (string) {
                    case "-Infinity": {
                        return ValueDecfloat.NEGATIVE_INFINITY;
                    }
                    case "Infinity": {
                        return ValueDecfloat.POSITIVE_INFINITY;
                    }
                    case "NaN": {
                        return ValueDecfloat.NAN;
                    }
                    default: {
                        return ValueDecfloat.get(new BigDecimal(val));
                    }
                }
                break;
            }
            default: {
                throw DbException.get(90067, "type=" + int1);
            }
        }
    }
    
    private Value[] readArrayElements(final int n, final TypeInfo typeInfo) throws IOException {
        final Value[] array = new Value[n];
        for (int i = 0; i < n; ++i) {
            array[i] = this.readValue(typeInfo);
        }
        return array;
    }
    
    public long readRowCount() throws IOException {
        return (this.version >= 20) ? this.readLong() : this.readInt();
    }
    
    public Transfer writeRowCount(final long n) throws IOException {
        return (this.version >= 20) ? this.writeLong(n) : this.writeInt((n < 2147483647L) ? ((int)n) : Integer.MAX_VALUE);
    }
    
    public Socket getSocket() {
        return this.socket;
    }
    
    public void setSession(final Session session) {
        this.session = session;
    }
    
    public void setSSL(final boolean ssl) {
        this.ssl = ssl;
    }
    
    public Transfer openNewConnection() throws IOException {
        final Transfer transfer = new Transfer(null, NetUtils.createSocket(this.socket.getInetAddress(), this.socket.getPort(), this.ssl));
        transfer.setSSL(this.ssl);
        return transfer;
    }
    
    public void setVersion(final int version) {
        this.version = version;
    }
    
    public int getVersion() {
        return this.version;
    }
    
    public synchronized boolean isClosed() {
        return this.socket == null || this.socket.isClosed();
    }
    
    public void verifyLobMac(final byte[] array, final long n) {
        if (!Utils.compareSecure(array, this.calculateLobMac(n))) {
            throw DbException.get(90067, "Invalid lob hmac; possibly the connection was re-opened internally");
        }
    }
    
    private byte[] calculateLobMac(final long n) {
        if (this.lobMacSalt == null) {
            this.lobMacSalt = MathUtils.secureRandomBytes(16);
        }
        final byte[] array = new byte[8];
        Bits.writeLong(array, 0, n);
        return SHA256.getHashWithSalt(array, this.lobMacSalt);
    }
    
    static {
        VALUE_TO_TI = new int[43];
        TI_TO_VALUE = new int[45];
        addType(-1, -1);
        addType(0, 0);
        addType(1, 8);
        addType(2, 9);
        addType(3, 10);
        addType(4, 11);
        addType(5, 12);
        addType(6, 13);
        addType(7, 15);
        addType(8, 14);
        addType(9, 18);
        addType(10, 17);
        addType(11, 20);
        addType(12, 6);
        addType(13, 2);
        addType(14, 4);
        addType(15, 7);
        addType(16, 3);
        addType(17, 40);
        addType(19, 35);
        addType(20, 39);
        addType(21, 1);
        addType(22, 37);
        addType(24, 21);
        addType(25, 36);
        addType(26, 22);
        addType(27, 23);
        addType(28, 24);
        addType(29, 25);
        addType(30, 26);
        addType(31, 27);
        addType(32, 28);
        addType(33, 29);
        addType(34, 30);
        addType(35, 31);
        addType(36, 32);
        addType(37, 33);
        addType(38, 34);
        addType(39, 41);
        addType(40, 38);
        addType(41, 19);
        addType(42, 5);
        addType(43, 16);
    }
}
