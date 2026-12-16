// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation;

import java.util.Iterator;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Set;

public enum ValidationMode
{
    AUTO("auto"), 
    CALLBACK("callback"), 
    NONE("none"), 
    DDL("ddl");
    
    private final String externalForm;
    
    private ValidationMode(final String externalForm) {
        this.externalForm = externalForm;
    }
    
    public static Set<ValidationMode> getModes(final Object modeProperty) {
        final Set<ValidationMode> modes = (Set<ValidationMode>)CollectionHelper.setOfSize(3);
        if (modeProperty == null) {
            modes.add(ValidationMode.AUTO);
        }
        else {
            for (final String modeInString : modeProperty.toString().split(",")) {
                modes.add(getMode(modeInString));
            }
        }
        if (modes.size() > 1 && (modes.contains(ValidationMode.AUTO) || modes.contains(ValidationMode.NONE))) {
            throw new HibernateException("Incompatible validation modes mixed: " + loggable(modes));
        }
        return modes;
    }
    
    private static ValidationMode getMode(final String modeProperty) {
        if (modeProperty == null || modeProperty.length() == 0) {
            return ValidationMode.AUTO;
        }
        try {
            return valueOf(modeProperty.trim().toUpperCase(Locale.ROOT));
        }
        catch (final IllegalArgumentException e) {
            throw new HibernateException("Unknown validation mode in jakarta.persistence.validation.mode: " + modeProperty);
        }
    }
    
    public static String loggable(final Set<ValidationMode> modes) {
        if (modes == null || modes.isEmpty()) {
            return "[<empty>]";
        }
        final StringBuilder buffer = new StringBuilder("[");
        String sep = "";
        for (final ValidationMode mode : modes) {
            buffer.append(sep).append(mode.externalForm);
            sep = ", ";
        }
        return buffer.append("]").toString();
    }
}
