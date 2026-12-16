// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class Update implements RestrictionRenderingContext
{
    protected String tableName;
    protected String comment;
    protected Map<String, String> assignments;
    protected List<Restriction> restrictions;
    private final ParameterMarkerStrategy parameterMarkerStrategy;
    private int parameterCount;
    
    public Update(final SessionFactoryImplementor factory) {
        this(factory.getFastSessionServices().parameterMarkerStrategy);
    }
    
    public Update(final ParameterMarkerStrategy parameterMarkerStrategy) {
        this.assignments = new LinkedHashMap<String, String>();
        this.restrictions = new ArrayList<Restriction>();
        this.parameterMarkerStrategy = parameterMarkerStrategy;
    }
    
    public String getTableName() {
        return this.tableName;
    }
    
    public Update setTableName(final String tableName) {
        this.tableName = tableName;
        return this;
    }
    
    public Update setComment(final String comment) {
        this.comment = comment;
        return this;
    }
    
    public Update addAssignments(final String... columnNames) {
        for (final String columnName : columnNames) {
            this.addAssignment(columnName);
        }
        return this;
    }
    
    public Update addAssignment(final String columnName) {
        return this.addAssignment(columnName, "?");
    }
    
    public Update addAssignment(final String columnName, final String valueExpression) {
        this.assignments.put(columnName, valueExpression);
        return this;
    }
    
    public Update addRestriction(final String column) {
        this.restrictions.add(new ComparisonRestriction(column));
        return this;
    }
    
    public Update addRestriction(final String... columns) {
        for (int i = 0; i < columns.length; ++i) {
            final String columnName = columns[i];
            if (columnName != null) {
                this.addRestriction(columnName);
            }
        }
        return this;
    }
    
    public Update addRestriction(final String column, final String value) {
        this.restrictions.add(new ComparisonRestriction(column, value));
        return this;
    }
    
    public Update addRestriction(final String column, final ComparisonRestriction.Operator op, final String value) {
        this.restrictions.add(new ComparisonRestriction(column, op, value));
        return this;
    }
    
    private String normalizeExpressionFragment(final String rhs) {
        return rhs.equals("?") ? this.parameterMarkerStrategy.createMarker(++this.parameterCount, null) : rhs;
    }
    
    public Update addColumnIsNullRestriction(final String columnName) {
        this.restrictions.add(new NullnessRestriction(columnName));
        return this;
    }
    
    public Update addColumnIsNotNullRestriction(final String columnName) {
        this.restrictions.add(new NullnessRestriction(columnName, false));
        return this;
    }
    
    public String toStatementString() {
        final StringBuilder buf = new StringBuilder(this.assignments.size() * 15 + this.tableName.length() + 10);
        this.applyComment(buf);
        buf.append("update ").append(this.tableName);
        this.applyAssignments(buf);
        this.applyRestrictions(buf);
        return buf.toString();
    }
    
    private void applyComment(final StringBuilder buf) {
        if (this.comment != null) {
            buf.append("/* ").append(Dialect.escapeComment(this.comment)).append(" */ ");
        }
    }
    
    private void applyAssignments(final StringBuilder buf) {
        buf.append(" set ");
        final Iterator<Map.Entry<String, String>> entries = this.assignments.entrySet().iterator();
        while (entries.hasNext()) {
            final Map.Entry<String, String> entry = entries.next();
            buf.append(entry.getKey()).append('=').append(this.normalizeExpressionFragment(entry.getValue()));
            if (entries.hasNext()) {
                buf.append(", ");
            }
        }
    }
    
    private void applyRestrictions(final StringBuilder buf) {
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
    
    @Override
    public String makeParameterMarker() {
        return this.parameterMarkerStrategy.createMarker(++this.parameterCount, null);
    }
}
