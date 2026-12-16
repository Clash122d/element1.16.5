// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public final class DerbySequenceSupport extends DB2SequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getSelectSequencePreviousValString(final String sequenceName) throws MappingException {
        return "SYSCS_UTIL.SYSCS_PEEK_AT_SEQUENCE('HIBERNATE_ORM_TEST','" + sequenceName.toUpperCase() + "')";
    }
    
    static {
        INSTANCE = new DerbySequenceSupport();
    }
}
