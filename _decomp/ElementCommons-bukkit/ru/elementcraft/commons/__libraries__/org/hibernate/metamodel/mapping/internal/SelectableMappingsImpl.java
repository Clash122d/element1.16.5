// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.SqmFunctionRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;

public class SelectableMappingsImpl implements SelectableMappings
{
    private final SelectableMapping[] selectableMappings;
    
    public SelectableMappingsImpl(final SelectableMapping[] selectableMappings) {
        this.selectableMappings = selectableMappings;
    }
    
    private static void resolveJdbcMappings(final List<JdbcMapping> jdbcMappings, final Mapping mapping, final Type valueType) {
        Type keyType;
        if (valueType instanceof EntityType) {
            keyType = ((EntityType)valueType).getIdentifierOrUniqueKeyType(mapping);
        }
        else {
            keyType = valueType;
        }
        if (keyType instanceof CompositeType) {
            final Type[] subtypes2;
            final Type[] subtypes = subtypes2 = ((CompositeType)keyType).getSubtypes();
            for (final Type subtype : subtypes2) {
                resolveJdbcMappings(jdbcMappings, mapping, subtype);
            }
        }
        else {
            jdbcMappings.add((JdbcMapping)keyType);
        }
    }
    
    public static SelectableMappings from(final String containingTableExpression, final Value value, final int[] propertyOrder, final Mapping mapping, final TypeConfiguration typeConfiguration, final boolean[] insertable, final boolean[] updateable, final Dialect dialect, final SqmFunctionRegistry sqmFunctionRegistry, final RuntimeModelCreationContext creationContext) {
        if (insertable.length == 0) {
            return from(containingTableExpression, value, propertyOrder, mapping, typeConfiguration, dialect, sqmFunctionRegistry, creationContext);
        }
        final List<JdbcMapping> jdbcMappings = new ArrayList<JdbcMapping>();
        resolveJdbcMappings(jdbcMappings, mapping, value.getType());
        final List<Selectable> selectables = value.getVirtualSelectables();
        final SelectableMapping[] selectableMappings = new SelectableMapping[jdbcMappings.size()];
        for (int i = 0; i < selectables.size(); ++i) {
            selectableMappings[propertyOrder[i]] = SelectableMappingImpl.from(containingTableExpression, selectables.get(i), jdbcMappings.get(propertyOrder[i]), typeConfiguration, insertable[i], updateable[i], false, dialect, sqmFunctionRegistry, creationContext);
        }
        return new SelectableMappingsImpl(selectableMappings);
    }
    
    private static SelectableMappings from(final String containingTableExpression, final Value value, final int[] propertyOrder, final Mapping mapping, final TypeConfiguration typeConfiguration, final Dialect dialect, final SqmFunctionRegistry sqmFunctionRegistry, final RuntimeModelCreationContext creationContext) {
        final List<JdbcMapping> jdbcMappings = new ArrayList<JdbcMapping>();
        resolveJdbcMappings(jdbcMappings, mapping, value.getType());
        final List<Selectable> selectables = value.getVirtualSelectables();
        final SelectableMapping[] selectableMappings = new SelectableMapping[jdbcMappings.size()];
        for (int i = 0; i < selectables.size(); ++i) {
            selectableMappings[propertyOrder[i]] = SelectableMappingImpl.from(containingTableExpression, selectables.get(i), jdbcMappings.get(propertyOrder[i]), typeConfiguration, false, false, false, dialect, sqmFunctionRegistry, creationContext);
        }
        return new SelectableMappingsImpl(selectableMappings);
    }
    
    public static SelectableMappings from(final EmbeddableMappingType embeddableMappingType) {
        final int propertySpan = embeddableMappingType.getNumberOfAttributeMappings();
        final List<SelectableMapping> selectableMappings = (List<SelectableMapping>)CollectionHelper.arrayList(propertySpan);
        embeddableMappingType.forEachAttributeMapping((index, attributeMapping) -> attributeMapping.forEachSelectable((columnIndex, selection) -> selectableMappings.add(selection)));
        return new SelectableMappingsImpl(selectableMappings.toArray(new SelectableMapping[0]));
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        return this.selectableMappings[columnIndex];
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.selectableMappings.length;
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        for (int i = 0; i < this.selectableMappings.length; ++i) {
            consumer.accept(offset + i, this.selectableMappings[i]);
        }
        return this.selectableMappings.length;
    }
}
