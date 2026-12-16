// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.usermodel;

import org.apache.poi.sl.usermodel.AbstractColorStyle;
import org.apache.poi.util.POILogFactory;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveFixedPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.apache.xmlbeans.XmlCursor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontReference;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSystemColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.apache.poi.sl.usermodel.PresetColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetColor;
import org.apache.poi.ooxml.util.POIXMLUnits;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHslColor;
import org.apache.poi.sl.usermodel.ColorStyle;
import org.apache.poi.sl.draw.DrawPaint;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import java.awt.Color;
import org.apache.xmlbeans.XmlObject;
import javax.xml.namespace.QName;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.Internal;

@Internal
public class XSLFColor
{
    private static final POILogger LOGGER;
    private static final QName VAL_ATTR;
    private final XmlObject _xmlObject;
    private final Color _color;
    private final CTSchemeColor _phClr;
    private final XSLFSheet _sheet;
    
    public XSLFColor(final XmlObject obj, final XSLFTheme theme, final CTSchemeColor phClr, final XSLFSheet sheet) {
        this._xmlObject = obj;
        this._phClr = phClr;
        this._sheet = sheet;
        this._color = this.toColor(obj, theme);
    }
    
    @Internal
    public XmlObject getXmlObject() {
        return this._xmlObject;
    }
    
    public Color getColor() {
        return DrawPaint.applyColorTransform(this.getColorStyle());
    }
    
    public ColorStyle getColorStyle() {
        return new XSLFColorStyle(this._xmlObject, this._color, this._phClr);
    }
    
    private Color toColor(final CTHslColor hsl) {
        return DrawPaint.HSL2RGB(hsl.getHue2() / 60000.0, POIXMLUnits.parsePercent(hsl.xgetSat2()) / 1000.0, POIXMLUnits.parsePercent(hsl.xgetLum2()) / 1000.0, 1.0);
    }
    
    private Color toColor(final CTPresetColor prst) {
        final String colorName = prst.getVal().toString();
        final PresetColor pc = PresetColor.valueOfOoxmlId(colorName);
        return (pc != null) ? pc.color : null;
    }
    
    private Color toColor(final CTSchemeColor schemeColor, final XSLFTheme theme) {
        String colorRef = schemeColor.getVal().toString();
        if (this._phClr != null) {
            colorRef = this._phClr.getVal().toString();
        }
        final CTColor ctColor = (theme == null) ? null : theme.getCTColor(this._sheet.mapSchemeColor(colorRef));
        return (ctColor != null) ? this.toColor(ctColor, null) : null;
    }
    
    private Color toColor(final CTScRgbColor scrgb) {
        return DrawPaint.SCRGB2RGB(POIXMLUnits.parsePercent(scrgb.xgetR()) / 100000.0, POIXMLUnits.parsePercent(scrgb.xgetG()) / 100000.0, POIXMLUnits.parsePercent(scrgb.xgetB()) / 100000.0);
    }
    
    private Color toColor(final CTSRgbColor srgb) {
        final byte[] val = srgb.getVal();
        return new Color(0xFF & val[0], 0xFF & val[1], 0xFF & val[2]);
    }
    
    private Color toColor(final CTSystemColor sys) {
        if (sys.isSetLastClr()) {
            final byte[] val = sys.getLastClr();
            return new Color(0xFF & val[0], 0xFF & val[1], 0xFF & val[2]);
        }
        final String colorName = sys.getVal().toString();
        final PresetColor pc = PresetColor.valueOfOoxmlId(colorName);
        return (pc != null && pc.color != null) ? pc.color : Color.black;
    }
    
    private Color toColor(final XmlObject obj, final XSLFTheme theme) {
        if (obj == null) {
            return (this._phClr == null) ? null : this.toColor(this._phClr, theme);
        }
        final XmlCursor cur = obj.newCursor();
        Color color = null;
        try {
            XmlObject ch;
            for (int idx = 0; color == null && (ch = nextObject(obj, cur, idx)) != null; ++idx) {
                if (ch instanceof CTHslColor) {
                    color = this.toColor((CTHslColor)ch);
                }
                else if (ch instanceof CTPresetColor) {
                    color = this.toColor((CTPresetColor)ch);
                }
                else if (ch instanceof CTSchemeColor) {
                    color = this.toColor((CTSchemeColor)ch, theme);
                }
                else if (ch instanceof CTScRgbColor) {
                    color = this.toColor((CTScRgbColor)ch);
                }
                else if (ch instanceof CTSRgbColor) {
                    color = this.toColor((CTSRgbColor)ch);
                }
                else if (ch instanceof CTSystemColor) {
                    color = this.toColor((CTSystemColor)ch);
                }
                else if (!(ch instanceof CTFontReference) && idx > 0) {
                    throw new IllegalArgumentException("Unexpected color choice: " + ch.getClass());
                }
            }
        }
        finally {
            cur.dispose();
        }
        return color;
    }
    
    private static XmlObject nextObject(final XmlObject obj, final XmlCursor cur, final int idx) {
        switch (idx) {
            case 0: {
                return obj;
            }
            case 1: {
                return cur.toFirstChild() ? cur.getObject() : null;
            }
            default: {
                return cur.toNextSibling() ? cur.getObject() : null;
            }
        }
    }
    
    @Internal
    protected void setColor(final Color color) {
        if (!(this._xmlObject instanceof CTSolidColorFillProperties)) {
            XSLFColor.LOGGER.log(7, "XSLFColor.setColor currently only supports CTSolidColorFillProperties");
            return;
        }
        final CTSolidColorFillProperties fill = (CTSolidColorFillProperties)this._xmlObject;
        if (fill.isSetSrgbClr()) {
            fill.unsetSrgbClr();
        }
        if (fill.isSetScrgbClr()) {
            fill.unsetScrgbClr();
        }
        if (fill.isSetHslClr()) {
            fill.unsetHslClr();
        }
        if (fill.isSetPrstClr()) {
            fill.unsetPrstClr();
        }
        if (fill.isSetSchemeClr()) {
            fill.unsetSchemeClr();
        }
        if (fill.isSetSysClr()) {
            fill.unsetSysClr();
        }
        final float[] rgbaf = color.getRGBComponents(null);
        final boolean addAlpha = rgbaf.length == 4 && rgbaf[3] < 1.0f;
        CTPositiveFixedPercentage alphaPct;
        if (isInt(rgbaf[0]) && isInt(rgbaf[1]) && isInt(rgbaf[2])) {
            final CTSRgbColor rgb = fill.addNewSrgbClr();
            final byte[] rgbBytes = { (byte)color.getRed(), (byte)color.getGreen(), (byte)color.getBlue() };
            rgb.setVal(rgbBytes);
            alphaPct = (addAlpha ? rgb.addNewAlpha() : null);
        }
        else {
            final CTScRgbColor rgb2 = fill.addNewScrgbClr();
            final double[] scRGB = DrawPaint.RGB2SCRGB(color);
            rgb2.setR((int)Math.rint(scRGB[0] * 100000.0));
            rgb2.setG((int)Math.rint(scRGB[1] * 100000.0));
            rgb2.setB((int)Math.rint(scRGB[2] * 100000.0));
            alphaPct = (addAlpha ? rgb2.addNewAlpha() : null);
        }
        if (alphaPct != null) {
            alphaPct.setVal((int)Math.rint(rgbaf[3] * 100000.0f));
        }
    }
    
    private static boolean isInt(final float f) {
        return Math.abs(f * 255.0 - Math.rint(f * 255.0)) < 1.0E-5;
    }
    
    private static int getRawValue(final CTSchemeColor phClr, final XmlObject xmlObject, final String elem) {
        for (final XmlObject obj : new XmlObject[] { xmlObject, phClr }) {
            if (obj != null) {
                final XmlCursor cur = obj.newCursor();
                try {
                    if (cur.toChild("http://schemas.openxmlformats.org/drawingml/2006/main", elem) || (cur.toFirstChild() && cur.toChild("http://schemas.openxmlformats.org/drawingml/2006/main", elem))) {
                        final String str = cur.getAttributeText(XSLFColor.VAL_ATTR);
                        if (str != null && !"".equals(str)) {
                            return Integer.parseInt(str);
                        }
                    }
                }
                finally {
                    cur.dispose();
                }
            }
        }
        return -1;
    }
    
    private int getPercentageValue(final String elem) {
        final int val = getRawValue(this._phClr, this._xmlObject, elem);
        return (val == -1) ? val : (val / 1000);
    }
    
    int getAlpha() {
        return this.getPercentageValue("alpha");
    }
    
    int getAlphaMod() {
        return this.getPercentageValue("alphaMod");
    }
    
    int getAlphaOff() {
        return this.getPercentageValue("alphaOff");
    }
    
    int getHue() {
        final int val = getRawValue(this._phClr, this._xmlObject, "hue");
        return (val == -1) ? val : (val / 60000);
    }
    
    int getHueMod() {
        return this.getPercentageValue("hueMod");
    }
    
    int getHueOff() {
        return this.getPercentageValue("hueOff");
    }
    
    int getLum() {
        return this.getPercentageValue("lum");
    }
    
    int getLumMod() {
        return this.getPercentageValue("lumMod");
    }
    
    int getLumOff() {
        return this.getPercentageValue("lumOff");
    }
    
    int getSat() {
        return this.getPercentageValue("sat");
    }
    
    int getSatMod() {
        return this.getPercentageValue("satMod");
    }
    
    int getSatOff() {
        return this.getPercentageValue("satOff");
    }
    
    int getRed() {
        return this.getPercentageValue("red");
    }
    
    int getRedMod() {
        return this.getPercentageValue("redMod");
    }
    
    int getRedOff() {
        return this.getPercentageValue("redOff");
    }
    
    int getGreen() {
        return this.getPercentageValue("green");
    }
    
    int getGreenMod() {
        return this.getPercentageValue("greenMod");
    }
    
    int getGreenOff() {
        return this.getPercentageValue("greenOff");
    }
    
    int getBlue() {
        return this.getPercentageValue("blue");
    }
    
    int getBlueMod() {
        return this.getPercentageValue("blueMod");
    }
    
    int getBlueOff() {
        return this.getPercentageValue("blueOff");
    }
    
    public int getShade() {
        return this.getPercentageValue("shade");
    }
    
    public int getTint() {
        return this.getPercentageValue("tint");
    }
    
    static {
        LOGGER = POILogFactory.getLogger(XSLFColor.class);
        VAL_ATTR = new QName("val");
    }
    
    private static class XSLFColorStyle extends AbstractColorStyle
    {
        private final XmlObject xmlObject;
        private final Color color;
        private final CTSchemeColor phClr;
        
        XSLFColorStyle(final XmlObject xmlObject, final Color color, final CTSchemeColor phClr) {
            this.xmlObject = xmlObject;
            this.color = color;
            this.phClr = phClr;
        }
        
        @Override
        public Color getColor() {
            return this.color;
        }
        
        @Override
        public int getAlpha() {
            return getRawValue(this.phClr, this.xmlObject, "alpha");
        }
        
        @Override
        public int getHueOff() {
            return getRawValue(this.phClr, this.xmlObject, "hueOff");
        }
        
        @Override
        public int getHueMod() {
            return getRawValue(this.phClr, this.xmlObject, "hueMod");
        }
        
        @Override
        public int getSatOff() {
            return getRawValue(this.phClr, this.xmlObject, "satOff");
        }
        
        @Override
        public int getSatMod() {
            return getRawValue(this.phClr, this.xmlObject, "satMod");
        }
        
        @Override
        public int getLumOff() {
            return getRawValue(this.phClr, this.xmlObject, "lumOff");
        }
        
        @Override
        public int getLumMod() {
            return getRawValue(this.phClr, this.xmlObject, "lumMod");
        }
        
        @Override
        public int getShade() {
            return getRawValue(this.phClr, this.xmlObject, "shade");
        }
        
        @Override
        public int getTint() {
            return getRawValue(this.phClr, this.xmlObject, "tint");
        }
    }
}
