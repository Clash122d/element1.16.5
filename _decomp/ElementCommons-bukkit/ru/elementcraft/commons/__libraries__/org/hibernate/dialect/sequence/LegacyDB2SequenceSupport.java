// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

@Deprecated
public class LegacyDB2SequenceSupport implements SequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getSelectSequenceNextValString(final String sequenceName) {
        return "nextval for " + sequenceName;
    }
    
    @Override
    public String getSelectSequencePreviousValString(final String sequenceName) throws MappingException {
        return "prevval for " + sequenceName;
    }
    
    @Override
    public String getSequenceNextValString(final String sequenceName) {
        return "values " + this.getSelectSequenceNextValString(sequenceName);
    }
    
    @Override
    public String getSequencePreviousValString(final String sequenceName) throws MappingException {
        return "values " + this.getSelectSequencePreviousValString(sequenceName);
    }
    
    @Override
    public String getDropSequenceString(final String sequenceName) {
        return "drop sequence " + sequenceName + " restrict";
    }
    
    static {
        INSTANCE = new LegacyDB2SequenceSupport();
    }
}
