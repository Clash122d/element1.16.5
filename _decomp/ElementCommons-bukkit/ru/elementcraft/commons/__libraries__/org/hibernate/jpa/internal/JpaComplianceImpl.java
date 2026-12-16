// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;

public class JpaComplianceImpl implements JpaCompliance
{
    private final boolean listCompliance;
    private final boolean orderByMappingCompliance;
    private final boolean proxyCompliance;
    private final boolean globalGeneratorNameScopeCompliance;
    private final boolean queryCompliance;
    private final boolean transactionCompliance;
    private final boolean closedCompliance;
    private final boolean cachingCompliance;
    private final boolean loadByIdCompliance;
    private final boolean cascadeCompliance;
    
    public JpaComplianceImpl(final boolean listCompliance, final boolean orderByMappingCompliance, final boolean proxyCompliance, final boolean globalGeneratorNameScopeCompliance, final boolean queryCompliance, final boolean transactionCompliance, final boolean closedCompliance, final boolean cachingCompliance, final boolean loadByIdCompliance, final boolean cascadeCompliance) {
        this.queryCompliance = queryCompliance;
        this.transactionCompliance = transactionCompliance;
        this.listCompliance = listCompliance;
        this.closedCompliance = closedCompliance;
        this.proxyCompliance = proxyCompliance;
        this.cachingCompliance = cachingCompliance;
        this.globalGeneratorNameScopeCompliance = globalGeneratorNameScopeCompliance;
        this.orderByMappingCompliance = orderByMappingCompliance;
        this.loadByIdCompliance = loadByIdCompliance;
        this.cascadeCompliance = cascadeCompliance;
    }
    
    @Override
    public boolean isJpaQueryComplianceEnabled() {
        return this.queryCompliance;
    }
    
    @Override
    public boolean isJpaTransactionComplianceEnabled() {
        return this.transactionCompliance;
    }
    
    @Override
    public boolean isJpaCascadeComplianceEnabled() {
        return this.cascadeCompliance;
    }
    
    @Override
    public boolean isJpaListComplianceEnabled() {
        return this.listCompliance;
    }
    
    @Override
    public boolean isJpaClosedComplianceEnabled() {
        return this.closedCompliance;
    }
    
    @Override
    public boolean isJpaProxyComplianceEnabled() {
        return this.proxyCompliance;
    }
    
    @Override
    public boolean isJpaCacheComplianceEnabled() {
        return this.cachingCompliance;
    }
    
    @Override
    public boolean isGlobalGeneratorScopeEnabled() {
        return this.globalGeneratorNameScopeCompliance;
    }
    
    @Override
    public boolean isJpaOrderByMappingComplianceEnabled() {
        return this.orderByMappingCompliance;
    }
    
    @Override
    public boolean isLoadByIdComplianceEnabled() {
        return this.loadByIdCompliance;
    }
    
    public static class JpaComplianceBuilder
    {
        private boolean queryCompliance;
        private boolean listCompliance;
        private boolean orderByMappingCompliance;
        private boolean proxyCompliance;
        private boolean globalGeneratorNameScopeCompliance;
        private boolean cachingCompliance;
        private boolean transactionCompliance;
        private boolean closedCompliance;
        private boolean loadByIdCompliance;
        private boolean cascadeCompliance;
        
        public JpaComplianceBuilder setCascadeCompliance(final boolean cascadeCompliance) {
            this.cascadeCompliance = cascadeCompliance;
            return this;
        }
        
        public JpaComplianceBuilder setListCompliance(final boolean listCompliance) {
            this.listCompliance = listCompliance;
            return this;
        }
        
        public JpaComplianceBuilder setOrderByMappingCompliance(final boolean orderByMappingCompliance) {
            this.orderByMappingCompliance = orderByMappingCompliance;
            return this;
        }
        
        public JpaComplianceBuilder setProxyCompliance(final boolean proxyCompliance) {
            this.proxyCompliance = proxyCompliance;
            return this;
        }
        
        public JpaComplianceBuilder setQueryCompliance(final boolean queryCompliance) {
            this.queryCompliance = queryCompliance;
            return this;
        }
        
        public JpaComplianceBuilder setTransactionCompliance(final boolean transactionCompliance) {
            this.transactionCompliance = transactionCompliance;
            return this;
        }
        
        public JpaComplianceBuilder setClosedCompliance(final boolean closedCompliance) {
            this.closedCompliance = closedCompliance;
            return this;
        }
        
        public JpaComplianceBuilder setCachingCompliance(final boolean cachingCompliance) {
            this.cachingCompliance = cachingCompliance;
            return this;
        }
        
        public JpaComplianceBuilder setGlobalGeneratorNameCompliance(final boolean globalGeneratorNameCompliance) {
            this.globalGeneratorNameScopeCompliance = globalGeneratorNameCompliance;
            return this;
        }
        
        public JpaComplianceBuilder setLoadByIdCompliance(final boolean loadByIdCompliance) {
            this.loadByIdCompliance = loadByIdCompliance;
            return this;
        }
        
        JpaCompliance createJpaCompliance() {
            return new JpaComplianceImpl(this.listCompliance, this.orderByMappingCompliance, this.proxyCompliance, this.globalGeneratorNameScopeCompliance, this.queryCompliance, this.transactionCompliance, this.closedCompliance, this.cachingCompliance, this.loadByIdCompliance, this.cascadeCompliance);
        }
    }
}
