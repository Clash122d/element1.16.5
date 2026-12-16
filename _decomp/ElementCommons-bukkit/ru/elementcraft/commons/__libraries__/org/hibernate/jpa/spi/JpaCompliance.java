// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi;

public interface JpaCompliance
{
    boolean isJpaQueryComplianceEnabled();
    
    boolean isJpaTransactionComplianceEnabled();
    
    @Deprecated(since = "6.0")
    boolean isJpaListComplianceEnabled();
    
    boolean isJpaClosedComplianceEnabled();
    
    boolean isJpaCascadeComplianceEnabled();
    
    boolean isJpaProxyComplianceEnabled();
    
    boolean isJpaCacheComplianceEnabled();
    
    boolean isGlobalGeneratorScopeEnabled();
    
    boolean isJpaOrderByMappingComplianceEnabled();
    
    boolean isLoadByIdComplianceEnabled();
}
