// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.InputStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSStream;
import java.util.Iterator;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.util.HashMap;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.util.Vector;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class PDCIDFont implements COSObjectable, PDFontLike, PDVectorFont
{
    private static final Log LOG;
    protected final PDType0Font parent;
    private Map<Integer, Float> widths;
    private float defaultWidth;
    private float averageWidth;
    private final Map<Integer, Float> verticalDisplacementY;
    private final Map<Integer, Vector> positionVectors;
    private float[] dw2;
    protected final COSDictionary dict;
    private PDFontDescriptor fontDescriptor;
    
    PDCIDFont(final COSDictionary fontDictionary, final PDType0Font parent) {
        this.verticalDisplacementY = new HashMap<Integer, Float>();
        this.positionVectors = new HashMap<Integer, Vector>();
        this.dw2 = new float[] { 880.0f, -1000.0f };
        this.dict = fontDictionary;
        this.parent = parent;
        this.readWidths();
        this.readVerticalDisplacements();
    }
    
    private void readWidths() {
        this.widths = new HashMap<Integer, Float>();
        final COSBase wBase = this.dict.getDictionaryObject(COSName.W);
        if (wBase instanceof COSArray) {
            final COSArray wArray = (COSArray)wBase;
            final int size = wArray.size();
            int counter = 0;
            while (counter < size) {
                final COSBase firstCodeBase = wArray.getObject(counter++);
                if (!(firstCodeBase instanceof COSNumber)) {
                    PDCIDFont.LOG.warn("Expected a number array member, got " + firstCodeBase);
                }
                else {
                    final COSNumber firstCode = (COSNumber)firstCodeBase;
                    final COSBase next = wArray.getObject(counter++);
                    if (next instanceof COSArray) {
                        final COSArray array = (COSArray)next;
                        final int startRange = firstCode.intValue();
                        for (int arraySize = array.size(), i = 0; i < arraySize; ++i) {
                            final COSBase widthBase = array.getObject(i);
                            if (widthBase instanceof COSNumber) {
                                final COSNumber width = (COSNumber)widthBase;
                                this.widths.put(startRange + i, width.floatValue());
                            }
                            else {
                                PDCIDFont.LOG.warn("Expected a number array member, got " + widthBase);
                            }
                        }
                    }
                    else {
                        final COSBase secondCodeBase = next;
                        final COSBase rangeWidthBase = wArray.getObject(counter++);
                        if (!(secondCodeBase instanceof COSNumber) || !(rangeWidthBase instanceof COSNumber)) {
                            PDCIDFont.LOG.warn("Expected two numbers, got " + secondCodeBase + " and " + rangeWidthBase);
                        }
                        else {
                            final COSNumber secondCode = (COSNumber)secondCodeBase;
                            final COSNumber rangeWidth = (COSNumber)rangeWidthBase;
                            final int startRange2 = firstCode.intValue();
                            final int endRange = secondCode.intValue();
                            final float width2 = rangeWidth.floatValue();
                            for (int j = startRange2; j <= endRange; ++j) {
                                this.widths.put(j, width2);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void readVerticalDisplacements() {
        final COSBase dw2Base = this.dict.getDictionaryObject(COSName.DW2);
        if (dw2Base instanceof COSArray) {
            final COSArray dw2Array = (COSArray)dw2Base;
            final COSBase base0 = dw2Array.getObject(0);
            final COSBase base2 = dw2Array.getObject(1);
            if (base0 instanceof COSNumber && base2 instanceof COSNumber) {
                this.dw2[0] = ((COSNumber)base0).floatValue();
                this.dw2[1] = ((COSNumber)base2).floatValue();
            }
        }
        final COSBase w2Base = this.dict.getDictionaryObject(COSName.W2);
        if (w2Base instanceof COSArray) {
            final COSArray w2Array = (COSArray)w2Base;
            for (int i = 0; i < w2Array.size(); ++i) {
                final COSNumber c = (COSNumber)w2Array.getObject(i);
                final COSBase next = w2Array.getObject(++i);
                if (next instanceof COSArray) {
                    final COSArray array = (COSArray)next;
                    for (int j = 0; j < array.size(); ++j) {
                        final int cid = c.intValue() + j / 3;
                        final COSNumber w1y = (COSNumber)array.getObject(j);
                        final COSNumber v1x = (COSNumber)array.getObject(++j);
                        final COSNumber v1y = (COSNumber)array.getObject(++j);
                        this.verticalDisplacementY.put(cid, w1y.floatValue());
                        this.positionVectors.put(cid, new Vector(v1x.floatValue(), v1y.floatValue()));
                    }
                }
                else {
                    final int first = c.intValue();
                    final int last = ((COSNumber)next).intValue();
                    final COSNumber w1y2 = (COSNumber)w2Array.getObject(++i);
                    final COSNumber v1x2 = (COSNumber)w2Array.getObject(++i);
                    final COSNumber v1y2 = (COSNumber)w2Array.getObject(++i);
                    for (int cid2 = first; cid2 <= last; ++cid2) {
                        this.verticalDisplacementY.put(cid2, w1y2.floatValue());
                        this.positionVectors.put(cid2, new Vector(v1x2.floatValue(), v1y2.floatValue()));
                    }
                }
            }
        }
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dict;
    }
    
    public String getBaseFont() {
        return this.dict.getNameAsString(COSName.BASE_FONT);
    }
    
    @Override
    public String getName() {
        return this.getBaseFont();
    }
    
    @Override
    public PDFontDescriptor getFontDescriptor() {
        if (this.fontDescriptor == null) {
            final COSDictionary fd = (COSDictionary)this.dict.getDictionaryObject(COSName.FONT_DESC);
            if (fd != null) {
                this.fontDescriptor = new PDFontDescriptor(fd);
            }
        }
        return this.fontDescriptor;
    }
    
    public final PDType0Font getParent() {
        return this.parent;
    }
    
    private float getDefaultWidth() {
        if (this.defaultWidth == 0.0f) {
            final COSBase base = this.dict.getDictionaryObject(COSName.DW);
            if (base instanceof COSNumber) {
                this.defaultWidth = ((COSNumber)base).floatValue();
            }
            else {
                this.defaultWidth = 1000.0f;
            }
        }
        return this.defaultWidth;
    }
    
    private Vector getDefaultPositionVector(final int cid) {
        return new Vector(this.getWidthForCID(cid) / 2.0f, this.dw2[0]);
    }
    
    private float getWidthForCID(final int cid) {
        Float width = this.widths.get(cid);
        if (width == null) {
            width = this.getDefaultWidth();
        }
        return width;
    }
    
    @Override
    public boolean hasExplicitWidth(final int code) throws IOException {
        return this.widths.get(this.codeToCID(code)) != null;
    }
    
    @Override
    public Vector getPositionVector(final int code) {
        final int cid = this.codeToCID(code);
        Vector v = this.positionVectors.get(cid);
        if (v == null) {
            v = this.getDefaultPositionVector(cid);
        }
        return v;
    }
    
    public float getVerticalDisplacementVectorY(final int code) {
        final int cid = this.codeToCID(code);
        Float w1y = this.verticalDisplacementY.get(cid);
        if (w1y == null) {
            w1y = this.dw2[1];
        }
        return w1y;
    }
    
    @Override
    public float getWidth(final int code) throws IOException {
        return this.getWidthForCID(this.codeToCID(code));
    }
    
    @Override
    public float getAverageFontWidth() {
        if (this.averageWidth == 0.0f) {
            float totalWidths = 0.0f;
            int characterCount = 0;
            if (this.widths != null) {
                for (final Float width : this.widths.values()) {
                    if (width > 0.0f) {
                        totalWidths += width;
                        ++characterCount;
                    }
                }
            }
            this.averageWidth = totalWidths / characterCount;
            if (this.averageWidth <= 0.0f || Float.isNaN(this.averageWidth)) {
                this.averageWidth = this.getDefaultWidth();
            }
        }
        return this.averageWidth;
    }
    
    public PDCIDSystemInfo getCIDSystemInfo() {
        final COSBase base = this.dict.getDictionaryObject(COSName.CIDSYSTEMINFO);
        if (base instanceof COSDictionary) {
            return new PDCIDSystemInfo((COSDictionary)base);
        }
        return null;
    }
    
    public abstract int codeToCID(final int p0);
    
    public abstract int codeToGID(final int p0) throws IOException;
    
    protected abstract byte[] encode(final int p0) throws IOException;
    
    final int[] readCIDToGIDMap() throws IOException {
        int[] cid2gid = null;
        final COSBase map = this.dict.getDictionaryObject(COSName.CID_TO_GID_MAP);
        if (map instanceof COSStream) {
            final COSStream stream = (COSStream)map;
            final InputStream is = stream.createInputStream();
            final byte[] mapAsBytes = IOUtils.toByteArray(is);
            IOUtils.closeQuietly(is);
            final int numberOfInts = mapAsBytes.length / 2;
            cid2gid = new int[numberOfInts];
            int offset = 0;
            for (int index = 0; index < numberOfInts; ++index) {
                final int gid = (mapAsBytes[offset] & 0xFF) << 8 | (mapAsBytes[offset + 1] & 0xFF);
                cid2gid[index] = gid;
                offset += 2;
            }
        }
        return cid2gid;
    }
    
    static {
        LOG = LogFactory.getLog(PDCIDFont.class);
    }
}
