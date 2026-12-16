// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.store.LobStorageInterface;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataDatabase;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataInMemory;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.store.RangeReader;
import java.io.Reader;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.store.RangeInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobData;

public abstract class ValueLob extends Value
{
    static final int BLOCK_COMPARISON_SIZE = 512;
    private TypeInfo type;
    final LobData lobData;
    long octetLength;
    long charLength;
    private int hash;
    
    private static void rangeCheckUnknown(final long n, final long l) {
        if (n < 0L) {
            throw DbException.getInvalidValueException("offset", n + 1L);
        }
        if (l < 0L) {
            throw DbException.getInvalidValueException("length", l);
        }
    }
    
    protected static InputStream rangeInputStream(final InputStream inputStream, final long l, final long n, final long n2) {
        if (n2 > 0L) {
            Value.rangeCheck(l - 1L, n, n2);
        }
        else {
            rangeCheckUnknown(l - 1L, n);
        }
        try {
            return new RangeInputStream(inputStream, l - 1L, n);
        }
        catch (final IOException ex) {
            throw DbException.getInvalidValueException("offset", l);
        }
    }
    
    static Reader rangeReader(final Reader reader, final long l, final long n, final long n2) {
        if (n2 > 0L) {
            Value.rangeCheck(l - 1L, n, n2);
        }
        else {
            rangeCheckUnknown(l - 1L, n);
        }
        try {
            return new RangeReader(reader, l - 1L, n);
        }
        catch (final IOException ex) {
            throw DbException.getInvalidValueException("offset", l);
        }
    }
    
    ValueLob(final LobData lobData, final long octetLength, final long charLength) {
        this.lobData = lobData;
        this.octetLength = octetLength;
        this.charLength = charLength;
    }
    
    static String createTempLobFileName(final DataHandler dataHandler) throws IOException {
        String s = dataHandler.getDatabasePath();
        if (s.isEmpty()) {
            s = SysProperties.PREFIX_TEMP_FILE;
        }
        return FileUtils.createTempFile(s, ".temp.db", true);
    }
    
    static int getBufferSize(final DataHandler dataHandler, long n) {
        if (n < 0L || n > 2147483647L) {
            n = 2147483647L;
        }
        final int maxLengthInplaceLob = dataHandler.getMaxLengthInplaceLob();
        long roundUpLong = 4096L;
        if (roundUpLong < n && roundUpLong <= maxLengthInplaceLob) {
            roundUpLong = MathUtils.roundUpLong(Math.min(n, maxLengthInplaceLob + 1L), 4096L);
        }
        long n2 = MathUtils.convertLongToInt(Math.min(n, roundUpLong));
        if (n2 < 0L) {
            n2 = 2147483647L;
        }
        return (int)n2;
    }
    
    public boolean isLinkedToTable() {
        return this.lobData.isLinkedToTable();
    }
    
    public void remove() {
        this.lobData.remove(this);
    }
    
    public abstract ValueLob copy(final DataHandler p0, final int p1);
    
    @Override
    public TypeInfo getType() {
        TypeInfo type = this.type;
        if (type == null) {
            final int valueType = this.getValueType();
            type = (this.type = new TypeInfo(valueType, (valueType == 3) ? this.charLength : this.octetLength, 0, null));
        }
        return type;
    }
    
    DbException getStringTooLong(final long n) {
        return DbException.getValueTooLongException("CHARACTER VARYING", this.readString(81), n);
    }
    
    String readString(final int n) {
        try {
            return IOUtils.readStringAndClose(this.getReader(), n);
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, this.toString());
        }
    }
    
    @Override
    public Reader getReader() {
        return IOUtils.getReader(this.getInputStream());
    }
    
    @Override
    public byte[] getBytes() {
        if (this.lobData instanceof LobDataInMemory) {
            return Utils.cloneByteArray(this.getSmall());
        }
        return this.getBytesInternal();
    }
    
    @Override
    public byte[] getBytesNoCopy() {
        if (this.lobData instanceof LobDataInMemory) {
            return this.getSmall();
        }
        return this.getBytesInternal();
    }
    
    private byte[] getSmall() {
        final byte[] small = ((LobDataInMemory)this.lobData).getSmall();
        final int length = small.length;
        if (length > 1000000000) {
            throw DbException.getValueTooLongException("BINARY VARYING", StringUtils.convertBytesToHex(small, 41), length);
        }
        return small;
    }
    
    abstract byte[] getBytesInternal();
    
    DbException getBinaryTooLong(final long n) {
        return DbException.getValueTooLongException("BINARY VARYING", StringUtils.convertBytesToHex(this.readBytes(41)), n);
    }
    
    byte[] readBytes(final int n) {
        try {
            return IOUtils.readBytesAndClose(this.getInputStream(), n);
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, this.toString());
        }
    }
    
    @Override
    public int hashCode() {
        if (this.hash == 0) {
            final long n = (this.getValueType() == 3) ? this.charLength : this.octetLength;
            if (n > 4096L) {
                return (int)(n ^ n >>> 32);
            }
            this.hash = Utils.getByteArrayHash(this.getBytesNoCopy());
        }
        return this.hash;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof ValueLob && this.hashCode() == ((ValueLob)o).hashCode() && this.compareTypeSafe((Value)o, null, null) == 0;
    }
    
    @Override
    public int getMemory() {
        return this.lobData.getMemory();
    }
    
    public LobData getLobData() {
        return this.lobData;
    }
    
    public ValueLob copyToResult() {
        if (this.lobData instanceof LobDataDatabase) {
            final LobStorageInterface lobStorage = this.lobData.getDataHandler().getLobStorage();
            if (!lobStorage.isReadOnly()) {
                return lobStorage.copyLob(this, -3);
            }
        }
        return this;
    }
}
