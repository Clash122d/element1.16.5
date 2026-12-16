// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;

public enum TrimSpec
{
    LEADING, 
    TRAILING, 
    BOTH;
    
    public static TrimSpec fromCriteriaTrimSpec(final CriteriaBuilder.Trimspec jpaTs) {
        if (jpaTs == null) {
            return null;
        }
        switch (jpaTs) {
            case BOTH: {
                return TrimSpec.BOTH;
            }
            case LEADING: {
                return TrimSpec.LEADING;
            }
            case TRAILING: {
                return TrimSpec.TRAILING;
            }
            default: {
                throw new AssertionFailure("Unrecognized JPA TrimSpec");
            }
        }
    }
    
    public String toSqlText() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
