// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;

public interface MutationGroup
{
    MutationType getMutationType();
    
    MutationTarget<?> getMutationTarget();
    
    int getNumberOfTableMutations();
    
    TableMutation getSingleTableMutation();
    
    @Deprecated(forRemoval = true)
     <O extends MutationOperation, M extends TableMutation<O>> M getTableMutation(final String p0);
    
    @Deprecated(forRemoval = true)
     <O extends MutationOperation, M extends TableMutation<O>> void forEachTableMutation(final BiConsumer<Integer, M> p0);
    
    TableMutation getTableMutation(final int p0);
}
