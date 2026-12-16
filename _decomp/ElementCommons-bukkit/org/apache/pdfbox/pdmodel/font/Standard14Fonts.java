// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.util.HashMap;
import java.util.Collections;
import java.util.Set;
import java.io.InputStream;
import org.apache.fontbox.afm.AFMParser;
import java.io.BufferedInputStream;
import java.io.IOException;
import org.apache.fontbox.afm.FontMetrics;
import java.util.Map;

final class Standard14Fonts
{
    private static final Map<String, String> ALIASES;
    private static final Map<String, FontMetrics> FONTS;
    
    private Standard14Fonts() {
    }
    
    private static void loadMetrics(final String fontName) throws IOException {
        final String resourceName = "/org/apache/pdfbox/resources/afm/" + fontName + ".afm";
        final InputStream resourceAsStream = PDType1Font.class.getResourceAsStream(resourceName);
        if (resourceAsStream == null) {
            throw new IOException("resource '" + resourceName + "' not found");
        }
        final InputStream afmStream = new BufferedInputStream(resourceAsStream);
        try {
            final AFMParser parser = new AFMParser(afmStream);
            final FontMetrics metric = parser.parse(true);
            Standard14Fonts.FONTS.put(fontName, metric);
        }
        finally {
            afmStream.close();
        }
    }
    
    private static void mapName(final String baseName) {
        Standard14Fonts.ALIASES.put(baseName, baseName);
    }
    
    private static void mapName(final String alias, final String baseName) {
        Standard14Fonts.ALIASES.put(alias, baseName);
    }
    
    public static FontMetrics getAFM(final String fontName) {
        final String baseName = Standard14Fonts.ALIASES.get(fontName);
        if (baseName == null) {
            return null;
        }
        if (Standard14Fonts.FONTS.get(baseName) == null) {
            synchronized (Standard14Fonts.FONTS) {
                if (Standard14Fonts.FONTS.get(baseName) == null) {
                    try {
                        loadMetrics(baseName);
                    }
                    catch (final IOException ex) {
                        throw new IllegalArgumentException(ex);
                    }
                }
            }
        }
        return Standard14Fonts.FONTS.get(baseName);
    }
    
    public static boolean containsName(final String fontName) {
        return Standard14Fonts.ALIASES.containsKey(fontName);
    }
    
    public static Set<String> getNames() {
        return Collections.unmodifiableSet((Set<? extends String>)Standard14Fonts.ALIASES.keySet());
    }
    
    public static String getMappedFontName(final String fontName) {
        return Standard14Fonts.ALIASES.get(fontName);
    }
    
    static {
        ALIASES = new HashMap<String, String>(38);
        FONTS = new HashMap<String, FontMetrics>(14);
        mapName("Courier-Bold");
        mapName("Courier-BoldOblique");
        mapName("Courier");
        mapName("Courier-Oblique");
        mapName("Helvetica");
        mapName("Helvetica-Bold");
        mapName("Helvetica-BoldOblique");
        mapName("Helvetica-Oblique");
        mapName("Symbol");
        mapName("Times-Bold");
        mapName("Times-BoldItalic");
        mapName("Times-Italic");
        mapName("Times-Roman");
        mapName("ZapfDingbats");
        mapName("CourierCourierNew", "Courier");
        mapName("CourierNew", "Courier");
        mapName("CourierNew,Italic", "Courier-Oblique");
        mapName("CourierNew,Bold", "Courier-Bold");
        mapName("CourierNew,BoldItalic", "Courier-BoldOblique");
        mapName("Arial", "Helvetica");
        mapName("Arial,Italic", "Helvetica-Oblique");
        mapName("Arial,Bold", "Helvetica-Bold");
        mapName("Arial,BoldItalic", "Helvetica-BoldOblique");
        mapName("TimesNewRoman", "Times-Roman");
        mapName("TimesNewRoman,Italic", "Times-Italic");
        mapName("TimesNewRoman,Bold", "Times-Bold");
        mapName("TimesNewRoman,BoldItalic", "Times-BoldItalic");
        mapName("Symbol,Italic", "Symbol");
        mapName("Symbol,Bold", "Symbol");
        mapName("Symbol,BoldItalic", "Symbol");
        mapName("Times", "Times-Roman");
        mapName("Times,Italic", "Times-Italic");
        mapName("Times,Bold", "Times-Bold");
        mapName("Times,BoldItalic", "Times-BoldItalic");
        mapName("ArialMT", "Helvetica");
        mapName("Arial-ItalicMT", "Helvetica-Oblique");
        mapName("Arial-BoldMT", "Helvetica-Bold");
        mapName("Arial-BoldItalicMT", "Helvetica-BoldOblique");
    }
}
