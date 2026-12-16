// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.constraint;

import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.index.Index;

public class ConstraintUnique extends Constraint
{
    private Index index;
    private boolean indexOwner;
    private IndexColumn[] columns;
    private final boolean primaryKey;
    
    public ConstraintUnique(final Schema schema, final int n, final String s, final Table table, final boolean primaryKey) {
        super(schema, n, s, table);
        this.primaryKey = primaryKey;
    }
    
    @Override
    public Type getConstraintType() {
        return this.primaryKey ? Type.PRIMARY_KEY : Type.UNIQUE;
    }
    
    @Override
    public String getCreateSQLForCopy(final Table table, final String s) {
        return this.getCreateSQLForCopy(table, s, true);
    }
    
    private String getCreateSQLForCopy(final Table table, final String str, final boolean b) {
        final StringBuilder sb = new StringBuilder("ALTER TABLE ");
        table.getSQL(sb, 0).append(" ADD CONSTRAINT ");
        if (table.isHidden()) {
            sb.append("IF NOT EXISTS ");
        }
        sb.append(str);
        if (this.comment != null) {
            sb.append(" COMMENT ");
            StringUtils.quoteStringSQL(sb, this.comment);
        }
        sb.append(' ').append(this.getConstraintType().getSqlName()).append('(');
        IndexColumn.writeColumns(sb, this.columns, 0).append(')');
        if (b && this.indexOwner && table == this.table) {
            sb.append(" INDEX ");
            this.index.getSQL(sb, 0);
        }
        return sb.toString();
    }
    
    @Override
    public String getCreateSQLWithoutIndexes() {
        return this.getCreateSQLForCopy(this.table, this.getSQL(0), false);
    }
    
    @Override
    public String getCreateSQL() {
        return this.getCreateSQLForCopy(this.table, this.getSQL(0));
    }
    
    public void setColumns(final IndexColumn[] columns) {
        this.columns = columns;
    }
    
    public IndexColumn[] getColumns() {
        return this.columns;
    }
    
    public void setIndex(final Index index, final boolean indexOwner) {
        this.index = index;
        this.indexOwner = indexOwner;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        if (this.table.getConstraints() != null) {
            for (final Constraint constraint : new ArrayList(this.table.getConstraints())) {
                if (constraint.getReferencedConstraint() == this) {
                    this.database.removeSchemaObject(sessionLocal, constraint);
                }
            }
        }
        this.table.removeConstraint(this);
        if (this.indexOwner) {
            this.table.removeIndexOrTransferOwnership(sessionLocal, this.index);
        }
        this.database.removeMeta(sessionLocal, this.getId());
        this.index = null;
        this.columns = null;
        this.table = null;
        this.invalidate();
    }
    
    @Override
    public void checkRow(final SessionLocal sessionLocal, final Table table, final Row row, final Row row2) {
    }
    
    @Override
    public boolean usesIndex(final Index index) {
        return index == this.index;
    }
    
    @Override
    public void setIndexOwner(final Index index) {
        this.indexOwner = true;
    }
    
    @Override
    public HashSet<Column> getReferencedColumns(final Table table) {
        final HashSet set = new HashSet();
        final IndexColumn[] columns = this.columns;
        for (int length = columns.length, i = 0; i < length; ++i) {
            set.add(columns[i].column);
        }
        return set;
    }
    
    @Override
    public boolean isBefore() {
        return true;
    }
    
    @Override
    public void checkExistingData(final SessionLocal sessionLocal) {
    }
    
    @Override
    public Index getIndex() {
        return this.index;
    }
    
    @Override
    public void rebuild() {
    }
}
