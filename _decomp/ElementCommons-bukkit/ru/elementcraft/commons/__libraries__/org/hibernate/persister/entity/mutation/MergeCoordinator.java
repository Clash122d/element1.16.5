// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableMergeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.AbstractTableUpdateBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;

public class MergeCoordinator extends UpdateCoordinatorStandard
{
    public MergeCoordinator(final AbstractEntityPersister entityPersister, final SessionFactoryImplementor factory) {
        super(entityPersister, factory);
    }
    
    @Override
    protected <O extends MutationOperation> AbstractTableUpdateBuilder<O> newTableUpdateBuilder(final EntityTableMapping tableMapping) {
        return new TableMergeBuilder<O>(this.entityPersister(), tableMapping, this.factory());
    }
}
