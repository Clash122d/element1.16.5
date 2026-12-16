// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public interface IndexInformation
{
    Identifier getIndexIdentifier();
    
    List<ColumnInformation> getIndexedColumns();
}
