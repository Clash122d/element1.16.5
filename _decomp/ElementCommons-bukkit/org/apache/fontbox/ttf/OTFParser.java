// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.InputStream;
import java.io.File;
import java.io.IOException;

public final class OTFParser extends TTFParser
{
    public OTFParser() {
    }
    
    public OTFParser(final boolean isEmbedded) {
        this(isEmbedded, false);
    }
    
    public OTFParser(final boolean isEmbedded, final boolean parseOnDemand) {
        super(isEmbedded, parseOnDemand);
    }
    
    @Override
    public OpenTypeFont parse(final String file) throws IOException {
        return (OpenTypeFont)super.parse(file);
    }
    
    @Override
    public OpenTypeFont parse(final File file) throws IOException {
        return (OpenTypeFont)super.parse(file);
    }
    
    @Override
    public OpenTypeFont parse(final InputStream data) throws IOException {
        return (OpenTypeFont)super.parse(data);
    }
    
    @Override
    OpenTypeFont parse(final TTFDataStream raf) throws IOException {
        return (OpenTypeFont)super.parse(raf);
    }
    
    @Override
    OpenTypeFont newFont(final TTFDataStream raf) {
        return new OpenTypeFont(raf);
    }
    
    @Override
    protected TTFTable readTable(final TrueTypeFont font, final String tag) {
        if (tag.equals("BASE") || tag.equals("GDEF") || tag.equals("GPOS") || tag.equals("GSUB") || tag.equals("JSTF")) {
            return new OTLTable(font);
        }
        if (tag.equals("CFF ")) {
            return new CFFTable(font);
        }
        return super.readTable(font, tag);
    }
    
    @Override
    protected boolean allowCFF() {
        return true;
    }
}
