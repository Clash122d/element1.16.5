// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl.imageio;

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
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;
import org.apache.xmlgraphics.image.loader.ImageSize;
import javax.imageio.metadata.IIOMetadata;

public final class ImageIOUtil
{
    public static final Object IMAGEIO_METADATA;
    
    private ImageIOUtil() {
    }
    
    public static void extractResolution(final IIOMetadata iiometa, final ImageSize size) {
        if (iiometa != null && iiometa.isStandardMetadataFormatSupported()) {
            final Element metanode = (Element)iiometa.getAsTree("javax_imageio_1.0");
            final Element dim = getChild(metanode, "Dimension");
            if (dim != null) {
                double dpiHorz = size.getDpiHorizontal();
                double dpiVert = size.getDpiVertical();
                Element child = getChild(dim, "HorizontalPixelSize");
                if (child != null) {
                    final float value = Float.parseFloat(child.getAttribute("value"));
                    if (value != 0.0f && !Float.isInfinite(value)) {
                        dpiHorz = 25.4f / value;
                    }
                }
                child = getChild(dim, "VerticalPixelSize");
                if (child != null) {
                    final float value = Float.parseFloat(child.getAttribute("value"));
                    if (value != 0.0f && !Float.isInfinite(value)) {
                        dpiVert = 25.4f / value;
                    }
                }
                size.setResolution(dpiHorz, dpiVert);
                size.calcSizeFromPixels();
            }
        }
    }
    
    public static Element getChild(final Element el, final String name) {
        final NodeList nodes = el.getElementsByTagName(name);
        if (nodes.getLength() > 0) {
            return (Element)nodes.item(0);
        }
        return null;
    }
    
    public static void dumpMetadataToSystemOut(final IIOMetadata iiometa) {
        final String[] metadataFormatNames;
        final String[] metanames = metadataFormatNames = iiometa.getMetadataFormatNames();
        for (final String metaname : metadataFormatNames) {
            System.out.println("--->" + metaname);
            dumpNodeToSystemOut(iiometa.getAsTree(metaname));
        }
    }
    
    private static void dumpNodeToSystemOut(final Node node) {
        Transformer trans = null;
        try {
            trans = TransformerFactory.newInstance().newTransformer();
            trans.setOutputProperty("omit-xml-declaration", "yes");
            trans.setOutputProperty("indent", "yes");
            final Source src = new DOMSource(node);
            final Result res = new StreamResult(System.out);
            trans.transform(src, res);
        }
        catch (final TransformerConfigurationException e) {
            e.printStackTrace();
        }
        catch (final TransformerException e2) {
            e2.printStackTrace();
        }
    }
    
    static {
        IMAGEIO_METADATA = IIOMetadata.class;
    }
}
