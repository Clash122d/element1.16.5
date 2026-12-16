// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.MutationStatementPreparer;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableUpdateBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValueBasicResultBuilder;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;

public class GetGeneratedKeysDelegate extends AbstractReturningDelegate
{
    private final String[] columnNames;
    
    @Deprecated(forRemoval = true, since = "6.5")
    public GetGeneratedKeysDelegate(final PostInsertIdentityPersister persister, final Dialect dialect, final boolean inferredKeys) {
        this(persister, inferredKeys, EventType.INSERT);
    }
    
    public GetGeneratedKeysDelegate(final EntityPersister persister, final boolean inferredKeys, final EventType timing) {
        super(persister, timing, !inferredKeys, false);
        if (inferredKeys) {
            this.columnNames = null;
        }
        else {
            final List<GeneratedValueBasicResultBuilder> resultBuilders = this.jdbcValuesMappingProducer.getResultBuilders();
            final List<String> columnNamesList = new ArrayList<String>(resultBuilders.size());
            final boolean unquote = this.dialect().unquoteGetGeneratedKeys();
            for (final GeneratedValueBasicResultBuilder resultBuilder : resultBuilders) {
                final String col = GeneratedValuesHelper.getActualGeneratedModelPart(resultBuilder.getModelPart()).getSelectionExpression();
                columnNamesList.add(unquote ? StringHelper.unquote(col, this.dialect()) : col);
            }
            this.columnNames = columnNamesList.toArray(new String[0]);
        }
    }
    
    @Override
    public TableMutationBuilder<?> createTableMutationBuilder(final Expectation expectation, final SessionFactoryImplementor factory) {
        if (this.getTiming() == EventType.INSERT) {
            return new TableInsertBuilderStandard(this.persister, this.persister.getIdentifierTableMapping(), factory);
        }
        return new TableUpdateBuilderStandard<Object>(this.persister, this.persister.getIdentifierTableMapping(), factory);
    }
    
    @Override
    public PreparedStatement prepareStatement(final String sql, final SharedSessionContractImplementor session) {
        final MutationStatementPreparer preparer = session.getJdbcCoordinator().getMutationStatementPreparer();
        return (this.columnNames == null) ? preparer.prepareStatement(sql, 1) : preparer.prepareStatement(sql, this.columnNames);
    }
    
    @Override
    public GeneratedValues performMutation(final PreparedStatementDetails statementDetails, final JdbcValueBindings jdbcValueBindings, final Object entity, final SharedSessionContractImplementor session) {
        final JdbcServices jdbcServices = session.getJdbcServices();
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final String sql = statementDetails.getSqlString();
        jdbcServices.getSqlStatementLogger().logStatement(sql);
        try {
            final PreparedStatement preparedStatement = statementDetails.resolveStatement();
            jdbcValueBindings.beforeStatement(statementDetails);
            jdbcCoordinator.getResultSetReturn().executeUpdate(preparedStatement, sql);
            try {
                final ResultSet resultSet = preparedStatement.getGeneratedKeys();
                try {
                    return GeneratedValuesHelper.getGeneratedValues(resultSet, this.persister, this.getTiming(), session);
                }
                catch (final SQLException e) {
                    throw jdbcServices.getSqlExceptionHelper().convert(e, () -> String.format(Locale.ROOT, "Unable to extract generated key from generated-key for `%s`", this.persister.getNavigableRole().getFullPath()), sql);
                }
                finally {
                    if (resultSet != null) {
                        jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(resultSet, preparedStatement);
                    }
                }
            }
            catch (final SQLException e2) {
                throw jdbcServices.getSqlExceptionHelper().convert(e2, "Unable to extract generated-keys ResultSet", sql);
            }
        }
        finally {
            if (statementDetails.getStatement() != null) {
                statementDetails.releaseStatement(session);
            }
            jdbcValueBindings.afterStatement(statementDetails.getMutatingTableDetails());
            jdbcCoordinator.afterStatementExecution();
        }
    }
    
    public GeneratedValues executeAndExtractReturning(final String sql, final PreparedStatement preparedStatement, final SharedSessionContractImplementor session) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final JdbcServices jdbcServices = session.getJdbcServices();
        jdbcCoordinator.getResultSetReturn().executeUpdate(preparedStatement, sql);
        try {
            final ResultSet resultSet = preparedStatement.getGeneratedKeys();
            try {
                return GeneratedValuesHelper.getGeneratedValues(resultSet, this.persister, this.getTiming(), session);
            }
            catch (final SQLException e) {
                throw jdbcServices.getSqlExceptionHelper().convert(e, "Unable to extract generated key(s) from generated-keys ResultSet", sql);
            }
            finally {
                if (resultSet != null) {
                    jdbcCoordinator.getLogicalConnection().getResourceRegistry().release(resultSet, preparedStatement);
                }
            }
        }
        catch (final SQLException e2) {
            throw jdbcServices.getSqlExceptionHelper().convert(e2, "Unable to extract generated-keys ResultSet", sql);
        }
    }
}
