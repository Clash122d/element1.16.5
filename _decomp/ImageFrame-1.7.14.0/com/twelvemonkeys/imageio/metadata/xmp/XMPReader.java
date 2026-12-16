// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.xmp;

import org.w3c.dom.NamedNodeMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import com.twelvemonkeys.imageio.metadata.Entry;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.IOException;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;
import javax.imageio.IIOException;
import org.xml.sax.InputSource;
import com.twelvemonkeys.imageio.util.IIOUtil;
import org.xml.sax.ErrorHandler;
import org.xml.sax.helpers.DefaultHandler;
import com.twelvemonkeys.lang.Validate;
import com.twelvemonkeys.imageio.metadata.Directory;
import javax.imageio.stream.ImageInputStream;
import com.twelvemonkeys.imageio.metadata.MetadataReader;

public final class XMPReader extends MetadataReader
{
    @Override
    public Directory read(final ImageInputStream imageInputStream) throws IOException {
        Validate.notNull(imageInputStream, "input");
        try {
            final DocumentBuilder documentBuilder = this.createDocumentBuilderFactory().newDocumentBuilder();
            documentBuilder.setErrorHandler(new DefaultHandler());
            final Document parse = documentBuilder.parse(new InputSource(IIOUtil.createStreamAdapter(imageInputStream)));
            return this.parseDirectories(parse.getElementsByTagNameNS("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "RDF").item(0), parse.getElementsByTagNameNS("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "Description"), this.getToolkit(parse));
        }
        catch (final SAXException cause) {
            throw new IIOException(cause.getMessage(), cause);
        }
        catch (final ParserConfigurationException cause2) {
            throw new RuntimeException(cause2);
        }
    }
    
    private DocumentBuilderFactory createDocumentBuilderFactory() throws ParserConfigurationException {
        final DocumentBuilderFactory instance = DocumentBuilderFactory.newInstance();
        instance.setNamespaceAware(true);
        instance.setXIncludeAware(false);
        instance.setExpandEntityReferences(false);
        instance.setAttribute("http://javax.xml.XMLConstants/feature/secure-processing", true);
        instance.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
        instance.setAttribute("http://javax.xml.XMLConstants/property/accessExternalSchema", "");
        instance.setFeature("http://xml.org/sax/features/external-general-entities", false);
        instance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        instance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        return instance;
    }
    
    private String getToolkit(final Document document) {
        final NodeList elementsByTagNameNS = document.getElementsByTagNameNS("adobe:ns:meta/", "xmpmeta");
        if (elementsByTagNameNS == null || elementsByTagNameNS.getLength() <= 0) {
            return null;
        }
        final Node namedItemNS = elementsByTagNameNS.item(0).getAttributes().getNamedItemNS("adobe:ns:meta/", "xmptk");
        return (namedItemNS != null) ? namedItemNS.getNodeValue() : null;
    }
    
    private XMPDirectory parseDirectories(final Node node, final NodeList list, final String s) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (final Node node2 : this.asIterable(list)) {
            if (node2.getParentNode() != node) {
                continue;
            }
            this.parseAttributesForKnownElements(linkedHashMap, node2);
            for (final Node node3 : this.asIterable(node2.getChildNodes())) {
                if (node3.getNodeType() != 1) {
                    continue;
                }
                Object o = linkedHashMap.get(node3.getNamespaceURI());
                if (o == null) {
                    o = new ArrayList<XMPEntry>();
                    linkedHashMap.put(node3.getNamespaceURI(), o);
                }
                Object o2;
                if (this.isResourceType(node3)) {
                    o2 = this.parseAsResource(node3);
                }
                else {
                    final LinkedHashMap linkedHashMap2 = new LinkedHashMap<String, List<Entry>>();
                    this.parseAttributesForKnownElements(linkedHashMap2, node3);
                    if (!linkedHashMap2.isEmpty()) {
                        final ArrayList list2 = new ArrayList(linkedHashMap2.size());
                        final Iterator iterator3 = linkedHashMap2.entrySet().iterator();
                        while (iterator3.hasNext()) {
                            list2.addAll(((Map.Entry<K, Collection>)iterator3.next()).getValue());
                        }
                        o2 = new RDFDescription((Collection<? extends Entry>)list2);
                    }
                    else {
                        o2 = this.getChildTextValue(node3);
                    }
                }
                ((List<XMPEntry>)o).add(new XMPEntry(node3.getNamespaceURI() + node3.getLocalName(), node3.getLocalName(), o2));
            }
        }
        final ArrayList list3 = new ArrayList(linkedHashMap.size());
        for (final Map.Entry entry : linkedHashMap.entrySet()) {
            list3.add((Object)new RDFDescription((String)entry.getKey(), (Collection<? extends Entry>)entry.getValue()));
        }
        return new XMPDirectory((Collection<? extends Directory>)list3, s);
    }
    
    private boolean isResourceType(final Node node) {
        final Node namedItemNS = node.getAttributes().getNamedItemNS("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "parseType");
        return namedItemNS != null && "Resource".equals(namedItemNS.getNodeValue());
    }
    
    private RDFDescription parseAsResource(final Node node) {
        final ArrayList list = new ArrayList();
        for (final Node node2 : this.asIterable(node.getChildNodes())) {
            if (node2.getNodeType() != 1) {
                continue;
            }
            list.add(new XMPEntry(node2.getNamespaceURI() + node2.getLocalName(), node2.getLocalName(), this.getChildTextValue(node2)));
        }
        return new RDFDescription(list);
    }
    
    private void parseAttributesForKnownElements(final Map<String, List<Entry>> map, final Node node) {
        for (final Node node2 : this.asIterable(node.getAttributes())) {
            if (!XMP.ELEMENTS.contains(node2.getNamespaceURI())) {
                continue;
            }
            List list = map.get(node2.getNamespaceURI());
            if (list == null) {
                list = new ArrayList();
                map.put(node2.getNamespaceURI(), list);
            }
            list.add(new XMPEntry(node2.getNamespaceURI() + node2.getLocalName(), node2.getLocalName(), node2.getNodeValue()));
        }
    }
    
    private Object getChildTextValue(final Node node) {
        for (final Node node2 : this.asIterable(node.getChildNodes())) {
            if ("http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(node2.getNamespaceURI()) && "Alt".equals(node2.getLocalName())) {
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (final Node node3 : this.asIterable(node2.getChildNodes())) {
                    if ("http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(node3.getNamespaceURI()) && "li".equals(node3.getLocalName())) {
                        final Node namedItem = node3.getAttributes().getNamedItem("xml:lang");
                        linkedHashMap.put((namedItem == null) ? null : namedItem.getTextContent(), this.getChildTextValue(node3));
                    }
                }
                return linkedHashMap;
            }
            if ("http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(node2.getNamespaceURI()) && ("Seq".equals(node2.getLocalName()) || "Bag".equals(node2.getLocalName()))) {
                final ArrayList list = new ArrayList();
                for (final Node node4 : this.asIterable(node2.getChildNodes())) {
                    if ("http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(node4.getNamespaceURI()) && "li".equals(node4.getLocalName())) {
                        list.add(this.getChildTextValue(node4));
                    }
                }
                return Collections.unmodifiableList((List<?>)list);
            }
        }
        if (this.isResourceType(node)) {
            return this.parseAsResource(node);
        }
        final Node firstChild = node.getFirstChild();
        final String s = (firstChild != null) ? firstChild.getNodeValue() : null;
        return (s != null) ? s.trim() : "";
    }
    
    private Iterable<? extends Node> asIterable(final NamedNodeMap namedNodeMap) {
        return new Iterable<Node>() {
            @Override
            public Iterator<Node> iterator() {
                return new Iterator<Node>() {
                    private int index;
                    
                    @Override
                    public boolean hasNext() {
                        return namedNodeMap != null && namedNodeMap.getLength() > this.index;
                    }
                    
                    @Override
                    public Node next() {
                        return namedNodeMap.item(this.index++);
                    }
                    
                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException("Method remove not supported");
                    }
                };
            }
        };
    }
    
    private Iterable<? extends Node> asIterable(final NodeList list) {
        return new Iterable<Node>() {
            @Override
            public Iterator<Node> iterator() {
                return new Iterator<Node>() {
                    private int index;
                    
                    @Override
                    public boolean hasNext() {
                        return list != null && list.getLength() > this.index;
                    }
                    
                    @Override
                    public Node next() {
                        return list.item(this.index++);
                    }
                    
                    @Override
                    public void remove() {
                        throw new UnsupportedOperationException("Method remove not supported");
                    }
                };
            }
        };
    }
}
