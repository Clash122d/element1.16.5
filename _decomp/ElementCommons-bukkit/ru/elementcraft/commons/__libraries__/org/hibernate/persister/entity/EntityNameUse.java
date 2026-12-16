// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public final class EntityNameUse
{
    public static final EntityNameUse PROJECTION;
    public static final EntityNameUse EXPRESSION;
    public static final EntityNameUse TREAT;
    public static final EntityNameUse BASE_TREAT;
    public static final EntityNameUse OPTIONAL_TREAT;
    public static final EntityNameUse FILTER;
    private final UseKind kind;
    private final Boolean requiresRestriction;
    
    private EntityNameUse(final UseKind kind, final Boolean requiresRestriction) {
        this.kind = kind;
        this.requiresRestriction = requiresRestriction;
    }
    
    private static EntityNameUse get(final UseKind kind) {
        switch (kind) {
            case PROJECTION: {
                return EntityNameUse.PROJECTION;
            }
            case EXPRESSION: {
                return EntityNameUse.EXPRESSION;
            }
            case TREAT: {
                return EntityNameUse.TREAT;
            }
            case FILTER: {
                return EntityNameUse.FILTER;
            }
            default: {
                throw new IllegalArgumentException("Unknown kind: " + kind);
            }
        }
    }
    
    public UseKind getKind() {
        return this.kind;
    }
    
    public boolean requiresRestriction() {
        return this.requiresRestriction != Boolean.FALSE;
    }
    
    public EntityNameUse stronger(final EntityNameUse other) {
        if (other == null || this.kind.isStrongerThan(other.kind)) {
            return this;
        }
        if (this.kind == other.kind && this.kind == UseKind.TREAT) {
            return (this.requiresRestriction == null) ? other : this;
        }
        return other.kind.isStrongerThan(this.kind) ? other : get(other.kind);
    }
    
    public EntityNameUse weaker(final EntityNameUse other) {
        if (other == null || this.kind.isWeakerThan(other.kind)) {
            return this;
        }
        if (this.kind == other.kind && this.kind == UseKind.TREAT) {
            return (this.requiresRestriction == null) ? other : this;
        }
        return other.kind.isWeakerThan(this.kind) ? other : get(other.kind);
    }
    
    static {
        PROJECTION = new EntityNameUse(UseKind.PROJECTION, true);
        EXPRESSION = new EntityNameUse(UseKind.EXPRESSION, true);
        TREAT = new EntityNameUse(UseKind.TREAT, true);
        BASE_TREAT = new EntityNameUse(UseKind.TREAT, null);
        OPTIONAL_TREAT = new EntityNameUse(UseKind.TREAT, false);
        FILTER = new EntityNameUse(UseKind.FILTER, true);
    }
    
    public enum UseKind
    {
        PROJECTION, 
        EXPRESSION, 
        TREAT, 
        FILTER;
        
        public boolean isStrongerThan(final UseKind other) {
            return this.ordinal() > other.ordinal();
        }
        
        public UseKind stronger(final UseKind other) {
            return (other == null || this.isStrongerThan(other)) ? this : other;
        }
        
        public boolean isWeakerThan(final UseKind other) {
            return this.ordinal() < other.ordinal();
        }
        
        public UseKind weaker(final UseKind other) {
            return (other == null || this.isWeakerThan(other)) ? this : other;
        }
    }
}
