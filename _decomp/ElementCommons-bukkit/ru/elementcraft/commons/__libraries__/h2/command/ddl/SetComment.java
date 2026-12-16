// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Comment;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class SetComment extends DefineCommand
{
    private String schemaName;
    private String objectName;
    private boolean column;
    private String columnName;
    private int objectType;
    private Expression expr;
    
    public SetComment(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    @Override
    public long update() {
        final Database database = this.session.getDatabase();
        DbObject dbObject = null;
        int n = 50000;
        if (this.schemaName == null) {
            this.schemaName = this.session.getCurrentSchemaName();
        }
        switch (this.objectType) {
            case 11: {
                final Schema schema = database.getSchema(this.schemaName);
                this.session.getUser().checkSchemaOwner(schema);
                dbObject = schema.getConstant(this.objectName);
                break;
            }
            case 5: {
                final Schema schema2 = database.getSchema(this.schemaName);
                this.session.getUser().checkSchemaOwner(schema2);
                dbObject = schema2.getConstraint(this.objectName);
                break;
            }
            case 9: {
                final Schema schema3 = database.getSchema(this.schemaName);
                this.session.getUser().checkSchemaOwner(schema3);
                dbObject = schema3.findFunction(this.objectName);
                n = 90077;
                break;
            }
            case 1: {
                final Schema schema4 = database.getSchema(this.schemaName);
                this.session.getUser().checkSchemaOwner(schema4);
                dbObject = schema4.getIndex(this.objectName);
                break;
            }
            case 7: {
                this.session.getUser().checkAdmin();
                this.schemaName = null;
                dbObject = database.findRole(this.objectName);
                n = 90070;
                break;
            }
            case 10: {
                this.schemaName = null;
                final Schema schema5 = database.getSchema(this.objectName);
                this.session.getUser().checkSchemaOwner(schema5);
                dbObject = schema5;
                break;
            }
            case 3: {
                final Schema schema6 = database.getSchema(this.schemaName);
                this.session.getUser().checkSchemaOwner(schema6);
                dbObject = schema6.getSequence(this.objectName);
                break;
            }
            case 0: {
                final Schema schema7 = database.getSchema(this.schemaName);
                this.session.getUser().checkSchemaOwner(schema7);
                dbObject = schema7.getTableOrView(this.session, this.objectName);
                break;
            }
            case 4: {
                final Schema schema8 = database.getSchema(this.schemaName);
                this.session.getUser().checkSchemaOwner(schema8);
                dbObject = schema8.findTrigger(this.objectName);
                n = 90042;
                break;
            }
            case 2: {
                this.session.getUser().checkAdmin();
                this.schemaName = null;
                dbObject = database.getUser(this.objectName);
                break;
            }
            case 12: {
                final Schema schema9 = database.getSchema(this.schemaName);
                this.session.getUser().checkSchemaOwner(schema9);
                dbObject = schema9.findDomain(this.objectName);
                n = 90120;
                break;
            }
        }
        if (dbObject == null) {
            throw DbException.get(n, this.objectName);
        }
        String string = this.expr.optimize(this.session).getValue(this.session).getString();
        if (string != null && string.isEmpty()) {
            string = null;
        }
        if (this.column) {
            ((Table)dbObject).getColumn(this.columnName).setComment(string);
        }
        else {
            dbObject.setComment(string);
        }
        if (this.column || this.objectType == 0 || this.objectType == 2 || this.objectType == 1 || this.objectType == 5) {
            database.updateMeta(this.session, dbObject);
        }
        else {
            final Comment comment = database.findComment(dbObject);
            if (comment == null) {
                if (string != null) {
                    final Comment comment2 = new Comment(database, this.getObjectId(), dbObject);
                    comment2.setCommentText(string);
                    database.addDatabaseObject(this.session, comment2);
                }
            }
            else if (string == null) {
                database.removeDatabaseObject(this.session, comment);
            }
            else {
                comment.setCommentText(string);
                database.updateMeta(this.session, comment);
            }
        }
        return 0L;
    }
    
    public void setCommentExpression(final Expression expr) {
        this.expr = expr;
    }
    
    public void setObjectName(final String objectName) {
        this.objectName = objectName;
    }
    
    public void setObjectType(final int objectType) {
        this.objectType = objectType;
    }
    
    public void setColumnName(final String columnName) {
        this.columnName = columnName;
    }
    
    public void setSchemaName(final String schemaName) {
        this.schemaName = schemaName;
    }
    
    public void setColumn(final boolean column) {
        this.column = column;
    }
    
    @Override
    public int getType() {
        return 52;
    }
}
