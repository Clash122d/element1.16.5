// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.fontbox.ttf.GlyphData;
import org.apache.fontbox.ttf.HorizontalMetricsTable;
import org.apache.fontbox.ttf.GlyphTable;
import org.apache.fontbox.ttf.VerticalMetricsTable;
import org.apache.fontbox.ttf.VerticalHeaderTable;
import java.util.Set;
import org.apache.pdfbox.cos.COSInteger;
import java.util.TreeSet;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.PDStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.HashMap;
import java.io.InputStream;
import java.io.IOException;
import java.util.Map;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class PDCIDFontType2Embedder extends TrueTypeEmbedder
{
    private static final Log LOG;
    private final PDDocument document;
    private final PDType0Font parent;
    private final COSDictionary dict;
    private final COSDictionary cidFont;
    private final boolean vertical;
    
    PDCIDFontType2Embedder(final PDDocument document, final COSDictionary dict, final TrueTypeFont ttf, final boolean embedSubset, final PDType0Font parent, final boolean vertical) throws IOException {
        super(document, dict, ttf, embedSubset);
        this.document = document;
        this.dict = dict;
        this.parent = parent;
        this.vertical = vertical;
        dict.setItem(COSName.SUBTYPE, COSName.TYPE0);
        dict.setName(COSName.BASE_FONT, this.fontDescriptor.getFontName());
        dict.setItem(COSName.ENCODING, vertical ? COSName.IDENTITY_V : COSName.IDENTITY_H);
        this.cidFont = this.createCIDFont();
        final COSArray descendantFonts = new COSArray();
        descendantFonts.add(this.cidFont);
        dict.setItem(COSName.DESCENDANT_FONTS, descendantFonts);
        if (!embedSubset) {
            this.buildToUnicodeCMap(null);
        }
    }
    
    @Override
    protected void buildSubset(final InputStream ttfSubset, final String tag, final Map<Integer, Integer> gidToCid) throws IOException {
        final Map<Integer, Integer> cidToGid = new HashMap<Integer, Integer>(gidToCid.size());
        for (final Map.Entry<Integer, Integer> entry : gidToCid.entrySet()) {
            final int newGID = entry.getKey();
            final int oldGID = entry.getValue();
            cidToGid.put(oldGID, newGID);
        }
        this.buildToUnicodeCMap(gidToCid);
        if (this.vertical) {
            this.buildVerticalMetrics(cidToGid);
        }
        this.buildFontFile2(ttfSubset);
        this.addNameTag(tag);
        this.buildWidths(cidToGid);
        this.buildCIDToGIDMap(cidToGid);
        this.buildCIDSet(cidToGid);
    }
    
    private void buildToUnicodeCMap(final Map<Integer, Integer> newGIDToOldCID) throws IOException {
        final ToUnicodeWriter toUniWriter = new ToUnicodeWriter();
        boolean hasSurrogates = false;
        for (int gid = 1, max = this.ttf.getMaximumProfile().getNumGlyphs(); gid <= max; ++gid) {
            int cid;
            if (newGIDToOldCID != null) {
                if (!newGIDToOldCID.containsKey(gid)) {
                    continue;
                }
                cid = newGIDToOldCID.get(gid);
            }
            else {
                cid = gid;
            }
            final List<Integer> codes = this.cmapLookup.getCharCodes(cid);
            if (codes != null) {
                final int codePoint = codes.get(0);
                if (codePoint > 65535) {
                    hasSurrogates = true;
                }
                toUniWriter.add(cid, new String(new int[] { codePoint }, 0, 1));
            }
        }
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        toUniWriter.writeTo(out);
        final InputStream cMapStream = new ByteArrayInputStream(out.toByteArray());
        final PDStream stream = new PDStream(this.document, cMapStream, COSName.FLATE_DECODE);
        if (hasSurrogates) {
            final float version = this.document.getVersion();
            if (version < 1.5) {
                this.document.setVersion(1.5f);
            }
        }
        this.dict.setItem(COSName.TO_UNICODE, stream);
    }
    
    private COSDictionary toCIDSystemInfo(final String registry, final String ordering, final int supplement) {
        final COSDictionary info = new COSDictionary();
        info.setString(COSName.REGISTRY, registry);
        info.setString(COSName.ORDERING, ordering);
        info.setInt(COSName.SUPPLEMENT, supplement);
        return info;
    }
    
    private COSDictionary createCIDFont() throws IOException {
        final COSDictionary cidFont = new COSDictionary();
        cidFont.setItem(COSName.TYPE, COSName.FONT);
        cidFont.setItem(COSName.SUBTYPE, COSName.CID_FONT_TYPE2);
        cidFont.setName(COSName.BASE_FONT, this.fontDescriptor.getFontName());
        final COSDictionary info = this.toCIDSystemInfo("Adobe", "Identity", 0);
        cidFont.setItem(COSName.CIDSYSTEMINFO, info);
        cidFont.setItem(COSName.FONT_DESC, this.fontDescriptor.getCOSObject());
        this.buildWidths(cidFont);
        if (this.vertical) {
            this.buildVerticalMetrics(cidFont);
        }
        cidFont.setItem(COSName.CID_TO_GID_MAP, COSName.IDENTITY);
        return cidFont;
    }
    
    private void addNameTag(final String tag) {
        final String name = this.fontDescriptor.getFontName();
        final String newName = tag + name;
        this.dict.setName(COSName.BASE_FONT, newName);
        this.fontDescriptor.setFontName(newName);
        this.cidFont.setName(COSName.BASE_FONT, newName);
    }
    
    private void buildCIDToGIDMap(final Map<Integer, Integer> cidToGid) throws IOException {
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (int cidMax = Collections.max((Collection<? extends Integer>)cidToGid.keySet()), i = 0; i <= cidMax; ++i) {
            int gid;
            if (cidToGid.containsKey(i)) {
                gid = cidToGid.get(i);
            }
            else {
                gid = 0;
            }
            out.write(new byte[] { (byte)(gid >> 8 & 0xFF), (byte)(gid & 0xFF) });
        }
        final InputStream input = new ByteArrayInputStream(out.toByteArray());
        final PDStream stream = new PDStream(this.document, input, COSName.FLATE_DECODE);
        this.cidFont.setItem(COSName.CID_TO_GID_MAP, stream);
    }
    
    private void buildCIDSet(final Map<Integer, Integer> cidToGid) throws IOException {
        final int cidMax = Collections.max((Collection<? extends Integer>)cidToGid.keySet());
        final byte[] bytes = new byte[cidMax / 8 + 1];
        for (int cid = 0; cid <= cidMax; ++cid) {
            final int mask = 1 << 7 - cid % 8;
            final byte[] array = bytes;
            final int n = cid / 8;
            array[n] |= (byte)mask;
        }
        final InputStream input = new ByteArrayInputStream(bytes);
        final PDStream stream = new PDStream(this.document, input, COSName.FLATE_DECODE);
        this.fontDescriptor.setCIDSet(stream);
    }
    
    private void buildWidths(final Map<Integer, Integer> cidToGid) throws IOException {
        final float scaling = 1000.0f / this.ttf.getHeader().getUnitsPerEm();
        final COSArray widths = new COSArray();
        COSArray ws = new COSArray();
        int prev = Integer.MIN_VALUE;
        final Set<Integer> keys = new TreeSet<Integer>(cidToGid.keySet());
        for (final int cid : keys) {
            final int gid = cidToGid.get(cid);
            final long width = Math.round(this.ttf.getHorizontalMetrics().getAdvanceWidth(gid) * scaling);
            if (width == 1000L) {
                continue;
            }
            if (prev != cid - 1) {
                ws = new COSArray();
                widths.add(COSInteger.get(cid));
                widths.add(ws);
            }
            ws.add(COSInteger.get(width));
            prev = cid;
        }
        this.cidFont.setItem(COSName.W, widths);
    }
    
    private boolean buildVerticalHeader(final COSDictionary cidFont) throws IOException {
        final VerticalHeaderTable vhea = this.ttf.getVerticalHeader();
        if (vhea == null) {
            PDCIDFontType2Embedder.LOG.warn("Font to be subset is set to vertical, but has no 'vhea' table");
            return false;
        }
        final float scaling = 1000.0f / this.ttf.getHeader().getUnitsPerEm();
        final long v = Math.round(vhea.getAscender() * scaling);
        final long w1 = Math.round(-vhea.getAdvanceHeightMax() * scaling);
        if (v != 880L || w1 != -1000L) {
            final COSArray cosDw2 = new COSArray();
            cosDw2.add(COSInteger.get(v));
            cosDw2.add(COSInteger.get(w1));
            cidFont.setItem(COSName.DW2, cosDw2);
        }
        return true;
    }
    
    private void buildVerticalMetrics(final Map<Integer, Integer> cidToGid) throws IOException {
        if (!this.buildVerticalHeader(this.cidFont)) {
            return;
        }
        final float scaling = 1000.0f / this.ttf.getHeader().getUnitsPerEm();
        final VerticalHeaderTable vhea = this.ttf.getVerticalHeader();
        final VerticalMetricsTable vmtx = this.ttf.getVerticalMetrics();
        final GlyphTable glyf = this.ttf.getGlyph();
        final HorizontalMetricsTable hmtx = this.ttf.getHorizontalMetrics();
        final long v_y = Math.round(vhea.getAscender() * scaling);
        final long w1 = Math.round(-vhea.getAdvanceHeightMax() * scaling);
        final COSArray heights = new COSArray();
        COSArray w2 = new COSArray();
        int prev = Integer.MIN_VALUE;
        final Set<Integer> keys = new TreeSet<Integer>(cidToGid.keySet());
        for (final int cid : keys) {
            final GlyphData glyph = glyf.getGlyph(cid);
            if (glyph == null) {
                continue;
            }
            final long height = Math.round((glyph.getYMaximum() + vmtx.getTopSideBearing(cid)) * scaling);
            final long advance = Math.round(-vmtx.getAdvanceHeight(cid) * scaling);
            if (height == v_y && advance == w1) {
                continue;
            }
            if (prev != cid - 1) {
                w2 = new COSArray();
                heights.add(COSInteger.get(cid));
                heights.add(w2);
            }
            w2.add(COSInteger.get(advance));
            final long width = Math.round(hmtx.getAdvanceWidth(cid) * scaling);
            w2.add(COSInteger.get(width / 2L));
            w2.add(COSInteger.get(height));
            prev = cid;
        }
        this.cidFont.setItem(COSName.W2, heights);
    }
    
    private void buildWidths(final COSDictionary cidFont) throws IOException {
        final int cidMax = this.ttf.getNumberOfGlyphs();
        final int[] gidwidths = new int[cidMax * 2];
        for (int cid = 0; cid < cidMax; ++cid) {
            gidwidths[cid * 2] = cid;
            gidwidths[cid * 2 + 1] = this.ttf.getHorizontalMetrics().getAdvanceWidth(cid);
        }
        cidFont.setItem(COSName.W, this.getWidths(gidwidths));
    }
    
    private COSArray getWidths(final int[] widths) throws IOException {
        if (widths.length == 0) {
            throw new IllegalArgumentException("length of widths must be > 0");
        }
        final float scaling = 1000.0f / this.ttf.getHeader().getUnitsPerEm();
        long lastCid = widths[0];
        long lastValue = Math.round(widths[1] * scaling);
        COSArray inner = new COSArray();
        final COSArray outer = new COSArray();
        outer.add(COSInteger.get(lastCid));
        State state = State.FIRST;
        for (int i = 2; i < widths.length; i += 2) {
            final long cid = widths[i];
            final long value = Math.round(widths[i + 1] * scaling);
            switch (state) {
                case FIRST: {
                    if (cid == lastCid + 1L && value == lastValue) {
                        state = State.SERIAL;
                        break;
                    }
                    if (cid == lastCid + 1L) {
                        state = State.BRACKET;
                        inner = new COSArray();
                        inner.add(COSInteger.get(lastValue));
                        break;
                    }
                    inner = new COSArray();
                    inner.add(COSInteger.get(lastValue));
                    outer.add(inner);
                    outer.add(COSInteger.get(cid));
                    break;
                }
                case BRACKET: {
                    if (cid == lastCid + 1L && value == lastValue) {
                        state = State.SERIAL;
                        outer.add(inner);
                        outer.add(COSInteger.get(lastCid));
                        break;
                    }
                    if (cid == lastCid + 1L) {
                        inner.add(COSInteger.get(lastValue));
                        break;
                    }
                    state = State.FIRST;
                    inner.add(COSInteger.get(lastValue));
                    outer.add(inner);
                    outer.add(COSInteger.get(cid));
                    break;
                }
                case SERIAL: {
                    if (cid != lastCid + 1L || value != lastValue) {
                        outer.add(COSInteger.get(lastCid));
                        outer.add(COSInteger.get(lastValue));
                        outer.add(COSInteger.get(cid));
                        state = State.FIRST;
                        break;
                    }
                    break;
                }
            }
            lastValue = value;
            lastCid = cid;
        }
        switch (state) {
            case FIRST: {
                inner = new COSArray();
                inner.add(COSInteger.get(lastValue));
                outer.add(inner);
                break;
            }
            case BRACKET: {
                inner.add(COSInteger.get(lastValue));
                outer.add(inner);
                break;
            }
            case SERIAL: {
                outer.add(COSInteger.get(lastCid));
                outer.add(COSInteger.get(lastValue));
                break;
            }
        }
        return outer;
    }
    
    private void buildVerticalMetrics(final COSDictionary cidFont) throws IOException {
        if (!this.buildVerticalHeader(cidFont)) {
            return;
        }
        final int cidMax = this.ttf.getNumberOfGlyphs();
        final int[] gidMetrics = new int[cidMax * 4];
        for (int cid = 0; cid < cidMax; ++cid) {
            final GlyphData glyph = this.ttf.getGlyph().getGlyph(cid);
            if (glyph == null) {
                gidMetrics[cid * 4] = Integer.MIN_VALUE;
            }
            else {
                gidMetrics[cid * 4] = cid;
                gidMetrics[cid * 4 + 1] = this.ttf.getVerticalMetrics().getAdvanceHeight(cid);
                gidMetrics[cid * 4 + 2] = this.ttf.getHorizontalMetrics().getAdvanceWidth(cid);
                gidMetrics[cid * 4 + 3] = glyph.getYMaximum() + this.ttf.getVerticalMetrics().getTopSideBearing(cid);
            }
        }
        cidFont.setItem(COSName.W2, this.getVerticalMetrics(gidMetrics));
    }
    
    private COSArray getVerticalMetrics(final int[] values) throws IOException {
        if (values.length == 0) {
            throw new IllegalArgumentException("length of values must be > 0");
        }
        final float scaling = 1000.0f / this.ttf.getHeader().getUnitsPerEm();
        long lastCid = values[0];
        long lastW1Value = Math.round(-values[1] * scaling);
        long lastVxValue = Math.round(values[2] * scaling / 2.0f);
        long lastVyValue = Math.round(values[3] * scaling);
        COSArray inner = new COSArray();
        final COSArray outer = new COSArray();
        outer.add(COSInteger.get(lastCid));
        State state = State.FIRST;
        for (int i = 4; i < values.length; i += 4) {
            final long cid = values[i];
            if (cid != -2147483648L) {
                final long w1Value = Math.round(-values[i + 1] * scaling);
                final long vxValue = Math.round(values[i + 2] * scaling / 2.0f);
                final long vyValue = Math.round(values[i + 3] * scaling);
                switch (state) {
                    case FIRST: {
                        if (cid == lastCid + 1L && w1Value == lastW1Value && vxValue == lastVxValue && vyValue == lastVyValue) {
                            state = State.SERIAL;
                            break;
                        }
                        if (cid == lastCid + 1L) {
                            state = State.BRACKET;
                            inner = new COSArray();
                            inner.add(COSInteger.get(lastW1Value));
                            inner.add(COSInteger.get(lastVxValue));
                            inner.add(COSInteger.get(lastVyValue));
                            break;
                        }
                        inner = new COSArray();
                        inner.add(COSInteger.get(lastW1Value));
                        inner.add(COSInteger.get(lastVxValue));
                        inner.add(COSInteger.get(lastVyValue));
                        outer.add(inner);
                        outer.add(COSInteger.get(cid));
                        break;
                    }
                    case BRACKET: {
                        if (cid == lastCid + 1L && w1Value == lastW1Value && vxValue == lastVxValue && vyValue == lastVyValue) {
                            state = State.SERIAL;
                            outer.add(inner);
                            outer.add(COSInteger.get(lastCid));
                            break;
                        }
                        if (cid == lastCid + 1L) {
                            inner.add(COSInteger.get(lastW1Value));
                            inner.add(COSInteger.get(lastVxValue));
                            inner.add(COSInteger.get(lastVyValue));
                            break;
                        }
                        state = State.FIRST;
                        inner.add(COSInteger.get(lastW1Value));
                        inner.add(COSInteger.get(lastVxValue));
                        inner.add(COSInteger.get(lastVyValue));
                        outer.add(inner);
                        outer.add(COSInteger.get(cid));
                        break;
                    }
                    case SERIAL: {
                        if (cid != lastCid + 1L || w1Value != lastW1Value || vxValue != lastVxValue || vyValue != lastVyValue) {
                            outer.add(COSInteger.get(lastCid));
                            outer.add(COSInteger.get(lastW1Value));
                            outer.add(COSInteger.get(lastVxValue));
                            outer.add(COSInteger.get(lastVyValue));
                            outer.add(COSInteger.get(cid));
                            state = State.FIRST;
                            break;
                        }
                        break;
                    }
                }
                lastW1Value = w1Value;
                lastVxValue = vxValue;
                lastVyValue = vyValue;
                lastCid = cid;
            }
        }
        switch (state) {
            case FIRST: {
                inner = new COSArray();
                inner.add(COSInteger.get(lastW1Value));
                inner.add(COSInteger.get(lastVxValue));
                inner.add(COSInteger.get(lastVyValue));
                outer.add(inner);
                break;
            }
            case BRACKET: {
                inner.add(COSInteger.get(lastW1Value));
                inner.add(COSInteger.get(lastVxValue));
                inner.add(COSInteger.get(lastVyValue));
                outer.add(inner);
                break;
            }
            case SERIAL: {
                outer.add(COSInteger.get(lastCid));
                outer.add(COSInteger.get(lastW1Value));
                outer.add(COSInteger.get(lastVxValue));
                outer.add(COSInteger.get(lastVyValue));
                break;
            }
        }
        return outer;
    }
    
    public PDCIDFont getCIDFont() throws IOException {
        return new PDCIDFontType2(this.cidFont, this.parent, this.ttf);
    }
    
    static {
        LOG = LogFactory.getLog(PDCIDFontType2Embedder.class);
    }
    
    enum State
    {
        FIRST, 
        BRACKET, 
        SERIAL;
    }
}
