// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntryExtraState;

public class EntityEntryExtraStateHolder implements EntityEntryExtraState
{
    private EntityEntryExtraState next;
    private Object[] deletedState;
    
    public Object[] getDeletedState() {
        return this.deletedState;
    }
    
    public void setDeletedState(final Object[] deletedState) {
        this.deletedState = deletedState;
    }
    
    @Override
    public void addExtraState(final EntityEntryExtraState extraState) {
        if (this.next == null) {
            this.next = extraState;
        }
        else {
            this.next.addExtraState(extraState);
        }
    }
    
    @Override
    public <T extends EntityEntryExtraState> T getExtraState(final Class<T> extraStateType) {
        if (this.next == null) {
            return null;
        }
        if (extraStateType.isAssignableFrom(this.next.getClass())) {
            return (T)this.next;
        }
        return this.next.getExtraState(extraStateType);
    }
}
