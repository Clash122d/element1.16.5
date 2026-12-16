// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Constant;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

public class CreateConstant extends SchemaOwnerCommand
{
    private String constantName;
    private Expression expression;
    private boolean ifNotExists;
    
    public CreateConstant(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    @Override
    long update(final Schema schema) {
        final Database database = this.session.getDatabase();
        if (schema.findConstant(this.constantName) == null) {
            final Constant constant = new Constant(schema, this.getObjectId(), this.constantName);
            this.expression = this.expression.optimize(this.session);
            constant.setValue(this.expression.getValue(this.session));
            database.addSchemaObject(this.session, constant);
            return 0L;
        }
        if (this.ifNotExists) {
            return 0L;
        }
        throw DbException.get(90114, this.constantName);
    }
    
    public void setConstantName(final String constantName) {
        this.constantName = constantName;
    }
    
    public void setExpression(final Expression expression) {
        this.expression = expression;
    }
    
    @Override
    public int getType() {
        return 23;
    }
}
