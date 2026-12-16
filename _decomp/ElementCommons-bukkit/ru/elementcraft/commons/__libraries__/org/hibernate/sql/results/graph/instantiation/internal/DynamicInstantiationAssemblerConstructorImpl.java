// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.function.BiConsumer;
import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class DynamicInstantiationAssemblerConstructorImpl<R> implements DomainResultAssembler<R>
{
    private final Constructor<R> targetConstructor;
    private final JavaType<R> resultType;
    private final List<ArgumentReader<?>> argumentReaders;
    
    public DynamicInstantiationAssemblerConstructorImpl(final Constructor<R> targetConstructor, final JavaType<R> resultType, final List<ArgumentReader<?>> argumentReaders) {
        this.targetConstructor = targetConstructor;
        this.resultType = resultType;
        this.argumentReaders = argumentReaders;
    }
    
    @Override
    public JavaType<R> getAssembledJavaType() {
        return this.resultType;
    }
    
    @Override
    public R assemble(final RowProcessingState rowProcessingState) {
        final int numberOfArgs = this.argumentReaders.size();
        final Object[] args = new Object[numberOfArgs];
        for (int i = 0; i < numberOfArgs; ++i) {
            args[i] = this.argumentReaders.get(i).assemble(rowProcessingState);
        }
        try {
            return this.targetConstructor.newInstance(args);
        }
        catch (final InvocationTargetException e) {
            throw new InstantiationException("Error instantiating class '" + this.targetConstructor.getDeclaringClass().getName(), e.getCause());
        }
        catch (final Exception e2) {
            throw new InstantiationException("Error instantiating class '" + this.targetConstructor.getDeclaringClass().getName(), (Throwable)e2);
        }
    }
    
    @Override
    public void resolveState(final RowProcessingState rowProcessingState) {
        for (final ArgumentReader<?> argumentReader : this.argumentReaders) {
            argumentReader.resolveState(rowProcessingState);
        }
    }
    
    @Override
    public <X> void forEachResultAssembler(final BiConsumer<Initializer<?>, X> consumer, final X arg) {
        for (final ArgumentReader<?> argumentReader : this.argumentReaders) {
            argumentReader.forEachResultAssembler(consumer, arg);
        }
    }
}
