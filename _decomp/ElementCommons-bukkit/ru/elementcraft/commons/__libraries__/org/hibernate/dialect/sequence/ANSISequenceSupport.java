// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class ANSISequenceSupport implements SequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public final String getSelectSequenceNextValString(final String sequenceName) {
        return "next value for " + sequenceName;
    }
    
    @Override
    public String getSelectSequencePreviousValString(final String sequenceName) throws MappingException {
        return "current value for " + sequenceName;
    }
    
    static {
        INSTANCE = new ANSISequenceSupport();
    }
}
