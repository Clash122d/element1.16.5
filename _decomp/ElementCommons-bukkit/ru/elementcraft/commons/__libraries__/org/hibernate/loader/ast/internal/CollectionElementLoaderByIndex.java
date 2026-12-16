// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.BaseExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal.JdbcParameterBindingsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EntityCollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loader;

public class CollectionElementLoaderByIndex implements Loader
{
    private final PluralAttributeMapping attributeMapping;
    private final SelectStatement sqlAst;
    private final JdbcParametersList jdbcParameters;
    private final int baseIndex;
    private final int keyJdbcCount;
    
    public CollectionElementLoaderByIndex(final PluralAttributeMapping attributeMapping, final LoadQueryInfluencers influencers, final SessionFactoryImplementor sessionFactory) {
        this(attributeMapping, attributeMapping.getIndexMetadata().getListIndexBase(), influencers, sessionFactory);
    }
    
    public CollectionElementLoaderByIndex(final PluralAttributeMapping attributeMapping, final int baseIndex, final LoadQueryInfluencers influencers, final SessionFactoryImplementor sessionFactory) {
        this.attributeMapping = attributeMapping;
        this.baseIndex = baseIndex;
        final ForeignKeyDescriptor keyDescriptor = attributeMapping.getKeyDescriptor();
        final CollectionPart indexDescriptor = attributeMapping.getIndexDescriptor();
        final List<ModelPart> restrictedParts = new ArrayList<ModelPart>();
        restrictedParts.add(keyDescriptor);
        if (indexDescriptor instanceof EntityCollectionPart) {
            final EntityIdentifierMapping identifierMapping = ((EntityCollectionPart)indexDescriptor).getEntityMappingType().getIdentifierMapping();
            restrictedParts.add(identifierMapping);
            this.keyJdbcCount = keyDescriptor.getJdbcTypeCount() + identifierMapping.getJdbcTypeCount();
        }
        else {
            restrictedParts.add(indexDescriptor);
            this.keyJdbcCount = keyDescriptor.getJdbcTypeCount() + indexDescriptor.getJdbcTypeCount();
        }
        final List<ModelPart> partsToSelect = new ArrayList<ModelPart>();
        partsToSelect.add(attributeMapping.getElementDescriptor());
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder(this.keyJdbcCount);
        final List<ModelPart> partsToSelect2 = partsToSelect;
        final List<ModelPart> restrictedParts2 = restrictedParts;
        final DomainResult<?> cachedDomainResult = null;
        final int numberOfKeysToLoad = 1;
        final LockOptions none = LockOptions.NONE;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        this.sqlAst = LoaderSelectBuilder.createSelect(attributeMapping, partsToSelect2, restrictedParts2, cachedDomainResult, numberOfKeysToLoad, influencers, none, obj::add, sessionFactory);
        this.jdbcParameters = jdbcParametersBuilder.build();
    }
    
    @Override
    public PluralAttributeMapping getLoadable() {
        return this.getAttributeMapping();
    }
    
    public PluralAttributeMapping getAttributeMapping() {
        return this.attributeMapping;
    }
    
    public SelectStatement getSqlAst() {
        return this.sqlAst;
    }
    
    public JdbcParametersList getJdbcParameters() {
        return this.jdbcParameters;
    }
    
    public Object load(final Object key, final Object index, final SharedSessionContractImplementor session) {
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = jdbcEnvironment.getSqlAstTranslatorFactory();
        final JdbcParameterBindings jdbcParameterBindings = new JdbcParameterBindingsImpl(this.keyJdbcCount);
        int offset = jdbcParameterBindings.registerParametersForEachJdbcValue(key, this.attributeMapping.getKeyDescriptor(), this.jdbcParameters, session);
        offset += jdbcParameterBindings.registerParametersForEachJdbcValue(this.incrementIndexByBase(index), offset, this.attributeMapping.getIndexDescriptor(), this.jdbcParameters, session);
        assert offset == this.jdbcParameters.size();
        final JdbcOperationQuerySelect jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(sessionFactory, this.sqlAst).translate(jdbcParameterBindings, QueryOptions.NONE);
        final List<Object> list = jdbcServices.getJdbcSelectExecutor().list(jdbcSelect, jdbcParameterBindings, new BaseExecutionContext(session), RowTransformerStandardImpl.instance(), null, ListResultsConsumer.UniqueSemantic.FILTER, 1);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
    
    protected Object incrementIndexByBase(final Object index) {
        if (this.baseIndex > 0) {
            return (int)index + this.baseIndex;
        }
        return index;
    }
}
