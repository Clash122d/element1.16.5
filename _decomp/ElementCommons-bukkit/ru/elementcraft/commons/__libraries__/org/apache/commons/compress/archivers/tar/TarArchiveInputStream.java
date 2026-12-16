// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.tar;

import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.utils.BoundedInputStream;
import java.util.Collections;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.ArchiveEntry;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.utils.ArchiveUtils;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.utils.IOUtils;
import java.io.IOException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip.ZipEncodingHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip.ZipEncoding;
import java.util.List;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.ArchiveInputStream;

public class TarArchiveInputStream extends ArchiveInputStream
{
    private static final int SMALL_BUFFER_SIZE = 256;
    private final byte[] smallBuf;
    private final int recordSize;
    private final int blockSize;
    private boolean hasHitEOF;
    private long entrySize;
    private long entryOffset;
    private final InputStream inputStream;
    private List<InputStream> sparseInputStreams;
    private int currentSparseInputStreamIndex;
    private TarArchiveEntry currEntry;
    private final ZipEncoding zipEncoding;
    final String encoding;
    private Map<String, String> globalPaxHeaders;
    private final List<TarArchiveStructSparse> globalSparseHeaders;
    private final boolean lenient;
    
    public TarArchiveInputStream(final InputStream is) {
        this(is, 10240, 512);
    }
    
    public TarArchiveInputStream(final InputStream is, final boolean lenient) {
        this(is, 10240, 512, null, lenient);
    }
    
    public TarArchiveInputStream(final InputStream is, final String encoding) {
        this(is, 10240, 512, encoding);
    }
    
    public TarArchiveInputStream(final InputStream is, final int blockSize) {
        this(is, blockSize, 512);
    }
    
    public TarArchiveInputStream(final InputStream is, final int blockSize, final String encoding) {
        this(is, blockSize, 512, encoding);
    }
    
    public TarArchiveInputStream(final InputStream is, final int blockSize, final int recordSize) {
        this(is, blockSize, recordSize, null);
    }
    
    public TarArchiveInputStream(final InputStream is, final int blockSize, final int recordSize, final String encoding) {
        this(is, blockSize, recordSize, encoding, false);
    }
    
    public TarArchiveInputStream(final InputStream is, final int blockSize, final int recordSize, final String encoding, final boolean lenient) {
        this.smallBuf = new byte[256];
        this.globalPaxHeaders = new HashMap<String, String>();
        this.globalSparseHeaders = new ArrayList<TarArchiveStructSparse>();
        this.inputStream = is;
        this.hasHitEOF = false;
        this.encoding = encoding;
        this.zipEncoding = ZipEncodingHelper.getZipEncoding(encoding);
        this.recordSize = recordSize;
        this.blockSize = blockSize;
        this.lenient = lenient;
    }
    
    @Override
    public void close() throws IOException {
        if (this.sparseInputStreams != null) {
            for (final InputStream inputStream : this.sparseInputStreams) {
                inputStream.close();
            }
        }
        this.inputStream.close();
    }
    
    public int getRecordSize() {
        return this.recordSize;
    }
    
    @Override
    public int available() throws IOException {
        if (this.isDirectory()) {
            return 0;
        }
        if (this.currEntry.getRealSize() - this.entryOffset > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int)(this.currEntry.getRealSize() - this.entryOffset);
    }
    
    @Override
    public long skip(final long n) throws IOException {
        if (n <= 0L || this.isDirectory()) {
            return 0L;
        }
        final long available = this.currEntry.getRealSize() - this.entryOffset;
        long skipped;
        if (!this.currEntry.isSparse()) {
            skipped = IOUtils.skip(this.inputStream, Math.min(n, available));
        }
        else {
            skipped = this.skipSparse(Math.min(n, available));
        }
        this.count(skipped);
        this.entryOffset += skipped;
        return skipped;
    }
    
    private long skipSparse(final long n) throws IOException {
        if (this.sparseInputStreams == null || this.sparseInputStreams.size() == 0) {
            return this.inputStream.skip(n);
        }
        long bytesSkipped = 0L;
        while (bytesSkipped < n && this.currentSparseInputStreamIndex < this.sparseInputStreams.size()) {
            final InputStream currentInputStream = this.sparseInputStreams.get(this.currentSparseInputStreamIndex);
            bytesSkipped += currentInputStream.skip(n - bytesSkipped);
            if (bytesSkipped < n) {
                ++this.currentSparseInputStreamIndex;
            }
        }
        return bytesSkipped;
    }
    
    @Override
    public boolean markSupported() {
        return false;
    }
    
    @Override
    public synchronized void mark(final int markLimit) {
    }
    
    @Override
    public synchronized void reset() {
    }
    
    public TarArchiveEntry getNextTarEntry() throws IOException {
        if (this.isAtEOF()) {
            return null;
        }
        if (this.currEntry != null) {
            IOUtils.skip(this, Long.MAX_VALUE);
            this.skipRecordPadding();
        }
        final byte[] headerBuf = this.getRecord();
        if (headerBuf == null) {
            return this.currEntry = null;
        }
        try {
            this.currEntry = new TarArchiveEntry(headerBuf, this.zipEncoding, this.lenient);
        }
        catch (final IllegalArgumentException e) {
            throw new IOException("Error detected parsing the header", e);
        }
        this.entryOffset = 0L;
        this.entrySize = this.currEntry.getSize();
        if (this.currEntry.isGNULongLinkEntry()) {
            final byte[] longLinkData = this.getLongNameData();
            if (longLinkData == null) {
                return null;
            }
            this.currEntry.setLinkName(this.zipEncoding.decode(longLinkData));
        }
        if (this.currEntry.isGNULongNameEntry()) {
            final byte[] longNameData = this.getLongNameData();
            if (longNameData == null) {
                return null;
            }
            this.currEntry.setName(this.zipEncoding.decode(longNameData));
        }
        if (this.currEntry.isGlobalPaxHeader()) {
            this.readGlobalPaxHeaders();
        }
        if (this.currEntry.isPaxHeader()) {
            this.paxHeaders();
        }
        else if (!this.globalPaxHeaders.isEmpty()) {
            this.applyPaxHeadersToCurrentEntry(this.globalPaxHeaders, this.globalSparseHeaders);
        }
        if (this.currEntry.isOldGNUSparse()) {
            this.readOldGNUSparse();
        }
        this.entrySize = this.currEntry.getSize();
        return this.currEntry;
    }
    
    private void skipRecordPadding() throws IOException {
        if (!this.isDirectory() && this.entrySize > 0L && this.entrySize % this.recordSize != 0L) {
            final long numRecords = this.entrySize / this.recordSize + 1L;
            final long padding = numRecords * this.recordSize - this.entrySize;
            final long skipped = IOUtils.skip(this.inputStream, padding);
            this.count(skipped);
        }
    }
    
    protected byte[] getLongNameData() throws IOException {
        final ByteArrayOutputStream longName = new ByteArrayOutputStream();
        int length = 0;
        while ((length = this.read(this.smallBuf)) >= 0) {
            longName.write(this.smallBuf, 0, length);
        }
        this.getNextEntry();
        if (this.currEntry == null) {
            return null;
        }
        byte[] longNameData;
        for (longNameData = longName.toByteArray(), length = longNameData.length; length > 0 && longNameData[length - 1] == 0; --length) {}
        if (length != longNameData.length) {
            final byte[] l = new byte[length];
            System.arraycopy(longNameData, 0, l, 0, length);
            longNameData = l;
        }
        return longNameData;
    }
    
    private byte[] getRecord() throws IOException {
        byte[] headerBuf = this.readRecord();
        this.setAtEOF(this.isEOFRecord(headerBuf));
        if (this.isAtEOF() && headerBuf != null) {
            this.tryToConsumeSecondEOFRecord();
            this.consumeRemainderOfLastBlock();
            headerBuf = null;
        }
        return headerBuf;
    }
    
    protected boolean isEOFRecord(final byte[] record) {
        return record == null || ArchiveUtils.isArrayZero(record, this.recordSize);
    }
    
    protected byte[] readRecord() throws IOException {
        final byte[] record = new byte[this.recordSize];
        final int readNow = IOUtils.readFully(this.inputStream, record);
        this.count(readNow);
        if (readNow != this.recordSize) {
            return null;
        }
        return record;
    }
    
    private void readGlobalPaxHeaders() throws IOException {
        this.globalPaxHeaders = this.parsePaxHeaders(this, this.globalSparseHeaders);
        this.getNextEntry();
    }
    
    private void paxHeaders() throws IOException {
        List<TarArchiveStructSparse> sparseHeaders = new ArrayList<TarArchiveStructSparse>();
        final Map<String, String> headers = this.parsePaxHeaders(this, sparseHeaders);
        if (headers.containsKey("GNU.sparse.map")) {
            sparseHeaders = this.parsePAX01SparseHeaders(headers.get("GNU.sparse.map"));
        }
        this.getNextEntry();
        this.applyPaxHeadersToCurrentEntry(headers, sparseHeaders);
        if (this.currEntry.isPaxGNU1XSparse()) {
            sparseHeaders = this.parsePAX1XSparseHeaders();
            this.currEntry.setSparseHeaders(sparseHeaders);
        }
        this.buildSparseInputStreams();
    }
    
    private List<TarArchiveStructSparse> parsePAX01SparseHeaders(final String sparseMap) throws IOException {
        final List<TarArchiveStructSparse> sparseHeaders = new ArrayList<TarArchiveStructSparse>();
        final String[] sparseHeaderStrings = sparseMap.split(",");
        for (int i = 0; i < sparseHeaderStrings.length; i += 2) {
            final long sparseOffset = Long.parseLong(sparseHeaderStrings[i]);
            final long sparseNumbytes = Long.parseLong(sparseHeaderStrings[i + 1]);
            sparseHeaders.add(new TarArchiveStructSparse(sparseOffset, sparseNumbytes));
        }
        return sparseHeaders;
    }
    
    private List<TarArchiveStructSparse> parsePAX1XSparseHeaders() throws IOException {
        final List<TarArchiveStructSparse> sparseHeaders = new ArrayList<TarArchiveStructSparse>();
        long bytesRead = 0L;
        long[] readResult = this.readLineOfNumberForPax1X(this.inputStream);
        long sparseHeadersCount = readResult[0];
        bytesRead += readResult[1];
        while (sparseHeadersCount-- > 0L) {
            readResult = this.readLineOfNumberForPax1X(this.inputStream);
            final long sparseOffset = readResult[0];
            bytesRead += readResult[1];
            readResult = this.readLineOfNumberForPax1X(this.inputStream);
            final long sparseNumbytes = readResult[0];
            bytesRead += readResult[1];
            sparseHeaders.add(new TarArchiveStructSparse(sparseOffset, sparseNumbytes));
        }
        final long bytesToSkip = this.recordSize - bytesRead % this.recordSize;
        IOUtils.skip(this.inputStream, bytesToSkip);
        return sparseHeaders;
    }
    
    private long[] readLineOfNumberForPax1X(final InputStream inputStream) throws IOException {
        long result = 0L;
        long bytesRead = 0L;
        int number;
        while ((number = inputStream.read()) != 10) {
            ++bytesRead;
            if (number == -1) {
                throw new IOException("Unexpected EOF when reading parse information of 1.X PAX format");
            }
            result = result * 10L + (number - 48);
        }
        ++bytesRead;
        return new long[] { result, bytesRead };
    }
    
    Map<String, String> parsePaxHeaders(final InputStream inputStream, final List<TarArchiveStructSparse> sparseHeaders) throws IOException {
        final Map<String, String> headers = new HashMap<String, String>(this.globalPaxHeaders);
        Long offset = null;
        while (true) {
            int len = 0;
            int read = 0;
            int ch;
            while ((ch = inputStream.read()) != -1) {
                ++read;
                if (ch == 10) {
                    break;
                }
                if (ch == 32) {
                    final ByteArrayOutputStream coll = new ByteArrayOutputStream();
                    while ((ch = inputStream.read()) != -1) {
                        ++read;
                        if (ch == 61) {
                            final String keyword = coll.toString("UTF-8");
                            final int restLen = len - read;
                            if (restLen == 1) {
                                headers.remove(keyword);
                                break;
                            }
                            final byte[] rest = new byte[restLen];
                            final int got = IOUtils.readFully(inputStream, rest);
                            if (got != restLen) {
                                throw new IOException("Failed to read Paxheader. Expected " + restLen + " bytes, read " + got);
                            }
                            final String value = new String(rest, 0, restLen - 1, "UTF-8");
                            headers.put(keyword, value);
                            if (keyword.equals("GNU.sparse.offset")) {
                                if (offset != null) {
                                    sparseHeaders.add(new TarArchiveStructSparse(offset, 0L));
                                }
                                offset = Long.valueOf(value);
                            }
                            if (keyword.equals("GNU.sparse.numbytes")) {
                                if (offset == null) {
                                    throw new IOException("Failed to read Paxheader.GNU.sparse.offset is expected before GNU.sparse.numbytes shows up.");
                                }
                                sparseHeaders.add(new TarArchiveStructSparse(offset, Long.parseLong(value)));
                                offset = null;
                            }
                            break;
                        }
                        else {
                            coll.write((byte)ch);
                        }
                    }
                    break;
                }
                len *= 10;
                len += ch - 48;
            }
            if (ch == -1) {
                if (offset != null) {
                    sparseHeaders.add(new TarArchiveStructSparse(offset, 0L));
                }
                return headers;
            }
        }
    }
    
    private void applyPaxHeadersToCurrentEntry(final Map<String, String> headers, final List<TarArchiveStructSparse> sparseHeaders) {
        this.currEntry.updateEntryFromPaxHeaders(headers);
        this.currEntry.setSparseHeaders(sparseHeaders);
    }
    
    private void readOldGNUSparse() throws IOException {
        if (this.currEntry.isExtended()) {
            TarArchiveSparseEntry entry;
            do {
                final byte[] headerBuf = this.getRecord();
                if (headerBuf == null) {
                    this.currEntry = null;
                    break;
                }
                entry = new TarArchiveSparseEntry(headerBuf);
                this.currEntry.getSparseHeaders().addAll(entry.getSparseHeaders());
            } while (entry.isExtended());
        }
        this.buildSparseInputStreams();
    }
    
    private boolean isDirectory() {
        return this.currEntry != null && this.currEntry.isDirectory();
    }
    
    @Override
    public ArchiveEntry getNextEntry() throws IOException {
        return this.getNextTarEntry();
    }
    
    private void tryToConsumeSecondEOFRecord() throws IOException {
        boolean shouldReset = true;
        final boolean marked = this.inputStream.markSupported();
        if (marked) {
            this.inputStream.mark(this.recordSize);
        }
        try {
            shouldReset = !this.isEOFRecord(this.readRecord());
        }
        finally {
            if (shouldReset && marked) {
                this.pushedBackBytes(this.recordSize);
                this.inputStream.reset();
            }
        }
    }
    
    @Override
    public int read(final byte[] buf, final int offset, int numToRead) throws IOException {
        if (numToRead == 0) {
            return 0;
        }
        int totalRead = 0;
        if (this.isAtEOF() || this.isDirectory()) {
            return -1;
        }
        if (this.currEntry == null) {
            throw new IllegalStateException("No current tar entry");
        }
        if (!this.currEntry.isSparse()) {
            if (this.entryOffset >= this.entrySize) {
                return -1;
            }
        }
        else if (this.entryOffset >= this.currEntry.getRealSize()) {
            return -1;
        }
        numToRead = Math.min(numToRead, this.available());
        if (this.currEntry.isSparse()) {
            totalRead = this.readSparse(buf, offset, numToRead);
        }
        else {
            totalRead = this.inputStream.read(buf, offset, numToRead);
        }
        if (totalRead == -1) {
            if (numToRead > 0) {
                throw new IOException("Truncated TAR archive");
            }
            this.setAtEOF(true);
        }
        else {
            this.count(totalRead);
            this.entryOffset += totalRead;
        }
        return totalRead;
    }
    
    private int readSparse(final byte[] buf, final int offset, final int numToRead) throws IOException {
        if (this.sparseInputStreams == null || this.sparseInputStreams.size() == 0) {
            return this.inputStream.read(buf, offset, numToRead);
        }
        if (this.currentSparseInputStreamIndex >= this.sparseInputStreams.size()) {
            return -1;
        }
        final InputStream currentInputStream = this.sparseInputStreams.get(this.currentSparseInputStreamIndex);
        final int readLen = currentInputStream.read(buf, offset, numToRead);
        if (this.currentSparseInputStreamIndex == this.sparseInputStreams.size() - 1) {
            return readLen;
        }
        if (readLen == -1) {
            ++this.currentSparseInputStreamIndex;
            return this.readSparse(buf, offset, numToRead);
        }
        if (readLen >= numToRead) {
            return readLen;
        }
        ++this.currentSparseInputStreamIndex;
        final int readLenOfNext = this.readSparse(buf, offset + readLen, numToRead - readLen);
        if (readLenOfNext == -1) {
            return readLen;
        }
        return readLen + readLenOfNext;
    }
    
    @Override
    public boolean canReadEntryData(final ArchiveEntry ae) {
        if (ae instanceof TarArchiveEntry) {
            final TarArchiveEntry te = (TarArchiveEntry)ae;
            return !te.isSparse();
        }
        return false;
    }
    
    public TarArchiveEntry getCurrentEntry() {
        return this.currEntry;
    }
    
    protected final void setCurrentEntry(final TarArchiveEntry e) {
        this.currEntry = e;
    }
    
    protected final boolean isAtEOF() {
        return this.hasHitEOF;
    }
    
    protected final void setAtEOF(final boolean b) {
        this.hasHitEOF = b;
    }
    
    private void consumeRemainderOfLastBlock() throws IOException {
        final long bytesReadOfLastBlock = this.getBytesRead() % this.blockSize;
        if (bytesReadOfLastBlock > 0L) {
            final long skipped = IOUtils.skip(this.inputStream, this.blockSize - bytesReadOfLastBlock);
            this.count(skipped);
        }
    }
    
    public static boolean matches(final byte[] signature, final int length) {
        return length >= 265 && ((ArchiveUtils.matchAsciiBuffer("ustar\u0000", signature, 257, 6) && ArchiveUtils.matchAsciiBuffer("00", signature, 263, 2)) || (ArchiveUtils.matchAsciiBuffer("ustar ", signature, 257, 6) && (ArchiveUtils.matchAsciiBuffer(" \u0000", signature, 263, 2) || ArchiveUtils.matchAsciiBuffer("0\u0000", signature, 263, 2))) || (ArchiveUtils.matchAsciiBuffer("ustar\u0000", signature, 257, 6) && ArchiveUtils.matchAsciiBuffer("\u0000\u0000", signature, 263, 2)));
    }
    
    private void buildSparseInputStreams() throws IOException {
        this.currentSparseInputStreamIndex = -1;
        this.sparseInputStreams = new ArrayList<InputStream>();
        final List<TarArchiveStructSparse> sparseHeaders = this.currEntry.getSparseHeaders();
        if (sparseHeaders != null && sparseHeaders.size() > 1) {
            final Comparator<TarArchiveStructSparse> sparseHeaderComparator = new Comparator<TarArchiveStructSparse>() {
                @Override
                public int compare(final TarArchiveStructSparse p, final TarArchiveStructSparse q) {
                    final Long pOffset = p.getOffset();
                    final Long qOffset = q.getOffset();
                    return pOffset.compareTo(qOffset);
                }
            };
            Collections.sort(sparseHeaders, sparseHeaderComparator);
        }
        if (sparseHeaders != null) {
            final InputStream zeroInputStream = new TarArchiveSparseZeroInputStream();
            long offset = 0L;
            for (final TarArchiveStructSparse sparseHeader : sparseHeaders) {
                if (sparseHeader.getOffset() == 0L && sparseHeader.getNumbytes() == 0L) {
                    break;
                }
                if (sparseHeader.getOffset() - offset < 0L) {
                    throw new IOException("Corrupted struct sparse detected");
                }
                if (sparseHeader.getOffset() - offset > 0L) {
                    this.sparseInputStreams.add(new BoundedInputStream(zeroInputStream, sparseHeader.getOffset() - offset));
                }
                if (sparseHeader.getNumbytes() > 0L) {
                    this.sparseInputStreams.add(new BoundedInputStream(this.inputStream, sparseHeader.getNumbytes()));
                }
                offset = sparseHeader.getOffset() + sparseHeader.getNumbytes();
            }
        }
        if (this.sparseInputStreams.size() > 0) {
            this.currentSparseInputStreamIndex = 0;
        }
    }
    
    private static class TarArchiveSparseZeroInputStream extends InputStream
    {
        @Override
        public int read() throws IOException {
            return 0;
        }
        
        @Override
        public long skip(final long n) {
            return n;
        }
    }
}
