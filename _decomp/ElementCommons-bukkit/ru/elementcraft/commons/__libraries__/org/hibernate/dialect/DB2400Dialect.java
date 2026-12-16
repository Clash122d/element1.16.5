// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.DB2zIdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.FetchLimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.pagination.LimitHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.NoSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;

@Deprecated
public class DB2400Dialect extends DB2Dialect
{
    @Override
    public SequenceSupport getSequenceSupport() {
        return NoSequenceSupport.INSTANCE;
    }
    
    @Override
    public boolean supportsIfExistsBeforeTableName() {
        return false;
    }
    
    @Override
    public String getQuerySequencesString() {
        return null;
    }
    
    @Override
    public String getForUpdateString() {
        return " for update with rs";
    }
    
    @Override
    public LimitHandler getLimitHandler() {
        return FetchLimitHandler.INSTANCE;
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return DB2zIdentityColumnSupport.INSTANCE;
    }
}
