// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.mapped;

import java.util.Set;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.Convention;
import org.codehaus.jettison.Node;
import javax.xml.stream.XMLStreamException;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import javax.xml.namespace.NamespaceContext;
import org.codehaus.jettison.util.FastStack;
import org.codehaus.jettison.AbstractXMLStreamReader;

public class MappedXMLStreamReader extends AbstractXMLStreamReader
{
    private FastStack nodes;
    private String currentValue;
    private MappedNamespaceConvention convention;
    private String valueKey;
    private NamespaceContext ctx;
    private int popArrayNodes;
    
    public MappedXMLStreamReader(final JSONObject obj) throws JSONException, XMLStreamException {
        this(obj, new MappedNamespaceConvention());
    }
    
    public MappedXMLStreamReader(final JSONObject obj, final MappedNamespaceConvention con) throws JSONException, XMLStreamException {
        this.valueKey = "$";
        final String rootName = obj.keys().next();
        this.convention = con;
        this.nodes = new FastStack();
        this.ctx = con;
        final Object top = obj.get(rootName);
        if (top instanceof JSONObject) {
            this.node = new Node(null, rootName, (JSONObject)top, this.convention);
        }
        else if (top instanceof JSONArray && (((JSONArray)top).length() != 1 || !((JSONArray)top).get(0).equals(""))) {
            this.node = new Node(null, rootName, obj, this.convention);
        }
        else {
            this.node = new Node(rootName, this.convention);
            this.convention.processAttributesAndNamespaces(this.node, obj);
            this.currentValue = (JSONObject.NULL.equals(top) ? null : top.toString());
        }
        this.nodes.push(this.node);
        this.event = 7;
    }
    
    @Override
    public int next() throws XMLStreamException {
        if (this.event == 7) {
            this.event = 1;
        }
        else if (this.event == 4) {
            this.event = 2;
            this.node = (Node)this.nodes.pop();
            this.currentValue = null;
        }
        else if (this.event == 1 || this.event == 2) {
            if (this.event == 2 && this.nodes.size() > 0) {
                this.node = (Node)this.nodes.peek();
                if (this.popArrayNodes > 0) {
                    this.nodes.pop();
                    if (this.node.getArray() != null) {
                        --this.popArrayNodes;
                        return this.event = 2;
                    }
                }
            }
            if (this.currentValue != null) {
                this.event = 4;
            }
            else if ((this.node.getKeys() != null && this.node.getKeys().hasNext()) || this.node.getArray() != null) {
                this.processElement();
            }
            else if (this.nodes.size() > 0) {
                this.event = 2;
                this.node = (Node)this.nodes.pop();
            }
            else {
                this.event = 8;
            }
        }
        if (this.nodes.size() > 0) {
            final Node next = (Node)this.nodes.peek();
            if (this.event == 1 && next.getName().getLocalPart().equals(this.valueKey)) {
                this.event = 4;
                this.node = (Node)this.nodes.pop();
            }
        }
        return this.event;
    }
    
    private void processElement() throws XMLStreamException {
        try {
            Object newObj = null;
            String nextKey = null;
            if (this.node.getArray() != null) {
                int index = this.node.getArrayIndex();
                if (index >= this.node.getArray().length()) {
                    this.nodes.pop();
                    this.node = (Node)this.nodes.peek();
                    if (this.node == null) {
                        this.event = 8;
                        return;
                    }
                    if ((this.node.getKeys() != null && this.node.getKeys().hasNext()) || this.node.getArray() != null) {
                        if (this.popArrayNodes > 0) {
                            this.node = (Node)this.nodes.pop();
                        }
                        this.processElement();
                    }
                    else {
                        this.event = 2;
                        this.node = (Node)this.nodes.pop();
                    }
                    return;
                }
                else {
                    newObj = this.node.getArray().get(index++);
                    nextKey = this.node.getName().getLocalPart();
                    if (!"".equals(this.node.getName().getNamespaceURI())) {
                        nextKey = String.valueOf(this.convention.getPrefix(this.node.getName().getNamespaceURI())) + this.getConvention().getNamespaceSeparator() + nextKey;
                    }
                    this.node.setArrayIndex(index);
                }
            }
            else {
                nextKey = this.node.getKeys().next();
                newObj = this.node.getObject().get(nextKey);
            }
            if (newObj instanceof String) {
                this.node = new Node(nextKey, this.convention);
                this.nodes.push(this.node);
                this.currentValue = (String)newObj;
                this.event = 1;
                return;
            }
            if (newObj instanceof JSONArray) {
                final JSONArray array = (JSONArray)newObj;
                if (!this.processUniformArrayIfPossible(nextKey, array)) {
                    (this.node = new Node(nextKey, this.convention)).setArray(array);
                    this.node.setArrayIndex(0);
                    this.nodes.push(this.node);
                    this.processElement();
                }
                return;
            }
            if (newObj instanceof JSONObject) {
                this.node = new Node((Node)this.nodes.peek(), nextKey, (JSONObject)newObj, this.convention);
                this.nodes.push(this.node);
                this.event = 1;
                return;
            }
            this.node = new Node(nextKey, this.convention);
            this.nodes.push(this.node);
            this.currentValue = (JSONObject.NULL.equals(newObj) ? null : newObj.toString());
            this.event = 1;
        }
        catch (final JSONException e) {
            throw new XMLStreamException(e);
        }
    }
    
    private boolean processUniformArrayIfPossible(final String arrayKey, final JSONArray array) throws JSONException, XMLStreamException {
        if (!this.isAvoidArraySpecificEvents(arrayKey)) {
            return false;
        }
        final int arrayLength = array.length();
        int depth = 0;
        String lastKey = null;
        final int parentIndex = this.nodes.size();
        final boolean isRoot = this.nodes.get(0).getName().getLocalPart().equals(arrayKey);
        final Node parent = isRoot ? this.node : new Node(arrayKey, this.convention);
        for (int i = arrayLength - 1; i >= 0; --i) {
            final Object object = array.get(i);
            if (object instanceof JSONObject) {
                final JSONObject jsonObject = (JSONObject)object;
                if (jsonObject.length() == 1) {
                    final String theKey = jsonObject.keys().next().toString();
                    if (lastKey != null && !lastKey.equals(theKey)) {
                        lastKey = null;
                        break;
                    }
                    lastKey = theKey;
                    ++depth;
                    final Node theNode = new Node(parent, theKey, jsonObject, this.convention);
                    this.nodes.push(theNode);
                }
            }
        }
        if (lastKey == null) {
            for (int i = 0; i < depth; ++i) {
                this.nodes.pop();
            }
            return false;
        }
        parent.setArray(array);
        parent.setArrayIndex(arrayLength);
        if (!isRoot) {
            this.nodes.add(parentIndex, parent);
            this.nodes.push(parent);
            this.node = parent;
            this.event = 1;
        }
        else {
            this.node = (Node)this.nodes.pop();
            this.processElement();
        }
        ++this.popArrayNodes;
        return true;
    }
    
    @Override
    public void close() throws XMLStreamException {
    }
    
    @Override
    public String getElementText() throws XMLStreamException {
        this.event = 4;
        return this.currentValue;
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        return this.ctx;
    }
    
    @Override
    public String getText() {
        if (this.currentValue != null && "null".equals(this.currentValue) && !this.convention.isReadNullAsString()) {
            return null;
        }
        return this.currentValue;
    }
    
    public void setValueKey(final String valueKey) {
        this.valueKey = valueKey;
    }
    
    public boolean isAvoidArraySpecificEvents(final String key) {
        final Set<?> keys = this.convention.getPrimitiveArrayKeys();
        return keys != null && keys.contains(key);
    }
    
    public MappedNamespaceConvention getConvention() {
        return this.convention;
    }
}
