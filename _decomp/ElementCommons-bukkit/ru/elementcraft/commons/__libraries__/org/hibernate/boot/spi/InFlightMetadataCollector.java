// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.LocalMetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CollectionTypeRegistration;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal.AnnotatedClassType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.NamedProcedureCallDefinitionImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterAutoApplyHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.RegisteredConversion;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinitionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.NamedEntityGraphDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedProcedureCallDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedResultSetMappingDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedNativeQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.query.NamedHqlQueryDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.DuplicateMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;

public interface InFlightMetadataCollector extends MetadataImplementor
{
    BootstrapContext getBootstrapContext();
    
    void addEntityBinding(final PersistentClass p0) throws DuplicateMappingException;
    
    Map<String, PersistentClass> getEntityBindingMap();
    
    void registerComponent(final Component p0);
    
    void registerGenericComponent(final Component p0);
    
    void registerEmbeddableSubclass(final XClass p0, final XClass p1);
    
    List<XClass> getEmbeddableSubclasses(final XClass p0);
    
    void addImport(final String p0, final String p1) throws DuplicateMappingException;
    
    void addCollectionBinding(final Collection p0) throws DuplicateMappingException;
    
    Table addTable(final String p0, final String p1, final String p2, final String p3, final boolean p4, final MetadataBuildingContext p5);
    
    Table addDenormalizedTable(final String p0, final String p1, final String p2, final boolean p3, final String p4, final Table p5, final MetadataBuildingContext p6) throws DuplicateMappingException;
    
    void addNamedQuery(final NamedHqlQueryDefinition p0) throws DuplicateMappingException;
    
    void addNamedNativeQuery(final NamedNativeQueryDefinition p0) throws DuplicateMappingException;
    
    void addResultSetMapping(final NamedResultSetMappingDescriptor p0) throws DuplicateMappingException;
    
    void addNamedProcedureCallDefinition(final NamedProcedureCallDefinition p0) throws DuplicateMappingException;
    
    void addNamedEntityGraph(final NamedEntityGraphDefinition p0);
    
    @Deprecated
    void addTypeDefinition(final TypeDefinition p0);
    
    TypeDefinitionRegistry getTypeDefinitionRegistry();
    
    void addFilterDefinition(final FilterDefinition p0);
    
    void addAuxiliaryDatabaseObject(final AuxiliaryDatabaseObject p0);
    
    void addFetchProfile(final FetchProfile p0);
    
    void addIdentifierGenerator(final IdentifierGeneratorDefinition p0);
    
    ConverterRegistry getConverterRegistry();
    
    @Deprecated(since = "6.2")
    void addAttributeConverter(final ConverterDescriptor p0);
    
    @Deprecated(since = "6.2")
    void addAttributeConverter(final Class<? extends AttributeConverter<?, ?>> p0);
    
    @Deprecated(since = "6.2")
    void addRegisteredConversion(final RegisteredConversion p0);
    
    @Deprecated(since = "6.2")
    ConverterAutoApplyHandler getAttributeConverterAutoApplyHandler();
    
    void addSecondPass(final SecondPass p0);
    
    void addSecondPass(final SecondPass p0, final boolean p1);
    
    void addTableNameBinding(final Identifier p0, final Table p1);
    
    void addTableNameBinding(final String p0, final String p1, final String p2, final String p3, final Table p4);
    
    String getLogicalTableName(final Table p0);
    
    String getPhysicalTableName(final Identifier p0);
    
    String getPhysicalTableName(final String p0);
    
    void addColumnNameBinding(final Table p0, final Identifier p1, final Column p2);
    
    void addColumnNameBinding(final Table p0, final String p1, final Column p2);
    
    String getPhysicalColumnName(final Table p0, final Identifier p1) throws MappingException;
    
    String getPhysicalColumnName(final Table p0, final String p1) throws MappingException;
    
    String getLogicalColumnName(final Table p0, final Identifier p1);
    
    String getLogicalColumnName(final Table p0, final String p1);
    
    void addDefaultIdentifierGenerator(final IdentifierGeneratorDefinition p0);
    
    void addDefaultQuery(final NamedHqlQueryDefinition p0);
    
    void addDefaultNamedNativeQuery(final NamedNativeQueryDefinition p0);
    
    void addDefaultResultSetMapping(final NamedResultSetMappingDescriptor p0);
    
    void addDefaultNamedProcedureCall(final NamedProcedureCallDefinitionImpl p0);
    
    AnnotatedClassType addClassType(final XClass p0);
    
    AnnotatedClassType getClassType(final XClass p0);
    
    void addMappedSuperclass(final Class<?> p0, final MappedSuperclass p1);
    
    MappedSuperclass getMappedSuperclass(final Class<?> p0);
    
    PropertyData getPropertyAnnotatedWithMapsId(final XClass p0, final String p1);
    
    void addPropertyAnnotatedWithMapsId(final XClass p0, final PropertyData p1);
    
    void addPropertyAnnotatedWithMapsIdSpecj(final XClass p0, final PropertyData p1, final String p2);
    
    void addToOneAndIdProperty(final XClass p0, final PropertyData p1);
    
    PropertyData getPropertyAnnotatedWithIdAndToOne(final XClass p0, final String p1);
    
    boolean isInSecondPass();
    
    NaturalIdUniqueKeyBinder locateNaturalIdUniqueKeyBinder(final String p0);
    
    void registerNaturalIdUniqueKeyBinder(final String p0, final NaturalIdUniqueKeyBinder p1);
    
    void registerValueMappingResolver(final Function<MetadataBuildingContext, Boolean> p0);
    
    void addJavaTypeRegistration(final Class<?> p0, final JavaType<?> p1);
    
    void addJdbcTypeRegistration(final int p0, final JdbcType p1);
    
    void registerEmbeddableInstantiator(final Class<?> p0, final Class<? extends EmbeddableInstantiator> p1);
    
    Class<? extends EmbeddableInstantiator> findRegisteredEmbeddableInstantiator(final Class<?> p0);
    
    void registerCompositeUserType(final Class<?> p0, final Class<? extends CompositeUserType<?>> p1);
    
    Class<? extends CompositeUserType<?>> findRegisteredCompositeUserType(final Class<?> p0);
    
    void registerUserType(final Class<?> p0, final Class<? extends UserType<?>> p1);
    
    Class<? extends UserType<?>> findRegisteredUserType(final Class<?> p0);
    
    void addCollectionTypeRegistration(final CollectionTypeRegistration p0);
    
    void addCollectionTypeRegistration(final CollectionClassification p0, final CollectionTypeRegistrationDescriptor p1);
    
    CollectionTypeRegistrationDescriptor findCollectionTypeRegistration(final CollectionClassification p0);
    
    void addDelayedPropertyReferenceHandler(final DelayedPropertyReferenceHandler p0);
    
    void addPropertyReference(final String p0, final String p1);
    
    void addUniquePropertyReference(final String p0, final String p1);
    
    void addPropertyReferencedAssociation(final String p0, final String p1, final String p2);
    
    String getPropertyReferencedAssociation(final String p0, final String p1);
    
    void addMappedBy(final String p0, final String p1, final String p2);
    
    String getFromMappedBy(final String p0, final String p1);
    
    EntityTableXref getEntityTableXref(final String p0);
    
    EntityTableXref addEntityTableXref(final String p0, final Identifier p1, final Table p2, final EntityTableXref p3);
    
    Map<String, Join> getJoins(final String p0);
    
    public static class DuplicateSecondaryTableException extends HibernateException
    {
        private final Identifier tableName;
        
        public DuplicateSecondaryTableException(final Identifier tableName) {
            super(String.format(Locale.ENGLISH, "Table with that name [%s] already associated with entity", tableName.render()));
            this.tableName = tableName;
        }
    }
    
    public static class CollectionTypeRegistrationDescriptor
    {
        private final Class<? extends UserCollectionType> implementation;
        private final Map<String, String> parameters;
        
        public CollectionTypeRegistrationDescriptor(final Class<? extends UserCollectionType> implementation, final Map<String, String> parameters) {
            this.implementation = implementation;
            this.parameters = parameters;
        }
        
        public Class<? extends UserCollectionType> getImplementation() {
            return this.implementation;
        }
        
        public Map<String, String> getParameters() {
            return this.parameters;
        }
    }
    
    public interface EntityTableXref
    {
        void addSecondaryTable(final LocalMetadataBuildingContext p0, final Identifier p1, final Join p2);
        
        void addSecondaryTable(final QualifiedTableName p0, final Join p1);
        
        Table resolveTable(final Identifier p0);
        
        Table getPrimaryTable();
        
        Join locateJoin(final Identifier p0);
    }
    
    public interface DelayedPropertyReferenceHandler extends Serializable
    {
        void process(final InFlightMetadataCollector p0);
    }
}
