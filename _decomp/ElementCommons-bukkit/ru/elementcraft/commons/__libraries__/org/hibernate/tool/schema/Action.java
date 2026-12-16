// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema;

public enum Action
{
    NONE, 
    CREATE_ONLY, 
    DROP, 
    CREATE, 
    CREATE_DROP, 
    VALIDATE, 
    UPDATE, 
    TRUNCATE;
    
    public static final String ACTION_NONE = "none";
    public static final String ACTION_DROP = "drop";
    public static final String ACTION_CREATE_ONLY = "create-only";
    public static final String ACTION_CREATE = "create";
    public static final String ACTION_CREATE_THEN_DROP = "create-drop";
    public static final String ACTION_VALIDATE = "validate";
    public static final String ACTION_UPDATE = "update";
    public static final String SPEC_ACTION_NONE = "none";
    public static final String SPEC_ACTION_DROP = "drop";
    public static final String SPEC_ACTION_CREATE = "create";
    public static final String SPEC_ACTION_DROP_AND_CREATE = "drop-and-create";
    
    public String getExternalJpaName() {
        switch (this) {
            case NONE: {
                return "none";
            }
            case CREATE_ONLY: {
                return "create";
            }
            case DROP: {
                return "drop";
            }
            case CREATE: {
                return "drop-and-create";
            }
            default: {
                return null;
            }
        }
    }
    
    public String getExternalHbm2ddlName() {
        switch (this) {
            case NONE: {
                return "none";
            }
            case CREATE_ONLY: {
                return "create-only";
            }
            case DROP: {
                return "drop";
            }
            case CREATE: {
                return "create";
            }
            case CREATE_DROP: {
                return "create-drop";
            }
            case VALIDATE: {
                return "validate";
            }
            case UPDATE: {
                return "update";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(externalJpaName=" + this.getExternalJpaName() + ", externalHbm2ddlName=" + this.getExternalHbm2ddlName();
    }
    
    public static Action interpretJpaSetting(final Object value) {
        if (value == null) {
            return Action.NONE;
        }
        if (value instanceof Action) {
            return (Action)value;
        }
        final String name = value.toString().trim();
        if (name.isEmpty()) {
            return Action.NONE;
        }
        for (final Action action : values()) {
            final String jpaName = action.getExternalJpaName();
            if (jpaName != null && jpaName.equals(name)) {
                return action;
            }
        }
        for (final Action action : values()) {
            final String hbm2ddlName = action.getExternalHbm2ddlName();
            if (hbm2ddlName != null && hbm2ddlName.equals(name)) {
                return action;
            }
        }
        for (final Action action : values()) {
            if (action.name().equals(name)) {
                return action;
            }
        }
        throw new IllegalArgumentException("Unrecognized JPA schema management action setting: '" + value);
    }
    
    public static Action interpretHbm2ddlSetting(final Object value) {
        if (value == null) {
            return Action.NONE;
        }
        if (value instanceof Action) {
            return (Action)value;
        }
        final String name = value.toString().trim();
        if (name.isEmpty()) {
            return Action.NONE;
        }
        for (final Action action : values()) {
            final String hbm2ddlName = action.getExternalHbm2ddlName();
            if (hbm2ddlName != null && hbm2ddlName.equals(name)) {
                return action;
            }
        }
        for (final Action action : values()) {
            final String jpaName = action.getExternalJpaName();
            if (jpaName != null && jpaName.equals(name)) {
                return action;
            }
        }
        throw new IllegalArgumentException("Unrecognized 'hibernate.hbm2ddl.auto' setting: '" + name);
    }
}
