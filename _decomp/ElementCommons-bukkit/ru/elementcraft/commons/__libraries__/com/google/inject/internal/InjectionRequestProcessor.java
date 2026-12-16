// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.Stage;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionRequest;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.StaticInjectionRequest;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.List;

final class InjectionRequestProcessor extends AbstractProcessor
{
    private final List<StaticInjection> staticInjections;
    private final Initializer initializer;
    
    InjectionRequestProcessor(final Errors errors, final Initializer initializer) {
        super(errors);
        this.staticInjections = (List<StaticInjection>)Lists.newArrayList();
        this.initializer = initializer;
    }
    
    @Override
    public Boolean visit(final StaticInjectionRequest request) {
        this.staticInjections.add(new StaticInjection(this.injector, request));
        this.injector.getBindingData().putStaticInjectionRequest(request);
        return true;
    }
    
    @Override
    public Boolean visit(final InjectionRequest<?> request) {
        Set<InjectionPoint> injectionPoints;
        try {
            injectionPoints = request.getInjectionPoints();
        }
        catch (final ConfigurationException e) {
            this.errors.merge(e.getErrorMessages());
            injectionPoints = e.getPartialValue();
        }
        this.requestInjection(request, injectionPoints, this.errors);
        this.injector.getBindingData().putInjectionRequest(new InjectionRequest<Object>(request.getSource(), request.getType(), null));
        return true;
    }
    
    private <T> void requestInjection(final InjectionRequest<T> request, final Set<InjectionPoint> injectionPoints, final Errors errors) {
        final Initializable<T> unused = this.initializer.requestInjection(this.injector, request.getType(), request.getInstance(), null, request.getSource(), injectionPoints, errors);
    }
    
    void validate() {
        for (final StaticInjection staticInjection : this.staticInjections) {
            staticInjection.validate();
        }
    }
    
    void injectMembers() {
        for (final StaticInjection staticInjection : this.staticInjections) {
            staticInjection.injectMembers();
        }
    }
    
    private class StaticInjection
    {
        final InjectorImpl injector;
        final Object source;
        final StaticInjectionRequest request;
        ImmutableList<SingleMemberInjector> memberInjectors;
        
        public StaticInjection(final InjectorImpl injector, final StaticInjectionRequest request) {
            this.injector = injector;
            this.source = request.getSource();
            this.request = request;
        }
        
        void validate() {
            final Errors errorsForMember = InjectionRequestProcessor.this.errors.withSource(this.source);
            Set<InjectionPoint> injectionPoints;
            try {
                injectionPoints = this.request.getInjectionPoints();
            }
            catch (final ConfigurationException e) {
                errorsForMember.merge(e.getErrorMessages());
                injectionPoints = e.getPartialValue();
            }
            if (injectionPoints != null) {
                this.memberInjectors = this.injector.membersInjectorStore.getInjectors(injectionPoints, errorsForMember);
            }
            else {
                this.memberInjectors = ImmutableList.of();
            }
            InjectionRequestProcessor.this.errors.merge(errorsForMember);
        }
        
        void injectMembers() {
            final InternalContext context = this.injector.enterContext();
            try {
                final boolean isStageTool = this.injector.options.stage == Stage.TOOL;
                for (final SingleMemberInjector memberInjector : this.memberInjectors) {
                    if (isStageTool) {
                        if (!memberInjector.getInjectionPoint().isToolable()) {
                            continue;
                        }
                    }
                    try {
                        memberInjector.inject(context, null);
                    }
                    catch (final InternalProvisionException e) {
                        InjectionRequestProcessor.this.errors.merge(e);
                    }
                }
            }
            finally {
                context.close();
            }
        }
    }
}
