// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public final class H2V1SequenceSupport implements SequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getDropSequenceString(final String sequenceName) {
        return "drop sequence if exists " + sequenceName;
    }
    
    @Override
    public String getSelectSequenceNextValString(final String sequenceName) {
        return sequenceName + ".nextval";
    }
    
    @Override
    public String getSelectSequencePreviousValString(final String sequenceName) throws MappingException {
        return sequenceName + ".currval";
    }
    
    static {
        INSTANCE = new H2V1SequenceSupport();
    }
}
