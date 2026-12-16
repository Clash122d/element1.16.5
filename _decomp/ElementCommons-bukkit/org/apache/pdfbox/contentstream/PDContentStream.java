// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream;

import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDResources;
import java.io.IOException;
import java.io.InputStream;

public interface PDContentStream
{
    InputStream getContents() throws IOException;
    
    PDResources getResources();
    
    PDRectangle getBBox();
    
    Matrix getMatrix();
}
