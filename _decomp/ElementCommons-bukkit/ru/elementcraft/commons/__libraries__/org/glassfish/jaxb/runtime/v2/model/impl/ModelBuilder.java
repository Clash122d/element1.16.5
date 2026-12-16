// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.WhiteSpaceProcessor;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.util.Which;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSchema;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ArrayInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ElementInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.RegistryInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ClassInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.EnumLeafInfo;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlRegistry;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.Ref;
import java.lang.reflect.Type;
import java.util.logging.Level;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimePropertyInfo;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlSeeAlso;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.PropertyKind;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.PropertyInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation.ClassLocatable;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlTransient;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.NonElement;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.TypeInfoSet;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.IllegalAnnotationException;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ErrorHandler;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.TypeInfo;
import javax.xml.namespace.QName;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.nav.Navigator;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.AnnotationReader;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.impl.ModelBuilderI;

public class ModelBuilder<T, C, F, M> implements ModelBuilderI<T, C, F, M>
{
    private static final Logger logger;
    final TypeInfoSetImpl<T, C, F, M> typeInfoSet;
    public final AnnotationReader<T, C, F, M> reader;
    public final Navigator<T, C, F, M> nav;
    private final Map<QName, TypeInfo> typeNames;
    public final String defaultNsUri;
    final Map<String, RegistryInfoImpl<T, C, F, M>> registries;
    private final Map<C, C> subclassReplacements;
    private ErrorHandler errorHandler;
    private boolean hadError;
    public boolean hasSwaRef;
    private final ErrorHandler proxyErrorHandler;
    private boolean linked;
    
    public ModelBuilder(final AnnotationReader<T, C, F, M> reader, final Navigator<T, C, F, M> navigator, final Map<C, C> subclassReplacements, String defaultNamespaceRemap) {
        this.typeNames = new HashMap<QName, TypeInfo>();
        this.registries = new HashMap<String, RegistryInfoImpl<T, C, F, M>>();
        this.proxyErrorHandler = new ErrorHandler() {
            @Override
            public void error(final IllegalAnnotationException e) {
                ModelBuilder.this.reportError(e);
            }
        };
        this.reader = reader;
        this.nav = navigator;
        this.subclassReplacements = subclassReplacements;
        if (defaultNamespaceRemap == null) {
            defaultNamespaceRemap = "";
        }
        this.defaultNsUri = defaultNamespaceRemap;
        reader.setErrorHandler(this.proxyErrorHandler);
        this.typeInfoSet = (TypeInfoSetImpl)this.createTypeInfoSet();
    }
    
    protected TypeInfoSet<T, C, F, M> createTypeInfoSet() {
        return new TypeInfoSetImpl<T, C, F, M>(this.nav, this.reader, BuiltinLeafInfoImpl.createLeaves(this.nav));
    }
    
    public NonElement<T, C> getClassInfo(final C clazz, final Locatable upstream) {
        return this.getClassInfo(clazz, false, upstream);
    }
    
    public NonElement<T, C> getClassInfo(final C clazz, final boolean searchForSuperClass, final Locatable upstream) {
        assert clazz != null;
        NonElement<T, C> r = this.typeInfoSet.getClassInfo(clazz);
        if (r != null) {
            return r;
        }
        if (this.nav.isEnum(clazz)) {
            final EnumLeafInfoImpl<T, C, F, M> li = (EnumLeafInfoImpl)this.createEnumLeafInfo(clazz, upstream);
            this.typeInfoSet.add(li);
            r = li;
            this.addTypeName(r);
        }
        else {
            final boolean isReplaced = this.subclassReplacements.containsKey(clazz);
            if (isReplaced && !searchForSuperClass) {
                r = this.getClassInfo(this.subclassReplacements.get(clazz), upstream);
            }
            else if (this.reader.hasClassAnnotation(clazz, XmlTransient.class) || isReplaced) {
                r = this.getClassInfo(this.nav.getSuperClass(clazz), searchForSuperClass, new ClassLocatable<Object>(upstream, clazz, this.nav));
            }
            else {
                final ClassInfoImpl<T, C, F, M> ci = (ClassInfoImpl)this.createClassInfo(clazz, upstream);
                this.typeInfoSet.add(ci);
                for (final PropertyInfo<T, C> p : ci.getProperties()) {
                    if (p.kind() == PropertyKind.REFERENCE) {
                        this.addToRegistry(clazz, (Locatable)p);
                        final Class[] prmzdClasses = this.getParametrizedTypes(p);
                        if (prmzdClasses != null) {
                            for (final Class prmzdClass : prmzdClasses) {
                                if (prmzdClass != clazz) {
                                    this.addToRegistry(prmzdClass, (Locatable)p);
                                }
                            }
                        }
                    }
                    for (TypeInfo typeInfo : p.ref()) {}
                }
                ci.getBaseClass();
                r = ci;
                this.addTypeName(r);
            }
        }
        final XmlSeeAlso sa = this.reader.getClassAnnotation(XmlSeeAlso.class, clazz, upstream);
        if (sa != null) {
            for (final T t : this.reader.getClassArrayValue(sa, "value")) {
                this.getTypeInfo(t, (Locatable)sa);
            }
        }
        return r;
    }
    
    private void addToRegistry(final C clazz, final Locatable p) {
        final String pkg = this.nav.getPackageName(clazz);
        if (!this.registries.containsKey(pkg)) {
            final C c = this.nav.loadObjectFactory(clazz, pkg);
            if (c != null) {
                this.addRegistry(c, p);
            }
        }
    }
    
    private Class[] getParametrizedTypes(final PropertyInfo p) {
        try {
            final Type pType = ((RuntimePropertyInfo)p).getIndividualType();
            if (pType instanceof ParameterizedType) {
                final ParameterizedType prmzdType = (ParameterizedType)pType;
                if (prmzdType.getRawType() == JAXBElement.class) {
                    final Type[] actualTypes = prmzdType.getActualTypeArguments();
                    final Class[] result = new Class[actualTypes.length];
                    for (int i = 0; i < actualTypes.length; ++i) {
                        result[i] = (Class)actualTypes[i];
                    }
                    return result;
                }
            }
        }
        catch (final Exception e) {
            ModelBuilder.logger.log(Level.FINE, "Error in ModelBuilder.getParametrizedTypes. " + e.getMessage());
        }
        return null;
    }
    
    private void addTypeName(final NonElement<T, C> r) {
        final QName t = r.getTypeName();
        if (t == null) {
            return;
        }
        final TypeInfo old = this.typeNames.put(t, r);
        if (old != null) {
            this.reportError(new IllegalAnnotationException(Messages.CONFLICTING_XML_TYPE_MAPPING.format(r.getTypeName()), old, r));
        }
    }
    
    public NonElement<T, C> getTypeInfo(final T t, final Locatable upstream) {
        final NonElement<T, C> r = this.typeInfoSet.getTypeInfo(t);
        if (r != null) {
            return r;
        }
        if (this.nav.isArray(t)) {
            final ArrayInfoImpl<T, C, F, M> ai = (ArrayInfoImpl)this.createArrayInfo(upstream, t);
            this.addTypeName(ai);
            this.typeInfoSet.add(ai);
            return ai;
        }
        final C c = this.nav.asDecl(t);
        assert c != null : t.toString() + " must be a leaf, but we failed to recognize it.";
        return this.getClassInfo(c, upstream);
    }
    
    public NonElement<T, C> getTypeInfo(final Ref<T, C> ref) {
        assert !ref.valueList;
        final C c = this.nav.asDecl(ref.type);
        if (c != null && this.reader.getClassAnnotation(XmlRegistry.class, c, null) != null) {
            if (!this.registries.containsKey(this.nav.getPackageName(c))) {
                this.addRegistry(c, null);
            }
            return null;
        }
        return this.getTypeInfo(ref.type, null);
    }
    
    protected EnumLeafInfo<T, C> createEnumLeafInfo(final C clazz, final Locatable upstream) {
        return new EnumLeafInfoImpl<T, C, Object, Object>(this, upstream, clazz, this.nav.use(clazz));
    }
    
    protected ClassInfo<T, C> createClassInfo(final C clazz, final Locatable upstream) {
        return new ClassInfoImpl<T, C, Object, Object>(this, upstream, clazz);
    }
    
    protected ElementInfo<T, C> createElementInfo(final RegistryInfo<T, C> registryInfo, final M m) throws IllegalAnnotationException {
        return new ElementInfoImpl<T, C, Object, Object>(this, (RegistryInfoImpl)registryInfo, m);
    }
    
    protected ArrayInfo<T, C> createArrayInfo(final Locatable upstream, final T arrayType) {
        return new ArrayInfoImpl<T, C, Object, Object>(this, upstream, arrayType);
    }
    
    public RegistryInfo<T, C> addRegistry(final C registryClass, final Locatable upstream) {
        return new RegistryInfoImpl<T, C, Object, Object>(this, upstream, registryClass);
    }
    
    public RegistryInfo<T, C> getRegistry(final String packageName) {
        return this.registries.get(packageName);
    }
    
    public TypeInfoSet<T, C, F, M> link() {
        assert !this.linked;
        this.linked = true;
        for (final ElementInfoImpl ei : this.typeInfoSet.getAllElements()) {
            ei.link();
        }
        for (final ClassInfoImpl ci : this.typeInfoSet.beans().values()) {
            ci.link();
        }
        for (final EnumLeafInfoImpl li : this.typeInfoSet.enums().values()) {
            li.link();
        }
        if (this.hadError) {
            return null;
        }
        return this.typeInfoSet;
    }
    
    public void setErrorHandler(final ErrorHandler errorHandler) {
        this.errorHandler = errorHandler;
    }
    
    public final void reportError(final IllegalAnnotationException e) {
        this.hadError = true;
        if (this.errorHandler != null) {
            this.errorHandler.error(e);
        }
    }
    
    public boolean isReplaced(final C sc) {
        return this.subclassReplacements.containsKey(sc);
    }
    
    @Override
    public Navigator<T, C, F, M> getNavigator() {
        return this.nav;
    }
    
    @Override
    public AnnotationReader<T, C, F, M> getReader() {
        return this.reader;
    }
    
    static {
        try {
            final XmlSchema s = null;
            s.location();
        }
        catch (final NullPointerException ex) {}
        catch (final NoSuchMethodError e) {
            Messages res;
            if (SecureLoader.getClassClassLoader(XmlSchema.class) == null) {
                res = Messages.INCOMPATIBLE_API_VERSION_MUSTANG;
            }
            else {
                res = Messages.INCOMPATIBLE_API_VERSION;
            }
            throw new LinkageError(res.format(Which.which(XmlSchema.class), Which.which(ModelBuilder.class)));
        }
        try {
            WhiteSpaceProcessor.isWhiteSpace("xyz");
        }
        catch (final NoSuchMethodError e) {
            throw new LinkageError(Messages.RUNNING_WITH_1_0_RUNTIME.format(Which.which(WhiteSpaceProcessor.class), Which.which(ModelBuilder.class)));
        }
        logger = Logger.getLogger(ModelBuilder.class.getName());
    }
}
