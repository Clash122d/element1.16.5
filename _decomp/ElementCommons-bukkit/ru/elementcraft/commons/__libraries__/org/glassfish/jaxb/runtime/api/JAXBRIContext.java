// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api;

import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.api.impl.NameConverter;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeTypeInfoSet;
import javax.xml.transform.Result;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.SchemaOutputResolver;
import java.util.List;
import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.ContextFactory;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation.RuntimeAnnotationReader;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.sun.istack.Nullable;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.sun.istack.NotNull;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContext;

public abstract class JAXBRIContext extends JAXBContext
{
    public static final String DEFAULT_NAMESPACE_REMAP = "org.glassfish.jaxb.defaultNamespaceRemap";
    public static final String TYPE_REFERENCES = "org.glassfish.jaxb.typeReferences";
    public static final String CANONICALIZATION_SUPPORT = "org.glassfish.jaxb.c14n";
    public static final String TREAT_EVERYTHING_NILLABLE = "org.glassfish.jaxb.treatEverythingNillable";
    public static final String ANNOTATION_READER;
    public static final String ENABLE_XOP = "org.glassfish.jaxb.XOP";
    public static final String SUBCLASS_REPLACEMENTS = "org.glassfish.jaxb.subclassReplacements";
    public static final String XMLACCESSORFACTORY_SUPPORT = "org.glassfish.jaxb.XmlAccessorFactory";
    public static final String RETAIN_REFERENCE_TO_INFO = "retainReferenceToInfo";
    public static final String SUPRESS_ACCESSOR_WARNINGS = "supressAccessorWarnings";
    public static final String IMPROVED_XSI_TYPE_HANDLING = "org.glassfish.jaxb.improvedXsiTypeHandling";
    public static final String DISABLE_XML_SECURITY = "org.glassfish.jaxb.disableXmlSecurity";
    public static final String BACKUP_WITH_PARENT_NAMESPACE = "org.glassfish.jaxb.backupWithParentNamespace";
    public static final String MAX_ERRORS = "org.glassfish.jaxb.maxErrorsCount";
    
    protected JAXBRIContext() {
    }
    
    public static JAXBRIContext newInstance(@NotNull final Class[] classes, @Nullable final Collection<TypeReference> typeRefs, @Nullable final Map<Class, Class> subclassReplacements, @Nullable final String defaultNamespaceRemap, final boolean c14nSupport, @Nullable final RuntimeAnnotationReader ar) throws JAXBException {
        return newInstance(classes, typeRefs, subclassReplacements, defaultNamespaceRemap, c14nSupport, ar, false, false, false, false);
    }
    
    public static JAXBRIContext newInstance(@NotNull final Class[] classes, @Nullable final Collection<TypeReference> typeRefs, @Nullable final Map<Class, Class> subclassReplacements, @Nullable final String defaultNamespaceRemap, final boolean c14nSupport, @Nullable final RuntimeAnnotationReader ar, final boolean xmlAccessorFactorySupport, final boolean allNillable, final boolean retainPropertyInfo, final boolean supressAccessorWarnings) throws JAXBException {
        final Map<String, Object> properties = new HashMap<String, Object>();
        if (typeRefs != null) {
            properties.put("org.glassfish.jaxb.typeReferences", typeRefs);
        }
        if (subclassReplacements != null) {
            properties.put("org.glassfish.jaxb.subclassReplacements", subclassReplacements);
        }
        if (defaultNamespaceRemap != null) {
            properties.put("org.glassfish.jaxb.defaultNamespaceRemap", defaultNamespaceRemap);
        }
        if (ar != null) {
            properties.put(JAXBRIContext.ANNOTATION_READER, ar);
        }
        properties.put("org.glassfish.jaxb.c14n", c14nSupport);
        properties.put("org.glassfish.jaxb.XmlAccessorFactory", xmlAccessorFactorySupport);
        properties.put("org.glassfish.jaxb.treatEverythingNillable", allNillable);
        properties.put("retainReferenceToInfo", retainPropertyInfo);
        properties.put("supressAccessorWarnings", supressAccessorWarnings);
        return (JAXBRIContext)ContextFactory.createContext(classes, properties);
    }
    
    public abstract boolean hasSwaRef();
    
    @Nullable
    public abstract QName getElementName(@NotNull final Object p0) throws JAXBException;
    
    @Nullable
    public abstract QName getElementName(@NotNull final Class p0) throws JAXBException;
    
    public abstract Bridge createBridge(@NotNull final TypeReference p0);
    
    public abstract <B, V> RawAccessor<B, V> getElementPropertyAccessor(final Class<B> p0, final String p1, final String p2) throws JAXBException;
    
    @NotNull
    public abstract List<String> getKnownNamespaceURIs();
    
    @Override
    public abstract void generateSchema(@NotNull final SchemaOutputResolver p0) throws IOException;
    
    public abstract QName getTypeName(@NotNull final TypeReference p0);
    
    @NotNull
    public abstract String getBuildId();
    
    public abstract void generateEpisode(final Result p0);
    
    public abstract RuntimeTypeInfoSet getRuntimeTypeInfoSet();
    
    @NotNull
    public static String mangleNameToVariableName(@NotNull final String localName) {
        return NameConverter.standard.toVariableName(localName);
    }
    
    @NotNull
    public static String mangleNameToClassName(@NotNull final String localName) {
        return NameConverter.standard.toClassName(localName);
    }
    
    @NotNull
    public static String mangleNameToPropertyName(@NotNull final String localName) {
        return NameConverter.standard.toPropertyName(localName);
    }
    
    @Nullable
    public static Type getBaseType(@NotNull final Type type, @NotNull final Class baseType) {
        return Utils.REFLECTION_NAVIGATOR.getBaseClass(type, baseType);
    }
    
    static {
        ANNOTATION_READER = RuntimeAnnotationReader.class.getName();
    }
}
