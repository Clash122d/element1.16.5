// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;

public class SybaseJConnGetGeneratedKeysDelegate extends GetGeneratedKeysDelegate
{
    @Deprecated(forRemoval = true, since = "6.5")
    public SybaseJConnGetGeneratedKeysDelegate(final PostInsertIdentityPersister persister, final Dialect dialect) {
        this((EntityPersister)persister);
    }
    
    public SybaseJConnGetGeneratedKeysDelegate(final EntityPersister persister) {
        super(persister, true, EventType.INSERT);
    }
    
    @Override
    public String prepareIdentifierGeneratingInsert(final String insertSQL) {
        return this.dialect().getIdentityColumnSupport().appendIdentitySelectToInsert(((BasicEntityIdentifierMapping)this.persister.getRootEntityDescriptor().getIdentifierMapping()).getSelectionExpression(), insertSQL);
    }
    
    @Override
    public GeneratedValues executeAndExtractReturning(final String sql, final PreparedStatement preparedStatement, final SharedSessionContractImplementor session) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final JdbcServices jdbcServices = session.getJdbcServices();
        final ResultSet resultSet = jdbcCoordinator.getResultSetReturn().execute(preparedStatement, sql);
        try {
            return GeneratedValuesHelper.getGeneratedValues(resultSet, this.persister, this.getTiming(), session);
        }
        catch (final SQLException e) {
            throw jdbcServices.getSqlExceptionHelper().convert(e, "Unable to extract generated-keys ResultSet", sql);
        }
    }
}
