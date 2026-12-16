// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmDialectScopeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmAnyValueMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmptyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbCascadeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterAliasMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbHbmFilter;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OnDeleteAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOnDeleteEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmLazyEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmLazyWithExtraEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbSingularFetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOuterJoinEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFetchStyleEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmLazyWithNoProxyEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbSecondaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSecondaryTableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmTimestampAttributeType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmVersionAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbTransient;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbHbmManyToAny;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbNaturalId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSimpleIdType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeIdType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbIdClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeKeyManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeKeyBasicAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmbeddedId;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmManyToManyCollectionElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmKeyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOneToManyCollectionElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmBasicCollectionElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPluralFetchMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFetchStyleWithSubselectEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbMapKeyColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbOrderColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmListIndexType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIndexType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmPrimitiveArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmListType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIdBagCollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmMapType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSetType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbCollectionTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbHbmAnyKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbHbmAnyDiscriminatorValueMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbHbmAnyDiscriminator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbHbmAnyMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNotFoundEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbManyToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.ToOneAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbJoinColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbOneToOne;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmbedded;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeCollectionElementType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmbeddableAttributes;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEmbeddable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.CollectionAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbManyToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbOneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbElementCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.PluralAttributeInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmAnyAssociationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOneToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmDynamicComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmPropertiesType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCompositeAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmBasicAttributeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.AttributesContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbAttributes;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbDiscriminatorColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmColumnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPrimaryKeyJoinColumn;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ResultSetMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.Discriminatable;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.PolymorphismType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmPolymorphismEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbCacheInclusionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCacheInclusionEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbCaching;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.InheritanceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbInheritance;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbCustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbCustomLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmEntityBaseDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.EntityInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmUnionSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmJoinedSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmDiscriminatorSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntity;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmRootEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbDatabaseObjectScope;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmAuxiliaryDatabaseObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbSynchronizedTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSynchronizeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbNamedNativeQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedNativeQueryType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbQueryParamType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmQueryParamType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbNamedQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNamedQueryType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbFetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFetchProfileType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbColumnResult;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbFieldResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryPropertyReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryCollectionLoadReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryJoinReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryScalarReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbSqlResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmResultSetMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbHqlImport;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmClassRenameType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterParameterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbFilterDef;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterDefinitionType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbGenericIdGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmIdentifierGeneratorDefinitionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.JaxbLogger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbPersistenceUnitMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmHibernateMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;

public class HbmXmlTransformer
{
    private final Origin origin;
    private final JaxbHbmHibernateMapping hbmXmlMapping;
    private final JaxbEntityMappings ormRoot;
    private final Options options;
    private int counter;
    
    public static JaxbEntityMappings transform(final JaxbHbmHibernateMapping hbmXmlMapping, final Origin origin, final Options options) {
        return new HbmXmlTransformer(hbmXmlMapping, origin, options).doTransform();
    }
    
    public HbmXmlTransformer(final JaxbHbmHibernateMapping hbmXmlMapping, final Origin origin, final Options options) {
        this.counter = 1;
        this.origin = origin;
        this.hbmXmlMapping = hbmXmlMapping;
        this.options = options;
        (this.ormRoot = new JaxbEntityMappings()).setDescription("mapping.xml document auto-generated from legacy hbm.xml format via transformation - " + origin.getName());
    }
    
    private JaxbEntityMappings doTransform() {
        HbmTransformationLogging.TRANSFORMATION_LOGGER.tracef("Starting hbm.xml transformation - `%s`", this.origin);
        final JaxbPersistenceUnitMetadata metadata = new JaxbPersistenceUnitMetadata();
        this.ormRoot.setPersistenceUnitMetadata(metadata);
        final JaxbHbmHibernateMapping hbmXmlMapping = this.hbmXmlMapping;
        Objects.requireNonNull(hbmXmlMapping);
        final Supplier<String> source = hbmXmlMapping::getPackage;
        final JaxbEntityMappings ormRoot = this.ormRoot;
        Objects.requireNonNull(ormRoot);
        this.transfer(source, ormRoot::setPackage);
        final JaxbHbmHibernateMapping hbmXmlMapping2 = this.hbmXmlMapping;
        Objects.requireNonNull(hbmXmlMapping2);
        final Supplier<String> source2 = hbmXmlMapping2::getCatalog;
        final JaxbEntityMappings ormRoot2 = this.ormRoot;
        Objects.requireNonNull(ormRoot2);
        this.transfer(source2, ormRoot2::setCatalog);
        final JaxbHbmHibernateMapping hbmXmlMapping3 = this.hbmXmlMapping;
        Objects.requireNonNull(hbmXmlMapping3);
        final Supplier<String> source3 = hbmXmlMapping3::getSchema;
        final JaxbEntityMappings ormRoot3 = this.ormRoot;
        Objects.requireNonNull(ormRoot3);
        this.transfer(source3, ormRoot3::setSchema);
        final JaxbHbmHibernateMapping hbmXmlMapping4 = this.hbmXmlMapping;
        Objects.requireNonNull(hbmXmlMapping4);
        final Supplier<String> source4 = hbmXmlMapping4::getDefaultAccess;
        final JaxbEntityMappings ormRoot4 = this.ormRoot;
        Objects.requireNonNull(ormRoot4);
        this.transfer(source4, ormRoot4::setAttributeAccessor);
        final JaxbHbmHibernateMapping hbmXmlMapping5 = this.hbmXmlMapping;
        Objects.requireNonNull(hbmXmlMapping5);
        final Supplier<String> source5 = hbmXmlMapping5::getDefaultCascade;
        final JaxbEntityMappings ormRoot5 = this.ormRoot;
        Objects.requireNonNull(ormRoot5);
        this.transfer(source5, ormRoot5::setDefaultCascade);
        final JaxbHbmHibernateMapping hbmXmlMapping6 = this.hbmXmlMapping;
        Objects.requireNonNull(hbmXmlMapping6);
        final Supplier<Boolean> source6 = hbmXmlMapping6::isDefaultLazy;
        final JaxbEntityMappings ormRoot6 = this.ormRoot;
        Objects.requireNonNull(ormRoot6);
        this.transfer(source6, ormRoot6::setDefaultLazy);
        this.transferIdentifierGenerators();
        this.transferTypeDefs();
        this.transferFilterDefinitions();
        this.transferImports();
        this.transferEntities();
        this.transferResultSetMappings();
        this.transferNamedQueries();
        this.transferNamedNativeQueries();
        this.transferFetchProfiles();
        this.transferDatabaseObjects();
        return this.ormRoot;
    }
    
    private <T> void transfer(final Supplier<T> source, final Consumer<T> target) {
        final T value = source.get();
        if (value != null) {
            target.accept(value);
        }
    }
    
    private void handleUnsupportedContent(final String description) {
        this.handleUnsupported("Transformation of hbm.xml `%s` encountered unsupported content : %s", this.origin.toString(), description);
    }
    
    private void handleUnsupported(final String message, final Object... messageArgs) {
        if (this.options.unsupportedFeatureHandling() == UnsupportedFeatureHandling.ERROR) {
            throw new UnsupportedOperationException(String.format(Locale.ROOT, message, messageArgs));
        }
        final Logger.Level logLevel = (this.options.unsupportedFeatureHandling() == UnsupportedFeatureHandling.WARN) ? Logger.Level.WARN : Logger.Level.DEBUG;
        HbmTransformationLogging.TRANSFORMATION_LOGGER.log(logLevel, message, messageArgs);
    }
    
    private void transferTypeDefs() {
        if (this.hbmXmlMapping.getTypedef().isEmpty()) {
            return;
        }
        this.handleUnsupported("Transformation of type-def mapping not supported - `%s`", this.origin);
    }
    
    private void transferIdentifierGenerators() {
        if (this.hbmXmlMapping.getIdentifierGenerator().isEmpty()) {
            return;
        }
        JaxbLogger.JAXB_LOGGER.tracef("Starting transformation of identifier-generator mappings in `%s`", this.origin);
        for (final JaxbHbmIdentifierGeneratorDefinitionType hbmGenerator : this.hbmXmlMapping.getIdentifierGenerator()) {
            JaxbLogger.JAXB_LOGGER.debugf("Starting transformation of identifier-generator mapping `%s` - `%s`", hbmGenerator.getName(), this.origin);
            final JaxbGenericIdGenerator generatorDef = new JaxbGenericIdGenerator();
            this.ormRoot.getGenericGenerators().add(generatorDef);
            generatorDef.setName(hbmGenerator.getName());
            generatorDef.setClazz(hbmGenerator.getClazz());
        }
    }
    
    private void transferFilterDefinitions() {
        if (this.hbmXmlMapping.getFilterDef().isEmpty()) {
            return;
        }
        JaxbLogger.JAXB_LOGGER.tracef("Starting transformation of filter-def mappings in `%s`", this.origin);
        for (final JaxbHbmFilterDefinitionType hbmFilterDef : this.hbmXmlMapping.getFilterDef()) {
            JaxbLogger.JAXB_LOGGER.debugf("Starting transformation of filter-def mapping `%s` - `%s`", hbmFilterDef.getName(), this.origin);
            final JaxbFilterDef filterDef = new JaxbFilterDef();
            this.ormRoot.getFilterDefinitions().add(filterDef);
            filterDef.setName(hbmFilterDef.getName());
            boolean foundCondition = false;
            for (final Object content : hbmFilterDef.getContent()) {
                if (content instanceof String) {
                    final String condition = ((String)content).trim();
                    if (StringHelper.isEmpty(condition)) {
                        continue;
                    }
                    foundCondition = true;
                    filterDef.setCondition(condition);
                }
                else {
                    final JaxbHbmFilterParameterType hbmFilterParam = ((JAXBElement)content).getValue();
                    final JaxbFilterDef.JaxbFilterParam param = new JaxbFilterDef.JaxbFilterParam();
                    filterDef.getFilterParam().add(param);
                    param.setName(hbmFilterParam.getParameterName());
                    param.setType(hbmFilterParam.getParameterValueTypeName());
                }
            }
            if (!foundCondition) {
                filterDef.setCondition(hbmFilterDef.getCondition());
            }
        }
    }
    
    private void transferImports() {
        if (this.hbmXmlMapping.getImport().isEmpty()) {
            return;
        }
        JaxbLogger.JAXB_LOGGER.tracef("Starting transformation of import mappings - `%s`", this.origin);
        for (final JaxbHbmClassRenameType hbmImport : this.hbmXmlMapping.getImport()) {
            JaxbLogger.JAXB_LOGGER.debugf("Starting transformation of import `%s` -> `%s` - `%s`", hbmImport.getClazz(), hbmImport.getRename(), this.origin);
            final JaxbHqlImport ormImport = new JaxbHqlImport();
            this.ormRoot.getHqlImports().add(ormImport);
            ormImport.setClazz(hbmImport.getClazz());
            ormImport.setRename(hbmImport.getRename());
        }
    }
    
    private void transferResultSetMappings() {
        if (this.hbmXmlMapping.getResultset().isEmpty()) {
            return;
        }
        JaxbLogger.JAXB_LOGGER.tracef("Starting transformation of resultset mappings - `%s`", this.origin);
        for (final JaxbHbmResultSetMappingType hbmResultSet : this.hbmXmlMapping.getResultset()) {
            final JaxbSqlResultSetMapping mapping = this.transformResultSetMapping(null, hbmResultSet);
            this.ormRoot.getSqlResultSetMappings().add(mapping);
        }
    }
    
    private JaxbSqlResultSetMapping transformResultSetMapping(final String namePrefix, final JaxbHbmResultSetMappingType hbmResultSet) {
        final String resultMappingName = (namePrefix == null) ? hbmResultSet.getName() : (namePrefix + "." + hbmResultSet.getName());
        JaxbLogger.JAXB_LOGGER.debugf("Starting transformation of resultset mapping `{}` in `{}`", resultMappingName, this.origin);
        final JaxbSqlResultSetMapping mapping = new JaxbSqlResultSetMapping();
        mapping.setName(resultMappingName);
        mapping.setDescription("SQL ResultSet mapping - " + resultMappingName);
        for (final Serializable hbmReturn : hbmResultSet.getValueMappingSources()) {
            if (hbmReturn instanceof JaxbHbmNativeQueryReturnType) {
                mapping.getEntityResult().add(this.transferEntityReturnElement(resultMappingName, (JaxbHbmNativeQueryReturnType)hbmReturn));
            }
            else if (hbmReturn instanceof JaxbHbmNativeQueryScalarReturnType) {
                mapping.getColumnResult().add(this.transferScalarReturnElement(resultMappingName, (JaxbHbmNativeQueryScalarReturnType)hbmReturn));
            }
            else if (hbmReturn instanceof JaxbHbmNativeQueryJoinReturnType) {
                this.handleUnsupportedContent(String.format("SQL ResultSet mapping [name=%s] contained a <return-join/> element, which is not supported for transformation", resultMappingName));
            }
            else if (hbmReturn instanceof JaxbHbmNativeQueryCollectionLoadReturnType) {
                this.handleUnsupportedContent(String.format("SQL ResultSet mapping [name=%s] contained a <collection-load/> element, which is not supported for transformation", resultMappingName));
            }
            else {
                this.handleUnsupportedContent(String.format("SQL ResultSet mapping [name=%s] contained an unexpected element type", resultMappingName));
            }
        }
        return mapping;
    }
    
    private JaxbEntityResult transferEntityReturnElement(final String resultMappingName, final JaxbHbmNativeQueryReturnType hbmReturn) {
        final JaxbEntityResult entityResult = new JaxbEntityResult();
        entityResult.setEntityClass(this.getFullyQualifiedClassName(hbmReturn.getClazz()));
        for (final JaxbHbmNativeQueryPropertyReturnType propertyReturn : hbmReturn.getReturnProperty()) {
            final JaxbFieldResult field = new JaxbFieldResult();
            final List<String> columns = new ArrayList<String>();
            if (!StringHelper.isEmpty(propertyReturn.getColumn())) {
                columns.add(propertyReturn.getColumn());
            }
            for (final JaxbHbmNativeQueryPropertyReturnType.JaxbHbmReturnColumn returnColumn : propertyReturn.getReturnColumn()) {
                columns.add(returnColumn.getName());
            }
            if (columns.size() > 1) {
                this.handleUnsupportedContent(String.format("SQL ResultSet mapping [name=%s] contained a <return-property name='%s'/> element declaring multiple 1 column mapping, which is not supported for transformation;skipping that return-property mapping", resultMappingName, propertyReturn.getName()));
            }
            else {
                field.setColumn(columns.get(0));
                field.setName(propertyReturn.getName());
                entityResult.getFieldResult().add(field);
            }
        }
        return entityResult;
    }
    
    private JaxbColumnResult transferScalarReturnElement(final String resultMappingName, final JaxbHbmNativeQueryScalarReturnType hbmReturn) {
        final JaxbColumnResult columnResult = new JaxbColumnResult();
        columnResult.setName(hbmReturn.getColumn());
        columnResult.setClazz(hbmReturn.getType());
        this.handleUnsupportedContent(String.format("SQL ResultSet mapping [name=%s] contained a <return-scalar column='%s'/> element; transforming type->class likely requires manual adjustment", resultMappingName, hbmReturn.getColumn()));
        return columnResult;
    }
    
    private void transferFetchProfiles() {
        if (this.hbmXmlMapping.getFetchProfile().isEmpty()) {
            return;
        }
        JaxbLogger.JAXB_LOGGER.tracef("Starting transformation of fetch-profile mappings in `{}`", this.origin);
        for (final JaxbHbmFetchProfileType hbmFetchProfile : this.hbmXmlMapping.getFetchProfile()) {
            this.ormRoot.getFetchProfiles().add(this.transferFetchProfile(hbmFetchProfile));
        }
    }
    
    private JaxbFetchProfile transferFetchProfile(final JaxbHbmFetchProfileType hbmFetchProfile) {
        JaxbLogger.JAXB_LOGGER.debugf("Starting transformation of fetch-profile mapping `{}` in `{}`", hbmFetchProfile.getName(), this.origin);
        final JaxbFetchProfile fetchProfile = new JaxbFetchProfile();
        fetchProfile.setName(hbmFetchProfile.getName());
        for (final JaxbHbmFetchProfileType.JaxbHbmFetch hbmFetch : hbmFetchProfile.getFetch()) {
            final JaxbFetchProfile.JaxbFetch fetch = new JaxbFetchProfile.JaxbFetch();
            fetchProfile.getFetch().add(fetch);
            fetch.setEntity(hbmFetch.getEntity());
            fetch.setAssociation(hbmFetch.getAssociation());
            fetch.setStyle(hbmFetch.getStyle().value());
        }
        return fetchProfile;
    }
    
    private void transferNamedQueries() {
        if (this.hbmXmlMapping.getQuery().isEmpty()) {
            return;
        }
        JaxbLogger.JAXB_LOGGER.tracef("Starting transformation of named-query mappings in `{}`", this.origin);
        for (final JaxbHbmNamedQueryType hbmQuery : this.hbmXmlMapping.getQuery()) {
            this.ormRoot.getNamedQueries().add(this.transformNamedQuery(hbmQuery, hbmQuery.getName()));
        }
    }
    
    private JaxbNamedQuery transformNamedQuery(final JaxbHbmNamedQueryType hbmQuery, final String name) {
        JaxbLogger.JAXB_LOGGER.debugf("Starting transformation of named-query mapping `{}` in `{}`", name, this.origin);
        final JaxbNamedQuery query = new JaxbNamedQuery();
        query.setName(name);
        query.setCacheable(hbmQuery.isCacheable());
        query.setCacheMode(hbmQuery.getCacheMode());
        query.setCacheRegion(hbmQuery.getCacheRegion());
        query.setComment(hbmQuery.getComment());
        query.setFetchSize(hbmQuery.getFetchSize());
        query.setFlushMode(hbmQuery.getFlushMode());
        query.setFetchSize(hbmQuery.getFetchSize());
        query.setReadOnly(hbmQuery.isReadOnly());
        query.setTimeout(hbmQuery.getTimeout());
        for (final Object content : hbmQuery.getContent()) {
            if (content instanceof String) {
                String s = (String)content;
                s = s.trim();
                query.setQuery(s);
            }
            else {
                final JAXBElement<JaxbHbmQueryParamType> element = (JAXBElement<JaxbHbmQueryParamType>)content;
                final JaxbHbmQueryParamType hbmQueryParam = element.getValue();
                final JaxbQueryParamType queryParam = new JaxbQueryParamType();
                query.getQueryParam().add(queryParam);
                queryParam.setName(hbmQueryParam.getName());
                queryParam.setType(hbmQueryParam.getType());
            }
        }
        return query;
    }
    
    private void transferNamedNativeQueries() {
        if (this.hbmXmlMapping.getSqlQuery().isEmpty()) {
            return;
        }
        JaxbLogger.JAXB_LOGGER.tracef("Starting transformation of (named) query mappings in `{}`", this.origin);
        for (final JaxbHbmNamedNativeQueryType hbmQuery : this.hbmXmlMapping.getSqlQuery()) {
            this.ormRoot.getNamedNativeQueries().add(this.transformNamedNativeQuery(hbmQuery, hbmQuery.getName()));
        }
    }
    
    private JaxbNamedNativeQuery transformNamedNativeQuery(final JaxbHbmNamedNativeQueryType hbmQuery, final String queryName) {
        JaxbLogger.JAXB_LOGGER.debugf("Starting transformation of (named) query mapping `{}` in `{}`", queryName, this.origin);
        final String implicitResultSetMappingName = queryName + "-implicitResultSetMapping";
        final JaxbNamedNativeQuery query = new JaxbNamedNativeQuery();
        query.setName(queryName);
        query.setCacheable(hbmQuery.isCacheable());
        query.setCacheMode(hbmQuery.getCacheMode());
        query.setCacheRegion(hbmQuery.getCacheRegion());
        query.setComment(hbmQuery.getComment());
        query.setFetchSize(hbmQuery.getFetchSize());
        query.setFlushMode(hbmQuery.getFlushMode());
        query.setFetchSize(hbmQuery.getFetchSize());
        query.setReadOnly(hbmQuery.isReadOnly());
        query.setTimeout(hbmQuery.getTimeout());
        JaxbSqlResultSetMapping implicitResultSetMapping = null;
        for (final Object content : hbmQuery.getContent()) {
            if (content instanceof String) {
                String s = (String)content;
                s = s.trim();
                query.setQuery(s);
            }
            else {
                if (!(content instanceof JAXBElement)) {
                    continue;
                }
                final Object element = ((JAXBElement)content).getValue();
                if (element instanceof JaxbHbmQueryParamType) {
                    final JaxbHbmQueryParamType hbmQueryParam = (JaxbHbmQueryParamType)element;
                    final JaxbQueryParamType queryParam = new JaxbQueryParamType();
                    queryParam.setName(hbmQueryParam.getName());
                    queryParam.setType(hbmQueryParam.getType());
                    query.getQueryParam().add(queryParam);
                }
                else if (element instanceof JaxbHbmNativeQueryScalarReturnType) {
                    if (implicitResultSetMapping == null) {
                        implicitResultSetMapping = new JaxbSqlResultSetMapping();
                        implicitResultSetMapping.setName(implicitResultSetMappingName);
                        implicitResultSetMapping.setDescription(String.format(Locale.ROOT, "ResultSet mapping implicitly created for named native query `%s` during hbm.xml transformation", queryName));
                        this.ormRoot.getSqlResultSetMappings().add(implicitResultSetMapping);
                    }
                    implicitResultSetMapping.getColumnResult().add(this.transferScalarReturnElement(implicitResultSetMappingName, (JaxbHbmNativeQueryScalarReturnType)element));
                }
                else if (element instanceof JaxbHbmNativeQueryReturnType) {
                    if (implicitResultSetMapping == null) {
                        implicitResultSetMapping = new JaxbSqlResultSetMapping();
                        implicitResultSetMapping.setName(implicitResultSetMappingName);
                        implicitResultSetMapping.setDescription(String.format(Locale.ROOT, "ResultSet mapping implicitly created for named native query `%s` during hbm.xml transformation", queryName));
                        this.ormRoot.getSqlResultSetMappings().add(implicitResultSetMapping);
                    }
                    implicitResultSetMapping.getEntityResult().add(this.transferEntityReturnElement(implicitResultSetMappingName, (JaxbHbmNativeQueryReturnType)element));
                }
                else if (element instanceof JaxbHbmNativeQueryCollectionLoadReturnType) {
                    this.handleUnsupportedContent(String.format("Named native query [name=%s] contained a <collection-load/> element, which is not supported for transformation", queryName));
                }
                else if (element instanceof JaxbHbmNativeQueryJoinReturnType) {
                    this.handleUnsupportedContent(String.format("Named native query [name=%s] contained a <return-join/> element, which is not supported for transformation", queryName));
                }
                else if (element instanceof JaxbHbmSynchronizeType) {
                    final JaxbHbmSynchronizeType hbmSynchronize = (JaxbHbmSynchronizeType)element;
                    final JaxbSynchronizedTable synchronize = new JaxbSynchronizedTable();
                    synchronize.setTable(hbmSynchronize.getTable());
                    query.getSynchronizations().add(synchronize);
                }
                else {
                    this.handleUnsupportedContent(String.format("Named native query [name=%s] contained an unexpected element type", queryName));
                }
            }
        }
        return query;
    }
    
    private void transferDatabaseObjects() {
        if (this.hbmXmlMapping.getDatabaseObject().isEmpty()) {
            return;
        }
        JaxbLogger.JAXB_LOGGER.tracef("Starting transformation of database-object mappings in `{}`", this.origin);
        for (final JaxbHbmAuxiliaryDatabaseObjectType hbmDatabaseObject : this.hbmXmlMapping.getDatabaseObject()) {
            final JaxbDatabaseObject databaseObject = new JaxbDatabaseObject();
            this.ormRoot.getDatabaseObjects().add(databaseObject);
            databaseObject.setCreate(hbmDatabaseObject.getCreate());
            databaseObject.setDrop(hbmDatabaseObject.getDrop());
            if (!hbmDatabaseObject.getDialectScope().isEmpty()) {
                hbmDatabaseObject.getDialectScope().forEach(hbmScope -> {
                    final JaxbDatabaseObjectScope scope = new JaxbDatabaseObjectScope();
                    databaseObject.getDialectScopes().add(scope);
                    scope.setName(hbmScope.getName());
                });
            }
        }
    }
    
    private void transferEntities() {
        for (final JaxbHbmRootEntityType hbmClass : this.hbmXmlMapping.getClazz()) {
            final JaxbEntity entity = new JaxbEntity();
            this.ormRoot.getEntities().add(entity);
            this.transferRootEntity(hbmClass, entity);
        }
        for (final JaxbHbmDiscriminatorSubclassEntityType hbmSubclass : this.hbmXmlMapping.getSubclass()) {
            final JaxbEntity entity = new JaxbEntity();
            this.ormRoot.getEntities().add(entity);
            this.transferDiscriminatorSubclass(hbmSubclass, entity);
        }
        for (final JaxbHbmJoinedSubclassEntityType hbmSubclass2 : this.hbmXmlMapping.getJoinedSubclass()) {
            final JaxbEntity entity = new JaxbEntity();
            this.ormRoot.getEntities().add(entity);
            this.transferJoinedSubclass(hbmSubclass2, entity);
        }
        for (final JaxbHbmUnionSubclassEntityType hbmSubclass3 : this.hbmXmlMapping.getUnionSubclass()) {
            final JaxbEntity entity = new JaxbEntity();
            this.ormRoot.getEntities().add(entity);
            this.transferUnionSubclass(hbmSubclass3, entity);
        }
    }
    
    private String extractEntityName(final EntityInfo entityInfo) {
        if (entityInfo.getEntityName() != null) {
            return entityInfo.getEntityName();
        }
        return entityInfo.getName();
    }
    
    private void transferRootEntity(final JaxbHbmRootEntityType hbmClass, final JaxbEntity entity) {
        HbmTransformationLogging.TRANSFORMATION_LOGGER.debugf("Starting transformation of root entity `%s` - `%s`", this.extractEntityName(hbmClass), this.origin);
        this.transferBaseEntityInformation(hbmClass, entity);
        entity.setMutable(hbmClass.isMutable());
        if (hbmClass.getTable() != null) {
            entity.setTable(new JaxbTable());
            Objects.requireNonNull(hbmClass);
            final Supplier<String> source = hbmClass::getTable;
            final JaxbTable table = entity.getTable();
            Objects.requireNonNull(table);
            this.transfer(source, table::setName);
            Objects.requireNonNull(hbmClass);
            final Supplier<String> source2 = hbmClass::getCatalog;
            final JaxbTable table2 = entity.getTable();
            Objects.requireNonNull(table2);
            this.transfer(source2, table2::setCatalog);
            Objects.requireNonNull(hbmClass);
            final Supplier<String> source3 = hbmClass::getSchema;
            final JaxbTable table3 = entity.getTable();
            Objects.requireNonNull(table3);
            this.transfer(source3, table3::setSchema);
            Objects.requireNonNull(hbmClass);
            final Supplier<String> source4 = hbmClass::getComment;
            final JaxbTable table4 = entity.getTable();
            Objects.requireNonNull(table4);
            this.transfer(source4, table4::setComment);
            Objects.requireNonNull(hbmClass);
            final Supplier<String> source5 = hbmClass::getCheck;
            final JaxbTable table5 = entity.getTable();
            Objects.requireNonNull(table5);
            this.transfer(source5, table5::setCheck);
        }
        else {
            Objects.requireNonNull(hbmClass);
            final Supplier<String> source6 = hbmClass::getSubselect;
            Objects.requireNonNull(entity);
            this.transfer(source6, entity::setTableExpression);
        }
        for (final JaxbHbmSynchronizeType hbmSync : hbmClass.getSynchronize()) {
            final JaxbSynchronizedTable sync = new JaxbSynchronizedTable();
            sync.setTable(hbmSync.getTable());
            entity.getSynchronize().add(sync);
        }
        if (hbmClass.getLoader() != null) {
            entity.setLoader(new JaxbCustomLoader());
            entity.getLoader().setQueryRef(hbmClass.getLoader().getQueryRef());
        }
        if (hbmClass.getSqlInsert() != null) {
            entity.setSqlInsert(new JaxbCustomSql());
            entity.getSqlInsert().setValue(hbmClass.getSqlInsert().getValue());
            entity.getSqlInsert().setCheck(hbmClass.getSqlInsert().getCheck());
            entity.getSqlInsert().setValue(hbmClass.getSqlInsert().getValue());
        }
        if (hbmClass.getSqlUpdate() != null) {
            entity.setSqlUpdate(new JaxbCustomSql());
            entity.getSqlUpdate().setValue(hbmClass.getSqlUpdate().getValue());
            entity.getSqlUpdate().setCheck(hbmClass.getSqlUpdate().getCheck());
            entity.getSqlUpdate().setValue(hbmClass.getSqlUpdate().getValue());
        }
        if (hbmClass.getSqlDelete() != null) {
            entity.setSqlDelete(new JaxbCustomSql());
            entity.getSqlDelete().setValue(hbmClass.getSqlDelete().getValue());
            entity.getSqlDelete().setCheck(hbmClass.getSqlDelete().getCheck());
            entity.getSqlDelete().setValue(hbmClass.getSqlDelete().getValue());
        }
        entity.setRowid(hbmClass.getRowid());
        entity.setWhere(hbmClass.getWhere());
        if (hbmClass.getTuplizer().isEmpty()) {
            entity.setOptimisticLock(hbmClass.getOptimisticLock());
            entity.setDiscriminatorValue(hbmClass.getDiscriminatorValue());
            entity.setPolymorphism(this.convert(hbmClass.getPolymorphism()));
            this.transferDiscriminator(hbmClass, entity);
            this.transferAttributes(hbmClass, entity);
            if (hbmClass.getCache() != null) {
                this.transformEntityCaching(hbmClass, entity);
            }
            for (JaxbHbmNamedQueryType hbmQuery : hbmClass.getQuery()) {
                entity.getNamedQuery().add(this.transformNamedQuery(hbmQuery, entity.getName() + "." + hbmQuery.getName()));
            }
            for (JaxbHbmNamedNativeQueryType hbmQuery2 : hbmClass.getSqlQuery()) {
                entity.getNamedNativeQuery().add(this.transformNamedNativeQuery(hbmQuery2, entity.getName() + "." + hbmQuery2.getName()));
            }
            for (final JaxbHbmFilterType hbmFilter : hbmClass.getFilter()) {
                entity.getFilter().add(this.convert(hbmFilter));
            }
            for (final JaxbHbmFetchProfileType hbmFetchProfile : hbmClass.getFetchProfile()) {
                entity.getFetchProfile().add(this.transferFetchProfile(hbmFetchProfile));
            }
            for (final JaxbHbmJoinedSubclassEntityType hbmSubclass : hbmClass.getJoinedSubclass()) {
                entity.setInheritance(new JaxbInheritance());
                entity.getInheritance().setStrategy(InheritanceType.JOINED);
                final JaxbEntity subclassEntity = new JaxbEntity();
                this.ormRoot.getEntities().add(subclassEntity);
                this.transferJoinedSubclass(hbmSubclass, subclassEntity);
            }
            for (final JaxbHbmUnionSubclassEntityType hbmSubclass2 : hbmClass.getUnionSubclass()) {
                entity.setInheritance(new JaxbInheritance());
                entity.getInheritance().setStrategy(InheritanceType.TABLE_PER_CLASS);
                final JaxbEntity subclassEntity = new JaxbEntity();
                this.ormRoot.getEntities().add(subclassEntity);
                this.transferUnionSubclass(hbmSubclass2, subclassEntity);
            }
            for (final JaxbHbmDiscriminatorSubclassEntityType hbmSubclass3 : hbmClass.getSubclass()) {
                final JaxbEntity subclassEntity = new JaxbEntity();
                this.ormRoot.getEntities().add(subclassEntity);
                this.transferDiscriminatorSubclass(hbmSubclass3, subclassEntity);
            }
            for (JaxbHbmNamedQueryType hbmQuery : hbmClass.getQuery()) {
                final String name = hbmClass.getName() + "." + hbmQuery.getName();
                this.ormRoot.getNamedQueries().add(this.transformNamedQuery(hbmQuery, name));
            }
            for (JaxbHbmNamedNativeQueryType hbmQuery2 : hbmClass.getSqlQuery()) {
                final String name = hbmClass.getName() + "." + hbmQuery2.getName();
                this.ormRoot.getNamedNativeQueries().add(this.transformNamedNativeQuery(hbmQuery2, name));
            }
            return;
        }
        if (this.options.unsupportedFeatureHandling() == UnsupportedFeatureHandling.ERROR) {
            throw new MappingException("HBM transformation: Tuplizer not supported", this.origin);
        }
        HbmTransformationLogging.TRANSFORMATION_LOGGER.logf((this.options.unsupportedFeatureHandling() == UnsupportedFeatureHandling.WARN) ? Logger.Level.WARN : Logger.Level.DEBUG, "Transformation of <tuplizer/> is not supported - `%s`", this.origin);
    }
    
    private void transformEntityCaching(final JaxbHbmRootEntityType hbmClass, final JaxbEntity entity) {
        entity.setCaching(new JaxbCaching());
        entity.getCaching().setRegion(hbmClass.getCache().getRegion());
        entity.getCaching().setAccess(hbmClass.getCache().getUsage());
        entity.getCaching().setInclude(this.convert(hbmClass.getCache().getInclude()));
    }
    
    private JaxbCacheInclusionType convert(final JaxbHbmCacheInclusionEnum hbmInclusion) {
        if (hbmInclusion == null) {
            return null;
        }
        if (hbmInclusion == JaxbHbmCacheInclusionEnum.NON_LAZY) {
            return JaxbCacheInclusionType.NON_LAZY;
        }
        if (hbmInclusion == JaxbHbmCacheInclusionEnum.ALL) {
            return JaxbCacheInclusionType.ALL;
        }
        throw new IllegalArgumentException("Unrecognized cache-inclusions value : " + hbmInclusion);
    }
    
    private PolymorphismType convert(final JaxbHbmPolymorphismEnum polymorphism) {
        if (polymorphism == null) {
            return null;
        }
        return (polymorphism == JaxbHbmPolymorphismEnum.EXPLICIT) ? PolymorphismType.EXPLICIT : PolymorphismType.IMPLICIT;
    }
    
    private void transferBaseEntityInformation(final JaxbHbmEntityBaseDefinition hbmClass, final JaxbEntity entity) {
        entity.setMetadataComplete(true);
        Objects.requireNonNull(hbmClass);
        final Supplier<String> source = hbmClass::getEntityName;
        Objects.requireNonNull(entity);
        this.transfer(source, entity::setName);
        Objects.requireNonNull(hbmClass);
        final Supplier<String> source2 = hbmClass::getName;
        Objects.requireNonNull(entity);
        this.transfer(source2, entity::setClazz);
        if (hbmClass instanceof Discriminatable) {
            final Discriminatable obj;
            final Discriminatable discriminatable = obj = (Discriminatable)hbmClass;
            Objects.requireNonNull(obj);
            final Supplier<String> source3 = obj::getDiscriminatorValue;
            Objects.requireNonNull(entity);
            this.transfer(source3, entity::setDiscriminatorValue);
        }
        if (hbmClass.isAbstract() != null) {
            this.handleUnsupported("Transformation of abstract entity mappings is not supported : `%s` - `%s`", this.extractEntityName(hbmClass), this.origin);
            return;
        }
        if (hbmClass.getPersister() != null) {
            this.handleUnsupported("Transforming <persister/> mappings not supported - `%s` in `%s`", entity.getName(), this.origin);
            return;
        }
        Objects.requireNonNull(hbmClass);
        final Supplier<Boolean> source4 = hbmClass::isLazy;
        Objects.requireNonNull(entity);
        this.transfer(source4, entity::setLazy);
        Objects.requireNonNull(hbmClass);
        final Supplier<String> source5 = hbmClass::getProxy;
        Objects.requireNonNull(entity);
        this.transfer(source5, entity::setProxy);
        Objects.requireNonNull(hbmClass);
        final Supplier<Integer> source6 = hbmClass::getBatchSize;
        Objects.requireNonNull(entity);
        this.transfer(source6, entity::setBatchSize);
        Objects.requireNonNull(hbmClass);
        final Supplier<Boolean> source7 = hbmClass::isDynamicInsert;
        Objects.requireNonNull(entity);
        this.transfer(source7, entity::setDynamicInsert);
        Objects.requireNonNull(hbmClass);
        final Supplier<Boolean> source8 = hbmClass::isDynamicUpdate;
        Objects.requireNonNull(entity);
        this.transfer(source8, entity::setDynamicUpdate);
        Objects.requireNonNull(hbmClass);
        final Supplier<Boolean> source9 = hbmClass::isSelectBeforeUpdate;
        Objects.requireNonNull(entity);
        this.transfer(source9, entity::setSelectBeforeUpdate);
        this.transferToolingHints(hbmClass);
        this.transferResultSetMappings(entity.getName(), hbmClass);
    }
    
    private void transferResultSetMappings(final String namePrefix, final ResultSetMappingContainer container) {
        final List<JaxbHbmResultSetMappingType> resultSetMappings = container.getResultset();
        resultSetMappings.forEach(hbmMapping -> {
            final JaxbSqlResultSetMapping mapping = this.transformResultSetMapping(namePrefix, hbmMapping);
            this.ormRoot.getSqlResultSetMappings().add(mapping);
        });
    }
    
    private void transferToolingHints(final ToolingHintContainer container) {
        if (CollectionHelper.isNotEmpty(container.getToolingHints())) {
            this.handleUnsupported("Transformation of <meta/> (tooling hint) is not supported - `%s`", this.origin);
        }
    }
    
    private void transferDiscriminatorSubclass(final JaxbHbmDiscriminatorSubclassEntityType hbmSubclass, final JaxbEntity subclassEntity) {
        HbmTransformationLogging.TRANSFORMATION_LOGGER.debugf("Starting transformation of subclass entity `%` - `%s`", this.extractEntityName(hbmSubclass), this.origin);
        this.transferBaseEntityInformation(hbmSubclass, subclassEntity);
        this.transferEntityElementAttributes(hbmSubclass, subclassEntity);
    }
    
    private void transferJoinedSubclass(final JaxbHbmJoinedSubclassEntityType hbmSubclass, final JaxbEntity subclassEntity) {
        HbmTransformationLogging.TRANSFORMATION_LOGGER.debugf("Starting transformation of joined-subclass entity `%` - `%s`", this.extractEntityName(hbmSubclass), this.origin);
        this.transferBaseEntityInformation(hbmSubclass, subclassEntity);
        this.transferEntityElementAttributes(hbmSubclass, subclassEntity);
        subclassEntity.setTable(new JaxbTable());
        subclassEntity.getTable().setCatalog(hbmSubclass.getCatalog());
        subclassEntity.getTable().setSchema(hbmSubclass.getSchema());
        subclassEntity.getTable().setName(hbmSubclass.getTable());
        subclassEntity.getTable().setComment(hbmSubclass.getComment());
        subclassEntity.getTable().setCheck(hbmSubclass.getCheck());
        if (hbmSubclass.getKey() != null) {
            final JaxbPrimaryKeyJoinColumn joinColumn = new JaxbPrimaryKeyJoinColumn();
            joinColumn.setName(hbmSubclass.getKey().getColumnAttribute());
            subclassEntity.getPrimaryKeyJoinColumn().add(joinColumn);
        }
        if (!hbmSubclass.getJoinedSubclass().isEmpty()) {
            subclassEntity.setInheritance(new JaxbInheritance());
            subclassEntity.getInheritance().setStrategy(InheritanceType.JOINED);
            for (final JaxbHbmJoinedSubclassEntityType nestedHbmSubclass : hbmSubclass.getJoinedSubclass()) {
                final JaxbEntity nestedSubclassEntity = new JaxbEntity();
                this.ormRoot.getEntities().add(nestedSubclassEntity);
                this.transferJoinedSubclass(nestedHbmSubclass, nestedSubclassEntity);
            }
        }
    }
    
    private void transferColumnsAndFormulas(final ColumnAndFormulaSource source, final ColumnAndFormulaTarget target, final ColumnDefaults columnDefaults, final String tableName) {
        if (StringHelper.isNotEmpty(source.getFormulaAttribute())) {
            target.addFormula(source.getFormulaAttribute());
        }
        else if (StringHelper.isNotEmpty(source.getColumnAttribute())) {
            final TargetColumnAdapter column = target.makeColumnAdapter(columnDefaults);
            column.setName(source.getColumnAttribute());
            column.setTable(tableName);
            target.addColumn(column);
        }
        else {
            for (final Serializable columnOrFormula : source.getColumnOrFormula()) {
                if (columnOrFormula instanceof String) {
                    target.addFormula((String)columnOrFormula);
                }
                else {
                    final JaxbHbmColumnType hbmColumn = (JaxbHbmColumnType)columnOrFormula;
                    final TargetColumnAdapter column2 = target.makeColumnAdapter(columnDefaults);
                    column2.setTable(tableName);
                    this.transferColumn(source.wrap(hbmColumn), column2);
                    target.addColumn(column2);
                }
            }
        }
    }
    
    private void transferColumn(final SourceColumnAdapter source, final TargetColumnAdapter target) {
        target.setName(source.getName());
        target.setNullable(this.invert(source.isNotNull()));
        target.setUnique(source.isUnique());
        target.setLength(source.getLength());
        target.setScale(source.getScale());
        target.setPrecision(source.getPrecision());
        target.setComment(source.getComment());
        target.setCheck(source.getCheck());
        target.setDefault(source.getDefault());
        target.setColumnDefinition(source.getSqlType());
        target.setRead(source.getRead());
        target.setWrite(source.getWrite());
    }
    
    private void transferColumn(final SourceColumnAdapter source, final TargetColumnAdapter target, final String tableName, final ColumnDefaults columnDefaults) {
        target.setName(source.getName());
        target.setTable(tableName);
        target.setNullable(this.invert(source.isNotNull(), columnDefaults.isNullable()));
        if (source.getLength() != null) {
            target.setLength(source.getLength());
        }
        else {
            target.setLength(columnDefaults.getLength());
        }
        if (source.getScale() != null) {
            target.setScale(source.getScale());
        }
        else {
            target.setScale(columnDefaults.getScale());
        }
        if (source.getPrecision() != null) {
            target.setPrecision(source.getPrecision());
        }
        else {
            target.setPrecision(columnDefaults.getPrecision());
        }
        if (source.isUnique() != null) {
            target.setUnique(source.isUnique());
        }
        else {
            target.setUnique(columnDefaults.isUnique());
        }
        target.setInsertable(columnDefaults.isInsertable());
        target.setUpdatable(columnDefaults.isUpdateable());
        target.setComment(source.getComment());
        target.setCheck(source.getCheck());
        target.setDefault(source.getDefault());
        target.setColumnDefinition(source.getSqlType());
        target.setRead(source.getRead());
        target.setWrite(source.getWrite());
    }
    
    private void transferDiscriminator(final JaxbHbmRootEntityType hbmClass, final JaxbEntity entity) {
        if (hbmClass.getDiscriminator() == null) {
            return;
        }
        if (StringHelper.isNotEmpty(hbmClass.getDiscriminator().getColumnAttribute())) {
            entity.setDiscriminatorColumn(new JaxbDiscriminatorColumn());
            entity.getDiscriminatorColumn().setName(hbmClass.getDiscriminator().getColumnAttribute());
        }
        else if (StringHelper.isEmpty(hbmClass.getDiscriminator().getFormulaAttribute())) {
            entity.setDiscriminatorFormula(hbmClass.getDiscriminator().getFormulaAttribute());
        }
        else if (StringHelper.isEmpty(hbmClass.getDiscriminator().getFormula())) {
            entity.setDiscriminatorFormula(hbmClass.getDiscriminator().getFormulaAttribute().trim());
        }
        else {
            entity.setDiscriminatorColumn(new JaxbDiscriminatorColumn());
            entity.getDiscriminatorColumn().setName(hbmClass.getDiscriminator().getColumn().getName());
            entity.getDiscriminatorColumn().setColumnDefinition(hbmClass.getDiscriminator().getColumn().getSqlType());
            entity.getDiscriminatorColumn().setLength(hbmClass.getDiscriminator().getColumn().getLength());
            entity.getDiscriminatorColumn().setForceSelection(hbmClass.getDiscriminator().isForce());
        }
    }
    
    private void transferAttributes(final JaxbHbmRootEntityType source, final JaxbEntity target) {
        this.transferEntityElementAttributes(source, target);
        this.transferIdentifier(source, target);
        this.transferNaturalIdentifiers(source, target);
        this.transferVersion(source, target);
        this.transferTimestamp(source, target);
        this.transferJoins(source, target);
    }
    
    private void transferEntityElementAttributes(final EntityInfo hbmClass, final JaxbEntity entity) {
        entity.setAttributes(new JaxbAttributes());
        this.transferAttributes(hbmClass.getAttributes(), entity.getAttributes());
    }
    
    private void transferAttributes(final List hbmAttributeMappings, final AttributesContainer attributes) {
        for (final Object hbmAttributeMapping : hbmAttributeMappings) {
            if (hbmAttributeMapping instanceof JaxbHbmBasicAttributeType) {
                final JaxbHbmBasicAttributeType basic = (JaxbHbmBasicAttributeType)hbmAttributeMapping;
                attributes.getBasicAttributes().add(this.transformBasicAttribute(basic));
            }
            else if (hbmAttributeMapping instanceof JaxbHbmCompositeAttributeType) {
                final JaxbHbmCompositeAttributeType hbmComponent = (JaxbHbmCompositeAttributeType)hbmAttributeMapping;
                this.ormRoot.getEmbeddables().add(this.convertEmbeddable(hbmComponent));
                attributes.getEmbeddedAttributes().add(this.transformEmbedded(hbmComponent));
            }
            else if (hbmAttributeMapping instanceof JaxbHbmPropertiesType) {
                final JaxbHbmPropertiesType hbmProperties = (JaxbHbmPropertiesType)hbmAttributeMapping;
                this.transferAttributes(hbmProperties.getAttributes(), attributes);
            }
            else if (hbmAttributeMapping instanceof JaxbHbmDynamicComponentType) {
                final String name = ((JaxbHbmDynamicComponentType)hbmAttributeMapping).getName();
                this.handleUnsupported("<dynamic-component/> mappings not supported for transformation [name=%s]", name);
            }
            else if (hbmAttributeMapping instanceof JaxbHbmOneToOneType) {
                final JaxbHbmOneToOneType o2o = (JaxbHbmOneToOneType)hbmAttributeMapping;
                this.transferOneToOne(o2o, attributes);
            }
            else if (hbmAttributeMapping instanceof JaxbHbmManyToOneType) {
                final JaxbHbmManyToOneType m2o = (JaxbHbmManyToOneType)hbmAttributeMapping;
                attributes.getManyToOneAttributes().add(this.transformManyToOne(m2o));
            }
            else if (hbmAttributeMapping instanceof JaxbHbmAnyAssociationType) {
                final JaxbHbmAnyAssociationType any = (JaxbHbmAnyAssociationType)hbmAttributeMapping;
                attributes.getDiscriminatedAssociations().add(this.transformAnyAttribute(any));
            }
            else {
                if (!(hbmAttributeMapping instanceof PluralAttributeInfo)) {
                    continue;
                }
                final PluralAttributeInfo hbmCollection = (PluralAttributeInfo)hbmAttributeMapping;
                if (hbmCollection.getElement() != null || hbmCollection.getCompositeElement() != null) {
                    final CollectionAttribute target = new JaxbElementCollection();
                    if (hbmCollection.getElement() != null) {
                        this.transferElementInfo(hbmCollection, hbmCollection.getElement(), (JaxbElementCollection)target);
                    }
                    else {
                        this.transferElementInfo(hbmCollection, hbmCollection.getCompositeElement(), (JaxbElementCollection)target);
                    }
                    attributes.getElementCollectionAttributes().add((JaxbElementCollection)target);
                }
                else if (hbmCollection.getOneToMany() != null) {
                    final CollectionAttribute target = new JaxbOneToMany();
                    this.transferOneToManyInfo(hbmCollection, hbmCollection.getOneToMany(), (JaxbOneToMany)target);
                    attributes.getOneToManyAttributes().add((JaxbOneToMany)target);
                }
                else if (hbmCollection.getManyToMany() != null) {
                    final CollectionAttribute target = new JaxbManyToMany();
                    this.transferManyToManyInfo(hbmCollection, hbmCollection.getManyToMany(), (JaxbManyToMany)target);
                    attributes.getManyToManyAttributes().add((JaxbManyToMany)target);
                }
                else {
                    if (hbmCollection.getManyToAny() == null) {
                        throw new UnsupportedOperationException("Unexpected node type - " + hbmCollection);
                    }
                    this.handleUnsupported("<many-to-any/> not supported for transformation", new Object[0]);
                }
            }
        }
    }
    
    private JaxbBasic transformBasicAttribute(final JaxbHbmBasicAttributeType hbmProp) {
        final JaxbBasic basic = new JaxbBasic();
        this.transferBasicAttribute(hbmProp, basic);
        return basic;
    }
    
    private void transferBasicAttribute(final JaxbHbmBasicAttributeType hbmProp, final JaxbBasic basic) {
        basic.setName(hbmProp.getName());
        basic.setOptional(hbmProp.isNotNull() == null || !hbmProp.isNotNull());
        basic.setFetch(FetchType.EAGER);
        basic.setAttributeAccessor(hbmProp.getAccess());
        basic.setOptimisticLock(hbmProp.isOptimisticLock());
        this.transferColumnsAndFormulas(new ColumnAndFormulaSource() {
            @Override
            public String getColumnAttribute() {
                return hbmProp.getColumnAttribute();
            }
            
            @Override
            public String getFormulaAttribute() {
                return hbmProp.getFormulaAttribute();
            }
            
            @Override
            public List<Serializable> getColumnOrFormula() {
                return hbmProp.getColumnOrFormula();
            }
            
            @Override
            public SourceColumnAdapter wrap(final Serializable column) {
                return new SourceColumnAdapterJaxbHbmColumnType((JaxbHbmColumnType)column);
            }
        }, new ColumnAndFormulaTarget() {
            @Override
            public TargetColumnAdapter makeColumnAdapter(final ColumnDefaults columnDefaults) {
                return new TargetColumnAdapterJaxbColumn(columnDefaults);
            }
            
            @Override
            public void addColumn(final TargetColumnAdapter column) {
                basic.setColumn(((TargetColumnAdapterJaxbColumn)column).getTargetColumn());
            }
            
            @Override
            public void addFormula(final String formula) {
                basic.setFormula(formula);
            }
        }, new ColumnDefaults() {
            @Override
            public Boolean isNullable() {
                return HbmXmlTransformer.this.invert(hbmProp.isNotNull());
            }
            
            @Override
            public Integer getLength() {
                return hbmProp.getLength();
            }
            
            @Override
            public Integer getScale() {
                return StringHelper.isNotEmpty(hbmProp.getScale()) ? Integer.valueOf(Integer.parseInt(hbmProp.getScale())) : null;
            }
            
            @Override
            public Integer getPrecision() {
                return StringHelper.isNotEmpty(hbmProp.getPrecision()) ? Integer.valueOf(Integer.parseInt(hbmProp.getPrecision())) : null;
            }
            
            @Override
            public Boolean isUnique() {
                return hbmProp.isUnique();
            }
            
            @Override
            public Boolean isInsertable() {
                return hbmProp.isInsert();
            }
            
            @Override
            public Boolean isUpdateable() {
                return hbmProp.isUpdate();
            }
        }, null);
    }
    
    private JaxbEmbeddable convertEmbeddable(final JaxbHbmCompositeAttributeType hbmComponent) {
        final JaxbEmbeddable embeddable = new JaxbEmbeddable();
        embeddable.setMetadataComplete(true);
        embeddable.setClazz(this.determineEmbeddableName(hbmComponent));
        embeddable.setAttributes(new JaxbEmbeddableAttributes());
        this.transferAttributes(hbmComponent.getAttributes(), embeddable.getAttributes());
        return embeddable;
    }
    
    private String determineEmbeddableName(final JaxbHbmCompositeAttributeType hbmComponent) {
        if (StringHelper.isNotEmpty(hbmComponent.getClazz())) {
            return hbmComponent.getClazz();
        }
        return hbmComponent.getName() + "_" + this.counter++;
    }
    
    private String determineEmbeddableName(final JaxbHbmCompositeCollectionElementType hbmComponent, final PluralAttributeInfo hbmCollection) {
        if (StringHelper.isNotEmpty(hbmComponent.getClazz())) {
            return hbmComponent.getClazz();
        }
        return hbmCollection.getName() + "_" + this.counter++;
    }
    
    private JaxbEmbedded transformEmbedded(final JaxbHbmCompositeAttributeType hbmComponent) {
        final JaxbEmbedded embedded = new JaxbEmbedded();
        embedded.setName(hbmComponent.getName());
        embedded.setAttributeAccessor(hbmComponent.getAccess());
        return embedded;
    }
    
    private void transferOneToOne(final JaxbHbmOneToOneType hbmOneToOne, final AttributesContainer attributes) {
        if (!hbmOneToOne.getFormula().isEmpty() || !StringHelper.isEmpty(hbmOneToOne.getFormulaAttribute())) {
            this.handleUnsupported("Transformation of formulas within one-to-ones are not supported - `%s`", this.origin);
            return;
        }
        final JaxbOneToOne oneToOne = new JaxbOneToOne();
        oneToOne.setAttributeAccessor(hbmOneToOne.getAccess());
        oneToOne.setCascade(this.convertCascadeType(hbmOneToOne.getCascade()));
        oneToOne.setOrphanRemoval(this.isOrphanRemoval(hbmOneToOne.getCascade()));
        oneToOne.setForeignKey(new JaxbForeignKey());
        oneToOne.getForeignKey().setName(hbmOneToOne.getForeignKey());
        if (!StringHelper.isEmpty(hbmOneToOne.getPropertyRef())) {
            final JaxbJoinColumn joinColumn = new JaxbJoinColumn();
            joinColumn.setReferencedColumnName(hbmOneToOne.getPropertyRef());
            oneToOne.getJoinColumn().add(joinColumn);
        }
        oneToOne.setName(hbmOneToOne.getName());
        if (StringHelper.isNotEmpty(hbmOneToOne.getEntityName())) {
            oneToOne.setTargetEntity(hbmOneToOne.getEntityName());
        }
        else {
            oneToOne.setTargetEntity(hbmOneToOne.getClazz());
        }
        this.transferFetchable(hbmOneToOne.getLazy(), hbmOneToOne.getFetch(), hbmOneToOne.getOuterJoin(), hbmOneToOne.isConstrained(), oneToOne);
        attributes.getOneToOneAttributes().add(oneToOne);
    }
    
    private JaxbManyToOne transformManyToOne(final JaxbHbmManyToOneType hbmNode) {
        if (hbmNode.getNotFound() != JaxbHbmNotFoundEnum.EXCEPTION) {
            this.handleUnsupported("`not-found` not supported for transformation", new Object[0]);
        }
        final JaxbManyToOne m2o = new JaxbManyToOne();
        m2o.setAttributeAccessor(hbmNode.getAccess());
        m2o.setCascade(this.convertCascadeType(hbmNode.getCascade()));
        m2o.setForeignKey(new JaxbForeignKey());
        m2o.getForeignKey().setName(hbmNode.getForeignKey());
        this.transferColumnsAndFormulas(new ColumnAndFormulaSource() {
            @Override
            public String getColumnAttribute() {
                return hbmNode.getColumnAttribute();
            }
            
            @Override
            public String getFormulaAttribute() {
                return hbmNode.getFormulaAttribute();
            }
            
            @Override
            public List<Serializable> getColumnOrFormula() {
                return hbmNode.getColumnOrFormula();
            }
            
            @Override
            public SourceColumnAdapter wrap(final Serializable column) {
                return new SourceColumnAdapterJaxbHbmColumnType((JaxbHbmColumnType)column);
            }
        }, new ColumnAndFormulaTarget() {
            @Override
            public TargetColumnAdapter makeColumnAdapter(final ColumnDefaults columnDefaults) {
                return new TargetColumnAdapterJaxbJoinColumn(columnDefaults);
            }
            
            @Override
            public void addColumn(final TargetColumnAdapter column) {
                m2o.getJoinColumn().add(((TargetColumnAdapterJaxbJoinColumn)column).getTargetColumn());
            }
            
            @Override
            public void addFormula(final String formula) {
                HbmXmlTransformer.this.handleUnsupportedContent("<many-to-one/> [name=" + hbmNode.getName() + "] specified formula [" + formula + "] which is not supported for transformation; skipping");
            }
        }, ColumnDefaultsBasicImpl.INSTANCE, null);
        m2o.setName(hbmNode.getName());
        m2o.setOptional(hbmNode.isNotNull() == null || !hbmNode.isNotNull());
        if (StringHelper.isNotEmpty(hbmNode.getEntityName())) {
            m2o.setTargetEntity(hbmNode.getEntityName());
        }
        else {
            m2o.setTargetEntity(hbmNode.getClazz());
        }
        this.transferFetchable(hbmNode.getLazy(), hbmNode.getFetch(), hbmNode.getOuterJoin(), null, m2o);
        return m2o;
    }
    
    private JaxbHbmAnyMapping transformAnyAttribute(final JaxbHbmAnyAssociationType source) {
        final JaxbHbmAnyMapping target = new JaxbHbmAnyMapping();
        target.setName(source.getName());
        target.setAttributeAccessor(source.getAccess());
        target.setOptimisticLock(source.isOptimisticLock());
        target.setDiscriminator(new JaxbHbmAnyDiscriminator());
        source.getMetaValue().forEach(sourceMapping -> {
            final JaxbHbmAnyDiscriminatorValueMapping mapping = new JaxbHbmAnyDiscriminatorValueMapping();
            mapping.setDiscriminatorValue(sourceMapping.getValue());
            mapping.setCorrespondingEntityName(sourceMapping.getClazz());
            target.getDiscriminator().getValueMappings().add(mapping);
            return;
        });
        target.setKey(new JaxbHbmAnyKey());
        return target;
    }
    
    private void transferCollectionTable(final PluralAttributeInfo source, final JaxbElementCollection target) {
        target.setCollectionTable(new JaxbCollectionTable());
        if (StringHelper.isNotEmpty(source.getTable())) {
            target.getCollectionTable().setName(source.getTable());
            target.getCollectionTable().setCatalog(source.getCatalog());
            target.getCollectionTable().setSchema(source.getSchema());
        }
        this.transferColumnsAndFormulas(new ColumnAndFormulaSource() {
            @Override
            public String getColumnAttribute() {
                return source.getKey().getColumnAttribute();
            }
            
            @Override
            public String getFormulaAttribute() {
                return null;
            }
            
            @Override
            public List<Serializable> getColumnOrFormula() {
                return new ArrayList<Serializable>(source.getKey().getColumn());
            }
            
            @Override
            public SourceColumnAdapter wrap(final Serializable column) {
                return new SourceColumnAdapterJaxbHbmColumnType((JaxbHbmColumnType)column);
            }
        }, new ColumnAndFormulaTarget() {
            @Override
            public TargetColumnAdapter makeColumnAdapter(final ColumnDefaults columnDefaults) {
                return new TargetColumnAdapterJaxbJoinColumn(columnDefaults);
            }
            
            @Override
            public void addColumn(final TargetColumnAdapter column) {
            }
            
            @Override
            public void addFormula(final String formula) {
                HbmXmlTransformer.this.handleUnsupportedContent("formula as part of element-collection key is not supported for transformation; skipping");
            }
        }, ColumnDefaultsBasicImpl.INSTANCE, source.getTable());
        if (StringHelper.isNotEmpty(source.getKey().getPropertyRef())) {
            this.handleUnsupportedContent("Foreign-key (<key/>) for persistent collection (name=" + source.getName() + ") specified property-ref which is not supported for transformation; transformed <join-column/> will need manual adjustment of referenced-column-name");
        }
    }
    
    private void transferCollectionBasicInfo(final PluralAttributeInfo source, final CollectionAttribute target) {
        target.setName(source.getName());
        target.setAttributeAccessor(source.getAccess());
        target.setFetchMode(this.convert(source.getFetch()));
        if (source instanceof JaxbHbmSetType) {
            final JaxbHbmSetType set = (JaxbHbmSetType)source;
            target.setSort(set.getSort());
            target.setOrderBy(set.getOrderBy());
        }
        else if (source instanceof JaxbHbmMapType) {
            final JaxbHbmMapType map = (JaxbHbmMapType)source;
            target.setSort(map.getSort());
            target.setOrderBy(map.getOrderBy());
            this.transferMapKey((JaxbHbmMapType)source, target);
        }
        else if (source instanceof JaxbHbmIdBagCollectionType) {
            this.handleUnsupported("collection-id is not supported for transformation", new Object[0]);
        }
        else if (source instanceof JaxbHbmListType) {
            this.transferListIndex(((JaxbHbmListType)source).getIndex(), ((JaxbHbmListType)source).getListIndex(), target);
        }
        else if (source instanceof JaxbHbmArrayType) {
            this.transferListIndex(((JaxbHbmArrayType)source).getIndex(), ((JaxbHbmArrayType)source).getListIndex(), target);
        }
        else if (source instanceof JaxbHbmPrimitiveArrayType) {
            this.transferListIndex(((JaxbHbmPrimitiveArrayType)source).getIndex(), ((JaxbHbmPrimitiveArrayType)source).getListIndex(), target);
        }
    }
    
    private void transferListIndex(final JaxbHbmIndexType index, final JaxbHbmListIndexType listIndex, final CollectionAttribute target) {
        final JaxbOrderColumn orderColumn = new JaxbOrderColumn();
        target.setOrderColumn(orderColumn);
        if (index != null) {
            if (StringHelper.isNotEmpty(index.getColumnAttribute())) {
                orderColumn.setName(index.getColumnAttribute());
            }
            else if (index.getColumn().size() == 1) {
                final JaxbHbmColumnType hbmColumn = index.getColumn().get(0);
                orderColumn.setName(hbmColumn.getName());
                orderColumn.setNullable(this.invert(hbmColumn.isNotNull()));
                orderColumn.setColumnDefinition(hbmColumn.getSqlType());
            }
        }
        else if (listIndex != null) {
            if (StringHelper.isNotEmpty(listIndex.getColumnAttribute())) {
                orderColumn.setName(listIndex.getColumnAttribute());
            }
            else if (listIndex.getColumn() != null) {
                orderColumn.setName(listIndex.getColumn().getName());
                orderColumn.setNullable(this.invert(listIndex.getColumn().isNotNull()));
                orderColumn.setColumnDefinition(listIndex.getColumn().getSqlType());
            }
        }
    }
    
    private void transferMapKey(final JaxbHbmMapType source, final CollectionAttribute target) {
        if (source.getIndex() != null) {
            final JaxbMapKeyColumn mapKey = new JaxbMapKeyColumn();
            mapKey.setName(source.getIndex().getColumnAttribute());
            target.setMapKeyColumn(mapKey);
        }
        else if (source.getMapKey() != null) {
            if (!StringHelper.isEmpty(source.getMapKey().getFormulaAttribute())) {
                this.handleUnsupported("Transformation of formulas within map-keys are not supported - `%s`", this.origin);
                return;
            }
            final JaxbMapKeyColumn mapKey = new JaxbMapKeyColumn();
            mapKey.setName(source.getMapKey().getColumnAttribute());
            target.setMapKeyColumn(mapKey);
        }
    }
    
    private Boolean invert(final Boolean value) {
        return this.invert(value, null);
    }
    
    private Boolean invert(final Boolean value, final Boolean defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        return !value;
    }
    
    private JaxbPluralFetchMode convert(final JaxbHbmFetchStyleWithSubselectEnum fetch) {
        if (fetch != null) {
            switch (fetch) {
                case SELECT: {
                    return JaxbPluralFetchMode.SELECT;
                }
                case JOIN: {
                    return JaxbPluralFetchMode.JOIN;
                }
                case SUBSELECT: {
                    return JaxbPluralFetchMode.SUBSELECT;
                }
            }
        }
        return null;
    }
    
    private void transferElementInfo(final PluralAttributeInfo hbmCollection, final JaxbHbmBasicCollectionElementType element, final JaxbElementCollection target) {
        this.transferCollectionBasicInfo(hbmCollection, target);
        this.transferCollectionTable(hbmCollection, target);
        this.transferColumnsAndFormulas(new ColumnAndFormulaSource() {
            @Override
            public String getColumnAttribute() {
                return element.getColumnAttribute();
            }
            
            @Override
            public String getFormulaAttribute() {
                return element.getFormulaAttribute();
            }
            
            @Override
            public List<Serializable> getColumnOrFormula() {
                return element.getColumnOrFormula();
            }
            
            @Override
            public SourceColumnAdapter wrap(final Serializable column) {
                return new SourceColumnAdapterJaxbHbmColumnType((JaxbHbmColumnType)column);
            }
        }, new ColumnAndFormulaTarget() {
            @Override
            public TargetColumnAdapter makeColumnAdapter(final ColumnDefaults columnDefaults) {
                return new TargetColumnAdapterJaxbColumn(columnDefaults);
            }
            
            @Override
            public void addColumn(final TargetColumnAdapter column) {
                target.setColumn(((TargetColumnAdapterJaxbColumn)column).getTargetColumn());
            }
            
            @Override
            public void addFormula(final String formula) {
                target.setFormula(formula);
            }
        }, ColumnDefaultsBasicImpl.INSTANCE, null);
    }
    
    private void transferElementInfo(final PluralAttributeInfo hbmCollection, final JaxbHbmCompositeCollectionElementType compositeElement, final JaxbElementCollection target) {
        this.transferCollectionBasicInfo(hbmCollection, target);
        this.transferCollectionTable(hbmCollection, target);
        final String embeddableName = this.determineEmbeddableName(compositeElement, hbmCollection);
        target.setTargetClass(embeddableName);
        final JaxbEmbeddable embeddable = new JaxbEmbeddable();
        embeddable.setClazz(embeddableName);
        embeddable.setAttributes(new JaxbEmbeddableAttributes());
        this.transferAttributes(compositeElement.getAttributes(), embeddable.getAttributes());
        this.ormRoot.getEmbeddables().add(embeddable);
    }
    
    private void transferOneToManyInfo(final PluralAttributeInfo hbmAttributeInfo, final JaxbHbmOneToManyCollectionElementType hbmOneToMany, final JaxbOneToMany target) {
        if (StringHelper.isNotEmpty(hbmAttributeInfo.getCollectionType())) {
            this.handleUnsupported("Collection-type is not supported for transformation", new Object[0]);
        }
        if (CollectionHelper.isNotEmpty(hbmAttributeInfo.getFilter())) {
            this.handleUnsupported("Filters are not supported for transformation", new Object[0]);
        }
        if (StringHelper.isNotEmpty(hbmAttributeInfo.getWhere())) {
            this.handleUnsupported("SQL restrictions are not supported for transformation", new Object[0]);
        }
        if (hbmAttributeInfo.getSqlInsert() != null) {
            this.handleUnsupported("<sql-insert/> not supported for transformation", new Object[0]);
        }
        if (hbmAttributeInfo.getSqlUpdate() != null) {
            this.handleUnsupported("<sql-update/> not supported for transformation", new Object[0]);
        }
        if (hbmAttributeInfo.getSqlDelete() != null) {
            this.handleUnsupported("<sql-delete/> not supported for transformation", new Object[0]);
        }
        if (hbmAttributeInfo.getSqlDeleteAll() != null) {
            this.handleUnsupported("<sql-delete-all/> not supported for transformation", new Object[0]);
        }
        if (hbmOneToMany.isEmbedXml() != null) {
            this.handleUnsupported("`embed-xml` not supported for transformation", new Object[0]);
        }
        if (hbmOneToMany.getNode() != null && !hbmOneToMany.getNode().isBlank()) {
            this.handleUnsupported("`node` not supported for transformation", new Object[0]);
        }
        if (hbmOneToMany.getNotFound() != JaxbHbmNotFoundEnum.EXCEPTION) {
            this.handleUnsupported("`not-found` not supported for transformation", new Object[0]);
        }
        this.transferCollectionBasicInfo(hbmAttributeInfo, target);
        target.setTargetEntity(StringHelper.isNotEmpty(hbmOneToMany.getClazz()) ? hbmOneToMany.getClazz() : hbmOneToMany.getEntityName());
        final JaxbHbmKeyType key = hbmAttributeInfo.getKey();
        if (key != null) {
            target.setForeignKey(new JaxbForeignKey());
            if (StringHelper.isNotEmpty(key.getForeignKey())) {
                target.getForeignKey().setName(key.getForeignKey());
            }
        }
        target.setOrphanRemoval(this.isOrphanRemoval(hbmAttributeInfo.getCascade()));
        target.setCascade(this.convertCascadeType(hbmAttributeInfo.getCascade()));
    }
    
    private void transferManyToManyInfo(final PluralAttributeInfo hbmCollection, final JaxbHbmManyToManyCollectionElementType manyToMany, final JaxbManyToMany target) {
        if (StringHelper.isNotEmpty(hbmCollection.getCollectionType())) {
            this.handleUnsupported("Collection-type is not supported for transformation", new Object[0]);
        }
        if (CollectionHelper.isNotEmpty(hbmCollection.getFilter())) {
            this.handleUnsupported("Filters are not supported for transformation", new Object[0]);
        }
        if (StringHelper.isNotEmpty(hbmCollection.getWhere())) {
            this.handleUnsupported("SQL restrictions are not supported for transformation", new Object[0]);
        }
        if (hbmCollection.getSqlInsert() != null) {
            this.handleUnsupported("<sql-insert/> not supported for transformation", new Object[0]);
        }
        if (hbmCollection.getSqlUpdate() != null) {
            this.handleUnsupported("<sql-update/> not supported for transformation", new Object[0]);
        }
        if (hbmCollection.getSqlDelete() != null) {
            this.handleUnsupported("<sql-delete/> not supported for transformation", new Object[0]);
        }
        if (hbmCollection.getSqlDeleteAll() != null) {
            this.handleUnsupported("<sql-delete-all/> not supported for transformation", new Object[0]);
        }
        if (manyToMany.isEmbedXml() != null) {
            this.handleUnsupported("`embed-xml` not supported for transformation", new Object[0]);
        }
        if (StringHelper.isNotEmpty(manyToMany.getNode())) {
            this.handleUnsupported("`node` not supported for transformation", new Object[0]);
        }
        if (manyToMany.getNotFound() != JaxbHbmNotFoundEnum.EXCEPTION) {
            this.handleUnsupported("`not-found` not supported for transformation", new Object[0]);
        }
        this.transferCollectionBasicInfo(hbmCollection, target);
        target.setTargetEntity(StringHelper.isNotEmpty(manyToMany.getClazz()) ? manyToMany.getClazz() : manyToMany.getEntityName());
    }
    
    private void transferIdentifier(final JaxbHbmRootEntityType source, final JaxbEntity target) {
        if (source.getId() != null) {
            target.getAttributes().getId().add(this.convertSimpleId(source.getId()));
        }
        else {
            final JaxbHbmCompositeIdType hbmCompositeId = source.getCompositeId();
            assert hbmCompositeId != null;
            final boolean isAggregate = StringHelper.isNotEmpty(hbmCompositeId.getClazz()) && !hbmCompositeId.isMapped();
            if (isAggregate) {
                target.getAttributes().setEmbeddedId(new JaxbEmbeddedId());
                target.getAttributes().getEmbeddedId().setName(hbmCompositeId.getName());
                target.getAttributes().getEmbeddedId().setAttributeAccessor(hbmCompositeId.getAccess());
                final JaxbEmbeddable embeddable = new JaxbEmbeddable();
                embeddable.setClazz(hbmCompositeId.getClazz());
                embeddable.setAttributes(new JaxbEmbeddableAttributes());
                for (final Object hbmCompositeAttribute : hbmCompositeId.getKeyPropertyOrKeyManyToOne()) {
                    if (hbmCompositeAttribute instanceof JaxbHbmCompositeKeyBasicAttributeType) {
                        final JaxbHbmCompositeKeyBasicAttributeType keyProp = (JaxbHbmCompositeKeyBasicAttributeType)hbmCompositeAttribute;
                        final JaxbBasic basic = new JaxbBasic();
                        basic.setName(keyProp.getName());
                        basic.setAttributeAccessor(keyProp.getAccess());
                        if (StringHelper.isNotEmpty(keyProp.getColumnAttribute())) {
                            final JaxbColumn column = new JaxbColumn();
                            column.setName(keyProp.getColumnAttribute());
                            basic.setColumn(column);
                        }
                        else {
                            for (final JaxbHbmColumnType hbmColumn : keyProp.getColumn()) {
                                final JaxbColumn column2 = new JaxbColumn();
                                this.transferColumn(new SourceColumnAdapterJaxbHbmColumnType(hbmColumn), new TargetColumnAdapterJaxbColumn(column2, ColumnDefaultsInsertableNonUpdateableImpl.INSTANCE));
                                basic.setColumn(column2);
                            }
                        }
                        embeddable.getAttributes().getBasicAttributes().add(basic);
                    }
                    else {
                        final JaxbHbmCompositeKeyManyToOneType keyManyToOne = (JaxbHbmCompositeKeyManyToOneType)hbmCompositeAttribute;
                        final JaxbManyToOne manyToOne = this.transferManyToOneAttribute(keyManyToOne);
                        embeddable.getAttributes().getManyToOneAttributes().add(manyToOne);
                    }
                }
                this.ormRoot.getEmbeddables().add(embeddable);
            }
            else {
                final JaxbIdClass idClass = new JaxbIdClass();
                idClass.setClazz(hbmCompositeId.getClazz());
                target.setIdClass(idClass);
                for (final Object hbmCompositeAttribute : hbmCompositeId.getKeyPropertyOrKeyManyToOne()) {
                    if (hbmCompositeAttribute instanceof JaxbHbmCompositeKeyBasicAttributeType) {
                        final JaxbHbmCompositeKeyBasicAttributeType keyProp = (JaxbHbmCompositeKeyBasicAttributeType)hbmCompositeAttribute;
                        final JaxbId id = new JaxbId();
                        id.setName(keyProp.getName());
                        id.setAttributeAccessor(keyProp.getAccess());
                        if (StringHelper.isNotEmpty(keyProp.getColumnAttribute())) {
                            final JaxbColumn column = new JaxbColumn();
                            column.setName(keyProp.getColumnAttribute());
                            id.setColumn(column);
                        }
                        else if (keyProp.getColumn().size() == 1) {
                            id.setColumn(new JaxbColumn());
                            this.transferColumn(new SourceColumnAdapterJaxbHbmColumnType(keyProp.getColumn().get(0)), new TargetColumnAdapterJaxbColumn(id.getColumn(), ColumnDefaultsInsertableNonUpdateableImpl.INSTANCE));
                        }
                        target.getAttributes().getId().add(id);
                    }
                    else {
                        final JaxbHbmCompositeKeyManyToOneType keyManyToOne = (JaxbHbmCompositeKeyManyToOneType)hbmCompositeAttribute;
                        final JaxbManyToOne manyToOne = this.transferManyToOneAttribute(keyManyToOne);
                        target.getAttributes().getManyToOneAttributes().add(manyToOne);
                    }
                }
            }
        }
    }
    
    private JaxbId convertSimpleId(final JaxbHbmSimpleIdType source) {
        final JaxbId target = new JaxbId();
        target.setName(source.getName());
        target.setAttributeAccessor(source.getAccess());
        target.setUnsavedValue(source.getUnsavedValue());
        if (StringHelper.isNotEmpty(source.getColumnAttribute())) {
            target.setColumn(new JaxbColumn());
            target.getColumn().setName(source.getColumnAttribute());
        }
        else if (source.getColumn() != null && source.getColumn().size() == 1) {
            target.setColumn(new JaxbColumn());
            this.transferColumn(new SourceColumnAdapterJaxbHbmColumnType(source.getColumn().get(0)), new TargetColumnAdapterJaxbColumn(target.getColumn(), ColumnDefaultsInsertableNonUpdateableImpl.INSTANCE));
        }
        return target;
    }
    
    private void transferNaturalIdentifiers(final JaxbHbmRootEntityType source, final JaxbEntity target) {
        if (source.getNaturalId() == null) {
            return;
        }
        final JaxbNaturalId naturalId = new JaxbNaturalId();
        this.transferAttributes(source.getNaturalId().getAttributes(), new AttributesContainer() {
            @Override
            public List<JaxbBasic> getBasicAttributes() {
                return naturalId.getBasic();
            }
            
            @Override
            public List<JaxbEmbedded> getEmbeddedAttributes() {
                return naturalId.getEmbedded();
            }
            
            @Override
            public List<JaxbOneToOne> getOneToOneAttributes() {
                return null;
            }
            
            @Override
            public List<JaxbManyToOne> getManyToOneAttributes() {
                return null;
            }
            
            @Override
            public List<JaxbHbmAnyMapping> getDiscriminatedAssociations() {
                return null;
            }
            
            @Override
            public List<JaxbElementCollection> getElementCollectionAttributes() {
                return null;
            }
            
            @Override
            public List<JaxbOneToMany> getOneToManyAttributes() {
                return null;
            }
            
            @Override
            public List<JaxbManyToMany> getManyToManyAttributes() {
                return null;
            }
            
            @Override
            public List<JaxbHbmManyToAny> getPluralDiscriminatedAssociations() {
                return null;
            }
            
            @Override
            public List<JaxbTransient> getTransients() {
                return null;
            }
        });
        naturalId.setMutable(source.getNaturalId().isMutable());
        target.getAttributes().setNaturalId(naturalId);
    }
    
    private void transferVersion(final JaxbHbmRootEntityType source, final JaxbEntity target) {
        final JaxbHbmVersionAttributeType hbmVersion = source.getVersion();
        if (hbmVersion != null) {
            final JaxbVersion version = new JaxbVersion();
            version.setName(hbmVersion.getName());
            if (StringHelper.isNotEmpty(hbmVersion.getColumnAttribute())) {
                version.setColumn(new JaxbColumn());
                version.getColumn().setName(hbmVersion.getColumnAttribute());
            }
            target.getAttributes().getVersion().add(version);
        }
    }
    
    private void transferTimestamp(final JaxbHbmRootEntityType source, final JaxbEntity target) {
        final JaxbHbmTimestampAttributeType hbmTimestamp = source.getTimestamp();
        if (hbmTimestamp != null) {
            final JaxbVersion version = new JaxbVersion();
            version.setName(hbmTimestamp.getName());
            if (StringHelper.isNotEmpty(hbmTimestamp.getColumnAttribute())) {
                version.setColumn(new JaxbColumn());
                version.getColumn().setName(hbmTimestamp.getColumnAttribute());
            }
            version.setTemporal(TemporalType.TIMESTAMP);
            target.getAttributes().getVersion().add(version);
        }
    }
    
    private void transferJoins(final JaxbHbmRootEntityType source, final JaxbEntity target) {
        for (final JaxbHbmSecondaryTableType hbmJoin : source.getJoin()) {
            if (!hbmJoin.isInverse()) {
                final JaxbSecondaryTable secondaryTable = new JaxbSecondaryTable();
                secondaryTable.setCatalog(hbmJoin.getCatalog());
                secondaryTable.setComment(hbmJoin.getComment());
                secondaryTable.setName(hbmJoin.getTable());
                secondaryTable.setSchema(hbmJoin.getSchema());
                secondaryTable.setOptional(hbmJoin.isOptional());
                if (hbmJoin.getKey() != null) {
                    final JaxbPrimaryKeyJoinColumn joinColumn = new JaxbPrimaryKeyJoinColumn();
                    joinColumn.setName(hbmJoin.getKey().getColumnAttribute());
                    secondaryTable.getPrimaryKeyJoinColumn().add(joinColumn);
                }
                target.getSecondaryTable().add(secondaryTable);
            }
            for (final Serializable attributeMapping : hbmJoin.getAttributes()) {
                if (attributeMapping instanceof JaxbHbmBasicAttributeType) {
                    final JaxbBasic prop = this.transformBasicAttribute((JaxbHbmBasicAttributeType)attributeMapping);
                    if (prop.getColumn() != null) {
                        prop.getColumn().setTable(hbmJoin.getTable());
                    }
                    target.getAttributes().getBasicAttributes().add(prop);
                }
                else {
                    if (attributeMapping instanceof JaxbHbmCompositeAttributeType) {
                        throw new MappingException("transformation of <component/> as part of <join/> (secondary-table) not yet implemented", this.origin);
                    }
                    if (attributeMapping instanceof JaxbHbmManyToOneType) {
                        throw new MappingException("transformation of <many-to-one/> as part of <join/> (secondary-table) not yet implemented", this.origin);
                    }
                    if (attributeMapping instanceof JaxbHbmAnyAssociationType) {
                        throw new MappingException("transformation of <any/> as part of <join/> (secondary-table) not yet implemented", this.origin);
                    }
                    if (!(attributeMapping instanceof JaxbHbmDynamicComponentType)) {
                        continue;
                    }
                    this.handleUnsupportedContent("<dynamic-component/> mappings not supported; skipping");
                }
            }
        }
    }
    
    private JaxbManyToOne transferManyToOneAttribute(final JaxbHbmCompositeKeyManyToOneType hbmM2O) {
        final JaxbManyToOne m2o = new JaxbManyToOne();
        m2o.setId(true);
        m2o.setName(hbmM2O.getName());
        m2o.setAttributeAccessor(hbmM2O.getAccess());
        m2o.setFetch(this.convert(hbmM2O.getLazy()));
        m2o.setForeignKey(new JaxbForeignKey());
        m2o.getForeignKey().setName(hbmM2O.getForeignKey());
        if (!hbmM2O.getColumn().isEmpty()) {
            for (final JaxbHbmColumnType hbmColumn : hbmM2O.getColumn()) {
                final JaxbJoinColumn joinColumn = new JaxbJoinColumn();
                joinColumn.setName(hbmColumn.getName());
                joinColumn.setNullable((hbmColumn.isNotNull() == null) ? null : (!hbmColumn.isNotNull()));
                joinColumn.setUnique(hbmColumn.isUnique());
                m2o.getJoinColumn().add(joinColumn);
            }
        }
        else {
            final JaxbJoinColumn joinColumn2 = new JaxbJoinColumn();
            if (StringHelper.isEmpty(hbmM2O.getColumnAttribute())) {
                joinColumn2.setName(hbmM2O.getName());
            }
            else {
                joinColumn2.setName(hbmM2O.getColumnAttribute());
            }
            m2o.getJoinColumn().add(joinColumn2);
        }
        if (StringHelper.isNotEmpty(hbmM2O.getEntityName())) {
            m2o.setTargetEntity(hbmM2O.getEntityName());
        }
        else {
            m2o.setTargetEntity(hbmM2O.getClazz());
        }
        if (hbmM2O.getOnDelete() != null) {
            m2o.setOnDelete(this.convert(hbmM2O.getOnDelete()));
        }
        return m2o;
    }
    
    private void transferUnionSubclass(final JaxbHbmUnionSubclassEntityType hbmSubclass, final JaxbEntity subclassEntity) {
        HbmTransformationLogging.TRANSFORMATION_LOGGER.debugf("Starting transformation of union-subclass entity `%` - `%s`", this.extractEntityName(hbmSubclass), this.origin);
        subclassEntity.setProxy(hbmSubclass.getProxy());
        this.transferBaseEntityInformation(hbmSubclass, subclassEntity);
        this.transferEntityElementAttributes(hbmSubclass, subclassEntity);
        subclassEntity.setTable(new JaxbTable());
        subclassEntity.getTable().setCatalog(hbmSubclass.getCatalog());
        subclassEntity.getTable().setSchema(hbmSubclass.getSchema());
        subclassEntity.getTable().setName(hbmSubclass.getTable());
        subclassEntity.getTable().setComment(hbmSubclass.getComment());
        subclassEntity.getTable().setCheck(hbmSubclass.getCheck());
        if (!hbmSubclass.getUnionSubclass().isEmpty()) {
            subclassEntity.setInheritance(new JaxbInheritance());
            subclassEntity.getInheritance().setStrategy(InheritanceType.TABLE_PER_CLASS);
            for (final JaxbHbmUnionSubclassEntityType nestedHbmSubclass : hbmSubclass.getUnionSubclass()) {
                final JaxbEntity nestedSubclassEntity = new JaxbEntity();
                this.ormRoot.getEntities().add(nestedSubclassEntity);
                this.transferUnionSubclass(nestedHbmSubclass, nestedSubclassEntity);
            }
        }
    }
    
    private void transferFetchable(final JaxbHbmLazyWithNoProxyEnum hbmLazy, final JaxbHbmFetchStyleEnum hbmFetch, final JaxbHbmOuterJoinEnum hbmOuterJoin, final Boolean constrained, final ToOneAttribute fetchable) {
        FetchType laziness = FetchType.LAZY;
        JaxbSingularFetchMode fetch = JaxbSingularFetchMode.SELECT;
        if (hbmLazy != null) {
            if (hbmLazy.equals(JaxbHbmLazyWithNoProxyEnum.FALSE)) {
                laziness = FetchType.EAGER;
            }
            else if (hbmLazy.equals(JaxbHbmLazyWithNoProxyEnum.NO_PROXY)) {}
        }
        if (constrained != null && !constrained) {
            laziness = FetchType.EAGER;
            fetch = JaxbSingularFetchMode.JOIN;
        }
        else if (hbmFetch == null) {
            if (hbmOuterJoin != null && hbmOuterJoin.equals(JaxbHbmOuterJoinEnum.TRUE)) {
                laziness = FetchType.EAGER;
                fetch = JaxbSingularFetchMode.JOIN;
            }
        }
        else if (hbmFetch.equals(JaxbHbmFetchStyleEnum.JOIN)) {
            laziness = FetchType.EAGER;
            fetch = JaxbSingularFetchMode.JOIN;
        }
        fetchable.setFetch(laziness);
        fetchable.setFetchMode(fetch);
    }
    
    private void transferFetchable(final JaxbHbmLazyWithExtraEnum hbmLazy, final JaxbHbmFetchStyleWithSubselectEnum hbmFetch, final JaxbHbmOuterJoinEnum hbmOuterJoin, final CollectionAttribute fetchable) {
        FetchType laziness = FetchType.LAZY;
        JaxbPluralFetchMode fetch = JaxbPluralFetchMode.SELECT;
        if (hbmLazy != null) {
            if (hbmLazy.equals(JaxbHbmLazyWithExtraEnum.EXTRA)) {
                throw new MappingException("HBM transformation: extra lazy not yet supported.", this.origin);
            }
            if (hbmLazy.equals(JaxbHbmLazyWithExtraEnum.FALSE)) {
                laziness = FetchType.EAGER;
            }
        }
        if (hbmFetch == null) {
            if (hbmOuterJoin != null && hbmOuterJoin.equals(JaxbHbmOuterJoinEnum.TRUE)) {
                laziness = FetchType.EAGER;
                fetch = JaxbPluralFetchMode.JOIN;
            }
        }
        else if (hbmFetch.equals(JaxbHbmFetchStyleWithSubselectEnum.JOIN)) {
            laziness = FetchType.EAGER;
            fetch = JaxbPluralFetchMode.JOIN;
        }
        else if (hbmFetch.equals(JaxbHbmFetchStyleWithSubselectEnum.SUBSELECT)) {
            fetch = JaxbPluralFetchMode.SUBSELECT;
        }
        fetchable.setFetch(laziness);
        fetchable.setFetchMode(fetch);
    }
    
    private FetchType convert(final JaxbHbmLazyEnum hbmLazy) {
        if (hbmLazy != null && "false".equalsIgnoreCase(hbmLazy.value())) {
            return FetchType.EAGER;
        }
        return FetchType.LAZY;
    }
    
    private OnDeleteAction convert(final JaxbHbmOnDeleteEnum hbmOnDelete) {
        return (hbmOnDelete == JaxbHbmOnDeleteEnum.CASCADE) ? OnDeleteAction.CASCADE : OnDeleteAction.NO_ACTION;
    }
    
    private JaxbHbmFilter convert(final JaxbHbmFilterType hbmFilter) {
        final JaxbHbmFilter filter = new JaxbHbmFilter();
        filter.setName(hbmFilter.getName());
        final boolean shouldAutoInjectAliases = hbmFilter.getAutoAliasInjection() == null || hbmFilter.getAutoAliasInjection().equalsIgnoreCase("true");
        filter.setAutoAliasInjection(shouldAutoInjectAliases);
        filter.setCondition(hbmFilter.getCondition());
        for (final Serializable content : hbmFilter.getContent()) {
            if (content instanceof String) {
                filter.setCondition((String)content);
            }
            else {
                final JaxbHbmFilterAliasMappingType hbmAliasMapping = (JaxbHbmFilterAliasMappingType)content;
                final JaxbHbmFilter.JaxbAliases aliasMapping = new JaxbHbmFilter.JaxbAliases();
                aliasMapping.setAlias(hbmAliasMapping.getAlias());
                aliasMapping.setEntity(hbmAliasMapping.getEntity());
                aliasMapping.setTable(hbmAliasMapping.getTable());
                filter.getContent().add(aliasMapping);
            }
        }
        return filter;
    }
    
    private JaxbCascadeType convertCascadeType(String s) {
        final JaxbCascadeType cascadeType = new JaxbCascadeType();
        if (StringHelper.isNotEmpty(s)) {
            s = s.toLowerCase(Locale.ROOT).replaceAll(" ", "");
            final String[] split2;
            final String[] split = split2 = s.split(",");
            for (final String hbmCascade : split2) {
                if (hbmCascade.contains("all")) {
                    cascadeType.setCascadeAll(new JaxbEmptyType());
                }
                if (hbmCascade.contains("persist")) {
                    cascadeType.setCascadePersist(new JaxbEmptyType());
                }
                if (hbmCascade.contains("merge")) {
                    cascadeType.setCascadeMerge(new JaxbEmptyType());
                }
                if (hbmCascade.contains("refresh")) {
                    cascadeType.setCascadeRefresh(new JaxbEmptyType());
                }
                if (hbmCascade.contains("save-update")) {
                    cascadeType.setCascadeSaveUpdate(new JaxbEmptyType());
                }
                if (hbmCascade.contains("evict") || hbmCascade.contains("detach")) {
                    cascadeType.setCascadeDetach(new JaxbEmptyType());
                }
                if (hbmCascade.contains("replicate")) {
                    cascadeType.setCascadeReplicate(new JaxbEmptyType());
                }
                if (hbmCascade.contains("lock")) {
                    cascadeType.setCascadeLock(new JaxbEmptyType());
                }
                if (hbmCascade.contains("delete")) {
                    cascadeType.setCascadeDelete(new JaxbEmptyType());
                }
            }
        }
        return cascadeType;
    }
    
    private boolean isOrphanRemoval(final String s) {
        return StringHelper.isNotEmpty(s) && s.toLowerCase(Locale.ROOT).contains("orphan");
    }
    
    private String getFullyQualifiedClassName(String className) {
        final String defaultPackageName = this.ormRoot.getPackage();
        if (StringHelper.isNotEmpty(className) && className.indexOf(46) < 0 && StringHelper.isNotEmpty(defaultPackageName)) {
            className = StringHelper.qualify(defaultPackageName, className);
        }
        return className;
    }
    
    public interface Options
    {
        UnsupportedFeatureHandling unsupportedFeatureHandling();
    }
}
