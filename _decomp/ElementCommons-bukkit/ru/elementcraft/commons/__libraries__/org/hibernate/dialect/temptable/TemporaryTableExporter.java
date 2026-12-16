// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;

public interface TemporaryTableExporter
{
    String getSqlCreateCommand(final TemporaryTable p0);
    
    String getSqlDropCommand(final TemporaryTable p0);
    
    String getSqlTruncateCommand(final TemporaryTable p0, final Function<SharedSessionContractImplementor, String> p1, final SharedSessionContractImplementor p2);
}
