// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

public class NonUniqueResultException extends HibernateException
{
    public NonUniqueResultException(final int resultCount) {
        super("Query did not return a unique result: " + resultCount + " results were returned");
    }
}
