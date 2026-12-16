// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.openxml4j.util;

import java.io.IOException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip.ZipArchiveEntry;
import java.util.Enumeration;
import java.io.Closeable;

public interface ZipEntrySource extends Closeable
{
    Enumeration<? extends ZipArchiveEntry> getEntries();
    
    ZipArchiveEntry getEntry(final String p0);
    
    InputStream getInputStream(final ZipArchiveEntry p0) throws IOException;
    
    void close() throws IOException;
    
    boolean isClosed();
}
