// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

import org.apache.xmlgraphics.fonts.Glyphs;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.IOUtils;
import org.apache.xmlgraphics.util.io.ASCIIHexOutputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.apache.xmlgraphics.util.io.SubInputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.io.EndianUtils;
import java.io.IOException;
import java.io.InputStream;

public class PSFontUtils
{
    public static final PSResource WINANSI_ENCODING_RESOURCE;
    public static final PSResource ADOBECYRILLIC_ENCODING_RESOURCE;
    
    public static void embedType1Font(final PSGenerator gen, final InputStream in) throws IOException {
        boolean finished = false;
        while (!finished) {
            final int segIndicator = in.read();
            if (segIndicator < 0) {
                throw new IOException("Unexpected end-of-file while reading segment indicator");
            }
            if (segIndicator != 128) {
                throw new IOException("Expected ASCII 128, found: " + segIndicator);
            }
            final int segType = in.read();
            if (segType < 0) {
                throw new IOException("Unexpected end-of-file while reading segment type");
            }
            int dataSegLen = 0;
            switch (segType) {
                case 1: {
                    dataSegLen = EndianUtils.readSwappedInteger(in);
                    final BufferedReader reader = new BufferedReader(new InputStreamReader(new SubInputStream(in, dataSegLen), "US-ASCII"));
                    String line;
                    while ((line = reader.readLine()) != null) {
                        gen.writeln(line);
                    }
                    continue;
                }
                case 2: {
                    dataSegLen = EndianUtils.readSwappedInteger(in);
                    final SubInputStream sin = new SubInputStream(in, dataSegLen);
                    final ASCIIHexOutputStream hexOut = new ASCIIHexOutputStream(gen.getOutputStream());
                    IOUtils.copy(sin, hexOut);
                    gen.newLine();
                    continue;
                }
                case 3: {
                    finished = true;
                    continue;
                }
                default: {
                    throw new IOException("Unsupported segment type: " + segType);
                }
            }
        }
    }
    
    public static void defineWinAnsiEncoding(final PSGenerator gen) throws IOException {
        gen.writeDSCComment("BeginResource", PSFontUtils.WINANSI_ENCODING_RESOURCE);
        gen.writeln("/WinAnsiEncoding [");
        for (int i = 0; i < Glyphs.WINANSI_ENCODING.length; ++i) {
            if (i > 0) {
                if (i % 5 == 0) {
                    gen.newLine();
                }
                else {
                    gen.write(" ");
                }
            }
            final char ch = Glyphs.WINANSI_ENCODING[i];
            final String glyphname = Glyphs.charToGlyphName(ch);
            if ("".equals(glyphname)) {
                gen.write("/.notdef");
            }
            else {
                gen.write("/");
                gen.write(glyphname);
            }
        }
        gen.newLine();
        gen.writeln("] def");
        gen.writeDSCComment("EndResource");
        gen.getResourceTracker().registerSuppliedResource(PSFontUtils.WINANSI_ENCODING_RESOURCE);
    }
    
    public static void defineAdobeCyrillicEncoding(final PSGenerator gen) throws IOException {
        gen.writeDSCComment("BeginResource", PSFontUtils.ADOBECYRILLIC_ENCODING_RESOURCE);
        gen.writeln("/AdobeStandardCyrillicEncoding [");
        for (int i = 0; i < Glyphs.ADOBECYRILLIC_ENCODING.length; ++i) {
            if (i > 0) {
                if (i % 5 == 0) {
                    gen.newLine();
                }
                else {
                    gen.write(" ");
                }
            }
            final char ch = Glyphs.ADOBECYRILLIC_ENCODING[i];
            final String glyphname = Glyphs.charToGlyphName(ch);
            if ("".equals(glyphname)) {
                gen.write("/.notdef");
            }
            else {
                gen.write("/");
                gen.write(glyphname);
            }
        }
        gen.newLine();
        gen.writeln("] def");
        gen.writeDSCComment("EndResource");
        gen.getResourceTracker().registerSuppliedResource(PSFontUtils.ADOBECYRILLIC_ENCODING_RESOURCE);
    }
    
    public static void redefineFontEncoding(final PSGenerator gen, final String fontName, final String encoding) throws IOException {
        gen.writeln("/" + fontName + " findfont");
        gen.writeln("dup length dict begin");
        gen.writeln("  {1 index /FID ne {def} {pop pop} ifelse} forall");
        gen.writeln("  /Encoding " + encoding + " def");
        gen.writeln("  currentdict");
        gen.writeln("end");
        gen.writeln("/" + fontName + " exch definefont pop");
    }
    
    static {
        WINANSI_ENCODING_RESOURCE = new PSResource("encoding", "WinAnsiEncoding");
        ADOBECYRILLIC_ENCODING_RESOURCE = new PSResource("encoding", "AdobeStandardCyrillicEncoding");
    }
}
