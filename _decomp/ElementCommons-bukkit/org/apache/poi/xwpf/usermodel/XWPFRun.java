// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xwpf.usermodel;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEm;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STEm;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHighlight;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextScale;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFtnEdnRef;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEmpty;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPTab;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFFCheckBox;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STFldCharType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFldChar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRubyContent;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRuby;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTChart;
import java.io.IOException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetGeometry2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTransform2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlip;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualPictureProperties;
import org.openxmlformats.schemas.drawingml.x2006.picture.CTPictureNonVisual;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObjectData;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;
import org.openxmlformats.schemas.drawingml.x2006.main.STShapeType;
import org.apache.poi.ooxml.POIXMLDocumentPart;
import org.w3c.dom.Node;
import org.apache.xmlbeans.XmlToken;
import org.apache.poi.ooxml.util.DocumentHelper;
import java.io.Reader;
import org.xml.sax.InputSource;
import java.io.StringReader;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import java.io.InputStream;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBrClear;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBrType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSignedHpsMeasure;
import java.math.RoundingMode;
import org.apache.poi.util.Removal;
import java.math.BigDecimal;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFonts;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSignedTwipsMeasure;
import org.apache.poi.util.Units;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHighlightColor;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHpsMeasure;
import java.math.BigInteger;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVerticalAlignRun;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STVerticalAlignRun;
import org.apache.poi.util.HexDump;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STThemeColor;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STHexColorRGB;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHexColorAuto;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUnderline;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTUnderline;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTColor;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff1;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLanguage;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.apache.poi.ooxml.util.POIXMLUnits;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.XmlException;
import org.apache.poi.ooxml.POIXMLException;
import org.apache.poi.ooxml.POIXMLTypeLoader;
import org.apache.xmlbeans.impl.values.XmlAnyTypeImpl;
import org.apache.xmlbeans.XmlCursor;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.XmlString;
import org.w3c.dom.NodeList;
import java.util.Iterator;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTInline;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTAnchor;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDrawing;
import org.openxmlformats.schemas.drawingml.x2006.picture.CTPicture;
import org.w3c.dom.Text;
import java.util.Collection;
import java.util.Arrays;
import org.apache.xmlbeans.XmlObject;
import java.util.ArrayList;
import java.util.List;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.apache.poi.wp.usermodel.CharacterRun;

public class XWPFRun implements ISDTContents, IRunElement, CharacterRun
{
    private final CTR run;
    private final String pictureText;
    private final IRunBody parent;
    private final List<XWPFPicture> pictures;
    
    public XWPFRun(final CTR r, final IRunBody p) {
        this.run = r;
        this.parent = p;
        for (final CTDrawing ctDrawing : r.getDrawingArray()) {
            for (final CTAnchor anchor : ctDrawing.getAnchorArray()) {
                if (anchor.getDocPr() != null) {
                    this.getDocument().getDrawingIdManager().reserve(anchor.getDocPr().getId());
                }
            }
            for (final CTInline inline : ctDrawing.getInlineArray()) {
                if (inline.getDocPr() != null) {
                    this.getDocument().getDrawingIdManager().reserve(inline.getDocPr().getId());
                }
            }
        }
        final StringBuilder text = new StringBuilder();
        final List<XmlObject> pictTextObjs = new ArrayList<XmlObject>();
        pictTextObjs.addAll(Arrays.asList(r.getPictArray()));
        pictTextObjs.addAll(Arrays.asList(r.getDrawingArray()));
        for (final XmlObject o : pictTextObjs) {
            final XmlObject[] selectPath;
            final XmlObject[] ts = selectPath = o.selectPath("declare namespace w='http://schemas.openxmlformats.org/wordprocessingml/2006/main' .//w:t");
            for (final XmlObject t : selectPath) {
                final NodeList kids = t.getDomNode().getChildNodes();
                for (int n = 0; n < kids.getLength(); ++n) {
                    if (kids.item(n) instanceof Text) {
                        if (text.length() > 0) {
                            text.append("\n");
                        }
                        text.append(kids.item(n).getNodeValue());
                    }
                }
            }
        }
        this.pictureText = text.toString();
        this.pictures = new ArrayList<XWPFPicture>();
        for (final XmlObject o : pictTextObjs) {
            for (final CTPicture pict : this.getCTPictures(o)) {
                final XWPFPicture picture = new XWPFPicture(pict, this);
                this.pictures.add(picture);
            }
        }
    }
    
    @Deprecated
    public XWPFRun(final CTR r, final XWPFParagraph p) {
        this(r, (IRunBody)p);
    }
    
    static void preserveSpaces(final XmlString xs) {
        final String text = xs.getStringValue();
        if (text != null && text.length() >= 1 && (Character.isWhitespace(text.charAt(0)) || Character.isWhitespace(text.charAt(text.length() - 1)))) {
            final XmlCursor c = xs.newCursor();
            c.toNextToken();
            c.insertAttributeWithValue(new QName("http://www.w3.org/XML/1998/namespace", "space"), "preserve");
            c.dispose();
        }
    }
    
    private List<CTPicture> getCTPictures(final XmlObject o) {
        final List<CTPicture> pics = new ArrayList<CTPicture>();
        final XmlObject[] selectPath;
        final XmlObject[] picts = selectPath = o.selectPath("declare namespace pic='" + CTPicture.type.getName().getNamespaceURI() + "' .//pic:pic");
        for (XmlObject pict : selectPath) {
            if (pict instanceof XmlAnyTypeImpl) {
                try {
                    pict = CTPicture.Factory.parse(pict.toString(), POIXMLTypeLoader.DEFAULT_XML_OPTIONS);
                }
                catch (final XmlException e) {
                    throw new POIXMLException(e);
                }
            }
            if (pict instanceof CTPicture) {
                pics.add((CTPicture)pict);
            }
        }
        return pics;
    }
    
    @Internal
    public CTR getCTR() {
        return this.run;
    }
    
    public IRunBody getParent() {
        return this.parent;
    }
    
    @Deprecated
    public XWPFParagraph getParagraph() {
        if (this.parent instanceof XWPFParagraph) {
            return (XWPFParagraph)this.parent;
        }
        return null;
    }
    
    public XWPFDocument getDocument() {
        if (this.parent != null) {
            return this.parent.getDocument();
        }
        return null;
    }
    
    private static boolean isCTOnOff(final CTOnOff onoff) {
        return !onoff.isSetVal() || POIXMLUnits.parseOnOff(onoff);
    }
    
    public String getLang() {
        final CTRPr pr = this.getRunProperties(false);
        final Object lang = (pr == null || pr.sizeOfLangArray() == 0) ? null : pr.getLangArray(0).getVal();
        return (String)lang;
    }
    
    public void setLang(final String lang) {
        final CTRPr pr = this.getRunProperties(true);
        final CTLanguage ctLang = (pr.sizeOfLangArray() > 0) ? pr.getLangArray(0) : pr.addNewLang();
        ctLang.setVal(lang);
    }
    
    @Override
    public boolean isBold() {
        final CTRPr pr = this.getRunProperties(false);
        return pr != null && pr.sizeOfBArray() > 0 && isCTOnOff(pr.getBArray(0));
    }
    
    @Override
    public void setBold(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff bold = (pr.sizeOfBArray() > 0) ? pr.getBArray(0) : pr.addNewB();
        bold.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    public String getColor() {
        String color = null;
        if (this.run.isSetRPr()) {
            final CTRPr pr = this.getRunProperties(false);
            if (pr != null && pr.sizeOfColorArray() > 0) {
                final CTColor clr = pr.getColorArray(0);
                color = clr.xgetVal().getStringValue();
            }
        }
        return color;
    }
    
    public void setColor(final String rgbStr) {
        final CTRPr pr = this.getRunProperties(true);
        final CTColor color = (pr.sizeOfColorArray() > 0) ? pr.getColorArray(0) : pr.addNewColor();
        color.setVal(rgbStr);
    }
    
    public String getText(final int pos) {
        return (this.run.sizeOfTArray() == 0) ? null : this.run.getTArray(pos).getStringValue();
    }
    
    public String getPictureText() {
        return this.pictureText;
    }
    
    public void setText(final String value) {
        this.setText(value, this.run.sizeOfTArray());
    }
    
    public void setText(final String value, final int pos) {
        if (pos > this.run.sizeOfTArray()) {
            throw new ArrayIndexOutOfBoundsException("Value too large for the parameter position in XWPFRun.setText(String value,int pos)");
        }
        final CTText t = (pos < this.run.sizeOfTArray() && pos >= 0) ? this.run.getTArray(pos) : this.run.addNewT();
        t.setStringValue(value);
        preserveSpaces(t);
    }
    
    @Override
    public boolean isItalic() {
        final CTRPr pr = this.getRunProperties(false);
        return pr != null && pr.sizeOfIArray() > 0 && isCTOnOff(pr.getIArray(0));
    }
    
    @Override
    public void setItalic(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff italic = (pr.sizeOfIArray() > 0) ? pr.getIArray(0) : pr.addNewI();
        italic.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    public UnderlinePatterns getUnderline() {
        UnderlinePatterns value = UnderlinePatterns.NONE;
        final CTUnderline underline = this.getCTUnderline(false);
        if (underline != null) {
            final STUnderline.Enum baseValue = underline.getVal();
            if (baseValue != null) {
                value = UnderlinePatterns.valueOf(baseValue.intValue());
            }
        }
        return value;
    }
    
    public void setUnderline(final UnderlinePatterns value) {
        final CTUnderline underline = this.getCTUnderline(true);
        underline.setVal(STUnderline.Enum.forInt(value.getValue()));
    }
    
    private CTUnderline getCTUnderline(final boolean create) {
        final CTRPr pr = this.getRunProperties(true);
        return (pr.sizeOfUArray() > 0) ? pr.getUArray(0) : (create ? pr.addNewU() : null);
    }
    
    public void setUnderlineColor(final String color) {
        final CTUnderline underline = this.getCTUnderline(true);
        SimpleValue svColor = null;
        if (color.equals("auto")) {
            final STHexColorAuto hexColor = STHexColorAuto.Factory.newInstance();
            hexColor.setEnumValue(STHexColorAuto.Enum.forString(color));
            svColor = (SimpleValue)hexColor;
        }
        else {
            final STHexColorRGB rgbColor = STHexColorRGB.Factory.newInstance();
            rgbColor.setStringValue(color);
            svColor = (SimpleValue)rgbColor;
        }
        underline.setColor(svColor);
    }
    
    public void setUnderlineThemeColor(final String themeColor) {
        final CTUnderline underline = this.getCTUnderline(true);
        final STThemeColor.Enum val = STThemeColor.Enum.forString(themeColor);
        if (val != null) {
            underline.setThemeColor(val);
        }
    }
    
    public STThemeColor.Enum getUnderlineThemeColor() {
        final CTUnderline underline = this.getCTUnderline(false);
        STThemeColor.Enum color = STThemeColor.NONE;
        if (underline != null) {
            color = underline.getThemeColor();
        }
        return color;
    }
    
    public String getUnderlineColor() {
        final CTUnderline underline = this.getCTUnderline(true);
        String colorName = "auto";
        final Object rawValue = underline.getColor();
        if (rawValue != null) {
            if (rawValue instanceof String) {
                colorName = (String)rawValue;
            }
            else {
                final byte[] rgbColor = (byte[])rawValue;
                colorName = HexDump.toHex(rgbColor[0]) + HexDump.toHex(rgbColor[1]) + HexDump.toHex(rgbColor[2]);
            }
        }
        return colorName;
    }
    
    @Override
    public boolean isStrikeThrough() {
        final CTRPr pr = this.getRunProperties(false);
        return pr != null && pr.sizeOfStrikeArray() > 0 && isCTOnOff(pr.getStrikeArray(0));
    }
    
    @Override
    public void setStrikeThrough(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff strike = (pr.sizeOfStrikeArray() > 0) ? pr.getStrikeArray(0) : pr.addNewStrike();
        strike.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    @Deprecated
    public boolean isStrike() {
        return this.isStrikeThrough();
    }
    
    @Deprecated
    public void setStrike(final boolean value) {
        this.setStrikeThrough(value);
    }
    
    @Override
    public boolean isDoubleStrikeThrough() {
        final CTRPr pr = this.getRunProperties(false);
        return pr != null && pr.sizeOfDstrikeArray() > 0 && isCTOnOff(pr.getDstrikeArray(0));
    }
    
    @Override
    public void setDoubleStrikethrough(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff dstrike = (pr.sizeOfDstrikeArray() > 0) ? pr.getDstrikeArray(0) : pr.addNewDstrike();
        dstrike.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    @Override
    public boolean isSmallCaps() {
        final CTRPr pr = this.getRunProperties(false);
        return pr != null && pr.sizeOfSmallCapsArray() > 0 && isCTOnOff(pr.getSmallCapsArray(0));
    }
    
    @Override
    public void setSmallCaps(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff caps = (pr.sizeOfSmallCapsArray() > 0) ? pr.getSmallCapsArray(0) : pr.addNewSmallCaps();
        caps.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    @Override
    public boolean isCapitalized() {
        final CTRPr pr = this.getRunProperties(false);
        return pr != null && pr.sizeOfCapsArray() > 0 && isCTOnOff(pr.getCapsArray(0));
    }
    
    @Override
    public void setCapitalized(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff caps = (pr.sizeOfCapsArray() > 0) ? pr.getCapsArray(0) : pr.addNewCaps();
        caps.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    @Override
    public boolean isShadowed() {
        final CTRPr pr = this.getRunProperties(false);
        return pr != null && pr.sizeOfShadowArray() > 0 && isCTOnOff(pr.getShadowArray(0));
    }
    
    @Override
    public void setShadow(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff shadow = (pr.sizeOfShadowArray() > 0) ? pr.getShadowArray(0) : pr.addNewShadow();
        shadow.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    @Override
    public boolean isImprinted() {
        final CTRPr pr = this.getRunProperties(false);
        return pr != null && pr.sizeOfImprintArray() > 0 && isCTOnOff(pr.getImprintArray(0));
    }
    
    @Override
    public void setImprinted(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff imprinted = (pr.sizeOfImprintArray() > 0) ? pr.getImprintArray(0) : pr.addNewImprint();
        imprinted.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    @Override
    public boolean isEmbossed() {
        final CTRPr pr = this.getRunProperties(false);
        return pr != null && pr.sizeOfEmbossArray() > 0 && isCTOnOff(pr.getEmbossArray(0));
    }
    
    @Override
    public void setEmbossed(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff emboss = (pr.sizeOfEmbossArray() > 0) ? pr.getEmbossArray(0) : pr.addNewEmboss();
        emboss.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    public void setSubscript(final VerticalAlign valign) {
        final CTRPr pr = this.getRunProperties(true);
        final CTVerticalAlignRun ctValign = (pr.sizeOfVertAlignArray() > 0) ? pr.getVertAlignArray(0) : pr.addNewVertAlign();
        ctValign.setVal(STVerticalAlignRun.Enum.forInt(valign.getValue()));
    }
    
    @Override
    public int getKerning() {
        final CTRPr pr = this.getRunProperties(false);
        if (pr == null || pr.sizeOfKernArray() == 0) {
            return 0;
        }
        return (int)POIXMLUnits.parseLength(pr.getKernArray(0).xgetVal());
    }
    
    @Override
    public void setKerning(final int kern) {
        final CTRPr pr = this.getRunProperties(true);
        final CTHpsMeasure kernmes = (pr.sizeOfKernArray() > 0) ? pr.getKernArray(0) : pr.addNewKern();
        kernmes.setVal(BigInteger.valueOf(kern));
    }
    
    @Override
    public boolean isHighlighted() {
        final CTRPr pr = this.getRunProperties(false);
        if (pr == null || pr.sizeOfHighlightArray() == 0) {
            return false;
        }
        final STHighlightColor.Enum val = pr.getHighlightArray(0).getVal();
        return val != null && val != STHighlightColor.NONE;
    }
    
    @Override
    public int getCharacterSpacing() {
        final CTRPr pr = this.getRunProperties(false);
        if (pr == null || pr.sizeOfSpacingArray() == 0) {
            return 0;
        }
        return (int)Units.toDXA(POIXMLUnits.parseLength(pr.getSpacingArray(0).xgetVal()));
    }
    
    @Override
    public void setCharacterSpacing(final int twips) {
        final CTRPr pr = this.getRunProperties(true);
        final CTSignedTwipsMeasure spc = (pr.sizeOfSpacingArray() > 0) ? pr.getSpacingArray(0) : pr.addNewSpacing();
        spc.setVal(BigInteger.valueOf(twips));
    }
    
    public String getFontFamily() {
        return this.getFontFamily(null);
    }
    
    public void setFontFamily(final String fontFamily) {
        this.setFontFamily(fontFamily, null);
    }
    
    @Override
    public String getFontName() {
        return this.getFontFamily();
    }
    
    public String getFontFamily(final FontCharRange fcr) {
        final CTRPr pr = this.getRunProperties(false);
        if (pr == null || pr.sizeOfRFontsArray() == 0) {
            return null;
        }
        final CTFonts fonts = pr.getRFontsArray(0);
        switch ((fcr == null) ? FontCharRange.ascii : fcr) {
            default: {
                return fonts.getAscii();
            }
            case cs: {
                return fonts.getCs();
            }
            case eastAsia: {
                return fonts.getEastAsia();
            }
            case hAnsi: {
                return fonts.getHAnsi();
            }
        }
    }
    
    public void setFontFamily(final String fontFamily, final FontCharRange fcr) {
        final CTRPr pr = this.getRunProperties(true);
        final CTFonts fonts = (pr.sizeOfRFontsArray() > 0) ? pr.getRFontsArray(0) : pr.addNewRFonts();
        if (fcr == null) {
            fonts.setAscii(fontFamily);
            if (!fonts.isSetHAnsi()) {
                fonts.setHAnsi(fontFamily);
            }
            if (!fonts.isSetCs()) {
                fonts.setCs(fontFamily);
            }
            if (!fonts.isSetEastAsia()) {
                fonts.setEastAsia(fontFamily);
            }
        }
        else {
            switch (fcr) {
                case ascii: {
                    fonts.setAscii(fontFamily);
                    break;
                }
                case cs: {
                    fonts.setCs(fontFamily);
                    break;
                }
                case eastAsia: {
                    fonts.setEastAsia(fontFamily);
                    break;
                }
                case hAnsi: {
                    fonts.setHAnsi(fontFamily);
                    break;
                }
            }
        }
    }
    
    @Deprecated
    @Removal(version = "6.0.0")
    @Override
    public int getFontSize() {
        final BigDecimal bd = this.getFontSizeAsBigDecimal(0);
        return (bd == null) ? -1 : bd.intValue();
    }
    
    @Override
    public Double getFontSizeAsDouble() {
        final BigDecimal bd = this.getFontSizeAsBigDecimal(1);
        return (bd == null) ? null : Double.valueOf(bd.doubleValue());
    }
    
    private BigDecimal getFontSizeAsBigDecimal(final int scale) {
        final CTRPr pr = this.getRunProperties(false);
        return (pr != null && pr.sizeOfSzArray() > 0) ? BigDecimal.valueOf(Units.toPoints(POIXMLUnits.parseLength(pr.getSzArray(0).xgetVal()))).divide(BigDecimal.valueOf(4L), scale, RoundingMode.HALF_UP) : null;
    }
    
    @Override
    public void setFontSize(final int size) {
        final BigInteger bint = BigInteger.valueOf(size);
        final CTRPr pr = this.getRunProperties(true);
        final CTHpsMeasure ctSize = (pr.sizeOfSzArray() > 0) ? pr.getSzArray(0) : pr.addNewSz();
        ctSize.setVal(bint.multiply(BigInteger.valueOf(2L)));
    }
    
    @Override
    public void setFontSize(final double size) {
        final BigDecimal bd = BigDecimal.valueOf(size);
        final CTRPr pr = this.getRunProperties(true);
        final CTHpsMeasure ctSize = (pr.sizeOfSzArray() > 0) ? pr.getSzArray(0) : pr.addNewSz();
        ctSize.setVal(bd.multiply(BigDecimal.valueOf(2L)).setScale(0, RoundingMode.HALF_UP).toBigInteger());
    }
    
    public int getTextPosition() {
        final CTRPr pr = this.getRunProperties(false);
        return (pr != null && pr.sizeOfPositionArray() > 0) ? ((int)(Units.toPoints(POIXMLUnits.parseLength(pr.getPositionArray(0).xgetVal())) / 2.0)) : -1;
    }
    
    public void setTextPosition(final int val) {
        final BigInteger bint = new BigInteger(Integer.toString(val));
        final CTRPr pr = this.getRunProperties(true);
        final CTSignedHpsMeasure position = (pr.sizeOfPositionArray() > 0) ? pr.getPositionArray(0) : pr.addNewPosition();
        position.setVal(bint);
    }
    
    public void removeBreak() {
    }
    
    public void addBreak() {
        this.run.addNewBr();
    }
    
    public void addBreak(final BreakType type) {
        final CTBr br = this.run.addNewBr();
        br.setType(STBrType.Enum.forInt(type.getValue()));
    }
    
    public void addBreak(final BreakClear clear) {
        final CTBr br = this.run.addNewBr();
        br.setType(STBrType.Enum.forInt(BreakType.TEXT_WRAPPING.getValue()));
        br.setClear(STBrClear.Enum.forInt(clear.getValue()));
    }
    
    public void addTab() {
        this.run.addNewTab();
    }
    
    public void removeTab() {
    }
    
    public void addCarriageReturn() {
        this.run.addNewCr();
    }
    
    public void removeCarriageReturn() {
    }
    
    public XWPFPicture addPicture(final InputStream pictureData, final int pictureType, final String filename, final int width, final int height) throws InvalidFormatException, IOException {
        XWPFPictureData picData;
        if (this.parent.getPart() instanceof XWPFHeaderFooter) {
            final XWPFHeaderFooter headerFooter = (XWPFHeaderFooter)this.parent.getPart();
            final String relationId = headerFooter.addPictureData(pictureData, pictureType);
            picData = (XWPFPictureData)headerFooter.getRelationById(relationId);
        }
        else {
            final XWPFDocument doc = this.parent.getDocument();
            final String relationId = doc.addPictureData(pictureData, pictureType);
            picData = (XWPFPictureData)doc.getRelationById(relationId);
        }
        try {
            final CTDrawing drawing = this.run.addNewDrawing();
            final CTInline inline = drawing.addNewInline();
            final String xml = "<a:graphic xmlns:a=\"" + CTGraphicalObject.type.getName().getNamespaceURI() + "\"><a:graphicData uri=\"" + CTPicture.type.getName().getNamespaceURI() + "\"><pic:pic xmlns:pic=\"" + CTPicture.type.getName().getNamespaceURI() + "\" /></a:graphicData></a:graphic>";
            final InputSource is = new InputSource(new StringReader(xml));
            final Document doc2 = DocumentHelper.readDocument(is);
            inline.set(XmlToken.Factory.parse(doc2.getDocumentElement(), POIXMLTypeLoader.DEFAULT_XML_OPTIONS));
            inline.setDistT(0L);
            inline.setDistR(0L);
            inline.setDistB(0L);
            inline.setDistL(0L);
            final CTNonVisualDrawingProps docPr = inline.addNewDocPr();
            final long id = this.getParent().getDocument().getDrawingIdManager().reserveNew();
            docPr.setId(id);
            docPr.setName("Drawing " + id);
            docPr.setDescr(filename);
            final CTPositiveSize2D extent = inline.addNewExtent();
            extent.setCx(width);
            extent.setCy(height);
            final CTGraphicalObject graphic = inline.getGraphic();
            final CTGraphicalObjectData graphicData = graphic.getGraphicData();
            final CTPicture pic = this.getCTPictures(graphicData).get(0);
            final CTPictureNonVisual nvPicPr = pic.addNewNvPicPr();
            final CTNonVisualDrawingProps cNvPr = nvPicPr.addNewCNvPr();
            cNvPr.setId(0L);
            cNvPr.setName("Picture " + id);
            cNvPr.setDescr(filename);
            final CTNonVisualPictureProperties cNvPicPr = nvPicPr.addNewCNvPicPr();
            cNvPicPr.addNewPicLocks().setNoChangeAspect(true);
            final CTBlipFillProperties blipFill = pic.addNewBlipFill();
            final CTBlip blip = blipFill.addNewBlip();
            blip.setEmbed(this.parent.getPart().getRelationId(picData));
            blipFill.addNewStretch().addNewFillRect();
            final CTShapeProperties spPr = pic.addNewSpPr();
            final CTTransform2D xfrm = spPr.addNewXfrm();
            final CTPoint2D off = xfrm.addNewOff();
            off.setX(0);
            off.setY(0);
            final CTPositiveSize2D ext = xfrm.addNewExt();
            ext.setCx(width);
            ext.setCy(height);
            final CTPresetGeometry2D prstGeom = spPr.addNewPrstGeom();
            prstGeom.setPrst(STShapeType.RECT);
            prstGeom.addNewAvLst();
            final XWPFPicture xwpfPicture = new XWPFPicture(pic, this);
            this.pictures.add(xwpfPicture);
            return xwpfPicture;
        }
        catch (final XmlException | SAXException e) {
            throw new IllegalStateException(e);
        }
    }
    
    @Internal
    public CTInline addChart(final String chartRelId) throws InvalidFormatException, IOException {
        try {
            final CTInline inline = this.run.addNewDrawing().addNewInline();
            final String xml = "<a:graphic xmlns:a=\"" + CTGraphicalObject.type.getName().getNamespaceURI() + "\"><a:graphicData uri=\"" + CTChart.type.getName().getNamespaceURI() + "\"><c:chart xmlns:c=\"" + CTChart.type.getName().getNamespaceURI() + "\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" r:id=\"" + chartRelId + "\" /></a:graphicData></a:graphic>";
            final InputSource is = new InputSource(new StringReader(xml));
            final Document doc = DocumentHelper.readDocument(is);
            inline.set(XmlToken.Factory.parse(doc.getDocumentElement(), POIXMLTypeLoader.DEFAULT_XML_OPTIONS));
            inline.setDistT(0L);
            inline.setDistR(0L);
            inline.setDistB(0L);
            inline.setDistL(0L);
            final CTNonVisualDrawingProps docPr = inline.addNewDocPr();
            final long id = this.getParent().getDocument().getDrawingIdManager().reserveNew();
            docPr.setId(id);
            docPr.setName("chart " + id);
            return inline;
        }
        catch (final XmlException | SAXException e) {
            throw new IllegalStateException(e);
        }
    }
    
    public List<XWPFPicture> getEmbeddedPictures() {
        return this.pictures;
    }
    
    public void setStyle(final String styleId) {
        CTRPr pr = this.getCTR().getRPr();
        if (null == pr) {
            pr = this.getCTR().addNewRPr();
        }
        final CTString style = (pr.sizeOfRStyleArray() > 0) ? pr.getRStyleArray(0) : pr.addNewRStyle();
        style.setVal(styleId);
    }
    
    public String getStyle() {
        final CTRPr pr = this.getCTR().getRPr();
        if (pr == null) {
            return "";
        }
        final CTString style = pr.getRStyleArray(0);
        if (style == null) {
            return "";
        }
        return style.getVal();
    }
    
    @Override
    public String toString() {
        final String phonetic = this.getPhonetic();
        if (phonetic.length() > 0) {
            return this.text() + " (" + phonetic + ")";
        }
        return this.text();
    }
    
    @Override
    public String text() {
        final StringBuilder text = new StringBuilder(64);
        final XmlCursor c = this.run.newCursor();
        c.selectPath("./*");
        while (c.toNextSelection()) {
            final XmlObject o = c.getObject();
            if (o instanceof CTRuby) {
                this.handleRuby(o, text, false);
            }
            else {
                this._getText(o, text);
            }
        }
        c.dispose();
        return text.toString();
    }
    
    public String getPhonetic() {
        final StringBuilder text = new StringBuilder(64);
        final XmlCursor c = this.run.newCursor();
        c.selectPath("./*");
        while (c.toNextSelection()) {
            final XmlObject o = c.getObject();
            if (o instanceof CTRuby) {
                this.handleRuby(o, text, true);
            }
        }
        if (this.pictureText != null && this.pictureText.length() > 0) {
            text.append("\n").append(this.pictureText).append("\n");
        }
        c.dispose();
        return text.toString();
    }
    
    private void handleRuby(final XmlObject rubyObj, final StringBuilder text, final boolean extractPhonetic) {
        final XmlCursor c = rubyObj.newCursor();
        c.selectPath(".//*");
        boolean inRT = false;
        boolean inBase = false;
        while (c.toNextSelection()) {
            final XmlObject o = c.getObject();
            if (o instanceof CTRubyContent) {
                final String tagName = o.getDomNode().getNodeName();
                if ("w:rt".equals(tagName)) {
                    inRT = true;
                }
                else {
                    if (!"w:rubyBase".equals(tagName)) {
                        continue;
                    }
                    inRT = false;
                    inBase = true;
                }
            }
            else if (extractPhonetic && inRT) {
                this._getText(o, text);
            }
            else {
                if (extractPhonetic || !inBase) {
                    continue;
                }
                this._getText(o, text);
            }
        }
        c.dispose();
    }
    
    private void _getText(final XmlObject o, final StringBuilder text) {
        if (o instanceof CTText) {
            final String tagName = o.getDomNode().getNodeName();
            if (!"w:instrText".equals(tagName)) {
                text.append(((CTText)o).getStringValue());
            }
        }
        if (o instanceof CTFldChar) {
            final CTFldChar ctfldChar = (CTFldChar)o;
            if (ctfldChar.getFldCharType() == STFldCharType.BEGIN && ctfldChar.getFfData() != null) {
                for (final CTFFCheckBox checkBox : ctfldChar.getFfData().getCheckBoxList()) {
                    text.append((checkBox.getDefault() != null && POIXMLUnits.parseOnOff(checkBox.getDefault().xgetVal())) ? "|X|" : "|_|");
                }
            }
        }
        if (o instanceof CTPTab) {
            text.append('\t');
        }
        if (o instanceof CTBr) {
            text.append('\n');
        }
        if (o instanceof CTEmpty) {
            final String tagName = o.getDomNode().getNodeName();
            if ("w:tab".equals(tagName) || "tab".equals(tagName)) {
                text.append('\t');
            }
            if ("w:br".equals(tagName) || "br".equals(tagName)) {
                text.append('\n');
            }
            if ("w:cr".equals(tagName) || "cr".equals(tagName)) {
                text.append('\n');
            }
        }
        if (o instanceof CTFtnEdnRef) {
            final CTFtnEdnRef ftn = (CTFtnEdnRef)o;
            final String footnoteRef = ftn.getDomNode().getLocalName().equals("footnoteReference") ? ("[footnoteRef:" + ftn.getId().intValue() + "]") : ("[endnoteRef:" + ftn.getId().intValue() + "]");
            text.append(footnoteRef);
        }
    }
    
    public void setTextScale(final int percentage) {
        final CTRPr pr = this.getRunProperties(true);
        final CTTextScale scale = (pr.sizeOfWArray() > 0) ? pr.getWArray(0) : pr.addNewW();
        scale.setVal(percentage);
    }
    
    public int getTextScale() {
        final CTRPr pr = this.getRunProperties(false);
        if (pr == null || pr.sizeOfWArray() == 0) {
            return 100;
        }
        final int value = POIXMLUnits.parsePercent(pr.getWArray(0).xgetVal());
        return (value == 0) ? 100 : (value / 1000);
    }
    
    public void setTextHighlightColor(final String colorName) {
        final CTRPr pr = this.getRunProperties(true);
        final CTHighlight highlight = (pr.sizeOfHighlightArray() > 0) ? pr.getHighlightArray(0) : pr.addNewHighlight();
        STHighlightColor color = highlight.xgetVal();
        if (color == null) {
            color = STHighlightColor.Factory.newInstance();
        }
        final STHighlightColor.Enum val = STHighlightColor.Enum.forString(colorName);
        if (val != null) {
            color.setStringValue(val.toString());
            highlight.xsetVal(color);
        }
    }
    
    public STHighlightColor.Enum getTextHightlightColor() {
        final CTRPr pr = this.getRunProperties(true);
        final CTHighlight highlight = (pr.sizeOfHighlightArray() > 0) ? pr.getHighlightArray(0) : pr.addNewHighlight();
        STHighlightColor color = highlight.xgetVal();
        if (color == null) {
            color = STHighlightColor.Factory.newInstance();
            color.setEnumValue(STHighlightColor.NONE);
        }
        return (STHighlightColor.Enum)color.getEnumValue();
    }
    
    public boolean isVanish() {
        final CTRPr pr = this.getRunProperties(true);
        return pr != null && pr.sizeOfVanishArray() > 0 && isCTOnOff(pr.getVanishArray(0));
    }
    
    public void setVanish(final boolean value) {
        final CTRPr pr = this.getRunProperties(true);
        final CTOnOff vanish = (pr.sizeOfVanishArray() > 0) ? pr.getVanishArray(0) : pr.addNewVanish();
        vanish.setVal(value ? STOnOff1.ON : STOnOff1.OFF);
    }
    
    public STVerticalAlignRun.Enum getVerticalAlignment() {
        final CTRPr pr = this.getRunProperties(true);
        final CTVerticalAlignRun vertAlign = (pr.sizeOfVertAlignArray() > 0) ? pr.getVertAlignArray(0) : pr.addNewVertAlign();
        STVerticalAlignRun.Enum val = vertAlign.getVal();
        if (val == null) {
            val = STVerticalAlignRun.BASELINE;
        }
        return val;
    }
    
    public void setVerticalAlignment(final String verticalAlignment) {
        final CTRPr pr = this.getRunProperties(true);
        final CTVerticalAlignRun vertAlign = (pr.sizeOfVertAlignArray() > 0) ? pr.getVertAlignArray(0) : pr.addNewVertAlign();
        STVerticalAlignRun align = vertAlign.xgetVal();
        if (align == null) {
            align = STVerticalAlignRun.Factory.newInstance();
        }
        final STVerticalAlignRun.Enum val = STVerticalAlignRun.Enum.forString(verticalAlignment);
        if (val != null) {
            align.setStringValue(val.toString());
            vertAlign.xsetVal(align);
        }
    }
    
    public STEm.Enum getEmphasisMark() {
        final CTRPr pr = this.getRunProperties(true);
        final CTEm emphasis = (pr.sizeOfEmArray() > 0) ? pr.getEmArray(0) : pr.addNewEm();
        STEm.Enum val = emphasis.getVal();
        if (val == null) {
            val = STEm.NONE;
        }
        return val;
    }
    
    public void setEmphasisMark(final String markType) {
        final CTRPr pr = this.getRunProperties(true);
        final CTEm emphasisMark = (pr.sizeOfEmArray() > 0) ? pr.getEmArray(0) : pr.addNewEm();
        STEm mark = emphasisMark.xgetVal();
        if (mark == null) {
            mark = STEm.Factory.newInstance();
        }
        final STEm.Enum val = STEm.Enum.forString(markType);
        if (val != null) {
            mark.setStringValue(val.toString());
            emphasisMark.xsetVal(mark);
        }
    }
    
    protected CTRPr getRunProperties(final boolean create) {
        CTRPr pr = this.run.isSetRPr() ? this.run.getRPr() : null;
        if (create && pr == null) {
            pr = this.run.addNewRPr();
        }
        return pr;
    }
    
    public enum FontCharRange
    {
        ascii, 
        cs, 
        eastAsia, 
        hAnsi;
    }
}
