// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.sql.SQLWarning;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.CommandAcceptanceException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.FormatStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptSourceInput;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.SqlStatementLogger;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi.DdlTransactionIsolator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class GenerationTargetToDatabase implements GenerationTarget
{
    private static final CoreMessageLogger log;
    private final DdlTransactionIsolator ddlTransactionIsolator;
    private final boolean releaseAfterUse;
    private Statement jdbcStatement;
    private final boolean autocommit;
    
    public GenerationTargetToDatabase(final DdlTransactionIsolator ddlTransactionIsolator) {
        this(ddlTransactionIsolator, true);
    }
    
    public GenerationTargetToDatabase(final DdlTransactionIsolator ddlTransactionIsolator, final boolean releaseAfterUse) {
        this(ddlTransactionIsolator, releaseAfterUse, true);
    }
    
    public GenerationTargetToDatabase(final DdlTransactionIsolator ddlTransactionIsolator, final boolean releaseAfterUse, final boolean autocommit) {
        this.ddlTransactionIsolator = ddlTransactionIsolator;
        this.releaseAfterUse = releaseAfterUse;
        this.autocommit = autocommit;
    }
    
    private SqlStatementLogger getSqlStatementLogger() {
        return this.ddlTransactionIsolator.getJdbcContext().getSqlStatementLogger();
    }
    
    private SqlExceptionHelper getSqlExceptionHelper() {
        return this.ddlTransactionIsolator.getJdbcContext().getSqlExceptionHelper();
    }
    
    private Connection getIsolatedConnection() {
        return this.ddlTransactionIsolator.getIsolatedConnection(this.autocommit);
    }
    
    @Override
    public void prepare() {
    }
    
    @Override
    public void beforeScript(final ScriptSourceInput scriptSource) {
        if (scriptSource.exists()) {
            GenerationTargetToDatabase.log.executingScript(scriptSource.getScriptDescription());
        }
    }
    
    @Override
    public void accept(final String command) {
        this.getSqlStatementLogger().logStatement(command, FormatStyle.NONE.getFormatter());
        try {
            final Statement jdbcStatement = this.jdbcStatement();
            jdbcStatement.execute(command);
            try {
                final SQLWarning warnings = jdbcStatement.getWarnings();
                if (warnings != null) {
                    this.getSqlExceptionHelper().logAndClearWarnings(jdbcStatement);
                }
            }
            catch (final SQLException e) {
                GenerationTargetToDatabase.log.unableToLogSqlWarnings(e);
            }
        }
        catch (final SQLException e2) {
            throw new CommandAcceptanceException("Error executing DDL \"" + command + "\" via JDBC [" + stripSql(e2), (Throwable)e2);
        }
    }
    
    private static String stripSql(final SQLException e) {
        final String message = e.getMessage();
        final int index = message.indexOf(" SQL statement:");
        return (index > 0) ? message.substring(0, index) : message;
    }
    
    private Statement jdbcStatement() {
        if (this.jdbcStatement == null) {
            try {
                this.jdbcStatement = this.getIsolatedConnection().createStatement();
            }
            catch (final SQLException e) {
                throw this.getSqlExceptionHelper().convert(e, "Unable to create JDBC Statement for DDL execution");
            }
        }
        return this.jdbcStatement;
    }
    
    @Override
    public void release() {
        if (this.jdbcStatement != null) {
            try {
                this.jdbcStatement.close();
                this.jdbcStatement = null;
            }
            catch (final SQLException e) {
                throw this.getSqlExceptionHelper().convert(e, "Unable to close JDBC Statement after DDL execution");
            }
        }
        if (this.releaseAfterUse) {
            this.ddlTransactionIsolator.release();
        }
    }
    
    static {
        log = CoreLogging.messageLogger(GenerationTargetToDatabase.class);
    }
}
