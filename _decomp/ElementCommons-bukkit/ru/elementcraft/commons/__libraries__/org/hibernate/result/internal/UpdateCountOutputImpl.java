// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.result.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.result.UpdateCountOutput;

class UpdateCountOutputImpl implements UpdateCountOutput
{
    private final int updateCount;
    
    public UpdateCountOutputImpl(final int updateCount) {
        this.updateCount = updateCount;
    }
    
    @Override
    public int getUpdateCount() {
        return this.updateCount;
    }
    
    @Override
    public boolean isResultSet() {
        return false;
    }
}
