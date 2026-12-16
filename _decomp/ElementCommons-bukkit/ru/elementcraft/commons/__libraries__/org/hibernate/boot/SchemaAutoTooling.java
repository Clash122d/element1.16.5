// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Locale;

public enum SchemaAutoTooling
{
    CREATE, 
    CREATE_DROP, 
    CREATE_ONLY, 
    DROP, 
    UPDATE, 
    VALIDATE, 
    NONE;
    
    public String externalForm() {
        return this.toString().toLowerCase(Locale.ROOT).replace('_', '-');
    }
    
    public static SchemaAutoTooling interpret(String configurationValue) {
        if (configurationValue == null) {
            return null;
        }
        configurationValue = configurationValue.trim();
        if (configurationValue.isEmpty() || SchemaAutoTooling.NONE.externalForm().equals(configurationValue)) {
            return null;
        }
        for (final SchemaAutoTooling value : values()) {
            if (value.externalForm().equals(configurationValue)) {
                return value;
            }
        }
        throw new HibernateException("Unrecognized hibernate.hbm2ddl.auto value: '" + configurationValue + "'.  Supported values include 'create', 'create-drop', 'create-only', 'drop', 'update', 'none' and 'validate'.");
    }
}
