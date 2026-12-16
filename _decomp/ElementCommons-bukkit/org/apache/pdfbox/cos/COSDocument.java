// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdfparser.PDFObjectStreamParser;
import org.apache.pdfbox.io.IOUtils;
import java.util.Collection;
import java.io.IOException;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.pdfbox.io.ScratchFile;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.io.Closeable;

public class COSDocument extends COSBase implements Closeable
{
    private static final Log LOG;
    private float version;
    private final Map<COSObjectKey, COSObject> objectPool;
    private final Map<COSObjectKey, Long> xrefTable;
    private final List<COSStream> streams;
    private COSDictionary trailer;
    private boolean warnMissingClose;
    private boolean isDecrypted;
    private long startXref;
    private boolean closed;
    private boolean isXRefStream;
    private ScratchFile scratchFile;
    private long highestXRefObjectNumber;
    
    public COSDocument() {
        this(ScratchFile.getMainMemoryOnlyInstance());
    }
    
    public COSDocument(final ScratchFile scratchFile) {
        this.version = 1.4f;
        this.objectPool = new HashMap<COSObjectKey, COSObject>();
        this.xrefTable = new HashMap<COSObjectKey, Long>();
        this.streams = new ArrayList<COSStream>();
        this.warnMissingClose = true;
        this.isDecrypted = false;
        this.closed = false;
        this.scratchFile = scratchFile;
    }
    
    public COSStream createCOSStream() {
        final COSStream stream = new COSStream(this.scratchFile);
        this.streams.add(stream);
        return stream;
    }
    
    public COSStream createCOSStream(final COSDictionary dictionary) {
        final COSStream stream = new COSStream(this.scratchFile);
        for (final Map.Entry<COSName, COSBase> entry : dictionary.entrySet()) {
            stream.setItem(entry.getKey(), entry.getValue());
        }
        return stream;
    }
    
    public COSObject getObjectByType(final COSName type) throws IOException {
        for (final COSObject object : this.objectPool.values()) {
            final COSBase realObject = object.getObject();
            if (realObject instanceof COSDictionary) {
                try {
                    final COSDictionary dic = (COSDictionary)realObject;
                    final COSBase typeItem = dic.getItem(COSName.TYPE);
                    if (typeItem instanceof COSName) {
                        final COSName objectType = (COSName)typeItem;
                        if (objectType.equals(type)) {
                            return object;
                        }
                        continue;
                    }
                    else {
                        if (typeItem == null) {
                            continue;
                        }
                        COSDocument.LOG.debug("Expected a /Name object after /Type, got '" + typeItem + "' instead");
                    }
                }
                catch (final ClassCastException e) {
                    COSDocument.LOG.warn(e, e);
                }
            }
        }
        return null;
    }
    
    public List<COSObject> getObjectsByType(final String type) throws IOException {
        return this.getObjectsByType(COSName.getPDFName(type));
    }
    
    public List<COSObject> getObjectsByType(final COSName type) throws IOException {
        final List<COSObject> retval = new ArrayList<COSObject>();
        for (final COSObject object : this.objectPool.values()) {
            final COSBase realObject = object.getObject();
            if (realObject instanceof COSDictionary) {
                try {
                    final COSDictionary dic = (COSDictionary)realObject;
                    final COSBase typeItem = dic.getItem(COSName.TYPE);
                    if (typeItem instanceof COSName) {
                        final COSName objectType = (COSName)typeItem;
                        if (!objectType.equals(type)) {
                            continue;
                        }
                        retval.add(object);
                    }
                    else {
                        if (typeItem == null) {
                            continue;
                        }
                        COSDocument.LOG.debug("Expected a /Name object after /Type, got '" + typeItem + "' instead");
                    }
                }
                catch (final ClassCastException e) {
                    COSDocument.LOG.warn(e, e);
                }
            }
        }
        return retval;
    }
    
    public COSObjectKey getKey(final COSBase object) {
        for (final Map.Entry<COSObjectKey, COSObject> entry : this.objectPool.entrySet()) {
            if (entry.getValue().getObject() == object) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    public void print() {
        for (final COSObject object : this.objectPool.values()) {
            System.out.println(object);
        }
    }
    
    public void setVersion(final float versionValue) {
        this.version = versionValue;
    }
    
    public float getVersion() {
        return this.version;
    }
    
    public void setDecrypted() {
        this.isDecrypted = true;
    }
    
    public boolean isDecrypted() {
        return this.isDecrypted;
    }
    
    public boolean isEncrypted() {
        boolean encrypted = false;
        if (this.trailer != null) {
            encrypted = (this.trailer.getDictionaryObject(COSName.ENCRYPT) instanceof COSDictionary);
        }
        return encrypted;
    }
    
    public COSDictionary getEncryptionDictionary() {
        return this.trailer.getCOSDictionary(COSName.ENCRYPT);
    }
    
    public void setEncryptionDictionary(final COSDictionary encDictionary) {
        this.trailer.setItem(COSName.ENCRYPT, encDictionary);
    }
    
    public COSArray getDocumentID() {
        return this.getTrailer().getCOSArray(COSName.ID);
    }
    
    public void setDocumentID(final COSArray id) {
        this.getTrailer().setItem(COSName.ID, id);
    }
    
    @Deprecated
    public COSObject getCatalog() throws IOException {
        final COSObject catalog = this.getObjectByType(COSName.CATALOG);
        if (catalog == null) {
            throw new IOException("Catalog cannot be found");
        }
        return catalog;
    }
    
    public List<COSObject> getObjects() {
        return new ArrayList<COSObject>(this.objectPool.values());
    }
    
    public COSDictionary getTrailer() {
        return this.trailer;
    }
    
    public void setTrailer(final COSDictionary newTrailer) {
        this.trailer = newTrailer;
    }
    
    public long getHighestXRefObjectNumber() {
        return this.highestXRefObjectNumber;
    }
    
    public void setHighestXRefObjectNumber(final long highestXRefObjectNumber) {
        this.highestXRefObjectNumber = highestXRefObjectNumber;
    }
    
    @Override
    public Object accept(final ICOSVisitor visitor) throws IOException {
        return visitor.visitFromDocument(this);
    }
    
    @Override
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        IOException firstException = null;
        for (final COSObject object : this.getObjects()) {
            final COSBase cosObject = object.getObject();
            if (cosObject instanceof COSStream) {
                firstException = IOUtils.closeAndLogException((Closeable)cosObject, COSDocument.LOG, "COSStream", firstException);
            }
        }
        for (final COSStream stream : this.streams) {
            firstException = IOUtils.closeAndLogException(stream, COSDocument.LOG, "COSStream", firstException);
        }
        if (this.scratchFile != null) {
            firstException = IOUtils.closeAndLogException(this.scratchFile, COSDocument.LOG, "ScratchFile", firstException);
        }
        this.closed = true;
        if (firstException != null) {
            throw firstException;
        }
    }
    
    public boolean isClosed() {
        return this.closed;
    }
    
    @Override
    protected void finalize() throws IOException {
        if (!this.closed) {
            if (this.warnMissingClose) {
                COSDocument.LOG.warn("Warning: You did not close a PDF Document");
            }
            this.close();
        }
    }
    
    public void setWarnMissingClose(final boolean warn) {
        this.warnMissingClose = warn;
    }
    
    public void dereferenceObjectStreams() throws IOException {
        for (final COSObject objStream : this.getObjectsByType(COSName.OBJ_STM)) {
            final COSStream stream = (COSStream)objStream.getObject();
            final PDFObjectStreamParser parser = new PDFObjectStreamParser(stream, this);
            parser.parse();
            for (final COSObject next : parser.getObjects()) {
                final COSObjectKey key = new COSObjectKey(next);
                if (this.objectPool.get(key) == null || this.objectPool.get(key).getObject() == null || (this.xrefTable.containsKey(key) && this.xrefTable.get(key) == -objStream.getObjectNumber())) {
                    final COSObject obj = this.getObjectFromPool(key);
                    obj.setObject(next.getObject());
                }
            }
        }
    }
    
    public COSObject getObjectFromPool(final COSObjectKey key) throws IOException {
        COSObject obj = null;
        if (key != null) {
            obj = this.objectPool.get(key);
        }
        if (obj == null) {
            obj = new COSObject(null);
            if (key != null) {
                obj.setObjectNumber(key.getNumber());
                obj.setGenerationNumber(key.getGeneration());
                this.objectPool.put(key, obj);
            }
        }
        return obj;
    }
    
    public COSObject removeObject(final COSObjectKey key) {
        return this.objectPool.remove(key);
    }
    
    public void addXRefTable(final Map<COSObjectKey, Long> xrefTableValues) {
        this.xrefTable.putAll(xrefTableValues);
    }
    
    public Map<COSObjectKey, Long> getXrefTable() {
        return this.xrefTable;
    }
    
    public void setStartXref(final long startXrefValue) {
        this.startXref = startXrefValue;
    }
    
    public long getStartXref() {
        return this.startXref;
    }
    
    public boolean isXRefStream() {
        return this.isXRefStream;
    }
    
    public void setIsXRefStream(final boolean isXRefStreamValue) {
        this.isXRefStream = isXRefStreamValue;
    }
    
    static {
        LOG = LogFactory.getLog(COSDocument.class);
    }
}
