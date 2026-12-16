// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class TiDBSequenceSupport implements SequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getSelectSequenceNextValString(final String sequenceName) {
        return "nextval(" + sequenceName;
    }
    
    @Override
    public String getSelectSequencePreviousValString(final String sequenceName) throws MappingException {
        return "lastval(" + sequenceName;
    }
    
    @Override
    public boolean sometimesNeedsStartingValue() {
        return true;
    }
    
    @Override
    public String getCreateSequenceString(final String sequenceName, final int initialValue, final int incrementSize) throws MappingException {
        return this.getCreateSequenceString(sequenceName) + " start with " + initialValue + " increment by " + incrementSize + this.startingValue(initialValue, incrementSize);
    }
    
    @Override
    public String getDropSequenceString(final String sequenceName) {
        return "drop sequence " + sequenceName;
    }
    
    static {
        INSTANCE = new TiDBSequenceSupport();
    }
}
