// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.sql.ast.create", description = "Logging related to the creation of SQL AST trees")
public interface SqlTreeCreationLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.sql.ast.create";
    public static final Logger LOGGER = Logger.getLogger("ru.elementcraft.commons.__libraries__.org.hibernate.orm.sql.ast.create");
}
