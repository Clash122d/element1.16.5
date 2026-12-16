// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;

public final class InjectionRequest<T> implements Element
{
    private final Object source;
    private final TypeLiteral<T> type;
    private final T instance;
    
    public InjectionRequest(final Object source, final TypeLiteral<T> type, final T instance) {
        this.source = Preconditions.checkNotNull(source, (Object)"source");
        this.type = Preconditions.checkNotNull(type, (Object)"type");
        this.instance = instance;
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    public T getInstance() {
        return this.instance;
    }
    
    public TypeLiteral<T> getType() {
        return this.type;
    }
    
    public Set<InjectionPoint> getInjectionPoints() throws ConfigurationException {
        return InjectionPoint.forInstanceMethodsAndFields(this.type);
    }
    
    @Override
    public <R> R acceptVisitor(final ElementVisitor<R> visitor) {
        return visitor.visit(this);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).requestInjection(this.type, this.instance);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof InjectionRequest && Objects.equal(((InjectionRequest)obj).instance, this.instance) && ((InjectionRequest)obj).type.equals(this.type) && ((InjectionRequest)obj).source.equals(this.source);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.type, this.source);
    }
}
