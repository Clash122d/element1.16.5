// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinding;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.Map;
import java.util.Set;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallRefCursorExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallParameterRegistration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallFunctionReturn;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryCall;

public class JdbcCallImpl implements JdbcOperationQueryCall
{
    private final String callableName;
    private final JdbcCallFunctionReturn functionReturn;
    private final List<JdbcCallParameterRegistration> parameterRegistrations;
    private final List<JdbcParameterBinder> parameterBinders;
    private final List<JdbcCallParameterExtractor> parameterExtractors;
    private final List<JdbcCallRefCursorExtractor> refCursorExtractors;
    
    public JdbcCallImpl(final Builder builder) {
        this(builder.callableName, builder.functionReturn, (builder.parameterRegistrations == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends JdbcCallParameterRegistration>)builder.parameterRegistrations), (builder.parameterBinders == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends JdbcParameterBinder>)builder.parameterBinders), (List<JdbcCallParameterExtractor>)((builder.parameterExtractors == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends JdbcCallParameterExtractor>)builder.parameterExtractors)), (builder.refCursorExtractors == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends JdbcCallRefCursorExtractor>)builder.refCursorExtractors));
    }
    
    protected JdbcCallImpl(final String callableName, final JdbcCallFunctionReturn functionReturn, final List<JdbcCallParameterRegistration> parameterRegistrations, final List<JdbcParameterBinder> parameterBinders, final List<JdbcCallParameterExtractor> parameterExtractors, final List<JdbcCallRefCursorExtractor> refCursorExtractors) {
        this.callableName = callableName;
        this.functionReturn = functionReturn;
        this.parameterRegistrations = parameterRegistrations;
        this.parameterBinders = parameterBinders;
        this.parameterExtractors = parameterExtractors;
        this.refCursorExtractors = refCursorExtractors;
    }
    
    protected JdbcCallImpl(final String callableName, final JdbcCallFunctionReturn functionReturn, final List<JdbcCallParameterRegistration> parameterRegistrations, final List<JdbcParameterBinder> parameterBinders, final List<JdbcCallParameterExtractor> parameterExtractors) {
        this(callableName, functionReturn, parameterRegistrations, parameterBinders, parameterExtractors, null);
    }
    
    @Override
    public String getSqlString() {
        return this.callableName;
    }
    
    @Override
    public JdbcCallFunctionReturn getFunctionReturn() {
        return this.functionReturn;
    }
    
    @Override
    public List<JdbcCallParameterRegistration> getParameterRegistrations() {
        return (this.parameterRegistrations == null) ? Collections.emptyList() : this.parameterRegistrations;
    }
    
    @Override
    public List<JdbcParameterBinder> getParameterBinders() {
        return (this.parameterBinders == null) ? Collections.emptyList() : this.parameterBinders;
    }
    
    @Override
    public Set<String> getAffectedTableNames() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean dependsOnParameterBindings() {
        return false;
    }
    
    @Override
    public Map<JdbcParameter, JdbcParameterBinding> getAppliedParameters() {
        return Collections.emptyMap();
    }
    
    @Override
    public boolean isCompatibleWith(final JdbcParameterBindings jdbcParameterBindings, final QueryOptions queryOptions) {
        return true;
    }
    
    @Override
    public List<JdbcCallParameterExtractor> getParameterExtractors() {
        return (List<JdbcCallParameterExtractor>)((this.parameterExtractors == null) ? Collections.emptyList() : this.parameterExtractors);
    }
    
    @Override
    public List<JdbcCallRefCursorExtractor> getCallRefCursorExtractors() {
        return (this.refCursorExtractors == null) ? Collections.emptyList() : this.refCursorExtractors;
    }
    
    @Override
    public JdbcValuesMappingProducer getJdbcValuesMappingProducer() {
        return null;
    }
    
    public static class Builder
    {
        private String callableName;
        private JdbcCallFunctionReturn functionReturn;
        private List<JdbcCallParameterRegistration> parameterRegistrations;
        private List<JdbcParameterBinder> parameterBinders;
        private List<JdbcCallParameterExtractor<?>> parameterExtractors;
        private List<JdbcCallRefCursorExtractor> refCursorExtractors;
        
        public JdbcOperationQueryCall buildJdbcCall() {
            return new JdbcCallImpl(this);
        }
        
        public void setCallableName(final String callableName) {
            this.callableName = callableName;
        }
        
        public void setFunctionReturn(final JdbcCallFunctionReturn functionReturn) {
            this.functionReturn = functionReturn;
        }
        
        public void addParameterRegistration(final JdbcCallParameterRegistration registration) {
            if (this.parameterRegistrations == null) {
                this.parameterRegistrations = new ArrayList<JdbcCallParameterRegistration>();
            }
            this.parameterRegistrations.add(registration);
            switch (registration.getParameterMode()) {
                case REF_CURSOR: {
                    this.addParameterBinder(JdbcParameterBinder.NOOP);
                    this.addRefCursorExtractor(registration.getRefCursorExtractor());
                    break;
                }
                case IN: {
                    this.addParameterBinder(registration.getParameterBinder());
                    break;
                }
                case INOUT: {
                    this.addParameterBinder(registration.getParameterBinder());
                    this.addParameterExtractor(registration.getParameterExtractor());
                    break;
                }
                case OUT: {
                    this.addParameterBinder(JdbcParameterBinder.NOOP);
                    this.addParameterExtractor(registration.getParameterExtractor());
                    break;
                }
                default: {
                    throw new HibernateException("Unexpected ParameterMode : " + registration.getParameterMode());
                }
            }
        }
        
        private void addParameterBinder(final JdbcParameterBinder binder) {
            if (this.parameterBinders == null) {
                this.parameterBinders = new ArrayList<JdbcParameterBinder>();
            }
            this.parameterBinders.add(binder);
        }
        
        private void addParameterExtractor(final JdbcCallParameterExtractor<?> extractor) {
            if (this.parameterExtractors == null) {
                this.parameterExtractors = new ArrayList<JdbcCallParameterExtractor<?>>();
            }
            this.parameterExtractors.add(extractor);
        }
        
        private void addRefCursorExtractor(final JdbcCallRefCursorExtractor extractor) {
            if (this.refCursorExtractors == null) {
                this.refCursorExtractors = new ArrayList<JdbcCallRefCursorExtractor>();
            }
            this.refCursorExtractors.add(extractor);
        }
    }
}
