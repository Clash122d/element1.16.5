// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.script;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SqlScriptException;
import java.io.BufferedReader;
import java.util.LinkedList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SqlScriptCommandExtractor;

public class SingleLineSqlScriptExtractor implements SqlScriptCommandExtractor
{
    public static final String SHORT_NAME = "single-line";
    public static final SqlScriptCommandExtractor INSTANCE;
    
    @Override
    public List<String> extractCommands(final Reader reader, final Dialect dialect) {
        final List<String> statementList = new LinkedList<String>();
        final BufferedReader bufferedReader = new BufferedReader(reader);
        try {
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                final String trimmedLine = line.trim();
                if (!trimmedLine.isEmpty()) {
                    if (!this.isComment(trimmedLine)) {
                        String command;
                        if (trimmedLine.endsWith(";")) {
                            command = trimmedLine.substring(0, trimmedLine.length() - 1);
                        }
                        else {
                            command = trimmedLine;
                        }
                        statementList.add(command);
                    }
                }
            }
            return statementList;
        }
        catch (final IOException e) {
            throw new SqlScriptException("Error during sql-script parsing.", e);
        }
    }
    
    private boolean isComment(final String line) {
        return line.startsWith("--") || line.startsWith("//") || line.startsWith("/*");
    }
    
    static {
        INSTANCE = new SingleLineSqlScriptExtractor();
    }
}
