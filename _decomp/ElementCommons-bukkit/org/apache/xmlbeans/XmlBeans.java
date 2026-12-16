// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans;

import java.lang.reflect.Field;
import org.apache.xmlbeans.impl.schema.PathResourceLoader;
import java.io.File;
import org.apache.xmlbeans.impl.schema.SchemaTypeSystemCompiler;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.impl.store.Locale;
import org.w3c.dom.Node;
import org.apache.xmlbeans.impl.schema.BuiltinSchemaTypeSystem;
import org.apache.xmlbeans.impl.schema.SchemaTypeLoaderImpl;
import javax.xml.namespace.QName;
import java.lang.ref.SoftReference;

public final class XmlBeans
{
    private static final String HOLDER_CLASS_NAME = "TypeSystemHolder";
    private static final String TYPE_SYSTEM_FIELD = "typeSystem";
    private static String XMLBEANS_TITLE;
    private static String XMLBEANS_VERSION;
    private static String XMLBEANS_VENDOR;
    private static final ThreadLocal _threadLocalLoaderQNameCache;
    public static final SchemaType NO_TYPE;
    
    public static final String getTitle() {
        return XmlBeans.XMLBEANS_TITLE;
    }
    
    public static final String getVendor() {
        return XmlBeans.XMLBEANS_VENDOR;
    }
    
    public static final String getVersion() {
        return XmlBeans.XMLBEANS_VERSION;
    }
    
    public static void clearThreadLocals() {
        XmlBeans._threadLocalLoaderQNameCache.remove();
    }
    
    public static QNameCache getQNameCache() {
        final SoftReference softRef = XmlBeans._threadLocalLoaderQNameCache.get();
        QNameCache qnameCache = softRef.get();
        if (qnameCache == null) {
            qnameCache = new QNameCache(32);
            XmlBeans._threadLocalLoaderQNameCache.set(new SoftReference(qnameCache));
        }
        return qnameCache;
    }
    
    public static QName getQName(final String localPart) {
        return getQNameCache().getName("", localPart);
    }
    
    public static QName getQName(final String namespaceUri, final String localPart) {
        return getQNameCache().getName(namespaceUri, localPart);
    }
    
    private static RuntimeException causedException(final RuntimeException e, final Throwable cause) {
        e.initCause(cause);
        return e;
    }
    
    public static String compilePath(final String pathExpr) throws XmlException {
        return compilePath(pathExpr, null);
    }
    
    public static String compilePath(final String pathExpr, final XmlOptions options) throws XmlException {
        return getContextTypeLoader().compilePath(pathExpr, options);
    }
    
    public static String compileQuery(final String queryExpr) throws XmlException {
        return compileQuery(queryExpr, null);
    }
    
    public static String compileQuery(final String queryExpr, final XmlOptions options) throws XmlException {
        return getContextTypeLoader().compileQuery(queryExpr, options);
    }
    
    public static SchemaTypeLoader getContextTypeLoader() {
        return SchemaTypeLoaderImpl.getContextTypeLoader();
    }
    
    public static SchemaTypeSystem getBuiltinTypeSystem() {
        return BuiltinSchemaTypeSystem.get();
    }
    
    public static XmlCursor nodeToCursor(final Node n) {
        return Locale.nodeToCursor(n);
    }
    
    public static XmlObject nodeToXmlObject(final Node n) {
        return Locale.nodeToXmlObject(n);
    }
    
    public static XMLStreamReader nodeToXmlStreamReader(final Node n) {
        return Locale.nodeToXmlStream(n);
    }
    
    public static Node streamToNode(final XMLStreamReader xs) {
        return Locale.streamToNode(xs);
    }
    
    public static SchemaTypeLoader loadXsd(final XmlObject[] schemas) throws XmlException {
        return loadXsd(schemas, null);
    }
    
    public static SchemaTypeLoader loadXsd(final XmlObject[] schemas, final XmlOptions options) throws XmlException {
        final SchemaTypeSystem sts = SchemaTypeSystemCompiler.compile(null, null, schemas, null, getContextTypeLoader(), null, options);
        return (sts == null) ? null : typeLoaderUnion(sts, getContextTypeLoader());
    }
    
    public static SchemaTypeSystem compileXsd(final XmlObject[] schemas, final SchemaTypeLoader typepath, final XmlOptions options) throws XmlException {
        return compileXmlBeans(null, null, schemas, null, typepath, null, options);
    }
    
    public static SchemaTypeSystem compileXsd(final SchemaTypeSystem system, final XmlObject[] schemas, final SchemaTypeLoader typepath, final XmlOptions options) throws XmlException {
        return compileXmlBeans(null, system, schemas, null, typepath, null, options);
    }
    
    public static SchemaTypeSystem compileXmlBeans(final String name, final SchemaTypeSystem system, final XmlObject[] schemas, final BindingConfig config, final SchemaTypeLoader typepath, final Filer filer, final XmlOptions options) throws XmlException {
        return SchemaTypeSystemCompiler.compile(name, system, schemas, config, (typepath != null) ? typepath : getContextTypeLoader(), filer, options);
    }
    
    public static SchemaTypeLoader typeLoaderUnion(final SchemaTypeLoader... typeLoaders) {
        return (typeLoaders.length == 1) ? typeLoaders[0] : SchemaTypeLoaderImpl.build(typeLoaders, null, null);
    }
    
    public static SchemaTypeLoader typeLoaderForClassLoader(final ClassLoader loader) {
        return SchemaTypeLoaderImpl.build(null, null, loader);
    }
    
    public static SchemaTypeLoader typeLoaderForResource(final ResourceLoader resourceLoader) {
        return SchemaTypeLoaderImpl.build(null, resourceLoader, null);
    }
    
    public static SchemaTypeSystem typeSystemForClassLoader(final ClassLoader loader, final String stsName) {
        try {
            final ClassLoader cl = (loader == null) ? Thread.currentThread().getContextClassLoader() : loader;
            final Class clazz = cl.loadClass(stsName + "." + "TypeSystemHolder");
            final SchemaTypeSystem sts = (SchemaTypeSystem)clazz.getDeclaredField("typeSystem").get(null);
            if (sts == null) {
                throw new RuntimeException("SchemaTypeSystem is null for field typeSystem on class with name " + stsName + "." + "TypeSystemHolder" + ". Please verify the version of xmlbeans.jar is correct.");
            }
            return sts;
        }
        catch (final ClassNotFoundException e) {
            throw causedException(new RuntimeException("Cannot load SchemaTypeSystem. Unable to load class with name " + stsName + "." + "TypeSystemHolder" + ". Make sure the generated binary files are on the classpath."), e);
        }
        catch (final NoSuchFieldException e2) {
            throw causedException(new RuntimeException("Cannot find field typeSystem on class " + stsName + "." + "TypeSystemHolder" + ". Please verify the version of xmlbeans.jar is correct."), e2);
        }
        catch (final IllegalAccessException e3) {
            throw causedException(new RuntimeException("Field typeSystem on class " + stsName + "." + "TypeSystemHolder" + "is not accessible. Please verify the version of xmlbeans.jar is correct."), e3);
        }
    }
    
    public static ResourceLoader resourceLoaderForPath(final File[] path) {
        return new PathResourceLoader(path);
    }
    
    public static SchemaType typeForClass(final Class c) {
        if (c == null || !XmlObject.class.isAssignableFrom(c)) {
            return null;
        }
        try {
            final Field typeField = c.getField("type");
            if (typeField == null) {
                return null;
            }
            return (SchemaType)typeField.get(null);
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    private static SchemaType getNoType() {
        return BuiltinSchemaTypeSystem.getNoType();
    }
    
    private XmlBeans() {
    }
    
    static {
        XmlBeans.XMLBEANS_TITLE = "org.apache.xmlbeans";
        XmlBeans.XMLBEANS_VERSION = "4.0.0";
        XmlBeans.XMLBEANS_VENDOR = "Apache Software Foundation";
        final Package pkg = XmlBeans.class.getPackage();
        if (pkg != null && pkg.getImplementationVersion() != null) {
            XmlBeans.XMLBEANS_TITLE = pkg.getImplementationTitle();
            XmlBeans.XMLBEANS_VERSION = pkg.getImplementationVersion();
            XmlBeans.XMLBEANS_VENDOR = pkg.getImplementationVendor();
        }
        _threadLocalLoaderQNameCache = new ThreadLocal() {
            @Override
            protected Object initialValue() {
                return new SoftReference(new QNameCache(32));
            }
        };
        NO_TYPE = getNoType();
    }
}
