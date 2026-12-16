// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.io.InputStream;
import java.util.Iterator;
import org.apache.fontbox.ttf.HorizontalMetricsTable;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.font.encoding.GlyphList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.font.encoding.Encoding;

final class PDTrueTypeFontEmbedder extends TrueTypeEmbedder
{
    private final Encoding fontEncoding;
    
    PDTrueTypeFontEmbedder(final PDDocument document, final COSDictionary dict, final TrueTypeFont ttf, final Encoding encoding) throws IOException {
        super(document, dict, ttf, false);
        dict.setItem(COSName.SUBTYPE, COSName.TRUE_TYPE);
        final GlyphList glyphList = GlyphList.getAdobeGlyphList();
        this.fontEncoding = encoding;
        dict.setItem(COSName.ENCODING, encoding.getCOSObject());
        this.fontDescriptor.setSymbolic(false);
        this.fontDescriptor.setNonSymbolic(true);
        dict.setItem(COSName.FONT_DESC, this.fontDescriptor);
        this.setWidths(dict, glyphList);
    }
    
    private void setWidths(final COSDictionary font, final GlyphList glyphList) throws IOException {
        final float scaling = 1000.0f / this.ttf.getHeader().getUnitsPerEm();
        final HorizontalMetricsTable hmtx = this.ttf.getHorizontalMetrics();
        final Map<Integer, String> codeToName = this.getFontEncoding().getCodeToNameMap();
        final int firstChar = Collections.min((Collection<? extends Integer>)codeToName.keySet());
        final int lastChar = Collections.max((Collection<? extends Integer>)codeToName.keySet());
        final List<Integer> widths = new ArrayList<Integer>(lastChar - firstChar + 1);
        for (int i = 0; i < lastChar - firstChar + 1; ++i) {
            widths.add(0);
        }
        for (final Map.Entry<Integer, String> entry : codeToName.entrySet()) {
            final int code = entry.getKey();
            final String name = entry.getValue();
            if (code >= firstChar && code <= lastChar) {
                final String uni = glyphList.toUnicode(name);
                final int charCode = uni.codePointAt(0);
                final int gid = this.cmapLookup.getGlyphId(charCode);
                widths.set(entry.getKey() - firstChar, Math.round(hmtx.getAdvanceWidth(gid) * scaling));
            }
        }
        font.setInt(COSName.FIRST_CHAR, firstChar);
        font.setInt(COSName.LAST_CHAR, lastChar);
        font.setItem(COSName.WIDTHS, COSArrayList.converterToCOSArray(widths));
    }
    
    public Encoding getFontEncoding() {
        return this.fontEncoding;
    }
    
    @Override
    protected void buildSubset(final InputStream ttfSubset, final String tag, final Map<Integer, Integer> gidToCid) throws IOException {
        throw new UnsupportedOperationException();
    }
}
