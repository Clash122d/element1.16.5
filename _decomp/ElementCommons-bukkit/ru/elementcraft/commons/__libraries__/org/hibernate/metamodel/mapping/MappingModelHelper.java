// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.UnionSubclassEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;

public class MappingModelHelper
{
    private MappingModelHelper() {
    }
    
    public static boolean isCompatibleModelPart(final ModelPart attribute1, final ModelPart attribute2) {
        if (attribute1 == attribute2) {
            return true;
        }
        if (attribute1.getClass() != attribute2.getClass() || attribute1.getJavaType() != attribute2.getJavaType()) {
            return false;
        }
        if (attribute1 instanceof Association) {
            final Association association1 = (Association)attribute1;
            final Association association2 = (Association)attribute2;
            return association1.getForeignKeyDescriptor().getAssociationKey().equals(association2.getForeignKeyDescriptor().getAssociationKey());
        }
        if (attribute1 instanceof PluralAttributeMapping) {
            final PluralAttributeMapping plural1 = (PluralAttributeMapping)attribute1;
            final PluralAttributeMapping plural2 = (PluralAttributeMapping)attribute2;
            final CollectionPart element1 = plural1.getElementDescriptor();
            final CollectionPart element2 = plural2.getElementDescriptor();
            final CollectionPart index1 = plural1.getIndexDescriptor();
            final CollectionPart index2 = plural2.getIndexDescriptor();
            return plural1.getKeyDescriptor().getAssociationKey().equals(plural2.getKeyDescriptor().getAssociationKey()) && ((index1 == null && index2 == null) || isCompatibleModelPart(index1, index2)) && isCompatibleModelPart(element1, element2);
        }
        if (attribute1 instanceof EmbeddableValuedModelPart) {
            final EmbeddableValuedModelPart embedded1 = (EmbeddableValuedModelPart)attribute1;
            final EmbeddableValuedModelPart embedded2 = (EmbeddableValuedModelPart)attribute2;
            final EmbeddableMappingType embeddableTypeDescriptor1 = embedded1.getEmbeddableTypeDescriptor();
            final EmbeddableMappingType embeddableTypeDescriptor2 = embedded2.getEmbeddableTypeDescriptor();
            final int numberOfAttributeMappings = embeddableTypeDescriptor1.getNumberOfAttributeMappings();
            if (numberOfAttributeMappings != embeddableTypeDescriptor2.getNumberOfAttributeMappings()) {
                return false;
            }
            for (int i = 0; i < numberOfAttributeMappings; ++i) {
                if (!isCompatibleModelPart(embeddableTypeDescriptor1.getAttributeMapping(i), embeddableTypeDescriptor2.getAttributeMapping(i))) {
                    return false;
                }
            }
            return true;
        }
        else {
            final BasicValuedModelPart basic1 = attribute1.asBasicValuedModelPart();
            if (basic1 != null) {
                final BasicValuedModelPart basic2 = NullnessUtil.castNonNull(attribute2.asBasicValuedModelPart());
                return basic1.getSelectionExpression().equals(basic2.getSelectionExpression()) && (basic1.getContainingTableExpression().equals(basic2.getContainingTableExpression()) || attribute1.findContainingEntityMapping().getEntityPersister() instanceof UnionSubclassEntityPersister);
            }
            return false;
        }
    }
}
