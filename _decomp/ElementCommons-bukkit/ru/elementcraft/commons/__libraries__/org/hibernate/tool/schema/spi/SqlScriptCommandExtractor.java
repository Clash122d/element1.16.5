// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface SqlScriptCommandExtractor extends Service
{
    List<String> extractCommands(final Reader p0, final Dialect p1);
}
