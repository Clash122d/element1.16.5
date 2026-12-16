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

public class MutationGroupNone implements MutationGroup
{
    private final MutationType mutationType;
    private final MutationTarget<?> mutationTarget;
    
    public MutationGroupNone(final MutationType mutationType, final MutationTarget<?> mutationTarget) {
        this.mutationType = mutationType;
        this.mutationTarget = mutationTarget;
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
        return 0;
    }
    
    @Override
    public TableMutation getSingleTableMutation() {
        return null;
    }
    
    @Override
    public TableMutation getTableMutation(final String tableName) {
        return null;
    }
    
    @Override
    public <O extends MutationOperation, M extends TableMutation<O>> void forEachTableMutation(final BiConsumer<Integer, M> action) {
    }
    
    @Override
    public TableMutation getTableMutation(final int i) {
        return null;
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "MutationGroupNone( %s:`%s` )", this.mutationType.name(), this.mutationTarget.getNavigableRole().getFullPath());
    }
}
