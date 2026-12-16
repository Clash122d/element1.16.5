// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public interface SequenceSupport
{
    default boolean supportsSequences() {
        return true;
    }
    
    default boolean supportsPooledSequences() {
        return this.supportsSequences();
    }
    
    String getSelectSequenceNextValString(final String p0) throws MappingException;
    
    default String getSelectSequencePreviousValString(final String sequenceName) throws MappingException {
        throw new UnsupportedOperationException("No support for retrieving previous value");
    }
    
    default String getSequenceNextValString(final String sequenceName) throws MappingException {
        return "select " + this.getSelectSequenceNextValString(sequenceName) + this.getFromDual();
    }
    
    default String getSequencePreviousValString(final String sequenceName) throws MappingException {
        return "select " + this.getSelectSequencePreviousValString(sequenceName) + this.getFromDual();
    }
    
    default String getFromDual() {
        return "";
    }
    
    default String getSequenceNextValString(final String sequenceName, final int increment) throws MappingException {
        return this.getSequenceNextValString(sequenceName);
    }
    
    default String[] getCreateSequenceStrings(final String sequenceName, final int initialValue, final int incrementSize) throws MappingException {
        return new String[] { this.getCreateSequenceString(sequenceName, initialValue, incrementSize) };
    }
    
    default String getCreateSequenceString(final String sequenceName) throws MappingException {
        return "create sequence " + sequenceName;
    }
    
    default String getCreateSequenceString(final String sequenceName, final int initialValue, final int incrementSize) throws MappingException {
        if (incrementSize == 0) {
            throw new MappingException("Unable to create the sequence [" + sequenceName + "]: the increment size must not be 0");
        }
        return this.getCreateSequenceString(sequenceName) + this.startingValue(initialValue, incrementSize) + " start with " + initialValue + " increment by " + incrementSize;
    }
    
    default String[] getDropSequenceStrings(final String sequenceName) throws MappingException {
        return new String[] { this.getDropSequenceString(sequenceName) };
    }
    
    default String getDropSequenceString(final String sequenceName) throws MappingException {
        return "drop sequence " + sequenceName;
    }
    
    default boolean sometimesNeedsStartingValue() {
        return false;
    }
    
    default String startingValue(final int initialValue, final int incrementSize) {
        if (this.sometimesNeedsStartingValue()) {
            if (incrementSize > 0 && initialValue <= 0) {
                return " minvalue " + initialValue;
            }
            if (incrementSize < 0 && initialValue >= 0) {
                return " maxvalue " + initialValue;
            }
        }
        return "";
    }
}
