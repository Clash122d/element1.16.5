// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping;

import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;

public interface CollectionAttribute extends FetchableAttribute
{
    JaxbPluralFetchMode getFetchMode();
    
    void setFetchMode(final JaxbPluralFetchMode p0);
    
    String getOrderBy();
    
    void setOrderBy(final String p0);
    
    JaxbOrderColumn getOrderColumn();
    
    void setOrderColumn(final JaxbOrderColumn p0);
    
    String getSort();
    
    void setSort(final String p0);
    
    JaxbMapKey getMapKey();
    
    void setMapKey(final JaxbMapKey p0);
    
    JaxbMapKeyClass getMapKeyClass();
    
    void setMapKeyClass(final JaxbMapKeyClass p0);
    
    TemporalType getMapKeyTemporal();
    
    void setMapKeyTemporal(final TemporalType p0);
    
    EnumType getMapKeyEnumerated();
    
    void setMapKeyEnumerated(final EnumType p0);
    
    List<JaxbAttributeOverride> getMapKeyAttributeOverride();
    
    List<JaxbConvert> getMapKeyConvert();
    
    JaxbMapKeyColumn getMapKeyColumn();
    
    void setMapKeyColumn(final JaxbMapKeyColumn p0);
    
    List<JaxbMapKeyJoinColumn> getMapKeyJoinColumn();
    
    JaxbForeignKey getMapKeyForeignKey();
    
    void setMapKeyForeignKey(final JaxbForeignKey p0);
}
