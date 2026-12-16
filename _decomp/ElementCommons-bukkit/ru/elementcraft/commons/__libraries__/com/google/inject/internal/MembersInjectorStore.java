// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableListMultimap;
import java.util.Iterator;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeListener;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeEncounter;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeListenerBinding;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;

final class MembersInjectorStore
{
    private final InjectorImpl injector;
    private final ImmutableList<TypeListenerBinding> typeListenerBindings;
    private final FailableCache<TypeLiteral<?>, MembersInjectorImpl<?>> cache;
    
    MembersInjectorStore(final InjectorImpl injector, final List<TypeListenerBinding> typeListenerBindings) {
        this.cache = new FailableCache<TypeLiteral<?>, MembersInjectorImpl<?>>() {
            @Override
            protected MembersInjectorImpl<?> create(final TypeLiteral<?> type, final Errors errors) throws ErrorsException {
                return MembersInjectorStore.this.createWithListeners(type, errors);
            }
        };
        this.injector = injector;
        this.typeListenerBindings = ImmutableList.copyOf((Collection<? extends TypeListenerBinding>)typeListenerBindings);
    }
    
    public boolean hasTypeListeners() {
        return !this.typeListenerBindings.isEmpty();
    }
    
    public <T> MembersInjectorImpl<T> get(final TypeLiteral<T> key, final Errors errors) throws ErrorsException {
        return (MembersInjectorImpl)this.cache.get(key, errors);
    }
    
    boolean remove(final TypeLiteral<?> type) {
        return this.cache.remove(type);
    }
    
    private <T> MembersInjectorImpl<T> createWithListeners(final TypeLiteral<T> type, final Errors errors) throws ErrorsException {
        final int numErrorsBefore = errors.size();
        Set<InjectionPoint> injectionPoints;
        try {
            injectionPoints = InjectionPoint.forInstanceMethodsAndFields(type);
        }
        catch (final ConfigurationException e) {
            errors.merge(e.getErrorMessages());
            injectionPoints = e.getPartialValue();
        }
        final ImmutableList<SingleMemberInjector> injectors = this.getInjectors(injectionPoints, errors);
        errors.throwIfNewErrors(numErrorsBefore);
        final EncounterImpl<T> encounter = new EncounterImpl<T>(errors, this.injector.lookups);
        final Set<TypeListener> alreadySeenListeners = (Set<TypeListener>)Sets.newHashSet();
        for (final TypeListenerBinding binding : this.typeListenerBindings) {
            final TypeListener typeListener = binding.getListener();
            if (!alreadySeenListeners.contains(typeListener) && binding.getTypeMatcher().matches(type)) {
                alreadySeenListeners.add(typeListener);
                try {
                    typeListener.hear(type, encounter);
                }
                catch (final RuntimeException e2) {
                    errors.errorNotifyingTypeListener(binding, type, e2);
                }
            }
        }
        encounter.invalidate();
        errors.throwIfNewErrors(numErrorsBefore);
        return new MembersInjectorImpl<T>(this.injector, type, encounter, injectors);
    }
    
    ImmutableList<SingleMemberInjector> getInjectors(final Set<InjectionPoint> injectionPoints, final Errors errors) {
        final List<SingleMemberInjector> injectors = (List<SingleMemberInjector>)Lists.newArrayList();
        for (final InjectionPoint injectionPoint : injectionPoints) {
            try {
                final Errors errorsForMember = injectionPoint.isOptional() ? new Errors(injectionPoint) : errors.withSource(injectionPoint);
                final SingleMemberInjector injector = (injectionPoint.getMember() instanceof Field) ? new SingleFieldInjector(this.injector, injectionPoint, errorsForMember) : new SingleMethodInjector(this.injector, injectionPoint, errorsForMember);
                injectors.add(injector);
            }
            catch (final ErrorsException ex) {}
        }
        return ImmutableList.copyOf((Collection<? extends SingleMemberInjector>)injectors);
    }
    
    ImmutableListMultimap<TypeLiteral<?>, InjectionPoint> getAllInjectionPoints() {
        return this.cache.asMap().entrySet().stream().collect(ImmutableListMultimap.flatteningToImmutableListMultimap((Function<? super Object, ? extends TypeLiteral<?>>)Map.Entry::getKey, entry -> entry.getValue().getInjectionPoints().stream()));
    }
}
