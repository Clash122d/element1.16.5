// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2;

import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.io.IOException;
import java.util.StringTokenizer;
import ru.elementcraft.commons.__libraries__.com.sun.istack.FinalArrayList;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.TypeReference;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.JAXBContextImpl;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.Messages;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.util.TypeCast;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.JAXBRIContext;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation.RuntimeAnnotationReader;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.Utils;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContext;
import java.util.Map;

public class ContextFactory
{
    public static final String USE_JAXB_PROPERTIES = "_useJAXBProperties";
    
    private ContextFactory() {
    }
    
    public static JAXBContext createContext(final Class[] classes, Map<String, Object> properties) throws JAXBException {
        MUtils.open(classes);
        if (properties == null) {
            properties = Collections.emptyMap();
        }
        else {
            properties = new HashMap<String, Object>(properties);
        }
        final String defaultNsUri = getPropertyValue(properties, "org.glassfish.jaxb.defaultNamespaceRemap", String.class);
        Boolean c14nSupport = getPropertyValue(properties, "org.glassfish.jaxb.c14n", Boolean.class);
        if (c14nSupport == null) {
            c14nSupport = false;
        }
        Boolean disablesecurityProcessing = getPropertyValue(properties, "org.glassfish.jaxb.disableXmlSecurity", Boolean.class);
        if (disablesecurityProcessing == null) {
            disablesecurityProcessing = false;
        }
        Boolean allNillable = getPropertyValue(properties, "org.glassfish.jaxb.treatEverythingNillable", Boolean.class);
        if (allNillable == null) {
            allNillable = false;
        }
        Boolean retainPropertyInfo = getPropertyValue(properties, "retainReferenceToInfo", Boolean.class);
        if (retainPropertyInfo == null) {
            retainPropertyInfo = false;
        }
        Boolean supressAccessorWarnings = getPropertyValue(properties, "supressAccessorWarnings", Boolean.class);
        if (supressAccessorWarnings == null) {
            supressAccessorWarnings = false;
        }
        Boolean improvedXsiTypeHandling = getPropertyValue(properties, "org.glassfish.jaxb.improvedXsiTypeHandling", Boolean.class);
        if (improvedXsiTypeHandling == null) {
            final String improvedXsiSystemProperty = Utils.getSystemProperty("org.glassfish.jaxb.improvedXsiTypeHandling");
            if (improvedXsiSystemProperty == null) {
                improvedXsiTypeHandling = true;
            }
            else {
                improvedXsiTypeHandling = Boolean.valueOf(improvedXsiSystemProperty);
            }
        }
        Boolean xmlAccessorFactorySupport = getPropertyValue(properties, "org.glassfish.jaxb.XmlAccessorFactory", Boolean.class);
        if (xmlAccessorFactorySupport == null) {
            xmlAccessorFactorySupport = false;
            Utils.getClassLogger().log(Level.FINE, "Property org.glassfish.jaxb.XmlAccessorFactoryis not active.  Using JAXB's implementation");
        }
        final Boolean backupWithParentNamespace = getPropertyValue(properties, "org.glassfish.jaxb.backupWithParentNamespace", Boolean.class);
        final RuntimeAnnotationReader ar = getPropertyValue(properties, JAXBRIContext.ANNOTATION_READER, RuntimeAnnotationReader.class);
        Collection<TypeReference> tr = getPropertyValue(properties, "org.glassfish.jaxb.typeReferences", Collection.class);
        if (tr == null) {
            tr = (Collection<TypeReference>)Collections.emptyList();
        }
        Map<Class, Class> subclassReplacements;
        try {
            subclassReplacements = (Map<Class, Class>)TypeCast.checkedCast(getPropertyValue(properties, "org.glassfish.jaxb.subclassReplacements", Map.class), Class.class, Class.class);
        }
        catch (final ClassCastException e) {
            throw new JAXBException(Messages.INVALID_TYPE_IN_MAP.format(new Object[0]), e);
        }
        Integer maxErrorsCount = getPropertyValue(properties, "org.glassfish.jaxb.maxErrorsCount", Integer.class);
        if (maxErrorsCount == null) {
            maxErrorsCount = 10;
        }
        else if (maxErrorsCount < 0) {
            maxErrorsCount = Integer.MAX_VALUE;
        }
        if (!properties.isEmpty()) {
            throw new JAXBException(Messages.UNSUPPORTED_PROPERTY.format(properties.keySet().iterator().next()));
        }
        final JAXBContextImpl.JAXBContextBuilder builder = new JAXBContextImpl.JAXBContextBuilder();
        builder.setClasses(classes);
        builder.setTypeRefs(tr);
        builder.setSubclassReplacements(subclassReplacements);
        builder.setDefaultNsUri(defaultNsUri);
        builder.setC14NSupport(c14nSupport);
        builder.setAnnotationReader(ar);
        builder.setXmlAccessorFactorySupport(xmlAccessorFactorySupport);
        builder.setAllNillable(allNillable);
        builder.setRetainPropertyInfo(retainPropertyInfo);
        builder.setSupressAccessorWarnings(supressAccessorWarnings);
        builder.setImprovedXsiTypeHandling(improvedXsiTypeHandling);
        builder.setDisableSecurityProcessing(disablesecurityProcessing);
        builder.setBackupWithParentNamespace(backupWithParentNamespace);
        builder.setMaxErrorsCount(maxErrorsCount);
        return builder.build();
    }
    
    private static <T> T getPropertyValue(final Map<String, Object> properties, final String keyName, final Class<T> type) throws JAXBException {
        final Object o = properties.get(keyName);
        if (o == null) {
            return null;
        }
        properties.remove(keyName);
        if (!type.isInstance(o)) {
            throw new JAXBException(Messages.INVALID_PROPERTY_VALUE.format(keyName, o));
        }
        return type.cast(o);
    }
    
    @Deprecated
    public static JAXBRIContext createContext(final Class[] classes, final Collection<TypeReference> typeRefs, final Map<Class, Class> subclassReplacements, final String defaultNsUri, final boolean c14nSupport, final RuntimeAnnotationReader ar, final boolean xmlAccessorFactorySupport, final boolean allNillable, final boolean retainPropertyInfo) throws JAXBException {
        return createContext(classes, typeRefs, subclassReplacements, defaultNsUri, c14nSupport, ar, xmlAccessorFactorySupport, allNillable, retainPropertyInfo, false);
    }
    
    @Deprecated
    public static JAXBRIContext createContext(final Class[] classes, final Collection<TypeReference> typeRefs, final Map<Class, Class> subclassReplacements, final String defaultNsUri, final boolean c14nSupport, final RuntimeAnnotationReader ar, final boolean xmlAccessorFactorySupport, final boolean allNillable, final boolean retainPropertyInfo, final boolean improvedXsiTypeHandling) throws JAXBException {
        MUtils.open(classes);
        final JAXBContextImpl.JAXBContextBuilder builder = new JAXBContextImpl.JAXBContextBuilder();
        builder.setClasses(classes);
        builder.setTypeRefs(typeRefs);
        builder.setSubclassReplacements(subclassReplacements);
        builder.setDefaultNsUri(defaultNsUri);
        builder.setC14NSupport(c14nSupport);
        builder.setAnnotationReader(ar);
        builder.setXmlAccessorFactorySupport(xmlAccessorFactorySupport);
        builder.setAllNillable(allNillable);
        builder.setRetainPropertyInfo(retainPropertyInfo);
        builder.setImprovedXsiTypeHandling(improvedXsiTypeHandling);
        return builder.build();
    }
    
    public static JAXBContext createContext(final String contextPath, final ClassLoader classLoader, final Map<String, Object> properties) throws JAXBException {
        final FinalArrayList<Class> classes = new FinalArrayList<Class>();
        final StringTokenizer tokens = new StringTokenizer(contextPath, ":");
        while (tokens.hasMoreTokens()) {
            boolean foundObjectFactory;
            boolean foundJaxbIndex = foundObjectFactory = false;
            final String pkg = tokens.nextToken();
            try {
                final Class<?> o = classLoader.loadClass(pkg + ".ObjectFactory");
                classes.add(o);
                foundObjectFactory = true;
            }
            catch (final ClassNotFoundException ex) {}
            List<Class> indexedClasses;
            try {
                indexedClasses = loadIndexedClasses(pkg, classLoader);
            }
            catch (final IOException e) {
                throw new JAXBException(e);
            }
            if (indexedClasses != null) {
                classes.addAll((Collection<?>)indexedClasses);
                foundJaxbIndex = true;
            }
            if (!foundObjectFactory && !foundJaxbIndex) {
                throw new JAXBException(Messages.BROKEN_CONTEXTPATH.format(pkg));
            }
        }
        return createContext(classes.toArray(new Class[0]), properties);
    }
    
    private static List<Class> loadIndexedClasses(final String pkg, final ClassLoader classLoader) throws IOException, JAXBException {
        final String resource = pkg.replace('.', '/') + "/jaxb.index";
        final InputStream resourceAsStream = classLoader.getResourceAsStream(resource);
        if (resourceAsStream == null) {
            return null;
        }
        final BufferedReader in = new BufferedReader(new InputStreamReader(resourceAsStream, StandardCharsets.UTF_8));
        try {
            final FinalArrayList<Class> classes = new FinalArrayList<Class>();
            for (String className = in.readLine(); className != null; className = in.readLine()) {
                className = className.trim();
                if (!className.startsWith("#") && className.length() != 0) {
                    if (className.endsWith(".class")) {
                        throw new JAXBException(Messages.ILLEGAL_ENTRY.format(className));
                    }
                    try {
                        classes.add(classLoader.loadClass(pkg + "." + className));
                    }
                    catch (final ClassNotFoundException e) {
                        throw new JAXBException(Messages.ERROR_LOADING_CLASS.format(className, resource), e);
                    }
                }
            }
            final FinalArrayList<Class> list = classes;
            in.close();
            return list;
        }
        catch (final Throwable t) {
            try {
                in.close();
            }
            catch (final Throwable exception) {
                t.addSuppressed(exception);
            }
            throw t;
        }
    }
}
