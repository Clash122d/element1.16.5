// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.spi.DotIdentifierSequence;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;

public interface ModelPartContainer extends ModelPart
{
    ModelPart findSubPart(final String p0, final EntityMappingType p1);
    
    default void forEachSubPart(final IndexedConsumer<ModelPart> consumer) {
        this.forEachSubPart(consumer, null);
    }
    
    void forEachSubPart(final IndexedConsumer<ModelPart> p0, final EntityMappingType p1);
    
    void visitSubParts(final Consumer<ModelPart> p0, final EntityMappingType p1);
    
    default ModelPart findByPath(final String path) {
        int nextStart = 0;
        ModelPartContainer modelPartContainer = this;
        int dotIndex;
        while ((dotIndex = path.indexOf(46, nextStart)) != -1) {
            modelPartContainer = (ModelPartContainer)modelPartContainer.findSubPart(path.substring(nextStart, dotIndex), null);
            nextStart = dotIndex + 1;
        }
        return modelPartContainer.findSubPart(path.substring(nextStart), null);
    }
    
    default ModelPart findByPath(final DotIdentifierSequence path) {
        ModelPartContainer modelPartContainer = this;
        DotIdentifierSequence endPart;
        if (path.getParent() != null) {
            final DotIdentifierSequence[] parts = path.getParts();
            final int end = parts.length - 1;
            for (final DotIdentifierSequence part : parts) {
                modelPartContainer = (ModelPartContainer)modelPartContainer.findSubPart(part.getLocalName(), null);
            }
            endPart = parts[end];
        }
        else {
            endPart = path;
        }
        return modelPartContainer.findSubPart(endPart.getLocalName(), null);
    }
}
