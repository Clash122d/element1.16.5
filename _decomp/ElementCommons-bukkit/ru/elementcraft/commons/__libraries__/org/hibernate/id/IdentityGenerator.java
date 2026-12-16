// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.BasicSelectingDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.UniqueKeySelectingDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.NaturalIdHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.InsertReturningDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.GetGeneratedKeysDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.insert.InsertGeneratedIdentifierDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;

public class IdentityGenerator implements PostInsertIdentifierGenerator, BulkInsertionCapableIdentifierGenerator, StandardGenerator
{
    @Override
    public boolean referenceColumnsInSql(final Dialect dialect) {
        return dialect.getIdentityColumnSupport().hasIdentityInsertKeyword();
    }
    
    @Override
    public String[] getReferencedColumnValues(final Dialect dialect) {
        return new String[] { dialect.getIdentityColumnSupport().getIdentityInsertString() };
    }
    
    @Override
    public InsertGeneratedIdentifierDelegate getGeneratedIdentifierDelegate(final PostInsertIdentityPersister persister) {
        final Dialect dialect = persister.getFactory().getJdbcServices().getDialect();
        final SessionFactoryOptions sessionFactoryOptions = persister.getFactory().getSessionFactoryOptions();
        final List<? extends ModelPart> generatedProperties = persister.getGeneratedProperties(EventType.INSERT);
        if (generatedProperties.size() == 1 && sessionFactoryOptions.isGetGeneratedKeysEnabled()) {
            assert ((ModelPart)generatedProperties.get(0)).isEntityIdentifierMapping();
            return dialect.getIdentityColumnSupport().buildGetGeneratedKeysDelegate(persister);
        }
        else {
            if (dialect.supportsInsertReturningGeneratedKeys() && sessionFactoryOptions.isGetGeneratedKeysEnabled()) {
                return new GetGeneratedKeysDelegate(persister, false, EventType.INSERT);
            }
            if (dialect.supportsInsertReturning() && GeneratedValuesHelper.noCustomSql(persister, EventType.INSERT)) {
                return new InsertReturningDelegate(persister, EventType.INSERT);
            }
            if (sessionFactoryOptions.isGetGeneratedKeysEnabled()) {
                return dialect.getIdentityColumnSupport().buildGetGeneratedKeysDelegate(persister, dialect);
            }
            if (persister.getNaturalIdentifierProperties() != null && !persister.getEntityMetamodel().isNaturalIdentifierInsertGenerated()) {
                return new UniqueKeySelectingDelegate(persister, NaturalIdHelper.getNaturalIdPropertyNames(persister), EventType.INSERT);
            }
            return new BasicSelectingDelegate((EntityPersister)persister);
        }
    }
}
