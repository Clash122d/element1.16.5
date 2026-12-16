// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Temporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Enumerated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ManyToAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.MapKeyType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyClass;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyTemporal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.MapKeyEnumerated;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XAnnotatedElement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converts;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Convert;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class CollectionPropertyHolder extends AbstractPropertyHolder
{
    private static final CoreMessageLogger log;
    private final Collection collection;
    private boolean canElementBeConverted;
    private boolean canKeyBeConverted;
    private final Map<String, AttributeConversionInfo> elementAttributeConversionInfoMap;
    private final Map<String, AttributeConversionInfo> keyAttributeConversionInfoMap;
    boolean prepared;
    
    public CollectionPropertyHolder(final Collection collection, final String path, final XClass clazzToProcess, final XProperty property, final PropertyHolder parentPropertyHolder, final MetadataBuildingContext context) {
        super(path, parentPropertyHolder, clazzToProcess, context);
        this.canElementBeConverted = true;
        this.canKeyBeConverted = true;
        this.collection = collection;
        this.setCurrentProperty(property);
        this.elementAttributeConversionInfoMap = new HashMap<String, AttributeConversionInfo>();
        this.keyAttributeConversionInfoMap = new HashMap<String, AttributeConversionInfo>();
    }
    
    public Collection getCollectionBinding() {
        return this.collection;
    }
    
    private void buildAttributeConversionInfoMaps(final XProperty collectionProperty, final boolean isComposite, final Map<String, AttributeConversionInfo> elementAttributeConversionInfoMap, final Map<String, AttributeConversionInfo> keyAttributeConversionInfoMap) {
        if (collectionProperty == null) {
            return;
        }
        final Convert convertAnnotation = collectionProperty.getAnnotation(Convert.class);
        if (convertAnnotation != null) {
            this.applyLocalConvert(convertAnnotation, collectionProperty, isComposite, elementAttributeConversionInfoMap, keyAttributeConversionInfoMap);
        }
        final Converts convertsAnnotation = collectionProperty.getAnnotation(Converts.class);
        if (convertsAnnotation != null) {
            for (final Convert convertAnnotation2 : convertsAnnotation.value()) {
                this.applyLocalConvert(convertAnnotation2, collectionProperty, isComposite, elementAttributeConversionInfoMap, keyAttributeConversionInfoMap);
            }
        }
    }
    
    private void applyLocalConvert(final Convert convertAnnotation, final XProperty collectionProperty, final boolean isComposite, final Map<String, AttributeConversionInfo> elementAttributeConversionInfoMap, final Map<String, AttributeConversionInfo> keyAttributeConversionInfoMap) {
        final AttributeConversionInfo info = new AttributeConversionInfo(convertAnnotation, collectionProperty);
        if (this.collection.isMap()) {
            final boolean specCompliant = StringHelper.isNotEmpty(info.getAttributeName()) && (info.getAttributeName().startsWith("key") || info.getAttributeName().startsWith("value"));
            if (!specCompliant) {
                CollectionPropertyHolder.log.nonCompliantMapConversion(this.collection.getRole());
            }
        }
        if (StringHelper.isEmpty(info.getAttributeName())) {
            if (this.canElementBeConverted && this.canKeyBeConverted) {
                if (isComposite) {
                    throw new IllegalStateException("@Convert placed on Map attribute [" + this.collection.getRole() + "] of non-basic types must define attributeName of 'key' or 'value'");
                }
                elementAttributeConversionInfoMap.put("", info);
            }
            else if (this.canKeyBeConverted) {
                keyAttributeConversionInfoMap.put("", info);
            }
            else if (this.canElementBeConverted) {
                elementAttributeConversionInfoMap.put("", info);
            }
        }
        else {
            String keyPath;
            String elementPath;
            if (this.canElementBeConverted && this.canKeyBeConverted) {
                keyPath = this.removePrefix(info.getAttributeName(), "key");
                elementPath = this.removePrefix(info.getAttributeName(), "value");
                if (keyPath == null && elementPath == null) {
                    throw new IllegalStateException("@Convert placed on Map attribute [" + this.collection.getRole() + "] must define attributeName of 'key' or 'value'");
                }
            }
            else if (this.canKeyBeConverted) {
                keyPath = this.removePrefix(info.getAttributeName(), "key", info.getAttributeName());
                elementPath = null;
            }
            else {
                keyPath = null;
                elementPath = this.removePrefix(info.getAttributeName(), "value", info.getAttributeName());
            }
            if (keyPath != null) {
                keyAttributeConversionInfoMap.put(keyPath, info);
            }
            else {
                if (elementPath == null) {
                    throw new IllegalStateException(String.format(Locale.ROOT, "Could not determine how to apply @Convert(attributeName='%s') to collection [%s]", info.getAttributeName(), this.collection.getRole()));
                }
                elementAttributeConversionInfoMap.put(elementPath, info);
            }
        }
    }
    
    private String removePrefix(final String path, final String prefix) {
        return this.removePrefix(path, prefix, null);
    }
    
    private String removePrefix(final String path, final String prefix, final String defaultValue) {
        if (path.equals(prefix)) {
            return "";
        }
        if (path.startsWith(prefix)) {
            return path.substring(prefix.length() + 1);
        }
        return defaultValue;
    }
    
    @Override
    protected String normalizeCompositePath(final String attributeName) {
        return attributeName;
    }
    
    @Override
    protected String normalizeCompositePathForLogging(final String attributeName) {
        return this.collection.getRole() + "." + attributeName;
    }
    
    @Override
    public void startingProperty(final XProperty property) {
    }
    
    @Override
    protected AttributeConversionInfo locateAttributeConversionInfo(final XProperty property) {
        return null;
    }
    
    @Override
    protected AttributeConversionInfo locateAttributeConversionInfo(final String path) {
        final String key = this.removePrefix(path, "key");
        if (key != null) {
            return this.keyAttributeConversionInfoMap.get(key);
        }
        final String element = this.removePrefix(path, "element");
        if (element != null) {
            return this.elementAttributeConversionInfoMap.get(element);
        }
        return this.elementAttributeConversionInfoMap.get(path);
    }
    
    @Override
    public String getClassName() {
        throw new AssertionFailure("Collection property holder does not have a class name");
    }
    
    @Override
    public String getEntityOwnerClassName() {
        return null;
    }
    
    @Override
    public Table getTable() {
        return this.collection.getCollectionTable();
    }
    
    @Override
    public void addProperty(final Property prop, final XClass declaringClass) {
        throw new AssertionFailure("Cannot add property to a collection");
    }
    
    @Override
    public KeyValue getIdentifier() {
        throw new AssertionFailure("Identifier collection not yet managed");
    }
    
    @Override
    public boolean isOrWithinEmbeddedId() {
        return false;
    }
    
    @Override
    public boolean isWithinElementCollection() {
        return false;
    }
    
    @Override
    public PersistentClass getPersistentClass() {
        return this.collection.getOwner();
    }
    
    @Override
    public boolean isComponent() {
        return false;
    }
    
    @Override
    public boolean isEntity() {
        return false;
    }
    
    @Override
    public String getEntityName() {
        return this.collection.getOwner().getEntityName();
    }
    
    @Override
    public void addProperty(final Property prop, final AnnotatedColumns columns, final XClass declaringClass) {
        throw new AssertionFailure("addProperty to a join table of a collection: does it make sense?");
    }
    
    @Override
    public Join addJoin(final JoinTable joinTableAnn, final boolean noDelayInPkColumnCreation) {
        throw new AssertionFailure("Add join in a second pass");
    }
    
    @Override
    public Join addJoin(final JoinTable joinTableAnn, final Table table, final boolean noDelayInPkColumnCreation) {
        throw new AssertionFailure("Add join in a second pass");
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.collection.getRole();
    }
    
    public void prepare(final XProperty collectionProperty, final boolean isComposite) {
        if (this.prepared) {
            return;
        }
        if (collectionProperty == null) {
            return;
        }
        this.prepared = true;
        if (this.collection.isMap()) {
            if (collectionProperty.isAnnotationPresent(MapKeyEnumerated.class)) {
                this.canKeyBeConverted = false;
            }
            else if (collectionProperty.isAnnotationPresent(MapKeyTemporal.class)) {
                this.canKeyBeConverted = false;
            }
            else if (collectionProperty.isAnnotationPresent(MapKeyClass.class)) {
                this.canKeyBeConverted = false;
            }
            else if (collectionProperty.isAnnotationPresent(MapKeyType.class)) {
                this.canKeyBeConverted = false;
            }
        }
        else {
            this.canKeyBeConverted = false;
        }
        if (collectionProperty.isAnnotationPresent(ManyToAny.class)) {
            this.canElementBeConverted = false;
        }
        else if (collectionProperty.isAnnotationPresent(OneToMany.class)) {
            this.canElementBeConverted = false;
        }
        else if (collectionProperty.isAnnotationPresent(ManyToMany.class)) {
            this.canElementBeConverted = false;
        }
        else if (collectionProperty.isAnnotationPresent(Enumerated.class)) {
            this.canElementBeConverted = false;
        }
        else if (collectionProperty.isAnnotationPresent(Temporal.class)) {
            this.canElementBeConverted = false;
        }
        else if (collectionProperty.isAnnotationPresent(CollectionType.class)) {
            this.canElementBeConverted = false;
        }
        if (this.canKeyBeConverted || this.canElementBeConverted) {
            this.buildAttributeConversionInfoMaps(collectionProperty, isComposite, this.elementAttributeConversionInfoMap, this.keyAttributeConversionInfoMap);
        }
    }
    
    public ConverterDescriptor resolveElementAttributeConverterDescriptor(final XProperty collectionXProperty, final XClass elementXClass) {
        final AttributeConversionInfo info = this.locateAttributeConversionInfo("element");
        if (info != null) {
            if (info.isConversionDisabled()) {
                return null;
            }
            try {
                return this.makeAttributeConverterDescriptor(info);
            }
            catch (final Exception e) {
                throw this.buildExceptionFromInstantiationError(info, e);
            }
        }
        CollectionPropertyHolder.log.debugf("Attempting to locate auto-apply AttributeConverter for collection element [%s]", this.collection.getRole());
        return this.getContext().getMetadataCollector().getConverterRegistry().getAttributeConverterAutoApplyHandler().findAutoApplyConverterForCollectionElement(collectionXProperty, this.getContext());
    }
    
    public ConverterDescriptor mapKeyAttributeConverterDescriptor(final XProperty mapXProperty, final XClass keyXClass) {
        final AttributeConversionInfo info = this.locateAttributeConversionInfo("key");
        if (info != null) {
            if (info.isConversionDisabled()) {
                return null;
            }
            try {
                return this.makeAttributeConverterDescriptor(info);
            }
            catch (final Exception e) {
                throw this.buildExceptionFromInstantiationError(info, e);
            }
        }
        CollectionPropertyHolder.log.debugf("Attempting to locate auto-apply AttributeConverter for collection key [%s]", this.collection.getRole());
        return this.getContext().getMetadataCollector().getConverterRegistry().getAttributeConverterAutoApplyHandler().findAutoApplyConverterForMapKey(mapXProperty, this.getContext());
    }
    
    static {
        log = CoreLogging.messageLogger(CollectionPropertyHolder.class);
    }
}
