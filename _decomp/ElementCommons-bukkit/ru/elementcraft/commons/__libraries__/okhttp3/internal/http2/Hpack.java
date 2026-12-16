// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.http2;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.okio.BufferedSink;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmOverloads;
import ru.elementcraft.commons.__libraries__.okio.Okio;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.okio.Source;
import kotlin.jvm.JvmField;
import ru.elementcraft.commons.__libraries__.okio.BufferedSource;
import java.util.List;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import java.util.Collections;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Hpack;", "", "()V", "NAME_TO_FIRST_INDEX", "", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "", "getNAME_TO_FIRST_INDEX", "()Ljava/util/Map;", "PREFIX_4_BITS", "PREFIX_5_BITS", "PREFIX_6_BITS", "PREFIX_7_BITS", "SETTINGS_HEADER_TABLE_SIZE", "SETTINGS_HEADER_TABLE_SIZE_LIMIT", "STATIC_HEADER_TABLE", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "getSTATIC_HEADER_TABLE", "()[Lokhttp3/internal/http2/Header;", "[Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "checkLowercase", "name", "nameToFirstIndex", "Reader", "Writer", "okhttp" })
public final class Hpack
{
    @NotNull
    public static final Hpack INSTANCE;
    private static final int PREFIX_4_BITS = 15;
    private static final int PREFIX_5_BITS = 31;
    private static final int PREFIX_6_BITS = 63;
    private static final int PREFIX_7_BITS = 127;
    private static final int SETTINGS_HEADER_TABLE_SIZE = 4096;
    private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT = 16384;
    @NotNull
    private static final Header[] STATIC_HEADER_TABLE;
    @NotNull
    private static final Map<ByteString, Integer> NAME_TO_FIRST_INDEX;
    
    private Hpack() {
    }
    
    @NotNull
    public final Header[] getSTATIC_HEADER_TABLE() {
        return Hpack.STATIC_HEADER_TABLE;
    }
    
    @NotNull
    public final Map<ByteString, Integer> getNAME_TO_FIRST_INDEX() {
        return Hpack.NAME_TO_FIRST_INDEX;
    }
    
    private final Map<ByteString, Integer> nameToFirstIndex() {
        final LinkedHashMap result = new LinkedHashMap(Hpack.STATIC_HEADER_TABLE.length);
        for (int i = 0; i < Hpack.STATIC_HEADER_TABLE.length; ++i) {
            if (!result.containsKey(Hpack.STATIC_HEADER_TABLE[i].name)) {
                result.put(Hpack.STATIC_HEADER_TABLE[i].name, i);
            }
        }
        final Map<Object, Object> unmodifiableMap = (Map<Object, Object>)Collections.unmodifiableMap((Map<? extends ByteString, ? extends Integer>)result);
        Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap(result)");
        return (Map<ByteString, Integer>)unmodifiableMap;
    }
    
    @NotNull
    public final ByteString checkLowercase(@NotNull final ByteString name) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        for (int i = 0; i < name.size(); ++i) {
            final byte byte1 = name.getByte(i);
            if (65 <= byte1 && byte1 < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.utf8());
            }
        }
        return name;
    }
    
    static {
        INSTANCE = new Hpack();
        STATIC_HEADER_TABLE = new Header[] { new Header(Header.TARGET_AUTHORITY, ""), new Header(Header.TARGET_METHOD, "GET"), new Header(Header.TARGET_METHOD, "POST"), new Header(Header.TARGET_PATH, "/"), new Header(Header.TARGET_PATH, "/index.html"), new Header(Header.TARGET_SCHEME, "http"), new Header(Header.TARGET_SCHEME, "https"), new Header(Header.RESPONSE_STATUS, "200"), new Header(Header.RESPONSE_STATUS, "204"), new Header(Header.RESPONSE_STATUS, "206"), new Header(Header.RESPONSE_STATUS, "304"), new Header(Header.RESPONSE_STATUS, "400"), new Header(Header.RESPONSE_STATUS, "404"), new Header(Header.RESPONSE_STATUS, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "") };
        NAME_TO_FIRST_INDEX = Hpack.INSTANCE.nameToFirstIndex();
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\nH\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010!\u001a\u00020\u0005H\u0002J\u0006\u0010\"\u001a\u00020\u001cJ\u0006\u0010#\u001a\u00020\u0013J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0016\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005J\u0010\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0005H\u0002J\b\u0010*\u001a\u00020\u0013H\u0002J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\b\u0010,\u001a\u00020\u0013H\u0002R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Hpack$Reader;", "", "source", "Lru/elementcraft/commons/__libraries__/okio/Source;", "headerTableSizeSetting", "", "maxDynamicTableByteCount", "(Lokio/Source;II)V", "dynamicTable", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "[Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "dynamicTableByteCount", "headerCount", "headerList", "", "nextHeaderIndex", "Lru/elementcraft/commons/__libraries__/okio/BufferedSource;", "adjustDynamicTableByteCount", "", "clearDynamicTable", "dynamicTableIndex", "index", "evictToRecoverBytes", "bytesToRecover", "getAndResetHeaderList", "", "getName", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "insertIntoDynamicTable", "entry", "isStaticHeader", "", "readByte", "readByteString", "readHeaders", "readIndexedHeader", "readInt", "firstByte", "prefixMask", "readLiteralHeaderWithIncrementalIndexingIndexedName", "nameIndex", "readLiteralHeaderWithIncrementalIndexingNewName", "readLiteralHeaderWithoutIndexingIndexedName", "readLiteralHeaderWithoutIndexingNewName", "okhttp" })
    public static final class Reader
    {
        private final int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        @NotNull
        private final List<Header> headerList;
        @NotNull
        private final BufferedSource source;
        @JvmField
        @NotNull
        public Header[] dynamicTable;
        private int nextHeaderIndex;
        @JvmField
        public int headerCount;
        @JvmField
        public int dynamicTableByteCount;
        
        @JvmOverloads
        public Reader(@NotNull final Source source, final int headerTableSizeSetting, final int maxDynamicTableByteCount) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.headerTableSizeSetting = headerTableSizeSetting;
            this.maxDynamicTableByteCount = maxDynamicTableByteCount;
            this.headerList = new ArrayList<Header>();
            this.source = Okio.buffer(source);
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = this.dynamicTable.length - 1;
        }
        
        @NotNull
        public final List<Header> getAndResetHeaderList() {
            final List result = CollectionsKt___CollectionsKt.toList((Iterable<?>)this.headerList);
            this.headerList.clear();
            return result;
        }
        
        public final int maxDynamicTableByteCount() {
            return this.maxDynamicTableByteCount;
        }
        
        private final void adjustDynamicTableByteCount() {
            if (this.maxDynamicTableByteCount < this.dynamicTableByteCount) {
                if (this.maxDynamicTableByteCount == 0) {
                    this.clearDynamicTable();
                }
                else {
                    this.evictToRecoverBytes(this.dynamicTableByteCount - this.maxDynamicTableByteCount);
                }
            }
        }
        
        private final void clearDynamicTable() {
            ArraysKt___ArraysJvmKt.fill$default(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }
        
        private final int evictToRecoverBytes(final int bytesToRecover) {
            int bytesToRecover2 = bytesToRecover;
            int entriesToEvict = 0;
            if (bytesToRecover2 > 0) {
                Header toEvict;
                for (int j = this.dynamicTable.length - 1; j >= this.nextHeaderIndex && bytesToRecover2 > 0; bytesToRecover2 -= toEvict.hpackSize, this.dynamicTableByteCount -= toEvict.hpackSize, --this.headerCount, ++entriesToEvict, --j) {
                    final Header object = this.dynamicTable[j];
                    Intrinsics.checkNotNull(object);
                    toEvict = object;
                }
                System.arraycopy(this.dynamicTable, this.nextHeaderIndex + 1, this.dynamicTable, this.nextHeaderIndex + 1 + entriesToEvict, this.headerCount);
                this.nextHeaderIndex += entriesToEvict;
            }
            return entriesToEvict;
        }
        
        public final void readHeaders() throws IOException {
            while (!this.source.exhausted()) {
                final int b = Util.and(this.source.readByte(), 255);
                if (b == 128) {
                    throw new IOException("index == 0");
                }
                if ((b & 0x80) == 0x80) {
                    final int index = this.readInt(b, 127);
                    this.readIndexedHeader(index - 1);
                }
                else if (b == 64) {
                    this.readLiteralHeaderWithIncrementalIndexingNewName();
                }
                else if ((b & 0x40) == 0x40) {
                    final int index = this.readInt(b, 63);
                    this.readLiteralHeaderWithIncrementalIndexingIndexedName(index - 1);
                }
                else if ((b & 0x20) == 0x20) {
                    this.maxDynamicTableByteCount = this.readInt(b, 31);
                    if (this.maxDynamicTableByteCount < 0 || this.maxDynamicTableByteCount > this.headerTableSizeSetting) {
                        throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
                    }
                    this.adjustDynamicTableByteCount();
                }
                else if (b == 16 || b == 0) {
                    this.readLiteralHeaderWithoutIndexingNewName();
                }
                else {
                    final int index = this.readInt(b, 15);
                    this.readLiteralHeaderWithoutIndexingIndexedName(index - 1);
                }
            }
        }
        
        private final void readIndexedHeader(final int index) throws IOException {
            if (this.isStaticHeader(index)) {
                final Header staticEntry = Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[index];
                this.headerList.add(staticEntry);
            }
            else {
                final int dynamicTableIndex = this.dynamicTableIndex(index - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
                if (dynamicTableIndex < 0 || dynamicTableIndex >= this.dynamicTable.length) {
                    throw new IOException("Header index too large " + (index + 1));
                }
                final Collection collection = this.headerList;
                final Header object = this.dynamicTable[dynamicTableIndex];
                Intrinsics.checkNotNull(object);
                collection.add(object);
            }
        }
        
        private final int dynamicTableIndex(final int index) {
            return this.nextHeaderIndex + 1 + index;
        }
        
        private final void readLiteralHeaderWithoutIndexingIndexedName(final int index) throws IOException {
            final ByteString name = this.getName(index);
            final ByteString value = this.readByteString();
            this.headerList.add(new Header(name, value));
        }
        
        private final void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            final ByteString name = Hpack.INSTANCE.checkLowercase(this.readByteString());
            final ByteString value = this.readByteString();
            this.headerList.add(new Header(name, value));
        }
        
        private final void readLiteralHeaderWithIncrementalIndexingIndexedName(final int nameIndex) throws IOException {
            final ByteString name = this.getName(nameIndex);
            final ByteString value = this.readByteString();
            this.insertIntoDynamicTable(-1, new Header(name, value));
        }
        
        private final void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
            final ByteString name = Hpack.INSTANCE.checkLowercase(this.readByteString());
            final ByteString value = this.readByteString();
            this.insertIntoDynamicTable(-1, new Header(name, value));
        }
        
        private final ByteString getName(final int index) throws IOException {
            ByteString byteString;
            if (this.isStaticHeader(index)) {
                byteString = Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[index].name;
            }
            else {
                final int dynamicTableIndex = this.dynamicTableIndex(index - Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length);
                if (dynamicTableIndex < 0 || dynamicTableIndex >= this.dynamicTable.length) {
                    throw new IOException("Header index too large " + (index + 1));
                }
                final Header object = this.dynamicTable[dynamicTableIndex];
                Intrinsics.checkNotNull(object);
                byteString = object.name;
            }
            return byteString;
        }
        
        private final boolean isStaticHeader(final int index) {
            return index >= 0 && index <= Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length - 1;
        }
        
        private final void insertIntoDynamicTable(final int index, final Header entry) {
            int index2 = index;
            this.headerList.add(entry);
            int delta = entry.hpackSize;
            if (index2 != -1) {
                final int n = delta;
                final Header object = this.dynamicTable[this.dynamicTableIndex(index2)];
                Intrinsics.checkNotNull(object);
                delta = n - object.hpackSize;
            }
            if (delta > this.maxDynamicTableByteCount) {
                this.clearDynamicTable();
                return;
            }
            final int bytesToRecover = this.dynamicTableByteCount + delta - this.maxDynamicTableByteCount;
            final int entriesEvicted = this.evictToRecoverBytes(bytesToRecover);
            if (index2 == -1) {
                if (this.headerCount + 1 > this.dynamicTable.length) {
                    final Header[] doubled = new Header[this.dynamicTable.length * 2];
                    System.arraycopy(this.dynamicTable, 0, doubled, this.dynamicTable.length, this.dynamicTable.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = doubled;
                }
                index2 = this.nextHeaderIndex--;
                this.dynamicTable[index2] = entry;
                ++this.headerCount;
            }
            else {
                index2 += this.dynamicTableIndex(index2) + entriesEvicted;
                this.dynamicTable[index2] = entry;
            }
            this.dynamicTableByteCount += delta;
        }
        
        private final int readByte() throws IOException {
            return Util.and(this.source.readByte(), 255);
        }
        
        public final int readInt(final int firstByte, final int prefixMask) throws IOException {
            final int prefix = firstByte & prefixMask;
            if (prefix < prefixMask) {
                return prefix;
            }
            int result = prefixMask;
            int shift = 0;
            int b;
            while (true) {
                b = this.readByte();
                if ((b & 0x80) == 0x0) {
                    break;
                }
                result += (b & 0x7F) << shift;
                shift += 7;
            }
            result += b << shift;
            return result;
        }
        
        @NotNull
        public final ByteString readByteString() throws IOException {
            final int firstByte = this.readByte();
            final boolean huffmanDecode = (firstByte & 0x80) == 0x80;
            final long length = this.readInt(firstByte, 127);
            ByteString byteString;
            if (huffmanDecode) {
                final Buffer decodeBuffer = new Buffer();
                Huffman.INSTANCE.decode(this.source, length, decodeBuffer);
                byteString = decodeBuffer.readByteString();
            }
            else {
                byteString = this.source.readByteString(length);
            }
            return byteString;
        }
        
        @JvmOverloads
        public Reader(@NotNull final Source source, final int headerTableSizeSetting) {
            Intrinsics.checkNotNullParameter(source, "source");
            this(source, headerTableSizeSetting, 0, 4, null);
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dJ\u0014\u0010\u001e\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0 J\u001e\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Hpack$Writer;", "", "headerTableSizeSetting", "", "useCompression", "", "out", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "(IZLokio/Buffer;)V", "dynamicTable", "", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "[Lru/elementcraft/commons/__libraries__/okhttp3/internal/http2/Header;", "dynamicTableByteCount", "emitDynamicTableSizeUpdate", "headerCount", "maxDynamicTableByteCount", "nextHeaderIndex", "smallestHeaderTableSizeSetting", "adjustDynamicTableByteCount", "", "clearDynamicTable", "evictToRecoverBytes", "bytesToRecover", "insertIntoDynamicTable", "entry", "resizeHeaderTable", "writeByteString", "data", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "writeHeaders", "headerBlock", "", "writeInt", "value", "prefixMask", "bits", "okhttp" })
    public static final class Writer
    {
        @JvmField
        public int headerTableSizeSetting;
        private final boolean useCompression;
        @NotNull
        private final Buffer out;
        private int smallestHeaderTableSizeSetting;
        private boolean emitDynamicTableSizeUpdate;
        @JvmField
        public int maxDynamicTableByteCount;
        @JvmField
        @NotNull
        public Header[] dynamicTable;
        private int nextHeaderIndex;
        @JvmField
        public int headerCount;
        @JvmField
        public int dynamicTableByteCount;
        
        @JvmOverloads
        public Writer(final int headerTableSizeSetting, final boolean useCompression, @NotNull final Buffer out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.headerTableSizeSetting = headerTableSizeSetting;
            this.useCompression = useCompression;
            this.out = out;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.maxDynamicTableByteCount = this.headerTableSizeSetting;
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = this.dynamicTable.length - 1;
        }
        
        private final void clearDynamicTable() {
            ArraysKt___ArraysJvmKt.fill$default(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }
        
        private final int evictToRecoverBytes(final int bytesToRecover) {
            int bytesToRecover2 = bytesToRecover;
            int entriesToEvict = 0;
            if (bytesToRecover2 > 0) {
                for (int j = this.dynamicTable.length - 1; j >= this.nextHeaderIndex && bytesToRecover2 > 0; --j) {
                    final int n = bytesToRecover2;
                    final Header object = this.dynamicTable[j];
                    Intrinsics.checkNotNull(object);
                    bytesToRecover2 = n - object.hpackSize;
                    final int dynamicTableByteCount = this.dynamicTableByteCount;
                    final Header object2 = this.dynamicTable[j];
                    Intrinsics.checkNotNull(object2);
                    this.dynamicTableByteCount = dynamicTableByteCount - object2.hpackSize;
                    --this.headerCount;
                    ++entriesToEvict;
                }
                System.arraycopy(this.dynamicTable, this.nextHeaderIndex + 1, this.dynamicTable, this.nextHeaderIndex + 1 + entriesToEvict, this.headerCount);
                Arrays.fill(this.dynamicTable, this.nextHeaderIndex + 1, this.nextHeaderIndex + 1 + entriesToEvict, null);
                this.nextHeaderIndex += entriesToEvict;
            }
            return entriesToEvict;
        }
        
        private final void insertIntoDynamicTable(final Header entry) {
            final int delta = entry.hpackSize;
            if (delta > this.maxDynamicTableByteCount) {
                this.clearDynamicTable();
                return;
            }
            final int bytesToRecover = this.dynamicTableByteCount + delta - this.maxDynamicTableByteCount;
            this.evictToRecoverBytes(bytesToRecover);
            if (this.headerCount + 1 > this.dynamicTable.length) {
                final Header[] doubled = new Header[this.dynamicTable.length * 2];
                System.arraycopy(this.dynamicTable, 0, doubled, this.dynamicTable.length, this.dynamicTable.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = doubled;
            }
            final int index = this.nextHeaderIndex--;
            this.dynamicTable[index] = entry;
            ++this.headerCount;
            this.dynamicTableByteCount += delta;
        }
        
        public final void writeHeaders(@NotNull final List<Header> headerBlock) throws IOException {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            if (this.emitDynamicTableSizeUpdate) {
                if (this.smallestHeaderTableSizeSetting < this.maxDynamicTableByteCount) {
                    this.writeInt(this.smallestHeaderTableSizeSetting, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                this.writeInt(this.maxDynamicTableByteCount, 31, 32);
            }
            for (int i = 0; i < headerBlock.size(); ++i) {
                final Header header = headerBlock.get(i);
                final ByteString name = header.name.toAsciiLowercase();
                final ByteString value = header.value;
                int headerIndex = -1;
                int headerNameIndex = -1;
                final Integer staticIndex = Hpack.INSTANCE.getNAME_TO_FIRST_INDEX().get(name);
                if (staticIndex != null) {
                    headerNameIndex = staticIndex + 1;
                    if (2 <= headerNameIndex && headerNameIndex < 8) {
                        if (Intrinsics.areEqual(Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[headerNameIndex - 1].value, value)) {
                            headerIndex = headerNameIndex;
                        }
                        else if (Intrinsics.areEqual(Hpack.INSTANCE.getSTATIC_HEADER_TABLE()[headerNameIndex].value, value)) {
                            headerIndex = headerNameIndex + 1;
                        }
                    }
                }
                if (headerIndex == -1) {
                    for (int j = this.nextHeaderIndex + 1; j < this.dynamicTable.length; ++j) {
                        final Header object = this.dynamicTable[j];
                        Intrinsics.checkNotNull(object);
                        if (Intrinsics.areEqual(object.name, name)) {
                            final Header object2 = this.dynamicTable[j];
                            Intrinsics.checkNotNull(object2);
                            if (Intrinsics.areEqual(object2.value, value)) {
                                headerIndex = j - this.nextHeaderIndex + Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length;
                                break;
                            }
                            if (headerNameIndex == -1) {
                                headerNameIndex = j - this.nextHeaderIndex + Hpack.INSTANCE.getSTATIC_HEADER_TABLE().length;
                            }
                        }
                    }
                }
                if (headerIndex != -1) {
                    this.writeInt(headerIndex, 127, 128);
                }
                else if (headerNameIndex == -1) {
                    this.out.writeByte(64);
                    this.writeByteString(name);
                    this.writeByteString(value);
                    this.insertIntoDynamicTable(header);
                }
                else if (name.startsWith(Header.PSEUDO_PREFIX) && !Intrinsics.areEqual(Header.TARGET_AUTHORITY, name)) {
                    this.writeInt(headerNameIndex, 15, 0);
                    this.writeByteString(value);
                }
                else {
                    this.writeInt(headerNameIndex, 63, 64);
                    this.writeByteString(value);
                    this.insertIntoDynamicTable(header);
                }
            }
        }
        
        public final void writeInt(final int value, final int prefixMask, final int bits) {
            int value2 = value;
            if (value2 < prefixMask) {
                this.out.writeByte(bits | value2);
                return;
            }
            this.out.writeByte(bits | prefixMask);
            for (value2 -= prefixMask; value2 >= 128; value2 >>>= 7) {
                final int b = value2 & 0x7F;
                this.out.writeByte(b | 0x80);
            }
            this.out.writeByte(value2);
        }
        
        public final void writeByteString(@NotNull final ByteString data) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.useCompression && Huffman.INSTANCE.encodedLength(data) < data.size()) {
                final Buffer huffmanBuffer = new Buffer();
                Huffman.INSTANCE.encode(data, huffmanBuffer);
                final ByteString huffmanBytes = huffmanBuffer.readByteString();
                this.writeInt(huffmanBytes.size(), 127, 128);
                this.out.write(huffmanBytes);
            }
            else {
                this.writeInt(data.size(), 127, 0);
                this.out.write(data);
            }
        }
        
        public final void resizeHeaderTable(final int headerTableSizeSetting) {
            this.headerTableSizeSetting = headerTableSizeSetting;
            final int effectiveHeaderTableSize = Math.min(headerTableSizeSetting, 16384);
            if (this.maxDynamicTableByteCount == effectiveHeaderTableSize) {
                return;
            }
            if (effectiveHeaderTableSize < this.maxDynamicTableByteCount) {
                this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, effectiveHeaderTableSize);
            }
            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = effectiveHeaderTableSize;
            this.adjustDynamicTableByteCount();
        }
        
        private final void adjustDynamicTableByteCount() {
            if (this.maxDynamicTableByteCount < this.dynamicTableByteCount) {
                if (this.maxDynamicTableByteCount == 0) {
                    this.clearDynamicTable();
                }
                else {
                    this.evictToRecoverBytes(this.dynamicTableByteCount - this.maxDynamicTableByteCount);
                }
            }
        }
        
        @JvmOverloads
        public Writer(final int headerTableSizeSetting, @NotNull final Buffer out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this(headerTableSizeSetting, false, out, 2, null);
        }
        
        @JvmOverloads
        public Writer(@NotNull final Buffer out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this(0, false, out, 3, null);
        }
    }
}
