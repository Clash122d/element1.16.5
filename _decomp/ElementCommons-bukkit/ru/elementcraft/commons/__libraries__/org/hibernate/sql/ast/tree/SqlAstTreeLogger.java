// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.ValidIdRange;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.annotations.MessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.SubSystemLogging;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.BasicLogger;

@SubSystemLogging(name = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.sql.ast.tree", description = "Logging related to the processing of SQL AST trees")
@MessageLogger(projectCode = "HHH")
@ValidIdRange(min = 90005401, max = 90005500)
public interface SqlAstTreeLogger extends BasicLogger
{
    public static final String LOGGER_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.orm.sql.ast.tree";
    public static final SqlAstTreeLogger INSTANCE = Logger.getMessageLogger(SqlAstTreeLogger.class, "ru.elementcraft.commons.__libraries__.org.hibernate.orm.sql.ast.tree");
}
