// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataFetchOnDemand;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataDatabase;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.store.FileStore;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataFile;
import ru.elementcraft.commons.__libraries__.h2.store.FileStoreOutputStream;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.io.BufferedReader;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.store.RangeReader;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobData;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataInMemory;

public final class ValueClob extends ValueLob
{
    public static ValueClob createSmall(final byte[] bytes) {
        return new ValueClob(new LobDataInMemory(bytes), bytes.length, new String(bytes, StandardCharsets.UTF_8).length());
    }
    
    public static ValueClob createSmall(final byte[] array, final long n) {
        return new ValueClob(new LobDataInMemory(array), array.length, n);
    }
    
    public static ValueClob createSmall(final String s) {
        final byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
        return new ValueClob(new LobDataInMemory(bytes), bytes.length, s.length());
    }
    
    public static ValueClob createTempClob(Reader in, final long n, final DataHandler dataHandler) {
        if (n >= 0L) {
            try {
                in = new RangeReader(in, 0L, n);
            }
            catch (final IOException ex) {
                throw DbException.convert(ex);
            }
        }
        Reader reader;
        if (in instanceof BufferedReader) {
            reader = in;
        }
        else {
            reader = new BufferedReader(in, 4096);
        }
        try {
            long n2 = Long.MAX_VALUE;
            if (n >= 0L && n < n2) {
                n2 = n;
            }
            final int bufferSize = ValueLob.getBufferSize(dataHandler, n2);
            char[] charArray;
            int count;
            if (bufferSize >= Integer.MAX_VALUE) {
                charArray = IOUtils.readStringAndClose(reader, -1).toCharArray();
                count = charArray.length;
            }
            else {
                charArray = new char[bufferSize];
                ((BufferedReader)reader).mark(bufferSize);
                count = IOUtils.readFully(reader, charArray, bufferSize);
            }
            if (count <= dataHandler.getMaxLengthInplaceLob()) {
                return createSmall(new String(charArray, 0, count));
            }
            ((BufferedReader)reader).reset();
            return createTemporary(dataHandler, reader, n2);
        }
        catch (final IOException ex2) {
            throw DbException.convertIOException(ex2, null);
        }
    }
    
    private static ValueClob createTemporary(final DataHandler dataHandler, final Reader reader, final long n) throws IOException {
        final String tempLobFileName = ValueLob.createTempLobFileName(dataHandler);
        final FileStore openFile = dataHandler.openFile(tempLobFileName, "rw", false);
        openFile.autoDelete();
        long n2 = 0L;
        long n3 = 0L;
        try (final FileStoreOutputStream fileStoreOutputStream = new FileStoreOutputStream(openFile, null)) {
            final char[] value = new char[4096];
            while (true) {
                final int fully = IOUtils.readFully(reader, value, ValueLob.getBufferSize(dataHandler, n));
                if (fully == 0) {
                    break;
                }
                final byte[] bytes = new String(value, 0, fully).getBytes(StandardCharsets.UTF_8);
                fileStoreOutputStream.write(bytes);
                n2 += bytes.length;
                n3 += fully;
            }
        }
        return new ValueClob(new LobDataFile(dataHandler, tempLobFileName, openFile), n2, n3);
    }
    
    public ValueClob(final LobData lobData, final long n, final long n2) {
        super(lobData, n, n2);
    }
    
    @Override
    public int getValueType() {
        return 3;
    }
    
    @Override
    public String getString() {
        if (this.charLength > 1000000000L) {
            throw this.getStringTooLong(this.charLength);
        }
        if (this.lobData instanceof LobDataInMemory) {
            return new String(((LobDataInMemory)this.lobData).getSmall(), StandardCharsets.UTF_8);
        }
        return this.readString((int)this.charLength);
    }
    
    @Override
    byte[] getBytesInternal() {
        final long octetLength = this.octetLength;
        if (octetLength >= 0L) {
            if (octetLength > 1000000000L) {
                throw this.getBinaryTooLong(octetLength);
            }
            return this.readBytes((int)octetLength);
        }
        else {
            if (this.octetLength > 1000000000L) {
                throw this.getBinaryTooLong(this.octetLength());
            }
            final byte[] bytes = this.readBytes(Integer.MAX_VALUE);
            final long n = this.octetLength = bytes.length;
            if (n > 1000000000L) {
                throw this.getBinaryTooLong(n);
            }
            return bytes;
        }
    }
    
    @Override
    public InputStream getInputStream() {
        return this.lobData.getInputStream(-1L);
    }
    
    @Override
    public InputStream getInputStream(final long n, final long n2) {
        return ValueLob.rangeInputStream(this.lobData.getInputStream(-1L), n, n2, -1L);
    }
    
    @Override
    public Reader getReader(final long n, final long n2) {
        return ValueLob.rangeReader(this.getReader(), n, n2, this.charLength);
    }
    
    @Override
    public int compareTypeSafe(final Value value, final CompareMode compareMode, final CastDataProvider castDataProvider) {
        if (value == this) {
            return 0;
        }
        final ValueClob valueClob = (ValueClob)value;
        final LobData lobData = this.lobData;
        final LobData lobData2 = valueClob.lobData;
        if (((LobDataDatabase)lobData).getClass() == ((LobDataFetchOnDemand)lobData2).getClass()) {
            if (lobData instanceof LobDataInMemory) {
                return Integer.signum(this.getString().compareTo(valueClob.getString()));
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
        return compare(this, valueClob);
    }
    
    private static int compare(final ValueClob valueClob, final ValueClob valueClob2) {
        long min = Math.min(valueClob.charLength, valueClob2.charLength);
        try (final Reader reader = valueClob.getReader();
             final Reader reader2 = valueClob2.getReader()) {
            final char[] array = new char[512];
            final char[] array2 = new char[512];
            while (min >= 512L) {
                if (IOUtils.readFully(reader, array, 512) != 512 || IOUtils.readFully(reader2, array2, 512) != 512) {
                    throw DbException.getUnsupportedException("Invalid LOB");
                }
                final int compareNotNull = Bits.compareNotNull(array, array2);
                if (compareNotNull != 0) {
                    return compareNotNull;
                }
                min -= 512L;
            }
            while (true) {
                final int read = reader.read();
                final int read2 = reader2.read();
                if (read < 0) {
                    return (read2 < 0) ? 0 : -1;
                }
                if (read2 < 0) {
                    return 1;
                }
                if (read != read2) {
                    return (read < read2) ? -1 : 1;
                }
            }
        }
        catch (final IOException ex) {
            throw DbException.convert(ex);
        }
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        if ((n & 0x2) != 0x0 && (!(this.lobData instanceof LobDataInMemory) || this.charLength > SysProperties.MAX_TRACE_DATA_LENGTH)) {
            sb.append("SPACE(").append(this.charLength);
            final LobDataDatabase lobDataDatabase = (LobDataDatabase)this.lobData;
            sb.append(" /* table: ").append(lobDataDatabase.getTableId()).append(" id: ").append(lobDataDatabase.getLobId()).append(" */)");
        }
        else if ((n & 0x6) == 0x0) {
            StringUtils.quoteStringSQL(sb.append("CAST("), this.getString()).append(" AS CHARACTER LARGE OBJECT(").append(this.charLength).append("))");
        }
        else {
            StringUtils.quoteStringSQL(sb, this.getString());
        }
        return sb;
    }
    
    ValueClob convertPrecision(final long n) {
        if (this.charLength <= n) {
            return this;
        }
        final DataHandler dataHandler = this.lobData.getDataHandler();
        ValueClob valueClob;
        if (dataHandler != null) {
            valueClob = createTempClob(this.getReader(), n, dataHandler);
        }
        else {
            try {
                valueClob = createSmall(IOUtils.readStringAndClose(this.getReader(), MathUtils.convertLongToInt(n)));
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, null);
            }
        }
        return valueClob;
    }
    
    @Override
    public ValueLob copy(final DataHandler dataHandler, final int n) {
        if (this.lobData instanceof LobDataInMemory) {
            if (((LobDataInMemory)this.lobData).getSmall().length > dataHandler.getMaxLengthInplaceLob()) {
                final ValueClob clob = dataHandler.getLobStorage().createClob(this.getReader(), this.charLength);
                final ValueLob copy = clob.copy(dataHandler, n);
                clob.remove();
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
        return this.charLength;
    }
    
    @Override
    public long octetLength() {
        long octetLength = this.octetLength;
        if (octetLength < 0L) {
            if (this.lobData instanceof LobDataInMemory) {
                octetLength = ((LobDataInMemory)this.lobData).getSmall().length;
            }
            else {
                try (final InputStream inputStream = this.getInputStream()) {
                    octetLength = 0L;
                    while (true) {
                        octetLength += inputStream.skip(Long.MAX_VALUE);
                        if (inputStream.read() < 0) {
                            break;
                        }
                        ++octetLength;
                    }
                }
                catch (final IOException ex) {
                    throw DbException.convertIOException(ex, null);
                }
            }
            this.octetLength = octetLength;
        }
        return octetLength;
    }
}
