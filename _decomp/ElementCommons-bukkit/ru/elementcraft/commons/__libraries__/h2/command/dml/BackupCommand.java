// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.util.zip.ZipEntry;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import java.util.Iterator;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.store.FileLister;
import java.util.zip.ZipOutputStream;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class BackupCommand extends Prepared
{
    private Expression fileNameExpr;
    
    public BackupCommand(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setFileName(final Expression fileNameExpr) {
        this.fileNameExpr = fileNameExpr;
    }
    
    @Override
    public long update() {
        final String string = this.fileNameExpr.getValue(this.session).getString();
        this.session.getUser().checkAdmin();
        this.backupTo(string);
        return 0L;
    }
    
    private void backupTo(final String s) {
        final Database database = this.session.getDatabase();
        if (!database.isPersistent()) {
            throw DbException.get(90126);
        }
        try {
            final Store store = database.getStore();
            store.flush();
            final String name = FileUtils.getName(database.getName());
            try (final OutputStream outputStream = FileUtils.newOutputStream(s, false)) {
                final ZipOutputStream zipOutputStream = new ZipOutputStream(outputStream);
                database.flush();
                final String parent = FileUtils.getParent(database.getName());
                synchronized (database.getLobSyncObject()) {
                    for (final String s2 : FileLister.getDatabaseFiles(FileLister.getDir(FileUtils.getParent(database.getDatabasePath())), name, true)) {
                        if (s2.endsWith(".mv.db")) {
                            final MVStore mvStore = store.getMvStore();
                            final boolean reuseSpace = mvStore.getReuseSpace();
                            mvStore.setReuseSpace(false);
                            try {
                                backupFile(zipOutputStream, parent, s2, store.getInputStream());
                            }
                            finally {
                                mvStore.setReuseSpace(reuseSpace);
                            }
                        }
                    }
                }
                zipOutputStream.close();
            }
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, s);
        }
    }
    
    private static void backupFile(final ZipOutputStream zipOutputStream, String realPath, final String s, final InputStream inputStream) throws IOException {
        final String realPath2 = FileUtils.toRealPath(s);
        realPath = FileUtils.toRealPath(realPath);
        if (!realPath2.startsWith(realPath)) {
            throw DbException.getInternalError(realPath2 + " does not start with " + realPath);
        }
        zipOutputStream.putNextEntry(new ZipEntry(correctFileName(realPath2.substring(realPath.length()))));
        IOUtils.copyAndCloseInput(inputStream, zipOutputStream);
        zipOutputStream.closeEntry();
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    public static String correctFileName(String s) {
        s = s.replace('\\', '/');
        if (s.startsWith("/")) {
            s = s.substring(1);
        }
        return s;
    }
    
    @Override
    public boolean needRecompile() {
        return false;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return null;
    }
    
    @Override
    public int getType() {
        return 56;
    }
}
