// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.mapped;

import java.util.HashMap;
import java.util.Collections;
import java.util.Set;
import java.util.List;
import java.util.Map;

public class Configuration
{
    private static final String JETTISON_TYPE_CONVERTER_CLASS_KEY = "jettison.mapped.typeconverter.class";
    private static final ConverterFactory converterFactory;
    private Map xmlToJsonNamespaces;
    private List attributesAsElements;
    private List ignoredElements;
    private boolean supressAtAttributes;
    private String attributeKey;
    private boolean ignoreNamespaces;
    private boolean dropRootElement;
    private Set primitiveArrayKeys;
    private boolean writeNullAsString;
    private boolean readNullAsString;
    private boolean ignoreEmptyArrayValues;
    private boolean escapeForwardSlashAlways;
    private String jsonNamespaceSeparator;
    private TypeConverter typeConverter;
    
    static {
        ConverterFactory cf = null;
        final String userSpecifiedClass = System.getProperty("jettison.mapped.typeconverter.class");
        if (userSpecifiedClass != null && userSpecifiedClass.length() > 0) {
            try {
                final Class<? extends TypeConverter> tc = Class.forName(userSpecifiedClass).asSubclass(TypeConverter.class);
                tc.newInstance();
                cf = new ConverterFactory() {
                    private final /* synthetic */ Class val$tc;
                    
                    public TypeConverter newDefaultConverterInstance() {
                        try {
                            return this.val$tc.newInstance();
                        }
                        catch (final Exception e) {
                            throw new ExceptionInInitializerError(e);
                        }
                    }
                };
            }
            catch (final Exception e) {
                throw new ExceptionInInitializerError(e);
            }
        }
        if (cf == null) {
            cf = new ConverterFactory(null, null);
        }
        converterFactory = cf;
    }
    
    public Configuration() {
        this.attributeKey = "@";
        this.primitiveArrayKeys = Collections.EMPTY_SET;
        this.writeNullAsString = true;
        this.typeConverter = Configuration.converterFactory.newDefaultConverterInstance();
        this.xmlToJsonNamespaces = new HashMap();
    }
    
    public Configuration(final Map xmlToJsonNamespaces) {
        this.attributeKey = "@";
        this.primitiveArrayKeys = Collections.EMPTY_SET;
        this.writeNullAsString = true;
        this.typeConverter = Configuration.converterFactory.newDefaultConverterInstance();
        this.xmlToJsonNamespaces = xmlToJsonNamespaces;
    }
    
    public Configuration(final Map xmlToJsonNamespaces, final List attributesAsElements, final List ignoredElements) {
        this.attributeKey = "@";
        this.primitiveArrayKeys = Collections.EMPTY_SET;
        this.writeNullAsString = true;
        this.typeConverter = Configuration.converterFactory.newDefaultConverterInstance();
        this.xmlToJsonNamespaces = xmlToJsonNamespaces;
        this.attributesAsElements = attributesAsElements;
        this.ignoredElements = ignoredElements;
    }
    
    public boolean isIgnoreNamespaces() {
        return this.ignoreNamespaces;
    }
    
    public void setIgnoreNamespaces(final boolean ignoreNamespaces) {
        this.ignoreNamespaces = ignoreNamespaces;
    }
    
    public List getAttributesAsElements() {
        return this.attributesAsElements;
    }
    
    public void setAttributesAsElements(final List attributesAsElements) {
        this.attributesAsElements = attributesAsElements;
    }
    
    public List getIgnoredElements() {
        return this.ignoredElements;
    }
    
    public void setIgnoredElements(final List ignoredElements) {
        this.ignoredElements = ignoredElements;
    }
    
    public Map getXmlToJsonNamespaces() {
        return this.xmlToJsonNamespaces;
    }
    
    public void setXmlToJsonNamespaces(final Map xmlToJsonNamespaces) {
        this.xmlToJsonNamespaces = xmlToJsonNamespaces;
    }
    
    public TypeConverter getTypeConverter() {
        return this.typeConverter;
    }
    
    public void setTypeConverter(final TypeConverter typeConverter) {
        this.typeConverter = typeConverter;
    }
    
    public boolean isSupressAtAttributes() {
        return this.supressAtAttributes;
    }
    
    public void setSupressAtAttributes(final boolean supressAtAttributes) {
        this.supressAtAttributes = supressAtAttributes;
    }
    
    public String getAttributeKey() {
        return this.attributeKey;
    }
    
    public void setAttributeKey(final String attributeKey) {
        this.attributeKey = attributeKey;
    }
    
    static TypeConverter newDefaultConverterInstance() {
        return Configuration.converterFactory.newDefaultConverterInstance();
    }
    
    public Set getPrimitiveArrayKeys() {
        return this.primitiveArrayKeys;
    }
    
    public void setPrimitiveArrayKeys(final Set primitiveArrayKeys) {
        this.primitiveArrayKeys = primitiveArrayKeys;
    }
    
    public boolean isDropRootElement() {
        return this.dropRootElement;
    }
    
    public void setDropRootElement(final boolean dropRootElement) {
        this.dropRootElement = dropRootElement;
    }
    
    public boolean isWriteNullAsString() {
        return this.writeNullAsString;
    }
    
    public void setWriteNullAsString(final boolean writeNullAsString) {
        this.writeNullAsString = writeNullAsString;
    }
    
    public boolean isReadNullAsString() {
        return this.readNullAsString;
    }
    
    public void setReadNullAsString(final boolean readNullString) {
        this.readNullAsString = readNullString;
    }
    
    public boolean isIgnoreEmptyArrayValues() {
        return this.ignoreEmptyArrayValues;
    }
    
    public void setIgnoreEmptyArrayValues(final boolean ignoreEmptyArrayValues) {
        this.ignoreEmptyArrayValues = ignoreEmptyArrayValues;
    }
    
    @Deprecated
    public void setReadNullAsEmptyString(final boolean read) {
    }
    
    public boolean isEscapeForwardSlashAlways() {
        return this.escapeForwardSlashAlways;
    }
    
    public void setEscapeForwardSlashAlways(final boolean escapeForwardSlash) {
        this.escapeForwardSlashAlways = escapeForwardSlash;
    }
    
    public String getJsonNamespaceSeparator() {
        return this.jsonNamespaceSeparator;
    }
    
    public void setJsonNamespaceSeparator(final String jsonNamespaceSeparator) {
        this.jsonNamespaceSeparator = jsonNamespaceSeparator;
    }
    
    private static class ConverterFactory
    {
        TypeConverter newDefaultConverterInstance() {
            return new DefaultConverter();
        }
    }
}
