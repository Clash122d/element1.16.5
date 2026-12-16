// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class SQLServer16SequenceSupport extends SQLServerSequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getDropSequenceString(final String sequenceName) throws MappingException {
        return "drop sequence if exists " + sequenceName;
    }
    
    static {
        INSTANCE = new SQLServer16SequenceSupport();
    }
}
