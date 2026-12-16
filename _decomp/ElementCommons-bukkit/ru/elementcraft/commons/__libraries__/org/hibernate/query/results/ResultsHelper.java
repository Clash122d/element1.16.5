// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SingleAttributeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;

public class ResultsHelper
{
    public static int jdbcPositionToValuesArrayPosition(final int jdbcPosition) {
        return jdbcPosition - 1;
    }
    
    public static int valuesArrayPositionToJdbcPosition(final int valuesArrayPosition) {
        return valuesArrayPosition + 1;
    }
    
    public static DomainResultCreationStateImpl impl(final DomainResultCreationState creationState) {
        return unwrap(creationState);
    }
    
    private static DomainResultCreationStateImpl unwrap(final DomainResultCreationState creationState) {
        if (creationState instanceof DomainResultCreationStateImpl) {
            return (DomainResultCreationStateImpl)creationState;
        }
        throw new IllegalArgumentException("Passed DomainResultCreationState not an instance of org.hibernate.query.results.DomainResultCreationStateImpl");
    }
    
    public static Expression resolveSqlExpression(final DomainResultCreationStateImpl resolver, final JdbcValuesMetadata jdbcValuesMetadata, final TableReference tableReference, final SelectableMapping selectableMapping, final String columnAlias) {
        return resolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableReference, selectableMapping), processingState -> {
            final int jdbcPosition = jdbcValuesMetadata.resolveColumnPosition(columnAlias);
            final int valuesArrayPosition = jdbcPositionToValuesArrayPosition(jdbcPosition);
            return new ResultSetMappingSqlSelection(valuesArrayPosition, selectableMapping.getJdbcMapping());
        });
    }
    
    public static Expression resolveSqlExpression(final DomainResultCreationStateImpl resolver, final TableReference tableReference, final SelectableMapping selectableMapping, final int valuesArrayPosition) {
        return resolver.resolveSqlExpression(SqlExpressionResolver.createColumnReferenceKey(tableReference, selectableMapping.getSelectablePath(), selectableMapping.getJdbcMapping()), processingState -> new ResultSetMappingSqlSelection(valuesArrayPosition, selectableMapping.getJdbcMapping()));
    }
    
    private ResultsHelper() {
    }
    
    public static boolean isIdentifier(final EntityIdentifierMapping identifierDescriptor, final String... names) {
        final String identifierAttributeName = (identifierDescriptor instanceof SingleAttributeIdentifierMapping) ? ((SingleAttributeIdentifierMapping)identifierDescriptor).getAttributeName() : "{id}";
        for (int i = 0; i < names.length; ++i) {
            final String name = names[i];
            if ("{id}".equals(name)) {
                return true;
            }
            if (identifierAttributeName.equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    public static DomainResult implicitIdentifierResult(final EntityIdentifierMapping identifierMapping, final EntityIdentifierNavigablePath idPath, final DomainResultCreationState creationState) {
        final DomainResultCreationStateImpl creationStateImpl = impl(creationState);
        final TableGroup tableGroup = creationStateImpl.getFromClauseAccess().getTableGroup(idPath.getParent());
        return identifierMapping.createDomainResult(idPath, tableGroup, null, creationState);
    }
    
    public static String attributeName(final ModelPart identifierMapping) {
        if (identifierMapping.isEntityIdentifierMapping()) {
            return (identifierMapping instanceof SingleAttributeIdentifierMapping) ? ((SingleAttributeIdentifierMapping)identifierMapping).getAttributeName() : null;
        }
        return identifierMapping.getPartName();
    }
    
    public static DomainResult convertIdFetchToResult(final Fetch fetch, final DomainResultCreationState creationState) {
        final EntityIdentifierMapping idMapping = (EntityIdentifierMapping)fetch.getFetchedMapping();
        if (fetch instanceof BasicFetch) {
            final BasicFetch basicFetch = (BasicFetch)fetch;
        }
        return null;
    }
}
