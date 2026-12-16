// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.io.IOException;

public interface ICOSVisitor
{
    Object visitFromArray(final COSArray p0) throws IOException;
    
    Object visitFromBoolean(final COSBoolean p0) throws IOException;
    
    Object visitFromDictionary(final COSDictionary p0) throws IOException;
    
    Object visitFromDocument(final COSDocument p0) throws IOException;
    
    Object visitFromFloat(final COSFloat p0) throws IOException;
    
    Object visitFromInt(final COSInteger p0) throws IOException;
    
    Object visitFromName(final COSName p0) throws IOException;
    
    Object visitFromNull(final COSNull p0) throws IOException;
    
    Object visitFromStream(final COSStream p0) throws IOException;
    
    Object visitFromString(final COSString p0) throws IOException;
}
