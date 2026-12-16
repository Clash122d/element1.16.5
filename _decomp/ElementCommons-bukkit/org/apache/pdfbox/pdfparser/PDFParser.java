// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSDocument;
import java.io.InputStream;
import java.io.IOException;
import org.apache.pdfbox.io.ScratchFile;
import org.apache.pdfbox.io.RandomAccessRead;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDFParser extends COSParser
{
    private static final Log LOG;
    
    public PDFParser(final RandomAccessRead source) throws IOException {
        this(source, "", ScratchFile.getMainMemoryOnlyInstance());
    }
    
    public PDFParser(final RandomAccessRead source, final ScratchFile scratchFile) throws IOException {
        this(source, "", scratchFile);
    }
    
    public PDFParser(final RandomAccessRead source, final String decryptionPassword) throws IOException {
        this(source, decryptionPassword, ScratchFile.getMainMemoryOnlyInstance());
    }
    
    public PDFParser(final RandomAccessRead source, final String decryptionPassword, final ScratchFile scratchFile) throws IOException {
        this(source, decryptionPassword, null, null, scratchFile);
    }
    
    public PDFParser(final RandomAccessRead source, final String decryptionPassword, final InputStream keyStore, final String alias) throws IOException {
        this(source, decryptionPassword, keyStore, alias, ScratchFile.getMainMemoryOnlyInstance());
    }
    
    public PDFParser(final RandomAccessRead source, final String decryptionPassword, final InputStream keyStore, final String alias, final ScratchFile scratchFile) throws IOException {
        super(source, decryptionPassword, keyStore, alias);
        this.fileLen = source.length();
        this.init(scratchFile);
    }
    
    private void init(final ScratchFile scratchFile) {
        final String eofLookupRangeStr = System.getProperty("org.apache.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange");
        if (eofLookupRangeStr != null) {
            try {
                this.setEOFLookupRange(Integer.parseInt(eofLookupRangeStr));
            }
            catch (final NumberFormatException nfe) {
                PDFParser.LOG.warn("System property org.apache.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange does not contain an integer value, but: '" + eofLookupRangeStr + "'");
            }
        }
        this.document = new COSDocument(scratchFile);
    }
    
    public PDDocument getPDDocument() throws IOException {
        final PDDocument doc = new PDDocument(this.getDocument(), this.source, this.getAccessPermission());
        doc.setEncryptionDictionary(this.getEncryption());
        return doc;
    }
    
    protected void initialParse() throws IOException {
        final COSDictionary trailer = this.retrieveTrailer();
        final COSBase base = this.parseTrailerValuesDynamically(trailer);
        if (!(base instanceof COSDictionary)) {
            throw new IOException("Expected root dictionary, but got this: " + base);
        }
        final COSDictionary root = (COSDictionary)base;
        if (this.isLenient() && !root.containsKey(COSName.TYPE)) {
            root.setItem(COSName.TYPE, COSName.CATALOG);
        }
        this.parseDictObjects(root, (COSName[])null);
        final COSBase infoBase = trailer.getDictionaryObject(COSName.INFO);
        if (infoBase instanceof COSDictionary) {
            this.parseDictObjects((COSDictionary)infoBase, (COSName[])null);
        }
        this.checkPages(root);
        if (!(root.getDictionaryObject(COSName.PAGES) instanceof COSDictionary)) {
            throw new IOException("Page tree root must be a dictionary");
        }
        this.document.setDecrypted();
        this.initialParseDone = true;
    }
    
    public void parse() throws IOException {
        boolean exceptionOccurred = true;
        try {
            if (!this.parsePDFHeader() && !this.parseFDFHeader()) {
                throw new IOException("Error: Header doesn't contain versioninfo");
            }
            if (!this.initialParseDone) {
                this.initialParse();
            }
            exceptionOccurred = false;
        }
        finally {
            if (exceptionOccurred && this.document != null) {
                IOUtils.closeQuietly(this.document);
                this.document = null;
            }
        }
    }
    
    static {
        LOG = LogFactory.getLog(PDFParser.class);
    }
}
