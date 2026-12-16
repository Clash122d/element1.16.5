// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class Insert
{
    protected String tableName;
    protected String comment;
    protected Map<String, String> columns;
    private final Dialect dialect;
    private final ParameterMarkerStrategy parameterMarkerStrategy;
    private int parameterCount;
    
    public Insert(final SessionFactoryImplementor sessionFactory) {
        this(sessionFactory.getFastSessionServices().dialect, sessionFactory.getFastSessionServices().parameterMarkerStrategy);
    }
    
    public Insert(final Dialect dialect, final ParameterMarkerStrategy parameterMarkerStrategy) {
        this.columns = new LinkedHashMap<String, String>();
        this.dialect = dialect;
        this.parameterMarkerStrategy = parameterMarkerStrategy;
    }
    
    protected Dialect getDialect() {
        return this.dialect;
    }
    
    public Insert setComment(final String comment) {
        this.comment = comment;
        return this;
    }
    
    public Map<String, String> getColumns() {
        return this.columns;
    }
    
    public Insert addColumn(final String columnName) {
        return this.addColumn(columnName, "?");
    }
    
    public Insert addColumns(final String[] columnNames) {
        for (final String columnName : columnNames) {
            this.addColumn(columnName);
        }
        return this;
    }
    
    public Insert addColumns(final String[] columnNames, final boolean[] insertable) {
        for (int i = 0; i < columnNames.length; ++i) {
            if (insertable[i]) {
                this.addColumn(columnNames[i]);
            }
        }
        return this;
    }
    
    public Insert addColumns(final String[] columnNames, final boolean[] insertable, final String[] valueExpressions) {
        for (int i = 0; i < columnNames.length; ++i) {
            if (insertable[i]) {
                this.addColumn(columnNames[i], valueExpressions[i]);
            }
        }
        return this;
    }
    
    public Insert addColumn(final String columnName, final String valueExpression) {
        this.columns.put(columnName, valueExpression);
        return this;
    }
    
    public Insert addIdentityColumn(final String columnName) {
        final IdentityColumnSupport identityColumnSupport = this.dialect.getIdentityColumnSupport();
        if (identityColumnSupport.hasIdentityInsertKeyword()) {
            this.addColumn(columnName, identityColumnSupport.getIdentityInsertString());
        }
        return this;
    }
    
    public Insert addGeneratedColumns(final String[] columnNames, final OnExecutionGenerator generator) {
        if (generator.referenceColumnsInSql(this.dialect)) {
            final String[] columnValues = generator.getReferencedColumnValues(this.dialect);
            if (columnNames.length != columnValues.length) {
                throw new MappingException("wrong number of generated columns");
            }
            for (int i = 0; i < columnNames.length; ++i) {
                this.addColumn(columnNames[i], columnValues[i]);
            }
        }
        return this;
    }
    
    public Insert setTableName(final String tableName) {
        this.tableName = tableName;
        return this;
    }
    
    public String toStatementString() {
        final StringBuilder buf = new StringBuilder(this.columns.size() * 15 + this.tableName.length() + 10);
        if (this.comment != null) {
            buf.append("/* ").append(Dialect.escapeComment(this.comment)).append(" */ ");
        }
        buf.append("insert into ").append(this.tableName);
        if (this.columns.isEmpty()) {
            if (!this.dialect.supportsNoColumnsInsert()) {
                throw new MappingException(String.format("The INSERT statement for table [%s] contains no column, and this is not supported by [%s]", this.tableName, this.dialect));
            }
            buf.append(' ').append(this.dialect.getNoColumnsInsertString());
        }
        else {
            buf.append(" (");
            this.renderInsertionSpec(buf);
            buf.append(") values (");
            this.renderRowValues(buf);
            buf.append(')');
        }
        return buf.toString();
    }
    
    private void renderInsertionSpec(final StringBuilder buf) {
        final Iterator<String> itr = this.columns.keySet().iterator();
        while (itr.hasNext()) {
            buf.append(itr.next());
            if (itr.hasNext()) {
                buf.append(", ");
            }
        }
    }
    
    private void renderRowValues(final StringBuilder buf) {
        final Iterator<String> itr = this.columns.values().iterator();
        while (itr.hasNext()) {
            buf.append(this.normalizeExpressionFragment(itr.next()));
            if (itr.hasNext()) {
                buf.append(", ");
            }
        }
    }
    
    private String normalizeExpressionFragment(final String rhs) {
        return rhs.equals("?") ? this.parameterMarkerStrategy.createMarker(++this.parameterCount, null) : rhs;
    }
}
