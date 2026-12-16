// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class ConfigurationException extends HibernateException
{
    public ConfigurationException(final String string, final Throwable root) {
        super(string, root);
    }
    
    public ConfigurationException(final String s) {
        super(s);
    }
}
