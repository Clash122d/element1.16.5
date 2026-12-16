// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.OneToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.SpecialOneToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import java.util.HashMap;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;

@Deprecated(since = "6", forRemoval = true)
@Remove
public abstract class AbstractPropertyMapping implements PropertyMapping
{
    private static final CoreMessageLogger LOG;
    private final Map<String, Type> typesByPropertyPath;
    private Set<String> duplicateIncompatiblePaths;
    private final Map<String, String[]> columnsByPropertyPath;
    private final Map<String, String[]> columnReadersByPropertyPath;
    private final Map<String, String[]> columnReaderTemplatesByPropertyPath;
    private final Map<String, String[]> formulaTemplatesByPropertyPath;
    
    public AbstractPropertyMapping() {
        this.typesByPropertyPath = new HashMap<String, Type>();
        this.duplicateIncompatiblePaths = null;
        this.columnsByPropertyPath = new HashMap<String, String[]>();
        this.columnReadersByPropertyPath = new HashMap<String, String[]>();
        this.columnReaderTemplatesByPropertyPath = new HashMap<String, String[]>();
        this.formulaTemplatesByPropertyPath = new HashMap<String, String[]>();
    }
    
    public String[] getIdentifierColumnNames() {
        throw new UnsupportedOperationException("one-to-one is not supported here");
    }
    
    public String[] getIdentifierColumnReaderTemplates() {
        throw new UnsupportedOperationException("one-to-one is not supported here");
    }
    
    public String[] getIdentifierColumnReaders() {
        throw new UnsupportedOperationException("one-to-one is not supported here");
    }
    
    protected abstract String getEntityName();
    
    @Override
    public Type toType(final String propertyName) throws QueryException {
        final Type type = this.typesByPropertyPath.get(propertyName);
        if (type == null) {
            throw this.propertyException(propertyName);
        }
        return type;
    }
    
    protected final QueryException propertyException(final String propertyName) throws QueryException {
        return new QueryException("Could not resolve property: " + propertyName + " of: " + this.getEntityName());
    }
    
    public String[] getColumnNames(final String propertyName) {
        final String[] cols = this.columnsByPropertyPath.get(propertyName);
        if (cols == null) {
            throw new MappingException("Unknown property: " + propertyName);
        }
        return cols;
    }
    
    @Override
    public String[] toColumns(final String propertyName) throws QueryException {
        final String[] columns = this.columnsByPropertyPath.get(propertyName);
        if (columns == null) {
            throw this.propertyException(propertyName);
        }
        final String[] formulaTemplates = this.formulaTemplatesByPropertyPath.get(propertyName);
        final String[] columnReaders = this.columnReadersByPropertyPath.get(propertyName);
        final String[] result = new String[columns.length];
        for (int i = 0; i < columns.length; ++i) {
            if (columnReaders[i] == null) {
                result[i] = StringHelper.replace(formulaTemplates[i], "$PlaceHolder$", "");
            }
            else {
                result[i] = columnReaders[i];
            }
        }
        return result;
    }
    
    private void logDuplicateRegistration(final String path, final Type existingType, final Type type) {
        if (AbstractPropertyMapping.LOG.isTraceEnabled()) {
            AbstractPropertyMapping.LOG.tracev("Skipping duplicate registration of path [{0}], existing type = [{1}], incoming type = [{2}]", path, existingType, type);
        }
    }
    
    private void logIncompatibleRegistration(final String path, final Type existingType, final Type type) {
        if (AbstractPropertyMapping.LOG.isTraceEnabled()) {
            AbstractPropertyMapping.LOG.tracev("Skipped adding attribute [{1}] to base-type [{0}] as more than one sub-type defined the attribute using incompatible types (strictly speaking the attributes are not inherited); existing type = [{2}], incoming type = [{3}]", this.getEntityName(), path, existingType, type);
        }
    }
    
    protected void addPropertyPath(final String path, final Type type, final String[] columns, final String[] columnReaders, final String[] columnReaderTemplates, final String[] formulaTemplates, final Metadata factory) {
        final Type existingType = this.typesByPropertyPath.get(path);
        if (existingType != null || (this.duplicateIncompatiblePaths != null && this.duplicateIncompatiblePaths.contains(path))) {
            if (type == existingType || existingType == null || !(type instanceof AssociationType)) {
                this.logDuplicateRegistration(path, existingType, type);
            }
            else if (!(existingType instanceof AssociationType)) {
                this.logDuplicateRegistration(path, existingType, type);
            }
            else if (!(type instanceof AnyType) || !(existingType instanceof AnyType)) {
                Type commonType = null;
                final MetadataImplementor metadata = (MetadataImplementor)factory;
                if (type instanceof CollectionType && existingType instanceof CollectionType) {
                    final Collection thisCollection = metadata.getCollectionBinding(((CollectionType)existingType).getRole());
                    final Collection otherCollection = metadata.getCollectionBinding(((CollectionType)type).getRole());
                    if (thisCollection.isSame(otherCollection)) {
                        this.logDuplicateRegistration(path, existingType, type);
                        return;
                    }
                    this.logIncompatibleRegistration(path, existingType, type);
                }
                else if (type instanceof EntityType && existingType instanceof EntityType) {
                    final EntityType entityType1 = (EntityType)existingType;
                    final EntityType entityType2 = (EntityType)type;
                    if (entityType1.getAssociatedEntityName().equals(entityType2.getAssociatedEntityName())) {
                        this.logDuplicateRegistration(path, existingType, type);
                        return;
                    }
                    commonType = this.getCommonType(metadata, entityType1, entityType2);
                }
                else {
                    this.logIncompatibleRegistration(path, existingType, type);
                }
                if (commonType == null) {
                    if (this.duplicateIncompatiblePaths == null) {
                        this.duplicateIncompatiblePaths = new HashSet<String>();
                    }
                    this.duplicateIncompatiblePaths.add(path);
                    this.typesByPropertyPath.remove(path);
                    final String[] empty = ArrayHelper.EMPTY_STRING_ARRAY;
                    this.columnsByPropertyPath.put(path, empty);
                    this.columnReadersByPropertyPath.put(path, empty);
                    this.columnReaderTemplatesByPropertyPath.put(path, empty);
                    if (formulaTemplates != null) {
                        this.formulaTemplatesByPropertyPath.put(path, empty);
                    }
                }
                else {
                    this.typesByPropertyPath.put(path, commonType);
                }
            }
        }
        else {
            this.typesByPropertyPath.put(path, type);
            this.columnsByPropertyPath.put(path, columns);
            this.columnReadersByPropertyPath.put(path, columnReaders);
            this.columnReaderTemplatesByPropertyPath.put(path, columnReaderTemplates);
            if (formulaTemplates != null) {
                this.formulaTemplatesByPropertyPath.put(path, formulaTemplates);
            }
        }
    }
    
    private Type getCommonType(final MetadataImplementor metadata, final EntityType entityType1, final EntityType entityType2) {
        final PersistentClass thisClass = metadata.getEntityBinding(entityType1.getAssociatedEntityName());
        final PersistentClass otherClass = metadata.getEntityBinding(entityType2.getAssociatedEntityName());
        final PersistentClass commonClass = this.getCommonPersistentClass(thisClass, otherClass);
        if (commonClass == null) {
            return null;
        }
        if (entityType1 instanceof ManyToOneType) {
            final ManyToOneType t = (ManyToOneType)entityType1;
            return new ManyToOneType(t, commonClass.getEntityName());
        }
        if (entityType1 instanceof SpecialOneToOneType) {
            final SpecialOneToOneType t2 = (SpecialOneToOneType)entityType1;
            return new SpecialOneToOneType(t2, commonClass.getEntityName());
        }
        if (entityType1 instanceof OneToOneType) {
            final OneToOneType t3 = (OneToOneType)entityType1;
            return new OneToOneType(t3, commonClass.getEntityName());
        }
        throw new IllegalStateException("Unexpected entity type: " + entityType1);
    }
    
    private PersistentClass getCommonPersistentClass(final PersistentClass clazz1, PersistentClass clazz2) {
        while (clazz2 != null && clazz2.getMappedClass() != null && clazz1.getMappedClass() != null && !clazz2.getMappedClass().isAssignableFrom(clazz1.getMappedClass())) {
            clazz2 = clazz2.getSuperclass();
        }
        return clazz2;
    }
    
    protected void initPropertyPaths(final String path, final Type type, String[] columns, String[] columnReaders, String[] columnReaderTemplates, final String[] formulaTemplates, final Metadata factory) throws MappingException {
        assert columns != null : "Incoming columns should not be null : " + path;
        assert type != null : "Incoming type should not be null : " + path;
        if (columns.length != type.getColumnSpan(factory)) {
            throw new MappingException("broken column mapping for: " + path + " of: " + this.getEntityName());
        }
        if (type instanceof AnyType || type instanceof CollectionType || type instanceof EntityType) {
            final AssociationType actype = (AssociationType)type;
            if (actype.useLHSPrimaryKey()) {
                columns = this.getIdentifierColumnNames();
                columnReaders = this.getIdentifierColumnReaders();
                columnReaderTemplates = this.getIdentifierColumnReaderTemplates();
            }
            else {
                final String foreignKeyProperty = actype.getLHSPropertyName();
                if (foreignKeyProperty != null && !path.equals(foreignKeyProperty)) {
                    columns = this.columnsByPropertyPath.get(foreignKeyProperty);
                    if (columns == null) {
                        return;
                    }
                    columnReaders = this.columnReadersByPropertyPath.get(foreignKeyProperty);
                    columnReaderTemplates = this.columnReaderTemplatesByPropertyPath.get(foreignKeyProperty);
                }
            }
        }
        if (path != null) {
            this.addPropertyPath(path, type, columns, columnReaders, columnReaderTemplates, formulaTemplates, factory);
        }
        if (type instanceof AnyType) {
            final AnyType actype2 = (AnyType)type;
            this.initComponentPropertyPaths(path, actype2, columns, columnReaders, columnReaderTemplates, formulaTemplates, factory);
        }
        else if (type instanceof ComponentType) {
            final ComponentType actype3 = (ComponentType)type;
            this.initComponentPropertyPaths(path, actype3, columns, columnReaders, columnReaderTemplates, formulaTemplates, factory);
            if (actype3.isEmbedded()) {
                this.initComponentPropertyPaths((path == null) ? null : StringHelper.qualifier(path), actype3, columns, columnReaders, columnReaderTemplates, formulaTemplates, factory);
            }
        }
        else if (type instanceof EntityType) {
            this.initIdentifierPropertyPaths(path, (EntityType)type, columns, columnReaders, columnReaderTemplates, (String[])((formulaTemplates != null && formulaTemplates.length > 0) ? formulaTemplates : null), factory);
        }
    }
    
    protected void initIdentifierPropertyPaths(final String path, final EntityType etype, final String[] columns, final String[] columnReaders, final String[] columnReaderTemplates, final Metadata factory) throws MappingException {
        this.initIdentifierPropertyPaths(path, etype, columns, columnReaders, columnReaderTemplates, null, factory);
    }
    
    protected void initIdentifierPropertyPaths(final String path, final EntityType etype, final String[] columns, final String[] columnReaders, final String[] columnReaderTemplates, final String[] formulaTemplates, final Metadata factory) throws MappingException {
        final Type idtype = etype.getIdentifierOrUniqueKeyType(factory);
        final String idPropName = etype.getIdentifierOrUniqueKeyPropertyName(factory);
        final boolean hasNonIdentifierPropertyNamedId = this.hasNonIdentifierPropertyNamedId(etype, factory);
        if (etype.isReferenceToPrimaryKey() && !hasNonIdentifierPropertyNamedId) {
            final String idpath1 = extendPath(path, "id");
            this.addPropertyPath(idpath1, idtype, columns, columnReaders, columnReaderTemplates, formulaTemplates, factory);
            this.initPropertyPaths(idpath1, idtype, columns, columnReaders, columnReaderTemplates, formulaTemplates, factory);
        }
        if (!etype.isNullable() && idPropName != null) {
            final String idpath2 = extendPath(path, idPropName);
            this.addPropertyPath(idpath2, idtype, columns, columnReaders, columnReaderTemplates, formulaTemplates, factory);
            this.initPropertyPaths(idpath2, idtype, columns, columnReaders, columnReaderTemplates, formulaTemplates, factory);
        }
    }
    
    private boolean hasNonIdentifierPropertyNamedId(final EntityType entityType, final Mapping factory) {
        try {
            return factory.getReferencedPropertyType(entityType.getAssociatedEntityName(), "id") != null;
        }
        catch (final MappingException e) {
            return false;
        }
    }
    
    protected void initComponentPropertyPaths(final String path, final CompositeType type, final String[] columns, final String[] columnReaders, final String[] columnReaderTemplates, final String[] formulaTemplates, final Metadata factory) throws MappingException {
        final Type[] types = type.getSubtypes();
        final String[] properties = type.getPropertyNames();
        int begin = 0;
        for (int i = 0; i < properties.length; ++i) {
            final String subpath = extendPath(path, properties[i]);
            try {
                final int length = types[i].getColumnSpan(factory);
                final String[] columnSlice = ArrayHelper.slice(columns, begin, length);
                final String[] columnReaderSlice = ArrayHelper.slice(columnReaders, begin, length);
                final String[] columnReaderTemplateSlice = ArrayHelper.slice(columnReaderTemplates, begin, length);
                final String[] formulaSlice = (String[])((formulaTemplates == null) ? null : ArrayHelper.slice(formulaTemplates, begin, length));
                this.initPropertyPaths(subpath, types[i], columnSlice, columnReaderSlice, columnReaderTemplateSlice, formulaSlice, factory);
                begin += length;
            }
            catch (final Exception e) {
                throw new MappingException("bug in initComponentPropertyPaths", e);
            }
        }
    }
    
    private static String extendPath(final String path, final String property) {
        return StringHelper.isEmpty(path) ? property : StringHelper.qualify(path, property);
    }
    
    static {
        LOG = CoreLogging.messageLogger(AbstractPropertyMapping.class);
    }
}
