// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.io.InputStream;
import java.io.Reader;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.h2.store.FileStoreInputStream;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.h2.tools.CompressTool;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.BufferedOutputStream;
import ru.elementcraft.commons.__libraries__.h2.store.FileStoreOutputStream;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.security.SHA256;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.store.FileStore;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.io.BufferedReader;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

abstract class ScriptBase extends Prepared
{
    private static final String SCRIPT_SQL = "script.sql";
    protected OutputStream out;
    protected BufferedReader reader;
    private Expression fileNameExpr;
    private Expression password;
    private String fileName;
    private String cipher;
    private FileStore store;
    private String compressionAlgorithm;
    
    ScriptBase(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setCipher(final String cipher) {
        this.cipher = cipher;
    }
    
    private boolean isEncrypted() {
        return this.cipher != null;
    }
    
    public void setPassword(final Expression password) {
        this.password = password;
    }
    
    public void setFileNameExpr(final Expression fileNameExpr) {
        this.fileNameExpr = fileNameExpr;
    }
    
    protected String getFileName() {
        if (this.fileNameExpr != null && this.fileName == null) {
            this.fileName = this.fileNameExpr.optimize(this.session).getValue(this.session).getString();
            if (this.fileName == null || StringUtils.isWhitespaceOrEmpty(this.fileName)) {
                this.fileName = "script.sql";
            }
            this.fileName = SysProperties.getScriptDirectory() + this.fileName;
        }
        return this.fileName;
    }
    
    @Override
    public boolean isTransactional() {
        return false;
    }
    
    void deleteStore() {
        final String fileName = this.getFileName();
        if (fileName != null && FileUtils.isRegularFile(fileName)) {
            FileUtils.delete(fileName);
        }
    }
    
    private void initStore() {
        final Database database = this.session.getDatabase();
        byte[] keyPasswordHash = null;
        if (this.cipher != null && this.password != null) {
            keyPasswordHash = SHA256.getKeyPasswordHash("script", this.password.optimize(this.session).getValue(this.session).getString().toCharArray());
        }
        (this.store = FileStore.open(database, this.getFileName(), "rw", this.cipher, keyPasswordHash)).setCheckedWriting(false);
        this.store.init();
    }
    
    void openOutput() {
        final String fileName = this.getFileName();
        if (fileName == null) {
            return;
        }
        if (this.isEncrypted()) {
            this.initStore();
            this.out = new FileStoreOutputStream(this.store, this.compressionAlgorithm);
            this.out = new BufferedOutputStream(this.out, 131072);
        }
        else {
            OutputStream outputStream;
            try {
                outputStream = FileUtils.newOutputStream(fileName, false);
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, null);
            }
            this.out = new BufferedOutputStream(outputStream, 4096);
            this.out = CompressTool.wrapOutputStream(this.out, this.compressionAlgorithm, "script.sql");
        }
    }
    
    void openInput(final Charset cs) {
        final String fileName = this.getFileName();
        if (fileName == null) {
            return;
        }
        InputStream wrapInputStream;
        if (this.isEncrypted()) {
            this.initStore();
            wrapInputStream = new FileStoreInputStream(this.store, this.compressionAlgorithm != null, false);
        }
        else {
            InputStream inputStream;
            try {
                inputStream = FileUtils.newInputStream(fileName);
            }
            catch (final IOException ex) {
                throw DbException.convertIOException(ex, fileName);
            }
            wrapInputStream = CompressTool.wrapInputStream(inputStream, this.compressionAlgorithm, "script.sql");
            if (wrapInputStream == null) {
                throw DbException.get(90124, "script.sql in " + fileName);
            }
        }
        this.reader = new BufferedReader(new InputStreamReader(wrapInputStream, cs), 4096);
    }
    
    void closeIO() {
        IOUtils.closeSilently(this.out);
        this.out = null;
        IOUtils.closeSilently(this.reader);
        this.reader = null;
        if (this.store != null) {
            this.store.closeSilently();
            this.store = null;
        }
    }
    
    @Override
    public boolean needRecompile() {
        return false;
    }
    
    public void setCompressionAlgorithm(final String compressionAlgorithm) {
        this.compressionAlgorithm = compressionAlgorithm;
    }
}
