// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import ru.elementcraft.commons.__libraries__.h2.mvstore.type.BasicDataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import java.sql.Timestamp;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.compress.CompressDeflate;
import ru.elementcraft.commons.__libraries__.h2.compress.CompressLZF;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.compress.Compressor;
import java.nio.channels.FileChannel;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.StringDataType;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.nio.charset.StandardCharsets;
import java.nio.ByteBuffer;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;
import java.io.Writer;
import java.io.OutputStream;
import java.io.PrintWriter;

public class MVStoreTool
{
    public static void main(final String... array) {
        for (int i = 0; i < array.length; ++i) {
            if ("-dump".equals(array[i])) {
                dump(array[++i], new PrintWriter(System.out), true);
            }
            else if ("-info".equals(array[i])) {
                info(array[++i], new PrintWriter(System.out));
            }
            else if ("-compact".equals(array[i])) {
                compact(array[++i], false);
            }
            else if ("-compress".equals(array[i])) {
                compact(array[++i], true);
            }
            else if ("-rollback".equals(array[i])) {
                rollback(array[++i], Long.decode(array[++i]), new PrintWriter(System.out));
            }
            else if ("-repair".equals(array[i])) {
                repair(array[++i]);
            }
        }
    }
    
    public static void dump(final String s, final boolean b) {
        dump(s, new PrintWriter(System.out), b);
    }
    
    public static void info(final String s) {
        info(s, new PrintWriter(System.out));
    }
    
    public static void dump(final String str, final Writer out, final boolean b) {
        final PrintWriter s = new PrintWriter(out, true);
        if (!FilePath.get(str).exists()) {
            s.println("File not found: " + str);
            return;
        }
        final long size = FileUtils.size(str);
        s.printf("File %s, %d bytes, %d MB\n", str, size, size / 1024L / 1024L);
        final int n = 4096;
        final TreeMap treeMap = new TreeMap();
        long n2 = 0L;
        try (final FileChannel open = FilePath.get(str).open("r")) {
            final long size2 = open.size();
            final int length = Long.toHexString(size2).length();
            final ByteBuffer allocate = ByteBuffer.allocate(4096);
            long b2 = 0L;
            long l = 0L;
            while (l < size2) {
                allocate.rewind();
                try {
                    DataUtils.readFully(open, l, allocate);
                }
                catch (final MVStoreException ex) {
                    l += n;
                    s.printf("ERROR illegal position %d%n", l);
                    continue;
                }
                allocate.rewind();
                final byte value = allocate.get();
                if (value == 72) {
                    s.printf("%0" + length + "x fileHeader %s%n", l, new String(allocate.array(), StandardCharsets.ISO_8859_1).trim());
                    l += n;
                }
                else if (value != 99) {
                    l += n;
                }
                else {
                    allocate.position();
                    Chunk chunkHeader;
                    try {
                        chunkHeader = Chunk.readChunkHeader(allocate, l);
                    }
                    catch (final MVStoreException ex2) {
                        l += n;
                        continue;
                    }
                    if (chunkHeader.len <= 0) {
                        l += n;
                    }
                    else {
                        final int capacity = chunkHeader.len * 4096;
                        s.printf("%n%0" + length + "x chunkHeader %s%n", l, chunkHeader.toString());
                        final ByteBuffer allocate2 = ByteBuffer.allocate(capacity);
                        DataUtils.readFully(open, l, allocate2);
                        int position = allocate.position();
                        l += capacity;
                        int i = chunkHeader.pageCount;
                        b2 += chunkHeader.pageCount;
                        final TreeMap<Integer, Integer> treeMap2 = new TreeMap<Integer, Integer>();
                        int b3 = 0;
                        while (i > 0) {
                            final int n3 = position;
                            try {
                                allocate2.position();
                            }
                            catch (final IllegalArgumentException ex3) {
                                s.printf("ERROR illegal position %d%n", position);
                                break;
                            }
                            final int int1 = allocate2.getInt();
                            allocate2.getShort();
                            DataUtils.readVarInt(allocate2);
                            final int varInt = DataUtils.readVarInt(allocate2);
                            final int varInt2 = DataUtils.readVarInt(allocate2);
                            final byte value2 = allocate2.get();
                            final boolean b4 = (value2 & 0x2) != 0x0;
                            final boolean b5 = (value2 & 0x1) != 0x0;
                            if (b) {
                                s.printf("+%0" + length + "x %s, map %x, %d entries, %d bytes, maxLen %x%n", position, (b5 ? "node" : "leaf") + (b4 ? " compressed" : ""), varInt, b5 ? (varInt2 + 1) : varInt2, int1, DataUtils.getPageMaxLength(DataUtils.getPagePos(0, 0, int1, 0)));
                            }
                            position += int1;
                            Integer value3 = treeMap2.get(varInt);
                            if (value3 == null) {
                                value3 = 0;
                            }
                            treeMap2.put(varInt, value3 + int1);
                            Long value4 = treeMap.get(varInt);
                            if (value4 == null) {
                                value4 = 0L;
                            }
                            treeMap.put(varInt, value4 + int1);
                            b3 += int1;
                            n2 += int1;
                            --i;
                            long[] array = null;
                            long[] array2 = null;
                            if (b5) {
                                array = new long[varInt2 + 1];
                                for (int j = 0; j <= varInt2; ++j) {
                                    array[j] = allocate2.getLong();
                                }
                                array2 = new long[varInt2 + 1];
                                for (int k = 0; k <= varInt2; ++k) {
                                    array2[k] = DataUtils.readVarLong(allocate2);
                                }
                            }
                            final String[] array3 = new String[varInt2];
                            if (varInt == 0 && b) {
                                ByteBuffer allocate3;
                                if (b4) {
                                    final Compressor compressor = getCompressor((value2 & 0x6) != 0x6);
                                    final int varInt3 = DataUtils.readVarInt(allocate2);
                                    final int n4 = int1 + n3 - allocate2.position();
                                    final byte[] bytes = Utils.newBytes(n4);
                                    allocate2.get(bytes);
                                    final int capacity2 = n4 + varInt3;
                                    allocate3 = ByteBuffer.allocate(capacity2);
                                    compressor.expand(bytes, 0, n4, allocate3.array(), 0, capacity2);
                                }
                                else {
                                    allocate3 = allocate2;
                                }
                                for (int n5 = 0; n5 < varInt2; ++n5) {
                                    array3[n5] = StringDataType.INSTANCE.read(allocate3);
                                }
                                if (b5) {
                                    for (int n6 = 0; n6 < varInt2; ++n6) {
                                        final long n7 = array[n6];
                                        s.printf("    %d children < %s @ chunk %x +%0" + length + "x%n", array2[n6], array3[n6], DataUtils.getPageChunkId(n7), DataUtils.getPageOffset(n7));
                                    }
                                    final long n8 = array[varInt2];
                                    s.printf("    %d children >= %s @ chunk %x +%0" + length + "x%n", array2[varInt2], (array3.length >= varInt2) ? null : array3[varInt2], DataUtils.getPageChunkId(n8), DataUtils.getPageOffset(n8));
                                }
                                else {
                                    final String[] array4 = new String[varInt2];
                                    for (int n9 = 0; n9 < varInt2; ++n9) {
                                        array4[n9] = StringDataType.INSTANCE.read(allocate3);
                                    }
                                    for (int n10 = 0; n10 < varInt2; ++n10) {
                                        s.println("    " + array3[n10] + " = " + array4[n10]);
                                    }
                                }
                            }
                            else {
                                if (!b5 || !b) {
                                    continue;
                                }
                                for (int n11 = 0; n11 <= varInt2; ++n11) {
                                    final long n12 = array[n11];
                                    s.printf("    %d children @ chunk %x +%0" + length + "x%n", array2[n11], DataUtils.getPageChunkId(n12), DataUtils.getPageOffset(n12));
                                }
                            }
                        }
                        final int max = Math.max(1, b3);
                        for (final Integer n13 : treeMap2.keySet()) {
                            s.printf("map %x: %d bytes, %d%%%n", n13, treeMap2.get(n13), 100 * treeMap2.get(n13) / max);
                        }
                        final int n14 = allocate2.limit() - 128;
                        try {
                            allocate2.position();
                            s.printf("+%0" + length + "x chunkFooter %s%n", n14, new String(allocate2.array(), allocate2.position(), 128, StandardCharsets.ISO_8859_1).trim());
                        }
                        catch (final IllegalArgumentException ex4) {
                            s.printf("ERROR illegal footer position %d%n", n14);
                        }
                    }
                }
            }
            s.printf("%n%0" + length + "x eof%n", size2);
            s.printf("\n", new Object[0]);
            final long max2 = Math.max(1L, b2);
            s.printf("page size total: %d bytes, page count: %d, average page size: %d bytes\n", n2, max2, n2 / max2);
            final long max3 = Math.max(1L, n2);
            for (final Integer n15 : treeMap.keySet()) {
                s.printf("map %x: %d bytes, %d%%%n", n15, treeMap.get(n15), (int)(100L * (long)treeMap.get(n15) / max3));
            }
        }
        catch (final IOException obj) {
            s.println("ERROR: " + obj);
            obj.printStackTrace(s);
        }
        s.flush();
    }
    
    private static Compressor getCompressor(final boolean b) {
        return b ? new CompressLZF() : new CompressDeflate();
    }
    
    public static String info(final String s, final Writer out) {
        final PrintWriter s2 = new PrintWriter(out, true);
        if (!FilePath.get(s).exists()) {
            s2.println("File not found: " + s);
            return "File not found: " + s;
        }
        final long size = FileUtils.size(s);
        try (final MVStore open = new MVStore.Builder().fileName(s).recoveryMode().readOnly().open()) {
            final MVMap<String, String> layoutMap = open.getLayoutMap();
            final long hexLong = DataUtils.readHexLong(open.getStoreHeader(), "created", 0L);
            final TreeMap treeMap = new TreeMap();
            long l = 0L;
            long n = 0L;
            long n2 = 0L;
            long n3 = 0L;
            for (final Map.Entry entry : layoutMap.entrySet()) {
                if (((String)entry.getKey()).startsWith("chunk.")) {
                    final Chunk fromString = Chunk.fromString((String)entry.getValue());
                    treeMap.put(fromString.id, fromString);
                    l += fromString.len * 4096;
                    n += fromString.maxLen;
                    n2 += fromString.maxLenLive;
                    if (fromString.maxLenLive <= 0L) {
                        continue;
                    }
                    n3 += fromString.maxLen;
                }
            }
            s2.printf("Created: %s\n", formatTimestamp(hexLong, hexLong));
            s2.printf("Last modified: %s\n", formatTimestamp(FileUtils.lastModified(s), hexLong));
            s2.printf("File length: %d\n", size);
            s2.printf("The last chunk is not listed\n", new Object[0]);
            s2.printf("Chunk length: %d\n", l);
            s2.printf("Chunk count: %d\n", treeMap.size());
            s2.printf("Used space: %d%%\n", getPercent(l, size));
            s2.printf("Chunk fill rate: %d%%\n", (n == 0L) ? 100 : getPercent(n2, n));
            s2.printf("Chunk fill rate excluding empty chunks: %d%%\n", (n3 == 0L) ? 100 : getPercent(n2, n3));
            final Iterator iterator2 = treeMap.entrySet().iterator();
            while (iterator2.hasNext()) {
                final Chunk chunk = ((Map.Entry<K, Chunk>)iterator2.next()).getValue();
                s2.printf("  Chunk %d: %s, %d%% used, %d blocks", chunk.id, formatTimestamp(hexLong + chunk.time, hexLong), getPercent(chunk.maxLenLive, chunk.maxLen), chunk.len);
                if (chunk.maxLenLive == 0L) {
                    s2.printf(", unused: %s", formatTimestamp(hexLong + chunk.unused, hexLong));
                }
                s2.printf("\n", new Object[0]);
            }
            s2.printf("\n", new Object[0]);
        }
        catch (final Exception obj) {
            s2.println("ERROR: " + obj);
            obj.printStackTrace(s2);
            return obj.getMessage();
        }
        s2.flush();
        return null;
    }
    
    private static String formatTimestamp(final long time, final long n) {
        return new Timestamp(time).toString().substring(0, 19) + " (+" + (time - n) / 1000L + " s)";
    }
    
    private static int getPercent(final long n, final long b) {
        if (n == 0L) {
            return 0;
        }
        if (n == b) {
            return 100;
        }
        return (int)(1L + 98L * n / Math.max(1L, b));
    }
    
    public static void compact(final String str, final boolean b) {
        final String string = str + ".tempFile";
        FileUtils.delete(string);
        compact(str, string, b);
        moveAtomicReplace(string, str);
    }
    
    public static void moveAtomicReplace(final String s, final String str) {
        try {
            FileUtils.moveAtomicReplace(s, str);
        }
        catch (final MVStoreException ex) {
            final String string = str + ".newFile";
            FileUtils.delete(string);
            FileUtils.move(s, string);
            FileUtils.delete(str);
            FileUtils.move(string, str);
        }
    }
    
    public static void compactCleanUp(final String s) {
        final String string = s + ".tempFile";
        if (FileUtils.exists(string)) {
            FileUtils.delete(string);
        }
        final String string2 = s + ".newFile";
        if (FileUtils.exists(string2)) {
            if (FileUtils.exists(s)) {
                FileUtils.delete(string2);
            }
            else {
                FileUtils.move(string2, s);
            }
        }
    }
    
    public static void compact(final String s, final String s2, final boolean b) {
        try (final MVStore open = new MVStore.Builder().fileName(s).readOnly().open()) {
            FileUtils.delete(s2);
            final MVStore.Builder fileName = new MVStore.Builder().fileName(s2);
            if (b) {
                fileName.compress();
            }
            try (final MVStore open2 = fileName.open()) {
                compact(open, open2);
            }
        }
    }
    
    public static void compact(final MVStore mvStore, final MVStore mvStore2) {
        mvStore2.adoptMetaFrom(mvStore);
        final int autoCommitDelay = mvStore2.getAutoCommitDelay();
        final boolean reuseSpace = mvStore2.getReuseSpace();
        try {
            mvStore2.setReuseSpace(false);
            mvStore2.setAutoCommitDelay(0);
            final MVMap<String, String> metaMap = mvStore.getMetaMap();
            final MVMap<String, String> metaMap2 = mvStore2.getMetaMap();
            for (final Map.Entry entry : metaMap.entrySet()) {
                final String s = (String)entry.getKey();
                if (s.startsWith("map.")) {
                    continue;
                }
                if (s.startsWith("name.")) {
                    continue;
                }
                metaMap2.put(s, (String)entry.getValue());
            }
            for (final String s2 : mvStore.getMapNames()) {
                final MVMap.Builder<Object, Object> genericMapBuilder = getGenericMapBuilder();
                if (s2.startsWith("undoLog")) {
                    genericMapBuilder.singleWriter();
                }
                final MVMap openMap = mvStore.openMap(s2, (MVMap.MapBuilder<MVMap, Object, Object>)genericMapBuilder);
                final MVMap openMap2 = mvStore2.openMap(s2, (MVMap.MapBuilder<MVMap, Object, Object>)genericMapBuilder);
                openMap2.copyFrom(openMap);
                metaMap2.put(MVMap.getMapKey(openMap2.getId()), metaMap.get(MVMap.getMapKey(openMap.getId())));
            }
            mvStore2.commit();
        }
        finally {
            mvStore2.setAutoCommitDelay(autoCommitDelay);
            mvStore2.setReuseSpace(reuseSpace);
        }
    }
    
    public static void repair(final String str) {
        final PrintWriter printWriter = new PrintWriter(System.out);
        long lng = Long.MAX_VALUE;
        final OutputStream outputStream = new OutputStream() {
            @Override
            public void write(final int n) {
            }
        };
        while (lng >= 0L) {
            printWriter.println((lng == Long.MAX_VALUE) ? "Trying latest version" : ("Trying version " + lng));
            printWriter.flush();
            final long rollback = rollback(str, lng, new PrintWriter(outputStream));
            try {
                final String info = info(str + ".temp", new PrintWriter(outputStream));
                if (info == null) {
                    FilePath.get(str).moveTo(FilePath.get(str + ".back"), true);
                    FilePath.get(str + ".temp").moveTo(FilePath.get(str), true);
                    printWriter.println("Success");
                    break;
                }
                printWriter.println("    ... failed: " + info);
            }
            catch (final Exception ex) {
                printWriter.println("Fail: " + ex.getMessage());
                printWriter.flush();
            }
            lng = rollback - 1L;
        }
        printWriter.flush();
    }
    
    public static long rollback(final String str, final long n, final Writer out) {
        long version = -1L;
        final PrintWriter s = new PrintWriter(out, true);
        if (!FilePath.get(str).exists()) {
            s.println("File not found: " + str);
            return version;
        }
        FileChannel open = null;
        FileChannel open2 = null;
        final int n2 = 4096;
        try {
            open = FilePath.get(str).open("r");
            FilePath.get(str + ".temp").delete();
            open2 = FilePath.get(str + ".temp").open("rw");
            final long size = open.size();
            final ByteBuffer allocate = ByteBuffer.allocate(4096);
            Chunk chunk = null;
            long n3 = 0L;
            while (n3 < size) {
                allocate.rewind();
                DataUtils.readFully(open, n3, allocate);
                allocate.rewind();
                final byte value = allocate.get();
                if (value == 72) {
                    allocate.rewind();
                    open2.write(allocate, n3);
                    n3 += n2;
                }
                else if (value != 99) {
                    n3 += n2;
                }
                else {
                    Chunk chunkHeader;
                    try {
                        chunkHeader = Chunk.readChunkHeader(allocate, n3);
                    }
                    catch (final MVStoreException ex) {
                        n3 += n2;
                        continue;
                    }
                    if (chunkHeader.len <= 0) {
                        n3 += n2;
                    }
                    else {
                        final int capacity = chunkHeader.len * 4096;
                        final ByteBuffer allocate2 = ByteBuffer.allocate(capacity);
                        DataUtils.readFully(open, n3, allocate2);
                        if (chunkHeader.version > n) {
                            n3 += capacity;
                        }
                        else {
                            allocate2.rewind();
                            open2.write(allocate2, n3);
                            if (chunk == null || chunkHeader.version > chunk.version) {
                                chunk = chunkHeader;
                                version = chunkHeader.version;
                            }
                            n3 += capacity;
                        }
                    }
                }
            }
            final ByteBuffer allocate3 = ByteBuffer.allocate(chunk.len * 4096);
            DataUtils.readFully(open, chunk.block * 4096L, allocate3);
            allocate3.rewind();
            open2.write(allocate3, size);
        }
        catch (final IOException obj) {
            s.println("ERROR: " + obj);
            obj.printStackTrace(s);
        }
        finally {
            if (open != null) {
                try {
                    open.close();
                }
                catch (final IOException ex2) {}
            }
            if (open2 != null) {
                try {
                    open2.close();
                }
                catch (final IOException ex3) {}
            }
        }
        s.flush();
        return version;
    }
    
    static MVMap.Builder<Object, Object> getGenericMapBuilder() {
        return new MVMap.Builder<Object, Object>().keyType((DataType<? super Object>)GenericDataType.INSTANCE).valueType((DataType<? super Object>)GenericDataType.INSTANCE);
    }
    
    private static class GenericDataType extends BasicDataType<byte[]>
    {
        static GenericDataType INSTANCE;
        
        @Override
        public boolean isMemoryEstimationAllowed() {
            return false;
        }
        
        @Override
        public int getMemory(final byte[] array) {
            return (array == null) ? 0 : (array.length * 8);
        }
        
        @Override
        public byte[][] createStorage(final int n) {
            return new byte[n][];
        }
        
        @Override
        public void write(final WriteBuffer writeBuffer, final byte[] array) {
            if (array != null) {
                writeBuffer.put(array);
            }
        }
        
        @Override
        public byte[] read(final ByteBuffer byteBuffer) {
            final int remaining = byteBuffer.remaining();
            if (remaining == 0) {
                return null;
            }
            final byte[] dst = new byte[remaining];
            byteBuffer.get(dst);
            return dst;
        }
        
        static {
            GenericDataType.INSTANCE = new GenericDataType();
        }
    }
}
