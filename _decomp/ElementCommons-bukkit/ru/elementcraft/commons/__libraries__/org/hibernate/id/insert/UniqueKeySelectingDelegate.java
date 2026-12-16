// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityRowIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValueBasicResultBuilder;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

public class UniqueKeySelectingDelegate extends AbstractSelectingDelegate
{
    private final String[] uniqueKeyPropertyNames;
    private final Type[] uniqueKeyTypes;
    private final String selectString;
    
    @Deprecated(forRemoval = true, since = "6.5")
    public UniqueKeySelectingDelegate(final PostInsertIdentityPersister persister, final Dialect dialect, final String[] uniqueKeyPropertyNames) {
        this(persister, uniqueKeyPropertyNames, EventType.INSERT);
    }
    
    public UniqueKeySelectingDelegate(final EntityPersister persister, final String[] uniqueKeyPropertyNames, final EventType timing) {
        super(persister, timing, true, true);
        this.uniqueKeyPropertyNames = uniqueKeyPropertyNames;
        this.uniqueKeyTypes = new Type[uniqueKeyPropertyNames.length];
        for (int i = 0; i < uniqueKeyPropertyNames.length; ++i) {
            this.uniqueKeyTypes[i] = persister.getPropertyType(uniqueKeyPropertyNames[i]);
        }
        final EntityRowIdMapping rowIdMapping = persister.getRowIdMapping();
        if (!persister.isIdentifierAssignedByInsert() || persister.getInsertGeneratedProperties().size() > 1 || rowIdMapping != null) {
            final List<GeneratedValueBasicResultBuilder> resultBuilders = this.jdbcValuesMappingProducer.getResultBuilders();
            final List<String> columnNames = new ArrayList<String>(resultBuilders.size());
            for (final GeneratedValueBasicResultBuilder resultBuilder : resultBuilders) {
                columnNames.add(GeneratedValuesHelper.getActualGeneratedModelPart(resultBuilder.getModelPart()).getSelectionExpression());
            }
            this.selectString = persister.getSelectByUniqueKeyString(uniqueKeyPropertyNames, columnNames.toArray(new String[0]));
        }
        else {
            this.selectString = persister.getSelectByUniqueKeyString(uniqueKeyPropertyNames);
        }
    }
    
    @Override
    protected String getSelectSQL() {
        return this.selectString;
    }
    
    @Override
    public TableMutationBuilder<?> createTableMutationBuilder(final Expectation expectation, final SessionFactoryImplementor factory) {
        return new TableInsertBuilderStandard(this.persister, this.persister.getIdentifierTableMapping(), factory);
    }
    
    @Override
    protected void bindParameters(final Object entity, final PreparedStatement ps, final SharedSessionContractImplementor session) throws SQLException {
        int index = 1;
        for (int i = 0; i < this.uniqueKeyPropertyNames.length; ++i) {
            this.uniqueKeyTypes[i].nullSafeSet(ps, this.persister.getPropertyValue(entity, this.uniqueKeyPropertyNames[i]), index, session);
            index += this.uniqueKeyTypes[i].getColumnSpan(session.getFactory());
        }
    }
}
