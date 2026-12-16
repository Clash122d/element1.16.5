// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutationGroup;

public class MutationGroupStandard implements MutationGroup
{
    private final MutationType mutationType;
    private final MutationTarget<?> mutationTarget;
    private final List<? extends TableMutation<?>> tableMutationList;
    
    public MutationGroupStandard(final MutationType mutationType, final MutationTarget<?> mutationTarget, final List<? extends TableMutation<?>> tableMutationList) {
        this.mutationType = mutationType;
        this.mutationTarget = mutationTarget;
        this.tableMutationList = tableMutationList;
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
        return this.tableMutationList.size();
    }
    
    @Override
    public TableMutation getSingleTableMutation() {
        throw new IllegalStateException("Group contains multiple table mutations : " + this.mutationTarget.getNavigableRole());
    }
    
    @Override
    public TableMutation getTableMutation(final String tableName) {
        for (int i = 0; i < this.tableMutationList.size(); ++i) {
            final TableMutation<?> tableMutation = (TableMutation<?>)this.tableMutationList.get(i);
            if (tableMutation != null && tableMutation.getMutatingTable().getTableName().equals(tableName)) {
                return tableMutation;
            }
        }
        return null;
    }
    
    @Override
    public <O extends MutationOperation, M extends TableMutation<O>> void forEachTableMutation(final BiConsumer<Integer, M> action) {
        for (int i = 0; i < this.tableMutationList.size(); ++i) {
            action.accept(i, (M)this.tableMutationList.get(i));
        }
    }
    
    @Override
    public TableMutation getTableMutation(final int i) {
        return (TableMutation)this.tableMutationList.get(i);
    }
}
