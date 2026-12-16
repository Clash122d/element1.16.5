// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.DatabaseVersion;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public final class OracleSequenceSupport extends NextvalSequenceSupport
{
    @Deprecated(forRemoval = true)
    public static final SequenceSupport INSTANCE;
    private final boolean requiresFromDual;
    private final boolean supportsIfExists;
    
    public static SequenceSupport getInstance(final Dialect dialect) {
        return new OracleSequenceSupport(dialect.getVersion());
    }
    
    public OracleSequenceSupport(final DatabaseVersion version) {
        this(version.isBefore(23), version.isSameOrAfter(23));
    }
    
    OracleSequenceSupport(final boolean requiresFromDual, final boolean supportsIfExists) {
        this.requiresFromDual = requiresFromDual;
        this.supportsIfExists = supportsIfExists;
    }
    
    @Override
    public String getFromDual() {
        return this.requiresFromDual ? " from dual" : "";
    }
    
    @Override
    public boolean sometimesNeedsStartingValue() {
        return true;
    }
    
    @Override
    public String getDropSequenceString(final String sequenceName) throws MappingException {
        return "drop sequence " + (this.supportsIfExists ? "if exists " : "") + sequenceName;
    }
    
    static {
        INSTANCE = new OracleSequenceSupport(true, false);
    }
}
