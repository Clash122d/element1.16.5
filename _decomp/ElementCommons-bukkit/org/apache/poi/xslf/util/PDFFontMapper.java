// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.util;

import org.apache.pdfbox.pdmodel.font.PDFont;
import de.rototor.pdfbox.graphics2d.IPdfBoxGraphics2DFontTextDrawer;
import java.awt.FontFormatException;
import java.io.IOException;
import java.awt.Font;
import java.util.regex.Pattern;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.LinkedList;
import java.util.Locale;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.io.File;
import java.util.Map;
import de.rototor.pdfbox.graphics2d.PdfBoxGraphics2DFontTextDrawer;

public class PDFFontMapper extends PdfBoxGraphics2DFontTextDrawer
{
    private static final String DEFAULT_TTF_PATTERN = ".*\\.tt[fc]";
    private static final String FONTDIRS_MAC = "$HOME/Library/Fonts;/Library/Fonts;/Network/Library/Fonts;/System/Library/Fonts;/System Folder/Fonts";
    private static final String FONTDIRS_WIN = "C:\\Windows\\Fonts";
    private static final String FONTDIRS_UNX = "/usr/share/fonts;/usr/local/share/fonts;$HOME/.fonts";
    private final Map<String, File> fonts;
    private final Set<String> registered;
    
    public PDFFontMapper(final String fontDir, final String fontTtf) {
        this.fonts = new HashMap<String, File>();
        this.registered = new HashSet<String>();
        this.registerFonts(fontDir, fontTtf);
    }
    
    private void registerFonts(String fontDir, final String fontTtf) {
        if (fontDir == null) {
            final String OS = System.getProperty("os.name", "generic").toLowerCase(Locale.ROOT);
            if (OS.contains("mac") || OS.contains("darwin")) {
                fontDir = "$HOME/Library/Fonts;/Library/Fonts;/Network/Library/Fonts;/System/Library/Fonts;/System Folder/Fonts";
            }
            else if (OS.contains("win")) {
                fontDir = "C:\\Windows\\Fonts";
            }
            else {
                fontDir = "/usr/share/fonts;/usr/local/share/fonts;$HOME/.fonts";
            }
        }
        final String fd = fontDir.replace("$HOME", System.getProperty("user.home"));
        final LinkedList<File> dirs = new LinkedList<File>();
        Stream.of(fd.split(";")).map((Function<? super String, ?>)File::new).filter(File::isDirectory).forEach(dirs::add);
        final Pattern p = Pattern.compile((fontTtf == null) ? ".*\\.tt[fc]" : fontTtf);
        while (!dirs.isEmpty()) {
            File f = null;
            final File[] ttfs = dirs.removeFirst().listFiles((f, n) -> {
                final File f2 = new File(f, n);
                if (f2.isDirectory()) {
                    dirs.add(f2);
                    return false;
                }
                else {
                    return p.matcher(n).matches();
                }
            });
            if (ttfs == null) {
                continue;
            }
            final File[] array = ttfs;
            for (int length = array.length, i = 0; i < length; ++i) {
                f = array[i];
                try {
                    final Font font = Font.createFont(0, f);
                    this.fonts.put(font.getFontName(Locale.ROOT), f);
                }
                catch (final IOException | FontFormatException ex) {}
            }
        }
    }
    
    @Override
    protected PDFont mapFont(final Font font, final IPdfBoxGraphics2DFontTextDrawer.IFontTextDrawerEnv env) throws IOException, FontFormatException {
        final String name = font.getFontName(Locale.ROOT);
        if (!this.registered.contains(name)) {
            this.registered.add(name);
            final File f = this.fonts.get(name);
            if (f != null) {
                super.registerFont(name, f);
            }
        }
        return super.mapFont(font, env);
    }
}
