// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.extractor;

import org.apache.poi.poifs.filesystem.Entry;
import java.util.List;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import java.io.InputStream;
import java.io.IOException;
import java.io.File;
import org.apache.poi.poifs.filesystem.FileMagic;

public interface ExtractorProvider
{
    boolean accepts(final FileMagic p0);
    
    POITextExtractor create(final File p0, final String p1) throws IOException;
    
    POITextExtractor create(final InputStream p0, final String p1) throws IOException;
    
    POITextExtractor create(final DirectoryNode p0, final String p1) throws IOException;
    
    default void identifyEmbeddedResources(final POIOLE2TextExtractor ext, final List<Entry> dirs, final List<InputStream> nonPOIFS) throws IOException {
        throw new IllegalArgumentException("Error checking for Scratchpad embedded resources");
    }
}
