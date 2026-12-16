// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerConfigurationException;
import java.io.OutputStream;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.TransformerFactory;
import org.w3c.dom.Node;
import javax.imageio.metadata.IIOMetadata;

public final class ImageIODebugUtil
{
    private ImageIODebugUtil() {
    }
    
    public static void dumpMetadata(final IIOMetadata meta, final boolean nativeFormat) {
        String format;
        if (nativeFormat) {
            format = meta.getNativeMetadataFormatName();
        }
        else {
            format = "javax_imageio_1.0";
        }
        final Node node = meta.getAsTree(format);
        dumpNode(node);
    }
    
    public static void dumpNode(final Node node) {
        try {
            final TransformerFactory tf = TransformerFactory.newInstance();
            final Transformer t = tf.newTransformer();
            t.setOutputProperty("omit-xml-declaration", "yes");
            final Source src = new DOMSource(node);
            final Result res = new StreamResult(System.out);
            t.transform(src, res);
        }
        catch (final TransformerConfigurationException e) {
            e.printStackTrace();
        }
        catch (final TransformerException e2) {
            e2.printStackTrace();
        }
    }
}
