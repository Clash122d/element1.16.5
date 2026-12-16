// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfwriter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandler;
import java.security.NoSuchAlgorithmException;
import java.security.MessageDigest;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.util.Hex;
import java.io.SequenceInputStream;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.COSFilterInputStream;
import org.apache.pdfbox.cos.COSInteger;
import java.io.InputStream;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessInputStream;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdfparser.PDFXRefStream;
import java.util.Collections;
import org.apache.pdfbox.util.Charsets;
import org.apache.pdfbox.cos.COSUpdateInfo;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSName;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSNumber;
import java.util.Collection;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SignatureInterface;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.util.Deque;
import java.util.Set;
import java.util.List;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSBase;
import java.util.Map;
import java.io.OutputStream;
import java.text.NumberFormat;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.io.Closeable;
import org.apache.pdfbox.cos.ICOSVisitor;

public class COSWriter implements ICOSVisitor, Closeable
{
    private static final Log LOG;
    public static final byte[] DICT_OPEN;
    public static final byte[] DICT_CLOSE;
    public static final byte[] SPACE;
    public static final byte[] COMMENT;
    public static final byte[] VERSION;
    public static final byte[] GARBAGE;
    public static final byte[] EOF;
    public static final byte[] REFERENCE;
    public static final byte[] XREF;
    public static final byte[] XREF_FREE;
    public static final byte[] XREF_USED;
    public static final byte[] TRAILER;
    public static final byte[] STARTXREF;
    public static final byte[] OBJ;
    public static final byte[] ENDOBJ;
    public static final byte[] ARRAY_OPEN;
    public static final byte[] ARRAY_CLOSE;
    public static final byte[] STREAM;
    public static final byte[] ENDSTREAM;
    private final NumberFormat formatXrefOffset;
    private final NumberFormat formatXrefGeneration;
    private OutputStream output;
    private COSStandardOutputStream standardOutput;
    private long startxref;
    private long number;
    private final Map<COSBase, COSObjectKey> objectKeys;
    private final Map<COSObjectKey, COSBase> keyObject;
    private final List<COSWriterXRefEntry> xRefEntries;
    private final Set<COSBase> objectsToWriteSet;
    private final Deque<COSBase> objectsToWrite;
    private final Set<COSBase> writtenObjects;
    private final Set<COSBase> actualsAdded;
    private COSObjectKey currentObjectKey;
    private PDDocument pdDocument;
    private FDFDocument fdfDocument;
    private boolean willEncrypt;
    private boolean incrementalUpdate;
    private boolean reachedSignature;
    private long signatureOffset;
    private long signatureLength;
    private long byteRangeOffset;
    private long byteRangeLength;
    private RandomAccessRead incrementalInput;
    private OutputStream incrementalOutput;
    private SignatureInterface signatureInterface;
    private byte[] incrementPart;
    private COSArray byteRangeArray;
    
    public COSWriter(final OutputStream outputStream) {
        this.formatXrefOffset = new DecimalFormat("0000000000", DecimalFormatSymbols.getInstance(Locale.US));
        this.formatXrefGeneration = new DecimalFormat("00000", DecimalFormatSymbols.getInstance(Locale.US));
        this.startxref = 0L;
        this.number = 0L;
        this.objectKeys = new Hashtable<COSBase, COSObjectKey>();
        this.keyObject = new HashMap<COSObjectKey, COSBase>();
        this.xRefEntries = new ArrayList<COSWriterXRefEntry>();
        this.objectsToWriteSet = new HashSet<COSBase>();
        this.objectsToWrite = new LinkedList<COSBase>();
        this.writtenObjects = new HashSet<COSBase>();
        this.actualsAdded = new HashSet<COSBase>();
        this.currentObjectKey = null;
        this.pdDocument = null;
        this.fdfDocument = null;
        this.willEncrypt = false;
        this.incrementalUpdate = false;
        this.reachedSignature = false;
        this.setOutput(outputStream);
        this.setStandardOutput(new COSStandardOutputStream(this.output));
    }
    
    public COSWriter(final OutputStream outputStream, final RandomAccessRead inputData) throws IOException {
        this.formatXrefOffset = new DecimalFormat("0000000000", DecimalFormatSymbols.getInstance(Locale.US));
        this.formatXrefGeneration = new DecimalFormat("00000", DecimalFormatSymbols.getInstance(Locale.US));
        this.startxref = 0L;
        this.number = 0L;
        this.objectKeys = new Hashtable<COSBase, COSObjectKey>();
        this.keyObject = new HashMap<COSObjectKey, COSBase>();
        this.xRefEntries = new ArrayList<COSWriterXRefEntry>();
        this.objectsToWriteSet = new HashSet<COSBase>();
        this.objectsToWrite = new LinkedList<COSBase>();
        this.writtenObjects = new HashSet<COSBase>();
        this.actualsAdded = new HashSet<COSBase>();
        this.currentObjectKey = null;
        this.pdDocument = null;
        this.fdfDocument = null;
        this.willEncrypt = false;
        this.incrementalUpdate = false;
        this.reachedSignature = false;
        this.setOutput(new ByteArrayOutputStream());
        this.setStandardOutput(new COSStandardOutputStream(this.output, inputData.length()));
        this.incrementalInput = inputData;
        this.incrementalOutput = outputStream;
        this.incrementalUpdate = true;
    }
    
    public COSWriter(final OutputStream outputStream, final RandomAccessRead inputData, final Set<COSDictionary> objectsToWrite) throws IOException {
        this(outputStream, inputData);
        this.objectsToWrite.addAll(objectsToWrite);
    }
    
    private void prepareIncrement(final PDDocument doc) {
        try {
            if (doc != null) {
                final COSDocument cosDoc = doc.getDocument();
                final Map<COSObjectKey, Long> xrefTable = cosDoc.getXrefTable();
                final Set<COSObjectKey> keySet = xrefTable.keySet();
                long highestNumber = doc.getDocument().getHighestXRefObjectNumber();
                for (final COSObjectKey cosObjectKey : keySet) {
                    final COSBase object = cosDoc.getObjectFromPool(cosObjectKey).getObject();
                    if (object != null && cosObjectKey != null && !(object instanceof COSNumber)) {
                        this.objectKeys.put(object, cosObjectKey);
                        this.keyObject.put(cosObjectKey, object);
                    }
                    if (cosObjectKey != null) {
                        final long num = cosObjectKey.getNumber();
                        if (num <= highestNumber) {
                            continue;
                        }
                        highestNumber = num;
                    }
                }
                this.setNumber(highestNumber);
            }
        }
        catch (final IOException e) {
            COSWriter.LOG.error(e, e);
        }
    }
    
    protected void addXRefEntry(final COSWriterXRefEntry entry) {
        this.getXRefEntries().add(entry);
    }
    
    @Override
    public void close() throws IOException {
        if (this.getStandardOutput() != null) {
            this.getStandardOutput().close();
        }
        if (this.incrementalOutput != null) {
            this.incrementalOutput.close();
        }
    }
    
    protected long getNumber() {
        return this.number;
    }
    
    public Map<COSBase, COSObjectKey> getObjectKeys() {
        return this.objectKeys;
    }
    
    protected OutputStream getOutput() {
        return this.output;
    }
    
    protected COSStandardOutputStream getStandardOutput() {
        return this.standardOutput;
    }
    
    protected long getStartxref() {
        return this.startxref;
    }
    
    protected List<COSWriterXRefEntry> getXRefEntries() {
        return this.xRefEntries;
    }
    
    protected void setNumber(final long newNumber) {
        this.number = newNumber;
    }
    
    private void setOutput(final OutputStream newOutput) {
        this.output = newOutput;
    }
    
    private void setStandardOutput(final COSStandardOutputStream newStandardOutput) {
        this.standardOutput = newStandardOutput;
    }
    
    protected void setStartxref(final long newStartxref) {
        this.startxref = newStartxref;
    }
    
    protected void doWriteBody(final COSDocument doc) throws IOException {
        final COSDictionary trailer = doc.getTrailer();
        final COSDictionary root = trailer.getCOSDictionary(COSName.ROOT);
        final COSDictionary info = trailer.getCOSDictionary(COSName.INFO);
        final COSDictionary encrypt = trailer.getCOSDictionary(COSName.ENCRYPT);
        if (root != null) {
            this.addObjectToWrite(root);
        }
        if (info != null) {
            this.addObjectToWrite(info);
        }
        this.doWriteObjects();
        this.willEncrypt = false;
        if (encrypt != null) {
            this.addObjectToWrite(encrypt);
        }
        this.doWriteObjects();
    }
    
    private void doWriteObjects() throws IOException {
        while (this.objectsToWrite.size() > 0) {
            final COSBase nextObject = this.objectsToWrite.removeFirst();
            this.objectsToWriteSet.remove(nextObject);
            this.doWriteObject(nextObject);
        }
    }
    
    private void addObjectToWrite(final COSBase object) {
        COSBase actual = object;
        if (actual instanceof COSObject) {
            actual = ((COSObject)actual).getObject();
        }
        if (!this.writtenObjects.contains(object) && !this.objectsToWriteSet.contains(object) && !this.actualsAdded.contains(actual)) {
            COSBase cosBase = null;
            COSObjectKey cosObjectKey = null;
            if (actual != null) {
                cosObjectKey = this.objectKeys.get(actual);
            }
            if (cosObjectKey != null) {
                cosBase = this.keyObject.get(cosObjectKey);
            }
            if (actual != null && this.objectKeys.containsKey(actual) && !this.isNeedToBeUpdated(object) && !this.isNeedToBeUpdated(cosBase)) {
                return;
            }
            this.objectsToWrite.add(object);
            this.objectsToWriteSet.add(object);
            if (actual != null) {
                this.actualsAdded.add(actual);
            }
        }
    }
    
    private boolean isNeedToBeUpdated(final COSBase base) {
        return base instanceof COSUpdateInfo && ((COSUpdateInfo)base).isNeedToBeUpdated();
    }
    
    public void doWriteObject(final COSBase obj) throws IOException {
        this.writtenObjects.add(obj);
        this.currentObjectKey = this.getObjectKey(obj);
        this.addXRefEntry(new COSWriterXRefEntry(this.getStandardOutput().getPos(), obj, this.currentObjectKey));
        this.getStandardOutput().write(String.valueOf(this.currentObjectKey.getNumber()).getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().write(COSWriter.SPACE);
        this.getStandardOutput().write(String.valueOf(this.currentObjectKey.getGeneration()).getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().write(COSWriter.SPACE);
        this.getStandardOutput().write(COSWriter.OBJ);
        this.getStandardOutput().writeEOL();
        obj.accept(this);
        this.getStandardOutput().writeEOL();
        this.getStandardOutput().write(COSWriter.ENDOBJ);
        this.getStandardOutput().writeEOL();
    }
    
    protected void doWriteHeader(final COSDocument doc) throws IOException {
        String headerString;
        if (this.fdfDocument != null) {
            headerString = "%FDF-" + Float.toString(doc.getVersion());
        }
        else {
            headerString = "%PDF-" + Float.toString(doc.getVersion());
        }
        this.getStandardOutput().write(headerString.getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().writeEOL();
        this.getStandardOutput().write(COSWriter.COMMENT);
        this.getStandardOutput().write(COSWriter.GARBAGE);
        this.getStandardOutput().writeEOL();
    }
    
    protected void doWriteTrailer(final COSDocument doc) throws IOException {
        this.getStandardOutput().write(COSWriter.TRAILER);
        this.getStandardOutput().writeEOL();
        final COSDictionary trailer = doc.getTrailer();
        Collections.sort(this.getXRefEntries());
        final COSWriterXRefEntry lastEntry = this.getXRefEntries().get(this.getXRefEntries().size() - 1);
        trailer.setLong(COSName.SIZE, lastEntry.getKey().getNumber() + 1L);
        if (!this.incrementalUpdate) {
            trailer.removeItem(COSName.PREV);
        }
        if (!doc.isXRefStream()) {
            trailer.removeItem(COSName.XREF_STM);
        }
        trailer.removeItem(COSName.DOC_CHECKSUM);
        final COSArray idArray = trailer.getCOSArray(COSName.ID);
        if (idArray != null) {
            idArray.setDirect(true);
        }
        trailer.accept(this);
    }
    
    private void doWriteXRefInc(final COSDocument doc, final long hybridPrev) throws IOException {
        if (doc.isXRefStream() || hybridPrev != -1L) {
            final PDFXRefStream pdfxRefStream = new PDFXRefStream(doc);
            final List<COSWriterXRefEntry> xRefEntries2 = this.getXRefEntries();
            for (final COSWriterXRefEntry cosWriterXRefEntry : xRefEntries2) {
                pdfxRefStream.addEntry(cosWriterXRefEntry);
            }
            final COSDictionary trailer = doc.getTrailer();
            if (this.incrementalUpdate) {
                trailer.setLong(COSName.PREV, doc.getStartXref());
            }
            else {
                trailer.removeItem(COSName.PREV);
            }
            pdfxRefStream.addTrailerInfo(trailer);
            pdfxRefStream.setSize(this.getNumber() + 2L);
            this.setStartxref(this.getStandardOutput().getPos());
            final COSStream stream2 = pdfxRefStream.getStream();
            this.doWriteObject(stream2);
        }
        if (!doc.isXRefStream() || hybridPrev != -1L) {
            final COSDictionary trailer2 = doc.getTrailer();
            trailer2.setLong(COSName.PREV, doc.getStartXref());
            if (hybridPrev != -1L) {
                final COSName xrefStm = COSName.XREF_STM;
                trailer2.removeItem(xrefStm);
                trailer2.setLong(xrefStm, this.getStartxref());
            }
            this.doWriteXRefTable();
            this.doWriteTrailer(doc);
        }
    }
    
    private void doWriteXRefTable() throws IOException {
        this.addXRefEntry(COSWriterXRefEntry.getNullEntry());
        Collections.sort(this.getXRefEntries());
        this.setStartxref(this.getStandardOutput().getPos());
        this.getStandardOutput().write(COSWriter.XREF);
        this.getStandardOutput().writeEOL();
        final Long[] xRefRanges = this.getXRefRanges(this.getXRefEntries());
        final int xRefLength = xRefRanges.length;
        int x = 0;
        int j = 0;
        while (x < xRefLength && xRefLength % 2 == 0) {
            this.writeXrefRange(xRefRanges[x], xRefRanges[x + 1]);
            for (int i = 0; i < xRefRanges[x + 1]; ++i) {
                this.writeXrefEntry(this.xRefEntries.get(j++));
            }
            x += 2;
        }
    }
    
    private void doWriteIncrement() throws IOException {
        IOUtils.copy(new RandomAccessInputStream(this.incrementalInput), this.incrementalOutput);
        this.incrementalOutput.write(((ByteArrayOutputStream)this.output).toByteArray());
    }
    
    private void doWriteSignature() throws IOException {
        final long inLength = this.incrementalInput.length();
        final long beforeLength = this.signatureOffset;
        final long afterOffset = this.signatureOffset + this.signatureLength;
        final long afterLength = this.getStandardOutput().getPos() - (inLength + this.signatureLength) - (this.signatureOffset - inLength);
        final String byteRange = "0 " + beforeLength + " " + afterOffset + " " + afterLength + "]";
        this.byteRangeArray.set(0, COSInteger.ZERO);
        this.byteRangeArray.set(1, COSInteger.get(beforeLength));
        this.byteRangeArray.set(2, COSInteger.get(afterOffset));
        this.byteRangeArray.set(3, COSInteger.get(afterLength));
        if (byteRange.length() > this.byteRangeLength) {
            throw new IOException("Can't write new byteRange '" + byteRange + "' not enough space: byteRange.length(): " + byteRange.length() + ", byteRangeLength: " + this.byteRangeLength);
        }
        final ByteArrayOutputStream byteOut = (ByteArrayOutputStream)this.output;
        byteOut.flush();
        this.incrementPart = byteOut.toByteArray();
        final byte[] byteRangeBytes = byteRange.getBytes(Charsets.ISO_8859_1);
        for (int i = 0; i < this.byteRangeLength; ++i) {
            if (i >= byteRangeBytes.length) {
                this.incrementPart[(int)(this.byteRangeOffset + i - inLength)] = 32;
            }
            else {
                this.incrementPart[(int)(this.byteRangeOffset + i - inLength)] = byteRangeBytes[i];
            }
        }
        if (this.signatureInterface != null) {
            final InputStream dataToSign = this.getDataToSign();
            final byte[] signatureBytes = this.signatureInterface.sign(dataToSign);
            this.writeExternalSignature(signatureBytes);
        }
    }
    
    public InputStream getDataToSign() throws IOException {
        if (this.incrementPart == null || this.incrementalInput == null) {
            throw new IllegalStateException("PDF not prepared for signing");
        }
        final int incPartSigOffset = (int)(this.signatureOffset - this.incrementalInput.length());
        final int afterSigOffset = incPartSigOffset + (int)this.signatureLength;
        final int[] range = { 0, incPartSigOffset, afterSigOffset, this.incrementPart.length - afterSigOffset };
        return new SequenceInputStream(new RandomAccessInputStream(this.incrementalInput), new COSFilterInputStream(this.incrementPart, range));
    }
    
    public void writeExternalSignature(final byte[] cmsSignature) throws IOException {
        if (this.incrementPart == null || this.incrementalInput == null) {
            throw new IllegalStateException("PDF not prepared for setting signature");
        }
        final byte[] signatureBytes = Hex.getBytes(cmsSignature);
        if (signatureBytes.length > this.signatureLength - 2L) {
            throw new IOException("Can't write signature, not enough space");
        }
        final int incPartSigOffset = (int)(this.signatureOffset - this.incrementalInput.length());
        System.arraycopy(signatureBytes, 0, this.incrementPart, incPartSigOffset + 1, signatureBytes.length);
        IOUtils.copy(new RandomAccessInputStream(this.incrementalInput), this.incrementalOutput);
        this.incrementalOutput.write(this.incrementPart);
        this.incrementPart = null;
    }
    
    private void writeXrefRange(final long x, final long y) throws IOException {
        this.getStandardOutput().write(String.valueOf(x).getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().write(COSWriter.SPACE);
        this.getStandardOutput().write(String.valueOf(y).getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().writeEOL();
    }
    
    private void writeXrefEntry(final COSWriterXRefEntry entry) throws IOException {
        final String offset = this.formatXrefOffset.format(entry.getOffset());
        final String generation = this.formatXrefGeneration.format(entry.getKey().getGeneration());
        this.getStandardOutput().write(offset.getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().write(COSWriter.SPACE);
        this.getStandardOutput().write(generation.getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().write(COSWriter.SPACE);
        this.getStandardOutput().write(entry.isFree() ? COSWriter.XREF_FREE : COSWriter.XREF_USED);
        this.getStandardOutput().writeCRLF();
    }
    
    protected Long[] getXRefRanges(final List<COSWriterXRefEntry> xRefEntriesList) {
        long last = -2L;
        long count = 1L;
        final List<Long> list = new ArrayList<Long>();
        for (final COSWriterXRefEntry object : xRefEntriesList) {
            final long nr = object.getKey().getNumber();
            if (nr == last + 1L) {
                ++count;
                last = nr;
            }
            else if (last == -2L) {
                last = nr;
            }
            else {
                list.add(last - count + 1L);
                list.add(count);
                last = nr;
                count = 1L;
            }
        }
        if (xRefEntriesList.size() > 0) {
            list.add(last - count + 1L);
            list.add(count);
        }
        return list.toArray(new Long[list.size()]);
    }
    
    private COSObjectKey getObjectKey(final COSBase obj) {
        COSBase actual = obj;
        if (actual instanceof COSObject) {
            actual = ((COSObject)obj).getObject();
        }
        COSObjectKey key = this.objectKeys.get(obj);
        if (key == null && actual != null) {
            key = this.objectKeys.get(actual);
        }
        if (key == null) {
            this.setNumber(this.getNumber() + 1L);
            key = new COSObjectKey(this.getNumber(), 0);
            this.objectKeys.put(obj, key);
            if (actual != null) {
                this.objectKeys.put(actual, key);
            }
        }
        return key;
    }
    
    @Override
    public Object visitFromArray(final COSArray obj) throws IOException {
        int count = 0;
        this.getStandardOutput().write(COSWriter.ARRAY_OPEN);
        final Iterator<COSBase> i = obj.iterator();
        while (i.hasNext()) {
            final COSBase current = i.next();
            if (current instanceof COSDictionary) {
                if (current.isDirect()) {
                    this.visitFromDictionary((COSDictionary)current);
                }
                else {
                    this.addObjectToWrite(current);
                    this.writeReference(current);
                }
            }
            else if (current instanceof COSObject) {
                final COSBase subValue = ((COSObject)current).getObject();
                if (this.willEncrypt || this.incrementalUpdate || subValue instanceof COSDictionary || subValue == null) {
                    this.addObjectToWrite(current);
                    this.writeReference(current);
                }
                else {
                    subValue.accept(this);
                }
            }
            else if (current == null) {
                COSNull.NULL.accept(this);
            }
            else {
                current.accept(this);
            }
            ++count;
            if (i.hasNext()) {
                if (count % 10 == 0) {
                    this.getStandardOutput().writeEOL();
                }
                else {
                    this.getStandardOutput().write(COSWriter.SPACE);
                }
            }
        }
        this.getStandardOutput().write(COSWriter.ARRAY_CLOSE);
        this.getStandardOutput().writeEOL();
        return null;
    }
    
    @Override
    public Object visitFromBoolean(final COSBoolean obj) throws IOException {
        obj.writePDF(this.getStandardOutput());
        return null;
    }
    
    @Override
    public Object visitFromDictionary(final COSDictionary obj) throws IOException {
        if (!this.reachedSignature) {
            final COSBase itemType = obj.getItem(COSName.TYPE);
            if (COSName.SIG.equals(itemType) || COSName.DOC_TIME_STAMP.equals(itemType)) {
                this.reachedSignature = true;
            }
        }
        this.getStandardOutput().write(COSWriter.DICT_OPEN);
        this.getStandardOutput().writeEOL();
        for (final Map.Entry<COSName, COSBase> entry : obj.entrySet()) {
            final COSBase value = entry.getValue();
            if (value != null) {
                entry.getKey().accept(this);
                this.getStandardOutput().write(COSWriter.SPACE);
                if (value instanceof COSDictionary) {
                    final COSDictionary dict = (COSDictionary)value;
                    if (!this.incrementalUpdate) {
                        COSBase item = dict.getItem(COSName.XOBJECT);
                        if (item != null && !COSName.XOBJECT.equals(entry.getKey())) {
                            item.setDirect(true);
                        }
                        item = dict.getItem(COSName.RESOURCES);
                        if (item != null && !COSName.RESOURCES.equals(entry.getKey())) {
                            item.setDirect(true);
                        }
                    }
                    if (dict.isDirect()) {
                        this.visitFromDictionary(dict);
                    }
                    else {
                        this.addObjectToWrite(dict);
                        this.writeReference(dict);
                    }
                }
                else if (value instanceof COSObject) {
                    final COSBase subValue = ((COSObject)value).getObject();
                    if (this.willEncrypt || this.incrementalUpdate || subValue instanceof COSDictionary || subValue == null) {
                        this.addObjectToWrite(value);
                        this.writeReference(value);
                    }
                    else {
                        subValue.accept(this);
                    }
                }
                else if (this.reachedSignature && COSName.CONTENTS.equals(entry.getKey())) {
                    this.signatureOffset = this.getStandardOutput().getPos();
                    value.accept(this);
                    this.signatureLength = this.getStandardOutput().getPos() - this.signatureOffset;
                }
                else if (this.reachedSignature && COSName.BYTERANGE.equals(entry.getKey())) {
                    this.byteRangeArray = entry.getValue();
                    this.byteRangeOffset = this.getStandardOutput().getPos() + 1L;
                    value.accept(this);
                    this.byteRangeLength = this.getStandardOutput().getPos() - 1L - this.byteRangeOffset;
                    this.reachedSignature = false;
                }
                else {
                    value.accept(this);
                }
                this.getStandardOutput().writeEOL();
            }
        }
        this.getStandardOutput().write(COSWriter.DICT_CLOSE);
        this.getStandardOutput().writeEOL();
        return null;
    }
    
    @Override
    public Object visitFromDocument(final COSDocument doc) throws IOException {
        if (!this.incrementalUpdate) {
            this.doWriteHeader(doc);
        }
        else {
            this.getStandardOutput().writeCRLF();
        }
        this.doWriteBody(doc);
        final COSDictionary trailer = doc.getTrailer();
        long hybridPrev = -1L;
        if (trailer != null) {
            hybridPrev = trailer.getLong(COSName.XREF_STM);
        }
        if (this.incrementalUpdate || doc.isXRefStream()) {
            this.doWriteXRefInc(doc, hybridPrev);
        }
        else {
            this.doWriteXRefTable();
            this.doWriteTrailer(doc);
        }
        this.getStandardOutput().write(COSWriter.STARTXREF);
        this.getStandardOutput().writeEOL();
        this.getStandardOutput().write(String.valueOf(this.getStartxref()).getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().writeEOL();
        this.getStandardOutput().write(COSWriter.EOF);
        this.getStandardOutput().writeEOL();
        if (this.incrementalUpdate) {
            if (this.signatureOffset == 0L || this.byteRangeOffset == 0L) {
                this.doWriteIncrement();
            }
            else {
                this.doWriteSignature();
            }
        }
        return null;
    }
    
    @Override
    public Object visitFromFloat(final COSFloat obj) throws IOException {
        obj.writePDF(this.getStandardOutput());
        return null;
    }
    
    @Override
    public Object visitFromInt(final COSInteger obj) throws IOException {
        obj.writePDF(this.getStandardOutput());
        return null;
    }
    
    @Override
    public Object visitFromName(final COSName obj) throws IOException {
        obj.writePDF(this.getStandardOutput());
        return null;
    }
    
    @Override
    public Object visitFromNull(final COSNull obj) throws IOException {
        obj.writePDF(this.getStandardOutput());
        return null;
    }
    
    public void writeReference(final COSBase obj) throws IOException {
        final COSObjectKey key = this.getObjectKey(obj);
        this.getStandardOutput().write(String.valueOf(key.getNumber()).getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().write(COSWriter.SPACE);
        this.getStandardOutput().write(String.valueOf(key.getGeneration()).getBytes(Charsets.ISO_8859_1));
        this.getStandardOutput().write(COSWriter.SPACE);
        this.getStandardOutput().write(COSWriter.REFERENCE);
    }
    
    @Override
    public Object visitFromStream(final COSStream obj) throws IOException {
        if (this.willEncrypt) {
            this.pdDocument.getEncryption().getSecurityHandler().encryptStream(obj, this.currentObjectKey.getNumber(), this.currentObjectKey.getGeneration());
        }
        InputStream input = null;
        try {
            this.visitFromDictionary(obj);
            this.getStandardOutput().write(COSWriter.STREAM);
            this.getStandardOutput().writeCRLF();
            input = obj.createRawInputStream();
            IOUtils.copy(input, this.getStandardOutput());
            this.getStandardOutput().writeCRLF();
            this.getStandardOutput().write(COSWriter.ENDSTREAM);
            this.getStandardOutput().writeEOL();
            return null;
        }
        finally {
            if (input != null) {
                input.close();
            }
        }
    }
    
    @Override
    public Object visitFromString(final COSString obj) throws IOException {
        if (this.willEncrypt) {
            this.pdDocument.getEncryption().getSecurityHandler().encryptString(obj, this.currentObjectKey.getNumber(), this.currentObjectKey.getGeneration());
        }
        writeString(obj, this.getStandardOutput());
        return null;
    }
    
    public void write(final COSDocument doc) throws IOException {
        final PDDocument pdDoc = new PDDocument(doc);
        this.write(pdDoc);
    }
    
    public void write(final PDDocument doc) throws IOException {
        this.write(doc, null);
    }
    
    public void write(final PDDocument doc, final SignatureInterface signInterface) throws IOException {
        final Long idTime = (doc.getDocumentId() == null) ? System.currentTimeMillis() : doc.getDocumentId();
        this.pdDocument = doc;
        this.signatureInterface = signInterface;
        if (this.incrementalUpdate) {
            this.prepareIncrement(doc);
        }
        if (doc.isAllSecurityToBeRemoved()) {
            this.willEncrypt = false;
            final COSDocument cosDoc = doc.getDocument();
            final COSDictionary trailer = cosDoc.getTrailer();
            trailer.removeItem(COSName.ENCRYPT);
        }
        else if (this.pdDocument.getEncryption() != null) {
            if (!this.incrementalUpdate) {
                final SecurityHandler securityHandler = this.pdDocument.getEncryption().getSecurityHandler();
                if (!securityHandler.hasProtectionPolicy()) {
                    throw new IllegalStateException("PDF contains an encryption dictionary, please remove it with setAllSecurityToBeRemoved() or set a protection policy with protect()");
                }
                securityHandler.prepareDocumentForEncryption(this.pdDocument);
            }
            this.willEncrypt = true;
        }
        else {
            this.willEncrypt = false;
        }
        final COSDocument cosDoc = this.pdDocument.getDocument();
        final COSDictionary trailer = cosDoc.getTrailer();
        COSArray idArray = null;
        boolean missingID = true;
        final COSBase base = trailer.getDictionaryObject(COSName.ID);
        if (base instanceof COSArray) {
            idArray = (COSArray)base;
            if (idArray.size() == 2) {
                missingID = false;
            }
        }
        if (idArray != null && idArray.size() == 2) {
            missingID = false;
        }
        Label_0437: {
            if (!missingID) {
                if (!this.incrementalUpdate) {
                    break Label_0437;
                }
            }
            MessageDigest md5;
            try {
                md5 = MessageDigest.getInstance("MD5");
            }
            catch (final NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
            md5.update(Long.toString(idTime).getBytes(Charsets.ISO_8859_1));
            final COSDictionary info = trailer.getCOSDictionary(COSName.INFO);
            if (info != null) {
                for (final COSBase cosBase : info.getValues()) {
                    md5.update(cosBase.toString().getBytes(Charsets.ISO_8859_1));
                }
            }
            final COSString firstID = (COSString)(missingID ? new COSString(md5.digest()) : idArray.get(0));
            final COSString secondID = missingID ? firstID : new COSString(md5.digest());
            idArray = new COSArray();
            idArray.add(firstID);
            idArray.add(secondID);
            trailer.setItem(COSName.ID, idArray);
        }
        cosDoc.accept(this);
    }
    
    public void write(final FDFDocument doc) throws IOException {
        this.fdfDocument = doc;
        this.willEncrypt = false;
        final COSDocument cosDoc = this.fdfDocument.getDocument();
        cosDoc.accept(this);
    }
    
    public static void writeString(final COSString string, final OutputStream output) throws IOException {
        writeString(string.getBytes(), string.getForceHexForm(), output);
    }
    
    public static void writeString(final byte[] bytes, final OutputStream output) throws IOException {
        writeString(bytes, false, output);
    }
    
    private static void writeString(final byte[] bytes, final boolean forceHex, final OutputStream output) throws IOException {
        boolean isASCII = true;
        if (!forceHex) {
            for (final byte b : bytes) {
                if (b < 0) {
                    isASCII = false;
                    break;
                }
                if (b == 13 || b == 10) {
                    isASCII = false;
                    break;
                }
            }
        }
        if (isASCII && !forceHex) {
            output.write(40);
            for (final byte b : bytes) {
                switch (b) {
                    case 40:
                    case 41:
                    case 92: {
                        output.write(92);
                        output.write(b);
                        break;
                    }
                    default: {
                        output.write(b);
                        break;
                    }
                }
            }
            output.write(41);
        }
        else {
            output.write(60);
            Hex.writeHexBytes(bytes, output);
            output.write(62);
        }
    }
    
    static {
        LOG = LogFactory.getLog(COSWriter.class);
        DICT_OPEN = "<<".getBytes(Charsets.US_ASCII);
        DICT_CLOSE = ">>".getBytes(Charsets.US_ASCII);
        SPACE = new byte[] { 32 };
        COMMENT = new byte[] { 37 };
        VERSION = "PDF-1.4".getBytes(Charsets.US_ASCII);
        GARBAGE = new byte[] { -10, -28, -4, -33 };
        EOF = "%%EOF".getBytes(Charsets.US_ASCII);
        REFERENCE = "R".getBytes(Charsets.US_ASCII);
        XREF = "xref".getBytes(Charsets.US_ASCII);
        XREF_FREE = "f".getBytes(Charsets.US_ASCII);
        XREF_USED = "n".getBytes(Charsets.US_ASCII);
        TRAILER = "trailer".getBytes(Charsets.US_ASCII);
        STARTXREF = "startxref".getBytes(Charsets.US_ASCII);
        OBJ = "obj".getBytes(Charsets.US_ASCII);
        ENDOBJ = "endobj".getBytes(Charsets.US_ASCII);
        ARRAY_OPEN = "[".getBytes(Charsets.US_ASCII);
        ARRAY_CLOSE = "]".getBytes(Charsets.US_ASCII);
        STREAM = "stream".getBytes(Charsets.US_ASCII);
        ENDSTREAM = "endstream".getBytes(Charsets.US_ASCII);
    }
}
