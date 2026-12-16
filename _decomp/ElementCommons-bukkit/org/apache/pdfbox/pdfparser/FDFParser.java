// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.io.RandomAccessBuffer;
import java.io.InputStream;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.io.RandomAccessFile;
import java.io.IOException;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class FDFParser extends COSParser
{
    private static final Log LOG;
    
    public FDFParser(final String filename) throws IOException {
        this(new File(filename));
    }
    
    public FDFParser(final File file) throws IOException {
        super(new RandomAccessFile(file, "r"));
        this.fileLen = file.length();
        this.init();
    }
    
    public FDFParser(final InputStream input) throws IOException {
        super(new RandomAccessBuffer(input));
        this.fileLen = this.source.length();
        this.init();
    }
    
    @Override
    protected final boolean isCatalog(final COSDictionary dictionary) {
        return dictionary.containsKey(COSName.FDF);
    }
    
    private void init() {
        final String eofLookupRangeStr = System.getProperty("org.apache.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange");
        if (eofLookupRangeStr != null) {
            try {
                this.setEOFLookupRange(Integer.parseInt(eofLookupRangeStr));
            }
            catch (final NumberFormatException nfe) {
                FDFParser.LOG.warn("System property org.apache.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange does not contain an integer value, but: '" + eofLookupRangeStr + "'");
            }
        }
        this.document = new COSDocument();
    }
    
    private void initialParse() throws IOException {
        COSDictionary trailer = null;
        boolean rebuildTrailer = false;
        try {
            final long startXRefOffset = this.getStartxrefOffset();
            if (startXRefOffset > 0L) {
                trailer = this.parseXref(startXRefOffset);
            }
            else if (this.isLenient()) {
                rebuildTrailer = true;
            }
        }
        catch (final IOException exception) {
            if (!this.isLenient()) {
                throw exception;
            }
            rebuildTrailer = true;
        }
        if (rebuildTrailer) {
            trailer = this.rebuildTrailer();
        }
        final COSBase rootObject = this.parseTrailerValuesDynamically(trailer);
        if (rootObject instanceof COSDictionary) {
            this.parseDictObjects((COSDictionary)rootObject, (COSName[])null);
        }
        this.initialParseDone = true;
    }
    
    public void parse() throws IOException {
        boolean exceptionOccurred = true;
        try {
            if (!this.parseFDFHeader()) {
                throw new IOException("Error: Header doesn't contain versioninfo");
            }
            this.initialParse();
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
        LOG = LogFactory.getLog(FDFParser.class);
    }
}
