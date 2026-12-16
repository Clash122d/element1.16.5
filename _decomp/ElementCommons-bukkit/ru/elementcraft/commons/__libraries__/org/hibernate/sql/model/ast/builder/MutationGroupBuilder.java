// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationGroupStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationGroupSingle;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationGroupNone;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.function.Consumer;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;

public class MutationGroupBuilder implements SelectableConsumer
{
    private final MutationType mutationType;
    private final EntityMutationTarget mutationTarget;
    private final Map<String, TableMutationBuilder<?>> tableMutationBuilderMap;
    
    public MutationGroupBuilder(final MutationType mutationType, final EntityMutationTarget mutationTarget) {
        this.mutationType = mutationType;
        this.mutationTarget = mutationTarget;
        this.tableMutationBuilderMap = new LinkedHashMap<String, TableMutationBuilder<?>>();
    }
    
    public MutationType getMutationType() {
        return this.mutationType;
    }
    
    public EntityMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    public <B extends TableMutationBuilder<?>> B findTableDetailsBuilder(final String name) {
        return (B)this.tableMutationBuilderMap.get(name);
    }
    
    public <B extends TableMutationBuilder<?>> B getTableDetailsBuilder(final String name) {
        final B builder = (B)this.findTableDetailsBuilder(name);
        if (builder == null) {
            throw new RuntimeException("Expecting already existing TableMutationBuilder : " + name);
        }
        return builder;
    }
    
    public void addTableDetailsBuilder(final TableMutationBuilder<?> builder) {
        this.tableMutationBuilderMap.put(builder.getMutatingTable().getTableName(), builder);
    }
    
    public void forEachTableMutationBuilder(final Consumer<TableMutationBuilder<?>> consumer) {
        this.tableMutationBuilderMap.forEach((name, mutationBuilder) -> consumer.accept(mutationBuilder));
    }
    
    @Override
    public void accept(final int selectionIndex, final SelectableMapping selectableMapping) {
        final AbstractEntityPersister entityPersister = (AbstractEntityPersister)this.mutationTarget.getTargetPart().getEntityPersister();
        final String tableNameForMutation = entityPersister.physicalTableNameForMutation(selectableMapping);
        final ColumnValuesTableMutationBuilder mutationBuilder = this.findTableDetailsBuilder(tableNameForMutation);
        mutationBuilder.addValueColumn(selectableMapping);
    }
    
    public MutationGroup buildMutationGroup() {
        if (this.tableMutationBuilderMap.isEmpty()) {
            throw new IllegalStateException(String.format(Locale.ROOT, "Mutation group contained no table mutations - %s : `%s`", this.mutationType, this.mutationTarget.getNavigableRole().getFullPath()));
        }
        if (this.tableMutationBuilderMap.size() == 1) {
            final TableMutationBuilder<?> tableMutationBuilder = (TableMutationBuilder<?>)this.tableMutationBuilderMap.entrySet().iterator().next().getValue();
            final TableMutation<?> mutation = (TableMutation<?>)tableMutationBuilder.buildMutation();
            if (mutation == null) {
                return new MutationGroupNone(this.mutationType, this.mutationTarget);
            }
            return new MutationGroupSingle(this.mutationType, this.mutationTarget, mutation);
        }
        else {
            final ArrayList<TableMutation<?>> tableMutations = new ArrayList<TableMutation<?>>(this.tableMutationBuilderMap.size());
            this.tableMutationBuilderMap.forEach((name, tableDetailsBuilder) -> {
                final TableMutation<?> tableMutation = tableDetailsBuilder.buildMutation();
                if (tableMutation != null) {
                    tableMutations.add(tableMutation);
                }
                return;
            });
            if (tableMutations.isEmpty()) {
                return new MutationGroupNone(this.mutationType, this.mutationTarget);
            }
            if (tableMutations.size() == 1) {
                return new MutationGroupSingle(this.mutationType, this.mutationTarget, tableMutations.get(0));
            }
            return new MutationGroupStandard(this.mutationType, this.mutationTarget, tableMutations);
        }
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "MutationGroupBuilder( %s:`%s` )", this.mutationType.name(), this.mutationTarget.getNavigableRole().getFullPath());
    }
}
