// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.mapped;

import org.codehaus.jettison.json.JSONArray;
import java.util.Collections;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.codehaus.jettison.Node;
import java.util.Iterator;
import javax.xml.namespace.QName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.NamespaceContext;
import org.codehaus.jettison.Convention;

public class MappedNamespaceConvention implements Convention, NamespaceContext
{
    private static final String DOT_NAMESPACE_SEP = ".";
    private Map<Object, Object> xnsToJns;
    private Map<Object, Object> jnsToXns;
    private List<?> attributesAsElements;
    private List<?> ignoredElements;
    private List<String> jsonAttributesAsElements;
    private boolean supressAtAttributes;
    private boolean ignoreNamespaces;
    private String attributeKey;
    private TypeConverter typeConverter;
    private Set<?> primitiveArrayKeys;
    private boolean dropRootElement;
    private boolean writeNullAsString;
    private boolean ignoreEmptyArrayValues;
    private boolean readNullAsString;
    private boolean escapeForwardSlashAlways;
    private String jsonNamespaceSeparator;
    
    public MappedNamespaceConvention() {
        this.xnsToJns = new HashMap<Object, Object>();
        this.jnsToXns = new HashMap<Object, Object>();
        this.attributeKey = "@";
        this.writeNullAsString = true;
        this.typeConverter = Configuration.newDefaultConverterInstance();
    }
    
    public MappedNamespaceConvention(final Configuration config) {
        this.xnsToJns = new HashMap<Object, Object>();
        this.jnsToXns = new HashMap<Object, Object>();
        this.attributeKey = "@";
        this.writeNullAsString = true;
        this.xnsToJns = config.getXmlToJsonNamespaces();
        this.attributesAsElements = config.getAttributesAsElements();
        this.supressAtAttributes = config.isSupressAtAttributes();
        this.ignoreNamespaces = config.isIgnoreNamespaces();
        this.dropRootElement = config.isDropRootElement();
        this.attributeKey = config.getAttributeKey();
        this.primitiveArrayKeys = config.getPrimitiveArrayKeys();
        this.ignoredElements = config.getIgnoredElements();
        this.ignoreEmptyArrayValues = config.isIgnoreEmptyArrayValues();
        this.escapeForwardSlashAlways = config.isEscapeForwardSlashAlways();
        this.jsonNamespaceSeparator = config.getJsonNamespaceSeparator();
        for (final Map.Entry<?, ?> entry : this.xnsToJns.entrySet()) {
            this.jnsToXns.put(entry.getValue(), entry.getKey());
        }
        this.jsonAttributesAsElements = new ArrayList<String>();
        if (this.attributesAsElements != null) {
            for (final QName q : this.attributesAsElements) {
                this.jsonAttributesAsElements.add(this.createAttributeKey(q.getPrefix(), q.getNamespaceURI(), q.getLocalPart()));
            }
        }
        this.readNullAsString = config.isReadNullAsString();
        this.writeNullAsString = config.isWriteNullAsString();
        this.typeConverter = config.getTypeConverter();
        if (!this.writeNullAsString && this.typeConverter != null) {
            this.typeConverter = new NullStringConverter(this.typeConverter);
        }
    }
    
    @Override
    public void processAttributesAndNamespaces(final Node n, final JSONObject object) throws JSONException {
        final Iterator<?> itr = object.keys();
        while (itr.hasNext()) {
            String k = (String)itr.next();
            if (this.supressAtAttributes) {
                if (k.startsWith(this.attributeKey)) {
                    k = k.substring(1);
                }
                if (this.jsonAttributesAsElements == null) {
                    this.jsonAttributesAsElements = new ArrayList<String>();
                }
                if (!this.jsonAttributesAsElements.contains(k)) {
                    this.jsonAttributesAsElements.add(k);
                }
            }
            if (k.startsWith(this.attributeKey)) {
                final Object o = object.opt(k);
                k = k.substring(1);
                if (k.equals("xmlns")) {
                    if (o instanceof JSONObject) {
                        final JSONObject jo = (JSONObject)o;
                        final Iterator<?> pitr = jo.keys();
                        while (pitr.hasNext()) {
                            final String prefix = (String)pitr.next();
                            final String uri = jo.getString(prefix);
                            n.setNamespace(prefix, uri);
                        }
                    }
                }
                else {
                    final String strValue = (o == null) ? null : o.toString();
                    QName name = null;
                    if (k.contains(this.getNamespaceSeparator())) {
                        name = this.createQName(k, n);
                    }
                    else {
                        name = new QName("", k);
                    }
                    n.setAttribute(name, strValue);
                }
                itr.remove();
            }
            else {
                final int dot = k.lastIndexOf(this.getNamespaceSeparator());
                if (dot == -1) {
                    continue;
                }
                final String jns = k.substring(0, dot);
                final String xns = this.getNamespaceURI(jns);
                n.setNamespace("", xns);
            }
        }
    }
    
    @Override
    public String getNamespaceURI(final String prefix) {
        if (this.ignoreNamespaces) {
            return "";
        }
        return this.jnsToXns.get(prefix);
    }
    
    @Override
    public String getPrefix(final String namespaceURI) {
        if (this.ignoreNamespaces) {
            return "";
        }
        return this.xnsToJns.get(namespaceURI);
    }
    
    @Override
    public Iterator<Object> getPrefixes(final String arg0) {
        if (this.ignoreNamespaces) {
            return Collections.emptySet().iterator();
        }
        return this.jnsToXns.keySet().iterator();
    }
    
    @Override
    public QName createQName(final String rootName, final Node node) {
        return this.createQName(rootName);
    }
    
    private void readAttribute(final Node n, final String k, final JSONArray array) throws JSONException {
        for (int i = 0; i < array.length(); ++i) {
            this.readAttribute(n, k, array.getString(i));
        }
    }
    
    private void readAttribute(final Node n, final String name, final String value) throws JSONException {
        final QName qname = this.createQName(name);
        n.getAttributes().put(qname, value);
    }
    
    private QName createQName(final String name) {
        final String nsSeparator = this.getNamespaceSeparator();
        int dot = name.lastIndexOf(nsSeparator);
        QName qname = null;
        String local = name;
        if (dot == -1) {
            dot = 0;
        }
        else {
            local = local.substring(dot + nsSeparator.length());
        }
        final String jns = name.substring(0, dot);
        final String xns = this.getNamespaceURI(jns);
        if (xns == null) {
            qname = new QName(name);
        }
        else {
            qname = new QName(xns, local);
        }
        return qname;
    }
    
    public String createAttributeKey(final String p, final String ns, final String local) {
        final StringBuilder builder = new StringBuilder();
        if (!this.supressAtAttributes) {
            builder.append(this.attributeKey);
        }
        final String jns = this.getJSONNamespace(p, ns);
        if (jns != null && jns.length() != 0) {
            builder.append(jns).append(this.getNamespaceSeparator());
        }
        return builder.append(local).toString();
    }
    
    private String getJSONNamespace(final String providedPrefix, final String ns) {
        if (ns == null || ns.length() == 0 || this.ignoreNamespaces) {
            return "";
        }
        String jns = this.xnsToJns.get(ns);
        if (jns == null && providedPrefix != null && providedPrefix.length() > 0) {
            jns = providedPrefix;
        }
        if (jns == null) {
            throw new IllegalStateException("Invalid JSON namespace: " + ns);
        }
        return jns;
    }
    
    public String createKey(final String p, final String ns, final String local) {
        final StringBuilder builder = new StringBuilder();
        final String jns = this.getJSONNamespace(p, ns);
        if (jns != null && jns.length() != 0) {
            builder.append(jns).append(this.getNamespaceSeparator());
        }
        return builder.append(local).toString();
    }
    
    public boolean isElement(final String p, final String ns, final String local) {
        if (this.attributesAsElements == null) {
            return false;
        }
        for (final QName q : this.attributesAsElements) {
            if (q.getNamespaceURI().equals(ns) && q.getLocalPart().equals(local)) {
                return true;
            }
        }
        return false;
    }
    
    public Object convertToJSONPrimitive(final String text) {
        return this.typeConverter.convertToJSONPrimitive(text);
    }
    
    public Set<?> getPrimitiveArrayKeys() {
        return this.primitiveArrayKeys;
    }
    
    public boolean isDropRootElement() {
        return this.dropRootElement;
    }
    
    public List<?> getIgnoredElements() {
        return this.ignoredElements;
    }
    
    public boolean isWriteNullAsString() {
        return this.writeNullAsString;
    }
    
    public boolean isReadNullAsString() {
        return this.readNullAsString;
    }
    
    public boolean isIgnoreEmptyArrayValues() {
        return this.ignoreEmptyArrayValues;
    }
    
    public boolean isEscapeForwardSlashAlways() {
        return this.escapeForwardSlashAlways;
    }
    
    public void setEscapeForwardSlashAlways(final boolean escapeForwardSlash) {
        this.escapeForwardSlashAlways = escapeForwardSlash;
    }
    
    public String getNamespaceSeparator() {
        return (this.jsonNamespaceSeparator == null) ? "." : this.jsonNamespaceSeparator;
    }
    
    private static class NullStringConverter implements TypeConverter
    {
        private static final String NULL_STRING = "null";
        private TypeConverter converter;
        
        public NullStringConverter(final TypeConverter converter) {
            this.converter = converter;
        }
        
        @Override
        public Object convertToJSONPrimitive(final String text) {
            if (text != null && "null".equals(text)) {
                return null;
            }
            return this.converter.convertToJSONPrimitive(text);
        }
    }
}
