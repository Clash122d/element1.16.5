// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSStream;

public class PDObjectStream extends PDStream
{
    public PDObjectStream(final COSStream str) {
        super(str);
    }
    
    public static PDObjectStream createStream(final PDDocument document) {
        final COSStream cosStream = document.getDocument().createCOSStream();
        final PDObjectStream strm = new PDObjectStream(cosStream);
        strm.getCOSObject().setItem(COSName.TYPE, COSName.OBJ_STM);
        return strm;
    }
    
    public String getType() {
        return this.getCOSObject().getNameAsString(COSName.TYPE);
    }
    
    public int getNumberOfObjects() {
        return this.getCOSObject().getInt(COSName.N, 0);
    }
    
    public void setNumberOfObjects(final int n) {
        this.getCOSObject().setInt(COSName.N, n);
    }
    
    public int getFirstByteOffset() {
        return this.getCOSObject().getInt(COSName.FIRST, 0);
    }
    
    public void setFirstByteOffset(final int n) {
        this.getCOSObject().setInt(COSName.FIRST, n);
    }
    
    public PDObjectStream getExtends() {
        PDObjectStream retval = null;
        final COSStream stream = (COSStream)this.getCOSObject().getDictionaryObject(COSName.EXTENDS);
        if (stream != null) {
            retval = new PDObjectStream(stream);
        }
        return retval;
    }
    
    public void setExtends(final PDObjectStream stream) {
        this.getCOSObject().setItem(COSName.EXTENDS, stream);
    }
}
