// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataFetchOnDemand;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataDatabase;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.store.FileStore;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataFile;
import ru.elementcraft.commons.__libraries__.h2.store.FileStoreOutputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobData;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataInMemory;

public final class ValueBlob extends ValueLob
{
    public static ValueBlob createSmall(final byte[] array) {
        return new ValueBlob(new LobDataInMemory(array), array.length);
    }
    
    public static ValueBlob createTempBlob(final InputStream inputStream, final long n, final DataHandler dataHandler) {
        try {
            long n2 = Long.MAX_VALUE;
            if (n >= 0L && n < n2) {
                n2 = n;
            }
            final int bufferSize = ValueLob.getBufferSize(dataHandler, n2);
            byte[] array;
            int n3;
            if (bufferSize >= Integer.MAX_VALUE) {
                array = IOUtils.readBytesAndClose(inputStream, -1);
                n3 = array.length;
            }
            else {
                array = Utils.newBytes(bufferSize);
                n3 = IOUtils.readFully(inputStream, array, bufferSize);
            }
            if (n3 <= dataHandler.getMaxLengthInplaceLob()) {
                return createSmall(Utils.copyBytes(array, n3));
            }
            return createTemporary(dataHandler, array, n3, inputStream, n2);
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
    }
    
    private static ValueBlob createTemporary(final DataHandler dataHandler, final byte[] array, int i, final InputStream inputStream, long n) throws IOException {
        final String tempLobFileName = ValueLob.createTempLobFileName(dataHandler);
        final FileStore openFile = dataHandler.openFile(tempLobFileName, "rw", false);
        openFile.autoDelete();
        long n2 = 0L;
        try (final FileStoreOutputStream fileStoreOutputStream = new FileStoreOutputStream(openFile, null)) {
            do {
                n2 += i;
                fileStoreOutputStream.write(array, 0, i);
                n -= i;
                if (n <= 0L) {
                    break;
                }
                i = ValueLob.getBufferSize(dataHandler, n);
                i = IOUtils.readFully(inputStream, array, i);
            } while (i > 0);
        }
        return new ValueBlob(new LobDataFile(dataHandler, tempLobFileName, openFile), n2);
    }
    
    public ValueBlob(final LobData lobData, final long n) {
        super(lobData, n, -1L);
    }
    
    @Override
    public int getValueType() {
        return 7;
    }
    
    @Override
    public String getString() {
        final long charLength = this.charLength;
        if (charLength >= 0L) {
            if (charLength > 1000000000L) {
                throw this.getStringTooLong(charLength);
            }
            return this.readString((int)charLength);
        }
        else {
            if (this.octetLength > 3000000000L) {
                throw this.getStringTooLong(this.charLength());
            }
            String string;
            if (this.lobData instanceof LobDataInMemory) {
                string = new String(((LobDataInMemory)this.lobData).getSmall(), StandardCharsets.UTF_8);
            }
            else {
                string = this.readString(Integer.MAX_VALUE);
            }
            final long n = this.charLength = string.length();
            if (n > 1000000000L) {
                throw this.getStringTooLong(n);
            }
            return string;
        }
    }
    
    @Override
    byte[] getBytesInternal() {
        if (this.octetLength > 1000000000L) {
            throw this.getBinaryTooLong(this.octetLength);
        }
        return this.readBytes((int)this.octetLength);
    }
    
    @Override
    public InputStream getInputStream() {
        return this.lobData.getInputStream(this.octetLength);
    }
    
    @Override
    public InputStream getInputStream(final long n, final long n2) {
        final long octetLength = this.octetLength;
        return ValueLob.rangeInputStream(this.lobData.getInputStream(octetLength), n, n2, octetLength);
    }
    
    @Override
    public Reader getReader(final long n, final long n2) {
        return ValueLob.rangeReader(this.getReader(), n, n2, -1L);
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        if (value == this) {
            return 0;
        }
        final ValueBlob valueBlob = (ValueBlob)value;
        final LobData lobData = this.lobData;
        final LobData lobData2 = valueBlob.lobData;
        if (((LobDataInMemory)lobData).getClass() == ((LobDataFetchOnDemand)lobData2).getClass()) {
            if (lobData instanceof LobDataInMemory) {
                return Bits.compareNotNullUnsigned(((LobDataInMemory)lobData).getSmall(), ((LobDataInMemory)lobData2).getSmall());
            }
            if (lobData instanceof LobDataDatabase) {
                if (((LobDataDatabase)lobData).getLobId() == ((LobDataDatabase)lobData2).getLobId()) {
                    return 0;
                }
            }
            else if (lobData instanceof LobDataFetchOnDemand && ((LobDataFetchOnDemand)lobData).getLobId() == ((LobDataFetchOnDemand)lobData2).getLobId()) {
                return 0;
            }
        }
        return compare(this, valueBlob);
    }
    
    private static int compare(final ValueBlob valueBlob, final ValueBlob valueBlob2) {
        long min = Math.min(valueBlob.octetLength, valueBlob2.octetLength);
        try (final InputStream inputStream = valueBlob.getInputStream();
             final InputStream inputStream2 = valueBlob2.getInputStream()) {
            final byte[] array = new byte[512];
            final byte[] array2 = new byte[512];
            while (min >= 512L) {
                if (IOUtils.readFully(inputStream, array, 512) != 512 || IOUtils.readFully(inputStream2, array2, 512) != 512) {
                    throw DbException.getUnsupportedException("Invalid LOB");
                }
                final int compareNotNullUnsigned = Bits.compareNotNullUnsigned(array, array2);
                if (compareNotNullUnsigned != 0) {
                    return compareNotNullUnsigned;
                }
                min -= 512L;
            }
            while (true) {
                final int read = inputStream.read();
                final int read2 = inputStream2.read();
                if (read < 0) {
                    return (read2 < 0) ? 0 : -1;
                }
                if (read2 < 0) {
                    return 1;
                }
                if (read != read2) {
                    return ((read & 0xFF) < (read2 & 0xFF)) ? -1 : 1;
                }
            }
        }
        catch (final IOException ex) {
            throw DbException.convert(ex);
        }
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x2) != 0x0 && (!(this.lobData instanceof LobDataInMemory) || this.octetLength > SysProperties.MAX_TRACE_DATA_LENGTH)) {
            sb.append("CAST(REPEAT(CHAR(0), ").append(this.octetLength).append(") AS BINARY VARYING");
            final LobDataDatabase lobDataDatabase = (LobDataDatabase)this.lobData;
            sb.append(" /* table: ").append(lobDataDatabase.getTableId()).append(" id: ").append(lobDataDatabase.getLobId()).append(" */)");
        }
        else if ((n & 0x6) == 0x0) {
            sb.append("CAST(X'");
            StringUtils.convertBytesToHex(sb, this.getBytesNoCopy()).append("' AS BINARY LARGE OBJECT(").append(this.octetLength).append("))");
        }
        else {
            sb.append("X'");
            StringUtils.convertBytesToHex(sb, this.getBytesNoCopy()).append('\'');
        }
        return sb;
    }
    
    ValueBlob convertPrecision(final long n) {
        if (this.octetLength <= n) {
            return this;
        }
        final DataHandler dataHandler = this.lobData.getDataHandler();
        ValueBlob valueBlob;
        if (dataHandler != null) {
            valueBlob = createTempBlob(this.getInputStream(), n, dataHandler);
        }
        else {
            try {
                valueBlob = createSmall(IOUtils.readBytesAndClose(this.getInputStream(), MathUtils.convertLongToInt(n)));
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, null);
            }
        }
        return valueBlob;
    }
    
    @Override
    public ValueLob copy(final DataHandler dataHandler, final int n) {
        if (this.lobData instanceof LobDataInMemory) {
            if (((LobDataInMemory)this.lobData).getSmall().length > dataHandler.getMaxLengthInplaceLob()) {
                final ValueBlob blob = dataHandler.getLobStorage().createBlob(this.getInputStream(), this.octetLength);
                final ValueLob copy = blob.copy(dataHandler, n);
                blob.remove();
                return copy;
            }
            return this;
        }
        else {
            if (this.lobData instanceof LobDataDatabase) {
                return dataHandler.getLobStorage().copyLob(this, n);
            }
            throw new UnsupportedOperationException();
        }
    }
    
    @Override
    public long charLength() {
        long charLength = this.charLength;
        if (charLength < 0L) {
            if (this.lobData instanceof LobDataInMemory) {
                charLength = new String(((LobDataInMemory)this.lobData).getSmall(), StandardCharsets.UTF_8).length();
            }
            else {
                try (final Reader reader = this.getReader()) {
                    charLength = 0L;
                    while (true) {
                        charLength += reader.skip(Long.MAX_VALUE);
                        if (reader.read() < 0) {
                            break;
                        }
                        ++charLength;
                    }
                }
                catch (final IOException ex) {
                    throw DbException.convertIOException(ex, null);
                }
            }
            this.charLength = charLength;
        }
        return charLength;
    }
    
    @Override
    public long octetLength() {
        return this.octetLength;
    }
}
