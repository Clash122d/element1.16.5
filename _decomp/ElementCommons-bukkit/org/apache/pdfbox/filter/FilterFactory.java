// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import java.util.Collection;
import java.io.IOException;
import java.util.HashMap;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;

public final class FilterFactory
{
    public static final FilterFactory INSTANCE;
    private final Map<COSName, Filter> filters;
    
    private FilterFactory() {
        this.filters = new HashMap<COSName, Filter>();
        final Filter flate = new FlateFilter();
        final Filter dct = new DCTFilter();
        final Filter ccittFax = new CCITTFaxFilter();
        final Filter lzw = new LZWFilter();
        final Filter asciiHex = new ASCIIHexFilter();
        final Filter ascii85 = new ASCII85Filter();
        final Filter runLength = new RunLengthDecodeFilter();
        final Filter crypt = new CryptFilter();
        final Filter jpx = new JPXFilter();
        final Filter jbig2 = new JBIG2Filter();
        this.filters.put(COSName.FLATE_DECODE, flate);
        this.filters.put(COSName.FLATE_DECODE_ABBREVIATION, flate);
        this.filters.put(COSName.DCT_DECODE, dct);
        this.filters.put(COSName.DCT_DECODE_ABBREVIATION, dct);
        this.filters.put(COSName.CCITTFAX_DECODE, ccittFax);
        this.filters.put(COSName.CCITTFAX_DECODE_ABBREVIATION, ccittFax);
        this.filters.put(COSName.LZW_DECODE, lzw);
        this.filters.put(COSName.LZW_DECODE_ABBREVIATION, lzw);
        this.filters.put(COSName.ASCII_HEX_DECODE, asciiHex);
        this.filters.put(COSName.ASCII_HEX_DECODE_ABBREVIATION, asciiHex);
        this.filters.put(COSName.ASCII85_DECODE, ascii85);
        this.filters.put(COSName.ASCII85_DECODE_ABBREVIATION, ascii85);
        this.filters.put(COSName.RUN_LENGTH_DECODE, runLength);
        this.filters.put(COSName.RUN_LENGTH_DECODE_ABBREVIATION, runLength);
        this.filters.put(COSName.CRYPT, crypt);
        this.filters.put(COSName.JPX_DECODE, jpx);
        this.filters.put(COSName.JBIG2_DECODE, jbig2);
    }
    
    public Filter getFilter(final String filterName) throws IOException {
        return this.getFilter(COSName.getPDFName(filterName));
    }
    
    public Filter getFilter(final COSName filterName) throws IOException {
        final Filter filter = this.filters.get(filterName);
        if (filter == null) {
            throw new IOException("Invalid filter: " + filterName);
        }
        return filter;
    }
    
    Collection<Filter> getAllFilters() {
        return this.filters.values();
    }
    
    static {
        INSTANCE = new FilterFactory();
    }
}
