// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class ColumnWriteFragment implements Expression
{
    private final String fragment;
    private final List<ColumnValueParameter> parameters;
    private final JdbcMapping jdbcMapping;
    
    public ColumnWriteFragment(final String fragment, final JdbcMapping jdbcMapping) {
        this(fragment, Collections.emptyList(), jdbcMapping);
    }
    
    public ColumnWriteFragment(final String fragment, final ColumnValueParameter parameter, final JdbcMapping jdbcMapping) {
        this(fragment, Collections.singletonList(parameter), jdbcMapping);
        assert parameter != null;
    }
    
    public ColumnWriteFragment(final String fragment, final List<ColumnValueParameter> parameters, final JdbcMapping jdbcMapping) {
        this.fragment = fragment;
        this.parameters = parameters;
        this.jdbcMapping = jdbcMapping;
    }
    
    public String getFragment() {
        return this.fragment;
    }
    
    public Collection<ColumnValueParameter> getParameters() {
        return this.parameters;
    }
    
    @Override
    public JdbcMapping getExpressionType() {
        return this.jdbcMapping;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitColumnWriteFragment(this);
    }
    
    @Override
    public String toString() {
        switch (this.parameters.size()) {
            case 0: {
                return String.format(Locale.ROOT, "ColumnWriteFragment(%s)@%s", this.fragment, this.hashCode());
            }
            case 1: {
                return String.format(Locale.ROOT, "ColumnWriteFragment(%s = %s (%s))@%s", this.parameters.get(0).getColumnReference().getColumnExpression(), this.fragment, this.parameters.get(0).getUsage(), this.hashCode());
            }
            default: {
                return String.format(Locale.ROOT, "ColumnWriteFragment(%s = %s (%s))@%s", this.parameters, this.fragment, this.parameters.get(0).getUsage(), this.hashCode());
            }
        }
    }
}
