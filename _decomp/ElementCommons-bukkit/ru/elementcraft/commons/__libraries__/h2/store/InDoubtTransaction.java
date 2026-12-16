// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public interface InDoubtTransaction
{
    public static final int IN_DOUBT = 0;
    public static final int COMMIT = 1;
    public static final int ROLLBACK = 2;
    
    void setState(final int p0);
    
    int getState();
    
    default String getStateDescription() {
        final int state = this.getState();
        switch (state) {
            case 0: {
                return "IN_DOUBT";
            }
            case 1: {
                return "COMMIT";
            }
            case 2: {
                return "ROLLBACK";
            }
            default: {
                throw DbException.getInternalError("state=" + state);
            }
        }
    }
    
    String getTransactionName();
}
