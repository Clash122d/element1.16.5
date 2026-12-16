// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.nio.charset.StandardCharsets;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.BitSet;

public final class Chunk
{
    public static final int MAX_ID = 67108863;
    static final int MAX_HEADER_LENGTH = 1024;
    static final int FOOTER_LENGTH = 128;
    private static final String ATTR_CHUNK = "chunk";
    private static final String ATTR_BLOCK = "block";
    private static final String ATTR_LEN = "len";
    private static final String ATTR_MAP = "map";
    private static final String ATTR_MAX = "max";
    private static final String ATTR_NEXT = "next";
    private static final String ATTR_PAGES = "pages";
    private static final String ATTR_ROOT = "root";
    private static final String ATTR_TIME = "time";
    private static final String ATTR_VERSION = "version";
    private static final String ATTR_LIVE_MAX = "liveMax";
    private static final String ATTR_LIVE_PAGES = "livePages";
    private static final String ATTR_UNUSED = "unused";
    private static final String ATTR_UNUSED_AT_VERSION = "unusedAtVersion";
    private static final String ATTR_PIN_COUNT = "pinCount";
    private static final String ATTR_TOC = "toc";
    private static final String ATTR_OCCUPANCY = "occupancy";
    private static final String ATTR_FLETCHER = "fletcher";
    public final int id;
    public volatile long block;
    public int len;
    int pageCount;
    int pageCountLive;
    int tocPos;
    BitSet occupancy;
    public long maxLen;
    public long maxLenLive;
    int collectPriority;
    long layoutRootPos;
    public long version;
    public long time;
    public long unused;
    long unusedAtVersion;
    public int mapId;
    public long next;
    private int pinCount;
    
    private Chunk(final String s) {
        this(DataUtils.parseMap(s), true);
    }
    
    Chunk(final Map<String, String> map) {
        this(map, false);
    }
    
    private Chunk(final Map<String, String> map, final boolean b) {
        this(DataUtils.readHexInt(map, "chunk", 0));
        this.block = DataUtils.readHexLong(map, "block", 0L);
        this.version = DataUtils.readHexLong(map, "version", this.id);
        if (b) {
            this.len = DataUtils.readHexInt(map, "len", 0);
            this.pageCount = DataUtils.readHexInt(map, "pages", 0);
            this.pageCountLive = DataUtils.readHexInt(map, "livePages", this.pageCount);
            this.mapId = DataUtils.readHexInt(map, "map", 0);
            this.maxLen = DataUtils.readHexLong(map, "max", 0L);
            this.maxLenLive = DataUtils.readHexLong(map, "liveMax", this.maxLen);
            this.layoutRootPos = DataUtils.readHexLong(map, "root", 0L);
            this.time = DataUtils.readHexLong(map, "time", 0L);
            this.unused = DataUtils.readHexLong(map, "unused", 0L);
            this.unusedAtVersion = DataUtils.readHexLong(map, "unusedAtVersion", 0L);
            this.next = DataUtils.readHexLong(map, "next", 0L);
            this.pinCount = DataUtils.readHexInt(map, "pinCount", 0);
            this.tocPos = DataUtils.readHexInt(map, "toc", 0);
            final byte[] hexBytes = DataUtils.parseHexBytes(map, "occupancy");
            if (hexBytes == null) {
                this.occupancy = new BitSet();
            }
            else {
                this.occupancy = BitSet.valueOf(hexBytes);
                if (this.pageCount - this.pageCountLive != this.occupancy.cardinality()) {
                    throw DataUtils.newMVStoreException(6, "Inconsistent occupancy info {0} - {1} != {2} {3}", this.pageCount, this.pageCountLive, this.occupancy.cardinality(), this);
                }
            }
        }
    }
    
    Chunk(final int n) {
        this.id = n;
        if (n <= 0) {
            throw DataUtils.newMVStoreException(6, "Invalid chunk id {0}", n);
        }
    }
    
    static Chunk readChunkHeader(final ByteBuffer byteBuffer, final long n) {
        final int position = byteBuffer.position();
        final byte[] array = new byte[Math.min(byteBuffer.remaining(), 1024)];
        byteBuffer.get(array);
        try {
            for (int i = 0; i < array.length; ++i) {
                if (array[i] == 10) {
                    byteBuffer.position();
                    return fromString(new String(array, 0, i, StandardCharsets.ISO_8859_1).trim());
                }
            }
        }
        catch (final Exception ex) {
            throw DataUtils.newMVStoreException(6, "File corrupt reading chunk at position {0}", n, ex);
        }
        throw DataUtils.newMVStoreException(6, "File corrupt reading chunk at position {0}", n);
    }
    
    void writeChunkHeader(final WriteBuffer writeBuffer, final int n) {
        final long n2 = writeBuffer.position() + n - 1;
        writeBuffer.put(this.asString().getBytes(StandardCharsets.ISO_8859_1));
        while (writeBuffer.position() < n2) {
            writeBuffer.put((byte)32);
        }
        if (n != 0 && writeBuffer.position() > n2) {
            throw DataUtils.newMVStoreException(3, "Chunk metadata too long", new Object[0]);
        }
        writeBuffer.put((byte)10);
    }
    
    static String getMetaKey(final int i) {
        return "chunk." + Integer.toHexString(i);
    }
    
    public static Chunk fromString(final String s) {
        return new Chunk(s);
    }
    
    int getFillRate() {
        assert this.maxLenLive <= this.maxLen : this.maxLenLive + " > " + this.maxLen;
        if (this.maxLenLive <= 0L) {
            return 0;
        }
        if (this.maxLenLive == this.maxLen) {
            return 100;
        }
        return 1 + (int)(98L * this.maxLenLive / this.maxLen);
    }
    
    @Override
    public int hashCode() {
        return this.id;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof Chunk && ((Chunk)o).id == this.id;
    }
    
    public String asString() {
        final StringBuilder sb = new StringBuilder(240);
        DataUtils.appendMap(sb, "chunk", this.id);
        DataUtils.appendMap(sb, "block", this.block);
        DataUtils.appendMap(sb, "len", this.len);
        if (this.maxLen != this.maxLenLive) {
            DataUtils.appendMap(sb, "liveMax", this.maxLenLive);
        }
        if (this.pageCount != this.pageCountLive) {
            DataUtils.appendMap(sb, "livePages", this.pageCountLive);
        }
        DataUtils.appendMap(sb, "map", this.mapId);
        DataUtils.appendMap(sb, "max", this.maxLen);
        if (this.next != 0L) {
            DataUtils.appendMap(sb, "next", this.next);
        }
        DataUtils.appendMap(sb, "pages", this.pageCount);
        DataUtils.appendMap(sb, "root", this.layoutRootPos);
        DataUtils.appendMap(sb, "time", this.time);
        if (this.unused != 0L) {
            DataUtils.appendMap(sb, "unused", this.unused);
        }
        if (this.unusedAtVersion != 0L) {
            DataUtils.appendMap(sb, "unusedAtVersion", this.unusedAtVersion);
        }
        DataUtils.appendMap(sb, "version", this.version);
        if (this.pinCount > 0) {
            DataUtils.appendMap(sb, "pinCount", this.pinCount);
        }
        if (this.tocPos > 0) {
            DataUtils.appendMap(sb, "toc", this.tocPos);
        }
        if (!this.occupancy.isEmpty()) {
            DataUtils.appendMap(sb, "occupancy", StringUtils.convertBytesToHex(this.occupancy.toByteArray()));
        }
        return sb.toString();
    }
    
    byte[] getFooterBytes() {
        final StringBuilder sb = new StringBuilder(128);
        DataUtils.appendMap(sb, "chunk", this.id);
        DataUtils.appendMap(sb, "block", this.block);
        DataUtils.appendMap(sb, "version", this.version);
        final byte[] bytes = sb.toString().getBytes(StandardCharsets.ISO_8859_1);
        DataUtils.appendMap(sb, "fletcher", DataUtils.getFletcher32(bytes, 0, bytes.length));
        while (sb.length() < 127) {
            sb.append(' ');
        }
        sb.append('\n');
        return sb.toString().getBytes(StandardCharsets.ISO_8859_1);
    }
    
    boolean isSaved() {
        return this.block != Long.MAX_VALUE;
    }
    
    boolean isLive() {
        return this.pageCountLive > 0;
    }
    
    boolean isRewritable() {
        return this.isSaved() && this.isLive() && this.pageCountLive < this.pageCount && this.isEvacuatable();
    }
    
    private boolean isEvacuatable() {
        return this.pinCount == 0;
    }
    
    ByteBuffer readBufferForPage(final FileStore fileStore, final int n, final long l) {
        assert this.isSaved() : this;
        while (true) {
            final long block = this.block;
            try {
                final long n2 = block * 4096L;
                final long i = n2 + this.len * 4096L;
                final long n3 = n2 + n;
                if (n3 < 0L) {
                    throw DataUtils.newMVStoreException(6, "Negative position {0}; p={1}, c={2}", n3, l, this.toString());
                }
                int n4 = DataUtils.getPageMaxLength(l);
                if (n4 == 2097152) {
                    n4 = fileStore.readFully(n3, 128).getInt();
                    n4 += 4;
                }
                final int j = (int)Math.min(i - n3, n4);
                if (j < 0) {
                    throw DataUtils.newMVStoreException(6, "Illegal page length {0} reading at {1}; max pos {2} ", j, n3, i);
                }
                final ByteBuffer fully = fileStore.readFully(n3, j);
                if (block == this.block) {
                    return fully;
                }
                continue;
            }
            catch (final MVStoreException ex) {
                if (block == this.block) {
                    throw ex;
                }
                continue;
            }
        }
    }
    
    long[] readToC(final FileStore fileStore) {
        assert this.isSaved() : this;
        assert this.tocPos > 0;
        while (true) {
            final long block = this.block;
            try {
                final long n = block * 4096L + this.tocPos;
                final int n2 = this.pageCount * 8;
                final long[] dst = new long[this.pageCount];
                fileStore.readFully(n, n2).asLongBuffer().get(dst);
                if (block == this.block) {
                    return dst;
                }
                continue;
            }
            catch (final MVStoreException ex) {
                if (block == this.block) {
                    throw ex;
                }
                continue;
            }
        }
    }
    
    void accountForWrittenPage(final int n, final boolean b) {
        this.maxLen += n;
        ++this.pageCount;
        this.maxLenLive += n;
        ++this.pageCountLive;
        if (b) {
            ++this.pinCount;
        }
        assert this.pageCount - this.pageCountLive == this.occupancy.cardinality() : this.pageCount + " - " + this.pageCountLive + " <> " + this.occupancy.cardinality() + " : " + this.occupancy;
    }
    
    boolean accountForRemovedPage(final int n, final int n2, final boolean b, final long unused, final long unusedAtVersion) {
        assert this.isSaved() : this;
        if (this.tocPos > 0) {
            assert n >= 0 && n < this.pageCount : n + " // " + this.pageCount;
            assert !this.occupancy.get(n) : n + " " + this + " " + this.occupancy;
            assert this.pageCount - this.pageCountLive == this.occupancy.cardinality() : this.pageCount + " - " + this.pageCountLive + " <> " + this.occupancy.cardinality() + " : " + this.occupancy;
            this.occupancy.set(n);
        }
        this.maxLenLive -= n2;
        --this.pageCountLive;
        if (b) {
            --this.pinCount;
        }
        if (this.unusedAtVersion < unusedAtVersion) {
            this.unusedAtVersion = unusedAtVersion;
        }
        assert this.pinCount >= 0 : this;
        assert this.pageCountLive >= 0 : this;
        assert this.pinCount <= this.pageCountLive : this;
        assert this.maxLenLive >= 0L : this;
        assert this.pageCountLive == 0 == (this.maxLenLive == 0L) : this;
        if (!this.isLive()) {
            this.unused = unused;
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return this.asString();
    }
    
    public static final class PositionComparator implements Comparator<Chunk>
    {
        public static final Comparator<Chunk> INSTANCE;
        
        private PositionComparator() {
        }
        
        @Override
        public int compare(final Chunk chunk, final Chunk chunk2) {
            return Long.compare(chunk.block, chunk2.block);
        }
        
        static {
            INSTANCE = new PositionComparator();
        }
    }
}
