// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.tiff;

import javax.imageio.IIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.Iterator;
import java.nio.ByteOrder;
import com.twelvemonkeys.imageio.metadata.CompoundDirectory;
import java.io.IOException;
import com.twelvemonkeys.imageio.metadata.Directory;
import javax.imageio.stream.ImageOutputStream;
import com.twelvemonkeys.imageio.metadata.Entry;
import java.util.Collection;
import com.twelvemonkeys.lang.Validate;
import com.twelvemonkeys.imageio.metadata.MetadataWriter;

public final class TIFFWriter extends MetadataWriter
{
    private static final int WORD_LENGTH = 2;
    private static final int LONGWORD_LENGTH = 4;
    private final boolean longOffsets;
    private final int offsetSize;
    private final long entryLength;
    private final int directoryCountLength;
    
    public TIFFWriter() {
        this(4);
    }
    
    public TIFFWriter(final int i) {
        this.offsetSize = Validate.isTrue(i == 4 || i == 8, i, "offsetSize must be 4 for TIFF or 8 for BigTIFF");
        this.longOffsets = (i == 8);
        this.directoryCountLength = (this.longOffsets ? 8 : 2);
        this.entryLength = 4 + 2 * i;
    }
    
    public boolean write(final Collection<? extends Entry> collection, final ImageOutputStream imageOutputStream) throws IOException {
        return this.write(new IFD(collection), imageOutputStream);
    }
    
    @Override
    public boolean write(final Directory directory, final ImageOutputStream imageOutputStream) throws IOException {
        Validate.notNull(directory);
        Validate.notNull(imageOutputStream);
        this.writeTIFFHeader(imageOutputStream);
        if (directory instanceof CompoundDirectory) {
            final CompoundDirectory compoundDirectory = (CompoundDirectory)directory;
            for (int i = 0; i < compoundDirectory.directoryCount(); ++i) {
                this.writeIFD(compoundDirectory.getDirectory(i), imageOutputStream, false);
            }
        }
        else {
            this.writeIFD(directory, imageOutputStream, false);
        }
        this.writeOffset(imageOutputStream, 0L);
        return true;
    }
    
    public void writeTIFFHeader(final ImageOutputStream imageOutputStream) throws IOException {
        imageOutputStream.writeShort((imageOutputStream.getByteOrder() == ByteOrder.BIG_ENDIAN) ? 19789 : 18761);
        imageOutputStream.writeShort(this.longOffsets ? 43 : 42);
        if (this.longOffsets) {
            imageOutputStream.writeShort(this.offsetSize);
            imageOutputStream.writeShort(0);
        }
    }
    
    public long writeIFD(final Collection<Entry> collection, final ImageOutputStream imageOutputStream) throws IOException {
        Validate.notNull(collection);
        Validate.notNull(imageOutputStream);
        return this.writeIFD(new IFD(collection), imageOutputStream, false);
    }
    
    private long writeIFD(final Directory directory, final ImageOutputStream imageOutputStream, final boolean b) throws IOException {
        final Directory ensureOrderedDirectory = this.ensureOrderedDirectory(directory);
        final long streamPosition = imageOutputStream.getStreamPosition();
        final long n = imageOutputStream.getStreamPosition() + this.computeDataSize(ensureOrderedDirectory) + this.offsetSize;
        long l;
        if (!b) {
            this.writeOffset(imageOutputStream, n);
            l = streamPosition + this.offsetSize;
            imageOutputStream.seek(n);
        }
        else {
            l = streamPosition + (this.directoryCountLength + ensureOrderedDirectory.size() * this.entryLength);
        }
        this.writeDirectoryCount(imageOutputStream, ensureOrderedDirectory.size());
        for (final Entry entry : ensureOrderedDirectory) {
            imageOutputStream.writeShort((int)entry.getIdentifier());
            imageOutputStream.writeShort(TIFFEntry.getType(entry));
            this.writeValueCount(imageOutputStream, this.getCount(entry));
            final Object value = entry.getValue();
            if (value instanceof Directory) {
                if (value instanceof CompoundDirectory) {
                    throw new AssertionError((Object)"SubIFD cannot contain linked IFDs");
                }
                final long n2 = imageOutputStream.getStreamPosition() + this.offsetSize;
                this.writeValueInline(l, TIFFEntry.getType(entry), imageOutputStream);
                imageOutputStream.seek(l);
                final Directory directory2 = (Directory)value;
                this.writeIFD(directory2, imageOutputStream, true);
                l += this.computeDataSize(directory2);
                imageOutputStream.seek(n2);
            }
            else {
                l += this.writeValue(entry, l, imageOutputStream);
            }
        }
        return n;
    }
    
    private void writeDirectoryCount(final ImageOutputStream imageOutputStream, final int n) throws IOException {
        if (this.longOffsets) {
            imageOutputStream.writeLong(n);
        }
        else {
            imageOutputStream.writeShort(n);
        }
    }
    
    private void writeValueCount(final ImageOutputStream imageOutputStream, final int n) throws IOException {
        if (this.longOffsets) {
            imageOutputStream.writeLong(n);
        }
        else {
            imageOutputStream.writeInt(n);
        }
    }
    
    public long computeIFDSize(final Collection<? extends Entry> collection) {
        return this.directoryCountLength + this.computeDataSize(new IFD(collection)) + collection.size() * this.entryLength;
    }
    
    private long computeDataSize(final Directory directory) {
        long n = 0L;
        for (final Entry entry : directory) {
            final long valueLength = TIFFEntry.getValueLength(TIFFEntry.getType(entry), this.getCount(entry));
            if (valueLength < 0L) {
                throw new IllegalArgumentException(String.format("Unknown size for entry %s", entry));
            }
            if (valueLength > this.offsetSize) {
                n += valueLength;
            }
            if (!(entry.getValue() instanceof Directory)) {
                continue;
            }
            final Directory directory2 = (Directory)entry.getValue();
            n += this.directoryCountLength + this.computeDataSize(directory2) + directory2.size() * this.entryLength;
        }
        return n;
    }
    
    private Directory ensureOrderedDirectory(final Directory directory) {
        if (!this.isSorted(directory)) {
            final ArrayList list = new ArrayList(directory.size());
            final Iterator<Entry> iterator = directory.iterator();
            while (iterator.hasNext()) {
                list.add(iterator.next());
            }
            Collections.sort((List<Object>)list, (Comparator<? super Object>)new Comparator<Entry>() {
                @Override
                public int compare(final Entry entry, final Entry entry2) {
                    return (int)entry.getIdentifier() - (int)entry2.getIdentifier();
                }
            });
            return new IFD(list);
        }
        return directory;
    }
    
    private boolean isSorted(final Directory directory) {
        int n = 0;
        final Iterator<Entry> iterator = directory.iterator();
        while (iterator.hasNext()) {
            final int n2 = (int)iterator.next().getIdentifier() & 0xFFFF;
            if (n2 < n) {
                return false;
            }
            n = n2;
        }
        return true;
    }
    
    private long writeValue(final Entry entry, final long n, final ImageOutputStream imageOutputStream) throws IOException {
        final short type = TIFFEntry.getType(entry);
        final long valueLength = TIFFEntry.getValueLength(type, this.getCount(entry));
        if (valueLength <= this.offsetSize) {
            this.writeValueInline(entry.getValue(), type, imageOutputStream);
            for (long n2 = valueLength; n2 < this.offsetSize; ++n2) {
                imageOutputStream.write(0);
            }
            return 0L;
        }
        this.writeValueAt(n, entry.getValue(), type, imageOutputStream);
        return valueLength;
    }
    
    private int getCount(final Entry entry) {
        final Object value = entry.getValue();
        if (value instanceof String) {
            return this.computeStringLength((String)value);
        }
        if (value instanceof String[]) {
            return this.computeStringLength((String[])value);
        }
        return entry.valueCount();
    }
    
    private int computeStringLength(final String... array) {
        int n = 0;
        for (int length = array.length, i = 0; i < length; ++i) {
            n += array[i].getBytes(StandardCharsets.UTF_8).length + 1;
        }
        return n;
    }
    
    private void writeValueInline(final Object o, final short n, final ImageOutputStream imageOutputStream) throws IOException {
        if (!o.getClass().isArray()) {
            switch (n) {
                case 1:
                case 6:
                case 7: {
                    imageOutputStream.writeByte(((Number)o).intValue());
                    return;
                }
                case 2: {
                    this.writeStrings(imageOutputStream, (String)o);
                    return;
                }
                case 3:
                case 8: {
                    imageOutputStream.writeShort(((Number)o).intValue());
                    return;
                }
                case 4:
                case 9:
                case 13: {
                    imageOutputStream.writeInt(((Number)o).intValue());
                    return;
                }
                case 5:
                case 10: {
                    final Rational rational = (Rational)o;
                    imageOutputStream.writeInt((int)rational.numerator());
                    imageOutputStream.writeInt((int)rational.denominator());
                    return;
                }
                case 11: {
                    imageOutputStream.writeFloat(((Number)o).floatValue());
                    return;
                }
                case 12: {
                    imageOutputStream.writeDouble(((Number)o).doubleValue());
                    return;
                }
                case 16:
                case 17:
                case 18: {
                    if (this.longOffsets) {
                        imageOutputStream.writeLong(((Number)o).longValue());
                        return;
                    }
                    break;
                }
            }
            throw new IllegalArgumentException("Unsupported TIFF type: " + n);
        }
        switch (n) {
            case 1:
            case 6:
            case 7: {
                imageOutputStream.write((byte[])o);
                break;
            }
            case 3:
            case 8: {
                short[] array;
                if (o instanceof short[]) {
                    array = (short[])o;
                }
                else if (o instanceof int[]) {
                    final int[] array2 = (int[])o;
                    array = new short[array2.length];
                    for (int i = 0; i < array2.length; ++i) {
                        array[i] = (short)array2[i];
                    }
                }
                else {
                    if (!(o instanceof long[])) {
                        throw new IllegalArgumentException("Unsupported type for TIFF SHORT: " + o.getClass());
                    }
                    final long[] array3 = (long[])o;
                    array = new short[array3.length];
                    for (int j = 0; j < array3.length; ++j) {
                        array[j] = (short)array3[j];
                    }
                }
                imageOutputStream.writeShorts(array, 0, array.length);
                break;
            }
            case 4:
            case 9: {
                int[] array4;
                if (o instanceof int[]) {
                    array4 = (int[])o;
                }
                else {
                    if (!(o instanceof long[])) {
                        throw new IllegalArgumentException("Unsupported type for TIFF LONG: " + o.getClass());
                    }
                    final long[] array5 = (long[])o;
                    array4 = new int[array5.length];
                    for (int k = 0; k < array5.length; ++k) {
                        array4[k] = (int)array5[k];
                    }
                }
                imageOutputStream.writeInts(array4, 0, array4.length);
                break;
            }
            case 5:
            case 10: {
                for (final Rational rational2 : (Rational[])o) {
                    imageOutputStream.writeInt((int)rational2.numerator());
                    imageOutputStream.writeInt((int)rational2.denominator());
                }
                break;
            }
            case 11: {
                if (o instanceof float[]) {
                    final float[] array7 = (float[])o;
                    imageOutputStream.writeFloats(array7, 0, array7.length);
                    break;
                }
                throw new IllegalArgumentException("Unsupported type for TIFF FLOAT: " + o.getClass());
            }
            case 12: {
                if (o instanceof double[]) {
                    final double[] array8 = (double[])o;
                    imageOutputStream.writeDoubles(array8, 0, array8.length);
                    break;
                }
                throw new IllegalArgumentException("Unsupported type for TIFF DOUBLE: " + o.getClass());
            }
            case 16:
            case 17: {
                if (!this.longOffsets)
                if (o instanceof long[]) {
                    final long[] array9 = (long[])o;
                    imageOutputStream.writeLongs(array9, 0, array9.length);
                    break;
                }
                throw new IllegalArgumentException("Unsupported type for TIFF LONG8: " + o.getClass());
            }
            case 2: {
                this.writeStrings(imageOutputStream, (String[])o);
                break;
            }
            default: {
                throw new IllegalArgumentException("Unsupported TIFF type: " + n);
            }
        }
    }
    
    private void writeStrings(final ImageOutputStream imageOutputStream, final String... array) throws IOException {
        for (int length = array.length, i = 0; i < length; ++i) {
            imageOutputStream.write(array[i].getBytes(StandardCharsets.UTF_8));
            imageOutputStream.write(0);
        }
    }
    
    private void writeValueAt(final long n, final Object o, final short n2, final ImageOutputStream imageOutputStream) throws IOException {
        this.writeOffset(imageOutputStream, n);
        final long streamPosition = imageOutputStream.getStreamPosition();
        imageOutputStream.seek(n);
        this.writeValueInline(o, n2, imageOutputStream);
        imageOutputStream.seek(streamPosition);
    }
    
    public void writeOffset(final ImageOutputStream imageOutputStream, final long n) throws IOException {
        if (this.longOffsets) {
            imageOutputStream.writeLong(this.assertLongOffset(n));
        }
        else {
            imageOutputStream.writeInt(this.assertIntegerOffset(n));
        }
    }
    
    public int offsetSize() {
        return this.offsetSize;
    }
    
    private int assertIntegerOffset(final long n) throws IIOException {
        if (n < 0L || n > 4294967295L) {
            throw new IIOException("Integer overflow for TIFF stream");
        }
        return (int)n;
    }
    
    private long assertLongOffset(final long n) throws IIOException {
        if (n < 0L) {
            throw new IIOException("Long overflow for BigTIFF stream");
        }
        return n;
    }
}
