// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ooxml.util;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import java.util.Locale;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STMeasurementOrPercent;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedHpsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHpsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedTwipsMeasure;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextPoint;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate32;
import org.openxmlformats.schemas.drawingml.x2006.chart.STHPercent;
import org.openxmlformats.schemas.drawingml.x2006.chart.STDepthPercent;
import org.openxmlformats.schemas.drawingml.x2006.chart.STOverlap;
import org.openxmlformats.schemas.drawingml.x2006.chart.STGapAmount;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTextScale;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumberOrPercent;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextFontScalePercentOrPercentString;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextSpacingPercentOrPercentString;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextBulletSizePercent;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveFixedPercentage;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositivePercentage;

public class POIXMLUnits
{
    public static int parsePercent(final STPositivePercentage pctUnion) {
        return parsePercentInner(pctUnion, 1);
    }
    
    public static int parsePercent(final STPositiveFixedPercentage pctUnion) {
        return parsePercentInner(pctUnion, 1);
    }
    
    public static int parsePercent(final STPercentage pctUnion) {
        return parsePercentInner(pctUnion, 1);
    }
    
    public static int parsePercent(final STTextBulletSizePercent pctUnion) {
        return parsePercentInner(pctUnion, 1);
    }
    
    public static int parsePercent(final STTextSpacingPercentOrPercentString pctUnion) {
        return parsePercentInner(pctUnion, 1);
    }
    
    public static int parsePercent(final STTextFontScalePercentOrPercentString pctUnion) {
        return parsePercentInner(pctUnion, 1);
    }
    
    public static int parsePercent(final STDecimalNumberOrPercent pctUnion) {
        return parsePercentInner(pctUnion, 1000);
    }
    
    public static int parsePercent(final STTextScale pctUnion) {
        return parsePercentInner(pctUnion, 1000);
    }
    
    public static int parsePercent(final STGapAmount pctUnion) {
        return parsePercentInner(pctUnion, 1000);
    }
    
    public static int parsePercent(final STOverlap pctUnion) {
        return parsePercentInner((XmlAnySimpleType)pctUnion, 1000);
    }
    
    public static int parsePercent(final STDepthPercent pctUnion) {
        return parsePercentInner((XmlAnySimpleType)pctUnion, 1000);
    }
    
    public static int parsePercent(final STHPercent pctUnion) {
        return parsePercentInner((XmlAnySimpleType)pctUnion, 1000);
    }
    
    private static int parsePercentInner(final XmlAnySimpleType pctUnion, final int noUnitScale) {
        final String strVal = pctUnion.getStringValue();
        if (strVal.endsWith("%")) {
            return Integer.parseInt(strVal.substring(0, strVal.length() - 1)) * 1000;
        }
        return Integer.parseInt(strVal) * noUnitScale;
    }
    
    public static long parseLength(final STCoordinate32 coordUnion) {
        return parseLengthInner(coordUnion, 1.0);
    }
    
    public static long parseLength(final STCoordinate coordUnion) {
        return parseLengthInner(coordUnion, 1.0);
    }
    
    public static long parseLength(final STTextPoint coordUnion) {
        return parseLengthInner(coordUnion, 127.0);
    }
    
    public static long parseLength(final STTwipsMeasure coordUnion) {
        return parseLengthInner(coordUnion, 635.0);
    }
    
    public static long parseLength(final STSignedTwipsMeasure coordUnion) {
        return parseLengthInner(coordUnion, 635.0);
    }
    
    public static long parseLength(final STHpsMeasure coordUnion) {
        return parseLengthInner(coordUnion, 25400.0);
    }
    
    public static long parseLength(final STSignedHpsMeasure coordUnion) {
        return parseLengthInner(coordUnion, 25400.0);
    }
    
    public static long parseLength(final STMeasurementOrPercent coordUnion) {
        if (coordUnion.getStringValue().endsWith("%")) {
            return -1L;
        }
        return parseLengthInner(coordUnion, 635.0);
    }
    
    private static long parseLengthInner(final XmlAnySimpleType coordUnion, final double noUnitEmuFactor) {
        final String strVal = coordUnion.getStringValue().toLowerCase(Locale.ROOT);
        final double digVal = Double.parseDouble(strVal.replaceAll("(mm|cm|in|pt|pc|pi)", ""));
        long emu = 0L;
        if (strVal.endsWith("mm")) {
            emu = (long)(digVal / 10.0 / 2.5399999618530273 * 914400.0);
        }
        else if (strVal.endsWith("cm")) {
            emu = (long)(digVal / 2.5399999618530273 * 914400.0);
        }
        else if (strVal.endsWith("in")) {
            emu = (long)(digVal * 914400.0);
        }
        else if (strVal.endsWith("pc") || strVal.endsWith("pi")) {
            emu = (long)(digVal * 0.16599999368190765 * 914400.0);
        }
        else if (strVal.endsWith("pt")) {
            emu = (long)(digVal * 12700.0);
        }
        else {
            emu = (long)(digVal * noUnitEmuFactor);
        }
        return emu;
    }
    
    public static boolean parseOnOff(final CTOnOff onOff) {
        return onOff != null && (!onOff.isSetVal() || parseOnOff(onOff.xgetVal()));
    }
    
    public static boolean parseOnOff(final STOnOff onOff) {
        if (onOff == null) {
            return false;
        }
        final String str = onOff.getStringValue();
        return "true".equalsIgnoreCase(str) || "on".equalsIgnoreCase(str) || "x".equalsIgnoreCase(str) || "1".equals(str);
    }
}
