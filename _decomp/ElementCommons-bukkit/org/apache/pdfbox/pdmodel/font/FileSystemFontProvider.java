// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import org.apache.fontbox.FontBoxFont;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.InputStream;
import org.apache.fontbox.type1.Type1Font;
import java.io.FileInputStream;
import org.apache.fontbox.ttf.NamingTable;
import org.apache.fontbox.cff.CFFFont;
import org.apache.pdfbox.util.Charsets;
import org.apache.fontbox.ttf.TTFTable;
import org.apache.fontbox.cff.CFFCIDFont;
import org.apache.fontbox.ttf.OpenTypeFont;
import org.apache.fontbox.ttf.TTFParser;
import org.apache.fontbox.ttf.OTFParser;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.fontbox.ttf.TrueTypeCollection;
import java.util.Set;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashSet;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.security.AccessControlException;
import java.util.Collection;
import java.net.URI;
import org.apache.fontbox.util.autodetect.FontFileFinder;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class FileSystemFontProvider extends FontProvider
{
    private static final Log LOG;
    private final List<FSFontInfo> fontInfoList;
    private final FontCache cache;
    
    FileSystemFontProvider(final FontCache cache) {
        this.fontInfoList = new ArrayList<FSFontInfo>();
        this.cache = cache;
        try {
            if (FileSystemFontProvider.LOG.isTraceEnabled()) {
                FileSystemFontProvider.LOG.trace("Will search the local system for fonts");
            }
            final List<File> files = new ArrayList<File>();
            final FontFileFinder fontFileFinder = new FontFileFinder();
            final List<URI> fonts = fontFileFinder.find();
            for (final URI font : fonts) {
                files.add(new File(font));
            }
            if (FileSystemFontProvider.LOG.isTraceEnabled()) {
                FileSystemFontProvider.LOG.trace("Found " + files.size() + " fonts on the local system");
            }
            final List<FSFontInfo> cachedInfos = this.loadDiskCache(files);
            if (cachedInfos != null && !cachedInfos.isEmpty()) {
                this.fontInfoList.addAll(cachedInfos);
            }
            else {
                FileSystemFontProvider.LOG.warn("Building on-disk font cache, this may take a while");
                this.scanFonts(files);
                this.saveDiskCache();
                FileSystemFontProvider.LOG.warn("Finished building on-disk font cache, found " + this.fontInfoList.size() + " fonts");
            }
        }
        catch (final AccessControlException e) {
            FileSystemFontProvider.LOG.error("Error accessing the file system", e);
        }
    }
    
    private void scanFonts(final List<File> files) {
        for (final File file : files) {
            try {
                if (file.getPath().toLowerCase().endsWith(".ttf") || file.getPath().toLowerCase().endsWith(".otf")) {
                    this.addTrueTypeFont(file);
                }
                else if (file.getPath().toLowerCase().endsWith(".ttc") || file.getPath().toLowerCase().endsWith(".otc")) {
                    this.addTrueTypeCollection(file);
                }
                else {
                    if (!file.getPath().toLowerCase().endsWith(".pfb")) {
                        continue;
                    }
                    this.addType1Font(file);
                }
            }
            catch (final IOException e) {
                FileSystemFontProvider.LOG.error("Error parsing font " + file.getPath(), e);
            }
        }
    }
    
    private File getDiskCacheFile() {
        String path = System.getProperty("pdfbox.fontcache");
        if (path == null || !new File(path).isDirectory() || !new File(path).canWrite()) {
            path = System.getProperty("user.home");
            if (path == null || !new File(path).isDirectory() || !new File(path).canWrite()) {
                path = System.getProperty("java.io.tmpdir");
            }
        }
        return new File(path, ".pdfbox.cache");
    }
    
    private void saveDiskCache() {
        BufferedWriter writer = null;
        try {
            try {
                final File file = this.getDiskCacheFile();
                writer = new BufferedWriter(new FileWriter(file));
            }
            catch (final SecurityException e) {
                return;
            }
            for (final FSFontInfo fontInfo : this.fontInfoList) {
                writer.write(fontInfo.postScriptName.trim());
                writer.write("|");
                writer.write(fontInfo.format.toString());
                writer.write("|");
                if (fontInfo.cidSystemInfo != null) {
                    writer.write(fontInfo.cidSystemInfo.getRegistry() + '-' + fontInfo.cidSystemInfo.getOrdering() + '-' + fontInfo.cidSystemInfo.getSupplement());
                }
                writer.write("|");
                if (fontInfo.usWeightClass > -1) {
                    writer.write(Integer.toHexString(fontInfo.usWeightClass));
                }
                writer.write("|");
                if (fontInfo.sFamilyClass > -1) {
                    writer.write(Integer.toHexString(fontInfo.sFamilyClass));
                }
                writer.write("|");
                writer.write(Integer.toHexString(fontInfo.ulCodePageRange1));
                writer.write("|");
                writer.write(Integer.toHexString(fontInfo.ulCodePageRange2));
                writer.write("|");
                if (fontInfo.macStyle > -1) {
                    writer.write(Integer.toHexString(fontInfo.macStyle));
                }
                writer.write("|");
                if (fontInfo.panose != null) {
                    final byte[] bytes = fontInfo.panose.getBytes();
                    for (int i = 0; i < 10; ++i) {
                        final String str = Integer.toHexString(bytes[i]);
                        if (str.length() == 1) {
                            writer.write(48);
                        }
                        writer.write(str);
                    }
                }
                writer.write("|");
                writer.write(fontInfo.file.getAbsolutePath());
                writer.newLine();
            }
        }
        catch (final IOException e2) {
            FileSystemFontProvider.LOG.warn("Could not write to font cache", e2);
            FileSystemFontProvider.LOG.warn("Installed fonts information will have to be reloaded for each start");
            FileSystemFontProvider.LOG.warn("You can assign a directory to the 'pdfbox.fontcache' property");
        }
        finally {
            IOUtils.closeQuietly(writer);
        }
    }
    
    private List<FSFontInfo> loadDiskCache(final List<File> files) {
        final Set<String> pending = new HashSet<String>();
        for (final File file : files) {
            pending.add(file.getAbsolutePath());
        }
        final List<FSFontInfo> results = new ArrayList<FSFontInfo>();
        File file = null;
        boolean fileExists = false;
        try {
            file = this.getDiskCacheFile();
            fileExists = file.exists();
        }
        catch (final SecurityException ex) {}
        if (fileExists) {
            BufferedReader reader = null;
            try {
                reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    final String[] parts = line.split("\\|", 10);
                    if (parts.length < 10) {
                        FileSystemFontProvider.LOG.error("Incorrect line '" + line + "' in font disk cache is skipped");
                    }
                    else {
                        CIDSystemInfo cidSystemInfo = null;
                        int usWeightClass = -1;
                        int sFamilyClass = -1;
                        int macStyle = -1;
                        byte[] panose = null;
                        final String postScriptName = parts[0];
                        final FontFormat format = FontFormat.valueOf(parts[1]);
                        if (parts[2].length() > 0) {
                            final String[] ros = parts[2].split("-");
                            cidSystemInfo = new CIDSystemInfo(ros[0], ros[1], Integer.parseInt(ros[2]));
                        }
                        if (parts[3].length() > 0) {
                            usWeightClass = (int)Long.parseLong(parts[3], 16);
                        }
                        if (parts[4].length() > 0) {
                            sFamilyClass = (int)Long.parseLong(parts[4], 16);
                        }
                        final int ulCodePageRange1 = (int)Long.parseLong(parts[5], 16);
                        final int ulCodePageRange2 = (int)Long.parseLong(parts[6], 16);
                        if (parts[7].length() > 0) {
                            macStyle = (int)Long.parseLong(parts[7], 16);
                        }
                        if (parts[8].length() > 0) {
                            panose = new byte[10];
                            for (int i = 0; i < 10; ++i) {
                                final String str = parts[8].substring(i * 2, i * 2 + 2);
                                final int b = Integer.parseInt(str, 16);
                                panose[i] = (byte)(b & 0xFF);
                            }
                        }
                        final File fontFile = new File(parts[9]);
                        if (fontFile.exists()) {
                            final FSFontInfo info = new FSFontInfo(fontFile, format, postScriptName, cidSystemInfo, usWeightClass, sFamilyClass, ulCodePageRange1, ulCodePageRange2, macStyle, panose, this);
                            results.add(info);
                        }
                        else {
                            FileSystemFontProvider.LOG.debug("Font file " + fontFile.getAbsolutePath() + " not found, skipped");
                        }
                        pending.remove(fontFile.getAbsolutePath());
                    }
                }
            }
            catch (final IOException e) {
                FileSystemFontProvider.LOG.error("Error loading font cache, will be re-built", e);
                return null;
            }
            finally {
                IOUtils.closeQuietly(reader);
            }
        }
        if (!pending.isEmpty()) {
            FileSystemFontProvider.LOG.warn("New fonts found, font cache will be re-built");
            return null;
        }
        return results;
    }
    
    private void addTrueTypeCollection(final File ttcFile) throws IOException {
        TrueTypeCollection ttc = null;
        try {
            ttc = new TrueTypeCollection(ttcFile);
            ttc.processAllFonts(new TrueTypeCollection.TrueTypeFontProcessor() {
                @Override
                public void process(final TrueTypeFont ttf) throws IOException {
                    FileSystemFontProvider.this.addTrueTypeFontImpl(ttf, ttcFile);
                }
            });
        }
        catch (final IOException e) {
            FileSystemFontProvider.LOG.error("Could not load font file: " + ttcFile, e);
        }
        finally {
            if (ttc != null) {
                ttc.close();
            }
        }
    }
    
    private void addTrueTypeFont(final File ttfFile) throws IOException {
        try {
            if (ttfFile.getPath().endsWith(".otf")) {
                final OTFParser parser = new OTFParser(false, true);
                final OpenTypeFont otf = parser.parse(ttfFile);
                this.addTrueTypeFontImpl(otf, ttfFile);
            }
            else {
                final TTFParser parser2 = new TTFParser(false, true);
                final TrueTypeFont ttf = parser2.parse(ttfFile);
                this.addTrueTypeFontImpl(ttf, ttfFile);
            }
        }
        catch (final IOException e) {
            FileSystemFontProvider.LOG.error("Could not load font file: " + ttfFile, e);
        }
    }
    
    private void addTrueTypeFontImpl(final TrueTypeFont ttf, final File file) throws IOException {
        try {
            if (ttf.getName() != null && ttf.getName().contains("|")) {
                this.fontInfoList.add(new FSIgnored(file, FontFormat.TTF, "*skippipeinname*"));
                FileSystemFontProvider.LOG.warn("Skipping font with '|' in name " + ttf.getName() + " in file " + file);
            }
            else if (ttf.getName() != null) {
                if (ttf.getHeader() == null) {
                    this.fontInfoList.add(new FSIgnored(file, FontFormat.TTF, ttf.getName()));
                    return;
                }
                final int macStyle = ttf.getHeader().getMacStyle();
                int sFamilyClass = -1;
                int usWeightClass = -1;
                int ulCodePageRange1 = 0;
                int ulCodePageRange2 = 0;
                byte[] panose = null;
                if (ttf.getOS2Windows() != null) {
                    sFamilyClass = ttf.getOS2Windows().getFamilyClass();
                    usWeightClass = ttf.getOS2Windows().getWeightClass();
                    ulCodePageRange1 = (int)ttf.getOS2Windows().getCodePageRange1();
                    ulCodePageRange2 = (int)ttf.getOS2Windows().getCodePageRange2();
                    panose = ttf.getOS2Windows().getPanose();
                }
                String format;
                if (ttf instanceof OpenTypeFont && ((OpenTypeFont)ttf).isPostScript()) {
                    format = "OTF";
                    final CFFFont cff = ((OpenTypeFont)ttf).getCFF().getFont();
                    CIDSystemInfo ros = null;
                    if (cff instanceof CFFCIDFont) {
                        final CFFCIDFont cidFont = (CFFCIDFont)cff;
                        final String registry = cidFont.getRegistry();
                        final String ordering = cidFont.getOrdering();
                        final int supplement = cidFont.getSupplement();
                        ros = new CIDSystemInfo(registry, ordering, supplement);
                    }
                    this.fontInfoList.add(new FSFontInfo(file, FontFormat.OTF, ttf.getName(), ros, usWeightClass, sFamilyClass, ulCodePageRange1, ulCodePageRange2, macStyle, panose, this));
                }
                else {
                    CIDSystemInfo ros2 = null;
                    if (ttf.getTableMap().containsKey("gcid")) {
                        final byte[] bytes = ttf.getTableBytes(ttf.getTableMap().get("gcid"));
                        final String reg = new String(bytes, 10, 64, Charsets.US_ASCII);
                        final String registryName = reg.substring(0, reg.indexOf(0));
                        final String ord = new String(bytes, 76, 64, Charsets.US_ASCII);
                        final String orderName = ord.substring(0, ord.indexOf(0));
                        final int supplementVersion = bytes[140] << 8 & (bytes[141] & 0xFF);
                        ros2 = new CIDSystemInfo(registryName, orderName, supplementVersion);
                    }
                    format = "TTF";
                    this.fontInfoList.add(new FSFontInfo(file, FontFormat.TTF, ttf.getName(), ros2, usWeightClass, sFamilyClass, ulCodePageRange1, ulCodePageRange2, macStyle, panose, this));
                }
                if (FileSystemFontProvider.LOG.isTraceEnabled()) {
                    final NamingTable name = ttf.getNaming();
                    if (name != null) {
                        FileSystemFontProvider.LOG.trace(format + ": '" + name.getPostScriptName() + "' / '" + name.getFontFamily() + "' / '" + name.getFontSubFamily() + "'");
                    }
                }
            }
            else {
                this.fontInfoList.add(new FSIgnored(file, FontFormat.TTF, "*skipnoname*"));
                FileSystemFontProvider.LOG.warn("Missing 'name' entry for PostScript name in font " + file);
            }
        }
        catch (final IOException e) {
            this.fontInfoList.add(new FSIgnored(file, FontFormat.TTF, "*skipexception*"));
            FileSystemFontProvider.LOG.error("Could not load font file: " + file, e);
        }
        finally {
            ttf.close();
        }
    }
    
    private void addType1Font(final File pfbFile) throws IOException {
        final InputStream input = new FileInputStream(pfbFile);
        try {
            final Type1Font type1 = Type1Font.createWithPFB(input);
            if (type1.getName() != null && type1.getName().contains("|")) {
                this.fontInfoList.add(new FSIgnored(pfbFile, FontFormat.PFB, "*skippipeinname*"));
                FileSystemFontProvider.LOG.warn("Skipping font with '|' in name " + type1.getName() + " in file " + pfbFile);
                return;
            }
            this.fontInfoList.add(new FSFontInfo(pfbFile, FontFormat.PFB, type1.getName(), (CIDSystemInfo)null, -1, -1, 0, 0, -1, (byte[])null, this));
            if (FileSystemFontProvider.LOG.isTraceEnabled()) {
                FileSystemFontProvider.LOG.trace("PFB: '" + type1.getName() + "' / '" + type1.getFamilyName() + "' / '" + type1.getWeight() + "'");
            }
        }
        catch (final IOException e) {
            FileSystemFontProvider.LOG.error("Could not load font file: " + pfbFile, e);
        }
        finally {
            input.close();
        }
    }
    
    @Override
    public String toDebugString() {
        final StringBuilder sb = new StringBuilder();
        for (final FSFontInfo info : this.fontInfoList) {
            sb.append(info.getFormat());
            sb.append(": ");
            sb.append(info.getPostScriptName());
            sb.append(": ");
            sb.append(info.file.getPath());
            sb.append('\n');
        }
        return sb.toString();
    }
    
    @Override
    public List<? extends FontInfo> getFontInfo() {
        return this.fontInfoList;
    }
    
    static {
        LOG = LogFactory.getLog(FileSystemFontProvider.class);
    }
    
    private static class FSFontInfo extends FontInfo
    {
        private final String postScriptName;
        private final FontFormat format;
        private final CIDSystemInfo cidSystemInfo;
        private final int usWeightClass;
        private final int sFamilyClass;
        private final int ulCodePageRange1;
        private final int ulCodePageRange2;
        private final int macStyle;
        private final PDPanoseClassification panose;
        private final File file;
        private final FileSystemFontProvider parent;
        
        private FSFontInfo(final File file, final FontFormat format, final String postScriptName, final CIDSystemInfo cidSystemInfo, final int usWeightClass, final int sFamilyClass, final int ulCodePageRange1, final int ulCodePageRange2, final int macStyle, final byte[] panose, final FileSystemFontProvider parent) {
            this.file = file;
            this.format = format;
            this.postScriptName = postScriptName;
            this.cidSystemInfo = cidSystemInfo;
            this.usWeightClass = usWeightClass;
            this.sFamilyClass = sFamilyClass;
            this.ulCodePageRange1 = ulCodePageRange1;
            this.ulCodePageRange2 = ulCodePageRange2;
            this.macStyle = macStyle;
            this.panose = ((panose != null) ? new PDPanoseClassification(panose) : null);
            this.parent = parent;
        }
        
        @Override
        public String getPostScriptName() {
            return this.postScriptName;
        }
        
        @Override
        public FontFormat getFormat() {
            return this.format;
        }
        
        @Override
        public CIDSystemInfo getCIDSystemInfo() {
            return this.cidSystemInfo;
        }
        
        @Override
        public synchronized FontBoxFont getFont() {
            final FontBoxFont cached = this.parent.cache.getFont(this);
            if (cached != null) {
                return cached;
            }
            FontBoxFont font = null;
            switch (this.format) {
                case PFB: {
                    font = this.getType1Font(this.postScriptName, this.file);
                    break;
                }
                case TTF: {
                    font = this.getTrueTypeFont(this.postScriptName, this.file);
                    break;
                }
                case OTF: {
                    font = this.getOTFFont(this.postScriptName, this.file);
                    break;
                }
                default: {
                    throw new RuntimeException("can't happen");
                }
            }
            if (font != null) {
                this.parent.cache.addFont(this, font);
            }
            return font;
        }
        
        @Override
        public int getFamilyClass() {
            return this.sFamilyClass;
        }
        
        @Override
        public int getWeightClass() {
            return this.usWeightClass;
        }
        
        @Override
        public int getCodePageRange1() {
            return this.ulCodePageRange1;
        }
        
        @Override
        public int getCodePageRange2() {
            return this.ulCodePageRange2;
        }
        
        @Override
        public int getMacStyle() {
            return this.macStyle;
        }
        
        @Override
        public PDPanoseClassification getPanose() {
            return this.panose;
        }
        
        @Override
        public String toString() {
            return super.toString() + " " + this.file;
        }
        
        private TrueTypeFont getTrueTypeFont(final String postScriptName, final File file) {
            try {
                final TrueTypeFont ttf = this.readTrueTypeFont(postScriptName, file);
                if (FileSystemFontProvider.LOG.isDebugEnabled()) {
                    FileSystemFontProvider.LOG.debug("Loaded " + postScriptName + " from " + file);
                }
                return ttf;
            }
            catch (final IOException e) {
                FileSystemFontProvider.LOG.error("Could not load font file: " + file, e);
                return null;
            }
        }
        
        private TrueTypeFont readTrueTypeFont(final String postScriptName, final File file) throws IOException {
            if (!file.getName().toLowerCase().endsWith(".ttc")) {
                final TTFParser ttfParser = new TTFParser(false, true);
                return ttfParser.parse(file);
            }
            final TrueTypeCollection ttc = new TrueTypeCollection(file);
            final TrueTypeFont ttf = ttc.getFontByName(postScriptName);
            if (ttf == null) {
                ttc.close();
                throw new IOException("Font " + postScriptName + " not found in " + file);
            }
            return ttf;
        }
        
        private OpenTypeFont getOTFFont(final String postScriptName, final File file) {
            try {
                if (!file.getName().toLowerCase().endsWith(".ttc")) {
                    final OTFParser parser = new OTFParser(false, true);
                    final OpenTypeFont otf = parser.parse(file);
                    if (FileSystemFontProvider.LOG.isDebugEnabled()) {
                        FileSystemFontProvider.LOG.debug("Loaded " + postScriptName + " from " + file);
                    }
                    return otf;
                }
                final TrueTypeCollection ttc = new TrueTypeCollection(file);
                final TrueTypeFont ttf = ttc.getFontByName(postScriptName);
                if (ttf == null) {
                    ttc.close();
                    throw new IOException("Font " + postScriptName + " not found in " + file);
                }
                return (OpenTypeFont)ttf;
            }
            catch (final IOException e) {
                FileSystemFontProvider.LOG.error("Could not load font file: " + file, e);
                return null;
            }
        }
        
        private Type1Font getType1Font(final String postScriptName, final File file) {
            InputStream input = null;
            try {
                input = new FileInputStream(file);
                final Type1Font type1 = Type1Font.createWithPFB(input);
                if (FileSystemFontProvider.LOG.isDebugEnabled()) {
                    FileSystemFontProvider.LOG.debug("Loaded " + postScriptName + " from " + file);
                }
                return type1;
            }
            catch (final IOException e) {
                FileSystemFontProvider.LOG.error("Could not load font file: " + file, e);
            }
            finally {
                IOUtils.closeQuietly(input);
            }
            return null;
        }
    }
    
    private static final class FSIgnored extends FSFontInfo
    {
        private FSIgnored(final File file, final FontFormat format, final String postScriptName) {
            super(file, format, postScriptName, (CIDSystemInfo)null, 0, 0, 0, 0, 0, (byte[])null, (FileSystemFontProvider)null);
        }
    }
}
