// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.List;

public interface AttributesContainer
{
    List<JaxbBasic> getBasicAttributes();
    
    List<JaxbEmbedded> getEmbeddedAttributes();
    
    List<JaxbOneToOne> getOneToOneAttributes();
    
    List<JaxbManyToOne> getManyToOneAttributes();
    
    List<JaxbHbmAnyMapping> getDiscriminatedAssociations();
    
    List<JaxbElementCollection> getElementCollectionAttributes();
    
    List<JaxbOneToMany> getOneToManyAttributes();
    
    List<JaxbManyToMany> getManyToManyAttributes();
    
    List<JaxbHbmManyToAny> getPluralDiscriminatedAssociations();
    
    List<JaxbTransient> getTransients();
}
