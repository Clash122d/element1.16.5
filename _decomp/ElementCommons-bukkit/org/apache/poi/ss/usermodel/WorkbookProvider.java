// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.usermodel;

import java.io.File;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.poifs.filesystem.FileMagic;

public interface WorkbookProvider
{
    boolean accepts(final FileMagic p0);
    
    Workbook create();
    
    Workbook create(final InputStream p0) throws IOException;
    
    Workbook create(final InputStream p0, final String p1) throws IOException;
    
    Workbook create(final DirectoryNode p0, final String p1) throws IOException;
    
    Workbook create(final File p0, final String p1, final boolean p2) throws IOException;
}
