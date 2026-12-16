// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.command.CommandContainer;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.util.ScriptReader;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.nio.charset.Charset;

public class RunScriptCommand extends ScriptBase
{
    private static final char UTF8_BOM = '\ufeff';
    private Charset charset;
    private boolean quirksMode;
    private boolean variableBinary;
    private boolean from1X;
    
    public RunScriptCommand(final SessionLocal sessionLocal) {
        super(sessionLocal);
        this.charset = StandardCharsets.UTF_8;
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        int n = 0;
        final boolean quirksMode = this.session.isQuirksMode();
        final boolean variableBinary = this.session.isVariableBinary();
        try {
            this.openInput(this.charset);
            this.reader.mark(1);
            if (this.reader.read() != 65279) {
                this.reader.reset();
            }
            if (this.quirksMode) {
                this.session.setQuirksMode(true);
            }
            if (this.variableBinary) {
                this.session.setVariableBinary(true);
            }
            final ScriptReader scriptReader = new ScriptReader(this.reader);
            while (true) {
                final String statement = scriptReader.readStatement();
                if (statement == null) {
                    break;
                }
                this.execute(statement);
                if ((++n & 0x7F) != 0x0) {
                    continue;
                }
                this.checkCanceled();
            }
            scriptReader.close();
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
        finally {
            if (this.quirksMode) {
                this.session.setQuirksMode(quirksMode);
            }
            if (this.variableBinary) {
                this.session.setVariableBinary(variableBinary);
            }
            this.closeIO();
        }
        return n;
    }
    
    private void execute(String s) {
        if (this.from1X) {
            s = s.trim();
            if (s.startsWith("INSERT INTO SYSTEM_LOB_STREAM VALUES(")) {
                final int index = s.indexOf(", NULL, '");
                if (index >= 0) {
                    s = new StringBuilder(s.length() + 1).append(s, 0, index + 8).append("X'").append(s, index + 9, s.length()).toString();
                }
            }
        }
        try {
            final CommandContainer commandContainer = new CommandContainer(this.session, s, this.session.prepare(s));
            if (commandContainer.isQuery()) {
                commandContainer.executeQuery(0L, false);
            }
            else {
                commandContainer.executeUpdate(null);
            }
        }
        catch (final DbException ex) {
            throw ex.addSQL(s);
        }
    }
    
    public void setCharset(final Charset charset) {
        this.charset = charset;
    }
    
    public void setQuirksMode(final boolean quirksMode) {
        this.quirksMode = quirksMode;
    }
    
    public void setVariableBinary(final boolean variableBinary) {
        this.variableBinary = variableBinary;
    }
    
    public void setFrom1X() {
        final boolean variableBinary = true;
        this.from1X = variableBinary;
        this.quirksMode = variableBinary;
        this.variableBinary = variableBinary;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return null;
    }
    
    @Override
    public int getType() {
        return 64;
    }
}
