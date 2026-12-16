// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate;

import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.FilterDefinition;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterImpl;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterJdbcParameter;
import java.util.List;

public class FilterPredicate implements Predicate
{
    private final List<FilterFragmentPredicate> fragments;
    private List<FilterJdbcParameter> parameters;
    
    public FilterPredicate() {
        this.fragments = new ArrayList<FilterFragmentPredicate>();
    }
    
    public void applyFragment(final FilterFragmentPredicate predicate) {
        this.fragments.add(predicate);
    }
    
    public void applyFragment(final String processedFragment, final FilterImpl filter, final List<String> parameterNames) {
        this.fragments.add(new FilterFragmentPredicate(processedFragment, filter, parameterNames));
    }
    
    public void applyParameter(final FilterJdbcParameter parameter) {
        if (this.parameters == null) {
            this.parameters = new ArrayList<FilterJdbcParameter>();
        }
        this.parameters.add(parameter);
    }
    
    public List<FilterFragmentPredicate> getFragments() {
        return this.fragments;
    }
    
    public List<FilterJdbcParameter> getParameters() {
        return this.parameters;
    }
    
    @Override
    public boolean isEmpty() {
        return this.fragments.isEmpty();
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitFilterPredicate(this);
    }
    
    @Override
    public JdbcMappingContainer getExpressionType() {
        return null;
    }
    
    public static class FilterFragmentParameter
    {
        private final String filterName;
        private final String parameterName;
        private final JdbcMapping valueMapping;
        private final Object value;
        
        public FilterFragmentParameter(final String filterName, final String parameterName, final JdbcMapping valueMapping, final Object value) {
            this.filterName = filterName;
            this.parameterName = parameterName;
            this.valueMapping = valueMapping;
            this.value = value;
        }
        
        public String getFilterName() {
            return this.filterName;
        }
        
        public String getParameterName() {
            return this.parameterName;
        }
        
        public JdbcMapping getValueMapping() {
            return this.valueMapping;
        }
        
        public Object getValue() {
            return this.value;
        }
    }
    
    public static class FilterFragmentPredicate implements Predicate
    {
        private final FilterImpl filter;
        private final String sqlFragment;
        private final List<FilterFragmentParameter> parameters;
        
        public FilterFragmentPredicate(final String sqlFragment, final FilterImpl filter, final List<String> parameterNames) {
            this.filter = filter;
            this.sqlFragment = sqlFragment;
            if (CollectionHelper.isEmpty(parameterNames)) {
                this.parameters = null;
            }
            else {
                this.parameters = (List<FilterFragmentParameter>)CollectionHelper.arrayList(parameterNames.size());
                for (int i = 0; i < parameterNames.size(); ++i) {
                    final String paramName = parameterNames.get(i);
                    final Object paramValue = this.retrieveParamValue(filter, paramName);
                    final FilterDefinition filterDefinition = filter.getFilterDefinition();
                    final JdbcMapping jdbcMapping = filterDefinition.getParameterJdbcMapping(paramName);
                    this.parameters.add(new FilterFragmentParameter(filter.getName(), paramName, jdbcMapping, paramValue));
                }
            }
        }
        
        public FilterImpl getFilter() {
            return this.filter;
        }
        
        public String getFilterName() {
            return this.filter.getName();
        }
        
        public String getSqlFragment() {
            return this.sqlFragment;
        }
        
        public List<FilterFragmentParameter> getParameters() {
            return this.parameters;
        }
        
        @Override
        public void accept(final SqlAstWalker sqlTreeWalker) {
            sqlTreeWalker.visitFilterFragmentPredicate(this);
        }
        
        @Override
        public JdbcMappingContainer getExpressionType() {
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return false;
        }
        
        private Object retrieveParamValue(final FilterImpl filter, final String paramName) {
            final Object value = filter.getParameter(paramName);
            if (value != null) {
                return value;
            }
            final Supplier<?> filterParamResolver = filter.getParameterResolver(paramName);
            return (filterParamResolver == null) ? null : filterParamResolver.get();
        }
    }
}
