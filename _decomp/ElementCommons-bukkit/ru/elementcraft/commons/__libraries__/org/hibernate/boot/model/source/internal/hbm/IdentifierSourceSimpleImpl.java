// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.EntityIdentifierNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SingularAttributeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmRootEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.AttributeSourceContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.IdentifierSourceSimple;

class IdentifierSourceSimpleImpl implements IdentifierSourceSimple
{
    private final SingularIdentifierAttributeSourceImpl attribute;
    private final IdentifierGeneratorDefinition generatorDefinition;
    private final String unsavedValue;
    private final ToolingHintContext toolingHintContext;
    
    public IdentifierSourceSimpleImpl(final RootEntitySourceImpl rootEntitySource) {
        final JaxbHbmRootEntityType jaxbEntityMapping = rootEntitySource.jaxbEntityMapping();
        this.attribute = new SingularIdentifierAttributeSourceImpl(rootEntitySource.sourceMappingDocument(), rootEntitySource, jaxbEntityMapping.getId());
        this.generatorDefinition = EntityHierarchySourceImpl.interpretGeneratorDefinition(rootEntitySource.sourceMappingDocument(), rootEntitySource.getEntityNamingSource(), rootEntitySource.jaxbEntityMapping().getId().getGenerator());
        this.unsavedValue = jaxbEntityMapping.getId().getUnsavedValue();
        this.toolingHintContext = Helper.collectToolingHints(rootEntitySource.getToolingHintContext(), jaxbEntityMapping.getId());
    }
    
    @Override
    public SingularAttributeSource getIdentifierAttributeSource() {
        return this.attribute;
    }
    
    @Override
    public IdentifierGeneratorDefinition getIdentifierGeneratorDescriptor() {
        return this.generatorDefinition;
    }
    
    @Override
    public EntityIdentifierNature getNature() {
        return EntityIdentifierNature.SIMPLE;
    }
    
    @Override
    public String getUnsavedValue() {
        return this.unsavedValue;
    }
    
    @Override
    public ToolingHintContext getToolingHintContext() {
        return this.toolingHintContext;
    }
}
