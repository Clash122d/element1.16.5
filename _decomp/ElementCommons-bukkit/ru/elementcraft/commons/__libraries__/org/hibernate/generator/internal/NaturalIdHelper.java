// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public class NaturalIdHelper
{
    public static String[] getNaturalIdPropertyNames(final EntityPersister persister) {
        final int[] naturalIdPropertyIndices = persister.getNaturalIdentifierProperties();
        if (naturalIdPropertyIndices == null) {
            throw new IdentifierGenerationException("entity '" + persister.getEntityName() + "' has no '@NaturalId' property");
        }
        if (persister.getEntityMetamodel().isNaturalIdentifierInsertGenerated()) {
            throw new IdentifierGenerationException("entity '" + persister.getEntityName() + "' has a '@NaturalId' property which is also defined as insert-generated");
        }
        final String[] allPropertyNames = persister.getPropertyNames();
        final String[] propertyNames = new String[naturalIdPropertyIndices.length];
        for (int i = 0; i < naturalIdPropertyIndices.length; ++i) {
            propertyNames[i] = allPropertyNames[naturalIdPropertyIndices[i]];
        }
        return propertyNames;
    }
}
