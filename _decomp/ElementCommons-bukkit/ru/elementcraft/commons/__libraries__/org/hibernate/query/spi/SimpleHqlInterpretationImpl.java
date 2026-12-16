// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQueryPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;

public class SimpleHqlInterpretationImpl<R> implements HqlInterpretation<R>
{
    private final SqmStatement<R> sqmStatement;
    private final ParameterMetadataImplementor parameterMetadata;
    private final DomainParameterXref domainParameterXref;
    private final ConcurrentHashMap<Class<?>, Object> allowedReturnTypes;
    
    public SimpleHqlInterpretationImpl(final SqmStatement<R> sqmStatement, final ParameterMetadataImplementor parameterMetadata, final DomainParameterXref domainParameterXref) {
        this.sqmStatement = sqmStatement;
        this.parameterMetadata = parameterMetadata;
        this.domainParameterXref = domainParameterXref;
        this.allowedReturnTypes = new ConcurrentHashMap<Class<?>, Object>();
    }
    
    @Override
    public SqmStatement<R> getSqmStatement() {
        return this.sqmStatement;
    }
    
    @Override
    public ParameterMetadataImplementor getParameterMetadata() {
        return this.parameterMetadata;
    }
    
    @Override
    public DomainParameterXref getDomainParameterXref() {
        return this.domainParameterXref.copy();
    }
    
    @Override
    public void validateResultType(final Class<?> resultType) {
        assert this.sqmStatement instanceof SqmSelectStatement;
        if (resultType != null && !SqmUtil.isResultTypeAlwaysAllowed(resultType) && !this.allowedReturnTypes.containsKey(resultType)) {
            SqmUtil.checkQueryReturnType(((SqmSelectStatement)this.sqmStatement).getQueryPart(), resultType);
            this.allowedReturnTypes.put(resultType, Boolean.TRUE);
        }
    }
}
