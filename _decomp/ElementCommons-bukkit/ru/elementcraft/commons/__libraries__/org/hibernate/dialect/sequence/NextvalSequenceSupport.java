// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

public class NextvalSequenceSupport implements SequenceSupport
{
    @Override
    public final String getSelectSequenceNextValString(final String sequenceName) {
        return sequenceName + ".nextval";
    }
    
    @Override
    public final String getSelectSequencePreviousValString(final String sequenceName) {
        return sequenceName + ".currval";
    }
}
