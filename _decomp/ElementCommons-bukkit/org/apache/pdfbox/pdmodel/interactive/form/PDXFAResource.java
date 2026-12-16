// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import org.xml.sax.SAXException;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.pdfbox.util.XMLUtil;
import java.io.ByteArrayInputStream;
import org.w3c.dom.Document;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSArray;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public final class PDXFAResource implements COSObjectable
{
    private static final int BUFFER_SIZE = 1024;
    private final COSBase xfa;
    
    public PDXFAResource(final COSBase xfaBase) {
        this.xfa = xfaBase;
    }
    
    @Override
    public COSBase getCOSObject() {
        return this.xfa;
    }
    
    public byte[] getBytes() throws IOException {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        InputStream is = null;
        try {
            if (this.getCOSObject() instanceof COSArray) {
                final byte[] xfaBytes = new byte[1024];
                final COSArray cosArray = (COSArray)this.getCOSObject();
                for (int i = 1; i < cosArray.size(); i += 2) {
                    final COSBase cosObj = cosArray.getObject(i);
                    if (cosObj instanceof COSStream) {
                        is = ((COSStream)cosObj).createInputStream();
                        int nRead;
                        while ((nRead = is.read(xfaBytes, 0, xfaBytes.length)) != -1) {
                            baos.write(xfaBytes, 0, nRead);
                        }
                        baos.flush();
                    }
                }
            }
            else if (this.xfa.getCOSObject() instanceof COSStream) {
                final byte[] xfaBytes = new byte[1024];
                is = ((COSStream)this.xfa.getCOSObject()).createInputStream();
                int nRead2;
                while ((nRead2 = is.read(xfaBytes, 0, xfaBytes.length)) != -1) {
                    baos.write(xfaBytes, 0, nRead2);
                }
                baos.flush();
            }
        }
        finally {
            if (is != null) {
                is.close();
            }
        }
        return baos.toByteArray();
    }
    
    public Document getDocument() throws ParserConfigurationException, SAXException, IOException {
        return XMLUtil.parse(new ByteArrayInputStream(this.getBytes()), true);
    }
}
