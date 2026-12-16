// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import java.util.Collections;
import java.util.Iterator;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.ParameterCollector;

public abstract class AbstractSqmStatement<T> extends AbstractSqmNode implements SqmStatement<T>, ParameterCollector
{
    private final SqmQuerySource querySource;
    private Set<SqmParameter<?>> parameters;
    
    public AbstractSqmStatement(final SqmQuerySource querySource, final NodeBuilder builder) {
        super(builder);
        this.querySource = querySource;
    }
    
    protected AbstractSqmStatement(final NodeBuilder builder, final SqmQuerySource querySource, final Set<SqmParameter<?>> parameters) {
        super(builder);
        this.querySource = querySource;
        this.parameters = parameters;
    }
    
    protected Set<SqmParameter<?>> copyParameters(final SqmCopyContext context) {
        if (this.parameters == null) {
            return null;
        }
        final Set<SqmParameter<?>> parameters = new HashSet<SqmParameter<?>>(this.parameters.size());
        for (final SqmParameter<?> parameter : this.parameters) {
            parameters.add(parameter.copy(context));
        }
        return parameters;
    }
    
    @Override
    public SqmQuerySource getQuerySource() {
        return this.querySource;
    }
    
    @Override
    public void addParameter(final SqmParameter<?> parameter) {
        if (this.parameters == null) {
            this.parameters = new HashSet<SqmParameter<?>>();
        }
        this.parameters.add(parameter);
    }
    
    @Override
    public Set<SqmParameter<?>> getSqmParameters() {
        if (this.querySource != SqmQuerySource.CRITERIA) {
            return (this.parameters == null) ? Collections.emptySet() : Collections.unmodifiableSet((Set<? extends SqmParameter<?>>)this.parameters);
        }
        assert this.parameters == null : "SqmSelectStatement (as Criteria) should not have collected parameters";
        return ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.ParameterCollector.collectParameters(this);
    }
    
    @Override
    public ParameterResolutions resolveParameters() {
        return SqmUtil.resolveParameters(this);
    }
}
