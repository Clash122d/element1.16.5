// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class PDFontFactory
{
    private static final Log LOG;
    
    private PDFontFactory() {
    }
    
    public static PDFont createFont(final COSDictionary dictionary) throws IOException {
        return createFont(dictionary, null);
    }
    
    public static PDFont createFont(final COSDictionary dictionary, final ResourceCache resourceCache) throws IOException {
        final COSName type = dictionary.getCOSName(COSName.TYPE, COSName.FONT);
        if (!COSName.FONT.equals(type)) {
            PDFontFactory.LOG.error("Expected 'Font' dictionary but found '" + type.getName() + "'");
        }
        final COSName subType = dictionary.getCOSName(COSName.SUBTYPE);
        if (COSName.TYPE1.equals(subType)) {
            final COSBase fd = dictionary.getDictionaryObject(COSName.FONT_DESC);
            if (fd instanceof COSDictionary && ((COSDictionary)fd).containsKey(COSName.FONT_FILE3)) {
                return new PDType1CFont(dictionary);
            }
            return new PDType1Font(dictionary);
        }
        else if (COSName.MM_TYPE1.equals(subType)) {
            final COSBase fd = dictionary.getDictionaryObject(COSName.FONT_DESC);
            if (fd instanceof COSDictionary && ((COSDictionary)fd).containsKey(COSName.FONT_FILE3)) {
                return new PDType1CFont(dictionary);
            }
            return new PDMMType1Font(dictionary);
        }
        else {
            if (COSName.TRUE_TYPE.equals(subType)) {
                return new PDTrueTypeFont(dictionary);
            }
            if (COSName.TYPE3.equals(subType)) {
                return new PDType3Font(dictionary, resourceCache);
            }
            if (COSName.TYPE0.equals(subType)) {
                return new PDType0Font(dictionary);
            }
            if (COSName.CID_FONT_TYPE0.equals(subType)) {
                throw new IllegalArgumentException("Type 0 descendant font not allowed");
            }
            if (COSName.CID_FONT_TYPE2.equals(subType)) {
                throw new IllegalArgumentException("Type 2 descendant font not allowed");
            }
            PDFontFactory.LOG.warn("Invalid font subtype '" + subType + "'");
            return new PDType1Font(dictionary);
        }
    }
    
    static PDCIDFont createDescendantFont(final COSDictionary dictionary, final PDType0Font parent) throws IOException {
        final COSName type = dictionary.getCOSName(COSName.TYPE, COSName.FONT);
        if (!COSName.FONT.equals(type)) {
            throw new IllegalArgumentException("Expected 'Font' dictionary but found '" + type.getName() + "'");
        }
        final COSName subType = dictionary.getCOSName(COSName.SUBTYPE);
        if (COSName.CID_FONT_TYPE0.equals(subType)) {
            return new PDCIDFontType0(dictionary, parent);
        }
        if (COSName.CID_FONT_TYPE2.equals(subType)) {
            return new PDCIDFontType2(dictionary, parent);
        }
        throw new IOException("Invalid font type: " + type);
    }
    
    @Deprecated
    public static PDFont createDefaultFont() throws IOException {
        return PDType1Font.HELVETICA;
    }
    
    static {
        LOG = LogFactory.getLog(PDFontFactory.class);
    }
}
