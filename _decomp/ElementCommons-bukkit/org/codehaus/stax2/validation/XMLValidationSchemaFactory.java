// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.validation;

import javax.xml.stream.XMLStreamException;
import java.util.Enumeration;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.io.IOException;
import java.io.InputStream;
import java.io.FileInputStream;
import java.util.Properties;
import java.io.File;
import javax.xml.stream.FactoryConfigurationError;
import java.util.HashMap;

public abstract class XMLValidationSchemaFactory
{
    public static final String INTERNAL_ID_SCHEMA_DTD = "dtd";
    public static final String INTERNAL_ID_SCHEMA_RELAXNG = "relaxng";
    public static final String INTERNAL_ID_SCHEMA_W3C = "w3c";
    public static final String INTERNAL_ID_SCHEMA_TREX = "trex";
    static final HashMap<String, String> sSchemaIds;
    static final String JAXP_PROP_FILENAME = "jaxp.properties";
    public static final String SYSTEM_PROPERTY_FOR_IMPL = "org.codehaus.stax2.validation.XMLValidationSchemaFactory.";
    public static final String SERVICE_DEFINITION_PATH = "META-INF/services/org.codehaus.stax2.validation.XMLValidationSchemaFactory.";
    public static final String P_IS_NAMESPACE_AWARE = "org.codehaus2.stax2.validation.isNamespaceAware";
    public static final String P_ENABLE_CACHING = "org.codehaus2.stax2.validation.enableCaching";
    protected final String mSchemaType;
    
    protected XMLValidationSchemaFactory(final String st) {
        this.mSchemaType = st;
    }
    
    public static XMLValidationSchemaFactory newInstance(final String schemaType) throws FactoryConfigurationError {
        return newInstance(schemaType, Thread.currentThread().getContextClassLoader());
    }
    
    public static XMLValidationSchemaFactory newInstance(final String schemaType, final ClassLoader classLoader) throws FactoryConfigurationError {
        final String internalId = XMLValidationSchemaFactory.sSchemaIds.get(schemaType);
        if (internalId == null) {
            throw new FactoryConfigurationError("Unrecognized schema type (id '" + schemaType + "')");
        }
        final String propertyId = "org.codehaus.stax2.validation.XMLValidationSchemaFactory." + internalId;
        SecurityException secEx = null;
        try {
            final String clsName = System.getProperty(propertyId);
            if (clsName != null && clsName.length() > 0) {
                return createNewInstance(classLoader, clsName);
            }
        }
        catch (final SecurityException se) {
            secEx = se;
        }
        try {
            final String home = System.getProperty("java.home");
            File f = new File(home);
            f = new File(f, "lib");
            f = new File(f, "jaxp.properties");
            if (f.exists()) {
                try {
                    final Properties props = new Properties();
                    props.load(new FileInputStream(f));
                    final String clsName2 = props.getProperty(propertyId);
                    if (clsName2 != null && clsName2.length() > 0) {
                        return createNewInstance(classLoader, clsName2);
                    }
                }
                catch (final IOException ex) {}
            }
        }
        catch (final SecurityException se) {
            secEx = se;
        }
        final String path = "META-INF/services/org.codehaus.stax2.validation.XMLValidationSchemaFactory." + internalId;
        try {
            Enumeration<?> en;
            if (classLoader == null) {
                en = ClassLoader.getSystemResources(path);
            }
            else {
                en = classLoader.getResources(path);
            }
            if (en != null) {
                while (en.hasMoreElements()) {
                    final URL url = (URL)en.nextElement();
                    final InputStream is = url.openStream();
                    final BufferedReader rd = new BufferedReader(new InputStreamReader(is, "ISO-8859-1"));
                    String clsName3 = null;
                    try {
                        String line;
                        while ((line = rd.readLine()) != null) {
                            line = line.trim();
                            if (line.length() > 0 && line.charAt(0) != '#') {
                                clsName3 = line;
                                break;
                            }
                        }
                    }
                    finally {
                        rd.close();
                    }
                    if (clsName3 != null && clsName3.length() > 0) {
                        return createNewInstance(classLoader, clsName3);
                    }
                }
            }
        }
        catch (final SecurityException se2) {
            secEx = se2;
        }
        catch (final IOException ex2) {}
        final String msg = "No XMLValidationSchemaFactory implementation class specified or accessible (via system property '" + propertyId + "', or service definition under '" + path + "')";
        if (secEx != null) {
            throw new FactoryConfigurationError(msg + " (possibly caused by: " + secEx + ")", secEx);
        }
        throw new FactoryConfigurationError(msg);
    }
    
    public XMLValidationSchema createSchema(final InputStream in) throws XMLStreamException {
        return this.createSchema(in, null);
    }
    
    public XMLValidationSchema createSchema(final InputStream in, final String encoding) throws XMLStreamException {
        return this.createSchema(in, encoding, null, null);
    }
    
    public abstract XMLValidationSchema createSchema(final InputStream p0, final String p1, final String p2, final String p3) throws XMLStreamException;
    
    public XMLValidationSchema createSchema(final Reader r) throws XMLStreamException {
        return this.createSchema(r, null, null);
    }
    
    public abstract XMLValidationSchema createSchema(final Reader p0, final String p1, final String p2) throws XMLStreamException;
    
    public abstract XMLValidationSchema createSchema(final URL p0) throws XMLStreamException;
    
    public abstract XMLValidationSchema createSchema(final File p0) throws XMLStreamException;
    
    public abstract boolean isPropertySupported(final String p0);
    
    public abstract boolean setProperty(final String p0, final Object p1);
    
    public abstract Object getProperty(final String p0);
    
    public final String getSchemaType() {
        return this.mSchemaType;
    }
    
    private static XMLValidationSchemaFactory createNewInstance(final ClassLoader cloader, final String clsName) throws FactoryConfigurationError {
        try {
            Class<?> factoryClass;
            if (cloader == null) {
                factoryClass = Class.forName(clsName);
            }
            else {
                factoryClass = cloader.loadClass(clsName);
            }
            return (XMLValidationSchemaFactory)factoryClass.newInstance();
        }
        catch (final ClassNotFoundException x) {
            throw new FactoryConfigurationError("XMLValidationSchemaFactory implementation '" + clsName + "' not found (missing jar in classpath?)", x);
        }
        catch (final Exception x2) {
            throw new FactoryConfigurationError("XMLValidationSchemaFactory implementation '" + clsName + "' could not be instantiated: " + x2, x2);
        }
    }
    
    static {
        (sSchemaIds = new HashMap<String, String>()).put("http://www.w3.org/XML/1998/namespace", "dtd");
        XMLValidationSchemaFactory.sSchemaIds.put("http://relaxng.org/ns/structure/0.9", "relaxng");
        XMLValidationSchemaFactory.sSchemaIds.put("http://www.w3.org/2001/XMLSchema", "w3c");
        XMLValidationSchemaFactory.sSchemaIds.put("http://www.thaiopensource.com/trex", "trex");
    }
}
