// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class Delete implements RestrictionRenderingContext
{
    protected String tableName;
    protected String comment;
    protected final List<Restriction> restrictions;
    private final ParameterMarkerStrategy parameterMarkerStrategy;
    private int parameterCount;
    
    public Delete(final SessionFactoryImplementor factory) {
        this(factory.getFastSessionServices().parameterMarkerStrategy);
    }
    
    public Delete(final ParameterMarkerStrategy parameterMarkerStrategy) {
        this.restrictions = new ArrayList<Restriction>();
        this.parameterMarkerStrategy = parameterMarkerStrategy;
    }
    
    public Delete setTableName(final String tableName) {
        this.tableName = tableName;
        return this;
    }
    
    public Delete setComment(final String comment) {
        this.comment = comment;
        return this;
    }
    
    public Delete addColumnRestriction(final String columnName) {
        this.restrictions.add(new ComparisonRestriction(columnName));
        return this;
    }
    
    public Delete addColumnRestriction(final String... columnNames) {
        for (int i = 0; i < columnNames.length; ++i) {
            if (columnNames[i] != null) {
                this.addColumnRestriction(columnNames[i]);
            }
        }
        return this;
    }
    
    public Delete addColumnIsNullRestriction(final String columnName) {
        this.restrictions.add(new NullnessRestriction(columnName));
        return this;
    }
    
    public Delete addColumnIsNotNullRestriction(final String columnName) {
        this.restrictions.add(new NullnessRestriction(columnName, false));
        return this;
    }
    
    public Delete setVersionColumnName(final String versionColumnName) {
        if (versionColumnName != null) {
            this.addColumnRestriction(versionColumnName);
        }
        return this;
    }
    
    public String toStatementString() {
        final StringBuilder buf = new StringBuilder(this.tableName.length() + 10);
        this.applyComment(buf);
        buf.append("delete from ").append(this.tableName);
        this.applyRestrictions(buf);
        return buf.toString();
    }
    
    private void applyComment(final StringBuilder buf) {
        if (this.comment != null) {
            buf.append("/* ").append(Dialect.escapeComment(this.comment)).append(" */ ");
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
            this.restrictions.get(i).render(buf, this);
        }
    }
    
    @Override
    public String makeParameterMarker() {
        return this.parameterMarkerStrategy.createMarker(++this.parameterCount, null);
    }
}
