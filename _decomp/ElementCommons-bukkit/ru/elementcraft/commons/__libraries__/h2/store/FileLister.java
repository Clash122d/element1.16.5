// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.sql.SQLException;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.message.TraceSystem;
import java.util.List;

public class FileLister
{
    private FileLister() {
    }
    
    public static void tryUnlockDatabase(final List<String> list, final String s) throws SQLException {
        for (final String s2 : list) {
            if (s2.endsWith(".lock.db")) {
                final FileLock fileLock = new FileLock(new TraceSystem(null), s2, 1000);
                try {
                    fileLock.lock(FileLockMethod.FILE);
                    fileLock.unlock();
                }
                catch (final DbException ex) {
                    throw DbException.getJdbcSQLException(90133, s);
                }
            }
            else {
                if (!s2.endsWith(".mv.db")) {
                    continue;
                }
                try (final FileChannel open = FilePath.get(s2).open("r")) {
                    open.tryLock(0L, Long.MAX_VALUE, true).release();
                }
                catch (final Exception ex2) {
                    throw DbException.getJdbcSQLException(90133, ex2, s);
                }
            }
        }
    }
    
    public static String getDir(final String s) {
        if (s == null || s.equals("")) {
            return ".";
        }
        return FileUtils.toRealPath(s);
    }
    
    public static ArrayList<String> getDatabaseFiles(final String s, final String str, final boolean b) {
        final ArrayList list = new ArrayList();
        final String prefix = (str == null) ? null : (str + '.');
        for (final FilePath filePath : FilePath.get(s).newDirectoryStream()) {
            boolean b2 = false;
            final String string = filePath.toString();
            if (string.endsWith(".mv.db")) {
                b2 = true;
            }
            else if (b) {
                if (string.endsWith(".lock.db")) {
                    b2 = true;
                }
                else if (string.endsWith(".temp.db")) {
                    b2 = true;
                }
                else if (string.endsWith(".trace.db")) {
                    b2 = true;
                }
            }
            if (b2 && (str == null || filePath.getName().startsWith(prefix))) {
                list.add(string);
            }
        }
        return list;
    }
}
