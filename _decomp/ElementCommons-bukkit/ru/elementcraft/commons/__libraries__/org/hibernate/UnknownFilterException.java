// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class UnknownFilterException extends HibernateException
{
    private final String name;
    
    public UnknownFilterException(final String name) {
        super("No filter named '" + name);
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
