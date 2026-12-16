// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.TableUpdateReturningBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValueBasicResultBuilder;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;

public class InsertReturningDelegate extends AbstractReturningDelegate
{
    private final MutatingTableReference tableReference;
    private final List<ColumnReference> generatedColumns;
    
    @Deprecated(forRemoval = true, since = "6.5")
    public InsertReturningDelegate(final PostInsertIdentityPersister persister, final Dialect dialect) {
        this(persister, EventType.INSERT);
    }
    
    public InsertReturningDelegate(final EntityPersister persister, final EventType timing) {
        super(persister, timing, true, persister.getFactory().getJdbcServices().getDialect().supportsInsertReturningRowId());
        this.tableReference = new MutatingTableReference(persister.getIdentifierTableMapping());
        final List<GeneratedValueBasicResultBuilder> resultBuilders = this.jdbcValuesMappingProducer.getResultBuilders();
        this.generatedColumns = new ArrayList<ColumnReference>(resultBuilders.size());
        for (final GeneratedValueBasicResultBuilder resultBuilder : resultBuilders) {
            this.generatedColumns.add(new ColumnReference(this.tableReference, GeneratedValuesHelper.getActualGeneratedModelPart(resultBuilder.getModelPart())));
        }
    }
    
    @Override
    public TableMutationBuilder<?> createTableMutationBuilder(final Expectation expectation, final SessionFactoryImplementor sessionFactory) {
        if (this.getTiming() == EventType.INSERT) {
            return new TableInsertReturningBuilder(this.persister, this.tableReference, this.generatedColumns, sessionFactory);
        }
        return new TableUpdateReturningBuilder<Object>(this.persister, this.tableReference, this.generatedColumns, sessionFactory);
    }
    
    @Override
    protected GeneratedValues executeAndExtractReturning(final String sql, final PreparedStatement preparedStatement, final SharedSessionContractImplementor session) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final JdbcServices jdbcServices = session.getJdbcServices();
        final ResultSet resultSet = jdbcCoordinator.getResultSetReturn().execute(preparedStatement, sql);
        try {
            return GeneratedValuesHelper.getGeneratedValues(resultSet, this.persister, this.getTiming(), session);
        }
        catch (final SQLException e) {
            throw jdbcServices.getSqlExceptionHelper().convert(e, "Unable to extract generated key(s) from generated-keys ResultSet", sql);
        }
    }
    
    @Override
    public String prepareIdentifierGeneratingInsert(final String insertSQL) {
        return this.dialect().getIdentityColumnSupport().appendIdentitySelectToInsert(((BasicEntityIdentifierMapping)this.persister.getRootEntityDescriptor().getIdentifierMapping()).getSelectionExpression(), insertSQL);
    }
    
    @Override
    public PreparedStatement prepareStatement(final String sql, final SharedSessionContractImplementor session) {
        return session.getJdbcCoordinator().getMutationStatementPreparer().prepareStatement(sql, 2);
    }
}
