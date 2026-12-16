// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.encryption.DecryptionMaterial;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdmodel.encryption.StandardDecryptionMaterial;
import org.apache.pdfbox.pdmodel.encryption.PublicKeyDecryptionMaterial;
import java.security.KeyStore;
import org.apache.pdfbox.cos.COSDocument;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSInputStream;
import java.util.HashMap;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.util.Charsets;
import org.apache.pdfbox.cos.COSNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeMap;
import java.util.LinkedList;
import org.apache.pdfbox.cos.COSArray;
import java.util.Iterator;
import java.util.Collection;
import org.apache.pdfbox.cos.COSBase;
import java.util.Queue;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSStream;
import java.util.Set;
import java.util.HashSet;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandler;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;
import java.util.List;
import org.apache.pdfbox.cos.COSObjectKey;
import java.util.Map;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;
import org.apache.pdfbox.io.RandomAccessRead;

public class COSParser extends BaseParser
{
    private static final String PDF_HEADER = "%PDF-";
    private static final String FDF_HEADER = "%FDF-";
    private static final String PDF_DEFAULT_VERSION = "1.4";
    private static final String FDF_DEFAULT_VERSION = "1.0";
    private static final char[] XREF_TABLE;
    private static final char[] XREF_STREAM;
    private static final char[] STARTXREF;
    private static final byte[] ENDSTREAM;
    private static final byte[] ENDOBJ;
    private static final long MINIMUM_SEARCH_OFFSET = 6L;
    private static final int X = 120;
    private static final int STRMBUFLEN = 2048;
    private final byte[] strmBuf;
    protected final RandomAccessRead source;
    private AccessPermission accessPermission;
    private InputStream keyStoreInputStream;
    private String password;
    private String keyAlias;
    public static final String SYSPROP_PARSEMINIMAL = "org.apache.pdfbox.pdfparser.nonSequentialPDFParser.parseMinimal";
    public static final String SYSPROP_EOFLOOKUPRANGE = "org.apache.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange";
    private static final int DEFAULT_TRAIL_BYTECOUNT = 2048;
    protected static final char[] EOF_MARKER;
    protected static final char[] OBJ_MARKER;
    private static final char[] TRAILER_MARKER;
    private static final char[] OBJ_STREAM;
    private long trailerOffset;
    protected long fileLen;
    private boolean isLenient;
    protected boolean initialParseDone;
    private boolean trailerWasRebuild;
    private Map<COSObjectKey, Long> bfSearchCOSObjectKeyOffsets;
    private Long lastEOFMarker;
    private List<Long> bfSearchXRefTablesOffsets;
    private List<Long> bfSearchXRefStreamsOffsets;
    private PDEncryption encryption;
    protected SecurityHandler securityHandler;
    private int readTrailBytes;
    private static final Log LOG;
    protected XrefTrailerResolver xrefTrailerResolver;
    public static final String TMP_FILE_PREFIX = "tmpPDF";
    private static final int STREAMCOPYBUFLEN = 8192;
    private final byte[] streamCopyBuf;
    
    public COSParser(final RandomAccessRead source) {
        super(new RandomAccessSource(source));
        this.strmBuf = new byte[2048];
        this.keyStoreInputStream = null;
        this.password = "";
        this.keyAlias = null;
        this.isLenient = true;
        this.initialParseDone = false;
        this.trailerWasRebuild = false;
        this.bfSearchCOSObjectKeyOffsets = null;
        this.lastEOFMarker = null;
        this.bfSearchXRefTablesOffsets = null;
        this.bfSearchXRefStreamsOffsets = null;
        this.encryption = null;
        this.securityHandler = null;
        this.readTrailBytes = 2048;
        this.xrefTrailerResolver = new XrefTrailerResolver();
        this.streamCopyBuf = new byte[8192];
        this.source = source;
    }
    
    public COSParser(final RandomAccessRead source, final String password, final InputStream keyStore, final String keyAlias) {
        super(new RandomAccessSource(source));
        this.strmBuf = new byte[2048];
        this.keyStoreInputStream = null;
        this.password = "";
        this.keyAlias = null;
        this.isLenient = true;
        this.initialParseDone = false;
        this.trailerWasRebuild = false;
        this.bfSearchCOSObjectKeyOffsets = null;
        this.lastEOFMarker = null;
        this.bfSearchXRefTablesOffsets = null;
        this.bfSearchXRefStreamsOffsets = null;
        this.encryption = null;
        this.securityHandler = null;
        this.readTrailBytes = 2048;
        this.xrefTrailerResolver = new XrefTrailerResolver();
        this.streamCopyBuf = new byte[8192];
        this.source = source;
        this.password = password;
        this.keyAlias = keyAlias;
        this.keyStoreInputStream = keyStore;
    }
    
    public void setEOFLookupRange(final int byteCount) {
        if (byteCount > 15) {
            this.readTrailBytes = byteCount;
        }
    }
    
    protected COSDictionary retrieveTrailer() throws IOException {
        COSDictionary trailer = null;
        boolean rebuildTrailer = false;
        try {
            final long startXRefOffset = this.getStartxrefOffset();
            if (startXRefOffset > -1L) {
                trailer = this.parseXref(startXRefOffset);
            }
            else {
                rebuildTrailer = this.isLenient();
            }
        }
        catch (final IOException exception) {
            if (!this.isLenient()) {
                throw exception;
            }
            rebuildTrailer = true;
        }
        if (trailer != null && trailer.getItem(COSName.ROOT) == null) {
            rebuildTrailer = this.isLenient();
        }
        if (rebuildTrailer) {
            trailer = this.rebuildTrailer();
        }
        else {
            this.prepareDecryption();
            if (this.bfSearchCOSObjectKeyOffsets != null && !this.bfSearchCOSObjectKeyOffsets.isEmpty()) {
                this.bfSearchForObjStreams();
            }
        }
        return trailer;
    }
    
    protected COSDictionary parseXref(final long startXRefOffset) throws IOException {
        this.source.seek(startXRefOffset);
        long startXrefOffset = Math.max(0L, this.parseStartXref());
        long fixedOffset = this.checkXRefOffset(startXrefOffset);
        if (fixedOffset > -1L) {
            startXrefOffset = fixedOffset;
        }
        this.document.setStartXref(startXrefOffset);
        long prev = startXrefOffset;
        final Set<Long> prevSet = new HashSet<Long>();
        while (prev > 0L) {
            this.source.seek(prev);
            this.skipSpaces();
            if (this.source.peek() == 120) {
                if (!this.parseXrefTable(prev) || !this.parseTrailer()) {
                    throw new IOException("Expected trailer object at offset " + this.source.getPosition());
                }
                final COSDictionary trailer = this.xrefTrailerResolver.getCurrentTrailer();
                if (trailer.containsKey(COSName.XREF_STM)) {
                    int streamOffset = trailer.getInt(COSName.XREF_STM);
                    fixedOffset = this.checkXRefOffset(streamOffset);
                    if (fixedOffset > -1L && fixedOffset != streamOffset) {
                        COSParser.LOG.warn("/XRefStm offset " + streamOffset + " is incorrect, corrected to " + fixedOffset);
                        streamOffset = (int)fixedOffset;
                        trailer.setInt(COSName.XREF_STM, streamOffset);
                    }
                    if (streamOffset > 0) {
                        this.source.seek(streamOffset);
                        this.skipSpaces();
                        try {
                            this.parseXrefObjStream(prev, false);
                        }
                        catch (final IOException ex) {
                            if (!this.isLenient) {
                                throw ex;
                            }
                            COSParser.LOG.error("Failed to parse /XRefStm at offset " + streamOffset, ex);
                        }
                    }
                    else {
                        if (!this.isLenient) {
                            throw new IOException("Skipped XRef stream due to a corrupt offset:" + streamOffset);
                        }
                        COSParser.LOG.error("Skipped XRef stream due to a corrupt offset:" + streamOffset);
                    }
                }
                prev = trailer.getLong(COSName.PREV);
                if (prev > 0L) {
                    fixedOffset = this.checkXRefOffset(prev);
                    if (fixedOffset > -1L && fixedOffset != prev) {
                        prev = fixedOffset;
                        trailer.setLong(COSName.PREV, prev);
                    }
                }
            }
            else {
                prev = this.parseXrefObjStream(prev, true);
                if (prev > 0L) {
                    fixedOffset = this.checkXRefOffset(prev);
                    if (fixedOffset > -1L && fixedOffset != prev) {
                        prev = fixedOffset;
                        final COSDictionary trailer = this.xrefTrailerResolver.getCurrentTrailer();
                        trailer.setLong(COSName.PREV, prev);
                    }
                }
            }
            if (prevSet.contains(prev)) {
                throw new IOException("/Prev loop at offset " + prev);
            }
            prevSet.add(prev);
        }
        this.xrefTrailerResolver.setStartxref(startXrefOffset);
        final COSDictionary trailer = this.xrefTrailerResolver.getTrailer();
        this.document.setTrailer(trailer);
        this.document.setIsXRefStream(XrefTrailerResolver.XRefType.STREAM == this.xrefTrailerResolver.getXrefType());
        this.checkXrefOffsets();
        this.document.addXRefTable(this.xrefTrailerResolver.getXrefTable());
        return trailer;
    }
    
    private long parseXrefObjStream(final long objByteOffset, final boolean isStandalone) throws IOException {
        final long objectNumber = this.readObjectNumber();
        final long currentHighestXRefObjectNumber = this.document.getHighestXRefObjectNumber();
        this.document.setHighestXRefObjectNumber(Math.max(currentHighestXRefObjectNumber, objectNumber));
        this.readGenerationNumber();
        this.readExpectedString(COSParser.OBJ_MARKER, true);
        final COSDictionary dict = this.parseCOSDictionary();
        final COSStream xrefStream = this.parseCOSStream(dict);
        this.parseXrefStream(xrefStream, objByteOffset, isStandalone);
        xrefStream.close();
        return dict.getLong(COSName.PREV);
    }
    
    protected final long getStartxrefOffset() throws IOException {
        byte[] buf;
        long skipBytes;
        try {
            final int trailByteCount = (this.fileLen < this.readTrailBytes) ? ((int)this.fileLen) : this.readTrailBytes;
            buf = new byte[trailByteCount];
            skipBytes = this.fileLen - trailByteCount;
            this.source.seek(skipBytes);
            int readBytes;
            for (int off = 0; off < trailByteCount; off += readBytes) {
                readBytes = this.source.read(buf, off, trailByteCount - off);
                if (readBytes < 1) {
                    throw new IOException("No more bytes to read for trailing buffer, but expected: " + (trailByteCount - off));
                }
            }
        }
        finally {
            this.source.seek(0L);
        }
        int bufOff = this.lastIndexOf(COSParser.EOF_MARKER, buf, buf.length);
        if (bufOff < 0) {
            if (!this.isLenient) {
                throw new IOException("Missing end of file marker '" + new String(COSParser.EOF_MARKER) + "'");
            }
            bufOff = buf.length;
            COSParser.LOG.debug("Missing end of file marker '" + new String(COSParser.EOF_MARKER) + "'");
        }
        bufOff = this.lastIndexOf(COSParser.STARTXREF, buf, bufOff);
        if (bufOff < 0) {
            throw new IOException("Missing 'startxref' marker.");
        }
        return skipBytes + bufOff;
    }
    
    protected int lastIndexOf(final char[] pattern, final byte[] buf, final int endOff) {
        final int lastPatternChOff = pattern.length - 1;
        int bufOff = endOff;
        int patOff = lastPatternChOff;
        char lookupCh = pattern[patOff];
        while (--bufOff >= 0) {
            if (buf[bufOff] == lookupCh) {
                if (--patOff < 0) {
                    return bufOff;
                }
                lookupCh = pattern[patOff];
            }
            else {
                if (patOff >= lastPatternChOff) {
                    continue;
                }
                patOff = lastPatternChOff;
                lookupCh = pattern[patOff];
            }
        }
        return -1;
    }
    
    public boolean isLenient() {
        return this.isLenient;
    }
    
    public void setLenient(final boolean lenient) {
        if (this.initialParseDone) {
            throw new IllegalArgumentException("Cannot change leniency after parsing");
        }
        this.isLenient = lenient;
    }
    
    private long getObjectId(final COSObject obj) {
        return obj.getObjectNumber() << 32 | (long)obj.getGenerationNumber();
    }
    
    private void addNewToList(final Queue<COSBase> toBeParsedList, final Collection<COSBase> newObjects, final Set<Long> addedObjects) {
        for (final COSBase newObject : newObjects) {
            this.addNewToList(toBeParsedList, newObject, addedObjects);
        }
    }
    
    private void addNewToList(final Queue<COSBase> toBeParsedList, final COSBase newObject, final Set<Long> addedObjects) {
        if (newObject instanceof COSObject) {
            final long objId = this.getObjectId((COSObject)newObject);
            if (!addedObjects.add(objId)) {
                return;
            }
            toBeParsedList.add(newObject);
        }
        else if (newObject instanceof COSDictionary || newObject instanceof COSArray) {
            toBeParsedList.add(newObject);
        }
    }
    
    protected void parseDictObjects(final COSDictionary dict, final COSName... excludeObjects) throws IOException {
        final Queue<COSBase> toBeParsedList = new LinkedList<COSBase>();
        final TreeMap<Long, List<COSObject>> objToBeParsed = new TreeMap<Long, List<COSObject>>();
        final Set<Long> parsedObjects = new HashSet<Long>();
        final Set<Long> addedObjects = new HashSet<Long>();
        this.addExcludedToList(excludeObjects, dict, parsedObjects);
        this.addNewToList(toBeParsedList, dict.getValues(), addedObjects);
        while (!toBeParsedList.isEmpty() || !objToBeParsed.isEmpty()) {
            COSBase baseObj;
            while ((baseObj = toBeParsedList.poll()) != null) {
                if (baseObj instanceof COSDictionary) {
                    this.addNewToList(toBeParsedList, ((COSDictionary)baseObj).getValues(), addedObjects);
                }
                else if (baseObj instanceof COSArray) {
                    for (final COSBase cosBase : (COSArray)baseObj) {
                        this.addNewToList(toBeParsedList, cosBase, addedObjects);
                    }
                }
                else {
                    if (!(baseObj instanceof COSObject)) {
                        continue;
                    }
                    final COSObject obj = (COSObject)baseObj;
                    final long objId = this.getObjectId(obj);
                    final COSObjectKey objKey = new COSObjectKey(obj.getObjectNumber(), obj.getGenerationNumber());
                    if (parsedObjects.contains(objId)) {
                        continue;
                    }
                    Long fileOffset = this.document.getXrefTable().get(objKey);
                    if (fileOffset == null && this.isLenient && this.bfSearchCOSObjectKeyOffsets != null) {
                        fileOffset = this.bfSearchCOSObjectKeyOffsets.get(objKey);
                        if (fileOffset != null) {
                            COSParser.LOG.debug("Set missing " + fileOffset + " for object " + objKey);
                            this.document.getXrefTable().put(objKey, fileOffset);
                        }
                    }
                    if (fileOffset != null && fileOffset != 0L) {
                        if (fileOffset > 0L) {
                            objToBeParsed.put(fileOffset, Collections.singletonList(obj));
                        }
                        else {
                            final COSObjectKey key = new COSObjectKey((int)(Object)(-fileOffset), 0);
                            fileOffset = this.document.getXrefTable().get(key);
                            if (fileOffset == null || fileOffset <= 0L) {
                                if (this.isLenient && this.bfSearchCOSObjectKeyOffsets != null) {
                                    fileOffset = this.bfSearchCOSObjectKeyOffsets.get(key);
                                    if (fileOffset == null) {
                                        COSParser.LOG.warn("Invalid object stream xref object reference for key '" + objKey + "': " + fileOffset);
                                        continue;
                                    }
                                    COSParser.LOG.debug("Set missing " + fileOffset + " for object " + key);
                                    this.document.getXrefTable().put(key, fileOffset);
                                }
                                else {
                                    final String msg = "Invalid object stream xref object reference for key '" + objKey + "': " + fileOffset;
                                    if (this.isLenient && fileOffset == null) {
                                        COSParser.LOG.warn(msg);
                                        continue;
                                    }
                                    throw new IOException(msg);
                                }
                            }
                            List<COSObject> stmObjects = objToBeParsed.get(fileOffset);
                            if (stmObjects == null) {
                                stmObjects = new ArrayList<COSObject>();
                                objToBeParsed.put(fileOffset, stmObjects);
                            }
                            else if (!(stmObjects instanceof ArrayList)) {
                                throw new IOException(obj + " cannot be assigned to offset " + fileOffset + ", this belongs to " + stmObjects.get(0));
                            }
                            stmObjects.add(obj);
                        }
                    }
                    else {
                        final COSObject pdfObject = this.document.getObjectFromPool(objKey);
                        pdfObject.setObject(COSNull.NULL);
                    }
                }
            }
            if (objToBeParsed.isEmpty()) {
                break;
            }
            for (final COSObject obj2 : objToBeParsed.remove(objToBeParsed.firstKey())) {
                final COSBase parsedObj = this.parseObjectDynamically(obj2, false);
                if (parsedObj != null) {
                    obj2.setObject(parsedObj);
                    this.addNewToList(toBeParsedList, parsedObj, addedObjects);
                    parsedObjects.add(this.getObjectId(obj2));
                }
            }
        }
    }
    
    private void addExcludedToList(final COSName[] excludeObjects, final COSDictionary dict, final Set<Long> parsedObjects) {
        if (excludeObjects != null) {
            for (final COSName objName : excludeObjects) {
                final COSBase baseObj = dict.getItem(objName);
                if (baseObj instanceof COSObject) {
                    parsedObjects.add(this.getObjectId((COSObject)baseObj));
                }
            }
        }
    }
    
    protected final COSBase parseObjectDynamically(final COSObject obj, final boolean requireExistingNotCompressedObj) throws IOException {
        return this.parseObjectDynamically(obj.getObjectNumber(), obj.getGenerationNumber(), requireExistingNotCompressedObj);
    }
    
    protected COSBase parseObjectDynamically(final long objNr, final int objGenNr, final boolean requireExistingNotCompressedObj) throws IOException {
        final COSObjectKey objKey = new COSObjectKey(objNr, objGenNr);
        final COSObject pdfObject = this.document.getObjectFromPool(objKey);
        if (pdfObject.getObject() == null) {
            Long offsetOrObjstmObNr = this.document.getXrefTable().get(objKey);
            if (offsetOrObjstmObNr == null && this.isLenient && this.bfSearchCOSObjectKeyOffsets != null) {
                offsetOrObjstmObNr = this.bfSearchCOSObjectKeyOffsets.get(objKey);
                if (offsetOrObjstmObNr != null) {
                    COSParser.LOG.debug("Set missing offset " + offsetOrObjstmObNr + " for object " + objKey);
                    this.document.getXrefTable().put(objKey, offsetOrObjstmObNr);
                }
            }
            if (requireExistingNotCompressedObj && (offsetOrObjstmObNr == null || offsetOrObjstmObNr <= 0L)) {
                throw new IOException("Object must be defined and must not be compressed object: " + objKey.getNumber() + ":" + objKey.getGeneration());
            }
            if (offsetOrObjstmObNr == null && this.isLenient && this.bfSearchCOSObjectKeyOffsets == null) {
                this.bfSearchForObjects();
                if (this.bfSearchCOSObjectKeyOffsets != null && !this.bfSearchCOSObjectKeyOffsets.isEmpty()) {
                    COSParser.LOG.debug("Add all new read objects from brute force search to the xref table");
                    final Map<COSObjectKey, Long> xrefOffset = this.document.getXrefTable();
                    final Set<Map.Entry<COSObjectKey, Long>> entries = this.bfSearchCOSObjectKeyOffsets.entrySet();
                    for (final Map.Entry<COSObjectKey, Long> entry : entries) {
                        final COSObjectKey key = entry.getKey();
                        if (!xrefOffset.containsKey(key)) {
                            xrefOffset.put(key, entry.getValue());
                        }
                    }
                    offsetOrObjstmObNr = xrefOffset.get(objKey);
                }
            }
            if (offsetOrObjstmObNr == null) {
                pdfObject.setObject(COSNull.NULL);
            }
            else if (offsetOrObjstmObNr > 0L) {
                this.parseFileObject(offsetOrObjstmObNr, objKey, pdfObject);
            }
            else {
                this.parseObjectStream((int)(Object)(-offsetOrObjstmObNr));
            }
        }
        return pdfObject.getObject();
    }
    
    private void parseFileObject(final Long offsetOrObjstmObNr, final COSObjectKey objKey, final COSObject pdfObject) throws IOException {
        this.source.seek(offsetOrObjstmObNr);
        final long readObjNr = this.readObjectNumber();
        final int readObjGen = this.readGenerationNumber();
        this.readExpectedString(COSParser.OBJ_MARKER, true);
        if (readObjNr != objKey.getNumber() || readObjGen != objKey.getGeneration()) {
            throw new IOException("XREF for " + objKey.getNumber() + ":" + objKey.getGeneration() + " points to wrong object: " + readObjNr + ":" + readObjGen + " at offset " + offsetOrObjstmObNr);
        }
        this.skipSpaces();
        COSBase pb = this.parseDirObject();
        String endObjectKey = this.readString();
        if (endObjectKey.equals("stream")) {
            this.source.rewind(endObjectKey.getBytes(Charsets.ISO_8859_1).length);
            if (!(pb instanceof COSDictionary)) {
                throw new IOException("Stream not preceded by dictionary (offset: " + offsetOrObjstmObNr + ").");
            }
            final COSStream stream = this.parseCOSStream((COSDictionary)pb);
            if (this.securityHandler != null) {
                this.securityHandler.decryptStream(stream, objKey.getNumber(), objKey.getGeneration());
            }
            pb = stream;
            this.skipSpaces();
            endObjectKey = this.readLine();
            if (!endObjectKey.startsWith("endobj") && endObjectKey.startsWith("endstream")) {
                endObjectKey = endObjectKey.substring(9).trim();
                if (endObjectKey.length() == 0) {
                    endObjectKey = this.readLine();
                }
            }
        }
        else if (this.securityHandler != null) {
            this.securityHandler.decrypt(pb, objKey.getNumber(), objKey.getGeneration());
        }
        pdfObject.setObject(pb);
        if (!endObjectKey.startsWith("endobj")) {
            if (!this.isLenient) {
                throw new IOException("Object (" + readObjNr + ":" + readObjGen + ") at offset " + offsetOrObjstmObNr + " does not end with 'endobj' but with '" + endObjectKey + "'");
            }
            COSParser.LOG.warn("Object (" + readObjNr + ":" + readObjGen + ") at offset " + offsetOrObjstmObNr + " does not end with 'endobj' but with '" + endObjectKey + "'");
        }
    }
    
    private void parseObjectStream(final int objstmObjNr) throws IOException {
        final COSBase objstmBaseObj = this.parseObjectDynamically(objstmObjNr, 0, true);
        if (objstmBaseObj instanceof COSStream) {
            PDFObjectStreamParser parser;
            try {
                parser = new PDFObjectStreamParser((COSStream)objstmBaseObj, this.document);
            }
            catch (final IOException ex) {
                if (this.isLenient) {
                    COSParser.LOG.error("object stream " + objstmObjNr + " could not be parsed due to an exception", ex);
                    return;
                }
                throw ex;
            }
            try {
                parser.parse();
            }
            catch (final IOException exception) {
                if (this.isLenient) {
                    COSParser.LOG.debug("Stop reading object stream " + objstmObjNr + " due to an exception", exception);
                    return;
                }
                throw exception;
            }
            for (final COSObject next : parser.getObjects()) {
                final COSObjectKey stmObjKey = new COSObjectKey(next);
                final Long offset = this.xrefTrailerResolver.getXrefTable().get(stmObjKey);
                if (offset != null && offset == -objstmObjNr) {
                    final COSObject stmObj = this.document.getObjectFromPool(stmObjKey);
                    stmObj.setObject(next.getObject());
                }
            }
        }
    }
    
    private COSNumber getLength(final COSBase lengthBaseObj, final COSName streamType) throws IOException {
        if (lengthBaseObj == null) {
            return null;
        }
        COSNumber retVal;
        if (lengthBaseObj instanceof COSNumber) {
            retVal = (COSNumber)lengthBaseObj;
        }
        else {
            if (!(lengthBaseObj instanceof COSObject)) {
                throw new IOException("Wrong type of length object: " + lengthBaseObj.getClass().getSimpleName());
            }
            final COSObject lengthObj = (COSObject)lengthBaseObj;
            COSBase length = lengthObj.getObject();
            if (length == null) {
                final long curFileOffset = this.source.getPosition();
                final boolean isObjectStream = COSName.OBJ_STM.equals(streamType);
                this.parseObjectDynamically(lengthObj, isObjectStream);
                this.source.seek(curFileOffset);
                length = lengthObj.getObject();
            }
            if (length == null) {
                throw new IOException("Length object content was not read.");
            }
            if (COSNull.NULL == length) {
                COSParser.LOG.warn("Length object (" + lengthObj.getObjectNumber() + " " + lengthObj.getGenerationNumber() + ") not found");
                return null;
            }
            if (!(length instanceof COSNumber)) {
                throw new IOException("Wrong type of referenced length object " + lengthObj + ": " + length.getClass().getSimpleName());
            }
            retVal = (COSNumber)length;
        }
        return retVal;
    }
    
    protected COSStream parseCOSStream(final COSDictionary dic) throws IOException {
        final COSStream stream = this.document.createCOSStream(dic);
        this.readString();
        this.skipWhiteSpaces();
        final COSNumber streamLengthObj = this.getLength(dic.getItem(COSName.LENGTH), dic.getCOSName(COSName.TYPE));
        if (streamLengthObj == null) {
            if (!this.isLenient) {
                throw new IOException("Missing length for stream.");
            }
            COSParser.LOG.warn("The stream doesn't provide any stream length, using fallback readUntilEnd, at offset " + this.source.getPosition());
        }
        if (streamLengthObj != null && this.validateStreamLength(streamLengthObj.longValue())) {
            final OutputStream out = stream.createRawOutputStream();
            try {
                this.readValidStream(out, streamLengthObj);
            }
            finally {
                out.close();
                stream.setItem(COSName.LENGTH, streamLengthObj);
            }
        }
        else {
            final OutputStream out = stream.createRawOutputStream();
            try {
                this.readUntilEndStream(new EndstreamOutputStream(out));
            }
            finally {
                out.close();
                if (streamLengthObj != null) {
                    stream.setItem(COSName.LENGTH, streamLengthObj);
                }
            }
        }
        final String endStream = this.readString();
        if (endStream.equals("endobj") && this.isLenient) {
            COSParser.LOG.warn("stream ends with 'endobj' instead of 'endstream' at offset " + this.source.getPosition());
            this.source.rewind(COSParser.ENDOBJ.length);
        }
        else if (endStream.length() > 9 && this.isLenient && endStream.substring(0, 9).equals("endstream")) {
            COSParser.LOG.warn("stream ends with '" + endStream + "' instead of 'endstream' at offset " + this.source.getPosition());
            this.source.rewind(endStream.substring(9).getBytes(Charsets.ISO_8859_1).length);
        }
        else if (!endStream.equals("endstream")) {
            throw new IOException("Error reading stream, expected='endstream' actual='" + endStream + "' at offset " + this.source.getPosition());
        }
        return stream;
    }
    
    private void readUntilEndStream(final OutputStream out) throws IOException {
        int charMatchCount = 0;
        byte[] keyw = COSParser.ENDSTREAM;
        final int quickTestOffset = 5;
        int bufSize;
        while ((bufSize = this.source.read(this.strmBuf, charMatchCount, 2048 - charMatchCount)) > 0) {
            bufSize += charMatchCount;
            int bIdx = charMatchCount;
            final int maxQuicktestIdx = bufSize - 5;
            while (bIdx < bufSize) {
                final int quickTestIdx = bIdx + 5;
                Label_0194: {
                    if (charMatchCount == 0 && quickTestIdx < maxQuicktestIdx) {
                        final byte ch = this.strmBuf[quickTestIdx];
                        if (ch > 116 || ch < 97) {
                            bIdx = quickTestIdx;
                            break Label_0194;
                        }
                    }
                    final byte ch = this.strmBuf[bIdx];
                    if (ch == keyw[charMatchCount]) {
                        if (++charMatchCount == keyw.length) {
                            ++bIdx;
                            break;
                        }
                    }
                    else if (charMatchCount == 3 && ch == COSParser.ENDOBJ[charMatchCount]) {
                        keyw = COSParser.ENDOBJ;
                        ++charMatchCount;
                    }
                    else {
                        charMatchCount = ((ch == 101) ? 1 : ((ch == 110 && charMatchCount == 7) ? 2 : 0));
                        keyw = COSParser.ENDSTREAM;
                    }
                }
                ++bIdx;
            }
            final int contentBytes = Math.max(0, bIdx - charMatchCount);
            if (contentBytes > 0) {
                out.write(this.strmBuf, 0, contentBytes);
            }
            if (charMatchCount == keyw.length) {
                this.source.rewind(bufSize - contentBytes);
                break;
            }
            System.arraycopy(keyw, 0, this.strmBuf, 0, charMatchCount);
        }
        out.flush();
    }
    
    private void readValidStream(final OutputStream out, final COSNumber streamLengthObj) throws IOException {
        int readBytes;
        for (long remainBytes = streamLengthObj.longValue(); remainBytes > 0L; remainBytes -= readBytes) {
            final int chunk = (remainBytes > 8192L) ? 8192 : ((int)remainBytes);
            readBytes = this.source.read(this.streamCopyBuf, 0, chunk);
            if (readBytes <= 0) {
                throw new IOException("read error at offset " + this.source.getPosition() + ": expected " + chunk + " bytes, but read() returns " + readBytes);
            }
            out.write(this.streamCopyBuf, 0, readBytes);
        }
    }
    
    private boolean validateStreamLength(final long streamLength) throws IOException {
        boolean streamLengthIsValid = true;
        final long originOffset = this.source.getPosition();
        final long expectedEndOfStream = originOffset + streamLength;
        if (expectedEndOfStream > this.fileLen) {
            streamLengthIsValid = false;
            COSParser.LOG.warn("The end of the stream is out of range, using workaround to read the stream, stream start position: " + originOffset + ", length: " + streamLength + ", expected end position: " + expectedEndOfStream);
        }
        else {
            this.source.seek(expectedEndOfStream);
            this.skipSpaces();
            if (!this.isString(COSParser.ENDSTREAM)) {
                streamLengthIsValid = false;
                COSParser.LOG.warn("The end of the stream doesn't point to the correct offset, using workaround to read the stream, stream start position: " + originOffset + ", length: " + streamLength + ", expected end position: " + expectedEndOfStream);
            }
            this.source.seek(originOffset);
        }
        return streamLengthIsValid;
    }
    
    private long checkXRefOffset(final long startXRefOffset) throws IOException {
        if (!this.isLenient) {
            return startXRefOffset;
        }
        this.source.seek(startXRefOffset);
        this.skipSpaces();
        if (this.source.peek() == 120 && this.isString(COSParser.XREF_TABLE)) {
            return startXRefOffset;
        }
        if (startXRefOffset <= 0L) {
            return -1L;
        }
        if (this.checkXRefStreamOffset(startXRefOffset)) {
            return startXRefOffset;
        }
        return this.calculateXRefFixedOffset(startXRefOffset, false);
    }
    
    private boolean checkXRefStreamOffset(final long startXRefOffset) throws IOException {
        if (!this.isLenient || startXRefOffset == 0L) {
            return true;
        }
        this.source.seek(startXRefOffset - 1L);
        final int nextValue = this.source.read();
        if (this.isWhitespace(nextValue)) {
            this.skipSpaces();
            if (this.isDigit()) {
                try {
                    this.readObjectNumber();
                    this.readGenerationNumber();
                    this.readExpectedString(COSParser.OBJ_MARKER, true);
                    final COSDictionary dict = this.parseCOSDictionary();
                    this.source.seek(startXRefOffset);
                    if ("XRef".equals(dict.getNameAsString(COSName.TYPE))) {
                        return true;
                    }
                }
                catch (final IOException exception) {
                    this.source.seek(startXRefOffset);
                }
            }
        }
        return false;
    }
    
    private long calculateXRefFixedOffset(final long objectOffset, final boolean streamsOnly) throws IOException {
        if (objectOffset < 0L) {
            COSParser.LOG.error("Invalid object offset " + objectOffset + " when searching for a xref table/stream");
            return 0L;
        }
        final long newOffset = this.bfSearchForXRef(objectOffset, streamsOnly);
        if (newOffset > -1L) {
            COSParser.LOG.debug("Fixed reference for xref table/stream " + objectOffset + " -> " + newOffset);
            return newOffset;
        }
        COSParser.LOG.error("Can't find the object xref table/stream at offset " + objectOffset);
        return 0L;
    }
    
    private boolean validateXrefOffsets(final Map<COSObjectKey, Long> xrefOffset) throws IOException {
        if (xrefOffset == null) {
            return true;
        }
        for (final Map.Entry<COSObjectKey, Long> objectEntry : xrefOffset.entrySet()) {
            final COSObjectKey objectKey = objectEntry.getKey();
            final Long objectOffset = objectEntry.getValue();
            if (objectOffset != null && objectOffset >= 0L && !this.checkObjectKey(objectKey, objectOffset)) {
                COSParser.LOG.debug("Stop checking xref offsets as at least one (" + objectKey + ") couldn't be dereferenced");
                return false;
            }
        }
        return true;
    }
    
    private void checkXrefOffsets() throws IOException {
        if (!this.isLenient) {
            return;
        }
        final Map<COSObjectKey, Long> xrefOffset = this.xrefTrailerResolver.getXrefTable();
        if (!this.validateXrefOffsets(xrefOffset)) {
            this.bfSearchForObjects();
            if (this.bfSearchCOSObjectKeyOffsets != null && !this.bfSearchCOSObjectKeyOffsets.isEmpty()) {
                COSParser.LOG.debug("Replaced read xref table with the results of a brute force search");
                xrefOffset.clear();
                xrefOffset.putAll(this.bfSearchCOSObjectKeyOffsets);
            }
        }
    }
    
    private boolean checkObjectKey(final COSObjectKey objectKey, final long offset) throws IOException {
        if (offset < 6L) {
            return false;
        }
        boolean objectKeyFound = false;
        try {
            this.source.seek(offset);
            if (objectKey.getNumber() == this.readObjectNumber()) {
                final int genNumber = this.readGenerationNumber();
                if (genNumber == objectKey.getGeneration()) {
                    this.readExpectedString(COSParser.OBJ_MARKER, true);
                    objectKeyFound = true;
                }
                else if (this.isLenient && genNumber > objectKey.getGeneration()) {
                    this.readExpectedString(COSParser.OBJ_MARKER, true);
                    objectKeyFound = true;
                    objectKey.fixGeneration(genNumber);
                }
            }
        }
        catch (final IOException ex) {}
        return objectKeyFound;
    }
    
    private void bfSearchForObjects() throws IOException {
        if (this.bfSearchCOSObjectKeyOffsets == null) {
            this.bfSearchForLastEOFMarker();
            this.bfSearchCOSObjectKeyOffsets = new HashMap<COSObjectKey, Long>();
            final long originOffset = this.source.getPosition();
            long currentOffset = 6L;
            long lastObjectId = Long.MIN_VALUE;
            int lastGenID = Integer.MIN_VALUE;
            long lastObjOffset = Long.MIN_VALUE;
            final char[] endobjString = "ndo".toCharArray();
            final char[] endobjRemainingString = "bj".toCharArray();
            boolean endOfObjFound = false;
            do {
                this.source.seek(currentOffset);
                final int nextChar = this.source.read();
                ++currentOffset;
                if (this.isWhitespace(nextChar) && this.isString(COSParser.OBJ_MARKER)) {
                    long tempOffset = currentOffset - 2L;
                    this.source.seek(tempOffset);
                    int genID = this.source.peek();
                    if (!BaseParser.isDigit(genID)) {
                        continue;
                    }
                    genID -= 48;
                    --tempOffset;
                    this.source.seek(tempOffset);
                    if (!this.isWhitespace()) {
                        continue;
                    }
                    while (tempOffset > 6L && this.isWhitespace()) {
                        this.source.seek(--tempOffset);
                    }
                    boolean objectIDFound = false;
                    while (tempOffset > 6L && this.isDigit()) {
                        this.source.seek(--tempOffset);
                        objectIDFound = true;
                    }
                    if (!objectIDFound) {
                        continue;
                    }
                    this.source.read();
                    final long objectId = this.readObjectNumber();
                    if (lastObjOffset > 0L) {
                        this.bfSearchCOSObjectKeyOffsets.put(new COSObjectKey(lastObjectId, lastGenID), lastObjOffset);
                    }
                    lastObjectId = objectId;
                    lastGenID = genID;
                    lastObjOffset = tempOffset + 1L;
                    currentOffset += COSParser.OBJ_MARKER.length - 1;
                    endOfObjFound = false;
                }
                else {
                    if (nextChar != 101 || !this.isString(endobjString)) {
                        continue;
                    }
                    currentOffset += endobjString.length;
                    this.source.seek(currentOffset);
                    if (this.source.isEOF()) {
                        endOfObjFound = true;
                    }
                    else {
                        if (!this.isString(endobjRemainingString)) {
                            continue;
                        }
                        currentOffset += endobjRemainingString.length;
                        endOfObjFound = true;
                    }
                }
            } while (currentOffset < this.lastEOFMarker && !this.source.isEOF());
            if ((this.lastEOFMarker < Long.MAX_VALUE || endOfObjFound) && lastObjOffset > 0L) {
                this.bfSearchCOSObjectKeyOffsets.put(new COSObjectKey(lastObjectId, lastGenID), lastObjOffset);
            }
            this.source.seek(originOffset);
        }
    }
    
    private long bfSearchForXRef(final long xrefOffset, final boolean streamsOnly) throws IOException {
        long newOffset = -1L;
        long newOffsetTable = -1L;
        long newOffsetStream = -1L;
        if (!streamsOnly) {
            this.bfSearchForXRefTables();
        }
        this.bfSearchForXRefStreams();
        if (!streamsOnly && this.bfSearchXRefTablesOffsets != null) {
            newOffsetTable = this.searchNearestValue(this.bfSearchXRefTablesOffsets, xrefOffset);
        }
        if (this.bfSearchXRefStreamsOffsets != null) {
            newOffsetStream = this.searchNearestValue(this.bfSearchXRefStreamsOffsets, xrefOffset);
        }
        if (newOffsetTable > -1L && newOffsetStream > -1L) {
            final long differenceTable = xrefOffset - newOffsetTable;
            final long differenceStream = xrefOffset - newOffsetStream;
            if (Math.abs(differenceTable) > Math.abs(differenceStream)) {
                newOffset = newOffsetStream;
                this.bfSearchXRefStreamsOffsets.remove(newOffsetStream);
            }
            else {
                newOffset = newOffsetTable;
                this.bfSearchXRefTablesOffsets.remove(newOffsetTable);
            }
        }
        else if (newOffsetTable > -1L) {
            newOffset = newOffsetTable;
            this.bfSearchXRefTablesOffsets.remove(newOffsetTable);
        }
        else if (newOffsetStream > -1L) {
            newOffset = newOffsetStream;
            this.bfSearchXRefStreamsOffsets.remove(newOffsetStream);
        }
        return newOffset;
    }
    
    private long searchNearestValue(final List<Long> values, final long offset) {
        long newValue = -1L;
        Long currentDifference = null;
        int currentOffsetIndex = -1;
        for (int numberOfOffsets = values.size(), i = 0; i < numberOfOffsets; ++i) {
            final long newDifference = offset - values.get(i);
            if (currentDifference == null || Math.abs(currentDifference) > Math.abs(newDifference)) {
                currentDifference = newDifference;
                currentOffsetIndex = i;
            }
        }
        if (currentOffsetIndex > -1) {
            newValue = values.get(currentOffsetIndex);
        }
        return newValue;
    }
    
    private boolean bfSearchForTrailer(final COSDictionary trailer) throws IOException {
        final Map<String, COSDictionary> trailerDicts = new HashMap<String, COSDictionary>();
        final long originOffset = this.source.getPosition();
        this.source.seek(6L);
        while (!this.source.isEOF()) {
            if (this.isString(COSParser.TRAILER_MARKER)) {
                this.source.seek(this.source.getPosition() + COSParser.TRAILER_MARKER.length);
                try {
                    boolean rootFound = false;
                    boolean infoFound = false;
                    this.skipSpaces();
                    final COSDictionary trailerDict = this.parseCOSDictionary();
                    final StringBuilder trailerKeys = new StringBuilder();
                    final COSObject rootObj = trailerDict.getCOSObject(COSName.ROOT);
                    if (rootObj != null) {
                        final long objNumber = rootObj.getObjectNumber();
                        final int genNumber = rootObj.getGenerationNumber();
                        trailerKeys.append(objNumber).append(" ");
                        trailerKeys.append(genNumber).append(" ");
                        rootFound = true;
                    }
                    final COSObject infoObj = trailerDict.getCOSObject(COSName.INFO);
                    if (infoObj != null) {
                        final long objNumber2 = infoObj.getObjectNumber();
                        final int genNumber2 = infoObj.getGenerationNumber();
                        trailerKeys.append(objNumber2).append(" ");
                        trailerKeys.append(genNumber2).append(" ");
                        infoFound = true;
                    }
                    if (rootFound && infoFound) {
                        trailerDicts.put(trailerKeys.toString(), trailerDict);
                    }
                }
                catch (final IOException exception) {
                    continue;
                }
            }
            this.source.read();
        }
        this.source.seek(originOffset);
        final int trailerdictsSize = trailerDicts.size();
        String firstEntry = null;
        if (trailerdictsSize > 0) {
            final String[] keys = new String[trailerdictsSize];
            trailerDicts.keySet().toArray(keys);
            firstEntry = keys[0];
            for (int i = 1; i < trailerdictsSize; ++i) {
                if (firstEntry.equals(keys[i])) {
                    trailerDicts.remove(keys[i]);
                }
            }
        }
        if (trailerDicts.size() == 1) {
            boolean rootFound2 = false;
            boolean infoFound2 = false;
            final COSDictionary trailerDict2 = trailerDicts.get(firstEntry);
            final COSBase rootObj2 = trailerDict2.getItem(COSName.ROOT);
            if (rootObj2 instanceof COSObject) {
                final COSDictionary rootDict = this.retrieveCOSDictionary((COSObject)rootObj2);
                if (rootDict != null && this.isCatalog(rootDict)) {
                    rootFound2 = true;
                }
            }
            final COSBase infoObj2 = trailerDict2.getItem(COSName.INFO);
            if (infoObj2 instanceof COSObject) {
                final COSDictionary infoDict = this.retrieveCOSDictionary((COSObject)infoObj2);
                if (infoDict != null && this.isInfo(infoDict)) {
                    infoFound2 = true;
                }
            }
            if (rootFound2 && infoFound2) {
                trailer.setItem(COSName.ROOT, rootObj2);
                trailer.setItem(COSName.INFO, infoObj2);
                if (trailerDict2.containsKey(COSName.ENCRYPT)) {
                    final COSBase encObj = trailerDict2.getItem(COSName.ENCRYPT);
                    if (encObj instanceof COSObject) {
                        final COSDictionary encDict = this.retrieveCOSDictionary((COSObject)encObj);
                        if (encDict != null) {
                            trailer.setItem(COSName.ENCRYPT, encObj);
                        }
                    }
                }
                if (trailerDict2.containsKey(COSName.ID)) {
                    final COSBase idObj = trailerDict2.getItem(COSName.ID);
                    if (idObj instanceof COSArray) {
                        trailer.setItem(COSName.ID, idObj);
                    }
                }
                return true;
            }
        }
        return false;
    }
    
    private void bfSearchForLastEOFMarker() throws IOException {
        if (this.lastEOFMarker == null) {
            final long originOffset = this.source.getPosition();
            this.source.seek(6L);
            while (!this.source.isEOF()) {
                if (this.isString(COSParser.EOF_MARKER)) {
                    final long tempMarker = this.source.getPosition();
                    this.source.seek(tempMarker + 5L);
                    try {
                        this.skipSpaces();
                        if (!this.isString(COSParser.XREF_TABLE)) {
                            this.readObjectNumber();
                            this.readGenerationNumber();
                        }
                    }
                    catch (final IOException exception) {
                        this.lastEOFMarker = tempMarker;
                    }
                }
                this.source.read();
            }
            this.source.seek(originOffset);
            if (this.lastEOFMarker == null) {
                this.lastEOFMarker = Long.MAX_VALUE;
            }
        }
    }
    
    private void bfSearchForObjStreams() throws IOException {
        final HashMap<Long, COSObjectKey> bfSearchObjStreamsOffsets = new HashMap<Long, COSObjectKey>();
        final long originOffset = this.source.getPosition();
        this.source.seek(6L);
        final char[] string = " obj".toCharArray();
        while (!this.source.isEOF()) {
            if (this.isString(COSParser.OBJ_STREAM)) {
                final long currentPosition = this.source.getPosition();
                long newOffset = -1L;
                boolean objFound = false;
                for (int i = 1; i < 40 && !objFound; ++i) {
                    long currentOffset = currentPosition - i * 10;
                    if (currentOffset > 0L) {
                        this.source.seek(currentOffset);
                        for (int j = 0; j < 10; ++j) {
                            if (this.isString(string)) {
                                long tempOffset = currentOffset - 1L;
                                this.source.seek(tempOffset);
                                final int genID = this.source.peek();
                                if (BaseParser.isDigit(genID)) {
                                    --tempOffset;
                                    this.source.seek(tempOffset);
                                    if (this.isSpace()) {
                                        int length = 0;
                                        this.source.seek(--tempOffset);
                                        while (tempOffset > 6L && this.isDigit()) {
                                            this.source.seek(--tempOffset);
                                            ++length;
                                        }
                                        if (length > 0) {
                                            this.source.read();
                                            newOffset = this.source.getPosition();
                                            final long objNumber = this.readObjectNumber();
                                            final int genNumber = this.readGenerationNumber();
                                            final COSObjectKey streamObjectKey = new COSObjectKey(objNumber, genNumber);
                                            bfSearchObjStreamsOffsets.put(newOffset, streamObjectKey);
                                        }
                                    }
                                }
                                COSParser.LOG.debug("Dictionary start for object stream -> " + newOffset);
                                objFound = true;
                                break;
                            }
                            ++currentOffset;
                            this.source.read();
                        }
                    }
                }
                this.source.seek(currentPosition + COSParser.OBJ_STREAM.length);
            }
            this.source.read();
        }
        for (final Long offset : bfSearchObjStreamsOffsets.keySet()) {
            final Long bfOffset = this.bfSearchCOSObjectKeyOffsets.get(bfSearchObjStreamsOffsets.get(offset));
            if (bfOffset == null) {
                COSParser.LOG.warn("Skipped incomplete object stream:" + bfSearchObjStreamsOffsets.get(offset) + " at " + offset);
            }
            else {
                if (!offset.equals(bfOffset)) {
                    continue;
                }
                this.source.seek(offset);
                final long stmObjNumber = this.readObjectNumber();
                final int stmGenNumber = this.readGenerationNumber();
                this.readExpectedString(COSParser.OBJ_MARKER, true);
                int nrOfObjects = 0;
                COSStream stream = null;
                final COSInputStream is = null;
                List<Long> objectNumbers = null;
                try {
                    final COSDictionary dict = this.parseCOSDictionary();
                    final int offsetFirstStream = dict.getInt(COSName.FIRST);
                    nrOfObjects = dict.getInt(COSName.N);
                    if (offsetFirstStream == -1 || nrOfObjects == -1) {
                        continue;
                    }
                    stream = this.parseCOSStream(dict);
                    if (this.securityHandler != null) {
                        this.securityHandler.decryptStream(stream, stmObjNumber, stmGenNumber);
                    }
                    final PDFObjectStreamParser strmParser = new PDFObjectStreamParser(stream, this.document);
                    objectNumbers = new ArrayList<Long>(nrOfObjects);
                    for (int k = 0; k < nrOfObjects; ++k) {
                        objectNumbers.add(strmParser.readObjectNumber());
                        strmParser.readLong();
                    }
                }
                catch (final IOException exception) {
                    COSParser.LOG.debug("Skipped corrupt stream: (" + stmObjNumber + " 0 at offset " + offset);
                    continue;
                }
                finally {
                    if (is != null) {
                        is.close();
                    }
                    if (stream != null) {
                        stream.close();
                    }
                }
                if (objectNumbers.size() < nrOfObjects) {
                    COSParser.LOG.debug("Skipped corrupt stream: (" + stmObjNumber + " 0 at offset " + offset);
                }
                else {
                    final Map<COSObjectKey, Long> xrefOffset = this.xrefTrailerResolver.getXrefTable();
                    for (final Long objNumber2 : objectNumbers) {
                        final COSObjectKey objKey = new COSObjectKey(objNumber2, 0);
                        Long existingOffset = this.bfSearchCOSObjectKeyOffsets.get(objKey);
                        if (existingOffset != null && existingOffset < 0L) {
                            final COSObjectKey objStmKey = new COSObjectKey(Math.abs(existingOffset), 0);
                            existingOffset = this.bfSearchCOSObjectKeyOffsets.get(objStmKey);
                        }
                        if (existingOffset == null || offset > existingOffset) {
                            this.bfSearchCOSObjectKeyOffsets.put(objKey, -stmObjNumber);
                            xrefOffset.put(objKey, -stmObjNumber);
                        }
                    }
                }
            }
        }
        this.source.seek(originOffset);
    }
    
    private void bfSearchForXRefTables() throws IOException {
        if (this.bfSearchXRefTablesOffsets == null) {
            this.bfSearchXRefTablesOffsets = new ArrayList<Long>();
            final long originOffset = this.source.getPosition();
            this.source.seek(6L);
            while (!this.source.isEOF()) {
                if (this.isString(COSParser.XREF_TABLE)) {
                    final long newOffset = this.source.getPosition();
                    this.source.seek(newOffset - 1L);
                    if (this.isWhitespace()) {
                        this.bfSearchXRefTablesOffsets.add(newOffset);
                    }
                    this.source.seek(newOffset + 4L);
                }
                this.source.read();
            }
            this.source.seek(originOffset);
        }
    }
    
    private void bfSearchForXRefStreams() throws IOException {
        if (this.bfSearchXRefStreamsOffsets == null) {
            this.bfSearchXRefStreamsOffsets = new ArrayList<Long>();
            final long originOffset = this.source.getPosition();
            this.source.seek(6L);
            final String objString = " obj";
            final char[] string = objString.toCharArray();
            while (!this.source.isEOF()) {
                if (this.isString(COSParser.XREF_STREAM)) {
                    long newOffset = -1L;
                    final long xrefOffset = this.source.getPosition();
                    boolean objFound = false;
                    for (int i = 1; i < 40 && !objFound; ++i) {
                        long currentOffset = xrefOffset - i * 10;
                        if (currentOffset > 0L) {
                            this.source.seek(currentOffset);
                            for (int j = 0; j < 10; ++j) {
                                if (this.isString(string)) {
                                    long tempOffset = currentOffset - 1L;
                                    this.source.seek(tempOffset);
                                    final int genID = this.source.peek();
                                    if (BaseParser.isDigit(genID)) {
                                        --tempOffset;
                                        this.source.seek(tempOffset);
                                        if (this.isSpace()) {
                                            int length = 0;
                                            this.source.seek(--tempOffset);
                                            while (tempOffset > 6L && this.isDigit()) {
                                                this.source.seek(--tempOffset);
                                                ++length;
                                            }
                                            if (length > 0) {
                                                this.source.read();
                                                newOffset = this.source.getPosition();
                                            }
                                        }
                                    }
                                    COSParser.LOG.debug("Fixed reference for xref stream " + xrefOffset + " -> " + newOffset);
                                    objFound = true;
                                    break;
                                }
                                ++currentOffset;
                                this.source.read();
                            }
                        }
                    }
                    if (newOffset > -1L) {
                        this.bfSearchXRefStreamsOffsets.add(newOffset);
                    }
                    this.source.seek(xrefOffset + 5L);
                }
                this.source.read();
            }
            this.source.seek(originOffset);
        }
    }
    
    protected final COSDictionary rebuildTrailer() throws IOException {
        COSDictionary trailer = null;
        this.bfSearchForObjects();
        if (this.bfSearchCOSObjectKeyOffsets != null) {
            this.xrefTrailerResolver.reset();
            this.xrefTrailerResolver.nextXrefObj(0L, XrefTrailerResolver.XRefType.TABLE);
            for (final Map.Entry<COSObjectKey, Long> entry : this.bfSearchCOSObjectKeyOffsets.entrySet()) {
                this.xrefTrailerResolver.setXRef(entry.getKey(), entry.getValue());
            }
            this.xrefTrailerResolver.setStartxref(0L);
            trailer = this.xrefTrailerResolver.getTrailer();
            this.getDocument().setTrailer(trailer);
            boolean searchForObjStreamsDone = false;
            if (!this.bfSearchForTrailer(trailer) && !this.searchForTrailerItems(trailer)) {
                this.bfSearchForObjStreams();
                searchForObjStreamsDone = true;
                this.searchForTrailerItems(trailer);
            }
            this.prepareDecryption();
            if (!searchForObjStreamsDone) {
                this.bfSearchForObjStreams();
            }
        }
        this.trailerWasRebuild = true;
        return trailer;
    }
    
    private boolean searchForTrailerItems(final COSDictionary trailer) throws IOException {
        boolean rootFound = false;
        for (final Map.Entry<COSObjectKey, Long> entry : this.bfSearchCOSObjectKeyOffsets.entrySet()) {
            final COSDictionary dictionary = this.retrieveCOSDictionary(entry.getKey(), entry.getValue());
            if (dictionary == null) {
                continue;
            }
            if (this.isCatalog(dictionary)) {
                trailer.setItem(COSName.ROOT, this.document.getObjectFromPool(entry.getKey()));
                rootFound = true;
            }
            else {
                if (!this.isInfo(dictionary)) {
                    continue;
                }
                trailer.setItem(COSName.INFO, this.document.getObjectFromPool(entry.getKey()));
            }
        }
        return rootFound;
    }
    
    private COSDictionary retrieveCOSDictionary(final COSObject object) throws IOException {
        final COSObjectKey key = new COSObjectKey(object);
        final Long offset = this.bfSearchCOSObjectKeyOffsets.get(key);
        if (offset != null) {
            return this.retrieveCOSDictionary(key, offset);
        }
        return null;
    }
    
    private COSDictionary retrieveCOSDictionary(final COSObjectKey key, final long offset) throws IOException {
        COSDictionary dictionary = null;
        if (offset < 0L) {
            final COSObject compressedObject = this.document.getObjectFromPool(key);
            if (compressedObject.getObject() == null) {
                this.parseObjectStream((int)(-offset));
            }
            final COSBase baseObject = compressedObject.getObject();
            if (baseObject instanceof COSDictionary) {
                dictionary = (COSDictionary)baseObject;
            }
        }
        else {
            this.source.seek(offset);
            this.readObjectNumber();
            this.readGenerationNumber();
            this.readExpectedString(COSParser.OBJ_MARKER, true);
            if (this.source.peek() != 60) {
                return null;
            }
            try {
                dictionary = this.parseCOSDictionary();
            }
            catch (final IOException exception) {
                COSParser.LOG.debug("Skipped object " + key + ", either it's corrupt or not a dictionary");
            }
        }
        return dictionary;
    }
    
    protected void checkPages(final COSDictionary root) {
        if (this.trailerWasRebuild && root != null) {
            final COSBase pages = root.getDictionaryObject(COSName.PAGES);
            if (pages instanceof COSDictionary) {
                this.checkPagesDictionary((COSDictionary)pages, new HashSet<COSObject>());
            }
        }
    }
    
    private int checkPagesDictionary(final COSDictionary pagesDict, final Set<COSObject> set) {
        final COSBase kids = pagesDict.getDictionaryObject(COSName.KIDS);
        int numberOfPages = 0;
        if (kids instanceof COSArray) {
            final COSArray kidsArray = (COSArray)kids;
            final List<? extends COSBase> kidsList = kidsArray.toList();
            for (final COSBase kid : kidsList) {
                if (!(kid instanceof COSObject) || set.contains(kid)) {
                    kidsArray.remove(kid);
                }
                else {
                    final COSObject kidObject = (COSObject)kid;
                    final COSBase kidBaseobject = kidObject.getObject();
                    if (kidBaseobject == null || kidBaseobject.equals(COSNull.NULL)) {
                        COSParser.LOG.warn("Removed null object " + kid + " from pages dictionary");
                        kidsArray.remove(kid);
                    }
                    else {
                        if (!(kidBaseobject instanceof COSDictionary)) {
                            continue;
                        }
                        final COSDictionary kidDictionary = (COSDictionary)kidBaseobject;
                        final COSName type = kidDictionary.getCOSName(COSName.TYPE);
                        if (COSName.PAGES.equals(type)) {
                            set.add(kidObject);
                            numberOfPages += this.checkPagesDictionary(kidDictionary, set);
                        }
                        else {
                            if (!COSName.PAGE.equals(type)) {
                                continue;
                            }
                            ++numberOfPages;
                        }
                    }
                }
            }
        }
        pagesDict.setInt(COSName.COUNT, numberOfPages);
        return numberOfPages;
    }
    
    protected boolean isCatalog(final COSDictionary dictionary) {
        return COSName.CATALOG.equals(dictionary.getCOSName(COSName.TYPE));
    }
    
    private boolean isInfo(final COSDictionary dictionary) {
        return !dictionary.containsKey(COSName.PARENT) && !dictionary.containsKey(COSName.A) && !dictionary.containsKey(COSName.DEST) && (dictionary.containsKey(COSName.MOD_DATE) || dictionary.containsKey(COSName.TITLE) || dictionary.containsKey(COSName.AUTHOR) || dictionary.containsKey(COSName.SUBJECT) || dictionary.containsKey(COSName.KEYWORDS) || dictionary.containsKey(COSName.CREATOR) || dictionary.containsKey(COSName.PRODUCER) || dictionary.containsKey(COSName.CREATION_DATE));
    }
    
    private long parseStartXref() throws IOException {
        long startXref = -1L;
        if (this.isString(COSParser.STARTXREF)) {
            this.readString();
            this.skipSpaces();
            startXref = this.readLong();
        }
        return startXref;
    }
    
    private boolean isString(final byte[] string) throws IOException {
        boolean bytesMatching = false;
        if (this.source.peek() == string[0]) {
            final int length = string.length;
            final byte[] bytesRead = new byte[length];
            int numberOfBytes;
            int readMore;
            for (numberOfBytes = this.source.read(bytesRead, 0, length); numberOfBytes < length; numberOfBytes += readMore) {
                readMore = this.source.read(bytesRead, numberOfBytes, length - numberOfBytes);
                if (readMore < 0) {
                    break;
                }
            }
            bytesMatching = Arrays.equals(string, bytesRead);
            this.source.rewind(numberOfBytes);
        }
        return bytesMatching;
    }
    
    private boolean isString(final char[] string) throws IOException {
        boolean bytesMatching = true;
        final long originOffset = this.source.getPosition();
        for (final char c : string) {
            if (this.source.read() != c) {
                bytesMatching = false;
                break;
            }
        }
        this.source.seek(originOffset);
        return bytesMatching;
    }
    
    private boolean parseTrailer() throws IOException {
        this.trailerOffset = this.source.getPosition();
        if (this.isLenient) {
            for (int nextCharacter = this.source.peek(); nextCharacter != 116 && BaseParser.isDigit(nextCharacter); nextCharacter = this.source.peek()) {
                if (this.source.getPosition() == this.trailerOffset) {
                    COSParser.LOG.warn("Expected trailer object at offset " + this.trailerOffset + ", keep trying");
                }
                this.readLine();
            }
        }
        if (this.source.peek() != 116) {
            return false;
        }
        final long currentOffset = this.source.getPosition();
        final String nextLine = this.readLine();
        if (!nextLine.trim().equals("trailer")) {
            if (!nextLine.startsWith("trailer")) {
                return false;
            }
            final int len = "trailer".length();
            this.source.seek(currentOffset + len);
        }
        this.skipSpaces();
        final COSDictionary parsedTrailer = this.parseCOSDictionary();
        this.xrefTrailerResolver.setTrailer(parsedTrailer);
        this.skipSpaces();
        return true;
    }
    
    protected boolean parsePDFHeader() throws IOException {
        return this.parseHeader("%PDF-", "1.4");
    }
    
    protected boolean parseFDFHeader() throws IOException {
        return this.parseHeader("%FDF-", "1.0");
    }
    
    private boolean parseHeader(final String headerMarker, final String defaultVersion) throws IOException {
        String header = this.readLine();
        if (!header.contains(headerMarker)) {
            for (header = this.readLine(); !header.contains(headerMarker); header = this.readLine()) {
                if (header.length() > 0 && Character.isDigit(header.charAt(0))) {
                    break;
                }
            }
        }
        if (!header.contains(headerMarker)) {
            this.source.seek(0L);
            return false;
        }
        final int headerStart = header.indexOf(headerMarker);
        if (headerStart > 0) {
            header = header.substring(headerStart, header.length());
        }
        if (header.startsWith(headerMarker) && !header.matches(headerMarker + "\\d.\\d")) {
            if (header.length() < headerMarker.length() + 3) {
                header = headerMarker + defaultVersion;
                COSParser.LOG.debug("No version found, set to " + defaultVersion + " as default.");
            }
            else {
                final String headerGarbage = header.substring(headerMarker.length() + 3, header.length()) + "\n";
                header = header.substring(0, headerMarker.length() + 3);
                this.source.rewind(headerGarbage.getBytes(Charsets.ISO_8859_1).length);
            }
        }
        float headerVersion = -1.0f;
        try {
            final String[] headerParts = header.split("-");
            if (headerParts.length == 2) {
                headerVersion = Float.parseFloat(headerParts[1]);
            }
        }
        catch (final NumberFormatException exception) {
            COSParser.LOG.debug("Can't parse the header version.", exception);
        }
        if (headerVersion < 0.0f) {
            if (!this.isLenient) {
                throw new IOException("Error getting header version: " + header);
            }
            headerVersion = 1.7f;
        }
        this.document.setVersion(headerVersion);
        this.source.seek(0L);
        return true;
    }
    
    protected boolean parseXrefTable(final long startByteOffset) throws IOException {
        if (this.source.peek() != 120) {
            return false;
        }
        final String xref = this.readString();
        if (!xref.trim().equals("xref")) {
            return false;
        }
        final String str = this.readString();
        final byte[] b = str.getBytes(Charsets.ISO_8859_1);
        this.source.rewind(b.length);
        this.xrefTrailerResolver.nextXrefObj(startByteOffset, XrefTrailerResolver.XRefType.TABLE);
        if (str.startsWith("trailer")) {
            COSParser.LOG.warn("skipping empty xref table");
            return false;
        }
        while (true) {
            String currentLine = this.readLine();
            String[] splitString = currentLine.split("\\s");
            if (splitString.length != 2) {
                COSParser.LOG.warn("Unexpected XRefTable Entry: " + currentLine);
                return false;
            }
            long currObjID;
            try {
                currObjID = Long.parseLong(splitString[0]);
            }
            catch (final NumberFormatException exception) {
                COSParser.LOG.warn("XRefTable: invalid ID for the first object: " + currentLine);
                return false;
            }
            int count = 0;
            try {
                count = Integer.parseInt(splitString[1]);
            }
            catch (final NumberFormatException exception2) {
                COSParser.LOG.warn("XRefTable: invalid number of objects: " + currentLine);
                return false;
            }
            this.skipSpaces();
            for (int i = 0; i < count && !this.source.isEOF(); ++i) {
                if (this.isEndOfName((char)this.source.peek())) {
                    break;
                }
                if (this.source.peek() == 116) {
                    break;
                }
                currentLine = this.readLine();
                splitString = currentLine.split("\\s");
                if (splitString.length < 3) {
                    COSParser.LOG.warn("invalid xref line: " + currentLine);
                    break;
                }
                Label_0487: {
                    if (splitString[splitString.length - 1].equals("n")) {
                        try {
                            final long currOffset = Long.parseLong(splitString[0]);
                            if (currOffset > 0L) {
                                final int currGenID = Integer.parseInt(splitString[1]);
                                final COSObjectKey objKey = new COSObjectKey(currObjID, currGenID);
                                this.xrefTrailerResolver.setXRef(objKey, currOffset);
                            }
                            break Label_0487;
                        }
                        catch (final NumberFormatException e) {
                            throw new IOException(e);
                        }
                    }
                    if (!splitString[2].equals("f")) {
                        throw new IOException("Corrupt XRefTable Entry - ObjID:" + currObjID);
                    }
                }
                ++currObjID;
                this.skipSpaces();
            }
            this.skipSpaces();
            if (!this.isDigit()) {
                return true;
            }
        }
    }
    
    private void parseXrefStream(final COSStream stream, final long objByteOffset, final boolean isStandalone) throws IOException {
        if (isStandalone) {
            this.xrefTrailerResolver.nextXrefObj(objByteOffset, XrefTrailerResolver.XRefType.STREAM);
            this.xrefTrailerResolver.setTrailer(stream);
        }
        final PDFXrefStreamParser parser = new PDFXrefStreamParser(stream, this.document, this.xrefTrailerResolver);
        parser.parse();
    }
    
    public COSDocument getDocument() throws IOException {
        if (this.document == null) {
            throw new IOException("You must parse the document first before calling getDocument()");
        }
        return this.document;
    }
    
    public PDEncryption getEncryption() throws IOException {
        if (this.document == null) {
            throw new IOException("You must parse the document first before calling getEncryption()");
        }
        return this.encryption;
    }
    
    public AccessPermission getAccessPermission() throws IOException {
        if (this.document == null) {
            throw new IOException("You must parse the document first before calling getAccessPermission()");
        }
        return this.accessPermission;
    }
    
    protected COSBase parseTrailerValuesDynamically(final COSDictionary trailer) throws IOException {
        for (final COSBase trailerEntry : trailer.getValues()) {
            if (trailerEntry instanceof COSObject) {
                final COSObject tmpObj = (COSObject)trailerEntry;
                this.parseObjectDynamically(tmpObj, false);
            }
        }
        final COSObject root = trailer.getCOSObject(COSName.ROOT);
        if (root == null) {
            throw new IOException("Missing root object specification in trailer.");
        }
        return root.getObject();
    }
    
    private void prepareDecryption() throws IOException {
        if (this.encryption != null) {
            return;
        }
        final COSBase trailerEncryptItem = this.document.getTrailer().getItem(COSName.ENCRYPT);
        if (trailerEncryptItem == null || trailerEncryptItem instanceof COSNull) {
            return;
        }
        while (true) {
            if (trailerEncryptItem instanceof COSObject) {
                final COSObject trailerEncryptObj = (COSObject)trailerEncryptItem;
                this.parseDictionaryRecursive(trailerEncryptObj);
                try {
                    this.encryption = new PDEncryption(this.document.getEncryptionDictionary());
                    DecryptionMaterial decryptionMaterial;
                    if (this.keyStoreInputStream != null) {
                        final KeyStore ks = KeyStore.getInstance("PKCS12");
                        ks.load(this.keyStoreInputStream, this.password.toCharArray());
                        decryptionMaterial = new PublicKeyDecryptionMaterial(ks, this.keyAlias, this.password);
                    }
                    else {
                        decryptionMaterial = new StandardDecryptionMaterial(this.password);
                    }
                    (this.securityHandler = this.encryption.getSecurityHandler()).prepareForDecryption(this.encryption, this.document.getDocumentID(), decryptionMaterial);
                    this.accessPermission = this.securityHandler.getCurrentAccessPermission();
                }
                catch (final IOException e) {
                    throw e;
                }
                catch (final Exception e2) {
                    throw new IOException("Error (" + e2.getClass().getSimpleName() + ") while creating security handler for decryption", e2);
                }
                finally {
                    if (this.keyStoreInputStream != null) {
                        IOUtils.closeQuietly(this.keyStoreInputStream);
                    }
                }
                return;
            }
            continue;
        }
    }
    
    private void parseDictionaryRecursive(final COSObject dictionaryObject) throws IOException {
        this.parseObjectDynamically(dictionaryObject, true);
        if (!(dictionaryObject.getObject() instanceof COSDictionary)) {
            throw new IOException("Dictionary object expected at offset " + this.source.getPosition());
        }
        final COSDictionary dictionary = (COSDictionary)dictionaryObject.getObject();
        for (final COSBase value : dictionary.getValues()) {
            if (value instanceof COSObject) {
                final COSObject object = (COSObject)value;
                if (object.getObject() != null) {
                    continue;
                }
                this.parseDictionaryRecursive(object);
            }
        }
    }
    
    static {
        XREF_TABLE = new char[] { 'x', 'r', 'e', 'f' };
        XREF_STREAM = new char[] { '/', 'X', 'R', 'e', 'f' };
        STARTXREF = new char[] { 's', 't', 'a', 'r', 't', 'x', 'r', 'e', 'f' };
        ENDSTREAM = new byte[] { 101, 110, 100, 115, 116, 114, 101, 97, 109 };
        ENDOBJ = new byte[] { 101, 110, 100, 111, 98, 106 };
        EOF_MARKER = new char[] { '%', '%', 'E', 'O', 'F' };
        OBJ_MARKER = new char[] { 'o', 'b', 'j' };
        TRAILER_MARKER = new char[] { 't', 'r', 'a', 'i', 'l', 'e', 'r' };
        OBJ_STREAM = new char[] { '/', 'O', 'b', 'j', 'S', 't', 'm' };
        LOG = LogFactory.getLog(COSParser.class);
    }
}
