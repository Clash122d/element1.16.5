// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

public final class HSQLSequenceSupport extends ANSISequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getCreateSequenceString(final String sequenceName) {
        return "create sequence " + sequenceName + " start with 1";
    }
    
    @Override
    public String getCreateSequenceString(final String sequenceName, final int initialValue, final int incrementSize) {
        return "create sequence " + sequenceName + " start with " + initialValue + " increment by " + incrementSize;
    }
    
    @Override
    public String getDropSequenceString(final String sequenceName) {
        return "drop sequence " + sequenceName + " if exists";
    }
    
    @Override
    public String getSequenceNextValString(final String sequenceName) {
        return "call " + this.getSelectSequenceNextValString(sequenceName);
    }
    
    @Override
    public String getSequencePreviousValString(final String sequenceName) {
        return "call " + this.getSelectSequencePreviousValString(sequenceName);
    }
    
    static {
        INSTANCE = new HSQLSequenceSupport();
    }
}
