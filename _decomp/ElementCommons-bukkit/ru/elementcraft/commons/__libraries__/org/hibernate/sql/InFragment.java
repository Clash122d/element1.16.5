// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class InFragment
{
    public static final String NULL = "null";
    public static final String NOT_NULL = "not null";
    protected String columnName;
    protected List<Object> values;
    
    public InFragment() {
        this.values = new ArrayList<Object>();
    }
    
    public InFragment addValue(final Object value) {
        this.values.add(value);
        return this;
    }
    
    public InFragment addValues(final Object[] values) {
        Collections.addAll(this.values, values);
        return this;
    }
    
    public InFragment setColumn(final String columnName) {
        this.columnName = columnName;
        return this;
    }
    
    public InFragment setColumn(final String alias, final String columnName) {
        this.columnName = StringHelper.qualify(alias, columnName);
        return this.setColumn(this.columnName);
    }
    
    public InFragment setFormula(final String alias, final String formulaTemplate) {
        this.columnName = StringHelper.replace(formulaTemplate, "$PlaceHolder$", alias);
        return this.setColumn(this.columnName);
    }
    
    public List<Object> getValues() {
        return this.values;
    }
    
    public String toFragmentString() {
        final StringBuilder buf = new StringBuilder(this.values.size() * 5);
        switch (this.values.size()) {
            case 0: {
                return "0=1";
            }
            case 1: {
                final Object value = this.values.get(0);
                buf.append(this.columnName);
                if ("null".equals(value)) {
                    buf.append(" is null");
                }
                else if ("not null".equals(value)) {
                    buf.append(" is not null");
                }
                else {
                    buf.append('=').append(value);
                }
                return buf.toString();
            }
            default: {
                boolean allowNull = false;
                for (final Object value2 : this.values) {
                    if ("null".equals(value2)) {
                        allowNull = true;
                    }
                    else {
                        if ("not null".equals(value2)) {
                            throw new IllegalArgumentException("not null makes no sense for in expression");
                        }
                        continue;
                    }
                }
                if (allowNull) {
                    buf.append('(').append(this.columnName).append(" is null or ").append(this.columnName).append(" in (");
                }
                else {
                    buf.append(this.columnName).append(" in (");
                }
                for (final Object value2 : this.values) {
                    if (!"null".equals(value2)) {
                        buf.append(value2);
                        buf.append(", ");
                    }
                }
                buf.setLength();
                if (allowNull) {
                    buf.append("))");
                }
                else {
                    buf.append(')');
                }
                return buf.toString();
            }
        }
    }
}
