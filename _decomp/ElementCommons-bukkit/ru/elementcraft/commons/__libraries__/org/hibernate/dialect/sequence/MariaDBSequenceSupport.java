// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public final class MariaDBSequenceSupport extends ANSISequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getCreateSequenceString(final String sequenceName) throws MappingException {
        return "create sequence " + sequenceName + " nocache";
    }
    
    @Override
    public String getCreateSequenceString(final String sequenceName, final int initialValue, final int incrementSize) throws MappingException {
        return "create sequence " + sequenceName + this.startingValue(initialValue, incrementSize) + " start with " + initialValue + " increment by " + incrementSize + " nocache";
    }
    
    @Override
    public String getSelectSequencePreviousValString(final String sequenceName) throws MappingException {
        return "previous value for " + sequenceName;
    }
    
    @Override
    public boolean sometimesNeedsStartingValue() {
        return true;
    }
    
    static {
        INSTANCE = new MariaDBSequenceSupport();
    }
}
