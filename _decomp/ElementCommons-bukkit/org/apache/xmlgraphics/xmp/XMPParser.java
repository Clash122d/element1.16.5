// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import javax.xml.transform.Transformer;
import javax.xml.transform.Result;
import org.xml.sax.ContentHandler;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerException;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import java.net.URL;

public final class XMPParser
{
    private XMPParser() {
    }
    
    public static Metadata parseXMP(final URL url) throws TransformerException {
        return parseXMP(new StreamSource(url.toExternalForm()));
    }
    
    public static Metadata parseXMP(final Source src) throws TransformerException {
        final TransformerFactory tFactory = TransformerFactory.newInstance();
        final Transformer transformer = tFactory.newTransformer();
        final XMPHandler handler = createXMPHandler();
        final SAXResult res = new SAXResult(handler);
        transformer.transform(src, res);
        return handler.getMetadata();
    }
    
    public static XMPHandler createXMPHandler() {
        return new XMPHandler();
    }
}
