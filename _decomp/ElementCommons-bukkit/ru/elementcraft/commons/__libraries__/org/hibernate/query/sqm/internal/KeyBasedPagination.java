// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.IllegalQueryOperationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.Order;
import java.util.List;

public class KeyBasedPagination
{
    static <R> SqmSelectStatement<KeyedResult<R>> paginate(final List<Order<? super R>> keyDefinition, final List<Comparable<?>> keyValues, final SqmSelectStatement<KeyedResult<R>> statement, final NodeBuilder builder) {
        final SqmQuerySpec<?> querySpec = statement.getQuerySpec();
        final List<? extends JpaSelection<?>> items = querySpec.getSelectClause().getSelectionItems();
        if (items.size() != 1) {
            throw new IllegalQueryOperationException("Query has multiple items in the select list");
        }
        final JpaSelection<?> selected = (JpaSelection<?>)items.get(0);
        if (selected instanceof SqmRoot) {
            statement.orderBy(keyDefinition.stream().map(order -> SqmUtil.sortSpecification(statement, order)).collect((Collector<? super Object, ?, List<ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order>>)Collectors.toList()));
            final SqmFrom<?, ?> root = (SqmFrom)selected;
            statement.select((Selection<? extends KeyedResult<R>>)keySelection((List<Order<? super Object>>)keyDefinition, root, selected, builder));
            if (keyValues != null) {
                final SqmPredicate restriction = keyRestriction((List<Order<? super Object>>)keyDefinition, keyValues, root, builder);
                final SqmPredicate queryWhere = querySpec.getRestriction();
                statement.where((queryWhere == null) ? restriction : builder.and((Expression<Boolean>)queryWhere, (Expression<Boolean>)restriction));
            }
            return statement;
        }
        throw new IllegalQueryOperationException("Select item was not an entity type");
    }
    
    private static <R> SqmPredicate keyRestriction(final List<Order<? super R>> keyDefinition, final List<Comparable<?>> keyValues, final SqmFrom<?, ?> root, final NodeBuilder builder) {
        final List<SqmPath<?>> keyPaths = new ArrayList<SqmPath<?>>();
        for (final Order<? super R> key : keyDefinition) {
            keyPaths.add(root.get(key.getAttributeName()));
        }
        SqmPredicate restriction = null;
        for (int i = 0; i < keyDefinition.size(); ++i) {
            final SortDirection direction = keyDefinition.get(i).getDirection();
            final SqmPath key2 = keyPaths.get(i);
            final Comparable keyValue = keyValues.get(i);
            final List<SqmPath<?>> previousKeys = keyPaths.subList(0, i);
            final SqmPredicate predicate = keyPredicate((Expression<? extends Comparable>)key2, keyValue, direction, previousKeys, keyValues, builder);
            restriction = ((restriction == null) ? predicate : builder.or((Expression<Boolean>)restriction, (Expression<Boolean>)predicate));
        }
        return restriction;
    }
    
    private static <R> JpaCompoundSelection<KeyedResult<R>> keySelection(final List<Order<? super R>> keyDefinition, final SqmFrom<?, ?> root, final JpaSelection<?> selected, final NodeBuilder builder) {
        final List<SqmPath<?>> items = new ArrayList<SqmPath<?>>();
        for (final Order<? super R> key : keyDefinition) {
            if (key.getEntityClass() == null) {
                throw new IllegalQueryOperationException("Key-based pagination based on select list items is not yet supported");
            }
            if (!key.getEntityClass().isAssignableFrom(selected.getJavaType())) {
                throw new IllegalQueryOperationException("Select item was of wrong entity type");
            }
            items.add(root.get(key.getAttributeName()));
        }
        return keyedResultConstructor(selected, builder, items);
    }
    
    private static <R> JpaCompoundSelection<KeyedResult<R>> keyedResultConstructor(final JpaSelection<?> selected, final NodeBuilder builder, final List<SqmPath<?>> newItems) {
        final Class<KeyedResult<R>> resultClass = (Class<KeyedResult<R>>)KeyedResult.class;
        return builder.construct(resultClass, Arrays.asList(selected, builder.construct(List.class, newItems)));
    }
    
    private static <C extends Comparable<? super C>> SqmPredicate keyPredicate(final Expression<? extends C> key, final C keyValue, final SortDirection direction, final List<SqmPath<?>> previousKeys, final List<Comparable<?>> keyValues, final NodeBuilder builder) {
        SqmPredicate predicate = null;
        switch (direction) {
            case ASCENDING: {
                predicate = builder.greaterThan(key, keyValue);
                break;
            }
            case DESCENDING: {
                predicate = builder.lessThan(key, keyValue);
                break;
            }
            default: {
                throw new AssertionFailure("Unrecognized key direction");
            }
        }
        for (int i = 0; i < previousKeys.size(); ++i) {
            final SqmPath keyPath = previousKeys.get(i);
            predicate = builder.and((Expression<Boolean>)predicate, (Expression<Boolean>)keyPath.equalTo((Object)keyValues.get(i)));
        }
        return predicate;
    }
}
