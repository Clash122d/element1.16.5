// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.util.HasSQL;

public abstract class DbObject implements HasSQL
{
    public static final int TABLE_OR_VIEW = 0;
    public static final int INDEX = 1;
    public static final int USER = 2;
    public static final int SEQUENCE = 3;
    public static final int TRIGGER = 4;
    public static final int CONSTRAINT = 5;
    public static final int SETTING = 6;
    public static final int ROLE = 7;
    public static final int RIGHT = 8;
    public static final int FUNCTION_ALIAS = 9;
    public static final int SCHEMA = 10;
    public static final int CONSTANT = 11;
    public static final int DOMAIN = 12;
    public static final int COMMENT = 13;
    public static final int AGGREGATE = 14;
    public static final int SYNONYM = 15;
    protected Database database;
    protected Trace trace;
    protected String comment;
    private int id;
    private String objectName;
    private long modificationId;
    private boolean temporary;
    
    protected DbObject(final Database database, final int id, final String objectName, final int n) {
        this.database = database;
        this.trace = database.getTrace(n);
        this.id = id;
        this.objectName = objectName;
        this.modificationId = database.getModificationMetaId();
    }
    
    public final void setModified() {
        this.modificationId = ((this.database == null) ? -1L : this.database.getNextModificationMetaId());
    }
    
    public final long getModificationId() {
        return this.modificationId;
    }
    
    protected final void setObjectName(final String objectName) {
        this.objectName = objectName;
    }
    
    @Override
    public String getSQL(final int n) {
        return Parser.quoteIdentifier(this.objectName, n);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return ParserUtil.quoteIdentifier(sb, this.objectName, n);
    }
    
    public ArrayList<DbObject> getChildren() {
        return null;
    }
    
    public final Database getDatabase() {
        return this.database;
    }
    
    public final int getId() {
        return this.id;
    }
    
    public final String getName() {
        return this.objectName;
    }
    
    protected void invalidate() {
        if (this.id == -1) {
            throw DbException.getInternalError();
        }
        this.setModified();
        this.id = -1;
        this.database = null;
        this.trace = null;
        this.objectName = null;
    }
    
    public final boolean isValid() {
        return this.id != -1;
    }
    
    public String getCreateSQLForCopy(final Table table, final String s) {
        throw DbException.getInternalError(this.toString());
    }
    
    public String getCreateSQLForMeta() {
        return this.getCreateSQL();
    }
    
    public abstract String getCreateSQL();
    
    public String getDropSQL() {
        return null;
    }
    
    public abstract int getType();
    
    public abstract void removeChildrenAndResources(final SessionLocal p0);
    
    public void checkRename() {
    }
    
    public void rename(final String objectName) {
        this.checkRename();
        this.objectName = objectName;
        this.setModified();
    }
    
    public boolean isTemporary() {
        return this.temporary;
    }
    
    public void setTemporary(final boolean temporary) {
        this.temporary = temporary;
    }
    
    public void setComment(final String s) {
        this.comment = ((s != null && !s.isEmpty()) ? s : null);
    }
    
    public String getComment() {
        return this.comment;
    }
    
    @Override
    public String toString() {
        return this.objectName + ":" + this.id + ":" + super.toString();
    }
}
