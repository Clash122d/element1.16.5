// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class Order<X>
{
    private final SortDirection order;
    private final SingularAttribute<X, ?> attribute;
    private final Class<X> entityClass;
    private final String attributeName;
    private final NullPrecedence nullPrecedence;
    private final int element;
    private final boolean ignoreCase;
    
    private Order(final SortDirection order, final NullPrecedence nullPrecedence, final SingularAttribute<X, ?> attribute) {
        this.order = order;
        this.attribute = attribute;
        this.attributeName = attribute.getName();
        this.entityClass = (Class<X>)attribute.getDeclaringType().getJavaType();
        this.nullPrecedence = nullPrecedence;
        this.element = 1;
        this.ignoreCase = false;
    }
    
    private Order(final SortDirection order, final NullPrecedence nullPrecedence, final SingularAttribute<X, ?> attribute, final boolean ignoreCase) {
        this.order = order;
        this.attribute = attribute;
        this.attributeName = attribute.getName();
        this.entityClass = (Class<X>)attribute.getDeclaringType().getJavaType();
        this.nullPrecedence = nullPrecedence;
        this.element = 1;
        this.ignoreCase = ignoreCase;
    }
    
    private Order(final SortDirection order, final NullPrecedence nullPrecedence, final Class<X> entityClass, final String attributeName) {
        this.order = order;
        this.entityClass = entityClass;
        this.attributeName = attributeName;
        this.attribute = null;
        this.nullPrecedence = nullPrecedence;
        this.element = 1;
        this.ignoreCase = false;
    }
    
    private Order(final SortDirection order, final NullPrecedence nullPrecedence, final int element) {
        this.order = order;
        this.entityClass = null;
        this.attributeName = null;
        this.attribute = null;
        this.nullPrecedence = nullPrecedence;
        this.element = element;
        this.ignoreCase = false;
    }
    
    private Order(final SortDirection order, final NullPrecedence nullPrecedence, final Class<X> entityClass, final String attributeName, final boolean ignoreCase) {
        this.order = order;
        this.entityClass = entityClass;
        this.attributeName = attributeName;
        this.attribute = null;
        this.nullPrecedence = nullPrecedence;
        this.element = 1;
        this.ignoreCase = ignoreCase;
    }
    
    private Order(final SortDirection order, final NullPrecedence nullPrecedence, final int element, final boolean ignoreCase) {
        this.order = order;
        this.entityClass = null;
        this.attributeName = null;
        this.attribute = null;
        this.nullPrecedence = nullPrecedence;
        this.element = element;
        this.ignoreCase = ignoreCase;
    }
    
    private Order(final Order<X> other, final SortDirection order) {
        this.order = order;
        this.attribute = other.attribute;
        this.entityClass = other.entityClass;
        this.attributeName = other.attributeName;
        this.nullPrecedence = other.nullPrecedence;
        this.element = other.element;
        this.ignoreCase = other.ignoreCase;
    }
    
    private Order(final Order<X> other, final boolean ignoreCase) {
        this.order = other.order;
        this.attribute = other.attribute;
        this.entityClass = other.entityClass;
        this.attributeName = other.attributeName;
        this.nullPrecedence = other.nullPrecedence;
        this.element = other.element;
        this.ignoreCase = ignoreCase;
    }
    
    private Order(final Order<X> other, final NullPrecedence nullPrecedence) {
        this.order = other.order;
        this.attribute = other.attribute;
        this.entityClass = other.entityClass;
        this.attributeName = other.attributeName;
        this.nullPrecedence = nullPrecedence;
        this.element = other.element;
        this.ignoreCase = other.ignoreCase;
    }
    
    public static <T> Order<T> asc(final SingularAttribute<T, ?> attribute) {
        return new Order<T>(SortDirection.ASCENDING, NullPrecedence.NONE, attribute);
    }
    
    public static <T> Order<T> desc(final SingularAttribute<T, ?> attribute) {
        return new Order<T>(SortDirection.DESCENDING, NullPrecedence.NONE, attribute);
    }
    
    public static <T> Order<T> by(final SingularAttribute<T, ?> attribute, final SortDirection direction) {
        return new Order<T>(direction, NullPrecedence.NONE, attribute);
    }
    
    public static <T> Order<T> by(final SingularAttribute<T, ?> attribute, final SortDirection direction, final boolean ignoreCase) {
        return new Order<T>(direction, NullPrecedence.NONE, attribute, ignoreCase);
    }
    
    public static <T> Order<T> by(final SingularAttribute<T, ?> attribute, final SortDirection direction, final NullPrecedence nullPrecedence) {
        return new Order<T>(direction, nullPrecedence, attribute);
    }
    
    public static <T> Order<T> asc(final Class<T> entityClass, final String attributeName) {
        return new Order<T>(SortDirection.ASCENDING, NullPrecedence.NONE, entityClass, attributeName);
    }
    
    public static <T> Order<T> desc(final Class<T> entityClass, final String attributeName) {
        return new Order<T>(SortDirection.DESCENDING, NullPrecedence.NONE, entityClass, attributeName);
    }
    
    public static <T> Order<T> by(final Class<T> entityClass, final String attributeName, final SortDirection direction) {
        return new Order<T>(direction, NullPrecedence.NONE, entityClass, attributeName);
    }
    
    public static <T> Order<T> by(final Class<T> entityClass, final String attributeName, final SortDirection direction, final boolean ignoreCase) {
        return new Order<T>(direction, NullPrecedence.NONE, entityClass, attributeName, ignoreCase);
    }
    
    public static <T> Order<T> by(final Class<T> entityClass, final String attributeName, final SortDirection direction, final NullPrecedence nullPrecedence) {
        return new Order<T>(direction, nullPrecedence, entityClass, attributeName);
    }
    
    public static Order<Object[]> asc(final int element) {
        return new Order<Object[]>(SortDirection.ASCENDING, NullPrecedence.NONE, element);
    }
    
    public static Order<Object[]> desc(final int element) {
        return new Order<Object[]>(SortDirection.DESCENDING, NullPrecedence.NONE, element);
    }
    
    public static Order<Object[]> by(final int element, final SortDirection direction) {
        return new Order<Object[]>(direction, NullPrecedence.NONE, element);
    }
    
    public static Order<Object[]> by(final int element, final SortDirection direction, final boolean ignoreCase) {
        return new Order<Object[]>(direction, NullPrecedence.NONE, element, ignoreCase);
    }
    
    public static Order<Object[]> by(final int element, final SortDirection direction, final NullPrecedence nullPrecedence) {
        return new Order<Object[]>(direction, nullPrecedence, element);
    }
    
    public SortDirection getDirection() {
        return this.order;
    }
    
    public NullPrecedence getNullPrecedence() {
        return this.nullPrecedence;
    }
    
    public boolean isCaseInsensitive() {
        return this.ignoreCase;
    }
    
    public SingularAttribute<X, ?> getAttribute() {
        return this.attribute;
    }
    
    public Class<X> getEntityClass() {
        return this.entityClass;
    }
    
    public String getAttributeName() {
        return this.attributeName;
    }
    
    public int getElement() {
        return this.element;
    }
    
    public Order<X> reverse() {
        return new Order<X>(this, this.order.reverse());
    }
    
    public Order<X> ignoringCase() {
        return new Order<X>(this, true);
    }
    
    public Order<X> withNullsFirst() {
        return new Order<X>(this, NullPrecedence.FIRST);
    }
    
    public Order<X> withNullsLast() {
        return new Order<X>(this, NullPrecedence.LAST);
    }
    
    @Override
    public String toString() {
        return this.attributeName + " " + this.order;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o instanceof Order) {
            final Order<?> that = (Order<?>)o;
            return that.order == this.order && that.nullPrecedence == this.nullPrecedence && that.ignoreCase == this.ignoreCase && that.element == this.element && Objects.equals(that.attributeName, this.attributeName) && Objects.equals(that.entityClass, this.entityClass);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.order, this.element, this.attributeName, this.entityClass);
    }
    
    public static <T> List<Order<? super T>> reverse(final List<Order<? super T>> ordering) {
        return ordering.stream().map((Function<? super Object, ?>)Order::reverse).collect((Collector<? super Object, ?, List<Order<? super T>>>)Collectors.toList());
    }
}
