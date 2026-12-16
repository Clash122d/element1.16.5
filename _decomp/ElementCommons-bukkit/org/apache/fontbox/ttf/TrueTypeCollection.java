// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.InputStream;
import java.io.IOException;
import java.io.File;
import java.io.Closeable;

public class TrueTypeCollection implements Closeable
{
    private final TTFDataStream stream;
    private final int numFonts;
    private final long[] fontOffsets;
    
    public TrueTypeCollection(final File file) throws IOException {
        this(new RAFDataStream(file, "r"));
    }
    
    public TrueTypeCollection(final InputStream stream) throws IOException {
        this(new MemoryTTFDataStream(stream));
    }
    
    TrueTypeCollection(final TTFDataStream stream) throws IOException {
        this.stream = stream;
        final String tag = stream.readTag();
        if (!tag.equals("ttcf")) {
            throw new IOException("Missing TTC header");
        }
        final float version = stream.read32Fixed();
        this.numFonts = (int)stream.readUnsignedInt();
        this.fontOffsets = new long[this.numFonts];
        for (int i = 0; i < this.numFonts; ++i) {
            this.fontOffsets[i] = stream.readUnsignedInt();
        }
        if (version >= 2.0f) {
            final int ulDsigTag = stream.readUnsignedShort();
            final int ulDsigLength = stream.readUnsignedShort();
            stream.readUnsignedShort();
        }
    }
    
    public void processAllFonts(final TrueTypeFontProcessor trueTypeFontProcessor) throws IOException {
        for (int i = 0; i < this.numFonts; ++i) {
            final TrueTypeFont font = this.getFontAtIndex(i);
            trueTypeFontProcessor.process(font);
        }
    }
    
    private TrueTypeFont getFontAtIndex(final int idx) throws IOException {
        this.stream.seek(this.fontOffsets[idx]);
        TTFParser parser;
        if (this.stream.readTag().equals("OTTO")) {
            parser = new OTFParser(false, true);
        }
        else {
            parser = new TTFParser(false, true);
        }
        this.stream.seek(this.fontOffsets[idx]);
        return parser.parse(new TTCDataStream(this.stream));
    }
    
    public TrueTypeFont getFontByName(final String name) throws IOException {
        for (int i = 0; i < this.numFonts; ++i) {
            final TrueTypeFont font = this.getFontAtIndex(i);
            if (font.getName().equals(name)) {
                return font;
            }
        }
        return null;
    }
    
    @Override
    public void close() throws IOException {
        this.stream.close();
    }
    
    public interface TrueTypeFontProcessor
    {
        void process(final TrueTypeFont p0) throws IOException;
    }
}
