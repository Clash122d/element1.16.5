// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.store.LobStorageInterface;
import ru.elementcraft.commons.__libraries__.h2.util.TempFileDeleter;
import ru.elementcraft.commons.__libraries__.h2.util.SmallLRUCache;
import ru.elementcraft.commons.__libraries__.h2.store.FileStore;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.mvstore.StreamStore;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.LobStorageMap;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.MetaType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.StringDataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionMap;
import ru.elementcraft.commons.__libraries__.h2.value.ValueCollectionBase;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.tx.TransactionStore;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.ValueDataType;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStore;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobData;
import ru.elementcraft.commons.__libraries__.h2.value.lob.LobDataDatabase;
import ru.elementcraft.commons.__libraries__.h2.value.ValueLob;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.io.PrintWriter;
import java.util.Iterator;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.h2.mvstore.MVStoreTool;
import ru.elementcraft.commons.__libraries__.h2.store.FileLister;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.Reader;
import java.io.SequenceInputStream;
import java.io.ByteArrayInputStream;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.PreparedStatement;
import java.util.Enumeration;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.engine.MetaRecord;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.store.DataHandler;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class Recover extends Tool implements DataHandler
{
    private String databaseName;
    private int storageId;
    private String storageName;
    private int recordLength;
    private int valueId;
    private boolean trace;
    private ArrayList<MetaRecord> schema;
    private HashSet<Integer> objectIdSet;
    private HashMap<Integer, String> tableMap;
    private HashMap<String, String> columnTypeMap;
    private boolean lobMaps;
    
    public static void main(final String... array) throws SQLException {
        new Recover().runTool(array);
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        String s = ".";
        String s2 = null;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String anObject = array[n];
            if ("-dir".equals(anObject)) {
                s = array[++n];
            }
            else if ("-db".equals(anObject)) {
                s2 = array[++n];
            }
            else if ("-trace".equals(anObject)) {
                this.trace = true;
            }
            else {
                if (anObject.equals("-help") || anObject.equals("-?")) {
                    this.showUsage();
                    return;
                }
                this.showUsageAndThrowUnsupportedOption(anObject);
            }
        }
        this.process(s, s2);
    }
    
    public static InputStream readBlobMap(final Connection connection, final long n, final long n2) throws SQLException {
        final PreparedStatement prepareStatement = connection.prepareStatement("SELECT DATA FROM INFORMATION_SCHEMA.LOB_BLOCKS WHERE LOB_ID = ? AND SEQ = ? AND ? > 0");
        prepareStatement.setLong(1, n);
        prepareStatement.setLong(3, n2);
        return new SequenceInputStream(new Enumeration<InputStream>() {
            private int seq;
            private byte[] data = this.fetch();
            
            private byte[] fetch() {
                try {
                    prepareStatement.setInt(2, this.seq++);
                    final ResultSet executeQuery = prepareStatement.executeQuery();
                    if (executeQuery.next()) {
                        return executeQuery.getBytes(1);
                    }
                    return null;
                }
                catch (final SQLException ex) {
                    throw DbException.convert(ex);
                }
            }
            
            @Override
            public boolean hasMoreElements() {
                return this.data != null;
            }
            
            @Override
            public InputStream nextElement() {
                final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.data);
                this.data = this.fetch();
                return byteArrayInputStream;
            }
        });
    }
    
    public static Reader readClobMap(final Connection connection, final long n, final long n2) throws Exception {
        return new BufferedReader(new InputStreamReader(readBlobMap(connection, n, n2), StandardCharsets.UTF_8));
    }
    
    private void trace(final String x) {
        if (this.trace) {
            this.out.println(x);
        }
    }
    
    private void traceError(final String str, final Throwable t) {
        this.out.println(str + ": " + t.toString());
        if (this.trace) {
            t.printStackTrace(this.out);
        }
    }
    
    public static void execute(final String s, final String s2) throws SQLException {
        try {
            new Recover().process(s, s2);
        }
        catch (final DbException ex) {
            throw DbException.toSQLException(ex);
        }
    }
    
    private void process(final String s, final String s2) {
        final ArrayList<String> databaseFiles = FileLister.getDatabaseFiles(s, s2, true);
        if (databaseFiles.isEmpty()) {
            this.printNoDatabaseFilesFound(s, s2);
        }
        for (final String s3 : databaseFiles) {
            if (s3.endsWith(".mv.db")) {
                final String substring = s3.substring(0, s3.length() - ".mv.db".length());
                try (final PrintWriter writer = this.getWriter(s3, ".txt")) {
                    MVStoreTool.dump(s3, writer, true);
                    MVStoreTool.info(s3, writer);
                }
                try (final PrintWriter writer2 = this.getWriter(substring + ".h2.db", ".sql")) {
                    this.dumpMVStoreFile(writer2, s3);
                }
            }
        }
    }
    
    private PrintWriter getWriter(String substring, final String str) {
        substring = substring.substring(0, substring.length() - 3);
        final String string = substring + str;
        this.trace("Created file: " + string);
        try {
            return new PrintWriter(IOUtils.getBufferedWriter(FileUtils.newOutputStream(string, false)));
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
    }
    
    private void getSQL(final StringBuilder sb, final String key, final Value value) {
        if (value instanceof ValueLob) {
            final ValueLob valueLob = (ValueLob)value;
            final LobData lobData = valueLob.getLobData();
            if (lobData instanceof LobDataDatabase) {
                final LobDataDatabase lobDataDatabase = (LobDataDatabase)lobData;
                final int valueType = value.getValueType();
                final long lobId = lobDataDatabase.getLobId();
                long lng;
                String value2;
                if (valueType == 7) {
                    lng = valueLob.octetLength();
                    value2 = "BLOB";
                    sb.append("READ_BLOB");
                }
                else {
                    lng = valueLob.charLength();
                    value2 = "CLOB";
                    sb.append("READ_CLOB");
                }
                if (this.lobMaps) {
                    sb.append("_MAP");
                }
                else {
                    sb.append("_DB");
                }
                this.columnTypeMap.put(key, value2);
                sb.append('(').append(lobId).append(", ").append(lng).append(')');
                return;
            }
        }
        value.getSQL(sb, 4);
    }
    
    private void setDatabaseName(final String databaseName) {
        this.databaseName = databaseName;
    }
    
    private void dumpMVStoreFile(final PrintWriter printWriter, final String s) {
        printWriter.println("-- MVStore");
        final String name = this.getClass().getName();
        printWriter.println("CREATE ALIAS IF NOT EXISTS READ_BLOB_MAP FOR '" + name + ".readBlobMap';");
        printWriter.println("CREATE ALIAS IF NOT EXISTS READ_CLOB_MAP FOR '" + name + ".readClobMap';");
        this.resetSchema();
        this.setDatabaseName(s.substring(0, s.length() - ".mv.db".length()));
        try (final MVStore open = new MVStore.Builder().fileName(s).recoveryMode().readOnly().open()) {
            this.dumpLobMaps(printWriter, open);
            printWriter.println("-- Layout");
            dumpLayout(printWriter, open);
            printWriter.println("-- Meta");
            dumpMeta(printWriter, open);
            printWriter.println("-- Types");
            dumpTypes(printWriter, open);
            printWriter.println("-- Tables");
            final TransactionStore transactionStore = new TransactionStore(open, new ValueDataType());
            try {
                transactionStore.init();
            }
            catch (final Throwable t2) {
                this.writeError(printWriter, t2);
            }
            for (final String s2 : open.getMapNames()) {
                if (!s2.startsWith("table.")) {
                    continue;
                }
                if (Integer.parseInt(s2.substring("table.".length())) != 0) {
                    continue;
                }
                final TransactionMap<Object, Object> openMap = transactionStore.begin().openMap(s2);
                final Iterator<Object> keyIterator = openMap.keyIterator(null);
                while (keyIterator.hasNext()) {
                    final Row row = openMap.get(keyIterator.next());
                    try {
                        this.writeMetaRow(row);
                    }
                    catch (final Throwable t3) {
                        this.writeError(printWriter, t3);
                    }
                }
            }
            this.writeSchemaSET(printWriter);
            printWriter.println("---- Table Data ----");
            for (final String s3 : open.getMapNames()) {
                if (!s3.startsWith("table.")) {
                    continue;
                }
                final String substring = s3.substring("table.".length());
                if (Integer.parseInt(substring) == 0) {
                    continue;
                }
                final TransactionMap<Object, Object> openMap2 = transactionStore.begin().openMap(s3);
                final Iterator<Object> keyIterator2 = openMap2.keyIterator(null);
                int n = 0;
                while (keyIterator2.hasNext()) {
                    final ValueCollectionBase value = openMap2.get(keyIterator2.next());
                    Value[] array;
                    if (value instanceof Row) {
                        array = ((Row)value).getValueList();
                        this.recordLength = array.length;
                    }
                    else {
                        array = value.getList();
                        this.recordLength = array.length - 1;
                    }
                    if (n == 0) {
                        this.setStorage(Integer.parseInt(substring));
                        final StringBuilder sb = new StringBuilder();
                        this.valueId = 0;
                        while (this.valueId < this.recordLength) {
                            final String string = this.storageName + "." + this.valueId;
                            sb.setLength();
                            this.getSQL(sb, string, array[this.valueId]);
                            ++this.valueId;
                        }
                        this.createTemporaryTable(printWriter);
                        n = 1;
                    }
                    final StringBuilder sb2 = new StringBuilder();
                    sb2.append("INSERT INTO O_").append(substring).append(" VALUES(");
                    this.valueId = 0;
                    while (this.valueId < this.recordLength) {
                        if (this.valueId > 0) {
                            sb2.append(", ");
                        }
                        this.getSQL(sb2, this.storageName + "." + this.valueId, array[this.valueId]);
                        ++this.valueId;
                    }
                    sb2.append(");");
                    printWriter.println(sb2.toString());
                }
            }
            this.writeSchema(printWriter);
            printWriter.println("DROP ALIAS READ_BLOB_MAP;");
            printWriter.println("DROP ALIAS READ_CLOB_MAP;");
            printWriter.println("DROP TABLE IF EXISTS INFORMATION_SCHEMA.LOB_BLOCKS;");
        }
        catch (final Throwable t5) {
            this.writeError(printWriter, t5);
        }
    }
    
    private static void dumpLayout(final PrintWriter printWriter, final MVStore mvStore) {
        for (final Map.Entry entry : mvStore.getLayoutMap().entrySet()) {
            printWriter.println("-- " + (String)entry.getKey() + " = " + (String)entry.getValue());
        }
    }
    
    private static void dumpMeta(final PrintWriter printWriter, final MVStore mvStore) {
        for (final Map.Entry entry : mvStore.getMetaMap().entrySet()) {
            printWriter.println("-- " + (String)entry.getKey() + " = " + (String)entry.getValue());
        }
    }
    
    private static void dumpTypes(final PrintWriter printWriter, final MVStore mvStore) {
        for (final Map.Entry entry : mvStore.openMap("_", (MVMap.MapBuilder<MVMap, Object, Object>)new MVMap.Builder().keyType((DataType)StringDataType.INSTANCE).valueType(new MetaType(null, null))).entrySet()) {
            printWriter.println("-- " + (String)entry.getKey() + " = " + entry.getValue());
        }
    }
    
    private void dumpLobMaps(final PrintWriter printWriter, final MVStore mvStore) {
        if (!(this.lobMaps = mvStore.hasMap("lobData"))) {
            return;
        }
        final TransactionStore transactionStore = new TransactionStore(mvStore);
        final MVMap<Long, byte[]> openLobDataMap = LobStorageMap.openLobDataMap(transactionStore);
        final StreamStore streamStore = new StreamStore(openLobDataMap);
        final MVMap<Long, LobStorageMap.BlobMeta> openLobMap = LobStorageMap.openLobMap(transactionStore);
        printWriter.println("-- LOB");
        printWriter.println("CREATE TABLE IF NOT EXISTS INFORMATION_SCHEMA.LOB_BLOCKS(LOB_ID BIGINT, SEQ INT, DATA VARBINARY, PRIMARY KEY(LOB_ID, SEQ));");
        boolean b = false;
        for (final Map.Entry entry : openLobMap.entrySet()) {
            final long longValue = (long)entry.getKey();
            final InputStream value = streamStore.get(((LobStorageMap.BlobMeta)entry.getValue()).streamStoreId);
            final int n = 8192;
            final byte[] array = new byte[n];
            try {
                int i = 0;
                while (true) {
                    final int fully = IOUtils.readFully(value, array, array.length);
                    if (fully > 0) {
                        printWriter.print("INSERT INTO INFORMATION_SCHEMA.LOB_BLOCKS VALUES(" + longValue + ", " + i + ", X'");
                        printWriter.print(StringUtils.convertBytesToHex(array, fully));
                        printWriter.println("');");
                    }
                    if (fully != n) {
                        break;
                    }
                    ++i;
                }
            }
            catch (final IOException ex) {
                this.writeError(printWriter, ex);
                b = true;
            }
        }
        printWriter.println("-- lobMap.size: " + openLobMap.sizeAsLong());
        printWriter.println("-- lobData.size: " + openLobDataMap.sizeAsLong());
        if (b) {
            printWriter.println("-- lobMap");
            for (final Long obj : openLobMap.keyList()) {
                printWriter.println("--     " + obj + " " + StreamStore.toString(((LobStorageMap.BlobMeta)openLobMap.get(obj)).streamStoreId));
            }
            printWriter.println("-- lobData");
            for (final Long obj2 : openLobDataMap.keyList()) {
                printWriter.println("--     " + obj2 + " len " + ((byte[])openLobDataMap.get(obj2)).length);
            }
        }
    }
    
    private String setStorage(final int n) {
        this.storageId = n;
        return this.storageName = "O_" + Integer.toString(n).replace('-', 'M');
    }
    
    private void writeMetaRow(final Row row) {
        final MetaRecord e = new MetaRecord(row);
        final int objectType = e.getObjectType();
        if (objectType == 1 && e.getSQL().startsWith("CREATE PRIMARY KEY ")) {
            return;
        }
        this.schema.add(e);
        if (objectType == 0) {
            this.tableMap.put(e.getId(), extractTableOrViewName(e.getSQL()));
        }
    }
    
    private void resetSchema() {
        this.schema = new ArrayList<MetaRecord>();
        this.objectIdSet = new HashSet<Integer>();
        this.tableMap = new HashMap<Integer, String>();
        this.columnTypeMap = new HashMap<String, String>();
    }
    
    private void writeSchemaSET(final PrintWriter printWriter) {
        printWriter.println("---- Schema SET ----");
        for (final MetaRecord metaRecord : this.schema) {
            if (metaRecord.getObjectType() == 6) {
                printWriter.println(metaRecord.getSQL() + ";");
            }
        }
    }
    
    private void writeSchema(final PrintWriter printWriter) {
        printWriter.println("---- Schema ----");
        Collections.sort(this.schema);
        for (final MetaRecord metaRecord : this.schema) {
            if (metaRecord.getObjectType() != 6 && !isSchemaObjectTypeDelayed(metaRecord)) {
                printWriter.println(metaRecord.getSQL() + ";");
            }
        }
        boolean b = false;
        for (final Map.Entry entry : this.tableMap.entrySet()) {
            final Integer o = (Integer)entry.getKey();
            final String str = (String)entry.getValue();
            if (this.objectIdSet.contains(o) && isLobTable(str)) {
                this.setStorage(o);
                printWriter.println("DELETE FROM " + str + ";");
                printWriter.println("INSERT INTO " + str + " SELECT * FROM " + this.storageName + ";");
                if (!str.equals("INFORMATION_SCHEMA.LOBS") && !str.equalsIgnoreCase("\"INFORMATION_SCHEMA\".\"LOBS\"")) {
                    continue;
                }
                printWriter.println("UPDATE " + str + " SET `TABLE` = " + -2 + ";");
                b = true;
            }
        }
        for (final Map.Entry entry2 : this.tableMap.entrySet()) {
            final Integer o2 = (Integer)entry2.getKey();
            final String str2 = (String)entry2.getValue();
            if (this.objectIdSet.contains(o2)) {
                this.setStorage(o2);
                if (isLobTable(str2)) {
                    continue;
                }
                printWriter.println("INSERT INTO " + str2 + " SELECT * FROM " + this.storageName + ";");
            }
        }
        final Iterator<Integer> iterator4 = this.objectIdSet.iterator();
        while (iterator4.hasNext()) {
            this.setStorage(iterator4.next());
            printWriter.println("DROP TABLE " + this.storageName + ";");
        }
        if (b) {
            printWriter.println("DELETE FROM INFORMATION_SCHEMA.LOBS WHERE `TABLE` = -2;");
        }
        final ArrayList<String> list = new ArrayList<String>();
        for (final MetaRecord metaRecord2 : this.schema) {
            if (isSchemaObjectTypeDelayed(metaRecord2)) {
                final String sql = metaRecord2.getSQL();
                if (metaRecord2.getObjectType() == 5 && sql.endsWith("NOCHECK") && sql.contains(" FOREIGN KEY") && sql.contains("REFERENCES ")) {
                    list.add(sql);
                }
                else {
                    printWriter.println(sql + ';');
                }
            }
        }
        final Iterator<String> iterator6 = list.iterator();
        while (iterator6.hasNext()) {
            printWriter.println(iterator6.next() + ';');
        }
    }
    
    private static boolean isLobTable(final String s) {
        return s.startsWith("INFORMATION_SCHEMA.LOB") || s.startsWith("\"INFORMATION_SCHEMA\".\"LOB") || s.startsWith("\"information_schema\".\"lob");
    }
    
    private static boolean isSchemaObjectTypeDelayed(final MetaRecord metaRecord) {
        switch (metaRecord.getObjectType()) {
            case 1:
            case 4:
            case 5: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private void createTemporaryTable(final PrintWriter printWriter) {
        if (!this.objectIdSet.contains(this.storageId)) {
            this.objectIdSet.add(this.storageId);
            printWriter.write("CREATE TABLE ");
            printWriter.write(this.storageName);
            printWriter.write(40);
            for (int i = 0; i < this.recordLength; ++i) {
                if (i > 0) {
                    printWriter.print(", ");
                }
                printWriter.write(67);
                printWriter.print(i);
                printWriter.write(32);
                final String s = this.columnTypeMap.get(this.storageName + "." + i);
                printWriter.write((s == null) ? "VARCHAR" : s);
            }
            printWriter.println(");");
            printWriter.flush();
        }
    }
    
    private static String extractTableOrViewName(String s) {
        int index = s.indexOf(" TABLE ");
        int index2 = s.indexOf(" VIEW ");
        if (index > 0 && index2 > 0) {
            if (index < index2) {
                index2 = -1;
            }
            else {
                index = -1;
            }
        }
        if (index2 > 0) {
            s = s.substring(index2 + " VIEW ".length());
        }
        else {
            if (index <= 0) {
                return "UNKNOWN";
            }
            s = s.substring(index + " TABLE ".length());
        }
        if (s.startsWith("IF NOT EXISTS ")) {
            s = s.substring("IF NOT EXISTS ".length());
        }
        boolean b = false;
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (char1 == '\"') {
                b = !b;
            }
            else if (!b && (char1 <= ' ' || char1 == '(')) {
                s = s.substring(0, i);
                return s;
            }
        }
        return "UNKNOWN";
    }
    
    private void writeError(final PrintWriter printWriter, final Throwable obj) {
        if (printWriter != null) {
            printWriter.println("// error: " + obj);
        }
        this.traceError("Error", obj);
    }
    
    @Override
    public String getDatabasePath() {
        return this.databaseName;
    }
    
    @Override
    public FileStore openFile(final String s, final String s2, final boolean b) {
        return FileStore.open(this, s, "rw");
    }
    
    @Override
    public void checkPowerOff() {
    }
    
    @Override
    public void checkWritingAllowed() {
    }
    
    @Override
    public int getMaxLengthInplaceLob() {
        throw DbException.getInternalError();
    }
    
    @Override
    public Object getLobSyncObject() {
        return this;
    }
    
    @Override
    public SmallLRUCache<String, String[]> getLobFileListCache() {
        return null;
    }
    
    @Override
    public TempFileDeleter getTempFileDeleter() {
        return TempFileDeleter.getInstance();
    }
    
    @Override
    public LobStorageInterface getLobStorage() {
        return null;
    }
    
    @Override
    public int readLob(final long n, final byte[] array, final long n2, final byte[] array2, final int n3, final int n4) {
        throw DbException.getInternalError();
    }
    
    @Override
    public CompareMode getCompareMode() {
        return CompareMode.getInstance(null, 0);
    }
}
