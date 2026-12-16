// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.imageio;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import java.io.OutputStream;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.TransformerFactory;
import org.w3c.dom.Node;
import javax.imageio.metadata.IIOMetadata;

public class ImageIODebugUtil
{
    public static void dumpMetadata(final IIOMetadata meta) {
        final String format = meta.getNativeMetadataFormatName();
        final Node node = meta.getAsTree(format);
        dumpNode(node);
    }
    
    public static void dumpNode(final Node node) {
        try {
            final TransformerFactory tf = TransformerFactory.newInstance();
            final Transformer t = tf.newTransformer();
            final Source src = new DOMSource(node);
            final Result res = new StreamResult(System.out);
            t.transform(src, res);
            System.out.println();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
