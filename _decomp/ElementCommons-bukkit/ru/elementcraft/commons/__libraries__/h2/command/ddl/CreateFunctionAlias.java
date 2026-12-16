// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.schema.FunctionAlias;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class CreateFunctionAlias extends SchemaCommand
{
    private String aliasName;
    private String javaClassMethod;
    private boolean deterministic;
    private boolean ifNotExists;
    private boolean force;
    private String source;
    
    public CreateFunctionAlias(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        final Database database = this.session.getDatabase();
        final Schema schema = this.getSchema();
        if (schema.findFunctionOrAggregate(this.aliasName) != null) {
            if (!this.ifNotExists) {
                throw DbException.get(90076, this.aliasName);
            }
        }
        else {
            final int objectId = this.getObjectId();
            FunctionAlias functionAlias;
            if (this.javaClassMethod != null) {
                functionAlias = FunctionAlias.newInstance(schema, objectId, this.aliasName, this.javaClassMethod, this.force);
            }
            else {
                functionAlias = FunctionAlias.newInstanceFromSource(schema, objectId, this.aliasName, this.source, this.force);
            }
            functionAlias.setDeterministic(this.deterministic);
            database.addSchemaObject(this.session, functionAlias);
        }
        return 0L;
    }
    
    public void setAliasName(final String aliasName) {
        this.aliasName = aliasName;
    }
    
    public void setJavaClassMethod(final String s) {
        this.javaClassMethod = StringUtils.replaceAll(s, " ", "");
    }
    
    public void setIfNotExists(final boolean ifNotExists) {
        this.ifNotExists = ifNotExists;
    }
    
    public void setForce(final boolean force) {
        this.force = force;
    }
    
    public void setDeterministic(final boolean deterministic) {
        this.deterministic = deterministic;
    }
    
    public void setSource(final String source) {
        this.source = source;
    }
    
    @Override
    public int getType() {
        return 24;
    }
}
