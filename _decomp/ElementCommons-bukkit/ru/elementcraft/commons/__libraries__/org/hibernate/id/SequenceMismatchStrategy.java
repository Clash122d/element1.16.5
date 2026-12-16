// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public enum SequenceMismatchStrategy
{
    LOG, 
    EXCEPTION, 
    FIX, 
    NONE;
    
    public static SequenceMismatchStrategy interpret(final Object sequenceMismatchStrategy) {
        if (sequenceMismatchStrategy == null) {
            return SequenceMismatchStrategy.EXCEPTION;
        }
        if (sequenceMismatchStrategy instanceof SequenceMismatchStrategy) {
            return (SequenceMismatchStrategy)sequenceMismatchStrategy;
        }
        if (sequenceMismatchStrategy instanceof String) {
            final String sequenceMismatchStrategyString = (String)sequenceMismatchStrategy;
            for (final SequenceMismatchStrategy value : values()) {
                if (value.name().equalsIgnoreCase(sequenceMismatchStrategyString)) {
                    return value;
                }
            }
        }
        throw new HibernateException("Unrecognized sequence.increment_size_mismatch_strategy value : [" + sequenceMismatchStrategy + "].  Supported values include [log], [exception], and [fix].");
    }
}
