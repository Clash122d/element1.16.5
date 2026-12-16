// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableInsertBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.PostInsertIdentityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class BasicSelectingDelegate extends AbstractSelectingDelegate
{
    private final EntityPersister persister;
    
    @Deprecated(forRemoval = true, since = "6.5")
    public BasicSelectingDelegate(final PostInsertIdentityPersister persister, final Dialect dialect) {
        this((EntityPersister)persister);
    }
    
    public BasicSelectingDelegate(final EntityPersister persister) {
        super(persister, EventType.INSERT, false, false);
        this.persister = persister;
    }
    
    @Override
    public TableMutationBuilder<?> createTableMutationBuilder(final Expectation expectation, final SessionFactoryImplementor factory) {
        return new TableInsertBuilderStandard(this.persister, this.persister.getIdentifierTableMapping(), factory);
    }
    
    @Override
    protected String getSelectSQL() {
        if (this.persister.getIdentitySelectString() == null && !this.dialect().getIdentityColumnSupport().supportsInsertSelectIdentity()) {
            throw CoreLogging.messageLogger(BasicSelectingDelegate.class).nullIdentitySelectString();
        }
        return this.persister.getIdentitySelectString();
    }
}
