// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.unique;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Column;

public interface UniqueDelegate
{
    String getColumnDefinitionUniquenessFragment(final Column p0, final SqlStringGenerationContext p1);
    
    String getTableCreationUniqueConstraintsFragment(final Table p0, final SqlStringGenerationContext p1);
    
    String getAlterTableToAddUniqueKeyCommand(final UniqueKey p0, final Metadata p1, final SqlStringGenerationContext p2);
    
    String getAlterTableToDropUniqueKeyCommand(final UniqueKey p0, final Metadata p1, final SqlStringGenerationContext p2);
}
