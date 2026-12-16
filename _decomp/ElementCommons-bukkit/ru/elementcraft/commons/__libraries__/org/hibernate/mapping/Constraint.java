// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.security.NoSuchAlgorithmException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.List;
import java.util.Arrays;
import java.util.function.Function;
import java.util.Comparator;
import java.util.ArrayList;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;

public abstract class Constraint implements Exportable, Serializable
{
    private String name;
    private final ArrayList<Column> columns;
    private Table table;
    
    public Constraint() {
        this.columns = new ArrayList<Column>();
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public static String generateName(final String prefix, final Table table, final Column... columns) {
        final StringBuilder sb = new StringBuilder("table`" + table.getName());
        final Column[] alphabeticalColumns = columns.clone();
        Arrays.sort(alphabeticalColumns, Comparator.comparing((Function<? super Column, ? extends Comparable>)Column::getName));
        for (final Column column : alphabeticalColumns) {
            final String columnName = (column == null) ? "" : column.getName();
            sb.append("column`").append(columnName).append("`");
        }
        return prefix + hashedName(sb.toString());
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public static String generateName(final String prefix, final Table table, final List<Column> columns) {
        final Column[] defensive = columns.stream().filter(thing -> thing instanceof Column).toArray(Column[]::new);
        return generateName(prefix, table, defensive);
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public static String hashedName(final String name) {
        try {
            final MessageDigest md = MessageDigest.getInstance("MD5");
            md.reset();
            md.update(name.getBytes());
            final byte[] digest = md.digest();
            final BigInteger bigInt = new BigInteger(1, digest);
            return bigInt.toString(35);
        }
        catch (final NoSuchAlgorithmException e) {
            throw new HibernateException("Unable to generate a hashed Constraint name", e);
        }
    }
    
    public void addColumn(final Column column) {
        if (!this.columns.contains(column)) {
            this.columns.add(column);
        }
    }
    
    public void addColumns(final Value value) {
        for (final Selectable selectable : value.getSelectables()) {
            if (selectable.isFormula()) {
                throw new MappingException("constraint involves a formula: " + this.name);
            }
            this.addColumn((Column)selectable);
        }
    }
    
    public boolean containsColumn(final Column column) {
        return this.columns.contains(column);
    }
    
    public int getColumnSpan() {
        return this.columns.size();
    }
    
    public Column getColumn(final int i) {
        return this.columns.get(i);
    }
    
    public Table getTable() {
        return this.table;
    }
    
    public void setTable(final Table table) {
        this.table = table;
    }
    
    @Deprecated(forRemoval = true)
    public boolean isGenerated(final Dialect dialect) {
        return true;
    }
    
    public List<Column> getColumns() {
        return this.columns;
    }
    
    @Deprecated(since = "6.2", forRemoval = true)
    public abstract String sqlConstraintString(final SqlStringGenerationContext p0, final String p1, final String p2, final String p3);
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "(" + this.getTable().getName() + this.getColumns() + ") as " + this.name;
    }
    
    @Deprecated(since = "6.5", forRemoval = true)
    public abstract String generatedConstraintNamePrefix();
}
