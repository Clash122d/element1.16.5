// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.Collection;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import java.lang.ref.Reference;
import ru.elementcraft.commons.__libraries__.h2.util.TempFileDeleter;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.result.ResultExternal;

public abstract class MVTempResult implements ResultExternal
{
    private final Database database;
    final MVStore store;
    final Expression[] expressions;
    final int visibleColumnCount;
    final int resultColumnCount;
    int rowCount;
    final MVTempResult parent;
    int childCount;
    boolean closed;
    private final TempFileDeleter tempFileDeleter;
    private final CloseImpl closeable;
    private final Reference<?> fileRef;
    
    public static ResultExternal of(final Database database, final Expression[] array, final boolean b, final int[] array2, final int n, final int n2, final SortOrder sortOrder) {
        return (b || array2 != null || sortOrder != null) ? new MVSortedTempResult(database, array, b, array2, n, n2, sortOrder) : new MVPlainTempResult(database, array, n, n2);
    }
    
    MVTempResult(final MVTempResult parent) {
        this.parent = parent;
        this.database = parent.database;
        this.store = parent.store;
        this.expressions = parent.expressions;
        this.visibleColumnCount = parent.visibleColumnCount;
        this.resultColumnCount = parent.resultColumnCount;
        this.tempFileDeleter = null;
        this.closeable = null;
        this.fileRef = null;
    }
    
    MVTempResult(final Database database, final Expression[] expressions, final int visibleColumnCount, final int resultColumnCount) {
        this.database = database;
        try {
            final String tempFile = FileUtils.createTempFile("h2tmp", ".temp.db", true);
            this.store = new MVStore.Builder().adoptFileStore(database.getStore().getMvStore().getFileStore().open(tempFile, false)).cacheSize(0).autoCommitDisabled().open();
            this.expressions = expressions;
            this.visibleColumnCount = visibleColumnCount;
            this.resultColumnCount = resultColumnCount;
            this.tempFileDeleter = database.getTempFileDeleter();
            this.closeable = new CloseImpl(this.store, tempFile);
            this.fileRef = this.tempFileDeleter.addFile(this.closeable, this);
        }
        catch (final IOException ex) {
            throw DbException.convert(ex);
        }
        this.parent = null;
    }
    
    @Override
    public int addRows(final Collection<Value[]> collection) {
        final Iterator<Value[]> iterator = collection.iterator();
        while (iterator.hasNext()) {
            this.addRow(iterator.next());
        }
        return this.rowCount;
    }
    
    @Override
    public synchronized void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        if (this.parent != null) {
            this.parent.closeChild();
        }
        else if (this.childCount == 0) {
            this.delete();
        }
    }
    
    private synchronized void closeChild() {
        final int childCount = this.childCount - 1;
        this.childCount = childCount;
        if (childCount == 0 && this.closed) {
            this.delete();
        }
    }
    
    private void delete() {
        this.tempFileDeleter.deleteFile(this.fileRef, this.closeable);
    }
    
    private static final class CloseImpl implements AutoCloseable
    {
        private final MVStore store;
        private final String fileName;
        
        CloseImpl(final MVStore store, final String fileName) {
            this.store = store;
            this.fileName = fileName;
        }
        
        @Override
        public void close() throws Exception {
            this.store.closeImmediately();
            FileUtils.tryDelete(this.fileName);
        }
    }
}
