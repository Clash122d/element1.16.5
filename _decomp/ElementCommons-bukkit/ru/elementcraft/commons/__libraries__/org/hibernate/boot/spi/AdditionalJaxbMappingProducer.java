// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm.MappingDocument;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.MappingBinder;
import ru.elementcraft.commons.__libraries__.org.jboss.jandex.IndexView;

@Deprecated
public interface AdditionalJaxbMappingProducer
{
    Collection<MappingDocument> produceAdditionalMappings(final MetadataImplementor p0, final IndexView p1, final MappingBinder p2, final MetadataBuildingContext p3);
}
