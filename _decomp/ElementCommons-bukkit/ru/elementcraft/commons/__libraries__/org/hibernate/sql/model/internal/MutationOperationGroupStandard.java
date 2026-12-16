// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;

final class MutationOperationGroupStandard implements MutationOperationGroup
{
    private static final MutationOperation[] EMPTY;
    private final MutationType mutationType;
    private final MutationTarget mutationTarget;
    private final MutationOperation[] operations;
    
    MutationOperationGroupStandard(final MutationType mutationType, final MutationTarget mutationTarget) {
        this(mutationType, mutationTarget, MutationOperationGroupStandard.EMPTY);
    }
    
    MutationOperationGroupStandard(final MutationType mutationType, final MutationTarget mutationTarget, final MutationOperation operation) {
        this(mutationType, mutationTarget, new MutationOperation[] { operation });
    }
    
    MutationOperationGroupStandard(final MutationType mutationType, final MutationTarget mutationTarget, final MutationOperation[] operations) {
        this.mutationType = mutationType;
        this.mutationTarget = mutationTarget;
        this.operations = operations;
    }
    
    @Override
    public MutationType getMutationType() {
        return this.mutationType;
    }
    
    @Override
    public MutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public int getNumberOfOperations() {
        return this.operations.length;
    }
    
    @Override
    public MutationOperation getSingleOperation() {
        if (this.operations.length == 1) {
            return this.operations[0];
        }
        throw new IllegalStateException(String.format(Locale.ROOT, "Group contains multiple table mutations - %s : %s ", this.getMutationType().name(), this.getMutationTarget().getNavigableRole()));
    }
    
    @Override
    public MutationOperation getOperation(final int idx) {
        return this.operations[idx];
    }
    
    @Override
    public MutationOperation getOperation(final String tableName) {
        for (int i = 0; i < this.operations.length; ++i) {
            final MutationOperation operation = this.operations[i];
            if (operation.getTableDetails().getTableName().equals(tableName)) {
                return operation;
            }
        }
        return null;
    }
    
    static {
        EMPTY = new MutationOperation[0];
    }
}
