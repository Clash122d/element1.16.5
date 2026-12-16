// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public class NoSequenceSupport implements SequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public boolean supportsSequences() {
        return false;
    }
    
    @Override
    public boolean supportsPooledSequences() {
        return false;
    }
    
    @Override
    public String getSequenceNextValString(final String sequenceName) throws MappingException {
        throw new MappingException("dialect does not support sequences");
    }
    
    @Override
    public String getSequenceNextValString(final String sequenceName, final int increment) throws MappingException {
        throw new MappingException("dialect does not support sequences");
    }
    
    @Override
    public String getSelectSequenceNextValString(final String sequenceName) throws MappingException {
        throw new MappingException("dialect does not support sequences");
    }
    
    @Override
    public String[] getCreateSequenceStrings(final String sequenceName, final int initialValue, final int incrementSize) throws MappingException {
        throw new MappingException("dialect does not support sequences");
    }
    
    @Override
    public String getCreateSequenceString(final String sequenceName) throws MappingException {
        throw new MappingException("dialect does not support sequences");
    }
    
    @Override
    public String getCreateSequenceString(final String sequenceName, final int initialValue, final int incrementSize) throws MappingException {
        throw new MappingException("dialect does not support sequences");
    }
    
    @Override
    public String[] getDropSequenceStrings(final String sequenceName) throws MappingException {
        throw new MappingException("dialect does not support sequences");
    }
    
    @Override
    public String getDropSequenceString(final String sequenceName) throws MappingException {
        throw new MappingException("dialect does not support sequences");
    }
    
    static {
        INSTANCE = new NoSequenceSupport();
    }
}
