// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.badgerfish;

import java.io.IOException;
import org.codehaus.jettison.Node;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import javax.xml.stream.XMLStreamException;
import org.codehaus.jettison.XsonNamespaceContext;
import javax.xml.namespace.NamespaceContext;
import org.codehaus.jettison.util.FastStack;
import java.io.Writer;
import org.codehaus.jettison.json.JSONObject;
import org.codehaus.jettison.AbstractXMLStreamWriter;

public class BadgerFishXMLStreamWriter extends AbstractXMLStreamWriter
{
    private JSONObject root;
    private JSONObject currentNode;
    private Writer writer;
    private FastStack nodes;
    private String currentKey;
    private NamespaceContext ctx;
    
    public BadgerFishXMLStreamWriter(final Writer writer) {
        this(writer, new JSONObject());
    }
    
    public BadgerFishXMLStreamWriter(final Writer writer, final JSONObject currentNode) {
        this(writer, new JSONObject(), new FastStack());
    }
    
    public BadgerFishXMLStreamWriter(final Writer writer, final JSONObject currentNode, final FastStack nodes) {
        this.currentNode = currentNode;
        this.root = currentNode;
        this.writer = writer;
        this.nodes = nodes;
        this.ctx = new XsonNamespaceContext(nodes);
    }
    
    @Override
    public void close() throws XMLStreamException {
    }
    
    @Override
    public void flush() throws XMLStreamException {
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        return this.ctx;
    }
    
    @Override
    public String getPrefix(final String ns) throws XMLStreamException {
        return this.getNamespaceContext().getPrefix(ns);
    }
    
    @Override
    public Object getProperty(final String arg0) throws IllegalArgumentException {
        return null;
    }
    
    @Override
    public void setDefaultNamespace(final String arg0) throws XMLStreamException {
    }
    
    @Override
    public void setNamespaceContext(final NamespaceContext context) throws XMLStreamException {
        this.ctx = context;
    }
    
    @Override
    public void setPrefix(final String arg0, final String arg1) throws XMLStreamException {
    }
    
    @Override
    public void writeAttribute(final String p, final String ns, final String local, final String value) throws XMLStreamException {
        final String key = this.createAttributeKey(p, ns, local);
        try {
            this.getCurrentNode().put(key, value);
        }
        catch (final JSONException e) {
            throw new XMLStreamException(e);
        }
    }
    
    private String createAttributeKey(final String p, final String ns, final String local) {
        return "@" + this.createKey(p, ns, local);
    }
    
    private String createKey(final String p, final String ns, final String local) {
        if (p == null || p.equals("")) {
            return local;
        }
        return String.valueOf(p) + ":" + local;
    }
    
    @Override
    public void writeAttribute(final String ns, final String local, final String value) throws XMLStreamException {
        this.writeAttribute(null, ns, local, value);
    }
    
    @Override
    public void writeAttribute(final String local, final String value) throws XMLStreamException {
        this.writeAttribute(null, local, value);
    }
    
    @Override
    public void writeCharacters(final String text) throws XMLStreamException {
        try {
            final Object o = this.getCurrentNode().opt("$");
            if (o instanceof JSONArray) {
                ((JSONArray)o).put(text);
            }
            else if (o instanceof String) {
                final JSONArray arr = new JSONArray();
                arr.put(o);
                arr.put(text);
                this.getCurrentNode().put("$", arr);
            }
            else {
                this.getCurrentNode().put("$", text);
            }
        }
        catch (final JSONException e) {
            throw new XMLStreamException(e);
        }
    }
    
    @Override
    public void writeDefaultNamespace(final String ns) throws XMLStreamException {
        this.writeNamespace("", ns);
    }
    
    @Override
    public void writeEndElement() throws XMLStreamException {
        if (this.getNodes().size() > 1) {
            this.getNodes().pop();
            this.currentNode = ((Node)this.getNodes().peek()).getObject();
        }
    }
    
    @Override
    public void writeEntityRef(final String arg0) throws XMLStreamException {
    }
    
    @Override
    public void writeNamespace(String prefix, final String ns) throws XMLStreamException {
        ((Node)this.getNodes().peek()).setNamespace(prefix, ns);
        try {
            JSONObject nsObj = this.getCurrentNode().optJSONObject("@xmlns");
            if (nsObj == null) {
                nsObj = new JSONObject();
                this.getCurrentNode().put("@xmlns", nsObj);
            }
            if (prefix.equals("")) {
                prefix = "$";
            }
            nsObj.put(prefix, ns);
        }
        catch (final JSONException e) {
            throw new XMLStreamException(e);
        }
    }
    
    @Override
    public void writeProcessingInstruction(final String arg0, final String arg1) throws XMLStreamException {
    }
    
    @Override
    public void writeProcessingInstruction(final String arg0) throws XMLStreamException {
    }
    
    @Override
    public void writeStartDocument() throws XMLStreamException {
    }
    
    @Override
    public void writeEndDocument() throws XMLStreamException {
        try {
            this.root.write(this.writer);
            this.writer.flush();
        }
        catch (final JSONException e) {
            throw new XMLStreamException(e);
        }
        catch (final IOException e2) {
            throw new XMLStreamException(e2);
        }
    }
    
    @Override
    public void writeStartElement(final String prefix, final String local, final String ns) throws XMLStreamException {
        try {
            this.currentKey = this.createKey(prefix, ns, local);
            final Object existing = this.getCurrentNode().opt(this.currentKey);
            if (existing instanceof JSONObject) {
                final JSONArray array = new JSONArray();
                array.put(existing);
                final JSONObject newCurrent = new JSONObject();
                array.put(newCurrent);
                this.getCurrentNode().put(this.currentKey, array);
                this.currentNode = newCurrent;
                final Node node = new Node(this.currentNode);
                this.getNodes().push(node);
            }
            else {
                final JSONObject newCurrent2 = new JSONObject();
                if (existing instanceof JSONArray) {
                    ((JSONArray)existing).put(newCurrent2);
                }
                else {
                    this.getCurrentNode().put(this.currentKey, newCurrent2);
                }
                this.currentNode = newCurrent2;
                final Node node2 = new Node(this.currentNode);
                this.getNodes().push(node2);
            }
        }
        catch (final JSONException e) {
            throw new XMLStreamException("Could not write start element!", e);
        }
    }
    
    protected JSONObject getCurrentNode() {
        return this.currentNode;
    }
    
    protected FastStack getNodes() {
        return this.nodes;
    }
}
