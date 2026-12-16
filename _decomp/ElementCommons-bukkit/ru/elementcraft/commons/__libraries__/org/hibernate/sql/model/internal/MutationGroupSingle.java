// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutationGroup;

public class MutationGroupSingle implements MutationGroup
{
    private final MutationType mutationType;
    private final MutationTarget<?> mutationTarget;
    private final TableMutation<?> tableMutation;
    
    public MutationGroupSingle(final MutationType mutationType, final MutationTarget<?> mutationTarget, final TableMutation<?> tableMutation) {
        this.mutationType = mutationType;
        this.mutationTarget = mutationTarget;
        this.tableMutation = tableMutation;
    }
    
    @Override
    public MutationType getMutationType() {
        return this.mutationType;
    }
    
    @Override
    public MutationTarget<?> getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public int getNumberOfTableMutations() {
        return 1;
    }
    
    @Override
    public TableMutation getSingleTableMutation() {
        return this.tableMutation;
    }
    
    @Override
    public TableMutation getTableMutation(final String tableName) {
        assert this.tableMutation.getMutatingTable().getTableName().equals(tableName);
        return this.tableMutation;
    }
    
    @Override
    public <O extends MutationOperation, M extends TableMutation<O>> void forEachTableMutation(final BiConsumer<Integer, M> action) {
        action.accept(0, (M)this.tableMutation);
    }
    
    @Override
    public TableMutation getTableMutation(final int i) {
        return this.tableMutation;
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "MutationSqlGroup( %s:`%s` )", this.mutationType.name(), this.mutationTarget.getNavigableRole().getFullPath());
    }
}
