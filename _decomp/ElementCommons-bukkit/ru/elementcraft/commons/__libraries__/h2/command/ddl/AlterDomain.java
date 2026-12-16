// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.function.BiPredicate;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public abstract class AlterDomain extends SchemaOwnerCommand
{
    String domainName;
    boolean ifDomainExists;
    
    public static void forAllDependencies(final SessionLocal sessionLocal, final Domain domain, final BiPredicate<Domain, Column> biPredicate, final BiPredicate<Domain, Domain> biPredicate2, final boolean b) {
        final Database database = sessionLocal.getDatabase();
        for (final Schema schema : database.getAllSchemasNoMeta()) {
            for (final Domain domain2 : schema.getAllDomains()) {
                if (domain2.getDomain() == domain && (biPredicate2 == null || biPredicate2.test(domain, domain2))) {
                    if (b) {
                        domain.prepareExpressions(sessionLocal);
                    }
                    database.updateMeta(sessionLocal, domain2);
                }
            }
            for (final Table table : schema.getAllTablesAndViews(null)) {
                if (forTable(sessionLocal, domain, biPredicate, b, table)) {
                    database.updateMeta(sessionLocal, table);
                }
            }
        }
        final Iterator<Table> iterator4 = sessionLocal.getLocalTempTables().iterator();
        while (iterator4.hasNext()) {
            forTable(sessionLocal, domain, biPredicate, b, iterator4.next());
        }
    }
    
    private static boolean forTable(final SessionLocal sessionLocal, final Domain domain, final BiPredicate<Domain, Column> biPredicate, final boolean b, final Table table) {
        boolean b2 = false;
        for (final Column column : table.getColumns()) {
            if (column.getDomain() == domain && (biPredicate == null || biPredicate.test(domain, column))) {
                if (b) {
                    column.prepareExpressions(sessionLocal);
                }
                b2 = true;
            }
        }
        return b2;
    }
    
    AlterDomain(final SessionLocal sessionLocal, final Schema schema) {
        super(sessionLocal, schema);
    }
    
    public final void setDomainName(final String domainName) {
        this.domainName = domainName;
    }
    
    public final void setIfDomainExists(final boolean ifDomainExists) {
        this.ifDomainExists = ifDomainExists;
    }
    
    @Override
    final long update(final Schema schema) {
        final Domain domain = this.getSchema().findDomain(this.domainName);
        if (domain != null) {
            return this.update(schema, domain);
        }
        if (this.ifDomainExists) {
            return 0L;
        }
        throw DbException.get(90120, this.domainName);
    }
    
    abstract long update(final Schema p0, final Domain p1);
}
