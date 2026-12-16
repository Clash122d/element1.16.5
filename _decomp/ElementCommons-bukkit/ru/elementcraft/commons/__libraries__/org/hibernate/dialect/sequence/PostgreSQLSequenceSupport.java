// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class PostgreSQLSequenceSupport implements SequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getSelectSequenceNextValString(final String sequenceName) {
        return "nextval('" + sequenceName + "')";
    }
    
    @Override
    public String getSelectSequencePreviousValString(final String sequenceName) throws MappingException {
        return "currval('" + sequenceName + "')";
    }
    
    @Override
    public boolean sometimesNeedsStartingValue() {
        return true;
    }
    
    @Override
    public String getDropSequenceString(final String sequenceName) {
        return "drop sequence if exists " + sequenceName;
    }
    
    static {
        INSTANCE = new PostgreSQLSequenceSupport();
    }
}
