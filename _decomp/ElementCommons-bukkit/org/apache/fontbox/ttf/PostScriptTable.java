// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PostScriptTable extends TTFTable
{
    private static final Log LOG;
    private float formatType;
    private float italicAngle;
    private short underlinePosition;
    private short underlineThickness;
    private long isFixedPitch;
    private long minMemType42;
    private long maxMemType42;
    private long mimMemType1;
    private long maxMemType1;
    private String[] glyphNames;
    public static final String TAG = "post";
    
    PostScriptTable(final TrueTypeFont font) {
        super(font);
        this.glyphNames = null;
    }
    
    @Override
    void read(final TrueTypeFont ttf, final TTFDataStream data) throws IOException {
        this.formatType = data.read32Fixed();
        this.italicAngle = data.read32Fixed();
        this.underlinePosition = data.readSignedShort();
        this.underlineThickness = data.readSignedShort();
        this.isFixedPitch = data.readUnsignedInt();
        this.minMemType42 = data.readUnsignedInt();
        this.maxMemType42 = data.readUnsignedInt();
        this.mimMemType1 = data.readUnsignedInt();
        this.maxMemType1 = data.readUnsignedInt();
        if (this.formatType == 1.0f) {
            this.glyphNames = new String[258];
            System.arraycopy(WGL4Names.MAC_GLYPH_NAMES, 0, this.glyphNames, 0, 258);
        }
        else if (this.formatType == 2.0f) {
            final int numGlyphs = data.readUnsignedShort();
            final int[] glyphNameIndex = new int[numGlyphs];
            this.glyphNames = new String[numGlyphs];
            int maxIndex = Integer.MIN_VALUE;
            for (int i = 0; i < numGlyphs; ++i) {
                final int index = data.readUnsignedShort();
                if ((glyphNameIndex[i] = index) <= 32767) {
                    maxIndex = Math.max(maxIndex, index);
                }
            }
            String[] nameArray = null;
            if (maxIndex >= 258) {
                nameArray = new String[maxIndex - 258 + 1];
                for (int j = 0; j < maxIndex - 258 + 1; ++j) {
                    final int numberOfChars = data.readUnsignedByte();
                    try {
                        nameArray[j] = data.readString(numberOfChars);
                    }
                    catch (final IOException ex) {
                        PostScriptTable.LOG.warn("Error reading names in PostScript table at entry " + j + " of " + nameArray.length + ", setting remaining entries to .notdef", ex);
                        for (int k = j; k < nameArray.length; ++k) {
                            nameArray[k] = ".notdef";
                        }
                        break;
                    }
                }
            }
            for (int j = 0; j < numGlyphs; ++j) {
                final int index2 = glyphNameIndex[j];
                if (index2 >= 0 && index2 < 258) {
                    this.glyphNames[j] = WGL4Names.MAC_GLYPH_NAMES[index2];
                }
                else if (index2 >= 258 && index2 <= 32767) {
                    this.glyphNames[j] = nameArray[index2 - 258];
                }
                else {
                    this.glyphNames[j] = ".undefined";
                }
            }
        }
        else if (this.formatType == 2.5f) {
            final int[] glyphNameIndex2 = new int[ttf.getNumberOfGlyphs()];
            for (int l = 0; l < glyphNameIndex2.length; ++l) {
                final int offset = data.readSignedByte();
                glyphNameIndex2[l] = l + 1 + offset;
            }
            this.glyphNames = new String[glyphNameIndex2.length];
            for (int l = 0; l < this.glyphNames.length; ++l) {
                final int index3 = glyphNameIndex2[l];
                if (index3 >= 0 && index3 < 258) {
                    final String name = WGL4Names.MAC_GLYPH_NAMES[index3];
                    if (name != null) {
                        this.glyphNames[l] = name;
                    }
                }
                else {
                    PostScriptTable.LOG.debug("incorrect glyph name index " + index3 + ", valid numbers 0.." + 258);
                }
            }
        }
        else if (this.formatType == 3.0f) {
            PostScriptTable.LOG.debug("No PostScript name information is provided for the font " + this.font.getName());
        }
        this.initialized = true;
    }
    
    public float getFormatType() {
        return this.formatType;
    }
    
    public void setFormatType(final float formatTypeValue) {
        this.formatType = formatTypeValue;
    }
    
    public long getIsFixedPitch() {
        return this.isFixedPitch;
    }
    
    public void setIsFixedPitch(final long isFixedPitchValue) {
        this.isFixedPitch = isFixedPitchValue;
    }
    
    public float getItalicAngle() {
        return this.italicAngle;
    }
    
    public void setItalicAngle(final float italicAngleValue) {
        this.italicAngle = italicAngleValue;
    }
    
    public long getMaxMemType1() {
        return this.maxMemType1;
    }
    
    public void setMaxMemType1(final long maxMemType1Value) {
        this.maxMemType1 = maxMemType1Value;
    }
    
    public long getMaxMemType42() {
        return this.maxMemType42;
    }
    
    public void setMaxMemType42(final long maxMemType42Value) {
        this.maxMemType42 = maxMemType42Value;
    }
    
    public long getMinMemType1() {
        return this.mimMemType1;
    }
    
    public void setMimMemType1(final long mimMemType1Value) {
        this.mimMemType1 = mimMemType1Value;
    }
    
    public long getMinMemType42() {
        return this.minMemType42;
    }
    
    public void setMinMemType42(final long minMemType42Value) {
        this.minMemType42 = minMemType42Value;
    }
    
    public short getUnderlinePosition() {
        return this.underlinePosition;
    }
    
    public void setUnderlinePosition(final short underlinePositionValue) {
        this.underlinePosition = underlinePositionValue;
    }
    
    public short getUnderlineThickness() {
        return this.underlineThickness;
    }
    
    public void setUnderlineThickness(final short underlineThicknessValue) {
        this.underlineThickness = underlineThicknessValue;
    }
    
    public String[] getGlyphNames() {
        return this.glyphNames;
    }
    
    public void setGlyphNames(final String[] glyphNamesValue) {
        this.glyphNames = glyphNamesValue;
    }
    
    public String getName(final int gid) {
        if (gid < 0 || this.glyphNames == null || gid >= this.glyphNames.length) {
            return null;
        }
        return this.glyphNames[gid];
    }
    
    static {
        LOG = LogFactory.getLog(PostScriptTable.class);
    }
}
