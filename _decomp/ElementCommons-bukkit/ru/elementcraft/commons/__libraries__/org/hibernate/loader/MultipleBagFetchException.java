// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class MultipleBagFetchException extends HibernateException
{
    private final List bagRoles;
    
    public MultipleBagFetchException(final List bagRoles) {
        super("cannot simultaneously fetch multiple bags: " + bagRoles);
        this.bagRoles = bagRoles;
    }
    
    public List getBagRoles() {
        return this.bagRoles;
    }
}
