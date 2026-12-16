// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

public interface ToOneAttribute extends AssociationAttribute
{
    JaxbSingularFetchMode getFetchMode();
    
    void setFetchMode(final JaxbSingularFetchMode p0);
}
