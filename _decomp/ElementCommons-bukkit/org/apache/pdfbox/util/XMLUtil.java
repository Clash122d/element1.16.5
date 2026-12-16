// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import org.xml.sax.SAXException;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.IOException;
import org.w3c.dom.Document;
import java.io.InputStream;

public final class XMLUtil
{
    private XMLUtil() {
    }
    
    public static Document parse(final InputStream is) throws IOException {
        return parse(is, false);
    }
    
    public static Document parse(final InputStream is, final boolean nsAware) throws IOException {
        try {
            final DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
            builderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            builderFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            builderFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            builderFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
            builderFactory.setXIncludeAware(false);
            builderFactory.setExpandEntityReferences(false);
            builderFactory.setNamespaceAware(nsAware);
            final DocumentBuilder builder = builderFactory.newDocumentBuilder();
            return builder.parse(is);
        }
        catch (final FactoryConfigurationError e) {
            throw new IOException(e.getMessage(), e);
        }
        catch (final ParserConfigurationException e2) {
            throw new IOException(e2.getMessage(), e2);
        }
        catch (final SAXException e3) {
            throw new IOException(e3.getMessage(), e3);
        }
    }
    
    public static String getNodeValue(final Element node) {
        final StringBuilder sb = new StringBuilder();
        final NodeList children = node.getChildNodes();
        for (int numNodes = children.getLength(), i = 0; i < numNodes; ++i) {
            final Node next = children.item(i);
            if (next instanceof Text) {
                sb.append(next.getNodeValue());
            }
        }
        return sb.toString();
    }
}
