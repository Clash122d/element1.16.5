// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.guava.collect.UnmodifiableIterator;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionPoint;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;
import com.sekwah.advancedportals.shadowed.inject.Key;
import com.sekwah.advancedportals.shadowed.inject.spi.InjectionListener;
import com.sekwah.advancedportals.shadowed.javax.annotation.Nullable;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.MembersInjector;

final class MembersInjectorImpl<T> implements MembersInjector<T>
{
    private final TypeLiteral<T> typeLiteral;
    private final InjectorImpl injector;
    @Nullable
    private final ImmutableList<SingleMemberInjector> memberInjectors;
    @Nullable
    private final ImmutableList<MembersInjector<? super T>> userMembersInjectors;
    @Nullable
    private final ImmutableList<InjectionListener<? super T>> injectionListeners;
    @Nullable
    private final ImmutableList<MethodAspect> addedAspects;
    
    MembersInjectorImpl(final InjectorImpl injector, final TypeLiteral<T> typeLiteral, final EncounterImpl<T> encounter, final ImmutableList<SingleMemberInjector> memberInjectors) {
        this.injector = injector;
        this.typeLiteral = typeLiteral;
        this.memberInjectors = (memberInjectors.isEmpty() ? null : memberInjectors);
        this.userMembersInjectors = (encounter.getMembersInjectors().isEmpty() ? null : encounter.getMembersInjectors().asList());
        this.injectionListeners = (encounter.getInjectionListeners().isEmpty() ? null : encounter.getInjectionListeners().asList());
        this.addedAspects = ((InternalFlags.isBytecodeGenEnabled() && !encounter.getAspects().isEmpty()) ? encounter.getAspects() : null);
    }
    
    public ImmutableList<SingleMemberInjector> getMemberInjectors() {
        return (this.memberInjectors == null) ? ImmutableList.of() : this.memberInjectors;
    }
    
    @Override
    public void injectMembers(final T instance) {
        final TypeLiteral<T> localTypeLiteral = this.typeLiteral;
        try {
            this.injectAndNotify(instance, null, null, localTypeLiteral, false);
        }
        catch (final InternalProvisionException ipe) {
            throw ipe.addSource(localTypeLiteral).toProvisionException();
        }
    }
    
    void injectAndNotify(final T instance, final Key<T> key, final ProvisionListenerStackCallback<T> provisionCallback, final Object source, final boolean toolableOnly) throws InternalProvisionException {
        if (instance == null) {
            return;
        }
        final InternalContext context = this.injector.enterContext();
        try {
            if (provisionCallback != null && provisionCallback.hasListeners()) {
                provisionCallback.provision(context, new ProvisionListenerStackCallback.ProvisionCallback<T>() {
                    @Override
                    public T call() throws InternalProvisionException {
                        MembersInjectorImpl.this.injectMembers(instance, context, toolableOnly);
                        return instance;
                    }
                });
            }
            else {
                this.injectMembers(instance, context, toolableOnly);
            }
        }
        finally {
            context.close();
        }
        if (!toolableOnly) {
            this.notifyListeners(instance);
        }
    }
    
    void notifyListeners(final T instance) throws InternalProvisionException {
        final ImmutableList<InjectionListener<? super T>> localInjectionListeners = this.injectionListeners;
        if (localInjectionListeners == null) {
            return;
        }
        for (int i = 0; i < localInjectionListeners.size(); ++i) {
            final InjectionListener<? super T> injectionListener = localInjectionListeners.get(i);
            try {
                injectionListener.afterInjection(instance);
            }
            catch (final RuntimeException e) {
                throw InternalProvisionException.errorNotifyingInjectionListener(injectionListener, this.typeLiteral, e);
            }
        }
    }
    
    void injectMembers(final T t, final InternalContext context, final boolean toolableOnly) throws InternalProvisionException {
        final ImmutableList<SingleMemberInjector> localMembersInjectors = this.memberInjectors;
        if (localMembersInjectors != null) {
            for (int i = 0, size = localMembersInjectors.size(); i < size; ++i) {
                final SingleMemberInjector injector = localMembersInjectors.get(i);
                if (!toolableOnly || injector.getInjectionPoint().isToolable()) {
                    injector.inject(context, t);
                }
            }
        }
        if (!toolableOnly) {
            final ImmutableList<MembersInjector<? super T>> localUsersMembersInjectors = this.userMembersInjectors;
            if (localUsersMembersInjectors != null) {
                for (int j = 0; j < localUsersMembersInjectors.size(); ++j) {
                    final MembersInjector<? super T> userMembersInjector = localUsersMembersInjectors.get(j);
                    try {
                        userMembersInjector.injectMembers(t);
                    }
                    catch (final RuntimeException e) {
                        throw InternalProvisionException.errorInUserInjector(userMembersInjector, this.typeLiteral, e);
                    }
                }
            }
        }
    }
    
    @Override
    public String toString() {
        final String value = String.valueOf(this.typeLiteral);
        return new StringBuilder(17 + String.valueOf(value).length()).append("MembersInjector<").append(value).append(">").toString();
    }
    
    public ImmutableSet<InjectionPoint> getInjectionPoints() {
        final ImmutableList<SingleMemberInjector> localMemberInjectors = this.memberInjectors;
        if (localMemberInjectors != null) {
            final ImmutableSet.Builder<InjectionPoint> builder = ImmutableSet.builder();
            for (final SingleMemberInjector memberInjector : localMemberInjectors) {
                builder.add(memberInjector.getInjectionPoint());
            }
            return builder.build();
        }
        return ImmutableSet.of();
    }
    
    public ImmutableList<MethodAspect> getAddedAspects() {
        return (this.addedAspects == null) ? ImmutableList.of() : this.addedAspects;
    }
}
