// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import java.util.Iterator;
import java.util.BitSet;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.DynamicInstantiationNature;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.DynamicInstantiationResult;

public class DynamicInstantiationResultImpl<R> implements DynamicInstantiationResult<R>
{
    private static final Logger log;
    private final String resultVariable;
    private final DynamicInstantiationNature nature;
    private final JavaType<R> javaType;
    private final List<ArgumentDomainResult<?>> argumentResults;
    
    public DynamicInstantiationResultImpl(final String resultVariable, final DynamicInstantiationNature nature, final JavaType<R> javaType, final List<ArgumentDomainResult<?>> argumentResults) {
        this.resultVariable = resultVariable;
        this.nature = nature;
        this.javaType = javaType;
        this.argumentResults = argumentResults;
    }
    
    @Override
    public JavaType<R> getResultJavaType() {
        return this.javaType;
    }
    
    @Override
    public String getResultVariable() {
        return this.resultVariable;
    }
    
    @Override
    public boolean containsAnyNonScalarResults() {
        for (int i = 0; i < this.argumentResults.size(); ++i) {
            final ArgumentDomainResult<?> argumentResult = this.argumentResults.get(i);
            if (argumentResult.containsAnyNonScalarResults()) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        for (final ArgumentDomainResult<?> argumentResult : this.argumentResults) {
            argumentResult.collectValueIndexesToCache(valueIndexes);
        }
    }
    
    @Override
    public DomainResultAssembler<R> createResultAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        boolean areAllArgumentsAliased = true;
        boolean areAnyArgumentsAliased = false;
        final Set<String> aliases = new HashSet<String>();
        final List<String> duplicatedAliases = new ArrayList<String>();
        final List<ArgumentReader<?>> argumentReaders = new ArrayList<ArgumentReader<?>>();
        if (this.argumentResults != null) {
            for (final ArgumentDomainResult<?> argumentResult : this.argumentResults) {
                final String argumentAlias = argumentResult.getResultVariable();
                if (argumentAlias == null) {
                    areAllArgumentsAliased = false;
                }
                else {
                    if (!aliases.add(argumentAlias)) {
                        duplicatedAliases.add(argumentAlias);
                        DynamicInstantiationResultImpl.log.debugf("Query defined duplicate resultVariable encountered multiple declarations of [%s]", argumentAlias);
                    }
                    areAnyArgumentsAliased = true;
                }
                argumentReaders.add(argumentResult.createResultAssembler(parent, creationState));
            }
        }
        return this.resolveAssembler(areAllArgumentsAliased, areAnyArgumentsAliased, duplicatedAliases, argumentReaders, creationState);
    }
    
    private DomainResultAssembler<R> resolveAssembler(final boolean areAllArgumentsAliased, final boolean areAnyArgumentsAliased, final List<String> duplicatedAliases, final List<ArgumentReader<?>> argumentReaders, final AssemblerCreationState creationState) {
        if (this.nature == DynamicInstantiationNature.LIST) {
            if (DynamicInstantiationResultImpl.log.isDebugEnabled() && areAnyArgumentsAliased) {
                DynamicInstantiationResultImpl.log.debug("One or more arguments for List dynamic instantiation (`new list(...)`) specified an alias; ignoring");
            }
            return (DomainResultAssembler<R>)new DynamicInstantiationAssemblerListImpl((JavaType<List<?>>)this.javaType, argumentReaders);
        }
        if (this.nature != DynamicInstantiationNature.MAP) {
            return this.assembler(areAllArgumentsAliased, duplicatedAliases, argumentReaders, creationState);
        }
        if (!areAllArgumentsAliased) {
            throw new IllegalStateException("Map instantiation contained one or more arguments with no alias");
        }
        if (!duplicatedAliases.isEmpty()) {
            throw new IllegalStateException("Map instantiation has arguments with duplicate aliases [" + StringHelper.join(",", duplicatedAliases));
        }
        return (DomainResultAssembler<R>)new DynamicInstantiationAssemblerMapImpl((JavaType<Map<?, ?>>)this.javaType, argumentReaders);
    }
    
    private DomainResultAssembler<R> assembler(final boolean areAllArgumentsAliased, final List<String> duplicatedAliases, final List<ArgumentReader<?>> argumentReaders, final AssemblerCreationState creationState) {
        final List<Class<?>> argumentTypes = argumentReaders.stream().map(reader -> reader.getAssembledJavaType().getJavaTypeClass()).collect((Collector<? super Object, ?, List<Class<?>>>)Collectors.toList());
        final TypeConfiguration typeConfiguration = creationState.getSqlAstCreationContext().getMappingMetamodel().getTypeConfiguration();
        for (final Constructor<?> constructor : this.javaType.getJavaTypeClass().getDeclaredConstructors()) {
            if (InstantiationHelper.isConstructorCompatible(constructor, argumentTypes, typeConfiguration)) {
                constructor.setAccessible(true);
                final Constructor<R> construct = (Constructor<R>)constructor;
                return new DynamicInstantiationAssemblerConstructorImpl<R>(construct, this.javaType, argumentReaders);
            }
        }
        if (DynamicInstantiationResultImpl.log.isDebugEnabled()) {
            DynamicInstantiationResultImpl.log.debugf("Could not locate appropriate constructor for dynamic instantiation of [%s]; attempting bean-injection instantiation", this.javaType.getTypeName());
        }
        if (!areAllArgumentsAliased) {
            throw new IllegalStateException("Cannot instantiate class '" + this.javaType.getTypeName() + "' (it has no constructor with signature " + this.signature() + ", and not every argument has an alias)");
        }
        if (!duplicatedAliases.isEmpty()) {
            throw new IllegalStateException("Cannot instantiate class '" + this.javaType.getTypeName() + "' (it has no constructor with signature " + this.signature() + ", and has arguments with duplicate aliases [" + StringHelper.join(",", duplicatedAliases) + "])");
        }
        return new DynamicInstantiationAssemblerInjectionImpl<R>(this.javaType, argumentReaders);
    }
    
    private List<String> signature() {
        return this.argumentResults.stream().map(adt -> adt.getResultJavaType().getTypeName()).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    static {
        log = Logger.getLogger(DynamicInstantiationResultImpl.class);
    }
}
