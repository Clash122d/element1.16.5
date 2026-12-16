// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import java.util.List;

public interface PreparableMutationOperation extends MutationOperation
{
    String getSqlString();
    
    List<JdbcParameterBinder> getParameterBinders();
    
    boolean isCallable();
    
    Expectation getExpectation();
    
    default boolean canBeBatched(final BatchKey batchKey, final int batchSize) {
        if (batchKey == null || batchSize < 2) {
            return false;
        }
        assert ((EntityMutationTarget)this.getMutationTarget()).getMutationDelegate(this.getMutationType()) == null;
        return (this.getMutationType() != MutationType.UPDATE || !this.getTableDetails().isOptional()) && this.getExpectation().canBeBatched();
    }
    
    default static {
        if (PreparableMutationOperation$1.$assertionsDisabled) {}
    }
}
