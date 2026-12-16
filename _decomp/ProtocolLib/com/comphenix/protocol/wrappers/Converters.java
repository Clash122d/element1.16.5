// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.util.ArrayList;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.MethodInfo;
import com.comphenix.protocol.reflect.fuzzy.AbstractFuzzyMatcher;
import com.comphenix.protocol.reflect.fuzzy.FuzzyMethodContract;
import com.comphenix.protocol.reflect.FuzzyReflection;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.function.Supplier;
import java.util.Iterator;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import com.comphenix.protocol.utility.MinecraftReflection;
import java.lang.reflect.Array;
import java.util.function.Function;
import com.comphenix.protocol.reflect.EquivalentConverter;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;

public class Converters
{
    private static MethodAccessor holderGetValue;
    
    public static <T> EquivalentConverter<T> ignoreNull(final EquivalentConverter<T> converter) {
        return new EquivalentConverter<T>() {
            @Override
            public T getSpecific(final Object generic) {
                return (generic != null) ? converter.getSpecific(generic) : null;
            }
            
            @Override
            public Object getGeneric(final T specific) {
                return (specific != null) ? converter.getGeneric(specific) : null;
            }
            
            @Override
            public Class<T> getSpecificType() {
                return converter.getSpecificType();
            }
        };
    }
    
    public static <T> EquivalentConverter<T> passthrough(final Class<T> clazz) {
        return ignoreNull((EquivalentConverter<T>)new EquivalentConverter<T>() {
            @Override
            public T getSpecific(final Object generic) {
                return (T)generic;
            }
            
            @Override
            public Object getGeneric(final T specific) {
                return specific;
            }
            
            @Override
            public Class<T> getSpecificType() {
                return clazz;
            }
        });
    }
    
    public static <T> EquivalentConverter<T> handle(final Function<T, Object> toHandle, final Function<Object, T> fromHandle, final Class<T> specificType) {
        return new EquivalentConverter<T>() {
            @Override
            public T getSpecific(final Object generic) {
                return fromHandle.apply(generic);
            }
            
            @Override
            public Object getGeneric(final T specific) {
                return toHandle.apply(specific);
            }
            
            @Override
            public Class<T> getSpecificType() {
                return specificType;
            }
        };
    }
    
    public static <T> EquivalentConverter<T[]> array(final Class<?> nmsClass, final EquivalentConverter<T> converter) {
        return new EquivalentConverter<T[]>() {
            @Override
            public T[] getSpecific(final Object generic) {
                final Object[] array = (Object[])generic;
                final Class<T[]> clazz = this.getSpecificType();
                final T[] result = clazz.cast(Array.newInstance(clazz.getComponentType(), array.length));
                for (int i = 0; i < result.length; ++i) {
                    result[i] = converter.getSpecific(array[i]);
                }
                return result;
            }
            
            @Override
            public Object getGeneric(final T[] specific) {
                final Object[] result = (Object[])Array.newInstance(nmsClass, specific.length);
                for (int i = 0; i < result.length; ++i) {
                    result[i] = converter.getGeneric(specific[i]);
                }
                return result;
            }
            
            @Override
            public Class<T[]> getSpecificType() {
                return (Class<T[]>)MinecraftReflection.getArrayClass(converter.getSpecificType());
            }
        };
    }
    
    public static <T> EquivalentConverter<Optional<T>> optional(final EquivalentConverter<T> converter) {
        return new EquivalentConverter<Optional<T>>() {
            @Override
            public Object getGeneric(final Optional<T> specific) {
                final EquivalentConverter val$converter = converter;
                Objects.requireNonNull(val$converter);
                return specific.map((Function<? super T, ?>)val$converter::getGeneric);
            }
            
            @Override
            public Optional<T> getSpecific(final Object generic) {
                if (generic == null) {
                    return Optional.empty();
                }
                final Optional optional2;
                final Optional<Object> optional = optional2 = (Optional)generic;
                final EquivalentConverter val$converter = converter;
                Objects.requireNonNull(val$converter);
                return optional2.map(val$converter::getSpecific);
            }
            
            @Override
            public Class<Optional<T>> getSpecificType() {
                return (Class<Optional<T>>)Optional.empty().getClass();
            }
        };
    }
    
    public static <T, C extends Collection<T>> EquivalentConverter<C> collection(final EquivalentConverter<T> elementConverter, final Function<Collection<Object>, C> genericToSpecificCollectionFactory, final Function<C, Collection<?>> specificToGenericCollectionFactory) {
        return ignoreNull((EquivalentConverter<C>)new EquivalentConverter<C>() {
            @Override
            public Object getGeneric(final C specific) {
                final Collection<Object> targetCollection = specificToGenericCollectionFactory.apply(specific);
                for (final T element : specific) {
                    final Object generic = elementConverter.getGeneric(element);
                    if (generic != null) {
                        targetCollection.add(generic);
                    }
                }
                return targetCollection;
            }
            
            @Override
            public C getSpecific(final Object generic) {
                if (generic instanceof Collection) {
                    final Collection<Object> sourceCollection = (Collection<Object>)generic;
                    final C targetCollection = genericToSpecificCollectionFactory.apply(sourceCollection);
                    for (final Object element : sourceCollection) {
                        final T specific = elementConverter.getSpecific(element);
                        if (specific != null) {
                            targetCollection.add(specific);
                        }
                    }
                    return targetCollection;
                }
                return null;
            }
            
            @Override
            public Class<C> getSpecificType() {
                return (Class<C>)Collection.class;
            }
        });
    }
    
    public static <T> EquivalentConverter<Iterable<T>> iterable(final EquivalentConverter<T> elementConverter, final Supplier<List<T>> specificCollectionFactory, final Supplier<List<?>> genericCollectionFactory) {
        return ignoreNull((EquivalentConverter<Iterable<T>>)new EquivalentConverter<Iterable<T>>() {
            @Override
            public Object getGeneric(final Iterable<T> specific) {
                final List<Object> targetCollection = genericCollectionFactory.get();
                for (final T element : specific) {
                    final Object generic = elementConverter.getGeneric(element);
                    if (generic != null) {
                        targetCollection.add(generic);
                    }
                }
                return targetCollection;
            }
            
            @Override
            public Iterable<T> getSpecific(final Object generic) {
                if (generic instanceof Iterable) {
                    final Iterable<Object> sourceCollection = (Iterable<Object>)generic;
                    final List<T> targetCollection = specificCollectionFactory.get();
                    for (final Object element : sourceCollection) {
                        final T specific = elementConverter.getSpecific(element);
                        if (specific != null) {
                            targetCollection.add(specific);
                        }
                    }
                    return targetCollection;
                }
                return null;
            }
            
            @Override
            public Class<Iterable<T>> getSpecificType() {
                return (Class<Iterable<T>>)Iterable.class;
            }
        });
    }
    
    public static <T> EquivalentConverter<T> holder(final EquivalentConverter<T> converter, final WrappedRegistry registry) {
        return new EquivalentConverter<T>() {
            @Override
            public Object getGeneric(final T specific) {
                final Object generic = converter.getGeneric(specific);
                return registry.getHolder(generic);
            }
            
            @Override
            public T getSpecific(final Object generic) {
                Preconditions.checkNotNull(generic, (Object)"generic cannot be null");
                if (Converters.holderGetValue == null) {
                    final Class<?> holderClass = MinecraftReflection.getHolderClass();
                    final FuzzyReflection fuzzy = FuzzyReflection.fromClass(holderClass, false);
                    Converters.holderGetValue = Accessors.getMethodAccessor(fuzzy.getMethod(FuzzyMethodContract.newBuilder().parameterCount(0).banModifier(8).returnTypeExact(Object.class).build()));
                }
                if (Converters.holderGetValue == null) {
                    throw new IllegalStateException("Unable to find Holder#value method.");
                }
                final Object value = Converters.holderGetValue.invoke(generic, new Object[0]);
                return converter.getSpecific(value);
            }
            
            @Override
            public Class<T> getSpecificType() {
                return converter.getSpecificType();
            }
        };
    }
    
    public static <T> List<T> toList(final Iterable<? extends T> iterable) {
        if (iterable instanceof List) {
            return (List)iterable;
        }
        final List<T> result = new ArrayList<T>();
        if (iterable instanceof Collection) {
            final Collection<T> coll = (Collection)iterable;
            result.addAll((Collection<? extends T>)coll);
        }
        else {
            for (final T elem : iterable) {
                result.add(elem);
            }
        }
        return result;
    }
}
