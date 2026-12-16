// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.badgerfish;

import javax.xml.namespace.NamespaceContext;
import org.codehaus.jettison.json.JSONArray;
import javax.xml.stream.XMLStreamException;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.Convention;
import org.codehaus.jettison.Node;
import org.codehaus.jettison.json.JSONObject;
import org.codehaus.jettison.util.FastStack;
import org.codehaus.jettison.AbstractXMLStreamReader;

public class BadgerFishXMLStreamReader extends AbstractXMLStreamReader
{
    private static final BadgerFishConvention CONVENTION;
    private FastStack nodes;
    private String currentText;
    
    static {
        CONVENTION = new BadgerFishConvention();
    }
    
    public BadgerFishXMLStreamReader(final JSONObject obj) throws JSONException, XMLStreamException {
        final String rootName = obj.keys().next();
        this.node = new Node(null, rootName, obj.getJSONObject(rootName), BadgerFishXMLStreamReader.CONVENTION);
        (this.nodes = new FastStack()).push(this.node);
        this.event = 7;
    }
    
    @Override
    public int next() throws XMLStreamException {
        if (this.event == 7) {
            this.event = 1;
        }
        else {
            if (this.event == 2 && this.nodes.size() != 0) {
                this.node = (Node)this.nodes.peek();
            }
            if (this.node.getArray() != null && this.node.getArray().length() > this.node.getArrayIndex()) {
                final Node arrayNode = this.node;
                int idx = arrayNode.getArrayIndex();
                try {
                    final Object o = arrayNode.getArray().get(idx);
                    this.processKey(this.node.getCurrentKey(), o);
                }
                catch (final JSONException e) {
                    throw new XMLStreamException(e);
                }
                ++idx;
                arrayNode.setArrayIndex(idx);
            }
            else if (this.node.getKeys() != null && this.node.getKeys().hasNext()) {
                this.processElement();
            }
            else if (this.nodes.size() != 0) {
                this.event = 2;
                this.node = (Node)this.nodes.pop();
            }
            else {
                this.event = 8;
            }
        }
        return this.event;
    }
    
    private void processElement() throws XMLStreamException {
        try {
            final String nextKey = this.node.getKeys().next();
            final Object newObj = this.node.getObject().get(nextKey);
            this.processKey(nextKey, newObj);
        }
        catch (final JSONException e) {
            throw new XMLStreamException(e);
        }
    }
    
    private void processKey(final String nextKey, final Object newObj) throws JSONException, XMLStreamException {
        if (nextKey.equals("$")) {
            this.event = 4;
            if (newObj instanceof JSONArray) {
                final JSONArray arr = (JSONArray)newObj;
                final StringBuilder buf = new StringBuilder();
                for (int i = 0; i < arr.length(); ++i) {
                    buf.append(arr.get(i));
                }
                this.currentText = buf.toString();
            }
            else {
                this.currentText = ((newObj == null) ? null : newObj.toString());
            }
            return;
        }
        if (newObj instanceof JSONObject) {
            this.node = new Node((Node)this.nodes.peek(), nextKey, (JSONObject)newObj, BadgerFishXMLStreamReader.CONVENTION);
            this.nodes.push(this.node);
            this.event = 1;
            return;
        }
        if (!(newObj instanceof JSONArray)) {
            throw new JSONException("Element [" + nextKey + "] did not contain object, array or text content.");
        }
        final JSONArray arr = (JSONArray)newObj;
        if (arr.length() == 0) {
            this.next();
            return;
        }
        this.node.setArray(arr);
        this.node.setArrayIndex(1);
        this.node.setCurrentKey(nextKey);
        this.processKey(nextKey, arr.get(0));
    }
    
    @Override
    public void close() throws XMLStreamException {
    }
    
    @Override
    public String getAttributeType(final int arg0) {
        return null;
    }
    
    @Override
    public String getCharacterEncodingScheme() {
        return null;
    }
    
    @Override
    public String getElementText() throws XMLStreamException {
        return this.currentText;
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        return null;
    }
    
    @Override
    public String getText() {
        return this.currentText;
    }
}
