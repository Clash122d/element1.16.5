// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.usermodel;

import java.io.File;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.poifs.filesystem.FileMagic;

public interface SlideShowProvider<S extends Shape<S, P>, P extends TextParagraph<S, P, ? extends TextRun>>
{
    boolean accepts(final FileMagic p0);
    
    SlideShow<S, P> create();
    
    SlideShow<S, P> create(final InputStream p0) throws IOException;
    
    SlideShow<S, P> create(final InputStream p0, final String p1) throws IOException;
    
    SlideShow<S, P> create(final DirectoryNode p0, final String p1) throws IOException;
    
    SlideShow<S, P> create(final File p0, final String p1, final boolean p2) throws IOException;
}
