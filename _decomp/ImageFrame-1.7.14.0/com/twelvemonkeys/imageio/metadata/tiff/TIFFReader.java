// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.tiff;

import java.util.Arrays;
import java.util.Iterator;
import javax.imageio.ImageIO;
import java.io.File;
import java.nio.charset.StandardCharsets;
import com.twelvemonkeys.imageio.metadata.Entry;
import java.util.List;
import java.io.EOFException;
import java.util.ArrayList;
import java.io.IOException;
import javax.imageio.IIOException;
import com.twelvemonkeys.lang.StringUtil;
import java.nio.ByteOrder;
import com.twelvemonkeys.lang.Validate;
import com.twelvemonkeys.imageio.metadata.Directory;
import javax.imageio.stream.ImageInputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.TreeSet;
import java.util.Set;
import java.util.Map;
import java.util.Collection;
import com.twelvemonkeys.imageio.metadata.MetadataReader;

public final class TIFFReader extends MetadataReader
{
    static final boolean DEBUG;
    private static final Collection<Integer> VALID_TOP_LEVEL_IFDS;
    private static final Map<Integer, Collection<Integer>> VALID_SUB_IFDS;
    private final Set<Long> parsedIFDs;
    private long inputLength;
    private boolean longOffsets;
    private int offsetSize;
    
    public TIFFReader() {
        this.parsedIFDs = new TreeSet<Long>();
    }
    
    private static Map<Integer, Collection<Integer>> createSubIFDMap() {
        final HashMap<Integer, Collection<Integer>> m = new HashMap<Integer, Collection<Integer>>() {
            @Override
            public Collection<Integer> get(final Object key) {
                final Collection<Integer> collection = super.get(key);
                return (Collection<Integer>)((collection != null) ? collection : Collections.emptySet());
            }
        };
        ((HashMap<Integer, Set<Integer>>)m).put(330, Collections.singleton(330));
        ((HashMap<Integer, Set<Integer>>)m).put(34665, Collections.singleton(40965));
        return (Map<Integer, Collection<Integer>>)Collections.unmodifiableMap((Map<?, ?>)m);
    }
    
    @Override
    public Directory read(final ImageInputStream imageInputStream) throws IOException {
        Validate.notNull(imageInputStream, "input");
        final byte[] array = new byte[2];
        imageInputStream.readFully(array);
        if (array[0] == 73 && array[1] == 73) {
            imageInputStream.setByteOrder(ByteOrder.LITTLE_ENDIAN);
        }
        else {
            if (array[0] != 77 || array[1] != 77) {
                throw new IIOException(String.format("Invalid TIFF byte order mark '%s', expected: 'II' or 'MM'", StringUtil.decode(array, 0, array.length, "ASCII")));
            }
            imageInputStream.setByteOrder(ByteOrder.BIG_ENDIAN);
        }
        final int unsignedShort = imageInputStream.readUnsignedShort();
        if (unsignedShort == 42) {
            this.longOffsets = false;
            this.offsetSize = 4;
        }
        else {
            if (unsignedShort != 43) {
                throw new IIOException(String.format("Wrong TIFF magic in input data: %04x, expected: %04x", unsignedShort, 42));
            }
            this.longOffsets = true;
            this.offsetSize = 8;
            final int unsignedShort2 = imageInputStream.readUnsignedShort();
            if (unsignedShort2 != 8) {
                throw new IIOException(String.format("Unexpected BigTIFF offset size: %04x, expected: %04x", unsignedShort2, 8));
            }
            final int unsignedShort3 = imageInputStream.readUnsignedShort();
            if (unsignedShort3 != 0) {
                throw new IIOException(String.format("Unexpected BigTIFF padding: %04x, expected: %04x", unsignedShort3, 0));
            }
        }
        this.inputLength = imageInputStream.length();
        return this.readLinkedIFDs(imageInputStream);
    }
    
    private TIFFDirectory readLinkedIFDs(final ImageInputStream imageInputStream) throws IOException {
        long n = this.readOffset(imageInputStream);
        final ArrayList list = new ArrayList();
        while (n != 0L) {
            try {
                if ((this.inputLength > 0L && n >= this.inputLength) || !this.isValidOffset(imageInputStream, n) || !this.parsedIFDs.add(n)) {
                    if (TIFFReader.DEBUG) {
                        System.err.println("Bad IFD offset: " + n);
                    }
                    break;
                }
                list.add(this.readIFD(imageInputStream, n, TIFFReader.VALID_TOP_LEVEL_IFDS));
                n = this.readOffset(imageInputStream);
            }
            catch (final EOFException ex) {
                n = 0L;
            }
        }
        return new TIFFDirectory(list);
    }
    
    private long readOffset(final ImageInputStream imageInputStream) throws IOException {
        return this.longOffsets ? imageInputStream.readLong() : imageInputStream.readUnsignedInt();
    }
    
    private IFD readIFD(final ImageInputStream imageInputStream, final long n, final Collection<Integer> collection) throws IOException {
        imageInputStream.seek(n);
        final long entryCount = this.readEntryCount(imageInputStream);
        final ArrayList list = new ArrayList();
        for (int n2 = 0; n2 < entryCount; ++n2) {
            try {
                final TIFFEntry entry = this.readEntry(imageInputStream);
                if (entry != null) {
                    list.add(entry);
                }
            }
            catch (final IIOException ex) {
                if (TIFFReader.DEBUG) {
                    ex.printStackTrace();
                }
                break;
            }
        }
        this.readSubIFDs(imageInputStream, list, collection);
        return new IFD(list);
    }
    
    private long readEntryCount(final ImageInputStream imageInputStream) throws IOException {
        return this.longOffsets ? imageInputStream.readLong() : imageInputStream.readUnsignedShort();
    }
    
    private void readSubIFDs(final ImageInputStream imageInputStream, final List<TIFFEntry> list, final Collection<Integer> collection) throws IOException {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        final long streamPosition = imageInputStream.getStreamPosition();
        for (int i = 0; i < list.size(); ++i) {
            final TIFFEntry tiffEntry = list.get(i);
            final int intValue = (int)tiffEntry.getIdentifier();
            if (collection.contains(intValue)) {
                try {
                    final long[] pointerOffsets = this.getPointerOffsets(tiffEntry);
                    final ArrayList list2 = new ArrayList(pointerOffsets.length);
                    for (final long n : pointerOffsets) {
                        try {
                            if ((this.inputLength > 0L && n >= this.inputLength) || !this.isValidOffset(imageInputStream, n) || !this.parsedIFDs.add(n)) {
                                if (TIFFReader.DEBUG) {
                                    System.err.println("Bad IFD offset: " + n);
                                }
                                break;
                            }
                            list2.add((Object)this.readIFD(imageInputStream, n, TIFFReader.VALID_SUB_IFDS.get(intValue)));
                        }
                        catch (final EOFException ex) {
                            if (TIFFReader.DEBUG) {
                                ex.printStackTrace();
                            }
                        }
                    }
                    if (list2.size() == 1) {
                        list.set(i, new TIFFEntry(intValue, tiffEntry.getType(), list2.get(0)));
                    }
                    else if (!list2.isEmpty()) {
                        list.set(i, new TIFFEntry(intValue, tiffEntry.getType(), list2.toArray((Object[])new IFD[0])));
                    }
                }
                catch (final IIOException ex2) {
                    if (TIFFReader.DEBUG) {
                        System.err.println("Error parsing sub-IFD: " + intValue);
                        ex2.printStackTrace();
                    }
                }
            }
        }
        imageInputStream.seek(streamPosition);
    }
    
    private long[] getPointerOffsets(final Entry entry) throws IIOException {
        final Object value = entry.getValue();
        long[] array;
        if (value instanceof Byte) {
            array = new long[] { (byte)value & 0xFF };
        }
        else if (value instanceof Short) {
            array = new long[] { (short)value & 0xFFFF };
        }
        else if (value instanceof Integer) {
            array = new long[] { (long)(int)value & 0xFFFFFFFFL };
        }
        else if (value instanceof Long) {
            array = new long[] { (long)value };
        }
        else {
            if (!(value instanceof long[])) {
                throw new IIOException(String.format("Unknown pointer type: %s", (value != null) ? ((long[])value).getClass() : null));
            }
            array = (long[])value;
        }
        return array;
    }
    
    private TIFFEntry readEntry(final ImageInputStream imageInputStream) throws IOException {
        final int unsignedShort = imageInputStream.readUnsignedShort();
        final short short1 = imageInputStream.readShort();
        final int valueCount = this.readValueCount(imageInputStream);
        if (valueCount < 0) {
            throw new IIOException(String.format("Illegal count %d for tag %s type %s @%08x", valueCount, unsignedShort, short1, imageInputStream.getStreamPosition()));
        }
        if (!this.isValidType(short1)) {
            imageInputStream.skipBytes(4);
            if (TIFFReader.DEBUG) {
                final long n = imageInputStream.getStreamPosition() - 12L;
                System.err.printf("Bad TIFF data @%08x\n", imageInputStream.getStreamPosition());
                System.err.println("tagId: " + unsignedShort + ((unsignedShort <= 0) ? " (INVALID)" : ""));
                System.err.println("type: " + short1 + " (INVALID)");
                System.err.println("count: " + valueCount);
                imageInputStream.mark();
                try {
                    imageInputStream.seek(n);
                    final byte[] array = new byte[8 + Math.min(120, Math.max(24, valueCount))];
                    final int read = imageInputStream.read(array);
                    System.err.print(HexDump.dump(n, array, 0, read));
                    System.err.println((read < valueCount) ? "[...]" : "");
                }
                finally {
                    imageInputStream.reset();
                }
            }
            return null;
        }
        final long valueLength = TIFFEntry.getValueLength(short1, valueCount);
        Object o;
        if (valueLength > 0L && valueLength <= this.offsetSize) {
            o = this.readValueInLine(imageInputStream, short1, valueCount);
            imageInputStream.skipBytes(this.offsetSize - valueLength);
        }
        else {
            o = this.readValueAt(imageInputStream, this.readOffset(imageInputStream), valueLength, short1, valueCount);
        }
        return new TIFFEntry(unsignedShort, short1, o);
    }
    
    private boolean isValidType(final short n) {
        return n > 0 && n < TIFF.TYPE_LENGTHS.length && TIFF.TYPE_LENGTHS[n] > 0;
    }
    
    private int readValueCount(final ImageInputStream imageInputStream) throws IOException {
        return this.assertIntCount(this.longOffsets ? imageInputStream.readLong() : imageInputStream.readUnsignedInt());
    }
    
    private int assertIntCount(final long l) throws IOException {
        if (l > 2147483647L) {
            throw new IIOException(String.format("Unsupported TIFF value count value: %s > Integer.MAX_VALUE", l));
        }
        return (int)l;
    }
    
    private boolean isValidOffset(final ImageInputStream imageInputStream, final long n) throws IOException {
        try {
            imageInputStream.mark();
            imageInputStream.seek(n);
            return imageInputStream.read() >= 0;
        }
        catch (final IOException ex) {
            return false;
        }
        finally {
            imageInputStream.reset();
        }
    }
    
    private boolean isValidLengthAtOffset(final ImageInputStream imageInputStream, final long n, final long n2) throws IOException {
        return (this.inputLength < 0L || this.inputLength >= n + n2) && (n2 < 32767L || this.isValidOffset(imageInputStream, n + n2 - 1L));
    }
    
    private Object readValueAt(final ImageInputStream imageInputStream, final long l, final long i, final short n, final int n2) throws IOException {
        final long streamPosition = imageInputStream.getStreamPosition();
        try {
            imageInputStream.seek(l);
            if (n2 < Integer.MAX_VALUE && this.isValidLengthAtOffset(imageInputStream, l, i)) {
                return readValue(imageInputStream, n, n2, this.longOffsets);
            }
            throw new EOFException(String.format("TIFF value offset or size too large: @%08x/%d bytes (input length: %s)", l, i, (this.inputLength >= 0L) ? (this.inputLength + " bytes") : "unknown"));
        }
        catch (final EOFException x) {
            if (TIFFReader.DEBUG) {
                System.err.println(x);
            }
            return x;
        }
        finally {
            imageInputStream.seek(streamPosition);
        }
    }
    
    private Object readValueInLine(final ImageInputStream imageInputStream, final short n, final int n2) throws IOException {
        return readValue(imageInputStream, n, n2, this.longOffsets);
    }
    
    private static Object readValue(final ImageInputStream imageInputStream, final short n, final int n2, final boolean b) throws IOException {
        final long streamPosition = imageInputStream.getStreamPosition();
        switch (n) {
            case 2: {
                if (n2 == 0) {
                    return "";
                }
                final byte[] bytes = new byte[n2];
                imageInputStream.readFully(bytes);
                final String[] split = new String(bytes, 0, (bytes[bytes.length - 1] == 0) ? (bytes.length - 1) : bytes.length, StandardCharsets.UTF_8).split("\u0000");
                return (((String)(Object)split).length == 1) ? split[0] : split;
            }
            case 1: {
                if (n2 == 1) {
                    return imageInputStream.readUnsignedByte();
                }
            }
            case 6: {
                if (n2 == 1) {
                    return imageInputStream.readByte();
                }
            }
            case 7: {
                final byte[] array = new byte[n2];
                imageInputStream.readFully(array);
                return array;
            }
            case 3: {
                if (n2 == 1) {
                    return imageInputStream.readUnsignedShort();
                }
            }
            case 8: {
                if (n2 == 1) {
                    return imageInputStream.readShort();
                }
                final short[] array2 = new short[n2];
                imageInputStream.readFully(array2, 0, array2.length);
                if (n == 3) {
                    final int[] array3 = new int[n2];
                    for (int i = 0; i < n2; ++i) {
                        array3[i] = (array2[i] & 0xFFFF);
                    }
                    return array3;
                }
                return array2;
            }
            case 4:
            case 13: {
                if (n2 == 1) {
                    return imageInputStream.readUnsignedInt();
                }
            }
            case 9: {
                if (n2 == 1) {
                    return imageInputStream.readInt();
                }
                final int[] array4 = new int[n2];
                imageInputStream.readFully(array4, 0, array4.length);
                if (n == 4 || n == 13) {
                    final long[] array5 = new long[n2];
                    for (int j = 0; j < n2; ++j) {
                        array5[j] = ((long)array4[j] & 0xFFFFFFFFL);
                    }
                    return array5;
                }
                return array4;
            }
            case 11: {
                if (n2 == 1) {
                    return imageInputStream.readFloat();
                }
                final float[] array6 = new float[n2];
                imageInputStream.readFully(array6, 0, array6.length);
                return array6;
            }
            case 12: {
                if (n2 == 1) {
                    return imageInputStream.readDouble();
                }
                final double[] array7 = new double[n2];
                imageInputStream.readFully(array7, 0, array7.length);
                return array7;
            }
            case 5: {
                if (n2 == 1) {
                    return createSafeRational(imageInputStream.readUnsignedInt(), imageInputStream.readUnsignedInt());
                }
                final Rational[] array8 = new Rational[n2];
                for (int k = 0; k < array8.length; ++k) {
                    array8[k] = createSafeRational(imageInputStream.readUnsignedInt(), imageInputStream.readUnsignedInt());
                }
                return array8;
            }
            case 10: {
                if (n2 == 1) {
                    return createSafeRational(imageInputStream.readInt(), imageInputStream.readInt());
                }
                final Rational[] array9 = new Rational[n2];
                for (int l = 0; l < array9.length; ++l) {
                    array9[l] = createSafeRational(imageInputStream.readInt(), imageInputStream.readInt());
                }
                return array9;
            }
            case 16:
            case 17:
            case 18: {
                if (!b) {
                    break;
                }
                if (n2 != 1) {
                    final long[] array10 = new long[n2];
                    for (int n3 = 0; n3 < n2; ++n3) {
                        array10[n3] = imageInputStream.readLong();
                    }
                    return array10;
                }
                final long long1 = imageInputStream.readLong();
                if (n != 17 && long1 < 0L) {
                    throw new IIOException(String.format("Value > %s", Long.MAX_VALUE));
                }
                return long1;
            }
        }
        return new Unknown(n, n2, streamPosition);
    }
    
    private static Rational createSafeRational(final long n, final long n2) {
        if (n2 == 0L) {
            return Rational.NaN;
        }
        return new Rational(n, n2);
    }
    
    public static void main(final String[] array) throws IOException {
        final TIFFReader tiffReader = new TIFFReader();
        try (final ImageInputStream imageInputStream = ImageIO.createImageInputStream(new File(array[0]))) {
            long abs = 0L;
            if (array.length > 1) {
                long long1;
                if (array[1].startsWith("0x")) {
                    long1 = Integer.parseInt(array[1].substring(2), 16);
                }
                else {
                    long1 = Long.parseLong(array[1]);
                }
                imageInputStream.setByteOrder((long1 < 0L) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
                abs = Math.abs(long1);
                imageInputStream.seek(abs);
            }
            for (final Entry x : (array.length > 1) ? tiffReader.readIFD(imageInputStream, abs, TIFFReader.VALID_TOP_LEVEL_IFDS) : tiffReader.read(imageInputStream)) {
                System.err.println(x);
                final Object value = x.getValue();
                if (value instanceof byte[]) {
                    final byte[] array2 = (byte[])value;
                    System.err.println(HexDump.dump(0L, array2, 0, Math.min(array2.length, 128)));
                }
            }
        }
    }
    
    static {
        DEBUG = "true".equalsIgnoreCase(System.getProperty("com.twelvemonkeys.imageio.metadata.tiff.debug"));
        VALID_TOP_LEVEL_IFDS = Collections.unmodifiableCollection((Collection<? extends Integer>)Arrays.asList(330, 34665, 34853));
        VALID_SUB_IFDS = createSubIFDMap();
    }
    
    public static class HexDump
    {
        private static final int WIDTH = 32;
        
        private HexDump() {
        }
        
        public static String dump(final byte[] array) {
            return dump(0L, array, 0, array.length);
        }
        
        public static String dump(final long n, final byte[] array, final int n2, final int n3) {
            final StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n3; ++i) {
                if (i % 32 == 0) {
                    if (i > 0) {
                        sb.append("\n");
                    }
                    sb.append(String.format("%08x: ", i + n2 + n));
                }
                else if (i > 0 && i % 2 == 0) {
                    sb.append(" ");
                }
                sb.append(String.format("%02x", array[i + n2]));
                final int n4 = i + 1;
                if (n4 % 32 == 0 || n4 == n3) {
                    final int n5 = (32 - n4 % 32) % 32;
                    if (n5 != 0) {
                        final int n6 = n5 / 2;
                        if (n3 % 2 != 0) {
                            sb.append("  ");
                        }
                        for (int j = 0; j < n6; ++j) {
                            sb.append("     ");
                        }
                    }
                    sb.append("  ");
                    sb.append(toAsciiString(array, n4 - (32 - n5) + n2, n4 + n2));
                }
            }
            return sb.toString();
        }
        
        private static String toAsciiString(final byte[] original, final int from, final int to) {
            final byte[] copyOfRange = Arrays.copyOfRange(original, from, to);
            for (int i = 0; i < copyOfRange.length; ++i) {
                if (copyOfRange[i] < 32 || copyOfRange[i] > 126) {
                    copyOfRange[i] = 46;
                }
            }
            return new String(copyOfRange, StandardCharsets.US_ASCII);
        }
    }
}
