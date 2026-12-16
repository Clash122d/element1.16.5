// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class RootClass extends PersistentClass implements TableOwner, SoftDeletable
{
    private static final CoreMessageLogger LOG;
    @Deprecated(since = "6.2")
    @Remove
    public static final String DEFAULT_IDENTIFIER_COLUMN_NAME = "id";
    @Deprecated(since = "6.2")
    @Remove
    public static final String DEFAULT_DISCRIMINATOR_COLUMN_NAME = "class";
    private Property identifierProperty;
    private KeyValue identifier;
    private Property version;
    private boolean polymorphic;
    private String cacheConcurrencyStrategy;
    private String cacheRegionName;
    private boolean lazyPropertiesCacheable;
    private String naturalIdCacheRegionName;
    private Value discriminator;
    private boolean mutable;
    private boolean embeddedIdentifier;
    private boolean explicitPolymorphism;
    private Class<? extends EntityPersister> entityPersisterClass;
    private boolean forceDiscriminator;
    private boolean concreteProxy;
    private String where;
    private Table table;
    private boolean discriminatorInsertable;
    private int nextSubclassId;
    private Property declaredIdentifierProperty;
    private Property declaredVersion;
    private Column softDeleteColumn;
    
    public RootClass(final MetadataBuildingContext buildingContext) {
        super(buildingContext);
        this.lazyPropertiesCacheable = true;
        this.mutable = true;
        this.discriminatorInsertable = true;
    }
    
    @Override
    int nextSubclassId() {
        return ++this.nextSubclassId;
    }
    
    @Override
    public int getSubclassId() {
        return 0;
    }
    
    @Override
    public void setTable(final Table table) {
        this.table = table;
    }
    
    @Override
    public Table getTable() {
        return this.table;
    }
    
    @Override
    public Property getIdentifierProperty() {
        return this.identifierProperty;
    }
    
    @Override
    public Property getDeclaredIdentifierProperty() {
        return this.declaredIdentifierProperty;
    }
    
    public void setDeclaredIdentifierProperty(final Property declaredIdentifierProperty) {
        this.declaredIdentifierProperty = declaredIdentifierProperty;
    }
    
    @Override
    public KeyValue getIdentifier() {
        return this.identifier;
    }
    
    @Override
    public boolean hasIdentifierProperty() {
        return this.identifierProperty != null;
    }
    
    public boolean hasDiscriminator() {
        return this.discriminator != null;
    }
    
    @Override
    public Value getDiscriminator() {
        return this.discriminator;
    }
    
    @Override
    public boolean isInherited() {
        return false;
    }
    
    @Override
    public boolean isPolymorphic() {
        return this.polymorphic;
    }
    
    public void setPolymorphic(final boolean polymorphic) {
        this.polymorphic = polymorphic;
    }
    
    @Override
    public RootClass getRootClass() {
        return this;
    }
    
    @Override
    public List<Property> getPropertyClosure() {
        return this.getProperties();
    }
    
    @Override
    public List<Table> getTableClosure() {
        return List.of(this.getTable());
    }
    
    @Override
    public List<KeyValue> getKeyClosure() {
        return List.of(this.getKey());
    }
    
    @Override
    public void addSubclass(final Subclass subclass) throws MappingException {
        super.addSubclass(subclass);
        this.setPolymorphic(true);
    }
    
    @Override
    public boolean isExplicitPolymorphism() {
        return this.explicitPolymorphism;
    }
    
    @Override
    public Property getVersion() {
        return this.version;
    }
    
    @Override
    public Property getDeclaredVersion() {
        return this.declaredVersion;
    }
    
    public void setDeclaredVersion(final Property declaredVersion) {
        this.declaredVersion = declaredVersion;
    }
    
    public void setVersion(final Property version) {
        this.version = version;
    }
    
    @Override
    public boolean isVersioned() {
        return this.version != null;
    }
    
    @Override
    public boolean isMutable() {
        return this.mutable;
    }
    
    @Override
    public boolean hasEmbeddedIdentifier() {
        return this.embeddedIdentifier;
    }
    
    @Override
    public Class<? extends EntityPersister> getEntityPersisterClass() {
        return this.entityPersisterClass;
    }
    
    @Override
    public Table getRootTable() {
        return this.getTable();
    }
    
    @Override
    public void setEntityPersisterClass(final Class<? extends EntityPersister> persister) {
        this.entityPersisterClass = persister;
    }
    
    @Override
    public PersistentClass getSuperclass() {
        return null;
    }
    
    @Override
    public KeyValue getKey() {
        return this.getIdentifier();
    }
    
    public void setDiscriminator(final Value discriminator) {
        this.discriminator = discriminator;
    }
    
    public void setEmbeddedIdentifier(final boolean embeddedIdentifier) {
        this.embeddedIdentifier = embeddedIdentifier;
    }
    
    public void setExplicitPolymorphism(final boolean explicitPolymorphism) {
        this.explicitPolymorphism = explicitPolymorphism;
    }
    
    public void setIdentifier(final KeyValue identifier) {
        this.identifier = identifier;
    }
    
    public void setIdentifierProperty(final Property identifierProperty) {
        (this.identifierProperty = identifierProperty).setPersistentClass(this);
    }
    
    public void setMutable(final boolean mutable) {
        this.mutable = mutable;
    }
    
    @Override
    public boolean isDiscriminatorInsertable() {
        return this.discriminatorInsertable;
    }
    
    public void setDiscriminatorInsertable(final boolean insertable) {
        this.discriminatorInsertable = insertable;
    }
    
    @Override
    public boolean isForceDiscriminator() {
        return this.forceDiscriminator;
    }
    
    public void setForceDiscriminator(final boolean forceDiscriminator) {
        this.forceDiscriminator = forceDiscriminator;
    }
    
    @Override
    public boolean isConcreteProxy() {
        return this.concreteProxy;
    }
    
    public void setConcreteProxy(final boolean concreteProxy) {
        this.concreteProxy = concreteProxy;
    }
    
    @Override
    public String getWhere() {
        return this.where;
    }
    
    public void setWhere(final String string) {
        this.where = string;
    }
    
    @Override
    public void validate(final Metadata mapping) throws MappingException {
        super.validate(mapping);
        if (!this.getIdentifier().isValid(mapping)) {
            throw new MappingException("identifier mapping has wrong number of columns: " + this.getEntityName() + " type: " + this.getIdentifier().getType().getName());
        }
        this.checkCompositeIdentifier();
        this.checkTableDuplication();
    }
    
    private void checkTableDuplication() {
        if (this.hasSubclasses()) {
            final Set<Table> tables = new HashSet<Table>();
            tables.add(this.getTable());
            for (final Subclass subclass : this.getSubclasses()) {
                if (!(subclass instanceof SingleTableSubclass)) {
                    final Table table = subclass.getTable();
                    if (tables.add(table)) {
                        continue;
                    }
                    if (this.getDiscriminator() == null) {
                        throw new MappingException("Two different subclasses of '" + this.getEntityName() + "' map to the table '" + table.getName() + "' and the hierarchy has no discriminator column");
                    }
                    this.forceDiscriminator = true;
                    break;
                }
            }
        }
    }
    
    private void checkCompositeIdentifier() {
        if (this.getIdentifier() instanceof Component) {
            final Component id = (Component)this.getIdentifier();
            if (!id.isDynamic()) {
                final Class<?> idClass = id.getComponentClass();
                if (idClass != null) {
                    final String idComponentClassName = idClass.getName();
                    if (!ReflectHelper.overridesEquals(idClass)) {
                        RootClass.LOG.compositeIdClassDoesNotOverrideEquals(idComponentClassName);
                    }
                    if (!ReflectHelper.overridesHashCode(idClass)) {
                        RootClass.LOG.compositeIdClassDoesNotOverrideHashCode(idComponentClassName);
                    }
                }
            }
        }
    }
    
    @Override
    public String getCacheConcurrencyStrategy() {
        return this.cacheConcurrencyStrategy;
    }
    
    public void setCacheConcurrencyStrategy(final String cacheConcurrencyStrategy) {
        this.cacheConcurrencyStrategy = cacheConcurrencyStrategy;
    }
    
    public String getCacheRegionName() {
        return (this.cacheRegionName == null) ? this.getEntityName() : this.cacheRegionName;
    }
    
    public void setCacheRegionName(final String cacheRegionName) {
        this.cacheRegionName = StringHelper.nullIfEmpty(cacheRegionName);
    }
    
    public boolean isLazyPropertiesCacheable() {
        return this.lazyPropertiesCacheable;
    }
    
    public void setLazyPropertiesCacheable(final boolean lazyPropertiesCacheable) {
        this.lazyPropertiesCacheable = lazyPropertiesCacheable;
    }
    
    @Override
    public String getNaturalIdCacheRegionName() {
        return this.naturalIdCacheRegionName;
    }
    
    public void setNaturalIdCacheRegionName(final String naturalIdCacheRegionName) {
        this.naturalIdCacheRegionName = naturalIdCacheRegionName;
    }
    
    @Override
    public boolean isJoinedSubclass() {
        return false;
    }
    
    @Override
    public Set<String> getSynchronizedTables() {
        return this.synchronizedTables;
    }
    
    public Set<Table> getIdentityTables() {
        final Set<Table> tables = new HashSet<Table>();
        for (final PersistentClass clazz : this.getSubclassClosure()) {
            if (clazz.isAbstract() == null || !clazz.isAbstract()) {
                tables.add(clazz.getIdentityTable());
            }
        }
        return tables;
    }
    
    @Override
    public void enableSoftDelete(final Column indicatorColumn) {
        this.softDeleteColumn = indicatorColumn;
    }
    
    @Override
    public Column getSoftDeleteColumn() {
        return this.softDeleteColumn;
    }
    
    @Override
    public Object accept(final PersistentClassVisitor mv) {
        return mv.accept(this);
    }
    
    static {
        LOG = CoreLogging.messageLogger(RootClass.class);
    }
}
