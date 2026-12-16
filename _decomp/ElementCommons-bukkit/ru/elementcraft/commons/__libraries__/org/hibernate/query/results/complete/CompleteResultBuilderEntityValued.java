// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderEntityValued;

public interface CompleteResultBuilderEntityValued extends CompleteResultBuilder, ModelPartReferenceEntity, ResultBuilderEntityValued
{
    EntityMappingType getReferencedPart();
}
