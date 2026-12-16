// 
// Decompiled by Procyon v0.6.0
// 

package nu.studer.java.util;

import java.util.Comparator;
import java.util.TreeMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.io.PrintWriter;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.io.BufferedWriter;
import java.util.Properties;
import java.io.Writer;
import java.io.OutputStreamWriter;
import java.io.OutputStream;
import java.util.InvalidPropertiesFormatException;
import java.io.Reader;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Collection;
import java.util.Vector;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.io.Serializable;

public final class OrderedProperties implements Serializable
{
    private static final long serialVersionUID = 1L;
    private transient Map<String, String> properties;
    private transient boolean suppressDate;
    
    public OrderedProperties() {
        this(new LinkedHashMap<String, String>(), false);
    }
    
    private OrderedProperties(final Map<String, String> properties, final boolean suppressDate) {
        this.properties = properties;
        this.suppressDate = suppressDate;
    }
    
    public String getProperty(final String key) {
        return this.properties.get(key);
    }
    
    public String getProperty(final String key, final String defaultValue) {
        final String value = this.properties.get(key);
        return (value == null) ? defaultValue : value;
    }
    
    public String setProperty(final String key, final String value) {
        return this.properties.put(key, value);
    }
    
    public String removeProperty(final String key) {
        return this.properties.remove(key);
    }
    
    public boolean containsProperty(final String key) {
        return this.properties.containsKey(key);
    }
    
    public int size() {
        return this.properties.size();
    }
    
    public boolean isEmpty() {
        return this.properties.isEmpty();
    }
    
    public Enumeration<String> propertyNames() {
        return new Vector<String>(this.properties.keySet()).elements();
    }
    
    public Set<String> stringPropertyNames() {
        return new LinkedHashSet<String>(this.properties.keySet());
    }
    
    public Set<Map.Entry<String, String>> entrySet() {
        return new LinkedHashSet<Map.Entry<String, String>>(this.properties.entrySet());
    }
    
    public void load(final InputStream stream) throws IOException {
        final CustomProperties customProperties = new CustomProperties((Map)this.properties);
        customProperties.load(stream);
    }
    
    public void load(final Reader reader) throws IOException {
        final CustomProperties customProperties = new CustomProperties((Map)this.properties);
        customProperties.load(reader);
    }
    
    public void loadFromXML(final InputStream stream) throws IOException, InvalidPropertiesFormatException {
        final CustomProperties customProperties = new CustomProperties((Map)this.properties);
        customProperties.loadFromXML(stream);
    }
    
    public void store(final OutputStream stream, final String comments) throws IOException {
        final CustomProperties customProperties = new CustomProperties((Map)this.properties);
        if (this.suppressDate) {
            this.store(stream, comments, customProperties);
        }
        else {
            customProperties.store(stream, comments);
        }
    }
    
    private void store(final OutputStream stream, final String comments, final CustomProperties properties) throws IOException {
        if (commentRequiresEscaping(comments) || propertiesRequireEscaping(properties)) {
            storeViaReflection(stream, comments, properties);
        }
        else {
            properties.store(new DateSuppressingPropertiesBufferedWriter((Writer)new OutputStreamWriter(stream, "8859_1")), comments);
        }
    }
    
    private static boolean commentRequiresEscaping(final String comments) {
        return comments != null && comments.chars().anyMatch(c -> c > 255);
    }
    
    private static boolean propertiesRequireEscaping(final CustomProperties properties) {
        final Map<String, String> p = properties.targetProperties;
        return !p.isEmpty() && (p.keySet().stream().anyMatch(k -> keyValueRequiresEscaping(k)) || p.values().stream().anyMatch(v -> keyValueRequiresEscaping(v)));
    }
    
    private static boolean keyValueRequiresEscaping(final String s) {
        return s != null && s.chars().anyMatch(c -> c < 32 || c > 126);
    }
    
    private static void storeViaReflection(final OutputStream stream, final String comments, final CustomProperties customProperties) throws IOException {
        try {
            final Method method = Properties.class.getDeclaredMethod("store0", BufferedWriter.class, String.class, Boolean.TYPE);
            method.setAccessible(true);
            method.invoke(customProperties, new DateSuppressingPropertiesBufferedWriter((Writer)new OutputStreamWriter(stream, "8859_1")), comments, true);
        }
        catch (final NoSuchMethodException | IllegalAccessException | SecurityException | InvocationTargetException e) {
            throw new RuntimeException(e.getCause());
        }
    }
    
    public void store(final Writer writer, final String comments) throws IOException {
        final CustomProperties customProperties = new CustomProperties((Map)this.properties);
        if (this.suppressDate) {
            customProperties.store(new DateSuppressingPropertiesBufferedWriter(writer), comments);
        }
        else {
            customProperties.store(writer, comments);
        }
    }
    
    public void storeToXML(final OutputStream stream, final String comment) throws IOException {
        final CustomProperties customProperties = new CustomProperties((Map)this.properties);
        customProperties.storeToXML(stream, comment);
    }
    
    public void storeToXML(final OutputStream stream, final String comment, final String encoding) throws IOException {
        final CustomProperties customProperties = new CustomProperties((Map)this.properties);
        customProperties.storeToXML(stream, comment, encoding);
    }
    
    public void list(final PrintStream stream) {
        final CustomProperties customProperties = new CustomProperties((Map)this.properties);
        customProperties.list(stream);
    }
    
    public void list(final PrintWriter writer) {
        final CustomProperties customProperties = new CustomProperties((Map)this.properties);
        customProperties.list(writer);
    }
    
    public Properties toJdkProperties() {
        final Properties jdkProperties = new Properties();
        for (final Map.Entry<String, String> entry : this.entrySet()) {
            jdkProperties.put(entry.getKey(), entry.getValue());
        }
        return jdkProperties;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final OrderedProperties that = (OrderedProperties)other;
        return Arrays.equals(this.properties.entrySet().toArray(), that.properties.entrySet().toArray());
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.properties.entrySet().toArray());
    }
    
    private void writeObject(final ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.properties);
        stream.writeBoolean(this.suppressDate);
    }
    
    private void readObject(final ObjectInputStream stream) throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        this.properties = (Map)stream.readObject();
        this.suppressDate = stream.readBoolean();
    }
    
    private void readObjectNoData() throws InvalidObjectException {
        throw new InvalidObjectException("Stream data required");
    }
    
    @Override
    public String toString() {
        return this.properties.toString();
    }
    
    public static OrderedProperties copyOf(final OrderedProperties source) {
        final OrderedPropertiesBuilder builder = new OrderedPropertiesBuilder();
        builder.withSuppressDateInComment(source.suppressDate);
        if (source.properties instanceof TreeMap) {
            builder.withOrdering(((TreeMap)source.properties).comparator());
        }
        final OrderedProperties result = builder.build();
        for (final Map.Entry<String, String> entry : source.entrySet()) {
            result.setProperty(entry.getKey(), entry.getValue());
        }
        return result;
    }
    
    public static final class OrderedPropertiesBuilder
    {
        private Comparator<? super String> comparator;
        private boolean suppressDate;
        
        public OrderedPropertiesBuilder withOrdering(final Comparator<? super String> comparator) {
            this.comparator = comparator;
            return this;
        }
        
        public OrderedPropertiesBuilder withSuppressDateInComment(final boolean suppressDate) {
            this.suppressDate = suppressDate;
            return this;
        }
        
        public OrderedProperties build() {
            final Map<String, String> properties = (Map<String, String>)((this.comparator != null) ? new TreeMap<Object, Object>(this.comparator) : new LinkedHashMap<Object, Object>());
            return new OrderedProperties(properties, this.suppressDate, null);
        }
    }
    
    private static final class CustomProperties extends Properties
    {
        private final Map<String, String> targetProperties;
        
        private CustomProperties(final Map<String, String> targetProperties) {
            this.targetProperties = targetProperties;
        }
        
        @Override
        public Object get(final Object key) {
            return this.targetProperties.get(key);
        }
        
        @Override
        public Object put(final Object key, final Object value) {
            return this.targetProperties.put((String)key, (String)value);
        }
        
        @Override
        public String getProperty(final String key) {
            return this.targetProperties.get(key);
        }
        
        @Override
        public Enumeration<Object> keys() {
            return new Vector<Object>(this.targetProperties.keySet()).elements();
        }
        
        @Override
        public Set<Object> keySet() {
            return new LinkedHashSet<Object>(this.targetProperties.keySet());
        }
        
        @Override
        public Set<Map.Entry<Object, Object>> entrySet() {
            final Set<?> entrySet = this.targetProperties.entrySet();
            return (Set<Map.Entry<Object, Object>>)entrySet;
        }
    }
    
    private static final class DateSuppressingPropertiesBufferedWriter extends BufferedWriter
    {
        private final String LINE_SEPARATOR;
        private StringBuilder currentComment;
        private String previousComment;
        
        private DateSuppressingPropertiesBufferedWriter(final Writer out) {
            super(out);
            this.LINE_SEPARATOR = System.getProperty("line.separator");
        }
        
        @Override
        public void write(final String string) throws IOException {
            if (this.currentComment != null) {
                this.currentComment.append(string);
                if (string.endsWith(this.LINE_SEPARATOR)) {
                    if (this.previousComment != null) {
                        super.write(this.previousComment);
                    }
                    this.previousComment = this.currentComment.toString();
                    this.currentComment = null;
                }
            }
            else if (string.startsWith("#")) {
                this.currentComment = new StringBuilder(string);
            }
            else {
                super.write(string);
            }
        }
    }
}
