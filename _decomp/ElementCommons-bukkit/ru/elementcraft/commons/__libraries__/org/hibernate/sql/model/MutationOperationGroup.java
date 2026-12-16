// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model;

import java.util.function.BiFunction;
import java.util.function.BiConsumer;

public interface MutationOperationGroup
{
    MutationType getMutationType();
    
    MutationTarget getMutationTarget();
    
    int getNumberOfOperations();
    
    MutationOperation getSingleOperation();
    
    MutationOperation getOperation(final int p0);
    
    MutationOperation getOperation(final String p0);
    
    default EntityMutationOperationGroup asEntityMutationOperationGroup() {
        return null;
    }
    
    @Deprecated(forRemoval = true)
    default <O extends MutationOperation> void forEachOperation(final BiConsumer<Integer, O> action) {
        for (int i = 0; i < this.getNumberOfOperations(); ++i) {
            action.accept(i, (O)this.getOperation(i));
        }
    }
    
    @Deprecated(forRemoval = true)
    default <O extends MutationOperation> boolean hasMatching(final BiFunction<Integer, O, Boolean> matcher) {
        for (int i = 0; i < this.getNumberOfOperations(); ++i) {
            if (matcher.apply(i, (O)this.getOperation(i))) {
                return true;
            }
        }
        return false;
    }
}
