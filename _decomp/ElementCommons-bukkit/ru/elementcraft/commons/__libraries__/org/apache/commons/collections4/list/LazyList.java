// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.list;

import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Transformer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Factory;

public class LazyList<E> extends AbstractSerializableListDecorator<E>
{
    private static final long serialVersionUID = -3677737457567429713L;
    private final Factory<? extends E> factory;
    private final Transformer<Integer, ? extends E> transformer;
    
    public static <E> LazyList<E> lazyList(final List<E> list, final Factory<? extends E> factory) {
        return new LazyList<E>(list, factory);
    }
    
    public static <E> LazyList<E> lazyList(final List<E> list, final Transformer<Integer, ? extends E> transformer) {
        return new LazyList<E>(list, transformer);
    }
    
    protected LazyList(final List<E> list, final Factory<? extends E> factory) {
        super(list);
        this.factory = Objects.requireNonNull(factory);
        this.transformer = null;
    }
    
    protected LazyList(final List<E> list, final Transformer<Integer, ? extends E> transformer) {
        super(list);
        this.factory = null;
        this.transformer = Objects.requireNonNull(transformer);
    }
    
    @Override
    public E get(final int index) {
        final int size = this.decorated().size();
        if (index >= size) {
            for (int i = size; i < index; ++i) {
                this.decorated().add(null);
            }
            final E object = this.element(index);
            this.decorated().add(object);
            return object;
        }
        E object = this.decorated().get(index);
        if (object == null) {
            object = this.element(index);
            this.decorated().set(index, object);
            return object;
        }
        return object;
    }
    
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        final List<E> sub = this.decorated().subList(fromIndex, toIndex);
        if (this.factory != null) {
            return new LazyList((List<Object>)sub, this.factory);
        }
        if (this.transformer != null) {
            return new LazyList((List<Object>)sub, this.transformer);
        }
        throw new IllegalStateException("Factory and Transformer are both null!");
    }
    
    private E element(final int index) {
        if (this.factory != null) {
            return (E)this.factory.create();
        }
        if (this.transformer != null) {
            return (E)this.transformer.transform(index);
        }
        throw new IllegalStateException("Factory and Transformer are both null!");
    }
}
