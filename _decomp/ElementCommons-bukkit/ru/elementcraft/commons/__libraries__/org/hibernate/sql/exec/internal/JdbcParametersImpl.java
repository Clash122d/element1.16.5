// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameters;

public class JdbcParametersImpl implements JdbcParameters
{
    public static final JdbcParametersImpl NO_PARAMETERS;
    private Set<JdbcParameter> jdbcParameters;
    
    @Override
    public void addParameter(final JdbcParameter parameter) {
        if (this.jdbcParameters == null) {
            this.jdbcParameters = new HashSet<JdbcParameter>();
        }
        this.jdbcParameters.add(parameter);
    }
    
    @Override
    public void addParameters(final Collection<JdbcParameter> parameters) {
        if (this.jdbcParameters == null) {
            this.jdbcParameters = new HashSet<JdbcParameter>();
        }
        this.jdbcParameters.addAll(parameters);
    }
    
    @Override
    public Set<JdbcParameter> getJdbcParameters() {
        return (this.jdbcParameters == null) ? Collections.emptySet() : this.jdbcParameters;
    }
    
    static {
        NO_PARAMETERS = new JdbcParametersImpl();
    }
}
