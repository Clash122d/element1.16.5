// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.result;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.ClosableLock;
import java.util.List;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.DataType;
import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Statement;

public class CompleteResult extends Result
{
    protected static final int BEFORE_FIRST_POS = -1;
    private boolean bulkResult;
    private boolean mightBeBulkResult;
    
    public CompleteResult(final Statement stmt, final boolean binaryProtocol, final long maxRows, final ColumnDecoder[] metadataList, final Reader reader, final Context context, final int resultSetType, final boolean closeOnCompletion, final boolean traceEnable, final boolean mightBeBulkResult) throws IOException, SQLException {
        super(stmt, binaryProtocol, maxRows, metadataList, reader, context, resultSetType, closeOnCompletion, traceEnable, false, 0);
        this.mightBeBulkResult = mightBeBulkResult;
        this.data = new byte[10][];
        if (maxRows > 0L) {
            this.data = new byte[10][];
            do {
                this.readNext(reader.readPacket(traceEnable));
            } while (!this.loaded && this.dataSize < maxRows);
            if (!this.loaded) {
                this.skipRemaining();
            }
        }
        else {
            final byte[] buf = reader.readPacket(traceEnable);
            if (buf[0] == -1 || (buf[0] == -2 && buf.length < 16777215)) {
                this.data = new byte[0][];
                this.readNext(buf);
            }
            else {
                final byte[] buf2 = reader.readPacket(traceEnable);
                if (buf2[0] == -1 || (buf2[0] == -2 && buf2.length < 16777215)) {
                    (this.data = new byte[1][])[0] = buf;
                    this.dataSize = 1;
                    this.readNext(buf2);
                }
                else {
                    (this.data = new byte[10][])[0] = buf;
                    this.data[1] = buf2;
                    this.dataSize = 2;
                    do {
                        this.readNext(reader.readPacket(traceEnable));
                    } while (!this.loaded);
                }
            }
        }
    }
    
    @Override
    public void setBulkResult() {
        if (this.mightBeBulkResult) {
            this.bulkResult = true;
        }
    }
    
    private CompleteResult(final ColumnDecoder[] metadataList, final CompleteResult prev) {
        super(metadataList, prev);
    }
    
    public CompleteResult(final ColumnDecoder[] metadataList, final byte[][] data, final Context context, final int resultSetType) {
        super(metadataList, data, context, resultSetType);
    }
    
    public static ResultSet createResultSet(final String columnName, final DataType columnType, final String[][] data, final Context context, final int flags, final int resultSetType) {
        return createResultSet(new String[] { columnName }, new DataType[] { columnType }, data, context, flags, resultSetType);
    }
    
    public static ResultSet createResultSet(final String[] columnNames, final DataType[] columnTypes, final String[][] data, final Context context, final int flags, final int resultSetType) {
        final int columnNameLength = columnNames.length;
        final ColumnDecoder[] columns = new ColumnDecoder[columnNameLength];
        for (int i = 0; i < columnNameLength; ++i) {
            columns[i] = ColumnDecoder.create(columnNames[i], columnTypes[i], flags);
        }
        final List<byte[]> rows = new ArrayList<byte[]>();
        for (final String[] rowData : data) {
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            for (final String rowDatum : rowData) {
                if (rowDatum != null) {
                    final byte[] bb = rowDatum.getBytes();
                    final int len = bb.length;
                    if (len < 251) {
                        baos.write((byte)len);
                    }
                    else {
                        baos.write(-4);
                        baos.write((byte)len);
                        baos.write((byte)(len >>> 8));
                    }
                    baos.write(bb, 0, bb.length);
                }
                else {
                    baos.write(-5);
                }
            }
            final byte[] bb2 = baos.toByteArray();
            rows.add(bb2);
        }
        return new CompleteResult(columns, rows.toArray(new byte[0][0]), context, resultSetType);
    }
    
    public CompleteResult newResultsetWithUseAliasAsName() {
        final ColumnDecoder[] newMeta = new ColumnDecoder[this.metadataList.length];
        for (int i = 0; i < this.metadataList.length; ++i) {
            newMeta[i] = this.metadataList[i].useAliasAsName();
        }
        return new CompleteResult(newMeta, this);
    }
    
    @Override
    public boolean next() throws SQLException {
        if (this.rowPointer < this.dataSize - 1) {
            this.setRow(this.data[++this.rowPointer]);
            return true;
        }
        this.setNullRowBuf();
        this.rowPointer = this.dataSize;
        return false;
    }
    
    @Override
    public boolean streaming() {
        return false;
    }
    
    @Override
    public boolean isBulkResult() {
        return this.bulkResult;
    }
    
    @Override
    public void fetchRemaining() {
    }
    
    @Override
    public void closeFromStmtClose(final ClosableLock lock) {
        this.closed = true;
    }
    
    @Override
    public boolean isAfterLast() throws SQLException {
        this.checkClose();
        return this.rowPointer >= this.dataSize && this.dataSize > 0;
    }
    
    @Override
    public boolean isFirst() throws SQLException {
        this.checkClose();
        return this.rowPointer == 0 && this.dataSize > 0;
    }
    
    @Override
    public boolean isLast() throws SQLException {
        this.checkClose();
        return this.rowPointer == this.dataSize - 1 && this.dataSize > 0;
    }
    
    @Override
    public void beforeFirst() throws SQLException {
        this.checkClose();
        this.rowPointer = -1;
        this.setNullRowBuf();
    }
    
    @Override
    public void afterLast() throws SQLException {
        this.checkClose();
        this.setNullRowBuf();
        this.rowPointer = this.dataSize;
    }
    
    @Override
    public boolean first() throws SQLException {
        this.checkClose();
        this.rowPointer = 0;
        if (this.dataSize == 0) {
            this.setNullRowBuf();
            return false;
        }
        this.setRow(this.data[this.rowPointer]);
        return true;
    }
    
    @Override
    public boolean last() throws SQLException {
        this.checkClose();
        this.rowPointer = this.dataSize - 1;
        if (this.rowPointer == -1) {
            this.setNullRowBuf();
            return false;
        }
        this.setRow(this.data[this.rowPointer]);
        return true;
    }
    
    @Override
    public int getRow() throws SQLException {
        this.checkClose();
        return (this.rowPointer == this.dataSize) ? 0 : (this.rowPointer + 1);
    }
    
    @Override
    public boolean absolute(final int idx) throws SQLException {
        this.checkClose();
        if (idx == 0 || idx > this.dataSize) {
            this.rowPointer = ((idx == 0) ? -1 : this.dataSize);
            this.setNullRowBuf();
            return false;
        }
        if (idx > 0) {
            this.rowPointer = idx - 1;
            this.setRow(this.data[this.rowPointer]);
            return true;
        }
        if (this.dataSize + idx >= 0) {
            this.rowPointer = this.dataSize + idx;
            this.setRow(this.data[this.rowPointer]);
            return true;
        }
        this.rowPointer = -1;
        this.setNullRowBuf();
        return false;
    }
    
    @Override
    public boolean relative(final int rows) throws SQLException {
        this.checkClose();
        final int newPos = this.rowPointer + rows;
        if (newPos <= -1) {
            this.rowPointer = -1;
            this.setNullRowBuf();
            return false;
        }
        if (newPos >= this.dataSize) {
            this.rowPointer = this.dataSize;
            this.setNullRowBuf();
            return false;
        }
        this.rowPointer = newPos;
        this.setRow(this.data[this.rowPointer]);
        return true;
    }
    
    @Override
    public boolean previous() throws SQLException {
        this.checkClose();
        if (this.rowPointer > -1) {
            --this.rowPointer;
            if (this.rowPointer != -1) {
                this.setRow(this.data[this.rowPointer]);
                return true;
            }
        }
        this.setNullRowBuf();
        return false;
    }
    
    @Override
    public int getFetchSize() throws SQLException {
        this.checkClose();
        return super.getFetchSize();
    }
    
    @Override
    public void setFetchSize(final int rows) throws SQLException {
        this.checkClose();
        super.setFetchSize(rows);
    }
}
