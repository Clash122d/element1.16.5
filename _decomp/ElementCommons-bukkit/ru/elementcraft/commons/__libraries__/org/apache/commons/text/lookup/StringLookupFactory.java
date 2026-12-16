// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

import java.util.Properties;
import java.util.HashMap;
import java.util.function.Supplier;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.Collections;
import java.util.Map;
import java.util.Locale;
import java.nio.file.Path;

public final class StringLookupFactory
{
    public static final String DEFAULT_STRING_LOOKUPS_PROPERTY = "ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup.StringLookupFactory.defaultStringLookups";
    public static final StringLookupFactory INSTANCE;
    static final FunctionStringLookup<String> INSTANCE_BASE64_DECODER;
    static final FunctionStringLookup<String> INSTANCE_BASE64_ENCODER;
    static final FunctionStringLookup<String> INSTANCE_ENVIRONMENT_VARIABLES;
    static final FunctionStringLookup<String> INSTANCE_NULL;
    static final FunctionStringLookup<String> INSTANCE_SYSTEM_PROPERTIES;
    public static final String KEY_BASE64_DECODER = "base64Decoder";
    public static final String KEY_BASE64_ENCODER = "base64Encoder";
    public static final String KEY_CONST = "const";
    public static final String KEY_DATE = "date";
    public static final String KEY_DNS = "dns";
    public static final String KEY_ENV = "env";
    public static final String KEY_FILE = "file";
    public static final String KEY_JAVA = "java";
    public static final String KEY_LOCALHOST = "localhost";
    public static final String KEY_LOOPBACK_ADDRESS = "loobackAddress";
    public static final String KEY_PROPERTIES = "properties";
    public static final String KEY_RESOURCE_BUNDLE = "resourceBundle";
    public static final String KEY_SCRIPT = "script";
    public static final String KEY_SYS = "sys";
    public static final String KEY_URL = "url";
    public static final String KEY_URL_DECODER = "urlDecoder";
    public static final String KEY_URL_ENCODER = "urlEncoder";
    public static final String KEY_XML = "xml";
    public static final String KEY_XML_DECODER = "xmlDecoder";
    public static final String KEY_XML_ENCODER = "xmlEncoder";
    private final Path[] fences;
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static void clear() {
        ConstantStringLookup.clear();
    }
    
    static String toKey(final String key) {
        return key.toLowerCase(Locale.ROOT);
    }
    
    static <K, V> Map<K, V> toMap(final Map<K, V> map) {
        return (map == null) ? Collections.emptyMap() : map;
    }
    
    private StringLookupFactory() {
        this(null);
    }
    
    private StringLookupFactory(final Path[] fences) {
        this.fences = fences;
    }
    
    public void addDefaultStringLookups(final Map<String, StringLookup> stringLookupMap) {
        if (stringLookupMap != null) {
            stringLookupMap.putAll(DefaultStringLookupsHolder.INSTANCE.getDefaultStringLookups());
        }
    }
    
    public StringLookup base64DecoderStringLookup() {
        return StringLookupFactory.INSTANCE_BASE64_DECODER;
    }
    
    public StringLookup base64EncoderStringLookup() {
        return StringLookupFactory.INSTANCE_BASE64_ENCODER;
    }
    
    @Deprecated
    public StringLookup base64StringLookup() {
        return StringLookupFactory.INSTANCE_BASE64_DECODER;
    }
    
    public <R, U> BiStringLookup<U> biFunctionStringLookup(final BiFunction<String, U, R> biFunction) {
        return BiFunctionStringLookup.on(biFunction);
    }
    
    public StringLookup constantStringLookup() {
        return ConstantStringLookup.INSTANCE;
    }
    
    public StringLookup dateStringLookup() {
        return DateStringLookup.INSTANCE;
    }
    
    public StringLookup dnsStringLookup() {
        return DnsStringLookup.INSTANCE;
    }
    
    public StringLookup environmentVariableStringLookup() {
        return StringLookupFactory.INSTANCE_ENVIRONMENT_VARIABLES;
    }
    
    public StringLookup fileStringLookup() {
        return (this.fences != null) ? this.fileStringLookup(this.fences) : FileStringLookup.INSTANCE;
    }
    
    public StringLookup fileStringLookup(final Path... fences) {
        return new FileStringLookup(fences);
    }
    
    public <R> StringLookup functionStringLookup(final Function<String, R> function) {
        return FunctionStringLookup.on(function);
    }
    
    public StringLookup interpolatorStringLookup() {
        return InterpolatorStringLookup.INSTANCE;
    }
    
    public StringLookup interpolatorStringLookup(final Map<String, StringLookup> stringLookupMap, final StringLookup defaultStringLookup, final boolean addDefaultLookups) {
        return new InterpolatorStringLookup(stringLookupMap, defaultStringLookup, addDefaultLookups);
    }
    
    public <V> StringLookup interpolatorStringLookup(final Map<String, V> map) {
        return new InterpolatorStringLookup((Map<String, V>)map);
    }
    
    public StringLookup interpolatorStringLookup(final StringLookup defaultStringLookup) {
        return new InterpolatorStringLookup(defaultStringLookup);
    }
    
    public StringLookup javaPlatformStringLookup() {
        return JavaPlatformStringLookup.INSTANCE;
    }
    
    public StringLookup localHostStringLookup() {
        return InetAddressStringLookup.LOCAL_HOST;
    }
    
    public StringLookup loopbackAddressStringLookup() {
        return InetAddressStringLookup.LOOPACK_ADDRESS;
    }
    
    public <V> StringLookup mapStringLookup(final Map<String, V> map) {
        return FunctionStringLookup.on(map);
    }
    
    public StringLookup nullStringLookup() {
        return StringLookupFactory.INSTANCE_NULL;
    }
    
    public StringLookup propertiesStringLookup() {
        return (this.fences != null) ? this.propertiesStringLookup(this.fences) : PropertiesStringLookup.INSTANCE;
    }
    
    public StringLookup propertiesStringLookup(final Path... fences) {
        return new PropertiesStringLookup(fences);
    }
    
    public StringLookup resourceBundleStringLookup() {
        return ResourceBundleStringLookup.INSTANCE;
    }
    
    public StringLookup resourceBundleStringLookup(final String bundleName) {
        return new ResourceBundleStringLookup(bundleName);
    }
    
    public StringLookup scriptStringLookup() {
        return ScriptStringLookup.INSTANCE;
    }
    
    public StringLookup systemPropertyStringLookup() {
        return StringLookupFactory.INSTANCE_SYSTEM_PROPERTIES;
    }
    
    public StringLookup urlDecoderStringLookup() {
        return UrlDecoderStringLookup.INSTANCE;
    }
    
    public StringLookup urlEncoderStringLookup() {
        return UrlEncoderStringLookup.INSTANCE;
    }
    
    public StringLookup urlStringLookup() {
        return UrlStringLookup.INSTANCE;
    }
    
    public StringLookup xmlDecoderStringLookup() {
        return XmlDecoderStringLookup.INSTANCE;
    }
    
    public StringLookup xmlEncoderStringLookup() {
        return XmlEncoderStringLookup.INSTANCE;
    }
    
    public StringLookup xmlStringLookup() {
        return (this.fences != null) ? this.xmlStringLookup(XmlStringLookup.DEFAULT_FEATURES, this.fences) : XmlStringLookup.INSTANCE;
    }
    
    public StringLookup xmlStringLookup(final Map<String, Boolean> xPathFactoryFeatures) {
        return this.xmlStringLookup(xPathFactoryFeatures, this.fences);
    }
    
    public StringLookup xmlStringLookup(final Map<String, Boolean> xPathFactoryFeatures, final Path... fences) {
        return new XmlStringLookup(xPathFactoryFeatures, fences);
    }
    
    static {
        INSTANCE = new StringLookupFactory();
        INSTANCE_BASE64_DECODER = FunctionStringLookup.on(key -> new String(Base64.getDecoder().decode(key), StandardCharsets.ISO_8859_1));
        INSTANCE_BASE64_ENCODER = FunctionStringLookup.on(key -> Base64.getEncoder().encodeToString(key.getBytes(StandardCharsets.ISO_8859_1)));
        INSTANCE_ENVIRONMENT_VARIABLES = FunctionStringLookup.on(System::getenv);
        INSTANCE_NULL = FunctionStringLookup.on(key -> null);
        INSTANCE_SYSTEM_PROPERTIES = FunctionStringLookup.on(System::getProperty);
    }
    
    public static final class Builder implements Supplier<StringLookupFactory>
    {
        private Path[] fences;
        
        @Override
        public StringLookupFactory get() {
            return new StringLookupFactory(this.fences, null);
        }
        
        public Builder setFences(final Path... fences) {
            this.fences = fences;
            return this;
        }
    }
    
    static final class DefaultStringLookupsHolder
    {
        static final DefaultStringLookupsHolder INSTANCE;
        private final Map<String, StringLookup> defaultStringLookups;
        
        private static void addLookup(final DefaultStringLookup lookup, final Map<String, StringLookup> map) {
            map.put(StringLookupFactory.toKey(lookup.getKey()), lookup.getStringLookup());
            if (DefaultStringLookup.BASE64_DECODER.equals(lookup)) {
                map.put(StringLookupFactory.toKey("base64"), lookup.getStringLookup());
            }
        }
        
        private static Map<String, StringLookup> createDefaultStringLookups() {
            final Map<String, StringLookup> lookupMap = new HashMap<String, StringLookup>();
            addLookup(DefaultStringLookup.BASE64_DECODER, lookupMap);
            addLookup(DefaultStringLookup.BASE64_ENCODER, lookupMap);
            addLookup(DefaultStringLookup.CONST, lookupMap);
            addLookup(DefaultStringLookup.DATE, lookupMap);
            addLookup(DefaultStringLookup.ENVIRONMENT, lookupMap);
            addLookup(DefaultStringLookup.FILE, lookupMap);
            addLookup(DefaultStringLookup.JAVA, lookupMap);
            addLookup(DefaultStringLookup.LOCAL_HOST, lookupMap);
            addLookup(DefaultStringLookup.LOCAL_HOST, lookupMap);
            addLookup(DefaultStringLookup.PROPERTIES, lookupMap);
            addLookup(DefaultStringLookup.RESOURCE_BUNDLE, lookupMap);
            addLookup(DefaultStringLookup.SYSTEM_PROPERTIES, lookupMap);
            addLookup(DefaultStringLookup.URL_DECODER, lookupMap);
            addLookup(DefaultStringLookup.URL_ENCODER, lookupMap);
            addLookup(DefaultStringLookup.XML, lookupMap);
            addLookup(DefaultStringLookup.XML_DECODER, lookupMap);
            addLookup(DefaultStringLookup.XML_ENCODER, lookupMap);
            return lookupMap;
        }
        
        private static Map<String, StringLookup> parseStringLookups(final String str) {
            final Map<String, StringLookup> lookupMap = new HashMap<String, StringLookup>();
            try {
                for (final String lookupName : str.split("[\\s,]+")) {
                    if (!lookupName.isEmpty()) {
                        addLookup(DefaultStringLookup.valueOf(lookupName.toUpperCase()), lookupMap);
                    }
                }
            }
            catch (final IllegalArgumentException exc) {
                throw new IllegalArgumentException("Invalid default string lookups definition: " + str, exc);
            }
            return lookupMap;
        }
        
        DefaultStringLookupsHolder(final Properties props) {
            final Map<String, StringLookup> lookups = props.containsKey("ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup.StringLookupFactory.defaultStringLookups") ? parseStringLookups(props.getProperty("ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup.StringLookupFactory.defaultStringLookups")) : createDefaultStringLookups();
            this.defaultStringLookups = Collections.unmodifiableMap((Map<? extends String, ? extends StringLookup>)lookups);
        }
        
        Map<String, StringLookup> getDefaultStringLookups() {
            return this.defaultStringLookups;
        }
        
        static {
            INSTANCE = new DefaultStringLookupsHolder(System.getProperties());
        }
    }
}
