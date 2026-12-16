// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.usermodel;

import org.openxmlformats.schemas.drawingml.x2006.main.CTFontCollection;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontScheme;
import org.apache.poi.common.usermodel.fonts.FontCharset;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextFont;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.sl.usermodel.Hyperlink;
import org.apache.poi.sl.usermodel.TextParagraph;
import org.apache.poi.xslf.model.CharacterPropertyFetcher;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHyperlink;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextUnderlineType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextStrikeType;
import org.apache.poi.common.usermodel.fonts.FontFamily;
import org.apache.poi.common.usermodel.fonts.FontPitch;
import org.apache.poi.common.usermodel.fonts.FontInfo;
import org.apache.poi.common.usermodel.fonts.FontGroup;
import org.apache.poi.util.Units;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextNormalAutofit;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBodyProperties;
import org.apache.poi.ooxml.util.POIXMLUnits;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import java.util.function.Consumer;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.apache.poi.sl.usermodel.PaintStyle;
import org.apache.poi.sl.draw.DrawPaint;
import java.awt.Color;
import org.apache.poi.util.Internal;
import org.apache.poi.openxml4j.exceptions.OpenXML4JRuntimeException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextField;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextLineBreak;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRegularTextRun;
import org.apache.xmlbeans.XmlObject;
import org.apache.poi.util.POILogger;
import org.apache.poi.sl.usermodel.TextRun;

public class XSLFTextRun implements TextRun
{
    private static final POILogger LOG;
    private final XmlObject _r;
    private final XSLFTextParagraph _p;
    
    protected XSLFTextRun(final XmlObject r, final XSLFTextParagraph p) {
        this._r = r;
        this._p = p;
        if (!(r instanceof CTRegularTextRun) && !(r instanceof CTTextLineBreak) && !(r instanceof CTTextField)) {
            throw new OpenXML4JRuntimeException("unsupported text run of type " + r.getClass());
        }
    }
    
    @Override
    public String getRawText() {
        if (this._r instanceof CTTextField) {
            return ((CTTextField)this._r).getT();
        }
        if (this._r instanceof CTTextLineBreak) {
            return "\n";
        }
        return ((CTRegularTextRun)this._r).getT();
    }
    
    @Override
    public void setText(final String text) {
        if (this._r instanceof CTTextField) {
            ((CTTextField)this._r).setT(text);
        }
        else if (!(this._r instanceof CTTextLineBreak)) {
            ((CTRegularTextRun)this._r).setT(text);
        }
    }
    
    @Internal
    public XmlObject getXmlObject() {
        return this._r;
    }
    
    @Override
    public void setFontColor(final Color color) {
        this.setFontColor(DrawPaint.createSolidPaint(color));
    }
    
    @Override
    public void setFontColor(final PaintStyle color) {
        if (!(color instanceof PaintStyle.SolidPaint)) {
            XSLFTextRun.LOG.log(5, "Currently only SolidPaint is supported!");
            return;
        }
        final PaintStyle.SolidPaint sp = (PaintStyle.SolidPaint)color;
        final Color c = DrawPaint.applyColorTransform(sp.getSolidColor());
        final CTTextCharacterProperties rPr = this.getRPr(true);
        final CTSolidColorFillProperties fill = rPr.isSetSolidFill() ? rPr.getSolidFill() : rPr.addNewSolidFill();
        final XSLFSheet sheet = this.getParagraph().getParentShape().getSheet();
        final XSLFColor col = new XSLFColor(fill, sheet.getTheme(), fill.getSchemeClr(), sheet);
        col.setColor(c);
    }
    
    @Override
    public PaintStyle getFontColor() {
        final XSLFShape shape = this.getParagraph().getParentShape();
        final boolean hasPlaceholder = shape.getPlaceholder() != null;
        return this.fetchCharacterProperty((props, val) -> fetchFontColor(props, val, shape, hasPlaceholder));
    }
    
    private static void fetchFontColor(final CTTextCharacterProperties props, final Consumer<PaintStyle> val, final XSLFShape shape, final boolean hasPlaceholder) {
        if (props == null) {
            return;
        }
        final CTShapeStyle style = shape.getSpStyle();
        CTSchemeColor phClr = null;
        if (style != null && style.getFontRef() != null) {
            phClr = style.getFontRef().getSchemeClr();
        }
        final XSLFPropertiesDelegate.XSLFFillProperties fp = XSLFPropertiesDelegate.getFillDelegate(props);
        final XSLFSheet sheet = shape.getSheet();
        final PackagePart pp = sheet.getPackagePart();
        final XSLFTheme theme = sheet.getTheme();
        final PaintStyle ps = shape.selectPaint(fp, phClr, pp, theme, hasPlaceholder);
        if (ps != null) {
            val.accept(ps);
        }
    }
    
    @Override
    public void setFontSize(final Double fontSize) {
        final CTTextCharacterProperties rPr = this.getRPr(true);
        if (fontSize == null) {
            if (rPr.isSetSz()) {
                rPr.unsetSz();
            }
        }
        else {
            if (fontSize < 1.0) {
                throw new IllegalArgumentException("Minimum font size is 1pt but was " + fontSize);
            }
            rPr.setSz((int)(100.0 * fontSize));
        }
    }
    
    @Override
    public Double getFontSize() {
        double scale = 1.0;
        final XSLFTextShape ps = this.getParagraph().getParentShape();
        if (ps != null) {
            final CTTextBodyProperties tbp = ps.getTextBodyPr();
            if (tbp != null) {
                final CTTextNormalAutofit afit = tbp.getNormAutofit();
                if (afit != null && afit.isSetFontScale()) {
                    scale = POIXMLUnits.parsePercent(afit.xgetFontScale()) / 100000.0;
                }
            }
        }
        final Double d = this.fetchCharacterProperty((props, val) -> {
            if (props.isSetSz()) {
                val.accept(props.getSz() * 0.01);
            }
            return;
        });
        return (d == null) ? null : Double.valueOf(d * scale);
    }
    
    public double getCharacterSpacing() {
        final Double d = this.fetchCharacterProperty((props, val) -> {
            if (props.isSetSpc()) {
                val.accept(Units.toPoints(POIXMLUnits.parseLength(props.xgetSpc())));
            }
            return;
        });
        return (d == null) ? 0.0 : d;
    }
    
    public void setCharacterSpacing(final double spc) {
        final CTTextCharacterProperties rPr = this.getRPr(true);
        if (spc == 0.0) {
            if (rPr.isSetSpc()) {
                rPr.unsetSpc();
            }
        }
        else {
            rPr.setSpc((int)(100.0 * spc));
        }
    }
    
    @Override
    public void setFontFamily(final String typeface) {
        final FontGroup fg = FontGroup.getFontGroupFirst(this.getRawText());
        new XSLFFontInfo(fg).setTypeface(typeface);
    }
    
    @Override
    public void setFontFamily(final String typeface, final FontGroup fontGroup) {
        new XSLFFontInfo(fontGroup).setTypeface(typeface);
    }
    
    @Override
    public void setFontInfo(final FontInfo fontInfo, final FontGroup fontGroup) {
        new XSLFFontInfo(fontGroup).copyFrom(fontInfo);
    }
    
    @Override
    public String getFontFamily() {
        final FontGroup fg = FontGroup.getFontGroupFirst(this.getRawText());
        return new XSLFFontInfo(fg).getTypeface();
    }
    
    @Override
    public String getFontFamily(final FontGroup fontGroup) {
        return new XSLFFontInfo(fontGroup).getTypeface();
    }
    
    @Override
    public FontInfo getFontInfo(final FontGroup fontGroup) {
        final XSLFFontInfo fontInfo = new XSLFFontInfo(fontGroup);
        return (fontInfo.getTypeface() != null) ? fontInfo : null;
    }
    
    @Override
    public byte getPitchAndFamily() {
        final FontGroup fg = FontGroup.getFontGroupFirst(this.getRawText());
        final XSLFFontInfo fontInfo = new XSLFFontInfo(fg);
        FontPitch pitch = fontInfo.getPitch();
        if (pitch == null) {
            pitch = FontPitch.VARIABLE;
        }
        FontFamily family = fontInfo.getFamily();
        if (family == null) {
            family = FontFamily.FF_SWISS;
        }
        return FontPitch.getNativeId(pitch, family);
    }
    
    @Override
    public void setStrikethrough(final boolean strike) {
        this.getRPr(true).setStrike(strike ? STTextStrikeType.SNG_STRIKE : STTextStrikeType.NO_STRIKE);
    }
    
    @Override
    public boolean isStrikethrough() {
        final Boolean b = this.fetchCharacterProperty((props, val) -> {
            if (props.isSetStrike()) {
                val.accept(props.getStrike() != STTextStrikeType.NO_STRIKE);
            }
            return;
        });
        return b != null && b;
    }
    
    @Override
    public boolean isSuperscript() {
        final Boolean b = this.fetchCharacterProperty((props, val) -> {
            if (props.isSetBaseline()) {
                val.accept(POIXMLUnits.parsePercent(props.xgetBaseline()) > 0);
            }
            return;
        });
        return b != null && b;
    }
    
    public void setBaselineOffset(final double baselineOffset) {
        this.getRPr(true).setBaseline((int)baselineOffset * 1000);
    }
    
    public void setSuperscript(final boolean flag) {
        this.setBaselineOffset(flag ? 30.0 : 0.0);
    }
    
    public void setSubscript(final boolean flag) {
        this.setBaselineOffset(flag ? -25.0 : 0.0);
    }
    
    @Override
    public boolean isSubscript() {
        final Boolean b = this.fetchCharacterProperty((props, val) -> {
            if (props.isSetBaseline()) {
                val.accept(POIXMLUnits.parsePercent(props.xgetBaseline()) < 0);
            }
            return;
        });
        return b != null && b;
    }
    
    @Override
    public TextCap getTextCap() {
        final TextCap textCap = this.fetchCharacterProperty((props, val) -> {
            if (props.isSetCap()) {
                val.accept(TextCap.values()[props.getCap().intValue() - 1]);
            }
            return;
        });
        return (textCap == null) ? TextCap.NONE : textCap;
    }
    
    @Override
    public void setBold(final boolean bold) {
        this.getRPr(true).setB(bold);
    }
    
    @Override
    public boolean isBold() {
        final Boolean b = this.fetchCharacterProperty((props, val) -> {
            if (props.isSetB()) {
                val.accept(props.getB());
            }
            return;
        });
        return b != null && b;
    }
    
    @Override
    public void setItalic(final boolean italic) {
        this.getRPr(true).setI(italic);
    }
    
    @Override
    public boolean isItalic() {
        final Boolean b = this.fetchCharacterProperty((props, val) -> {
            if (props.isSetI()) {
                val.accept(props.getI());
            }
            return;
        });
        return b != null && b;
    }
    
    @Override
    public void setUnderlined(final boolean underline) {
        this.getRPr(true).setU(underline ? STTextUnderlineType.SNG : STTextUnderlineType.NONE);
    }
    
    @Override
    public boolean isUnderlined() {
        final Boolean b = this.fetchCharacterProperty((props, val) -> {
            if (props.isSetU()) {
                val.accept(props.getU() != STTextUnderlineType.NONE);
            }
            return;
        });
        return b != null && b;
    }
    
    @Internal
    public CTTextCharacterProperties getRPr(final boolean create) {
        if (this._r instanceof CTTextField) {
            final CTTextField tf = (CTTextField)this._r;
            if (tf.isSetRPr()) {
                return tf.getRPr();
            }
            if (create) {
                return tf.addNewRPr();
            }
        }
        else if (this._r instanceof CTTextLineBreak) {
            final CTTextLineBreak tlb = (CTTextLineBreak)this._r;
            if (tlb.isSetRPr()) {
                return tlb.getRPr();
            }
            if (create) {
                return tlb.addNewRPr();
            }
        }
        else {
            final CTRegularTextRun tr = (CTRegularTextRun)this._r;
            if (tr.isSetRPr()) {
                return tr.getRPr();
            }
            if (create) {
                return tr.addNewRPr();
            }
        }
        if (this._p.getXmlObject().isSetPPr() && this._p.getXmlObject().getPPr().isSetDefRPr()) {
            return this._p.getXmlObject().getPPr().getDefRPr();
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "[" + this.getClass() + "]" + this.getRawText();
    }
    
    @Override
    public XSLFHyperlink createHyperlink() {
        final XSLFHyperlink hl = this.getHyperlink();
        if (hl != null) {
            return hl;
        }
        final CTTextCharacterProperties rPr = this.getRPr(true);
        return new XSLFHyperlink(rPr.addNewHlinkClick(), this._p.getParentShape().getSheet());
    }
    
    @Override
    public XSLFHyperlink getHyperlink() {
        final CTTextCharacterProperties rPr = this.getRPr(false);
        if (rPr == null) {
            return null;
        }
        final CTHyperlink hl = rPr.getHlinkClick();
        if (hl == null) {
            return null;
        }
        return new XSLFHyperlink(hl, this._p.getParentShape().getSheet());
    }
    
    private <T> T fetchCharacterProperty(final CharacterPropertyFetcher.CharPropFetcher<T> fetcher) {
        final XSLFTextShape shape = this._p.getParentShape();
        return new CharacterPropertyFetcher<T>(this, fetcher).fetchProperty(shape);
    }
    
    void copy(final XSLFTextRun r) {
        final String srcFontFamily = r.getFontFamily();
        if (srcFontFamily != null && !srcFontFamily.equals(this.getFontFamily())) {
            this.setFontFamily(srcFontFamily);
        }
        final PaintStyle srcFontColor = r.getFontColor();
        if (srcFontColor != null && !srcFontColor.equals(this.getFontColor())) {
            this.setFontColor(srcFontColor);
        }
        final Double srcFontSize = r.getFontSize();
        if (srcFontSize == null) {
            if (this.getFontSize() != null) {
                this.setFontSize(null);
            }
        }
        else if (!srcFontSize.equals(this.getFontSize())) {
            this.setFontSize(srcFontSize);
        }
        final boolean bold = r.isBold();
        if (bold != this.isBold()) {
            this.setBold(bold);
        }
        final boolean italic = r.isItalic();
        if (italic != this.isItalic()) {
            this.setItalic(italic);
        }
        final boolean underline = r.isUnderlined();
        if (underline != this.isUnderlined()) {
            this.setUnderlined(underline);
        }
        final boolean strike = r.isStrikethrough();
        if (strike != this.isStrikethrough()) {
            this.setStrikethrough(strike);
        }
        final XSLFHyperlink hyperSrc = r.getHyperlink();
        if (hyperSrc != null) {
            final XSLFHyperlink hyperDst = this.getHyperlink();
            hyperDst.copy(hyperSrc);
        }
    }
    
    @Override
    public FieldType getFieldType() {
        if (this._r instanceof CTTextField) {
            final CTTextField tf = (CTTextField)this._r;
            if ("slidenum".equals(tf.getType())) {
                return FieldType.SLIDE_NUMBER;
            }
        }
        return null;
    }
    
    @Override
    public XSLFTextParagraph getParagraph() {
        return this._p;
    }
    
    static {
        LOG = POILogFactory.getLogger(XSLFTextRun.class);
    }
    
    private final class XSLFFontInfo implements FontInfo
    {
        private final FontGroup fontGroup;
        
        private XSLFFontInfo(final FontGroup fontGroup) {
            this.fontGroup = ((fontGroup != null) ? fontGroup : FontGroup.getFontGroupFirst(XSLFTextRun.this.getRawText()));
        }
        
        void copyFrom(final FontInfo fontInfo) {
            final CTTextFont tf = this.getXmlObject(true);
            if (tf == null) {
                return;
            }
            this.setTypeface(fontInfo.getTypeface());
            this.setCharset(fontInfo.getCharset());
            final FontPitch pitch = fontInfo.getPitch();
            final FontFamily family = fontInfo.getFamily();
            if (pitch == null && family == null) {
                if (tf.isSetPitchFamily()) {
                    tf.unsetPitchFamily();
                }
            }
            else {
                this.setPitch(pitch);
                this.setFamily(family);
            }
        }
        
        @Override
        public String getTypeface() {
            final CTTextFont tf = this.getXmlObject(false);
            return (tf != null) ? tf.getTypeface() : null;
        }
        
        @Override
        public void setTypeface(final String typeface) {
            if (typeface != null) {
                final CTTextFont tf = this.getXmlObject(true);
                if (tf != null) {
                    tf.setTypeface(typeface);
                }
                return;
            }
            final CTTextCharacterProperties props = XSLFTextRun.this.getRPr(false);
            if (props == null) {
                return;
            }
            final FontGroup fg = FontGroup.getFontGroupFirst(XSLFTextRun.this.getRawText());
            switch (fg) {
                default: {
                    if (props.isSetLatin()) {
                        props.unsetLatin();
                        break;
                    }
                    break;
                }
                case EAST_ASIAN: {
                    if (props.isSetEa()) {
                        props.unsetEa();
                        break;
                    }
                    break;
                }
                case COMPLEX_SCRIPT: {
                    if (props.isSetCs()) {
                        props.unsetCs();
                        break;
                    }
                    break;
                }
                case SYMBOL: {
                    if (props.isSetSym()) {
                        props.unsetSym();
                        break;
                    }
                    break;
                }
            }
        }
        
        @Override
        public FontCharset getCharset() {
            final CTTextFont tf = this.getXmlObject(false);
            return (tf != null && tf.isSetCharset()) ? FontCharset.valueOf(tf.getCharset() & 0xFF) : null;
        }
        
        @Override
        public void setCharset(final FontCharset charset) {
            final CTTextFont tf = this.getXmlObject(true);
            if (tf == null) {
                return;
            }
            if (charset != null) {
                tf.setCharset((byte)charset.getNativeId());
            }
            else if (tf.isSetCharset()) {
                tf.unsetCharset();
            }
        }
        
        @Override
        public FontFamily getFamily() {
            final CTTextFont tf = this.getXmlObject(false);
            return (tf != null && tf.isSetPitchFamily()) ? FontFamily.valueOfPitchFamily(tf.getPitchFamily()) : null;
        }
        
        @Override
        public void setFamily(final FontFamily family) {
            final CTTextFont tf = this.getXmlObject(true);
            if (tf == null || (family == null && !tf.isSetPitchFamily())) {
                return;
            }
            final FontPitch pitch = tf.isSetPitchFamily() ? FontPitch.valueOfPitchFamily(tf.getPitchFamily()) : FontPitch.VARIABLE;
            final byte pitchFamily = FontPitch.getNativeId(pitch, (family != null) ? family : FontFamily.FF_SWISS);
            tf.setPitchFamily(pitchFamily);
        }
        
        @Override
        public FontPitch getPitch() {
            final CTTextFont tf = this.getXmlObject(false);
            return (tf != null && tf.isSetPitchFamily()) ? FontPitch.valueOfPitchFamily(tf.getPitchFamily()) : null;
        }
        
        @Override
        public void setPitch(final FontPitch pitch) {
            final CTTextFont tf = this.getXmlObject(true);
            if (tf == null || (pitch == null && !tf.isSetPitchFamily())) {
                return;
            }
            final FontFamily family = tf.isSetPitchFamily() ? FontFamily.valueOfPitchFamily(tf.getPitchFamily()) : FontFamily.FF_SWISS;
            final byte pitchFamily = FontPitch.getNativeId((pitch != null) ? pitch : FontPitch.VARIABLE, family);
            tf.setPitchFamily(pitchFamily);
        }
        
        private CTTextFont getXmlObject(final boolean create) {
            if (create) {
                return this.getCTTextFont(XSLFTextRun.this.getRPr(true), true);
            }
            return (CTTextFont)XSLFTextRun.this.fetchCharacterProperty((CharacterPropertyFetcher.CharPropFetcher<Object>)((props, val) -> {
                final CTTextFont font = this.getCTTextFont(props, false);
                if (font != null) {
                    val.accept(font);
                }
            }));
        }
        
        private CTTextFont getCTTextFont(final CTTextCharacterProperties props, final boolean create) {
            if (props == null) {
                return null;
            }
            CTTextFont font = null;
            switch (this.fontGroup) {
                default: {
                    font = props.getLatin();
                    if (font == null && create) {
                        font = props.addNewLatin();
                        break;
                    }
                    break;
                }
                case EAST_ASIAN: {
                    font = props.getEa();
                    if (font == null && create) {
                        font = props.addNewEa();
                        break;
                    }
                    break;
                }
                case COMPLEX_SCRIPT: {
                    font = props.getCs();
                    if (font == null && create) {
                        font = props.addNewCs();
                        break;
                    }
                    break;
                }
                case SYMBOL: {
                    font = props.getSym();
                    if (font == null && create) {
                        font = props.addNewSym();
                        break;
                    }
                    break;
                }
            }
            if (font == null) {
                return null;
            }
            String typeface = font.getTypeface();
            if (typeface == null) {
                typeface = "";
            }
            if (typeface.startsWith("+mj-") || typeface.startsWith("+mn-")) {
                final XSLFTheme theme = XSLFTextRun.this._p.getParentShape().getSheet().getTheme();
                final CTFontScheme fontTheme = theme.getXmlObject().getThemeElements().getFontScheme();
                final CTFontCollection coll = typeface.startsWith("+mj-") ? fontTheme.getMajorFont() : fontTheme.getMinorFont();
                final String fgStr = typeface.substring(4);
                if ("ea".equals(fgStr)) {
                    font = coll.getEa();
                }
                else if ("cs".equals(fgStr)) {
                    font = coll.getCs();
                }
                else {
                    font = coll.getLatin();
                }
                if (font == null || font.getTypeface() == null || "".equals(font.getTypeface())) {
                    return null;
                }
            }
            return font;
        }
    }
}
