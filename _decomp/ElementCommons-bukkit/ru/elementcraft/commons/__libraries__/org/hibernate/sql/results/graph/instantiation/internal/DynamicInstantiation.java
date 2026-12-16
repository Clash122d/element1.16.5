// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.Map;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.ConversionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.DynamicInstantiationNature;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.DomainResultProducer;

public class DynamicInstantiation<T> implements DomainResultProducer
{
    private static final Logger log;
    private final DynamicInstantiationNature nature;
    private final JavaType<T> targetJavaType;
    private List<DynamicInstantiationArgument> arguments;
    private boolean argumentAdditionsComplete;
    
    public DynamicInstantiation(final DynamicInstantiationNature nature, final JavaType<T> targetJavaType) {
        this.argumentAdditionsComplete = false;
        this.nature = nature;
        this.targetJavaType = targetJavaType;
    }
    
    public DynamicInstantiationNature getNature() {
        return this.nature;
    }
    
    public JavaType<T> getTargetJavaType() {
        return this.targetJavaType;
    }
    
    public void addArgument(String alias, final DomainResultProducer<?> argumentResultProducer, final DomainResultCreationState creationState) {
        if (this.argumentAdditionsComplete) {
            throw new ConversionException("Unexpected call to DynamicInstantiation#addAgument after previously complete");
        }
        if (this.arguments == null) {
            this.arguments = new ArrayList<DynamicInstantiationArgument>();
        }
        if (List.class.equals(this.getTargetJavaType().getJavaTypeClass())) {
            if (alias != null && DynamicInstantiation.log.isDebugEnabled()) {
                DynamicInstantiation.log.debugf("Argument [%s] for dynamic List instantiation declared an 'injection alias' [%s] but such aliases are ignored for dynamic List instantiations", argumentResultProducer.toString(), alias);
            }
        }
        else if (Map.class.equals(this.getTargetJavaType().getJavaTypeClass()) && alias == null) {
            alias = Integer.toString(this.arguments.size());
        }
        this.arguments.add(new DynamicInstantiationArgument(argumentResultProducer, alias));
    }
    
    public void complete() {
        this.argumentAdditionsComplete = true;
    }
    
    public List<DynamicInstantiationArgument> getArguments() {
        return this.arguments;
    }
    
    @Override
    public String toString() {
        return "DynamicInstantiation(" + this.getTargetJavaType().getTypeName();
    }
    
    @Override
    public DomainResult createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return new DynamicInstantiationResultImpl(resultVariable, this.getNature(), this.getTargetJavaType(), this.getArguments().stream().map(argument -> argument.buildArgumentDomainResult(creationState)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    @Override
    public void applySqlSelections(final DomainResultCreationState creationState) {
        throw new UnsupportedOperationException("dynamic instantiation in a sub-query is unsupported");
    }
    
    static {
        log = Logger.getLogger(DynamicInstantiation.class);
    }
}
