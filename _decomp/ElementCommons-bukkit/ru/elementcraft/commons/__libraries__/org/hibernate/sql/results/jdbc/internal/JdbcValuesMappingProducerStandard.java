// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;

public class JdbcValuesMappingProducerStandard implements JdbcValuesMappingProducer
{
    private final StandardJdbcValuesMapping resolvedMapping;
    
    public JdbcValuesMappingProducerStandard(final List<SqlSelection> sqlSelections, final List<DomainResult<?>> domainResults) {
        this.resolvedMapping = new StandardJdbcValuesMapping(sqlSelections, domainResults);
    }
    
    @Override
    public void addAffectedTableNames(final Set<String> affectedTableNames, final SessionFactoryImplementor sessionFactory) {
    }
    
    @Override
    public JdbcValuesMapping resolve(final JdbcValuesMetadata jdbcResultsMetadata, final LoadQueryInfluencers loadQueryInfluencers, final SessionFactoryImplementor sessionFactory) {
        if (!this.resolvedMapping.needsResolve()) {
            return this.resolvedMapping;
        }
        final List<SqlSelection> sqlSelections = this.resolvedMapping.getSqlSelections();
        List<SqlSelection> resolvedSelections = null;
        for (int i = 0; i < sqlSelections.size(); ++i) {
            final SqlSelection sqlSelection = sqlSelections.get(i);
            final SqlSelection resolvedSelection = sqlSelection.resolve(jdbcResultsMetadata, sessionFactory);
            if (resolvedSelection != sqlSelection) {
                if (resolvedSelections == null) {
                    resolvedSelections = new ArrayList<SqlSelection>(sqlSelections);
                }
                resolvedSelections.set(i, resolvedSelection);
            }
        }
        if (resolvedSelections == null) {
            return this.resolvedMapping;
        }
        return new StandardJdbcValuesMapping(resolvedSelections, this.resolvedMapping.getDomainResults());
    }
}
