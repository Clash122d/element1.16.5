// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.mapped;

import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import java.io.IOException;
import java.util.List;
import org.codehaus.jettison.json.JSONObject;
import javax.xml.stream.XMLStreamException;
import java.util.Stack;
import javax.xml.namespace.NamespaceContext;
import java.io.Writer;
import org.codehaus.jettison.AbstractXMLStreamWriter;

public class MappedXMLStreamWriter extends AbstractXMLStreamWriter
{
    private static final String MIXED_CONTENT_VALUE_KEY = "$";
    private MappedNamespaceConvention convention;
    protected Writer writer;
    private NamespaceContext namespaceContext;
    private String valueKey;
    private Stack<JSONProperty> stack;
    private JSONProperty current;
    
    public MappedXMLStreamWriter(final MappedNamespaceConvention convention, final Writer writer) {
        this.valueKey = "$";
        this.stack = new Stack<JSONProperty>();
        this.convention = convention;
        this.writer = writer;
        this.namespaceContext = convention;
    }
    
    private String getPropertyArrayKey(final JSONProperty property) {
        return this.isArrayKeysWithSlashAvailable() ? property.getTreeKey() : property.getKey();
    }
    
    @Override
    public NamespaceContext getNamespaceContext() {
        return this.namespaceContext;
    }
    
    @Override
    public void setNamespaceContext(final NamespaceContext context) throws XMLStreamException {
        this.namespaceContext = context;
    }
    
    public String getTextKey() {
        return this.valueKey;
    }
    
    public void setValueKey(final String valueKey) {
        this.valueKey = valueKey;
    }
    
    @Override
    public void writeStartDocument() throws XMLStreamException {
        this.current = new JSONPropertyObject(null, null, new JSONObject(this.convention.isDropRootElement(), this.convention.getIgnoredElements(), this.convention.isWriteNullAsString(), this.convention.isEscapeForwardSlashAlways()));
        this.stack.clear();
    }
    
    @Override
    public void writeStartElement(final String prefix, final String local, final String ns) throws XMLStreamException {
        final String parentKey = this.current.getTreeKey();
        this.stack.push(this.current);
        final String key = this.convention.createKey(prefix, ns, local);
        this.current = new JSONPropertyString(key, parentKey);
    }
    
    @Override
    public void writeAttribute(final String prefix, final String ns, final String local, final String value) throws XMLStreamException {
        final String key = this.convention.isElement(prefix, ns, local) ? this.convention.createKey(prefix, ns, local) : this.convention.createAttributeKey(prefix, ns, local);
        final JSONPropertyString prop = new JSONPropertyString(key, null);
        prop.addText(value);
        this.current = this.current.withProperty(prop, false);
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
        this.current.addText(text);
    }
    
    @Override
    public void writeEndElement() throws XMLStreamException {
        if (this.stack.isEmpty()) {
            throw new XMLStreamException("Too many closing tags.");
        }
        this.current = this.stack.pop().withProperty(this.current);
    }
    
    @Override
    public void writeEndDocument() throws XMLStreamException {
        if (!this.stack.isEmpty()) {
            throw new XMLStreamException("Missing some closing tags.");
        }
        this.writeJSONObject((JSONObject)this.current.getValue());
        try {
            this.writer.flush();
        }
        catch (final IOException e) {
            throw new XMLStreamException(e);
        }
    }
    
    protected void writeJSONObject(final JSONObject root) throws XMLStreamException {
        try {
            if (root == null) {
                this.writer.write("null");
            }
            else {
                root.write(this.writer);
            }
        }
        catch (final JSONException e) {
            throw new XMLStreamException(e);
        }
        catch (final IOException e2) {
            throw new XMLStreamException(e2);
        }
    }
    
    @Override
    public void close() throws XMLStreamException {
    }
    
    @Override
    public void flush() throws XMLStreamException {
    }
    
    @Override
    public String getPrefix(final String arg0) throws XMLStreamException {
        return null;
    }
    
    @Override
    public Object getProperty(final String arg0) throws IllegalArgumentException {
        return null;
    }
    
    @Override
    public void setDefaultNamespace(final String arg0) throws XMLStreamException {
    }
    
    @Override
    public void setPrefix(final String arg0, final String arg1) throws XMLStreamException {
    }
    
    @Override
    public void writeDefaultNamespace(final String arg0) throws XMLStreamException {
    }
    
    @Override
    public void writeEntityRef(final String arg0) throws XMLStreamException {
    }
    
    @Override
    public void writeNamespace(final String arg0, final String arg1) throws XMLStreamException {
    }
    
    @Override
    public void writeProcessingInstruction(final String arg0) throws XMLStreamException {
    }
    
    @Override
    public void writeProcessingInstruction(final String arg0, final String arg1) throws XMLStreamException {
    }
    
    public MappedNamespaceConvention getConvention() {
        return this.convention;
    }
    
    private abstract class JSONProperty
    {
        private String key;
        private String parentKey;
        
        public JSONProperty(final String key, final String parentKey) {
            this.key = key;
            this.parentKey = parentKey;
        }
        
        public String getKey() {
            return this.key;
        }
        
        public String getParentKey() {
            return this.parentKey;
        }
        
        public String getTreeKey() {
            return (this.parentKey == null) ? this.key : (String.valueOf(this.parentKey) + "/" + this.key);
        }
        
        public abstract Object getValue();
        
        public abstract void addText(final String p0);
        
        public abstract JSONPropertyObject withProperty(final JSONProperty p0, final boolean p1);
        
        public JSONPropertyObject withProperty(final JSONProperty property) {
            return this.withProperty(property, true);
        }
    }
    
    private final class JSONPropertyString extends JSONProperty
    {
        private StringBuilder object;
        
        public JSONPropertyString(final String key, final String parentKey) {
            super(key, parentKey);
            this.object = new StringBuilder();
        }
        
        @Override
        public Object getValue() {
            return this.object.toString();
        }
        
        @Override
        public void addText(final String text) {
            this.object.append(text);
        }
        
        @Override
        public JSONPropertyObject withProperty(final JSONProperty property, final boolean add) {
            final JSONObject jo = new JSONObject(false, MappedXMLStreamWriter.this.convention.getIgnoredElements(), MappedXMLStreamWriter.this.convention.isWriteNullAsString(), MappedXMLStreamWriter.this.convention.isEscapeForwardSlashAlways());
            try {
                String strValue = this.getValue().toString();
                if ("$" == MappedXMLStreamWriter.this.valueKey) {
                    strValue = strValue.trim();
                }
                if (strValue.length() > 0) {
                    jo.put(MappedXMLStreamWriter.this.valueKey, strValue);
                }
                Object value = property.getValue();
                final boolean emptyString = value instanceof String && ((String)value).isEmpty();
                if (add && value instanceof String && !emptyString) {
                    value = MappedXMLStreamWriter.this.convention.convertToJSONPrimitive((String)value);
                }
                if (MappedXMLStreamWriter.this.getSerializedAsArrays().contains(MappedXMLStreamWriter.this.getPropertyArrayKey(property))) {
                    final JSONArray values = new JSONArray();
                    if (!MappedXMLStreamWriter.this.convention.isIgnoreEmptyArrayValues() || (!emptyString && value != null)) {
                        values.put(value);
                    }
                    value = values;
                }
                jo.put(property.getKey(), value);
            }
            catch (final JSONException e) {
                throw new AssertionError((Object)e);
            }
            return new JSONPropertyObject(this.getKey(), this.getParentKey(), jo);
        }
    }
    
    private final class JSONPropertyObject extends JSONProperty
    {
        private JSONObject object;
        
        public JSONPropertyObject(final String key, final String parentKey, final JSONObject object) {
            super(key, parentKey);
            this.object = object;
        }
        
        @Override
        public Object getValue() {
            return this.object;
        }
        
        @Override
        public void addText(String text) {
            if ("$" == MappedXMLStreamWriter.this.valueKey) {
                text = text.trim();
                if (text.length() == 0) {
                    return;
                }
            }
            try {
                text = String.valueOf(this.object.getString(MappedXMLStreamWriter.this.valueKey)) + text;
            }
            catch (final JSONException ex) {}
            try {
                if (MappedXMLStreamWriter.this.valueKey != null) {
                    this.object.put(MappedXMLStreamWriter.this.valueKey, text);
                }
            }
            catch (final JSONException e) {
                throw new AssertionError((Object)e);
            }
        }
        
        @Override
        public JSONPropertyObject withProperty(final JSONProperty property, final boolean add) {
            Object value = property.getValue();
            if (add && value instanceof String) {
                value = MappedXMLStreamWriter.this.convention.convertToJSONPrimitive((String)value);
            }
            final Object old = this.object.opt(property.getKey());
            try {
                if (old != null) {
                    JSONArray values;
                    if (old instanceof JSONArray) {
                        values = (JSONArray)old;
                    }
                    else {
                        values = new JSONArray();
                        values.put(old);
                    }
                    values.put(value);
                    this.object.put(property.getKey(), values);
                }
                else if (MappedXMLStreamWriter.this.getSerializedAsArrays().contains(MappedXMLStreamWriter.this.getPropertyArrayKey(property))) {
                    final JSONArray values = new JSONArray();
                    final boolean emptyString = value instanceof String && ((String)value).isEmpty();
                    if (!MappedXMLStreamWriter.this.convention.isIgnoreEmptyArrayValues() || (!emptyString && value != null)) {
                        values.put(value);
                    }
                    this.object.put(property.getKey(), values);
                }
                else {
                    this.object.put(property.getKey(), value);
                }
            }
            catch (final JSONException e) {
                e.printStackTrace();
            }
            return this;
        }
    }
}
