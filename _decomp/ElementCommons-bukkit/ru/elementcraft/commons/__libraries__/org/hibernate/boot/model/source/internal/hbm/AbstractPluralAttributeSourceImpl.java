// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmRootEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FetchCharacteristics;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FetchCharacteristicsPluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.CustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TableInformationContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.TableSpecificationSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.CollectionIdSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmSynchronizeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.stream.Stream;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import java.util.function.Function;
import java.util.Objects;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmManyToOneType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmColumnType;
import java.util.ArrayList;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.Caching;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeElementSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeKeySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.HibernateTypeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.PluralAttributeInfo;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FilterSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.PluralAttributeSource;

public abstract class AbstractPluralAttributeSourceImpl extends AbstractHbmSourceNode implements PluralAttributeSource, Helper.InLineViewNameInferrer
{
    private static final FilterSource[] NO_FILTER_SOURCES;
    private final PluralAttributeInfo pluralAttributeJaxbMapping;
    private final AttributeSourceContainer container;
    private final AttributeRole attributeRole;
    private final AttributePath attributePath;
    private final HibernateTypeSource typeInformation;
    private final PluralAttributeKeySource keySource;
    private final PluralAttributeElementSource elementSource;
    private final FetchCharacteristicsPluralAttributeImpl fetchCharacteristics;
    private final Caching caching;
    private final FilterSource[] filterSources;
    private final String[] synchronizedTableNames;
    private final ToolingHintContext toolingHintContext;
    
    protected AbstractPluralAttributeSourceImpl(final MappingDocument mappingDocument, final PluralAttributeInfo pluralAttributeJaxbMapping, final AttributeSourceContainer container) {
        super(mappingDocument);
        this.pluralAttributeJaxbMapping = pluralAttributeJaxbMapping;
        this.container = container;
        this.attributeRole = container.getAttributeRoleBase().append(pluralAttributeJaxbMapping.getName());
        this.attributePath = container.getAttributePathBase().append(pluralAttributeJaxbMapping.getName());
        Optional<JaxbHbmManyToOneType> jaxbHbmManyToOneTypeOptional = Optional.empty();
        if (pluralAttributeJaxbMapping.isInverse() && pluralAttributeJaxbMapping.getOneToMany() != null && pluralAttributeJaxbMapping.getKey().getPropertyRef() == null) {
            final String childClass = pluralAttributeJaxbMapping.getOneToMany().getClazz();
            if (childClass != null) {
                List<String> keyColumnNames;
                if (pluralAttributeJaxbMapping.getKey().getColumnAttribute() == null) {
                    keyColumnNames = new ArrayList<String>(pluralAttributeJaxbMapping.getKey().getColumn().size());
                    for (final JaxbHbmColumnType jaxbHbmColumnType : pluralAttributeJaxbMapping.getKey().getColumn()) {
                        keyColumnNames.add(jaxbHbmColumnType.getName());
                    }
                }
                else {
                    keyColumnNames = new ArrayList<String>(1);
                    keyColumnNames.add(pluralAttributeJaxbMapping.getKey().getColumnAttribute());
                }
                final Stream<Object> filter = mappingDocument.getDocumentRoot().getClazz().stream().filter(entityType -> childClass.equals(entityType.getName())).flatMap(jaxbHbmRootEntityType -> jaxbHbmRootEntityType.getAttributes().stream()).filter(attribute -> {
                    if (attribute instanceof JaxbHbmManyToOneType) {
                        final JaxbHbmManyToOneType manyToOneType = (JaxbHbmManyToOneType)attribute;
                        final String manyToOneTypeClass = manyToOneType.getClazz();
                        final String containerClass = container.getAttributeRoleBase().getFullPath();
                        if (manyToOneTypeClass == null || manyToOneTypeClass.equals(containerClass)) {
                            if (manyToOneType.getColumnAttribute() == null) {
                                final List<Serializable> columns = manyToOneType.getColumnOrFormula();
                                if (columns.size() != keyColumnNames.size()) {
                                    return false;
                                }
                                else {
                                    int i = 0;
                                    while (i < columns.size()) {
                                        final Serializable column = columns.get(i);
                                        final String keyColumn = keyColumnNames.get(i);
                                        if (!(column instanceof JaxbHbmColumnType) || !((JaxbHbmColumnType)column).getName().equals(keyColumn)) {
                                            return false;
                                        }
                                        else {
                                            ++i;
                                        }
                                    }
                                    return true;
                                }
                            }
                            else {
                                return keyColumnNames.size() == 1 && keyColumnNames.get(0).equals(manyToOneType.getColumnAttribute());
                            }
                        }
                    }
                    return false;
                });
                final Class<JaxbHbmManyToOneType> obj = JaxbHbmManyToOneType.class;
                Objects.requireNonNull(obj);
                jaxbHbmManyToOneTypeOptional = filter.map((Function<? super Object, ?>)obj::cast).findFirst();
            }
        }
        this.keySource = jaxbHbmManyToOneTypeOptional.map(jaxbHbmManyToOneType -> new PluralAttributeKeySourceImpl(this.sourceMappingDocument(), pluralAttributeJaxbMapping.getKey(), jaxbHbmManyToOneType, container)).orElseGet(() -> new PluralAttributeKeySourceImpl(this.sourceMappingDocument(), pluralAttributeJaxbMapping.getKey(), container));
        this.typeInformation = new HibernateTypeSourceImpl(pluralAttributeJaxbMapping.getCollectionType());
        this.caching = Helper.createCaching(pluralAttributeJaxbMapping.getCache());
        this.filterSources = buildFilterSources(mappingDocument, pluralAttributeJaxbMapping);
        this.synchronizedTableNames = extractSynchronizedTableNames(pluralAttributeJaxbMapping);
        this.toolingHintContext = Helper.collectToolingHints(container.getToolingHintContext(), pluralAttributeJaxbMapping);
        this.elementSource = this.interpretElementType();
        this.fetchCharacteristics = FetchCharacteristicsPluralAttributeImpl.interpret(mappingDocument.getMappingDefaults(), pluralAttributeJaxbMapping.getFetch(), pluralAttributeJaxbMapping.getOuterJoin(), pluralAttributeJaxbMapping.getLazy(), pluralAttributeJaxbMapping.getBatchSize());
    }
    
    private static String[] extractSynchronizedTableNames(final PluralAttributeInfo pluralAttributeElement) {
        if (pluralAttributeElement.getSynchronize().isEmpty()) {
            return ArrayHelper.EMPTY_STRING_ARRAY;
        }
        final String[] names = new String[pluralAttributeElement.getSynchronize().size()];
        int i = 0;
        for (final JaxbHbmSynchronizeType jaxbHbmSynchronizeType : pluralAttributeElement.getSynchronize()) {
            names[i++] = jaxbHbmSynchronizeType.getTable();
        }
        return names;
    }
    
    private static FilterSource[] buildFilterSources(final MappingDocument mappingDocument, final PluralAttributeInfo pluralAttributeElement) {
        final int size = pluralAttributeElement.getFilter().size();
        if (size == 0) {
            return null;
        }
        final FilterSource[] results = new FilterSource[size];
        for (int i = 0; i < size; ++i) {
            final JaxbHbmFilterType element = pluralAttributeElement.getFilter().get(i);
            results[i] = new FilterSourceImpl(mappingDocument, element);
        }
        return results;
    }
    
    private PluralAttributeElementSource interpretElementType() {
        if (this.pluralAttributeJaxbMapping.getElement() != null) {
            return new PluralAttributeElementSourceBasicImpl(this.sourceMappingDocument(), this, this.pluralAttributeJaxbMapping.getElement());
        }
        if (this.pluralAttributeJaxbMapping.getCompositeElement() != null) {
            return new PluralAttributeElementSourceEmbeddedImpl(this.sourceMappingDocument(), this, this.pluralAttributeJaxbMapping.getCompositeElement());
        }
        if (this.pluralAttributeJaxbMapping.getOneToMany() != null) {
            return new PluralAttributeElementSourceOneToManyImpl(this.sourceMappingDocument(), this, this.pluralAttributeJaxbMapping.getOneToMany(), this.pluralAttributeJaxbMapping.getCascade());
        }
        if (this.pluralAttributeJaxbMapping.getManyToMany() != null) {
            return new PluralAttributeElementSourceManyToManyImpl(this.sourceMappingDocument(), this, this.pluralAttributeJaxbMapping.getManyToMany());
        }
        if (this.pluralAttributeJaxbMapping.getManyToAny() != null) {
            return new PluralAttributeElementSourceManyToAnyImpl(this.sourceMappingDocument(), this, this.pluralAttributeJaxbMapping.getManyToAny(), this.pluralAttributeJaxbMapping.getCascade());
        }
        throw new MappingException("Unexpected collection element type : " + this.pluralAttributeJaxbMapping.getName(), this.sourceMappingDocument().getOrigin());
    }
    
    @Override
    public AttributePath getAttributePath() {
        return this.attributePath;
    }
    
    @Override
    public AttributeRole getAttributeRole() {
        return this.attributeRole;
    }
    
    @Override
    public boolean usesJoinTable() {
        switch (this.elementSource.getNature()) {
            case BASIC:
            case AGGREGATE:
            case ONE_TO_MANY: {
                return false;
            }
            case MANY_TO_MANY: {
                return true;
            }
            case MANY_TO_ANY: {
                throw new AssertionFailure(String.format("%s is not implemented yet.", this.elementSource.getNature()));
            }
            default: {
                throw new AssertionFailure(String.format("Unexpected plural attribute element source nature: %s", this.elementSource.getNature()));
            }
        }
    }
    
    protected AttributeSourceContainer container() {
        return this.container;
    }
    
    @Override
    public FilterSource[] getFilterSources() {
        return (this.filterSources == null) ? AbstractPluralAttributeSourceImpl.NO_FILTER_SOURCES : this.filterSources;
    }
    
    @Override
    public PluralAttributeKeySource getKeySource() {
        return this.keySource;
    }
    
    @Override
    public PluralAttributeElementSource getElementSource() {
        return this.elementSource;
    }
    
    @Override
    public String getCascadeStyleName() {
        return this.pluralAttributeJaxbMapping.getCascade();
    }
    
    @Override
    public boolean isMutable() {
        return this.pluralAttributeJaxbMapping.isMutable();
    }
    
    @Override
    public String getMappedBy() {
        return null;
    }
    
    @Override
    public String inferInLineViewName() {
        return this.getAttributeRole().getFullPath();
    }
    
    @Override
    public CollectionIdSource getCollectionIdSource() {
        return null;
    }
    
    @Override
    public TableSpecificationSource getCollectionTableSpecificationSource() {
        return (this.pluralAttributeJaxbMapping.getOneToMany() == null) ? Helper.createTableSource(this.sourceMappingDocument(), this.pluralAttributeJaxbMapping, this) : null;
    }
    
    @Override
    public String getCollectionTableComment() {
        return this.pluralAttributeJaxbMapping.getComment();
    }
    
    @Override
    public String getCollectionTableCheck() {
        return this.pluralAttributeJaxbMapping.getCheck();
    }
    
    @Override
    public String[] getSynchronizedTableNames() {
        return this.synchronizedTableNames;
    }
    
    @Override
    public Caching getCaching() {
        return this.caching;
    }
    
    @Override
    public String getWhere() {
        return this.pluralAttributeJaxbMapping.getWhere();
    }
    
    @Override
    public String getName() {
        return this.pluralAttributeJaxbMapping.getName();
    }
    
    @Override
    public boolean isSingular() {
        return false;
    }
    
    @Override
    public HibernateTypeSource getTypeInformation() {
        return this.typeInformation;
    }
    
    @Override
    public String getPropertyAccessorName() {
        return this.pluralAttributeJaxbMapping.getAccess();
    }
    
    @Override
    public boolean isIncludedInOptimisticLocking() {
        return this.pluralAttributeJaxbMapping.isOptimisticLock();
    }
    
    @Override
    public boolean isInverse() {
        return this.pluralAttributeJaxbMapping.isInverse();
    }
    
    @Override
    public String getCustomPersisterClassName() {
        return this.pluralAttributeJaxbMapping.getPersister();
    }
    
    @Override
    public String getCustomLoaderName() {
        return (this.pluralAttributeJaxbMapping.getLoader() == null) ? null : this.pluralAttributeJaxbMapping.getLoader().getQueryRef();
    }
    
    @Override
    public CustomSql getCustomSqlInsert() {
        return Helper.buildCustomSql(this.pluralAttributeJaxbMapping.getSqlInsert());
    }
    
    @Override
    public CustomSql getCustomSqlUpdate() {
        return Helper.buildCustomSql(this.pluralAttributeJaxbMapping.getSqlUpdate());
    }
    
    @Override
    public CustomSql getCustomSqlDelete() {
        return Helper.buildCustomSql(this.pluralAttributeJaxbMapping.getSqlDelete());
    }
    
    @Override
    public CustomSql getCustomSqlDeleteAll() {
        return Helper.buildCustomSql(this.pluralAttributeJaxbMapping.getSqlDeleteAll());
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
    
    @Override
    public FetchCharacteristicsPluralAttribute getFetchCharacteristics() {
        return this.fetchCharacteristics;
    }
    
    static {
        NO_FILTER_SOURCES = new FilterSource[0];
    }
}
