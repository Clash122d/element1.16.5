// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.AfterLoadAction;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.Callback;

public class CallbackImpl implements Callback
{
    private final List<AfterLoadAction> afterLoadActions;
    
    public CallbackImpl() {
        this.afterLoadActions = new ArrayList<AfterLoadAction>(1);
    }
    
    @Override
    public void registerAfterLoadAction(final AfterLoadAction afterLoadAction) {
        this.afterLoadActions.add(afterLoadAction);
    }
    
    @Override
    public void invokeAfterLoadActions(final Object entity, final EntityMappingType entityMappingType, final SharedSessionContractImplementor session) {
        for (int i = 0; i < this.afterLoadActions.size(); ++i) {
            this.afterLoadActions.get(i).afterLoad(entity, entityMappingType, session);
        }
    }
    
    @Override
    public boolean hasAfterLoadActions() {
        return !this.afterLoadActions.isEmpty();
    }
}
