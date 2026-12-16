// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.dbsupport;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.LogFactory;
import java.io.IOException;
import com.sk89q.worldguard.internal.flywaydb.core.api.FlywayException;
import java.io.BufferedReader;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StringUtils;
import java.util.ArrayList;
import java.io.Reader;
import java.io.StringReader;
import java.util.Iterator;
import java.sql.SQLException;
import java.util.List;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.logging.Log;

public class SqlScript
{
    private static final Log LOG;
    private final DbSupport dbSupport;
    private final List<SqlStatement> sqlStatements;
    
    public SqlScript(final String sqlScriptSource, final DbSupport dbSupport) {
        this.dbSupport = dbSupport;
        this.sqlStatements = this.parse(sqlScriptSource);
    }
    
    SqlScript(final DbSupport dbSupport) {
        this.dbSupport = dbSupport;
        this.sqlStatements = null;
    }
    
    public List<SqlStatement> getSqlStatements() {
        return this.sqlStatements;
    }
    
    public void execute(final JdbcTemplate jdbcTemplate) {
        for (final SqlStatement sqlStatement : this.sqlStatements) {
            final String sql = sqlStatement.getSql();
            SqlScript.LOG.debug("Executing SQL: " + sql);
            try {
                jdbcTemplate.executeStatement(sql);
            }
            catch (final SQLException e) {
                throw new FlywaySqlScriptException(sqlStatement.getLineNumber(), sql, e);
            }
        }
    }
    
    List<SqlStatement> parse(final String sqlScriptSource) {
        return this.linesToStatements(this.readLines(new StringReader(sqlScriptSource)));
    }
    
    List<SqlStatement> linesToStatements(final List<String> lines) {
        final List<SqlStatement> statements = new ArrayList<SqlStatement>();
        boolean inMultilineComment = false;
        Delimiter nonStandardDelimiter = null;
        SqlStatementBuilder sqlStatementBuilder = this.dbSupport.createSqlStatementBuilder();
        for (int lineNumber = 1; lineNumber <= lines.size(); ++lineNumber) {
            final String line = lines.get(lineNumber - 1);
            if (sqlStatementBuilder.isEmpty()) {
                if (!StringUtils.hasText(line)) {
                    continue;
                }
                final String trimmedLine = line.trim();
                if (!sqlStatementBuilder.isCommentDirective(trimmedLine)) {
                    if (trimmedLine.startsWith("/*")) {
                        inMultilineComment = true;
                    }
                    if (inMultilineComment) {
                        if (trimmedLine.endsWith("*/")) {
                            inMultilineComment = false;
                        }
                        continue;
                    }
                    else if (sqlStatementBuilder.isSingleLineComment(trimmedLine)) {
                        continue;
                    }
                }
                final Delimiter newDelimiter = sqlStatementBuilder.extractNewDelimiterFromLine(line);
                if (newDelimiter != null) {
                    nonStandardDelimiter = newDelimiter;
                    continue;
                }
                sqlStatementBuilder.setLineNumber(lineNumber);
                if (nonStandardDelimiter != null) {
                    sqlStatementBuilder.setDelimiter(nonStandardDelimiter);
                }
            }
            sqlStatementBuilder.addLine(line);
            if (sqlStatementBuilder.isTerminated()) {
                final SqlStatement sqlStatement = sqlStatementBuilder.getSqlStatement();
                statements.add(sqlStatement);
                SqlScript.LOG.debug("Found statement at line " + sqlStatement.getLineNumber() + ": " + sqlStatement.getSql());
                sqlStatementBuilder = this.dbSupport.createSqlStatementBuilder();
            }
        }
        if (!sqlStatementBuilder.isEmpty()) {
            statements.add(sqlStatementBuilder.getSqlStatement());
        }
        return statements;
    }
    
    private List<String> readLines(final Reader reader) {
        final List<String> lines = new ArrayList<String>();
        final BufferedReader bufferedReader = new BufferedReader(reader);
        try {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                lines.add(line);
            }
        }
        catch (final IOException e) {
            throw new FlywayException("Cannot parse lines", e);
        }
        return lines;
    }
    
    static {
        LOG = LogFactory.getLog(SqlScript.class);
    }
}
