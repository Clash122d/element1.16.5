// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.OutputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public abstract class Filter
{
    private static final Log LOG;
    public static final String SYSPROP_DEFLATELEVEL = "org.apache.pdfbox.filter.deflatelevel";
    
    protected Filter() {
    }
    
    public abstract DecodeResult decode(final InputStream p0, final OutputStream p1, final COSDictionary p2, final int p3) throws IOException;
    
    public DecodeResult decode(final InputStream encoded, final OutputStream decoded, final COSDictionary parameters, final int index, final DecodeOptions options) throws IOException {
        return this.decode(encoded, decoded, parameters, index);
    }
    
    public final void encode(final InputStream input, final OutputStream encoded, final COSDictionary parameters, final int index) throws IOException {
        this.encode(input, encoded, parameters.asUnmodifiableDictionary());
    }
    
    protected abstract void encode(final InputStream p0, final OutputStream p1, final COSDictionary p2) throws IOException;
    
    protected COSDictionary getDecodeParams(final COSDictionary dictionary, final int index) {
        final COSBase filter = dictionary.getDictionaryObject(COSName.FILTER, COSName.F);
        final COSBase obj = dictionary.getDictionaryObject(COSName.DECODE_PARMS, COSName.DP);
        if (filter instanceof COSName && obj instanceof COSDictionary) {
            return (COSDictionary)obj;
        }
        if (filter instanceof COSArray && obj instanceof COSArray) {
            final COSArray array = (COSArray)obj;
            if (index < array.size()) {
                final COSBase objAtIndex = array.getObject(index);
                if (objAtIndex instanceof COSDictionary) {
                    return (COSDictionary)array.getObject(index);
                }
            }
        }
        else if (obj != null && !(filter instanceof COSArray) && !(obj instanceof COSArray)) {
            Filter.LOG.error("Expected DecodeParams to be an Array or Dictionary but found " + obj.getClass().getName());
        }
        return new COSDictionary();
    }
    
    protected static ImageReader findImageReader(final String formatName, final String errorCause) throws MissingImageReaderException {
        final Iterator<ImageReader> readers = ImageIO.getImageReadersByFormatName(formatName);
        ImageReader reader = null;
        while (readers.hasNext()) {
            reader = readers.next();
            if (reader != null && reader.canReadRaster()) {
                break;
            }
        }
        if (reader == null) {
            throw new MissingImageReaderException("Cannot read " + formatName + " image: " + errorCause);
        }
        return reader;
    }
    
    public static int getCompressionLevel() {
        int compressionLevel = -1;
        try {
            compressionLevel = Integer.parseInt(System.getProperty("org.apache.pdfbox.filter.deflatelevel", "-1"));
        }
        catch (final NumberFormatException ex) {
            Filter.LOG.warn(ex.getMessage(), ex);
        }
        return Math.max(-1, Math.min(9, compressionLevel));
    }
    
    static {
        LOG = LogFactory.getLog(Filter.class);
    }
}
