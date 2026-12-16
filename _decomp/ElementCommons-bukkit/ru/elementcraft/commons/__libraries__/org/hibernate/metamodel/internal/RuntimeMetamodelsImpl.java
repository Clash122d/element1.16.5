// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeMetamodelsImplementor;

public class RuntimeMetamodelsImpl implements RuntimeMetamodelsImplementor
{
    private JpaMetamodelImplementor jpaMetamodel;
    private MappingMetamodelImplementor mappingMetamodel;
    
    @Override
    public JpaMetamodelImplementor getJpaMetamodel() {
        return this.jpaMetamodel;
    }
    
    @Override
    public MappingMetamodelImplementor getMappingMetamodel() {
        return this.mappingMetamodel;
    }
    
    @Override
    public EmbeddableValuedModelPart getEmbedded(final String role) {
        throw new UnsupportedOperationException("Locating EmbeddableValuedModelPart by (String) role is not supported");
    }
    
    @Override
    public EmbeddableValuedModelPart getEmbedded(final NavigableRole role) {
        return this.mappingMetamodel.getEmbeddableValuedModelPart(role);
    }
    
    public void setMappingMetamodel(final MappingMetamodelImplementor mappingMetamodel) {
        this.mappingMetamodel = mappingMetamodel;
    }
    
    public void setJpaMetamodel(final JpaMetamodelImplementor jpaMetamodel) {
        this.jpaMetamodel = jpaMetamodel;
    }
}
