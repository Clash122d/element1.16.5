// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.db;

import java.util.HashMap;
import java.util.Map;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileChannelInputStream;
import java.io.InputStream;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.store.InDoubtTransaction;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.Transaction;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.h2.mvstore.FileStore;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.CreateTableData;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.util.HasSQL;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.MetaType;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreTool;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionStore;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import java.util.concurrent.ConcurrentHashMap;

public final class Store
{
    private final ConcurrentHashMap<String, MVTable> tableMap;
    private final MVStore mvStore;
    private final TransactionStore transactionStore;
    private long statisticsStart;
    private int temporaryMapId;
    private final boolean encrypted;
    private final String fileName;
    
    static char[] decodePassword(final byte[] array) {
        final char[] array2 = new char[array.length / 2];
        for (int i = 0; i < array2.length; ++i) {
            array2[i] = (char)((array[i + i] & 0xFF) << 16 | (array[i + i + 1] & 0xFF));
        }
        return array2;
    }
    
    public Store(final Database database, final byte[] array) {
        this.tableMap = new ConcurrentHashMap<String, MVTable>();
        final String databasePath = database.getDatabasePath();
        final MVStore.Builder builder = new MVStore.Builder();
        boolean encrypted = false;
        if (databasePath != null) {
            final String string = databasePath + ".mv.db";
            MVStoreTool.compactCleanUp(this.fileName = string);
            builder.fileName(string);
            builder.pageSplitSize(database.getPageSize());
            if (database.isReadOnly()) {
                builder.readOnly();
            }
            else {
                if (!FileUtils.exists(string) || FileUtils.canWrite(string)) {
                    FileUtils.createDirectories(FileUtils.getParent(string));
                }
                final int autoCompactFillRate = database.getSettings().autoCompactFillRate;
                if (autoCompactFillRate <= 100) {
                    builder.autoCompactFillRate(autoCompactFillRate);
                }
            }
            if (array != null) {
                encrypted = true;
                builder.encryptionKey(decodePassword(array));
            }
            if (database.getSettings().compressData) {
                builder.compress();
                builder.pageSplitSize(65536);
            }
            builder.backgroundExceptionHandler((p1, t2) -> database2.setBackgroundException(DbException.convert(t2)));
            builder.autoCommitDisabled();
        }
        else {
            this.fileName = null;
        }
        this.encrypted = encrypted;
        try {
            this.mvStore = builder.open();
            if (!database.getSettings().reuseSpace) {
                this.mvStore.setReuseSpace(false);
            }
            this.mvStore.setVersionsToKeep(0);
            this.transactionStore = new TransactionStore(this.mvStore, new MetaType<Object>(database, this.mvStore.backgroundExceptionHandler), new ValueDataType(database, null), database.getLockTimeout());
        }
        catch (final MVStoreException ex) {
            throw this.convertMVStoreException(ex);
        }
    }
    
    DbException convertMVStoreException(final MVStoreException ex) {
        switch (ex.getErrorCode()) {
            case 4: {
                throw DbException.get(90098, ex, this.fileName);
            }
            case 5: {
                throw DbException.get(90048, ex, this.fileName);
            }
            case 6: {
                if (this.encrypted) {
                    throw DbException.get(90049, ex, this.fileName);
                }
                throw DbException.get(90030, ex, this.fileName);
            }
            case 7: {
                throw DbException.get(90020, ex, this.fileName);
            }
            case 1:
            case 2: {
                throw DbException.get(90028, ex, this.fileName);
            }
            default: {
                throw DbException.get(50000, ex, ex.getMessage());
            }
        }
    }
    
    public static DbException getInvalidExpressionTypeException(final String s, final Typed typed) {
        final TypeInfo type = typed.getType();
        if (type.getValueType() == -1) {
            return DbException.get(50004, ((typed instanceof HasSQL) ? typed : type).getTraceSQL());
        }
        return DbException.get(90008, type.getTraceSQL(), s);
    }
    
    public MVStore getMvStore() {
        return this.mvStore;
    }
    
    public TransactionStore getTransactionStore() {
        return this.transactionStore;
    }
    
    public MVTable getTable(final String key) {
        return this.tableMap.get(key);
    }
    
    public MVTable createTable(final CreateTableData createTableData) {
        try {
            final MVTable value = new MVTable(createTableData, this);
            this.tableMap.put(value.getMapName(), value);
            return value;
        }
        catch (final MVStoreException ex) {
            throw this.convertMVStoreException(ex);
        }
    }
    
    public void removeTable(final MVTable mvTable) {
        try {
            this.tableMap.remove(mvTable.getMapName());
        }
        catch (final MVStoreException ex) {
            throw this.convertMVStoreException(ex);
        }
    }
    
    public void flush() {
        final FileStore fileStore = this.mvStore.getFileStore();
        if (fileStore == null || fileStore.isReadOnly()) {
            return;
        }
        if (!this.mvStore.compact(50, 4194304)) {
            this.mvStore.commit();
        }
    }
    
    public void closeImmediately() {
        if (!this.mvStore.isClosed()) {
            this.mvStore.closeImmediately();
        }
    }
    
    public void removeTemporaryMaps(final BitSet set) {
        for (final String s : this.mvStore.getMapNames()) {
            if (s.startsWith("temp.")) {
                this.mvStore.removeMap(s);
            }
            else {
                if ((!s.startsWith("table.") && !s.startsWith("index.")) || set.get(StringUtils.parseUInt31(s, s.indexOf(46) + 1, s.length()))) {
                    continue;
                }
                this.mvStore.removeMap(s);
            }
        }
    }
    
    public synchronized String nextTemporaryMapName() {
        return "temp." + this.temporaryMapId++;
    }
    
    public void prepareCommit(final SessionLocal sessionLocal, final String name) {
        final Transaction transaction = sessionLocal.getTransaction();
        transaction.setName(name);
        transaction.prepare();
        this.mvStore.commit();
    }
    
    public ArrayList<InDoubtTransaction> getInDoubtTransactions() {
        final List<Transaction> openTransactions = this.transactionStore.getOpenTransactions();
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        for (final Transaction transaction : openTransactions) {
            if (transaction.getStatus() == 2) {
                smallArrayList.add(new MVInDoubtTransaction(this.mvStore, transaction));
            }
        }
        return (ArrayList<InDoubtTransaction>)smallArrayList;
    }
    
    public void setCacheSize(final int n) {
        this.mvStore.setCacheSize(Math.max(1, n / 1024));
    }
    
    public InputStream getInputStream() {
        FileChannel fileChannel = this.mvStore.getFileStore().getEncryptedFile();
        if (fileChannel == null) {
            fileChannel = this.mvStore.getFileStore().getFile();
        }
        return new FileChannelInputStream(fileChannel, false);
    }
    
    public void sync() {
        this.flush();
        this.mvStore.sync();
    }
    
    public void compactFile(final int n) {
        this.mvStore.compactFile(n);
    }
    
    public void close(int n) {
        try {
            final FileStore fileStore = this.mvStore.getFileStore();
            if (!this.mvStore.isClosed() && fileStore != null) {
                boolean b = n == -1;
                if (fileStore.isReadOnly()) {
                    b = false;
                }
                else {
                    this.transactionStore.close();
                }
                if (b) {
                    n = 0;
                }
                String fileName = null;
                FileStore open = null;
                if (b) {
                    fileName = fileStore.getFileName();
                    final String string = fileName + ".tempFile";
                    FileUtils.delete(string);
                    open = fileStore.open(string, false);
                }
                this.mvStore.close(n);
                if (b && FileUtils.exists(fileName)) {
                    compact(fileName, open);
                }
            }
        }
        catch (final MVStoreException ex) {
            final int errorCode = ex.getErrorCode();
            if (errorCode != 2) {
                if (errorCode == 6) {}
            }
            this.mvStore.closeImmediately();
            throw DbException.get(90028, ex, "Closing");
        }
    }
    
    private static void compact(final String s, final FileStore fileStore) {
        try (final MVStore open = new MVStore.Builder().compress().adoptFileStore(fileStore).open()) {
            final FileStore open2 = fileStore.open(s, true);
            final MVStore.Builder builder = new MVStore.Builder();
            builder.readOnly().adoptFileStore(open2);
            try (final MVStore open3 = builder.open()) {
                MVStoreTool.compact(open3, open);
            }
        }
        MVStoreTool.moveAtomicReplace(fileStore.getFileName(), s);
    }
    
    public void statisticsStart() {
        final FileStore fileStore = this.mvStore.getFileStore();
        this.statisticsStart = ((fileStore == null) ? 0L : fileStore.getReadCount());
    }
    
    public Map<String, Integer> statisticsEnd() {
        final HashMap hashMap = new HashMap();
        final FileStore fileStore = this.mvStore.getFileStore();
        hashMap.put("reads", (fileStore == null) ? 0 : ((int)(fileStore.getReadCount() - this.statisticsStart)));
        return hashMap;
    }
}
