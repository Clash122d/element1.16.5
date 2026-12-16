// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.type1;

import org.apache.fontbox.util.BoundingBox;
import org.apache.fontbox.cff.Type1CharStringParser;
import java.awt.geom.GeneralPath;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.io.IOException;
import org.apache.fontbox.pfb.PfbParser;
import java.io.InputStream;
import org.apache.fontbox.cff.Type1CharString;
import java.util.Map;
import java.util.List;
import org.apache.fontbox.encoding.Encoding;
import org.apache.fontbox.FontBoxFont;
import org.apache.fontbox.EncodedFont;

public final class Type1Font implements Type1CharStringReader, EncodedFont, FontBoxFont
{
    String fontName;
    Encoding encoding;
    int paintType;
    int fontType;
    List<Number> fontMatrix;
    List<Number> fontBBox;
    int uniqueID;
    float strokeWidth;
    String fontID;
    String version;
    String notice;
    String fullName;
    String familyName;
    String weight;
    float italicAngle;
    boolean isFixedPitch;
    float underlinePosition;
    float underlineThickness;
    List<Number> blueValues;
    List<Number> otherBlues;
    List<Number> familyBlues;
    List<Number> familyOtherBlues;
    float blueScale;
    int blueShift;
    int blueFuzz;
    List<Number> stdHW;
    List<Number> stdVW;
    List<Number> stemSnapH;
    List<Number> stemSnapV;
    boolean forceBold;
    int languageGroup;
    final List<byte[]> subrs;
    final Map<String, byte[]> charstrings;
    private final Map<String, Type1CharString> charStringCache;
    private final byte[] segment1;
    private final byte[] segment2;
    
    public static Type1Font createWithPFB(final InputStream pfbStream) throws IOException {
        final PfbParser pfb = new PfbParser(pfbStream);
        final Type1Parser parser = new Type1Parser();
        return parser.parse(pfb.getSegment1(), pfb.getSegment2());
    }
    
    public static Type1Font createWithPFB(final byte[] pfbBytes) throws IOException {
        final PfbParser pfb = new PfbParser(pfbBytes);
        final Type1Parser parser = new Type1Parser();
        return parser.parse(pfb.getSegment1(), pfb.getSegment2());
    }
    
    public static Type1Font createWithSegments(final byte[] segment1, final byte[] segment2) throws IOException {
        final Type1Parser parser = new Type1Parser();
        return parser.parse(segment1, segment2);
    }
    
    Type1Font(final byte[] segment1, final byte[] segment2) {
        this.fontName = "";
        this.encoding = null;
        this.fontMatrix = new ArrayList<Number>();
        this.fontBBox = new ArrayList<Number>();
        this.fontID = "";
        this.version = "";
        this.notice = "";
        this.fullName = "";
        this.familyName = "";
        this.weight = "";
        this.blueValues = new ArrayList<Number>();
        this.otherBlues = new ArrayList<Number>();
        this.familyBlues = new ArrayList<Number>();
        this.familyOtherBlues = new ArrayList<Number>();
        this.stdHW = new ArrayList<Number>();
        this.stdVW = new ArrayList<Number>();
        this.stemSnapH = new ArrayList<Number>();
        this.stemSnapV = new ArrayList<Number>();
        this.subrs = new ArrayList<byte[]>();
        this.charstrings = new LinkedHashMap<String, byte[]>();
        this.charStringCache = new ConcurrentHashMap<String, Type1CharString>();
        this.segment1 = segment1;
        this.segment2 = segment2;
    }
    
    public List<byte[]> getSubrsArray() {
        return Collections.unmodifiableList((List<? extends byte[]>)this.subrs);
    }
    
    public Map<String, byte[]> getCharStringsDict() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends byte[]>)this.charstrings);
    }
    
    @Override
    public String getName() {
        return this.fontName;
    }
    
    @Override
    public GeneralPath getPath(final String name) throws IOException {
        return this.getType1CharString(name).getPath();
    }
    
    @Override
    public float getWidth(final String name) throws IOException {
        return (float)this.getType1CharString(name).getWidth();
    }
    
    @Override
    public boolean hasGlyph(final String name) {
        return this.charstrings.get(name) != null;
    }
    
    @Override
    public Type1CharString getType1CharString(final String name) throws IOException {
        Type1CharString type1 = this.charStringCache.get(name);
        if (type1 == null) {
            byte[] bytes = this.charstrings.get(name);
            if (bytes == null) {
                bytes = this.charstrings.get(".notdef");
            }
            final Type1CharStringParser parser = new Type1CharStringParser(this.fontName, name);
            final List<Object> sequence = parser.parse(bytes, this.subrs);
            type1 = new Type1CharString(this, this.fontName, name, sequence);
            this.charStringCache.put(name, type1);
        }
        return type1;
    }
    
    public String getFontName() {
        return this.fontName;
    }
    
    @Override
    public Encoding getEncoding() {
        return this.encoding;
    }
    
    public int getPaintType() {
        return this.paintType;
    }
    
    public int getFontType() {
        return this.fontType;
    }
    
    @Override
    public List<Number> getFontMatrix() {
        return Collections.unmodifiableList((List<? extends Number>)this.fontMatrix);
    }
    
    @Override
    public BoundingBox getFontBBox() {
        return new BoundingBox(this.fontBBox);
    }
    
    public int getUniqueID() {
        return this.uniqueID;
    }
    
    public float getStrokeWidth() {
        return this.strokeWidth;
    }
    
    public String getFontID() {
        return this.fontID;
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public String getNotice() {
        return this.notice;
    }
    
    public String getFullName() {
        return this.fullName;
    }
    
    public String getFamilyName() {
        return this.familyName;
    }
    
    public String getWeight() {
        return this.weight;
    }
    
    public float getItalicAngle() {
        return this.italicAngle;
    }
    
    public boolean isFixedPitch() {
        return this.isFixedPitch;
    }
    
    public float getUnderlinePosition() {
        return this.underlinePosition;
    }
    
    public float getUnderlineThickness() {
        return this.underlineThickness;
    }
    
    public List<Number> getBlueValues() {
        return Collections.unmodifiableList((List<? extends Number>)this.blueValues);
    }
    
    public List<Number> getOtherBlues() {
        return Collections.unmodifiableList((List<? extends Number>)this.otherBlues);
    }
    
    public List<Number> getFamilyBlues() {
        return Collections.unmodifiableList((List<? extends Number>)this.familyBlues);
    }
    
    public List<Number> getFamilyOtherBlues() {
        return Collections.unmodifiableList((List<? extends Number>)this.familyOtherBlues);
    }
    
    public float getBlueScale() {
        return this.blueScale;
    }
    
    public int getBlueShift() {
        return this.blueShift;
    }
    
    public int getBlueFuzz() {
        return this.blueFuzz;
    }
    
    public List<Number> getStdHW() {
        return Collections.unmodifiableList((List<? extends Number>)this.stdHW);
    }
    
    public List<Number> getStdVW() {
        return Collections.unmodifiableList((List<? extends Number>)this.stdVW);
    }
    
    public List<Number> getStemSnapH() {
        return Collections.unmodifiableList((List<? extends Number>)this.stemSnapH);
    }
    
    public List<Number> getStemSnapV() {
        return Collections.unmodifiableList((List<? extends Number>)this.stemSnapV);
    }
    
    public boolean isForceBold() {
        return this.forceBold;
    }
    
    public int getLanguageGroup() {
        return this.languageGroup;
    }
    
    public byte[] getASCIISegment() {
        return this.segment1;
    }
    
    public byte[] getBinarySegment() {
        return this.segment2;
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + "[fontName=" + this.fontName + ", fullName=" + this.fullName + ", encoding=" + this.encoding + ", charStringsDict=" + this.charstrings + "]";
    }
}
