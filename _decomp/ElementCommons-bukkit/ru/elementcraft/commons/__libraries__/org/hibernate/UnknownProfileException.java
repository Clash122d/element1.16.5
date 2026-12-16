// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class UnknownProfileException extends HibernateException
{
    private final String name;
    
    public UnknownProfileException(final String name) {
        super("No fetch profile named '" + name);
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
