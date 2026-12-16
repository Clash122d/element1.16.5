// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import javax.xml.transform.Transformer;
import javax.xml.transform.sax.TransformerHandler;
import org.xml.sax.ContentHandler;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.sax.SAXTransformerFactory;
import javax.xml.transform.stream.StreamResult;
import java.io.OutputStream;
import org.xml.sax.SAXException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.Result;

public final class XMPSerializer
{
    private static final String DEFAULT_ENCODING = "UTF-8";
    
    private XMPSerializer() {
    }
    
    public static void writeXML(final Metadata meta, final Result res) throws TransformerConfigurationException, SAXException {
        writeXML(meta, res, false, false);
    }
    
    public static void writeXMPPacket(final Metadata meta, final OutputStream out, final boolean readOnlyXMP) throws TransformerConfigurationException, SAXException {
        final StreamResult res = new StreamResult(out);
        writeXML(meta, res, true, readOnlyXMP);
    }
    
    private static void writeXML(final Metadata meta, final Result res, final boolean asXMPPacket, final boolean readOnlyXMP) throws TransformerConfigurationException, SAXException {
        final SAXTransformerFactory tFactory = (SAXTransformerFactory)TransformerFactory.newInstance();
        final TransformerHandler handler = tFactory.newTransformerHandler();
        final Transformer transformer = handler.getTransformer();
        if (asXMPPacket) {
            transformer.setOutputProperty("omit-xml-declaration", "yes");
        }
        transformer.setOutputProperty("encoding", "UTF-8");
        try {
            transformer.setOutputProperty("indent", "yes");
        }
        catch (final IllegalArgumentException ex) {}
        handler.setResult(res);
        handler.startDocument();
        if (asXMPPacket) {
            handler.processingInstruction("xpacket", "begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"");
        }
        meta.toSAX(handler);
        if (asXMPPacket) {
            if (readOnlyXMP) {
                handler.processingInstruction("xpacket", "end=\"r\"");
            }
            else {
                final StringBuffer sb = new StringBuffer(101);
                sb.append('\n');
                for (int i = 0; i < 100; ++i) {
                    sb.append(" ");
                }
                final char[] padding = sb.toString().toCharArray();
                for (int j = 0; j < 40; ++j) {
                    handler.characters(padding, 0, padding.length);
                }
                handler.characters(new char[] { '\n' }, 0, 1);
                handler.processingInstruction("xpacket", "end=\"w\"");
            }
        }
        handler.endDocument();
    }
}
