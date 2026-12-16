// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.xml;

import org.w3c.dom.DOMImplementationList;
import org.w3c.dom.bootstrap.DOMImplementationRegistry;
import org.w3c.dom.Node;
import org.w3c.dom.Document;
import org.w3c.dom.DOMConfiguration;
import java.io.Writer;
import java.io.OutputStream;
import org.w3c.dom.ls.DOMImplementationLS;
import org.w3c.dom.ls.LSOutput;
import org.w3c.dom.ls.LSSerializer;

public final class DOMSerializer
{
    private static final String PARAM_PRETTY_PRINT = "format-pretty-print";
    private static final String PARAM_XML_DECLARATION = "xml-declaration";
    private final LSSerializer serializer;
    private final LSOutput output;
    
    private DOMSerializer() {
        final DOMImplementationLS implementation = Support.getImplementation();
        this.serializer = implementation.createLSSerializer();
        this.output = implementation.createLSOutput();
    }
    
    public DOMSerializer(final OutputStream byteStream, final String encoding) {
        this();
        this.output.setByteStream(byteStream);
        this.output.setEncoding(encoding);
    }
    
    public DOMSerializer(final Writer characterStream) {
        this();
        this.output.setCharacterStream(characterStream);
    }
    
    public void setPrettyPrint(final boolean b) {
        final DOMConfiguration domConfig = this.serializer.getDomConfig();
        if (domConfig.canSetParameter("format-pretty-print", b)) {
            domConfig.setParameter("format-pretty-print", b);
        }
    }
    
    public boolean getPrettyPrint() {
        return Boolean.TRUE.equals(this.serializer.getDomConfig().getParameter("format-pretty-print"));
    }
    
    private void setXMLDeclaration(final boolean b) {
        this.serializer.getDomConfig().setParameter("xml-declaration", b);
    }
    
    public void serialize(final Document document) {
        this.serializeImpl(document, true);
    }
    
    public void serialize(final Node node) {
        this.serializeImpl(node, false);
    }
    
    private void serializeImpl(final Node node, final boolean xmlDeclaration) {
        this.setXMLDeclaration(xmlDeclaration);
        this.serializer.write(node, this.output);
    }
    
    private static class Support
    {
        private static final DOMImplementationRegistry DOM_REGISTRY;
        
        static DOMImplementationLS getImplementation() {
            final DOMImplementationLS domImplementationLS = (DOMImplementationLS)Support.DOM_REGISTRY.getDOMImplementation("LS 3.0");
            if (domImplementationLS == null) {
                final DOMImplementationList domImplementationList = Support.DOM_REGISTRY.getDOMImplementationList("");
                System.err.println("DOM implementations (" + domImplementationList.getLength() + "):");
                for (int i = 0; i < domImplementationList.getLength(); ++i) {
                    System.err.println("    " + domImplementationList.item(i));
                }
                throw new IllegalStateException("Could not create DOM Implementation (no LS support found)");
            }
            return domImplementationLS;
        }
        
        private static DOMImplementationRegistry createDOMRegistry() {
            try {
                return DOMImplementationRegistry.newInstance();
            }
            catch (final ClassNotFoundException | InstantiationException | IllegalAccessException cause) {
                throw new IllegalStateException((Throwable)cause);
            }
        }
        
        static {
            DOM_REGISTRY = createDOMRegistry();
        }
    }
}
