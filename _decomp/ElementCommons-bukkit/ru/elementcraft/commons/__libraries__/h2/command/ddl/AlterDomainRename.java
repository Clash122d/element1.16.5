// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.function.BiPredicate;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public class AlterDomainRename extends AlterDomain
{
    private String newDomainName;
    
    public AlterDomainRename(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public void setNewDomainName(final String newDomainName) {
        this.newDomainName = newDomainName;
    }
    
    @Override
    long update(final Schema schema, final Domain domain) {
        final Domain domain2 = schema.findDomain(this.newDomainName);
        if (domain2 != null) {
            if (domain != domain2) {
                throw DbException.get(90119, this.newDomainName);
            }
            if (this.newDomainName.equals(domain.getName())) {
                return 0L;
            }
        }
        this.session.getDatabase().renameSchemaObject(this.session, domain, this.newDomainName);
        AlterDomain.forAllDependencies(this.session, domain, null, null, false);
        return 0L;
    }
    
    @Override
    public int getType() {
        return 96;
    }
}
