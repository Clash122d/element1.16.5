// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import java.util.Set;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.HashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class SimpleSelect implements RestrictionRenderingContext
{
    protected String tableName;
    protected String orderBy;
    protected String comment;
    protected List<String> columns;
    protected Map<String, String> aliases;
    protected List<Restriction> restrictions;
    protected LockOptions lockOptions;
    private final Dialect dialect;
    private final ParameterMarkerStrategy parameterMarkerStrategy;
    private int parameterCount;
    
    public SimpleSelect(final SessionFactoryImplementor factory) {
        this.columns = new ArrayList<String>();
        this.aliases = new HashMap<String, String>();
        this.restrictions = new ArrayList<Restriction>();
        this.lockOptions = new LockOptions(LockMode.READ);
        final JdbcServices jdbcServices = factory.getJdbcServices();
        this.dialect = jdbcServices.getDialect();
        this.parameterMarkerStrategy = jdbcServices.getParameterMarkerStrategy();
    }
    
    @Override
    public String makeParameterMarker() {
        return this.parameterMarkerStrategy.createMarker(++this.parameterCount, null);
    }
    
    public SimpleSelect setTableName(final String tableName) {
        this.tableName = tableName;
        return this;
    }
    
    public SimpleSelect addColumns(final String[] columnNames) {
        for (final String columnName : columnNames) {
            if (columnName != null) {
                this.addColumn(columnName);
            }
        }
        return this;
    }
    
    public SimpleSelect addColumn(final String columnName) {
        this.columns.add(columnName);
        return this;
    }
    
    public SimpleSelect addColumn(final String columnName, final String alias) {
        this.columns.add(columnName);
        this.aliases.put(columnName, alias);
        return this;
    }
    
    public SimpleSelect addWhereToken(final String condition) {
        if (condition != null) {
            this.restrictions.add(new CompleteRestriction(condition));
        }
        return this;
    }
    
    public SimpleSelect addRestriction(final String columnName) {
        this.restrictions.add(new ComparisonRestriction(columnName));
        return this;
    }
    
    public SimpleSelect addRestriction(final String lhs, final ComparisonRestriction.Operator op, final String rhs) {
        this.restrictions.add(new ComparisonRestriction(lhs, op, rhs));
        return this;
    }
    
    public SimpleSelect addRestriction(final String... columnNames) {
        for (int i = 0; i < columnNames.length; ++i) {
            if (columnNames[i] != null) {
                this.addRestriction(columnNames[i]);
            }
        }
        return this;
    }
    
    public SimpleSelect setLockOptions(final LockOptions lockOptions) {
        LockOptions.copy(lockOptions, this.lockOptions);
        return this;
    }
    
    public SimpleSelect setLockMode(final LockMode lockMode) {
        this.lockOptions.setLockMode(lockMode);
        return this;
    }
    
    public SimpleSelect setOrderBy(final String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    
    public SimpleSelect setComment(final String comment) {
        this.comment = comment;
        return this;
    }
    
    public String toStatementString() {
        final StringBuilder buf = new StringBuilder(this.columns.size() * 10 + this.tableName.length() + this.restrictions.size() * 10 + 10);
        this.applyComment(buf);
        this.applySelectClause(buf);
        this.applyFromClause(buf);
        this.applyWhereClause(buf);
        this.applyOrderBy(buf);
        final String selectString = (this.lockOptions != null) ? this.dialect.applyLocksToSql(buf.toString(), this.lockOptions, null) : buf.toString();
        return this.dialect.transformSelectString(selectString);
    }
    
    private void applyComment(final StringBuilder buf) {
        if (this.comment != null) {
            buf.append("/* ").append(Dialect.escapeComment(this.comment)).append(" */ ");
        }
    }
    
    private void applySelectClause(final StringBuilder buf) {
        buf.append("select ");
        boolean appendComma = false;
        final Set<String> uniqueColumns = new HashSet<String>();
        for (int i = 0; i < this.columns.size(); ++i) {
            final String col = this.columns.get(i);
            final String alias = this.aliases.get(col);
            if (uniqueColumns.add((alias == null) ? col : alias)) {
                if (appendComma) {
                    buf.append(", ");
                }
                buf.append(col);
                if (alias != null && !alias.equals(col)) {
                    buf.append(" as ").append(alias);
                }
                appendComma = true;
            }
        }
    }
    
    private void applyFromClause(final StringBuilder buf) {
        buf.append(" from ").append(this.dialect.appendLockHint(this.lockOptions, this.tableName));
    }
    
    private void applyWhereClause(final StringBuilder buf) {
        if (this.restrictions.isEmpty()) {
            return;
        }
        buf.append(" where ");
        for (int i = 0; i < this.restrictions.size(); ++i) {
            if (i > 0) {
                buf.append(" and ");
            }
            final Restriction restriction = this.restrictions.get(i);
            restriction.render(buf, this);
        }
    }
    
    private void applyOrderBy(final StringBuilder buf) {
        if (this.orderBy != null) {
            buf.append(' ').append(this.orderBy);
        }
    }
}
