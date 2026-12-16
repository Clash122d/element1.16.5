// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

public final class H2V2SequenceSupport extends ANSISequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getDropSequenceString(final String sequenceName) {
        return "drop sequence if exists " + sequenceName;
    }
    
    static {
        INSTANCE = new H2V2SequenceSupport();
    }
}
