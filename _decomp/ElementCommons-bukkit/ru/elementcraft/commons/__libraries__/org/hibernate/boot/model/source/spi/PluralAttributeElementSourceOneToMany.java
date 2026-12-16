// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public interface PluralAttributeElementSourceOneToMany extends PluralAttributeElementSourceAssociation
{
    String getReferencedEntityName();
    
    boolean isIgnoreNotFound();
    
    String getXmlNodeName();
}
