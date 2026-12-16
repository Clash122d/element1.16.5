// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public class CreateDomain extends SchemaOwnerCommand
{
    private String typeName;
    private boolean ifNotExists;
    private TypeInfo dataType;
    private Domain parentDomain;
    private Expression defaultExpression;
    private Expression onUpdateExpression;
    private String comment;
    private ArrayList<AlterDomainAddConstraint> constraintCommands;
    
    public CreateDomain(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setTypeName(final String typeName) {
        this.typeName = typeName;
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setDataType(final TypeInfo dataType) {
        this.dataType = dataType;
    }
    
    public void setParentDomain(final Domain parentDomain) {
        this.parentDomain = parentDomain;
    }
    
    public void setDefaultExpression(final Expression defaultExpression) {
        this.defaultExpression = defaultExpression;
    }
    
    public void setOnUpdateExpression(final Expression onUpdateExpression) {
        this.onUpdateExpression = onUpdateExpression;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    @Override
    long update(final Schema schema) {
        if (schema.findDomain(this.typeName) == null) {
            if (this.typeName.indexOf(32) < 0) {
                final DataType typeByName = DataType.getTypeByName(this.typeName, this.session.getDatabase().getMode());
                if (typeByName != null) {
                    if (this.session.getDatabase().equalsIdentifiers(this.typeName, Value.getTypeName(typeByName.type))) {
                        throw DbException.get(90119, this.typeName);
                    }
                    final Table firstUserTable = this.session.getDatabase().getFirstUserTable();
                    if (firstUserTable != null) {
                        final StringBuilder append = new StringBuilder(this.typeName).append(" (");
                        firstUserTable.getSQL(append, 3).append(')');
                        throw DbException.get(90119, append.toString());
                    }
                }
            }
            final Domain domain = new Domain(schema, this.getObjectId(), this.typeName);
            domain.setDataType((this.dataType != null) ? this.dataType : this.parentDomain.getDataType());
            domain.setDomain(this.parentDomain);
            domain.setDefaultExpression(this.session, this.defaultExpression);
            domain.setOnUpdateExpression(this.session, this.onUpdateExpression);
            domain.setComment(this.comment);
            schema.getDatabase().addSchemaObject(this.session, domain);
            if (this.constraintCommands != null) {
                final Iterator<AlterDomainAddConstraint> iterator = this.constraintCommands.iterator();
                while (iterator.hasNext()) {
                    iterator.next().update();
                }
            }
            return 0L;
        }
        if (this.ifNotExists) {
            return 0L;
        }
        throw DbException.get(90119, this.typeName);
    }
    
    @Override
    public int getType() {
        return 33;
    }
    
    public void addConstraintCommand(final AlterDomainAddConstraint e) {
        if (this.constraintCommands == null) {
            this.constraintCommands = Utils.newSmallArrayList();
        }
        this.constraintCommands.add(e);
    }
}
