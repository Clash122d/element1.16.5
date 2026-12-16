// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import org.apache.pdfbox.cos.COSObject;
import java.util.Collection;
import java.util.LinkedList;
import org.apache.pdfbox.pdfwriter.COSWriterXRefEntry;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDocument;
import java.util.TreeSet;
import java.util.TreeMap;
import org.apache.pdfbox.cos.COSStream;
import java.util.Set;
import java.util.Map;

public class PDFXRefStream implements PDFXRef
{
    private static final int ENTRY_OBJSTREAM = 2;
    private static final int ENTRY_NORMAL = 1;
    private static final int ENTRY_FREE = 0;
    private final Map<Long, Object> streamData;
    private final Set<Long> objectNumbers;
    private final COSStream stream;
    private long size;
    
    @Deprecated
    public PDFXRefStream() {
        this.size = -1L;
        this.stream = new COSStream();
        this.streamData = new TreeMap<Long, Object>();
        this.objectNumbers = new TreeSet<Long>();
    }
    
    public PDFXRefStream(final COSDocument cosDocument) {
        this.size = -1L;
        this.stream = cosDocument.createCOSStream();
        this.streamData = new TreeMap<Long, Object>();
        this.objectNumbers = new TreeSet<Long>();
    }
    
    public COSStream getStream() throws IOException {
        this.stream.setItem(COSName.TYPE, COSName.XREF);
        if (this.size == -1L) {
            throw new IllegalArgumentException("size is not set in xrefstream");
        }
        this.stream.setLong(COSName.SIZE, this.size);
        final List<Long> indexEntry = this.getIndexEntry();
        final COSArray indexAsArray = new COSArray();
        for (final Long i : indexEntry) {
            indexAsArray.add(COSInteger.get(i));
        }
        this.stream.setItem(COSName.INDEX, indexAsArray);
        final int[] wEntry = this.getWEntry();
        final COSArray wAsArray = new COSArray();
        for (final int j : wEntry) {
            wAsArray.add(COSInteger.get(j));
        }
        this.stream.setItem(COSName.W, wAsArray);
        final OutputStream outputStream = this.stream.createOutputStream(COSName.FLATE_DECODE);
        this.writeStreamData(outputStream, wEntry);
        outputStream.flush();
        outputStream.close();
        final Set<COSName> keySet = this.stream.keySet();
        for (final COSName cosName : keySet) {
            if (!COSName.ROOT.equals(cosName) && !COSName.INFO.equals(cosName)) {
                if (COSName.PREV.equals(cosName)) {
                    continue;
                }
                if (COSName.ENCRYPT.equals(cosName)) {
                    continue;
                }
                final COSBase dictionaryObject = this.stream.getDictionaryObject(cosName);
                dictionaryObject.setDirect(true);
            }
        }
        return this.stream;
    }
    
    public void addTrailerInfo(final COSDictionary trailerDict) {
        final Set<Map.Entry<COSName, COSBase>> entrySet = trailerDict.entrySet();
        for (final Map.Entry<COSName, COSBase> entry : entrySet) {
            final COSName key = entry.getKey();
            if (COSName.INFO.equals(key) || COSName.ROOT.equals(key) || COSName.ENCRYPT.equals(key) || COSName.ID.equals(key) || COSName.PREV.equals(key)) {
                this.stream.setItem(key, entry.getValue());
            }
        }
    }
    
    public void addEntry(final COSWriterXRefEntry entry) {
        this.objectNumbers.add(entry.getKey().getNumber());
        if (entry.isFree()) {
            final FreeReference value = new FreeReference();
            value.nextGenNumber = entry.getKey().getGeneration();
            value.nextFree = entry.getKey().getNumber();
            this.streamData.put(value.nextFree, value);
        }
        else {
            final NormalReference value2 = new NormalReference();
            value2.genNumber = entry.getKey().getGeneration();
            value2.offset = entry.getOffset();
            this.streamData.put(entry.getKey().getNumber(), value2);
        }
    }
    
    private int[] getWEntry() {
        final long[] wMax = new long[3];
        for (final Object entry : this.streamData.values()) {
            if (entry instanceof FreeReference) {
                final FreeReference free = (FreeReference)entry;
                wMax[0] = Math.max(wMax[0], 0L);
                wMax[1] = Math.max(wMax[1], free.nextFree);
                wMax[2] = Math.max(wMax[2], free.nextGenNumber);
            }
            else if (entry instanceof NormalReference) {
                final NormalReference ref = (NormalReference)entry;
                wMax[0] = Math.max(wMax[0], 1L);
                wMax[1] = Math.max(wMax[1], ref.offset);
                wMax[2] = Math.max(wMax[2], ref.genNumber);
            }
            else {
                if (!(entry instanceof ObjectStreamReference)) {
                    throw new RuntimeException("unexpected reference type");
                }
                final ObjectStreamReference objStream = (ObjectStreamReference)entry;
                wMax[0] = Math.max(wMax[0], 2L);
                wMax[1] = Math.max(wMax[1], objStream.offset);
                wMax[2] = Math.max(wMax[2], objStream.objectNumberOfObjectStream);
            }
        }
        final int[] w = new int[3];
        for (int i = 0; i < w.length; ++i) {
            while (wMax[i] > 0L) {
                final int[] array = w;
                final int n = i;
                ++array[n];
                final long[] array2 = wMax;
                final int n2 = i;
                array2[n2] >>= 8;
            }
        }
        return w;
    }
    
    public void setSize(final long streamSize) {
        this.size = streamSize;
    }
    
    private List<Long> getIndexEntry() {
        final LinkedList<Long> linkedList = new LinkedList<Long>();
        Long first = null;
        Long length = null;
        final Set<Long> objNumbers = new TreeSet<Long>();
        objNumbers.add(0L);
        objNumbers.addAll(this.objectNumbers);
        for (final Long objNumber : objNumbers) {
            if (first == null) {
                first = objNumber;
                length = 1L;
            }
            if (first + length == objNumber) {
                ++length;
            }
            if (first + length < objNumber) {
                linkedList.add(first);
                linkedList.add(length);
                first = objNumber;
                length = 1L;
            }
        }
        linkedList.add(first);
        linkedList.add(length);
        return linkedList;
    }
    
    private void writeNumber(final OutputStream os, long number, final int bytes) throws IOException {
        final byte[] buffer = new byte[bytes];
        for (int i = 0; i < bytes; ++i) {
            buffer[i] = (byte)(number & 0xFFL);
            number >>= 8;
        }
        for (int i = 0; i < bytes; ++i) {
            os.write(buffer[bytes - i - 1]);
        }
    }
    
    private void writeStreamData(final OutputStream os, final int[] w) throws IOException {
        this.writeNumber(os, 0L, w[0]);
        this.writeNumber(os, 0L, w[1]);
        this.writeNumber(os, 65535L, w[2]);
        for (final Object entry : this.streamData.values()) {
            if (entry instanceof FreeReference) {
                final FreeReference free = (FreeReference)entry;
                this.writeNumber(os, 0L, w[0]);
                this.writeNumber(os, free.nextFree, w[1]);
                this.writeNumber(os, free.nextGenNumber, w[2]);
            }
            else if (entry instanceof NormalReference) {
                final NormalReference ref = (NormalReference)entry;
                this.writeNumber(os, 1L, w[0]);
                this.writeNumber(os, ref.offset, w[1]);
                this.writeNumber(os, ref.genNumber, w[2]);
            }
            else {
                if (!(entry instanceof ObjectStreamReference)) {
                    throw new RuntimeException("unexpected reference type");
                }
                final ObjectStreamReference objStream = (ObjectStreamReference)entry;
                this.writeNumber(os, 2L, w[0]);
                this.writeNumber(os, objStream.offset, w[1]);
                this.writeNumber(os, objStream.objectNumberOfObjectStream, w[2]);
            }
        }
    }
    
    @Override
    public COSObject getObject(final int objectNumber) {
        return null;
    }
    
    static class ObjectStreamReference
    {
        long objectNumberOfObjectStream;
        long offset;
    }
    
    static class NormalReference
    {
        int genNumber;
        long offset;
    }
    
    static class FreeReference
    {
        int nextGenNumber;
        long nextFree;
    }
}
