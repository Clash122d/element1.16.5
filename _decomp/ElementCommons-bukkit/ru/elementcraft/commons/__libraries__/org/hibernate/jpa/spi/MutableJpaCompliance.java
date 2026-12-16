// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi;

public interface MutableJpaCompliance extends JpaCompliance
{
    void setCascadeCompliance(final boolean p0);
    
    void setListCompliance(final boolean p0);
    
    void setOrderByMappingCompliance(final boolean p0);
    
    void setProxyCompliance(final boolean p0);
    
    void setQueryCompliance(final boolean p0);
    
    void setTransactionCompliance(final boolean p0);
    
    void setClosedCompliance(final boolean p0);
    
    void setCachingCompliance(final boolean p0);
    
    void setGeneratorNameScopeCompliance(final boolean p0);
    
    void setLoadByIdCompliance(final boolean p0);
    
    JpaCompliance immutableCopy();
}
