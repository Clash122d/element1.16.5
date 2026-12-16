// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common;

import java.io.OutputStream;
import org.apache.pdfbox.cos.COSStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDMetadata extends PDStream
{
    public PDMetadata(final PDDocument document) {
        super(document);
        this.getCOSObject().setName(COSName.TYPE, "Metadata");
        this.getCOSObject().setName(COSName.SUBTYPE, "XML");
    }
    
    public PDMetadata(final PDDocument doc, final InputStream str) throws IOException {
        super(doc, str);
        this.getCOSObject().setName(COSName.TYPE, "Metadata");
        this.getCOSObject().setName(COSName.SUBTYPE, "XML");
    }
    
    public PDMetadata(final COSStream str) {
        super(str);
    }
    
    public InputStream exportXMPMetadata() throws IOException {
        return this.createInputStream();
    }
    
    public void importXMPMetadata(final byte[] xmp) throws IOException {
        final OutputStream os = this.createOutputStream();
        os.write(xmp);
        os.close();
    }
}
