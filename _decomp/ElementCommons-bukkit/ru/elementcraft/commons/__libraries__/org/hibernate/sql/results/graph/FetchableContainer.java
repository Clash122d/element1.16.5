// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MutableInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;

public interface FetchableContainer extends ModelPartContainer
{
    default int getNumberOfKeyFetchables() {
        return 0;
    }
    
    int getNumberOfFetchables();
    
    default int getNumberOfFetchableKeys() {
        return this.getNumberOfFetchables();
    }
    
    default Fetchable getKeyFetchable(final int position) {
        final List<Fetchable> fetchables = new ArrayList<Fetchable>(this.getNumberOfKeyFetchables());
        this.visitKeyFetchables(fetchable -> fetchables.add(fetchable), null);
        return fetchables.get(position);
    }
    
    default Fetchable getFetchable(final int position) {
        final List<Fetchable> fetchables = new ArrayList<Fetchable>(this.getNumberOfFetchables());
        this.visitFetchables(fetchable -> fetchables.add(fetchable), null);
        return fetchables.get(position);
    }
    
    default void visitKeyFetchables(final Consumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
    }
    
    default void visitKeyFetchables(final IndexedConsumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        this.visitKeyFetchables(0, fetchableConsumer, treatTargetType);
    }
    
    default void visitKeyFetchables(final int offset, final IndexedConsumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
    }
    
    default void visitFetchables(final Consumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        this.visitSubParts((Consumer<ModelPart>)fetchableConsumer, treatTargetType);
    }
    
    default void visitFetchables(final IndexedConsumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        this.visitFetchables(0, fetchableConsumer, treatTargetType);
    }
    
    default void visitFetchables(final int offset, final IndexedConsumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        final MutableInteger index = new MutableInteger(offset);
        this.visitSubParts(modelPart -> fetchableConsumer.accept(index.getAndIncrement(), modelPart), treatTargetType);
    }
    
    default int getSelectableIndex(final String selectableName) {
        final MutableInteger position = new MutableInteger(-1);
        this.forEachSelectable((selectionIndex, selectableMapping) -> {
            if (selectableMapping.getSelectableName().equals(selectableName)) {
                position.set(selectionIndex);
            }
            return;
        });
        return position.get();
    }
}
