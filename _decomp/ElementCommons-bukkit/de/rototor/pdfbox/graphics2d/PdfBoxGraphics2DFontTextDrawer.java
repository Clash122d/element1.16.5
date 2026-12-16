// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.fontbox.ttf.TrueTypeCollection;
import java.util.Locale;
import java.awt.Stroke;
import java.awt.BasicStroke;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;
import java.text.CharacterIterator;
import java.awt.font.LineMetrics;
import java.awt.Graphics;
import java.awt.FontMetrics;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.awt.Shape;
import java.awt.Paint;
import org.apache.pdfbox.util.Matrix;
import java.awt.FontFormatException;
import java.awt.font.TextAttribute;
import java.awt.Font;
import java.text.AttributedCharacterIterator;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.io.IOUtils;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.HashMap;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.font.PDFont;
import java.util.Map;
import java.io.File;
import java.util.List;
import java.io.Closeable;

public class PdfBoxGraphics2DFontTextDrawer implements IPdfBoxGraphics2DFontTextDrawer, Closeable
{
    private final List<FontEntry> fontFiles;
    private final List<File> tempFiles;
    private final Map<String, PDFont> fontMap;
    private static final boolean ENABLE_EXPERIMENTAL_TEXT_DECORATION = true;
    private PDFont fallbackFontUnknownEncodings;
    private static final boolean DEBUG_BOX = false;
    
    public PdfBoxGraphics2DFontTextDrawer() {
        this.fontFiles = new ArrayList<FontEntry>();
        this.tempFiles = new ArrayList<File>();
        this.fontMap = new HashMap<String, PDFont>();
    }
    
    @Override
    public void close() {
        for (final File tempFile : this.tempFiles) {
            tempFile.delete();
        }
        this.tempFiles.clear();
        this.fontFiles.clear();
        this.fontMap.clear();
    }
    
    public void registerFont(final String fontName, final InputStream fontStream) throws IOException {
        final File fontFile = File.createTempFile("pdfboxgfx2dfont", ".ttf");
        final FileOutputStream out = new FileOutputStream(fontFile);
        try {
            IOUtils.copy(fontStream, out);
        }
        finally {
            out.close();
        }
        fontFile.deleteOnExit();
        this.tempFiles.add(fontFile);
        this.registerFont(fontName, fontFile);
    }
    
    public void registerFont(final String fontName, final File fontFile) {
        if (!fontFile.exists()) {
            throw new IllegalArgumentException("Font " + fontFile + " does not exist!");
        }
        final FontEntry entry = new FontEntry();
        entry.overrideName = fontName;
        entry.file = fontFile;
        this.fontFiles.add(entry);
    }
    
    public void registerFont(final File fontFile) {
        this.registerFont(null, fontFile);
    }
    
    public void registerFont(final InputStream fontStream) throws IOException {
        this.registerFont(null, fontStream);
    }
    
    public void registerFont(final String name, final PDFont font) {
        this.fontMap.put(name, font);
    }
    
    protected boolean hasDynamicFontMapping() {
        return this.getClass() != PdfBoxGraphics2DFontTextDrawer.class;
    }
    
    @Override
    public boolean canDrawText(final AttributedCharacterIterator iterator, final IFontTextDrawerEnv env) throws IOException, FontFormatException {
        if (this.fontMap.size() == 0 && this.fontFiles.size() == 0 && !this.hasDynamicFontMapping()) {
            return false;
        }
        boolean run = true;
        final StringBuilder sb = new StringBuilder();
        while (run) {
            Font attributeFont = (Font)iterator.getAttribute(TextAttribute.FONT);
            if (attributeFont == null) {
                attributeFont = env.getFont();
            }
            if (this.mapFont(attributeFont, env) == null) {
                return false;
            }
            if (iterator.getAttribute(TextAttribute.BACKGROUND) != null) {
                return false;
            }
            final boolean isStrikeThrough = TextAttribute.STRIKETHROUGH_ON.equals(iterator.getAttribute(TextAttribute.STRIKETHROUGH));
            final boolean isUnderline = TextAttribute.UNDERLINE_ON.equals(iterator.getAttribute(TextAttribute.UNDERLINE));
            final boolean isLigatures = TextAttribute.LIGATURES_ON.equals(iterator.getAttribute(TextAttribute.LIGATURES));
            if (isStrikeThrough || isUnderline) {}
            if (isLigatures) {
                return false;
            }
            run = this.iterateRun(iterator, sb);
            final String s = sb.toString();
            final int l = s.length();
            int i = 0;
            while (i < l) {
                final int codePoint = s.codePointAt(i);
                switch (Character.getDirectionality(codePoint)) {
                    case 0:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13: {
                        if (!attributeFont.canDisplay(codePoint)) {
                            return false;
                        }
                        i += Character.charCount(codePoint);
                        continue;
                    }
                    case 1:
                    case 2:
                    case 16:
                    case 17:
                    case 18: {
                        return false;
                    }
                    default: {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public void drawText(final AttributedCharacterIterator iterator, final IFontTextDrawerEnv env) throws IOException, FontFormatException {
        final PDPageContentStream contentStream = env.getContentStream();
        final DrawTextDecorationState drawState = new DrawTextDecorationState();
        contentStream.saveGraphicsState();
        contentStream.beginText();
        final Matrix textMatrix = new Matrix();
        textMatrix.scale(1.0f, -1.0f);
        contentStream.setTextMatrix(textMatrix);
        final StringBuilder sb = new StringBuilder();
        boolean run = true;
        while (run) {
            Font attributeFont = (Font)iterator.getAttribute(TextAttribute.FONT);
            if (attributeFont == null) {
                attributeFont = env.getFont();
            }
            final Number fontSize = (Number)iterator.getAttribute(TextAttribute.SIZE);
            if (fontSize != null) {
                attributeFont = attributeFont.deriveFont(fontSize.floatValue());
            }
            final PDFont font = this.applyFont(attributeFont, env);
            Paint paint = (Paint)iterator.getAttribute(TextAttribute.FOREGROUND);
            if (paint == null) {
                paint = env.getPaint();
            }
            final boolean isStrikeThrough = TextAttribute.STRIKETHROUGH_ON.equals(iterator.getAttribute(TextAttribute.STRIKETHROUGH));
            final boolean isUnderline = TextAttribute.UNDERLINE_ON.equals(iterator.getAttribute(TextAttribute.UNDERLINE));
            final boolean isLigatures = TextAttribute.LIGATURES_ON.equals(iterator.getAttribute(TextAttribute.LIGATURES));
            run = this.iterateRun(iterator, sb);
            final String text = sb.toString();
            env.applyPaint(paint, null);
            try {
                this.showTextOnStream(env, contentStream, attributeFont, font, isStrikeThrough, isUnderline, isLigatures, drawState, paint, text);
            }
            catch (final IllegalArgumentException e) {
                if (font instanceof PDType1Font && !font.isEmbedded()) {
                    try {
                        if (this.fallbackFontUnknownEncodings == null) {
                            this.fallbackFontUnknownEncodings = this.findFallbackFont(env);
                        }
                        if (this.fallbackFontUnknownEncodings != null) {
                            env.getContentStream().setFont(this.fallbackFontUnknownEncodings, attributeFont.getSize2D());
                            this.showTextOnStream(env, contentStream, attributeFont, this.fallbackFontUnknownEncodings, isStrikeThrough, isUnderline, isLigatures, drawState, paint, text);
                            e = null;
                        }
                    }
                    catch (final IllegalArgumentException e2) {
                        e = e2;
                    }
                }
                if (e == null) {
                    continue;
                }
                System.err.println("PDFBoxGraphics: Can not map text " + text + " with font " + attributeFont.getFontName() + ": " + e.getMessage());
            }
        }
        contentStream.endText();
        contentStream.restoreGraphicsState();
        if (!drawState.drawers.isEmpty()) {
            contentStream.saveGraphicsState();
            contentStream.transform(textMatrix);
            for (final ITextDecorationDrawer drawer : drawState.drawers) {
                drawer.draw(contentStream);
            }
            contentStream.restoreGraphicsState();
        }
    }
    
    @Override
    public FontMetrics getFontMetrics(final Font f, final IFontTextDrawerEnv env) throws IOException, FontFormatException {
        final FontMetrics defaultMetrics = env.getCalculationGraphics().getFontMetrics(f);
        final PDFont pdFont = this.mapFont(f, env);
        if (pdFont == null) {
            return defaultMetrics;
        }
        return new FontMetrics(f) {
            @Override
            public int getDescent() {
                return defaultMetrics.getDescent();
            }
            
            @Override
            public int getHeight() {
                return defaultMetrics.getHeight();
            }
            
            @Override
            public int getMaxAscent() {
                return defaultMetrics.getMaxAscent();
            }
            
            @Override
            public int getMaxDescent() {
                return defaultMetrics.getMaxDescent();
            }
            
            @Override
            public boolean hasUniformLineMetrics() {
                return defaultMetrics.hasUniformLineMetrics();
            }
            
            @Override
            public LineMetrics getLineMetrics(final String str, final Graphics context) {
                return defaultMetrics.getLineMetrics(str, context);
            }
            
            @Override
            public LineMetrics getLineMetrics(final String str, final int beginIndex, final int limit, final Graphics context) {
                return defaultMetrics.getLineMetrics(str, beginIndex, limit, context);
            }
            
            @Override
            public LineMetrics getLineMetrics(final char[] chars, final int beginIndex, final int limit, final Graphics context) {
                return defaultMetrics.getLineMetrics(chars, beginIndex, limit, context);
            }
            
            @Override
            public LineMetrics getLineMetrics(final CharacterIterator ci, final int beginIndex, final int limit, final Graphics context) {
                return defaultMetrics.getLineMetrics(ci, beginIndex, limit, context);
            }
            
            @Override
            public Rectangle2D getStringBounds(final String str, final Graphics context) {
                return defaultMetrics.getStringBounds(str, context);
            }
            
            @Override
            public Rectangle2D getStringBounds(final String str, final int beginIndex, final int limit, final Graphics context) {
                return defaultMetrics.getStringBounds(str, beginIndex, limit, context);
            }
            
            @Override
            public Rectangle2D getStringBounds(final char[] chars, final int beginIndex, final int limit, final Graphics context) {
                return defaultMetrics.getStringBounds(chars, beginIndex, limit, context);
            }
            
            @Override
            public Rectangle2D getStringBounds(final CharacterIterator ci, final int beginIndex, final int limit, final Graphics context) {
                return defaultMetrics.getStringBounds(ci, beginIndex, limit, context);
            }
            
            @Override
            public Rectangle2D getMaxCharBounds(final Graphics context) {
                return defaultMetrics.getMaxCharBounds(context);
            }
            
            @Override
            public int getAscent() {
                return defaultMetrics.getAscent();
            }
            
            @Override
            public int getMaxAdvance() {
                return defaultMetrics.getMaxAdvance();
            }
            
            @Override
            public int getLeading() {
                return defaultMetrics.getLeading();
            }
            
            @Override
            public FontRenderContext getFontRenderContext() {
                return defaultMetrics.getFontRenderContext();
            }
            
            @Override
            public int charWidth(final char ch) {
                final char[] chars = { ch };
                return this.charsWidth(chars, 0, chars.length);
            }
            
            @Override
            public int charWidth(final int codePoint) {
                final char[] data = Character.toChars(codePoint);
                return this.charsWidth(data, 0, data.length);
            }
            
            @Override
            public int charsWidth(final char[] data, final int off, final int len) {
                return this.stringWidth(new String(data, off, len));
            }
            
            @Override
            public int stringWidth(final String str) {
                try {
                    return (int)(pdFont.getStringWidth(str) / 1000.0f * f.getSize2D());
                }
                catch (final IOException e) {
                    throw new RuntimeException(e);
                }
                catch (final IllegalArgumentException e2) {
                    return defaultMetrics.stringWidth(str);
                }
            }
            
            @Override
            public int[] getWidths() {
                try {
                    final int[] first256Widths = new int[256];
                    for (int i = 0; i < first256Widths.length; ++i) {
                        first256Widths[i] = (int)(pdFont.getWidth(i) / 1000.0f * f.getSize());
                    }
                    return first256Widths;
                }
                catch (final IOException e) {
                    throw new RuntimeException(e);
                }
            }
        };
    }
    
    private PDFont findFallbackFont(final IFontTextDrawerEnv env) throws IOException {
        final String javaHome = System.getProperty("java.home", ".");
        final String javaFontDir = javaHome + "/lib/fonts";
        String windir = System.getenv("WINDIR");
        if (windir == null) {
            windir = javaFontDir;
        }
        final File[] paths = { new File(new File(windir), "fonts"), new File(System.getProperty("user.dir", ".")), new File("/Library/Fonts"), new File("/System/Library/Fonts/Supplemental/"), new File("/usr/share/fonts/truetype"), new File("/usr/share/fonts/truetype/dejavu"), new File("/usr/share/fonts/truetype/liberation"), new File("/usr/share/fonts/truetype/noto"), new File(javaFontDir) };
        for (final String fontFileName : new String[] { "LucidaSansRegular.ttf", "arial.ttf", "Arial.ttf", "DejaVuSans.ttf", "LiberationMono-Regular.ttf", "NotoSerif-Regular.ttf", "Arial Unicode.ttf", "Tahoma.ttf" }) {
            for (final File path : paths) {
                final File arialFile = new File(path, fontFileName);
                if (arialFile.exists()) {
                    final PDType0Font pdType0Font = this.tryToLoadFont(env, arialFile);
                    if (pdType0Font != null) {
                        return pdType0Font;
                    }
                }
            }
        }
        return null;
    }
    
    private PDType0Font tryToLoadFont(final IFontTextDrawerEnv env, final File foundFontFile) throws IOException {
        try {
            return PDType0Font.load(env.getDocument(), foundFontFile);
        }
        catch (final IOException e) {
            return null;
        }
    }
    
    private void showTextOnStream(final IFontTextDrawerEnv env, final PDPageContentStream contentStream, final Font attributeFont, final PDFont font, final boolean isStrikeThrough, final boolean isUnderline, final boolean isLigatures, final DrawTextDecorationState drawState, final Paint paint, final String text) throws IOException {
        if (isLigatures) {}
        contentStream.showText(text);
        final float stringWidth = font.getStringWidth(text) / 1000.0f * attributeFont.getSize2D();
        if (isStrikeThrough || isUnderline) {
            final LineMetrics lineMetrics = attributeFont.getLineMetrics(text, env.getFontRenderContext());
            final float ourX = drawState.x;
            drawState.drawers.add(new ITextDecorationDrawer() {
                @Override
                public void draw(final PDPageContentStream stream) throws IOException {
                    final float height = lineMetrics.getHeight();
                    final float pdFontHeight = font.getBoundingBox().getHeight() / 1000.0f * attributeFont.getSize2D();
                    final float scale = pdFontHeight / height;
                    final float decent = lineMetrics.getDescent();
                    env.applyPaint(paint, new Rectangle2D.Float(ourX, -decent * scale, stringWidth, height * scale));
                    final float baseline = lineMetrics.getBaselineOffsets()[lineMetrics.getBaselineIndex()];
                    if (isStrikeThrough) {
                        env.applyStroke(new BasicStroke(PdfBoxGraphics2DFontTextDrawer.this.getSensibleThickness(lineMetrics.getStrikethroughThickness(), attributeFont)));
                        final float strikethroughOffset = scale * (baseline + lineMetrics.getStrikethroughOffset());
                        contentStream.moveTo(ourX, -strikethroughOffset);
                        contentStream.lineTo(ourX + stringWidth, -strikethroughOffset);
                        contentStream.stroke();
                    }
                    if (isUnderline) {
                        env.applyStroke(new BasicStroke(PdfBoxGraphics2DFontTextDrawer.this.getSensibleThickness(lineMetrics.getUnderlineThickness(), attributeFont)));
                        final float underlineOffset = scale * (baseline + lineMetrics.getUnderlineOffset());
                        contentStream.moveTo(ourX, -underlineOffset);
                        contentStream.lineTo(ourX + stringWidth, -underlineOffset);
                        contentStream.stroke();
                    }
                }
            });
        }
        drawState.x += stringWidth;
    }
    
    private float getSensibleThickness(final float thickness, final Font font) {
        if (thickness < 1.0E-5f) {
            return 0.04f * font.getSize2D();
        }
        return thickness;
    }
    
    private PDFont applyFont(final Font font, final IFontTextDrawerEnv env) throws IOException, FontFormatException {
        PDFont fontToUse = this.mapFont(font, env);
        if (fontToUse == null) {
            fontToUse = PdfBoxGraphics2DFontTextDrawerDefaultFonts.chooseMatchingHelvetica(font);
        }
        env.getContentStream().setFont(fontToUse, font.getSize2D());
        return fontToUse;
    }
    
    protected PDFont mapFont(final Font font, final IFontTextDrawerEnv env) throws IOException, FontFormatException {
        for (final FontEntry fontEntry : this.fontFiles) {
            if (fontEntry.overrideName == null) {
                final Font javaFont = Font.createFont(0, fontEntry.file);
                fontEntry.overrideName = javaFont.getFontName();
            }
            if (fontEntry.file.getName().toLowerCase(Locale.US).endsWith(".ttc")) {
                final TrueTypeCollection collection = new TrueTypeCollection(fontEntry.file);
                collection.processAllFonts(new TrueTypeCollection.TrueTypeFontProcessor() {
                    @Override
                    public void process(final TrueTypeFont ttf) throws IOException {
                        final PDFont pdFont = PDType0Font.load(env.getDocument(), ttf, true);
                        PdfBoxGraphics2DFontTextDrawer.this.fontMap.put(fontEntry.overrideName, pdFont);
                        PdfBoxGraphics2DFontTextDrawer.this.fontMap.put(pdFont.getName(), pdFont);
                    }
                });
            }
            else {
                final PDFont pdFont = PDType0Font.load(env.getDocument(), fontEntry.file);
                this.fontMap.put(fontEntry.overrideName, pdFont);
            }
        }
        this.fontFiles.clear();
        return this.fontMap.get(font.getFontName());
    }
    
    private boolean iterateRun(final AttributedCharacterIterator iterator, final StringBuilder sb) {
        sb.setLength();
        int charCount = iterator.getRunLimit() - iterator.getRunStart();
        while (charCount-- > 0) {
            final char c = iterator.current();
            iterator.next();
            if (c == '\uffff') {
                return false;
            }
            sb.append(c);
        }
        return iterator.getIndex() < iterator.getRunLimit();
    }
    
    private static class FontEntry
    {
        String overrideName;
        File file;
    }
    
    private static class DrawTextDecorationState
    {
        public float x;
        final List<ITextDecorationDrawer> drawers;
        
        private DrawTextDecorationState() {
            this.drawers = new ArrayList<ITextDecorationDrawer>();
        }
    }
    
    private interface ITextDecorationDrawer
    {
        void draw(final PDPageContentStream p0) throws IOException;
    }
}
