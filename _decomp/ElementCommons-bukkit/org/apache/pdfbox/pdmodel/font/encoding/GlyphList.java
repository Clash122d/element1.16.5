// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font.encoding;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.io.InputStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.IOException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class GlyphList
{
    private static final Log LOG;
    private static final GlyphList DEFAULT;
    private static final GlyphList ZAPF_DINGBATS;
    private final Map<String, String> nameToUnicode;
    private final Map<String, String> unicodeToName;
    private final Map<String, String> uniNameToUnicodeCache;
    
    private static GlyphList load(final String filename, final int numberOfEntries) {
        final String path = "/org/apache/pdfbox/resources/glyphlist/" + filename;
        InputStream resourceAsStream = null;
        try {
            resourceAsStream = GlyphList.class.getResourceAsStream(path);
            if (resourceAsStream == null) {
                throw new IOException("GlyphList '" + path + "' not found");
            }
            return new GlyphList(resourceAsStream, numberOfEntries);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            IOUtils.closeQuietly(resourceAsStream);
        }
    }
    
    public static GlyphList getAdobeGlyphList() {
        return GlyphList.DEFAULT;
    }
    
    public static GlyphList getZapfDingbats() {
        return GlyphList.ZAPF_DINGBATS;
    }
    
    public GlyphList(final InputStream input, final int numberOfEntries) throws IOException {
        this.uniNameToUnicodeCache = new ConcurrentHashMap<String, String>();
        this.nameToUnicode = new HashMap<String, String>(numberOfEntries);
        this.unicodeToName = new HashMap<String, String>(numberOfEntries);
        this.loadList(input);
    }
    
    public GlyphList(final GlyphList glyphList, final InputStream input) throws IOException {
        this.uniNameToUnicodeCache = new ConcurrentHashMap<String, String>();
        this.nameToUnicode = new HashMap<String, String>(glyphList.nameToUnicode);
        this.unicodeToName = new HashMap<String, String>(glyphList.unicodeToName);
        this.loadList(input);
    }
    
    private void loadList(final InputStream input) throws IOException {
        final BufferedReader in = new BufferedReader(new InputStreamReader(input, "ISO-8859-1"));
        try {
            while (in.ready()) {
                final String line = in.readLine();
                if (line != null && !line.startsWith("#")) {
                    final String[] parts = line.split(";");
                    if (parts.length < 2) {
                        throw new IOException("Invalid glyph list entry: " + line);
                    }
                    final String name = parts[0];
                    final String[] unicodeList = parts[1].split(" ");
                    if (this.nameToUnicode.containsKey(name)) {
                        GlyphList.LOG.warn("duplicate value for " + name + " -> " + parts[1] + " " + this.nameToUnicode.get(name));
                    }
                    final int[] codePoints = new int[unicodeList.length];
                    int index = 0;
                    for (final String hex : unicodeList) {
                        codePoints[index++] = Integer.parseInt(hex, 16);
                    }
                    final String string = new String(codePoints, 0, codePoints.length);
                    this.nameToUnicode.put(name, string);
                    final boolean forceOverride = WinAnsiEncoding.INSTANCE.contains(name) || MacRomanEncoding.INSTANCE.contains(name) || MacExpertEncoding.INSTANCE.contains(name) || SymbolEncoding.INSTANCE.contains(name) || ZapfDingbatsEncoding.INSTANCE.contains(name);
                    if (this.unicodeToName.containsKey(string) && !forceOverride) {
                        continue;
                    }
                    this.unicodeToName.put(string, name);
                }
            }
        }
        finally {
            in.close();
        }
    }
    
    public String codePointToName(final int codePoint) {
        final String name = this.unicodeToName.get(new String(new int[] { codePoint }, 0, 1));
        if (name == null) {
            return ".notdef";
        }
        return name;
    }
    
    public String sequenceToName(final String unicodeSequence) {
        final String name = this.unicodeToName.get(unicodeSequence);
        if (name == null) {
            return ".notdef";
        }
        return name;
    }
    
    public String toUnicode(final String name) {
        if (name == null) {
            return null;
        }
        String unicode = this.nameToUnicode.get(name);
        if (unicode != null) {
            return unicode;
        }
        unicode = this.uniNameToUnicodeCache.get(name);
        if (unicode == null) {
            if (name.indexOf(46) > 0) {
                unicode = this.toUnicode(name.substring(0, name.indexOf(46)));
            }
            else if (name.startsWith("uni") && name.length() == 7) {
                final int nameLength = name.length();
                final StringBuilder uniStr = new StringBuilder();
                try {
                    for (int chPos = 3; chPos + 4 <= nameLength; chPos += 4) {
                        final int codePoint = Integer.parseInt(name.substring(chPos, chPos + 4), 16);
                        if (codePoint > 55295 && codePoint < 57344) {
                            GlyphList.LOG.warn("Unicode character name with disallowed code area: " + name);
                        }
                        else {
                            uniStr.append((char)codePoint);
                        }
                    }
                    unicode = uniStr.toString();
                }
                catch (final NumberFormatException nfe) {
                    GlyphList.LOG.warn("Not a number in Unicode character name: " + name);
                }
            }
            else if (name.startsWith("u") && name.length() == 5) {
                try {
                    final int codePoint2 = Integer.parseInt(name.substring(1), 16);
                    if (codePoint2 > 55295 && codePoint2 < 57344) {
                        GlyphList.LOG.warn("Unicode character name with disallowed code area: " + name);
                    }
                    else {
                        unicode = String.valueOf((char)codePoint2);
                    }
                }
                catch (final NumberFormatException nfe2) {
                    GlyphList.LOG.warn("Not a number in Unicode character name: " + name);
                }
            }
            if (unicode != null) {
                this.uniNameToUnicodeCache.put(name, unicode);
            }
        }
        return unicode;
    }
    
    static {
        LOG = LogFactory.getLog(GlyphList.class);
        DEFAULT = load("glyphlist.txt", 4281);
        ZAPF_DINGBATS = load("zapfdingbats.txt", 201);
        try {
            final String location = System.getProperty("glyphlist_ext");
            if (location != null) {
                throw new UnsupportedOperationException("glyphlist_ext is no longer supported, use GlyphList.DEFAULT.addGlyphs(Properties) instead");
            }
        }
        catch (final SecurityException ex) {}
    }
}
