// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.ole2;

import com.twelvemonkeys.io.Seekable;
import com.twelvemonkeys.lang.StringUtil;
import java.util.TreeSet;
import java.util.SortedSet;
import com.twelvemonkeys.io.LittleEndianDataInputStream;
import java.io.ByteArrayInputStream;
import java.util.Arrays;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import com.twelvemonkeys.lang.Validate;
import javax.imageio.stream.ImageInputStream;
import com.twelvemonkeys.io.SeekableInputStream;
import com.twelvemonkeys.io.MemoryCacheSeekableStream;
import java.io.InputStream;
import java.io.IOException;
import com.twelvemonkeys.io.LittleEndianRandomAccessFile;
import com.twelvemonkeys.io.FileUtil;
import java.io.File;
import java.util.UUID;
import java.io.DataInput;

public final class CompoundDocument implements AutoCloseable
{
    static final byte[] MAGIC;
    private static final int FREE_SID = -1;
    private static final int END_OF_CHAIN_SID = -2;
    private static final int SAT_SECTOR_SID = -3;
    private static final int MSAT_SECTOR_SID = -4;
    public static final int HEADER_SIZE = 512;
    public static final long EPOCH_OFFSET = -11644477200000L;
    private final DataInput input;
    private UUID uUID;
    private int sectorSize;
    private int shortSectorSize;
    private int directorySId;
    private int minStreamSize;
    private int shortSATSId;
    private int shortSATSize;
    private int[] masterSAT;
    private int[] SAT;
    private int[] shortSAT;
    private Entry rootEntry;
    private SIdChain shortStreamSIdChain;
    private SIdChain directorySIdChain;
    
    public CompoundDocument(final File file) throws IOException {
        this.input = new LittleEndianRandomAccessFile(FileUtil.resolve(file), "r");
        this.readHeader();
    }
    
    public CompoundDocument(final InputStream inputStream) throws IOException {
        this(new MemoryCacheSeekableStream(inputStream));
    }
    
    CompoundDocument(final SeekableInputStream seekableInputStream) throws IOException {
        this.input = new SeekableLittleEndianDataInputStream(seekableInputStream);
        this.readHeader();
    }
    
    public CompoundDocument(final ImageInputStream imageInputStream) throws IOException {
        this.input = Validate.notNull(imageInputStream, "input");
        imageInputStream.setByteOrder(ByteOrder.LITTLE_ENDIAN);
        this.readHeader();
    }
    
    @Override
    public void close() throws IOException {
        if (this.input instanceof RandomAccessFile) {
            ((RandomAccessFile)this.input).close();
        }
        else if (this.input instanceof LittleEndianRandomAccessFile) {
            ((LittleEndianRandomAccessFile)this.input).close();
        }
    }
    
    public static boolean canRead(final DataInput dataInput) {
        return canRead(dataInput, true);
    }
    
    private static boolean canRead(final DataInput dataInput, final boolean b) {
        long n = -1L;
        if (b) {
            try {
                if (dataInput instanceof InputStream && ((InputStream)dataInput).markSupported()) {
                    ((InputStream)dataInput).mark(8);
                }
                else if (dataInput instanceof ImageInputStream) {
                    ((ImageInputStream)dataInput).mark();
                }
                else if (dataInput instanceof RandomAccessFile) {
                    n = ((RandomAccessFile)dataInput).getFilePointer();
                }
                else {
                    if (!(dataInput instanceof LittleEndianRandomAccessFile)) {
                        return false;
                    }
                    n = ((LittleEndianRandomAccessFile)dataInput).getFilePointer();
                }
            }
            catch (final IOException ex) {
                return false;
            }
        }
        try {
            final byte[] a = new byte[8];
            dataInput.readFully(a);
            return Arrays.equals(a, CompoundDocument.MAGIC);
        }
        catch (final IOException ex2) {
            if (b) {
                try {
                    if (dataInput instanceof InputStream && ((InputStream)dataInput).markSupported()) {
                        ((InputStream)dataInput).reset();
                    }
                    else if (dataInput instanceof ImageInputStream) {
                        ((ImageInputStream)dataInput).reset();
                    }
                    else if (dataInput instanceof RandomAccessFile) {
                        ((RandomAccessFile)dataInput).seek(n);
                    }
                    else if (dataInput instanceof LittleEndianRandomAccessFile) {
                        ((LittleEndianRandomAccessFile)dataInput).seek(n);
                    }
                }
                catch (final IOException ex3) {
                    ex3.printStackTrace();
                }
            }
        }
        finally {
            if (b) {
                try {
                    if (dataInput instanceof InputStream && ((InputStream)dataInput).markSupported()) {
                        ((InputStream)dataInput).reset();
                    }
                    else if (dataInput instanceof ImageInputStream) {
                        ((ImageInputStream)dataInput).reset();
                    }
                    else if (dataInput instanceof RandomAccessFile) {
                        ((RandomAccessFile)dataInput).seek(n);
                    }
                    else if (dataInput instanceof LittleEndianRandomAccessFile) {
                        ((LittleEndianRandomAccessFile)dataInput).seek(n);
                    }
                }
                catch (final IOException ex4) {
                    ex4.printStackTrace();
                }
            }
        }
        return false;
    }
    
    private void readHeader() throws IOException {
        if (this.masterSAT != null) {
            return;
        }
        if (!canRead(this.input, false)) {
            throw new CorruptDocumentException("Not an OLE 2 Compound Document");
        }
        this.uUID = new UUID(this.input.readLong(), this.input.readLong());
        this.input.readUnsignedShort();
        this.input.readUnsignedShort();
        final int unsignedShort = this.input.readUnsignedShort();
        if (unsignedShort == 65535) {
            throw new CorruptDocumentException("Cannot read big endian OLE 2 Compound Documents");
        }
        if (unsignedShort != 65534) {
            throw new CorruptDocumentException(String.format("Unknown byte order marker: 0x%04x, expected 0xfffe or 0xffff", unsignedShort));
        }
        this.sectorSize = 1 << this.input.readUnsignedShort();
        this.shortSectorSize = 1 << this.input.readUnsignedShort();
        if (this.skipBytesFully(10) != 10) {
            throw new CorruptDocumentException();
        }
        final int int1 = this.input.readInt();
        this.directorySId = this.input.readInt();
        if (this.skipBytesFully(4) != 4) {
            throw new CorruptDocumentException();
        }
        this.minStreamSize = this.input.readInt();
        this.shortSATSId = this.input.readInt();
        this.shortSATSize = this.input.readInt();
        final int int2 = this.input.readInt();
        final int int3 = this.input.readInt();
        this.masterSAT = new int[int1];
        final int min = Math.min(int1, 109);
        for (int i = 0; i < min; ++i) {
            this.masterSAT[i] = this.input.readInt();
        }
        if (int2 == -2) {
            final int n = 436 - int1 * 4;
            if (this.skipBytesFully(n) != n) {
                throw new CorruptDocumentException();
            }
        }
        else {
            this.seekToSId(int2, -1L);
            int n2 = min;
            for (int j = 0; j < int3; ++j) {
                for (int k = 0; k < 127; ++k) {
                    final int int4 = this.input.readInt();
                    switch (int4) {
                        case -1: {
                            break;
                        }
                        default: {
                            this.masterSAT[n2++] = int4;
                            break;
                        }
                    }
                }
                final int int5 = this.input.readInt();
                if (int5 == -2) {
                    break;
                }
                this.seekToSId(int5, -1L);
            }
        }
    }
    
    private int skipBytesFully(final int n) throws IOException {
        int i;
        int skipBytes;
        for (i = n; i > 0; i -= skipBytes) {
            skipBytes = this.input.skipBytes(n);
            if (skipBytes <= 0) {
                break;
            }
        }
        return n - i;
    }
    
    private void readSAT() throws IOException {
        if (this.SAT != null) {
            return;
        }
        final int n = this.sectorSize / 4;
        this.SAT = new int[this.masterSAT.length * n];
        for (int i = 0; i < this.masterSAT.length; ++i) {
            this.seekToSId(this.masterSAT[i], -1L);
            for (int j = 0; j < n; ++j) {
                this.SAT[j + i * n] = this.input.readInt();
            }
        }
        final SIdChain sIdChain = this.getSIdChain(this.shortSATSId, -1L);
        this.shortSAT = new int[this.shortSATSize * n];
        for (int k = 0; k < this.shortSATSize; ++k) {
            this.seekToSId(sIdChain.get(k), -1L);
            for (int l = 0; l < n; ++l) {
                this.shortSAT[l + k * n] = this.input.readInt();
            }
        }
    }
    
    private SIdChain getSIdChain(final int n, final long n2) throws IOException {
        final SIdChain sIdChain = new SIdChain();
        final int[] array = this.isShortStream(n2) ? this.shortSAT : this.SAT;
        for (int n3 = n; n3 != -2 && n3 != -1; n3 = array[n3]) {
            sIdChain.addSID(n3);
        }
        return sIdChain;
    }
    
    private boolean isShortStream(final long n) {
        return n != -1L && n < this.minStreamSize;
    }
    
    private void seekToSId(final int n, final long n2) throws IOException {
        long n5;
        if (this.isShortStream(n2)) {
            final Entry rootEntry = this.getRootEntry();
            if (this.shortStreamSIdChain == null) {
                this.shortStreamSIdChain = this.getSIdChain(rootEntry.startSId, rootEntry.streamSize);
            }
            final int n3 = this.sectorSize / this.shortSectorSize;
            final int n4 = n / n3;
            n5 = 512L + this.shortStreamSIdChain.get(n4) * (long)this.sectorSize + (n - n4 * n3) * (long)this.shortSectorSize;
        }
        else {
            n5 = 512L + n * (long)this.sectorSize;
        }
        if (this.input instanceof LittleEndianRandomAccessFile) {
            ((LittleEndianRandomAccessFile)this.input).seek(n5);
        }
        else if (this.input instanceof ImageInputStream) {
            ((ImageInputStream)this.input).seek(n5);
        }
        else {
            ((SeekableLittleEndianDataInputStream)this.input).seek(n5);
        }
    }
    
    private void seekToDId(final int n) throws IOException {
        if (this.directorySIdChain == null) {
            this.directorySIdChain = this.getSIdChain(this.directorySId, -1L);
        }
        final int n2 = this.sectorSize / 128;
        final int n3 = n / n2;
        final int n4 = n - n3 * n2;
        this.seekToSId(this.directorySIdChain.get(n3), -1L);
        if (this.input instanceof LittleEndianRandomAccessFile) {
            final LittleEndianRandomAccessFile littleEndianRandomAccessFile = (LittleEndianRandomAccessFile)this.input;
            littleEndianRandomAccessFile.seek(littleEndianRandomAccessFile.getFilePointer() + n4 * 128);
        }
        else if (this.input instanceof ImageInputStream) {
            final ImageInputStream imageInputStream = (ImageInputStream)this.input;
            imageInputStream.seek(imageInputStream.getStreamPosition() + n4 * 128);
        }
        else {
            final SeekableLittleEndianDataInputStream seekableLittleEndianDataInputStream = (SeekableLittleEndianDataInputStream)this.input;
            seekableLittleEndianDataInputStream.seek(seekableLittleEndianDataInputStream.getStreamPosition() + n4 * 128);
        }
    }
    
    SeekableInputStream getInputStreamForSId(final int n, final int n2) throws IOException {
        return new MemoryCacheSeekableStream(new Stream(this.getSIdChain(n, n2), n2, (n2 < this.minStreamSize) ? this.shortSectorSize : this.sectorSize, this));
    }
    
    private InputStream getDirectoryStreamForDId(final int n) throws IOException {
        final byte[] buf = new byte[128];
        this.seekToDId(n);
        this.input.readFully(buf);
        return new ByteArrayInputStream(buf);
    }
    
    Entry getEntry(final int n, final Entry parent) throws IOException {
        final Entry entry = Entry.readEntry(new LittleEndianDataInputStream(this.getDirectoryStreamForDId(n)));
        entry.parent = parent;
        entry.document = this;
        return entry;
    }
    
    SortedSet<Entry> getEntries(final int n, final Entry entry) throws IOException {
        return this.getEntriesRecursive(n, entry, new TreeSet<Entry>());
    }
    
    private SortedSet<Entry> getEntriesRecursive(final int i, final Entry entry, final SortedSet<Entry> set) throws IOException {
        final Entry entry2 = this.getEntry(i, entry);
        if (!set.add(entry2)) {
            throw new CorruptDocumentException("Cyclic chain reference for entry: " + i);
        }
        if (entry2.prevDId != -1) {
            this.getEntriesRecursive(entry2.prevDId, entry, set);
        }
        if (entry2.nextDId != -1) {
            this.getEntriesRecursive(entry2.nextDId, entry, set);
        }
        return set;
    }
    
    Entry getEntry(final String str) throws IOException {
        if (StringUtil.isEmpty(str) || !str.startsWith("/")) {
            throw new IllegalArgumentException("Path must be absolute, and contain a valid path: " + str);
        }
        Entry entry = this.getRootEntry();
        if (str.equals("/")) {
            return entry;
        }
        final String[] stringArray = StringUtil.toStringArray(str, "/");
        for (int length = stringArray.length, i = 0; i < length; ++i) {
            entry = entry.getChildEntry(stringArray[i]);
            if (entry == null) {
                break;
            }
        }
        return entry;
    }
    
    public Entry getRootEntry() throws IOException {
        if (this.rootEntry == null) {
            this.readSAT();
            this.rootEntry = this.getEntry(0, null);
            if (this.rootEntry.type != 5) {
                throw new CorruptDocumentException("Invalid root storage type: " + this.rootEntry.type);
            }
        }
        return this.rootEntry;
    }
    
    @Override
    public String toString() {
        return String.format("%s[uuid: %s, sector size: %d/%d bytes, directory SID: %d, master SAT: %s entries]", this.getClass().getSimpleName(), this.uUID, this.sectorSize, this.shortSectorSize, this.directorySId, this.masterSAT.length);
    }
    
    public static long toJavaTimeInMillis(final long n) {
        if (n == 0L) {
            return 0L;
        }
        return (n >> 1) / 5000L - 11644477200000L;
    }
    
    static {
        MAGIC = new byte[] { -48, -49, 17, -32, -95, -79, 26, -31 };
    }
    
    static class Stream extends InputStream
    {
        private final SIdChain chain;
        private final CompoundDocument document;
        private final long length;
        private long streamPos;
        private int nextSectorPos;
        private byte[] buffer;
        private int bufferPos;
        
        public Stream(final SIdChain chain, final int n, final int n2, final CompoundDocument document) {
            this.chain = chain;
            this.length = n;
            this.buffer = new byte[n2];
            this.bufferPos = this.buffer.length;
            this.document = document;
        }
        
        @Override
        public int available() throws IOException {
            return (int)Math.min(this.buffer.length - this.bufferPos, this.length - this.streamPos);
        }
        
        @Override
        public int read() throws IOException {
            if (this.available() <= 0 && !this.fillBuffer()) {
                return -1;
            }
            ++this.streamPos;
            return this.buffer[this.bufferPos++] & 0xFF;
        }
        
        private boolean fillBuffer() throws IOException {
            if (this.streamPos < this.length && this.nextSectorPos < this.chain.length()) {
                synchronized (this.document) {
                    this.document.seekToSId(this.chain.get(this.nextSectorPos), this.length);
                    this.document.input.readFully(this.buffer);
                }
                ++this.nextSectorPos;
                this.bufferPos = 0;
                return true;
            }
            return false;
        }
        
        @Override
        public int read(final byte[] array, final int n, final int a) throws IOException {
            if (this.available() <= 0 && !this.fillBuffer()) {
                return -1;
            }
            final int min = Math.min(a, this.available());
            System.arraycopy(this.buffer, this.bufferPos, array, n, min);
            this.bufferPos += min;
            this.streamPos += min;
            return min;
        }
        
        @Override
        public void close() throws IOException {
            this.buffer = null;
        }
    }
    
    static class SeekableLittleEndianDataInputStream extends LittleEndianDataInputStream implements Seekable
    {
        private final SeekableInputStream seekable;
        
        public SeekableLittleEndianDataInputStream(final SeekableInputStream seekable) {
            super(seekable);
            this.seekable = seekable;
        }
        
        @Override
        public void seek(final long n) throws IOException {
            this.seekable.seek(n);
        }
        
        @Override
        public boolean isCachedFile() {
            return this.seekable.isCachedFile();
        }
        
        @Override
        public boolean isCachedMemory() {
            return this.seekable.isCachedMemory();
        }
        
        @Override
        public boolean isCached() {
            return this.seekable.isCached();
        }
        
        @Override
        public long getStreamPosition() throws IOException {
            return this.seekable.getStreamPosition();
        }
        
        @Override
        public long getFlushedPosition() throws IOException {
            return this.seekable.getFlushedPosition();
        }
        
        @Override
        public void flushBefore(final long n) throws IOException {
            this.seekable.flushBefore(n);
        }
        
        @Override
        public void flush() throws IOException {
            this.seekable.flush();
        }
        
        @Override
        public void reset() throws IOException {
            this.seekable.reset();
        }
        
        @Override
        public void mark() {
            this.seekable.mark();
        }
    }
}
