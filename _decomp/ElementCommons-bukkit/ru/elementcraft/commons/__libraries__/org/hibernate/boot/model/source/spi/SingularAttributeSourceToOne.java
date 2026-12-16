// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.ForeignKeyDirection;

public interface SingularAttributeSourceToOne extends SingularAttributeSource, ForeignKeyContributingSource, FetchableAttributeSource, AssociationSource, CascadeStyleSource
{
    String getReferencedEntityAttributeName();
    
    String getReferencedEntityName();
    
    ForeignKeyDirection getForeignKeyDirection();
    
    FetchCharacteristicsSingularAssociation getFetchCharacteristics();
    
    boolean isUnique();
    
    Boolean isEmbedXml();
}
