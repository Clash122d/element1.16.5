// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.util.Iterator;
import org.apache.batik.dom.util.DOMUtilities;
import java.util.HashMap;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.io.OutputStream;
import java.io.IOException;
import org.w3c.dom.Node;
import org.w3c.dom.Document;
import org.apache.batik.dom.util.DocumentFactory;
import org.w3c.dom.Element;
import org.apache.batik.dom.util.SAXDocumentFactory;
import org.apache.batik.dom.GenericDOMImplementation;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.util.Properties;
import java.util.Map;
import org.apache.batik.util.XMLResourceDescriptor;
import org.apache.batik.util.PreferenceManager;

public class XMLPreferenceManager extends PreferenceManager
{
    protected String xmlParserClassName;
    public static final String PREFERENCE_ENCODING = "8859_1";
    
    public XMLPreferenceManager(final String prefFileName) {
        this(prefFileName, null, XMLResourceDescriptor.getXMLParserClassName());
    }
    
    public XMLPreferenceManager(final String prefFileName, final Map defaults) {
        this(prefFileName, defaults, XMLResourceDescriptor.getXMLParserClassName());
    }
    
    public XMLPreferenceManager(final String prefFileName, final String parser) {
        this(prefFileName, null, parser);
    }
    
    public XMLPreferenceManager(final String prefFileName, final Map defaults, final String parser) {
        super(prefFileName, defaults);
        this.internal = new XMLProperties();
        this.xmlParserClassName = parser;
    }
    
    protected class XMLProperties extends Properties
    {
        @Override
        public synchronized void load(final InputStream is) throws IOException {
            final BufferedReader r = new BufferedReader(new InputStreamReader(is, "8859_1"));
            final DocumentFactory df = new SAXDocumentFactory(GenericDOMImplementation.getDOMImplementation(), XMLPreferenceManager.this.xmlParserClassName);
            final Document doc = df.createDocument("http://xml.apache.org/batik/preferences", "preferences", null, r);
            final Element elt = doc.getDocumentElement();
            for (Node n = elt.getFirstChild(); n != null; n = n.getNextSibling()) {
                if (n.getNodeType() == 1 && n.getNodeName().equals("property")) {
                    final String name = ((Element)n).getAttributeNS(null, "name");
                    final StringBuffer cont = new StringBuffer();
                    for (Node c = n.getFirstChild(); c != null && c.getNodeType() == 3; c = c.getNextSibling()) {
                        cont.append(c.getNodeValue());
                    }
                    final String val = cont.toString();
                    this.put(name, val);
                }
            }
        }
        
        @Override
        public synchronized void store(final OutputStream os, final String header) throws IOException {
            final BufferedWriter w = new BufferedWriter(new OutputStreamWriter(os, "8859_1"));
            final Map m = new HashMap();
            this.enumerate(m);
            w.write("<preferences xmlns=\"http://xml.apache.org/batik/preferences\">\n");
            for (final Object o : m.keySet()) {
                final String n = (String)o;
                final String v = m.get(n);
                w.write("<property name=\"" + n + "\">");
                try {
                    w.write(DOMUtilities.contentToString(v, false));
                }
                catch (final IOException ex) {}
                w.write("</property>\n");
            }
            w.write("</preferences>\n");
            w.flush();
        }
        
        private synchronized void enumerate(final Map m) {
            if (this.defaults != null) {
                for (final Object k : m.keySet()) {
                    m.put(k, this.defaults.get(k));
                }
            }
            for (final Object k : this.keySet()) {
                m.put(k, this.get(k));
            }
        }
    }
}
