// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class SQLServerSequenceSupport extends ANSISequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getSequencePreviousValString(final String sequenceName) throws MappingException {
        return "select convert(varchar(200),current_value) from sys.sequences where name='" + sequenceName;
    }
    
    static {
        INSTANCE = new SQLServerSequenceSupport();
    }
}
