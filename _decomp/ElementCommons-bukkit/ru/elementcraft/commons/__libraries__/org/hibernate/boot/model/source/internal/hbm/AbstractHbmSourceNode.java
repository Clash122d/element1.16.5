// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmHibernateMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;

public abstract class AbstractHbmSourceNode
{
    private final MappingDocument sourceMappingDocument;
    
    protected AbstractHbmSourceNode(final MappingDocument sourceMappingDocument) {
        this.sourceMappingDocument = sourceMappingDocument;
    }
    
    protected MappingDocument sourceMappingDocument() {
        return this.sourceMappingDocument;
    }
    
    protected HbmLocalMetadataBuildingContext metadataBuildingContext() {
        return this.sourceMappingDocument;
    }
    
    protected Origin origin() {
        return this.sourceMappingDocument().getOrigin();
    }
    
    protected JaxbHbmHibernateMapping mappingRoot() {
        return this.sourceMappingDocument().getDocumentRoot();
    }
}
