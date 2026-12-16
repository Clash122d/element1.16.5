// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.PriorityQueue;
import org.apache.fontbox.ttf.OpenTypeFont;
import org.apache.fontbox.type1.Type1Font;
import org.apache.fontbox.FontBoxFont;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.LinkedHashMap;
import java.io.InputStream;
import java.util.Iterator;
import org.apache.fontbox.ttf.TTFParser;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.apache.fontbox.ttf.TrueTypeFont;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class FontMapperImpl implements FontMapper
{
    private static final Log LOG;
    private static final FontCache fontCache;
    private FontProvider fontProvider;
    private Map<String, FontInfo> fontInfoByName;
    private final TrueTypeFont lastResortFont;
    private final Map<String, List<String>> substitutes;
    
    FontMapperImpl() {
        (this.substitutes = new HashMap<String, List<String>>()).put("Courier", new ArrayList<String>(Arrays.asList("CourierNew", "CourierNewPSMT", "LiberationMono", "NimbusMonL-Regu")));
        this.substitutes.put("Courier-Bold", new ArrayList<String>(Arrays.asList("CourierNewPS-BoldMT", "CourierNew-Bold", "LiberationMono-Bold", "NimbusMonL-Bold")));
        this.substitutes.put("Courier-Oblique", new ArrayList<String>(Arrays.asList("CourierNewPS-ItalicMT", "CourierNew-Italic", "LiberationMono-Italic", "NimbusMonL-ReguObli")));
        this.substitutes.put("Courier-BoldOblique", new ArrayList<String>(Arrays.asList("CourierNewPS-BoldItalicMT", "CourierNew-BoldItalic", "LiberationMono-BoldItalic", "NimbusMonL-BoldObli")));
        this.substitutes.put("Helvetica", new ArrayList<String>(Arrays.asList("ArialMT", "Arial", "LiberationSans", "NimbusSanL-Regu")));
        this.substitutes.put("Helvetica-Bold", new ArrayList<String>(Arrays.asList("Arial-BoldMT", "Arial-Bold", "LiberationSans-Bold", "NimbusSanL-Bold")));
        this.substitutes.put("Helvetica-Oblique", new ArrayList<String>(Arrays.asList("Arial-ItalicMT", "Arial-Italic", "Helvetica-Italic", "LiberationSans-Italic", "NimbusSanL-ReguItal")));
        this.substitutes.put("Helvetica-BoldOblique", new ArrayList<String>(Arrays.asList("Arial-BoldItalicMT", "Helvetica-BoldItalic", "LiberationSans-BoldItalic", "NimbusSanL-BoldItal")));
        this.substitutes.put("Times-Roman", new ArrayList<String>(Arrays.asList("TimesNewRomanPSMT", "TimesNewRoman", "TimesNewRomanPS", "LiberationSerif", "NimbusRomNo9L-Regu")));
        this.substitutes.put("Times-Bold", new ArrayList<String>(Arrays.asList("TimesNewRomanPS-BoldMT", "TimesNewRomanPS-Bold", "TimesNewRoman-Bold", "LiberationSerif-Bold", "NimbusRomNo9L-Medi")));
        this.substitutes.put("Times-Italic", new ArrayList<String>(Arrays.asList("TimesNewRomanPS-ItalicMT", "TimesNewRomanPS-Italic", "TimesNewRoman-Italic", "LiberationSerif-Italic", "NimbusRomNo9L-ReguItal")));
        this.substitutes.put("Times-BoldItalic", new ArrayList<String>(Arrays.asList("TimesNewRomanPS-BoldItalicMT", "TimesNewRomanPS-BoldItalic", "TimesNewRoman-BoldItalic", "LiberationSerif-BoldItalic", "NimbusRomNo9L-MediItal")));
        this.substitutes.put("Symbol", new ArrayList<String>(Arrays.asList("Symbol", "SymbolMT", "StandardSymL")));
        this.substitutes.put("ZapfDingbats", new ArrayList<String>(Arrays.asList("ZapfDingbatsITCbyBT-Regular", "ZapfDingbatsITC", "Dingbats", "MS-Gothic")));
        for (final String baseName : Standard14Fonts.getNames()) {
            if (!this.substitutes.containsKey(baseName)) {
                final String mappedName = Standard14Fonts.getMappedFontName(baseName);
                this.substitutes.put(baseName, this.copySubstitutes(mappedName));
            }
        }
        try {
            final String ttfName = "/org/apache/pdfbox/resources/ttf/LiberationSans-Regular.ttf";
            final InputStream resourceAsStream = FontMapper.class.getResourceAsStream(ttfName);
            if (resourceAsStream == null) {
                throw new IOException("resource '" + ttfName + "' not found");
            }
            final InputStream ttfStream = new BufferedInputStream(resourceAsStream);
            final TTFParser ttfParser = new TTFParser();
            this.lastResortFont = ttfParser.parse(ttfStream);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public synchronized void setProvider(final FontProvider fontProvider) {
        this.fontInfoByName = this.createFontInfoByName(fontProvider.getFontInfo());
        this.fontProvider = fontProvider;
    }
    
    public synchronized FontProvider getProvider() {
        if (this.fontProvider == null) {
            this.setProvider(DefaultFontProvider.INSTANCE);
        }
        return this.fontProvider;
    }
    
    public FontCache getFontCache() {
        return FontMapperImpl.fontCache;
    }
    
    private Map<String, FontInfo> createFontInfoByName(final List<? extends FontInfo> fontInfoList) {
        final Map<String, FontInfo> map = new LinkedHashMap<String, FontInfo>();
        for (final FontInfo info : fontInfoList) {
            for (final String name : this.getPostScriptNames(info.getPostScriptName())) {
                map.put(name, info);
            }
        }
        return map;
    }
    
    private Set<String> getPostScriptNames(final String postScriptName) {
        final Set<String> names = new HashSet<String>();
        names.add(postScriptName);
        names.add(postScriptName.replace("-", ""));
        return names;
    }
    
    private List<String> copySubstitutes(final String postScriptName) {
        return new ArrayList<String>(this.substitutes.get(postScriptName));
    }
    
    public void addSubstitute(final String match, final String replace) {
        if (!this.substitutes.containsKey(match)) {
            this.substitutes.put(match, new ArrayList<String>());
        }
        this.substitutes.get(match).add(replace);
    }
    
    private List<String> getSubstitutes(final String postScriptName) {
        final List<String> subs = this.substitutes.get(postScriptName.replace(" ", ""));
        if (subs != null) {
            return subs;
        }
        return Collections.emptyList();
    }
    
    private String getFallbackFontName(final PDFontDescriptor fontDescriptor) {
        String fontName;
        if (fontDescriptor != null) {
            boolean isBold = false;
            final String name = fontDescriptor.getFontName();
            if (name != null) {
                final String lower = fontDescriptor.getFontName().toLowerCase();
                isBold = (lower.contains("bold") || lower.contains("black") || lower.contains("heavy"));
            }
            if (fontDescriptor.isFixedPitch()) {
                fontName = "Courier";
                if (isBold && fontDescriptor.isItalic()) {
                    fontName += "-BoldOblique";
                }
                else if (isBold) {
                    fontName += "-Bold";
                }
                else if (fontDescriptor.isItalic()) {
                    fontName += "-Oblique";
                }
            }
            else if (fontDescriptor.isSerif()) {
                fontName = "Times";
                if (isBold && fontDescriptor.isItalic()) {
                    fontName += "-BoldItalic";
                }
                else if (isBold) {
                    fontName += "-Bold";
                }
                else if (fontDescriptor.isItalic()) {
                    fontName += "-Italic";
                }
                else {
                    fontName += "-Roman";
                }
            }
            else {
                fontName = "Helvetica";
                if (isBold && fontDescriptor.isItalic()) {
                    fontName += "-BoldOblique";
                }
                else if (isBold) {
                    fontName += "-Bold";
                }
                else if (fontDescriptor.isItalic()) {
                    fontName += "-Oblique";
                }
            }
        }
        else {
            fontName = "Times-Roman";
        }
        return fontName;
    }
    
    @Override
    public FontMapping<TrueTypeFont> getTrueTypeFont(final String baseFont, final PDFontDescriptor fontDescriptor) {
        TrueTypeFont ttf = (TrueTypeFont)this.findFont(FontFormat.TTF, baseFont);
        if (ttf != null) {
            return new FontMapping<TrueTypeFont>(ttf, false);
        }
        final String fontName = this.getFallbackFontName(fontDescriptor);
        ttf = (TrueTypeFont)this.findFont(FontFormat.TTF, fontName);
        if (ttf == null) {
            ttf = this.lastResortFont;
        }
        return new FontMapping<TrueTypeFont>(ttf, true);
    }
    
    @Override
    public FontMapping<FontBoxFont> getFontBoxFont(final String baseFont, final PDFontDescriptor fontDescriptor) {
        FontBoxFont font = this.findFontBoxFont(baseFont);
        if (font != null) {
            return new FontMapping<FontBoxFont>(font, false);
        }
        final String fallbackName = this.getFallbackFontName(fontDescriptor);
        font = this.findFontBoxFont(fallbackName);
        if (font == null) {
            font = this.lastResortFont;
        }
        return new FontMapping<FontBoxFont>(font, true);
    }
    
    private FontBoxFont findFontBoxFont(final String postScriptName) {
        final Type1Font t1 = (Type1Font)this.findFont(FontFormat.PFB, postScriptName);
        if (t1 != null) {
            return t1;
        }
        final TrueTypeFont ttf = (TrueTypeFont)this.findFont(FontFormat.TTF, postScriptName);
        if (ttf != null) {
            return ttf;
        }
        final OpenTypeFont otf = (OpenTypeFont)this.findFont(FontFormat.OTF, postScriptName);
        if (otf != null) {
            return otf;
        }
        return null;
    }
    
    private FontBoxFont findFont(final FontFormat format, final String postScriptName) {
        if (postScriptName == null) {
            return null;
        }
        if (this.fontProvider == null) {
            this.getProvider();
        }
        FontInfo info = this.getFont(format, postScriptName);
        if (info != null) {
            return info.getFont();
        }
        info = this.getFont(format, postScriptName.replace("-", ""));
        if (info != null) {
            return info.getFont();
        }
        for (final String substituteName : this.getSubstitutes(postScriptName)) {
            info = this.getFont(format, substituteName);
            if (info != null) {
                return info.getFont();
            }
        }
        info = this.getFont(format, postScriptName.replace(",", "-"));
        if (info != null) {
            return info.getFont();
        }
        info = this.getFont(format, postScriptName + "-Regular");
        if (info != null) {
            return info.getFont();
        }
        return null;
    }
    
    private FontInfo getFont(final FontFormat format, String postScriptName) {
        if (postScriptName.contains("+")) {
            postScriptName = postScriptName.substring(postScriptName.indexOf(43) + 1);
        }
        final FontInfo info = this.fontInfoByName.get(postScriptName);
        if (info != null && info.getFormat() == format) {
            if (FontMapperImpl.LOG.isDebugEnabled()) {
                FontMapperImpl.LOG.debug(String.format("getFont('%s','%s') returns %s", format, postScriptName, info));
            }
            return info;
        }
        return null;
    }
    
    @Override
    public CIDFontMapping getCIDFont(final String baseFont, final PDFontDescriptor fontDescriptor, final PDCIDSystemInfo cidSystemInfo) {
        final OpenTypeFont otf1 = (OpenTypeFont)this.findFont(FontFormat.OTF, baseFont);
        if (otf1 != null) {
            return new CIDFontMapping(otf1, null, false);
        }
        final TrueTypeFont ttf = (TrueTypeFont)this.findFont(FontFormat.TTF, baseFont);
        if (ttf != null) {
            return new CIDFontMapping(null, ttf, false);
        }
        if (cidSystemInfo != null) {
            final String collection = cidSystemInfo.getRegistry() + "-" + cidSystemInfo.getOrdering();
            if (collection.equals("Adobe-GB1") || collection.equals("Adobe-CNS1") || collection.equals("Adobe-Japan1") || collection.equals("Adobe-Korea1")) {
                final PriorityQueue<FontMatch> queue = this.getFontMatches(fontDescriptor, cidSystemInfo);
                final FontMatch bestMatch = queue.poll();
                if (bestMatch != null) {
                    if (FontMapperImpl.LOG.isDebugEnabled()) {
                        FontMapperImpl.LOG.debug("Best match for '" + baseFont + "': " + bestMatch.info);
                    }
                    final FontBoxFont font = bestMatch.info.getFont();
                    if (font instanceof OpenTypeFont) {
                        return new CIDFontMapping((OpenTypeFont)font, null, true);
                    }
                    if (font != null) {
                        return new CIDFontMapping(null, font, true);
                    }
                }
            }
        }
        return new CIDFontMapping(null, this.lastResortFont, true);
    }
    
    private PriorityQueue<FontMatch> getFontMatches(final PDFontDescriptor fontDescriptor, final PDCIDSystemInfo cidSystemInfo) {
        final PriorityQueue<FontMatch> queue = new PriorityQueue<FontMatch>(20);
        for (final FontInfo info : this.fontInfoByName.values()) {
            if (cidSystemInfo != null && !this.isCharSetMatch(cidSystemInfo, info)) {
                continue;
            }
            final FontMatch match = new FontMatch(info);
            if (fontDescriptor.getPanose() != null && info.getPanose() != null) {
                final PDPanoseClassification panose = fontDescriptor.getPanose().getPanose();
                if (panose.getFamilyKind() == info.getPanose().getFamilyKind()) {
                    if (panose.getFamilyKind() == 0 && (info.getPostScriptName().toLowerCase().contains("barcode") || info.getPostScriptName().startsWith("Code")) && !this.probablyBarcodeFont(fontDescriptor)) {
                        continue;
                    }
                    if (panose.getSerifStyle() == info.getPanose().getSerifStyle()) {
                        final FontMatch fontMatch = match;
                        fontMatch.score += 2.0;
                    }
                    else if (panose.getSerifStyle() >= 2 && panose.getSerifStyle() <= 5 && info.getPanose().getSerifStyle() >= 2 && info.getPanose().getSerifStyle() <= 5) {
                        final FontMatch fontMatch2 = match;
                        ++fontMatch2.score;
                    }
                    else if (panose.getSerifStyle() >= 11 && panose.getSerifStyle() <= 13 && info.getPanose().getSerifStyle() >= 11 && info.getPanose().getSerifStyle() <= 13) {
                        final FontMatch fontMatch3 = match;
                        ++fontMatch3.score;
                    }
                    else if (panose.getSerifStyle() != 0 && info.getPanose().getSerifStyle() != 0) {
                        final FontMatch fontMatch4 = match;
                        --fontMatch4.score;
                    }
                    int weight = info.getPanose().getWeight();
                    final int weightClass = info.getWeightClassAsPanose();
                    if (Math.abs(weight - weightClass) > 2) {
                        weight = weightClass;
                    }
                    if (panose.getWeight() == weight) {
                        final FontMatch fontMatch5 = match;
                        fontMatch5.score += 2.0;
                    }
                    else if (panose.getWeight() > 1 && weight > 1) {
                        final float dist = (float)Math.abs(panose.getWeight() - weight);
                        final FontMatch fontMatch6 = match;
                        fontMatch6.score += 1.0 - dist * 0.5;
                    }
                }
            }
            else if (fontDescriptor.getFontWeight() > 0.0f && info.getWeightClass() > 0) {
                final float dist2 = Math.abs(fontDescriptor.getFontWeight() - info.getWeightClass());
                final FontMatch fontMatch7 = match;
                fontMatch7.score += 1.0 - dist2 / 100.0f * 0.5;
            }
            queue.add(match);
        }
        return queue;
    }
    
    private boolean probablyBarcodeFont(final PDFontDescriptor fontDescriptor) {
        String ff = fontDescriptor.getFontFamily();
        if (ff == null) {
            ff = "";
        }
        String fn = fontDescriptor.getFontName();
        if (fn == null) {
            fn = "";
        }
        return ff.startsWith("Code") || ff.toLowerCase().contains("barcode") || fn.startsWith("Code") || fn.toLowerCase().contains("barcode");
    }
    
    private boolean isCharSetMatch(final PDCIDSystemInfo cidSystemInfo, final FontInfo info) {
        if (info.getCIDSystemInfo() != null) {
            return info.getCIDSystemInfo().getRegistry().equals(cidSystemInfo.getRegistry()) && info.getCIDSystemInfo().getOrdering().equals(cidSystemInfo.getOrdering());
        }
        long codePageRange = info.getCodePageRange();
        final long JIS_JAPAN = 131072L;
        final long CHINESE_SIMPLIFIED = 262144L;
        final long KOREAN_WANSUNG = 524288L;
        final long CHINESE_TRADITIONAL = 1048576L;
        final long KOREAN_JOHAB = 2097152L;
        if ("MalgunGothic-Semilight".equals(info.getPostScriptName())) {
            codePageRange &= ~(JIS_JAPAN | CHINESE_SIMPLIFIED | CHINESE_TRADITIONAL);
        }
        return (cidSystemInfo.getOrdering().equals("GB1") && (codePageRange & CHINESE_SIMPLIFIED) == CHINESE_SIMPLIFIED) || (cidSystemInfo.getOrdering().equals("CNS1") && (codePageRange & CHINESE_TRADITIONAL) == CHINESE_TRADITIONAL) || (cidSystemInfo.getOrdering().equals("Japan1") && (codePageRange & JIS_JAPAN) == JIS_JAPAN) || (cidSystemInfo.getOrdering().equals("Korea1") && ((codePageRange & KOREAN_WANSUNG) == KOREAN_WANSUNG || (codePageRange & KOREAN_JOHAB) == KOREAN_JOHAB));
    }
    
    private FontMatch printMatches(final PriorityQueue<FontMatch> queue) {
        final FontMatch bestMatch = queue.peek();
        System.out.println("-------");
        while (!queue.isEmpty()) {
            final FontMatch match = queue.poll();
            final FontInfo info = match.info;
            System.out.println(match.score + " | " + info.getMacStyle() + " " + info.getFamilyClass() + " " + info.getPanose() + " " + info.getCIDSystemInfo() + " " + info.getPostScriptName() + " " + info.getFormat());
        }
        System.out.println("-------");
        return bestMatch;
    }
    
    static {
        LOG = LogFactory.getLog(FontMapperImpl.class);
        fontCache = new FontCache();
    }
    
    private static class DefaultFontProvider
    {
        private static final FontProvider INSTANCE;
        
        static {
            INSTANCE = new FileSystemFontProvider(FontMapperImpl.fontCache);
        }
    }
    
    private static class FontMatch implements Comparable<FontMatch>
    {
        double score;
        final FontInfo info;
        
        FontMatch(final FontInfo info) {
            this.info = info;
        }
        
        @Override
        public int compareTo(final FontMatch match) {
            return Double.compare(match.score, this.score);
        }
    }
}
