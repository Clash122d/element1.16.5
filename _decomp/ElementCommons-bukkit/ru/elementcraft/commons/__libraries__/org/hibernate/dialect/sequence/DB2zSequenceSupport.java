// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

public final class DB2zSequenceSupport implements SequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getFromDual() {
        return " from sysibm.sysdummy1";
    }
    
    @Override
    public String getSelectSequenceNextValString(final String sequenceName) {
        return "nextval for " + sequenceName;
    }
    
    @Override
    public String getSelectSequencePreviousValString(final String sequenceName) {
        return "prevval for " + sequenceName;
    }
    
    @Override
    public String getCreateSequenceString(final String sequenceName) {
        return "create sequence " + sequenceName + " as integer start with 1 increment by 1 minvalue 1 nomaxvalue nocycle nocache";
    }
    
    @Override
    public String getCreateSequenceString(final String sequenceName, final int initialValue, final int incrementSize) {
        return "create sequence " + sequenceName + " as integer start with " + initialValue + " increment by " + incrementSize + " minvalue 1 nomaxvalue nocycle nocache";
    }
    
    static {
        INSTANCE = new DB2zSequenceSupport();
    }
}
