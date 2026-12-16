// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.internal;

import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryCollectionLoadReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryJoinReturnType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryReturnType;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNativeQueryScalarReturnType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ResultSetMappingBindingDefinition;

public class ImplicitResultSetMappingDefinition implements ResultSetMappingBindingDefinition
{
    private final String name;
    private final List valueMappingSources;
    
    public ImplicitResultSetMappingDefinition(final String resultSetMappingName, final List valueMappingSources) {
        this.name = resultSetMappingName;
        this.valueMappingSources = valueMappingSources;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public List getValueMappingSources() {
        return this.valueMappingSources;
    }
    
    public static class Builder
    {
        private final String queryName;
        private List valueMappingSources;
        
        public Builder(final String queryName) {
            this.queryName = queryName;
        }
        
        public void addReturn(final JaxbHbmNativeQueryScalarReturnType scalarReturn) {
            if (this.valueMappingSources == null) {
                this.valueMappingSources = new ArrayList();
            }
            this.valueMappingSources.add(scalarReturn);
        }
        
        public void addReturn(final JaxbHbmNativeQueryReturnType rootReturn) {
            if (this.valueMappingSources == null) {
                this.valueMappingSources = new ArrayList();
            }
            this.valueMappingSources.add(rootReturn);
        }
        
        public void addReturn(final JaxbHbmNativeQueryJoinReturnType joinReturn) {
            if (this.valueMappingSources == null) {
                this.valueMappingSources = new ArrayList();
            }
            this.valueMappingSources.add(joinReturn);
        }
        
        public void addReturn(final JaxbHbmNativeQueryCollectionLoadReturnType collectionLoadReturn) {
            if (this.valueMappingSources == null) {
                this.valueMappingSources = new ArrayList();
            }
            this.valueMappingSources.add(collectionLoadReturn);
        }
        
        public boolean hasAnyReturns() {
            return CollectionHelper.isNotEmpty(this.valueMappingSources);
        }
        
        public ImplicitResultSetMappingDefinition build() {
            return new ImplicitResultSetMappingDefinition(this.queryName + "-inline-result-set-mapping-def", (List)this.copy((List<Object>)this.valueMappingSources));
        }
        
        private <T> List<T> copy(final List<T> returnBindings) {
            if (returnBindings == null) {
                return Collections.emptyList();
            }
            return Collections.unmodifiableList((List<? extends T>)returnBindings);
        }
    }
}
