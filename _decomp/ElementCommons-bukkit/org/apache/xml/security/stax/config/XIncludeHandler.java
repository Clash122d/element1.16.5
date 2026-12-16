// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.config;

import org.slf4j.LoggerFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathConstants;
import java.util.Iterator;
import javax.xml.namespace.NamespaceContext;
import javax.xml.xpath.XPathFactoryConfigurationException;
import javax.xml.xpath.XPathFactory;
import org.xml.sax.SAXParseException;
import org.w3c.dom.NodeList;
import javax.xml.transform.Transformer;
import javax.xml.transform.sax.TransformerHandler;
import org.xml.sax.XMLReader;
import javax.xml.transform.TransformerException;
import javax.xml.transform.Source;
import org.w3c.dom.Node;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.sax.SAXResult;
import java.io.IOException;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.sax.SAXTransformerFactory;
import org.xml.sax.helpers.XMLReaderFactory;
import javax.xml.transform.dom.DOMResult;
import java.net.URISyntaxException;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import java.net.MalformedURLException;
import org.xml.sax.Locator;
import java.util.HashMap;
import org.w3c.dom.Document;
import java.net.URI;
import java.util.Map;
import java.net.URL;
import org.xml.sax.ContentHandler;
import org.slf4j.Logger;
import org.xml.sax.helpers.DefaultHandler;

public class XIncludeHandler extends DefaultHandler
{
    private static final transient Logger LOG;
    private static final String xIncludeNS = "http://www.w3.org/2001/XInclude";
    private static final String xIncludeLN = "include";
    private final ContentHandler contentHandler;
    private URL systemId;
    private boolean skipEvents;
    private final Map<URI, Document> uriDocMap;
    
    public XIncludeHandler(final ContentHandler contentHandler) {
        this(contentHandler, new HashMap<URI, Document>());
    }
    
    private XIncludeHandler(final ContentHandler contentHandler, final Map<URI, Document> uriDocMap) {
        this.skipEvents = false;
        this.contentHandler = contentHandler;
        this.uriDocMap = uriDocMap;
    }
    
    @Override
    public void setDocumentLocator(final Locator locator) {
        if (locator.getSystemId() == null && this.systemId == null) {
            throw new UnsupportedOperationException("Please specify a correct systemId to the sax.parse() method!");
        }
        try {
            if (locator.getSystemId() != null) {
                this.systemId = new URL(locator.getSystemId());
            }
        }
        catch (final MalformedURLException e) {
            throw new IllegalArgumentException(e);
        }
        this.contentHandler.setDocumentLocator(locator);
    }
    
    @Override
    public void startDocument() throws SAXException {
        if (!this.skipEvents) {
            this.contentHandler.startDocument();
        }
    }
    
    @Override
    public void endDocument() throws SAXException {
        if (!this.skipEvents) {
            this.contentHandler.endDocument();
        }
    }
    
    @Override
    public void startPrefixMapping(final String prefix, final String uri) throws SAXException {
        if (!this.skipEvents) {
            this.contentHandler.startPrefixMapping(prefix, uri);
        }
    }
    
    @Override
    public void endPrefixMapping(final String prefix) throws SAXException {
        if (!this.skipEvents) {
            this.contentHandler.endPrefixMapping(prefix);
        }
    }
    
    @Override
    public void startElement(final String uri, final String localName, final String qName, final Attributes atts) throws SAXException {
        if ("http://www.w3.org/2001/XInclude".equals(uri) && "include".equals(localName)) {
            final String href = atts.getValue("href");
            if (href == null) {
                throw new SAXException("XInclude href attribute is missing");
            }
            final String parse = atts.getValue("parse");
            if (parse != null && !"xml".equals(parse)) {
                throw new UnsupportedOperationException("Only parse=\"xml\" is currently supported");
            }
            final String xpointer = atts.getValue("xpointer");
            final URL url = ClassLoaderUtils.getResource(href, XIncludeHandler.class);
            if (url == null) {
                throw new SAXException("XML file not found: " + href);
            }
            Document document = null;
            try {
                document = this.uriDocMap.get(url.toURI());
            }
            catch (final URISyntaxException ex) {
                throw new SAXException(ex);
            }
            if (document == null) {
                final DOMResult domResult = new DOMResult();
                try {
                    final XMLReader xmlReader = XMLReaderFactory.createXMLReader();
                    final SAXTransformerFactory saxTransformerFactory = (SAXTransformerFactory)TransformerFactory.newInstance();
                    saxTransformerFactory.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
                    try {
                        saxTransformerFactory.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
                        saxTransformerFactory.setAttribute("http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
                    }
                    catch (final IllegalArgumentException ex2) {}
                    final TransformerHandler transformerHandler = saxTransformerFactory.newTransformerHandler();
                    transformerHandler.setResult(domResult);
                    xmlReader.setContentHandler(new XIncludeHandler(transformerHandler, this.uriDocMap));
                    xmlReader.parse(url.toExternalForm());
                }
                catch (final TransformerConfigurationException e) {
                    throw new SAXException(e);
                }
                catch (final IOException e2) {
                    throw new SAXException(e2);
                }
                document = (Document)domResult.getNode();
                document.setDocumentURI(url.toExternalForm());
                try {
                    this.uriDocMap.put(url.toURI(), document);
                }
                catch (final URISyntaxException e3) {
                    throw new SAXException(e3);
                }
            }
            final SAXResult saxResult = new SAXResult(this);
            this.skipEvents = true;
            try {
                final TransformerFactory transformerFactory = TransformerFactory.newInstance();
                transformerFactory.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
                try {
                    transformerFactory.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
                    transformerFactory.setAttribute("http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
                }
                catch (final IllegalArgumentException ex3) {}
                final Transformer transformer = transformerFactory.newTransformer();
                if (xpointer == null) {
                    transformer.transform(new DOMSource(document, document.getDocumentURI()), saxResult);
                }
                else {
                    final NodeList nodeList = this.evaluateXPointer(xpointer, document);
                    for (int length = nodeList.getLength(), i = 0; i < length; ++i) {
                        final Node node = nodeList.item(i);
                        transformer.transform(new DOMSource(node, document.getDocumentURI()), saxResult);
                    }
                }
            }
            catch (final TransformerConfigurationException e) {
                throw new SAXException(e);
            }
            catch (final TransformerException e4) {
                throw new SAXException(e4);
            }
            finally {
                this.skipEvents = false;
            }
        }
        else {
            this.contentHandler.startElement(uri, localName, qName, atts);
        }
    }
    
    @Override
    public void endElement(final String uri, final String localName, final String qName) throws SAXException {
        if (!"http://www.w3.org/2001/XInclude".equals(uri) || !"include".equals(localName)) {
            this.contentHandler.endElement(uri, localName, qName);
        }
    }
    
    @Override
    public void characters(final char[] ch, final int start, final int length) throws SAXException {
        this.contentHandler.characters(ch, start, length);
    }
    
    @Override
    public void ignorableWhitespace(final char[] ch, final int start, final int length) throws SAXException {
        this.contentHandler.ignorableWhitespace(ch, start, length);
    }
    
    @Override
    public void processingInstruction(final String target, final String data) throws SAXException {
        this.contentHandler.processingInstruction(target, data);
    }
    
    @Override
    public void skippedEntity(final String name) throws SAXException {
        this.contentHandler.skippedEntity(name);
    }
    
    @Override
    public void warning(final SAXParseException e) throws SAXException {
        XIncludeHandler.LOG.warn(e.getMessage(), (Throwable)e);
    }
    
    @Override
    public void error(final SAXParseException e) throws SAXException {
        XIncludeHandler.LOG.error(e.getMessage(), (Throwable)e);
    }
    
    @Override
    public void fatalError(final SAXParseException e) throws SAXException {
        XIncludeHandler.LOG.error(e.getMessage(), (Throwable)e);
    }
    
    private NodeList evaluateXPointer(final String xpointer, final Node node) throws SAXException {
        final String xPointerSchemeString = "xpointer(";
        final String xmlnsSchemeString = "xmlns(";
        int xPointerSchemeIndex = xpointer.indexOf("xpointer(");
        if (xPointerSchemeIndex < 0) {
            throw new SAXException("Only xpointer scheme is supported ATM");
        }
        xPointerSchemeIndex += "xpointer(".length();
        final int xPointerSchemeEndIndex = this.findBalancedEndIndex(xpointer, xPointerSchemeIndex, '(', ')');
        final XPathFactory xPathFactory = XPathFactory.newInstance();
        try {
            xPathFactory.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
        }
        catch (final XPathFactoryConfigurationException ex) {
            throw new SAXException(ex);
        }
        final XPath xPath = xPathFactory.newXPath();
        int xmlnsSchemeIndex = xpointer.indexOf("xmlns(");
        if (xmlnsSchemeIndex >= 0) {
            xmlnsSchemeIndex += "xmlns(".length();
            final int xmlnsSchemeEndIndex = this.findBalancedEndIndex(xpointer, xmlnsSchemeIndex, '(', ')');
            final String namespaceScheme = xpointer.substring(xmlnsSchemeIndex, xmlnsSchemeEndIndex);
            final String[] namespaceSplit = namespaceScheme.split("=");
            xPath.setNamespaceContext(new NamespaceContext() {
                @Override
                public String getNamespaceURI(final String prefix) {
                    if (prefix.equals(namespaceSplit[0])) {
                        return namespaceSplit[1];
                    }
                    return null;
                }
                
                @Override
                public String getPrefix(final String namespaceURI) {
                    if (namespaceURI.equals(namespaceSplit[1])) {
                        return namespaceSplit[0];
                    }
                    return null;
                }
                
                @Override
                public Iterator<String> getPrefixes(final String namespaceURI) {
                    return null;
                }
            });
        }
        try {
            return (NodeList)xPath.evaluate(xpointer.substring(xPointerSchemeIndex, xPointerSchemeEndIndex), node, XPathConstants.NODESET);
        }
        catch (final XPathExpressionException e) {
            throw new SAXException(e);
        }
    }
    
    private int findBalancedEndIndex(final String string, final int startIndex, final char opening, final char ending) {
        int endIndex = -1;
        int openPar = 1;
        for (int length = string.length(), i = startIndex; i < length; ++i) {
            final char curChar = string.charAt(i);
            if (curChar == opening) {
                ++openPar;
            }
            else if (curChar == ending) {
                --openPar;
            }
            if (openPar == 0) {
                endIndex = i;
                break;
            }
        }
        return endIndex;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XIncludeHandler.class);
    }
}
