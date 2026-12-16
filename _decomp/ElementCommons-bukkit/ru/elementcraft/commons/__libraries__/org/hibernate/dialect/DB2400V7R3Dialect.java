// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.DB2IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity.IdentityColumnSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.DB2iSequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence.SequenceSupport;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.AlterTableUniqueDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique.UniqueDelegate;

@Deprecated
public class DB2400V7R3Dialect extends DB2400Dialect
{
    private final UniqueDelegate uniqueDelegate;
    
    public DB2400V7R3Dialect() {
        this.uniqueDelegate = new AlterTableUniqueDelegate(this);
    }
    
    @Override
    public UniqueDelegate getUniqueDelegate() {
        return this.uniqueDelegate;
    }
    
    @Override
    public SequenceSupport getSequenceSupport() {
        return DB2iSequenceSupport.INSTANCE;
    }
    
    @Override
    public String getQuerySequencesString() {
        return "select distinct sequence_name from qsys2.syssequences where current_schema='*LIBL' and sequence_schema in (select schema_name from qsys2.library_list_info) or sequence_schema=current_schema";
    }
    
    @Override
    public IdentityColumnSupport getIdentityColumnSupport() {
        return DB2IdentityColumnSupport.INSTANCE;
    }
}
