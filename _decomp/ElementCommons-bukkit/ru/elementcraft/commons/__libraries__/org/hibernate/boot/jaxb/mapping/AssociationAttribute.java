// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

public interface AssociationAttribute extends PersistentAttribute, FetchableAttribute
{
    JaxbJoinTable getJoinTable();
    
    void setJoinTable(final JaxbJoinTable p0);
    
    JaxbCascadeType getCascade();
    
    void setCascade(final JaxbCascadeType p0);
    
    String getTargetEntity();
    
    void setTargetEntity(final String p0);
}
