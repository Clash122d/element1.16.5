// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.sql.PreparedStatement;
import java.io.BufferedReader;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.mvstore.DataUtils;
import java.io.BufferedInputStream;
import java.sql.ResultSet;
import java.sql.Connection;
import java.io.Reader;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.h2.engine.Right;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import java.util.TreeSet;
import java.util.TreeMap;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.engine.Comment;
import ru.elementcraft.commons.__libraries__.h2.schema.TriggerObject;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.table.TableType;
import ru.elementcraft.commons.__libraries__.h2.constraint.Constraint;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.schema.UserDefinedFunction;
import ru.elementcraft.commons.__libraries__.h2.schema.Constant;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.Role;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.engine.Setting;
import ru.elementcraft.commons.__libraries__.h2.engine.Constants;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import java.util.Collection;
import java.util.Set;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.Comparator;

public class ScriptCommand extends ScriptBase
{
    private static final Comparator<? super DbObject> BY_NAME_COMPARATOR;
    private Charset charset;
    private Set<String> schemaNames;
    private Collection<Table> tables;
    private boolean passwords;
    private boolean data;
    private boolean settings;
    private boolean drop;
    private boolean simple;
    private boolean withColumns;
    private boolean version;
    private LocalResult result;
    private String lineSeparatorString;
    private byte[] lineSeparator;
    private byte[] buffer;
    private boolean tempLobTableCreated;
    private int nextLobId;
    private int lobBlockSize;
    
    public ScriptCommand(final SessionLocal sessionLocal) {
        super(sessionLocal);
        this.charset = StandardCharsets.UTF_8;
        this.version = true;
        this.lobBlockSize = 4096;
    }
    
    @Override
    public boolean isQuery() {
        return true;
    }
    
    public void setSchemaNames(final Set<String> schemaNames) {
        this.schemaNames = schemaNames;
    }
    
    public void setTables(final Collection<Table> tables) {
        this.tables = tables;
    }
    
    public void setData(final boolean data) {
        this.data = data;
    }
    
    public void setPasswords(final boolean passwords) {
        this.passwords = passwords;
    }
    
    public void setSettings(final boolean settings) {
        this.settings = settings;
    }
    
    public void setLobBlockSize(final long n) {
        this.lobBlockSize = MathUtils.convertLongToInt(n);
    }
    
    public void setDrop(final boolean drop) {
        this.drop = drop;
    }
    
    @Override
    public ResultInterface queryMeta() {
        final LocalResult result = this.createResult();
        result.done();
        return result;
    }
    
    private LocalResult createResult() {
        return new LocalResult(this.session, new Expression[] { new ExpressionColumn(this.session.getDatabase(), new Column("SCRIPT", TypeInfo.TYPE_VARCHAR)) }, 1, 1);
    }
    
    @Override
    public ResultInterface query(final long n) {
        this.session.getUser().checkAdmin();
        this.reset();
        final Database database = this.session.getDatabase();
        if (this.schemaNames != null) {
            for (final String s : this.schemaNames) {
                if (database.findSchema(s) == null) {
                    throw DbException.get(90079, s);
                }
            }
        }
        try {
            this.result = this.createResult();
            this.deleteStore();
            this.openOutput();
            if (this.out != null) {
                this.buffer = new byte[4096];
            }
            if (this.version) {
                this.add("-- H2 " + Constants.VERSION, true);
            }
            if (this.settings) {
                for (final Setting setting : database.getAllSettings()) {
                    if (setting.getName().equals(SetTypes.getTypeName(28))) {
                        continue;
                    }
                    this.add(setting.getCreateSQL(), false);
                }
            }
            if (this.out != null) {
                this.add("", true);
            }
            final RightOwner[] a = database.getAllUsersAndRoles().toArray(new RightOwner[0]);
            Arrays.sort(a, (rightOwner2, rightOwner3) -> {
                final boolean b = rightOwner2 instanceof User;
                if (b != rightOwner3 instanceof User) {
                    return b ? -1 : 1;
                }
                else {
                    if (b) {
                        ((User)rightOwner2).isAdmin();
                        final boolean b2;
                        if (b2 != ((User)rightOwner3).isAdmin()) {
                            return b2 ? -1 : 1;
                        }
                    }
                    return rightOwner2.getName().compareTo(rightOwner3.getName());
                }
            });
            for (final RightOwner rightOwner : a) {
                if (rightOwner instanceof User) {
                    this.add(((User)rightOwner).getCreateSQL(this.passwords), false);
                }
                else {
                    this.add(((Role)rightOwner).getCreateSQL(true), false);
                }
            }
            final ArrayList<Schema> list = new ArrayList<Schema>();
            for (final Schema e : database.getAllSchemas()) {
                if (this.excludeSchema(e)) {
                    continue;
                }
                list.add(e);
                this.add(e.getCreateSQL(), false);
            }
            this.dumpDomains(list);
            final Iterator<Schema> iterator4 = list.iterator();
            while (iterator4.hasNext()) {
                final Constant[] array2 = sorted(iterator4.next().getAllConstants(), Constant.class);
                for (int length2 = array2.length, j = 0; j < length2; ++j) {
                    this.add(array2[j].getCreateSQL(), false);
                }
            }
            final ArrayList<Table> allTablesAndViews = database.getAllTablesAndViews();
            allTablesAndViews.sort(Comparator.comparingInt(DbObject::getId));
            for (final Table table : allTablesAndViews) {
                if (this.excludeSchema(table.getSchema())) {
                    continue;
                }
                if (this.excludeTable(table)) {
                    continue;
                }
                if (table.isHidden()) {
                    continue;
                }
                table.lock(this.session, 0);
                if (table.getCreateSQL() == null) {
                    continue;
                }
                if (!this.drop) {
                    continue;
                }
                this.add(table.getDropSQL(), false);
            }
            final Iterator<Schema> iterator6 = list.iterator();
            while (iterator6.hasNext()) {
                for (final UserDefinedFunction userDefinedFunction : sorted(iterator6.next().getAllFunctionsAndAggregates(), UserDefinedFunction.class)) {
                    if (this.drop) {
                        this.add(userDefinedFunction.getDropSQL(), false);
                    }
                    this.add(userDefinedFunction.getCreateSQL(), false);
                }
            }
            final Iterator<Schema> iterator7 = list.iterator();
            while (iterator7.hasNext()) {
                for (final Sequence sequence : sorted(iterator7.next().getAllSequences(), Sequence.class)) {
                    if (!sequence.getBelongsToTable()) {
                        if (this.drop) {
                            this.add(sequence.getDropSQL(), false);
                        }
                        this.add(sequence.getCreateSQL(), false);
                    }
                }
            }
            int generateInsertValues = 0;
            for (final Table table2 : allTablesAndViews) {
                if (this.excludeSchema(table2.getSchema())) {
                    continue;
                }
                if (this.excludeTable(table2)) {
                    continue;
                }
                if (table2.isHidden()) {
                    continue;
                }
                table2.lock(this.session, 0);
                final String createSQL = table2.getCreateSQL();
                if (createSQL == null) {
                    continue;
                }
                final TableType tableType = table2.getTableType();
                this.add(createSQL, false);
                final ArrayList<Constraint> constraints = table2.getConstraints();
                if (constraints != null) {
                    for (final Constraint constraint : constraints) {
                        if (Constraint.Type.PRIMARY_KEY == constraint.getConstraintType()) {
                            this.add(constraint.getCreateSQLWithoutIndexes(), false);
                        }
                    }
                }
                if (TableType.TABLE == tableType) {
                    if (table2.canGetRowCount(this.session)) {
                        final StringBuilder append = new StringBuilder("-- ").append(table2.getRowCountApproximation(this.session)).append(" +/- SELECT COUNT(*) FROM ");
                        table2.getSQL(append, 3);
                        this.add(append.toString(), false);
                    }
                    if (this.data) {
                        generateInsertValues = this.generateInsertValues(generateInsertValues, table2);
                    }
                }
                final ArrayList<Index> indexes = table2.getIndexes();
                for (int index = 0; indexes != null && index < indexes.size(); ++index) {
                    final Index index2 = indexes.get(index);
                    if (!index2.getIndexType().getBelongsToConstraint()) {
                        this.add(index2.getCreateSQL(), false);
                    }
                }
            }
            if (this.tempLobTableCreated) {
                this.add("DROP TABLE IF EXISTS SYSTEM_LOB_STREAM", true);
                this.add("DROP ALIAS IF EXISTS SYSTEM_COMBINE_CLOB", true);
                this.add("DROP ALIAS IF EXISTS SYSTEM_COMBINE_BLOB", true);
                this.tempLobTableCreated = false;
            }
            final ArrayList<Constraint> list2 = new ArrayList<Constraint>();
            final Iterator<Schema> iterator10 = list.iterator();
            while (iterator10.hasNext()) {
                for (final Constraint e2 : iterator10.next().getAllConstraints()) {
                    if (this.excludeTable(e2.getTable())) {
                        continue;
                    }
                    final Constraint.Type constraintType = e2.getConstraintType();
                    if (constraintType != Constraint.Type.DOMAIN && e2.getTable().isHidden()) {
                        continue;
                    }
                    if (constraintType == Constraint.Type.PRIMARY_KEY) {
                        continue;
                    }
                    list2.add(e2);
                }
            }
            list2.sort(null);
            final Iterator<Constraint> iterator12 = list2.iterator();
            while (iterator12.hasNext()) {
                this.add(iterator12.next().getCreateSQLWithoutIndexes(), false);
            }
            final Iterator<Schema> iterator13 = list.iterator();
            while (iterator13.hasNext()) {
                for (final TriggerObject triggerObject : iterator13.next().getAllTriggers()) {
                    if (this.excludeTable(triggerObject.getTable())) {
                        continue;
                    }
                    this.add(triggerObject.getCreateSQL(), false);
                }
            }
            this.dumpRights(database);
            final Iterator<Comment> iterator15 = database.getAllComments().iterator();
            while (iterator15.hasNext()) {
                this.add(iterator15.next().getCreateSQL(), false);
            }
            if (this.out != null) {
                this.out.close();
            }
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, this.getFileName());
        }
        finally {
            this.closeIO();
        }
        this.result.done();
        final LocalResult result = this.result;
        this.reset();
        return result;
    }
    
    private void dumpDomains(final ArrayList<Schema> list) throws IOException {
        final TreeMap treeMap = new TreeMap((Comparator<? super K>)ScriptCommand.BY_NAME_COMPARATOR);
        TreeSet<Domain> set = new TreeSet<Domain>(ScriptCommand.BY_NAME_COMPARATOR);
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            for (final Domain e : sorted(((Schema)iterator.next()).getAllDomains(), Domain.class)) {
                final Domain domain = e.getDomain();
                if (domain == null) {
                    this.addDomain(e);
                }
                else {
                    TreeSet value = treeMap.get(domain);
                    if (value == null) {
                        value = new TreeSet(ScriptCommand.BY_NAME_COMPARATOR);
                        treeMap.put(domain, value);
                    }
                    value.add(e);
                    if (domain.getDomain() == null || !list.contains(domain.getSchema())) {
                        set.add(domain);
                    }
                }
            }
        }
        while (!treeMap.isEmpty()) {
            final TreeSet<Domain> set2 = new TreeSet<Domain>(ScriptCommand.BY_NAME_COMPARATOR);
            final Iterator<Domain> iterator2 = set.iterator();
            while (iterator2.hasNext()) {
                final TreeSet set3 = treeMap.remove(iterator2.next());
                if (set3 != null) {
                    for (final Domain e2 : set3) {
                        this.addDomain(e2);
                        set2.add(e2);
                    }
                }
            }
            set = set2;
        }
    }
    
    private void dumpRights(final Database database) throws IOException {
        final Right[] a = database.getAllRights().toArray(new Right[0]);
        Arrays.sort(a, (right2, right3) -> {
            right2.getGrantedRole();
            right3.getGrantedRole();
            final Role role;
            final Role role2;
            if (role == null != (role2 == null)) {
                return (role == null) ? -1 : 1;
            }
            else {
                if (role == null) {
                    right2.getGrantedObject();
                    right3.getGrantedObject();
                    final DbObject dbObject;
                    final DbObject dbObject2;
                    if (dbObject == null != (dbObject2 == null)) {
                        return (dbObject == null) ? -1 : 1;
                    }
                    else if (dbObject != null) {
                        if (dbObject instanceof Schema != dbObject2 instanceof Schema) {
                            return (dbObject instanceof Schema) ? -1 : 1;
                        }
                        else {
                            dbObject.getName().compareTo(dbObject2.getName());
                            final int n;
                            if (n != 0) {
                                return n;
                            }
                        }
                    }
                }
                else {
                    role.getName().compareTo(role2.getName());
                    final int n2;
                    if (n2 != 0) {
                        return n2;
                    }
                }
                return right2.getGrantee().getName().compareTo(right3.getGrantee().getName());
            }
        });
        for (final Right right : a) {
            final DbObject grantedObject = right.getGrantedObject();
            Label_0133: {
                if (grantedObject != null) {
                    if (grantedObject instanceof Schema) {
                        if (this.excludeSchema((Schema)grantedObject)) {
                            break Label_0133;
                        }
                    }
                    else if (grantedObject instanceof Table) {
                        final Table table = (Table)grantedObject;
                        if (this.excludeSchema(table.getSchema())) {
                            break Label_0133;
                        }
                        if (this.excludeTable(table)) {
                            break Label_0133;
                        }
                    }
                }
                this.add(right.getCreateSQL(), false);
            }
        }
    }
    
    private void addDomain(final Domain domain) throws IOException {
        if (this.drop) {
            this.add(domain.getDropSQL(), false);
        }
        this.add(domain.getCreateSQL(), false);
    }
    
    private static <T extends DbObject> T[] sorted(final Collection<T> collection, final Class<T> componentType) {
        final T[] a = collection.toArray((T[])Array.newInstance(componentType, 0));
        Arrays.sort(a, ScriptCommand.BY_NAME_COMPARATOR);
        return a;
    }
    
    private int generateInsertValues(int n, final Table table) throws IOException {
        final Cursor find = table.getBestPlanItem(this.session, null, null, -1, null, null).getIndex().find(this.session, null, null);
        final Column[] columns = table.getColumns();
        boolean b = false;
        boolean b2 = false;
        for (final Column column : columns) {
            if (column.isGeneratedAlways()) {
                if (column.isIdentity()) {
                    b2 = true;
                }
                else {
                    b = true;
                }
            }
        }
        final StringBuilder sb = new StringBuilder("INSERT INTO ");
        table.getSQL(sb, 0);
        if (b || b2 || this.withColumns) {
            sb.append('(');
            int n2 = 0;
            for (final Column column2 : columns) {
                if (!column2.isGenerated()) {
                    if (n2 != 0) {
                        sb.append(", ");
                    }
                    n2 = 1;
                    column2.getSQL(sb, 0);
                }
            }
            sb.append(')');
            if (b2) {
                sb.append(" OVERRIDING SYSTEM VALUE");
            }
        }
        sb.append(" VALUES");
        if (!this.simple) {
            sb.append('\n');
        }
        sb.append('(');
        final String string = sb.toString();
        StringBuilder sb2 = null;
        final int length3 = columns.length;
        while (find.next()) {
            final Row value = find.get();
            if (sb2 == null) {
                sb2 = new StringBuilder(string);
            }
            else {
                sb2.append(",\n(");
            }
            int n3 = 0;
            for (int k = 0; k < length3; ++k) {
                if (!columns[k].isGenerated()) {
                    if (n3 != 0) {
                        sb2.append(", ");
                    }
                    n3 = 1;
                    final Value value2 = value.getValue(k);
                    if (value2.getType().getPrecision() > this.lobBlockSize) {
                        if (value2.getValueType() == 3) {
                            sb2.append("SYSTEM_COMBINE_CLOB(").append(this.writeLobStream(value2)).append(')');
                        }
                        else if (value2.getValueType() == 7) {
                            sb2.append("SYSTEM_COMBINE_BLOB(").append(this.writeLobStream(value2)).append(')');
                        }
                        else {
                            value2.getSQL(sb2, 4);
                        }
                    }
                    else {
                        value2.getSQL(sb2, 4);
                    }
                }
            }
            sb2.append(')');
            if ((++n & 0x7F) == 0x0) {
                this.checkCanceled();
            }
            if (this.simple || sb2.length() > 4096) {
                this.add(sb2.toString(), true);
                sb2 = null;
            }
        }
        if (sb2 != null) {
            this.add(sb2.toString(), true);
        }
        return n;
    }
    
    private int writeLobStream(final Value value) throws IOException {
        if (!this.tempLobTableCreated) {
            this.add("CREATE CACHED LOCAL TEMPORARY TABLE IF NOT EXISTS SYSTEM_LOB_STREAM(ID INT NOT NULL, PART INT NOT NULL, CDATA VARCHAR, BDATA VARBINARY)", true);
            this.add("ALTER TABLE SYSTEM_LOB_STREAM ADD CONSTRAINT SYSTEM_LOB_STREAM_PRIMARY_KEY PRIMARY KEY(ID, PART)", true);
            final String name = this.getClass().getName();
            this.add("CREATE ALIAS IF NOT EXISTS SYSTEM_COMBINE_CLOB FOR '" + name + ".combineClob'", true);
            this.add("CREATE ALIAS IF NOT EXISTS SYSTEM_COMBINE_BLOB FOR '" + name + ".combineBlob'", true);
            this.tempLobTableCreated = true;
        }
        final int n = this.nextLobId++;
        switch (value.getValueType()) {
            case 7: {
                final byte[] array = new byte[this.lobBlockSize];
                try (final InputStream inputStream = value.getInputStream()) {
                    int i = 0;
                    while (true) {
                        final StringBuilder sb = new StringBuilder(this.lobBlockSize * 2);
                        sb.append("INSERT INTO SYSTEM_LOB_STREAM VALUES(").append(n).append(", ").append(i).append(", NULL, X'");
                        final int fully = IOUtils.readFully(inputStream, array, this.lobBlockSize);
                        if (fully <= 0) {
                            break;
                        }
                        StringUtils.convertBytesToHex(sb, array, fully).append("')");
                        this.add(sb.toString(), true);
                        ++i;
                    }
                }
                break;
            }
            case 3: {
                final char[] value2 = new char[this.lobBlockSize];
                try (final Reader reader = value.getReader()) {
                    int j = 0;
                    while (true) {
                        final StringBuilder sb2 = new StringBuilder(this.lobBlockSize * 2);
                        sb2.append("INSERT INTO SYSTEM_LOB_STREAM VALUES(").append(n).append(", ").append(j).append(", ");
                        final int fully2 = IOUtils.readFully(reader, value2, this.lobBlockSize);
                        if (fully2 == 0) {
                            break;
                        }
                        StringUtils.quoteStringSQL(sb2, new String(value2, 0, fully2)).append(", NULL)");
                        this.add(sb2.toString(), true);
                        ++j;
                    }
                }
                break;
            }
            default: {
                throw DbException.getInternalError("type:" + value.getValueType());
            }
        }
        return n;
    }
    
    public static InputStream combineBlob(final Connection connection, final int n) throws SQLException {
        if (n < 0) {
            return null;
        }
        return new InputStream() {
            private InputStream current;
            private boolean closed;
            final /* synthetic */ ResultSet val$rs = getLobStream(connection, "BDATA", n);
            
            @Override
            public int read() throws IOException {
                try {
                    while (true) {
                        if (this.current == null) {
                            if (this.closed) {
                                return -1;
                            }
                            if (!this.val$rs.next()) {
                                this.close();
                                return -1;
                            }
                            this.current = this.val$rs.getBinaryStream(1);
                            this.current = new BufferedInputStream(this.current);
                        }
                        final int read = this.current.read();
                        if (read >= 0) {
                            return read;
                        }
                        this.current = null;
                    }
                }
                catch (final SQLException ex) {
                    throw DataUtils.convertToIOException(ex);
                }
            }
            
            @Override
            public void close() throws IOException {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                try {
                    this.val$rs.close();
                }
                catch (final SQLException ex) {
                    throw DataUtils.convertToIOException(ex);
                }
            }
        };
    }
    
    public static Reader combineClob(final Connection connection, final int n) throws SQLException {
        if (n < 0) {
            return null;
        }
        return new Reader() {
            private Reader current;
            private boolean closed;
            final /* synthetic */ ResultSet val$rs = getLobStream(connection, "CDATA", n);
            
            @Override
            public int read() throws IOException {
                try {
                    while (true) {
                        if (this.current == null) {
                            if (this.closed) {
                                return -1;
                            }
                            if (!this.val$rs.next()) {
                                this.close();
                                return -1;
                            }
                            this.current = this.val$rs.getCharacterStream(1);
                            this.current = new BufferedReader(this.current);
                        }
                        final int read = this.current.read();
                        if (read >= 0) {
                            return read;
                        }
                        this.current = null;
                    }
                }
                catch (final SQLException ex) {
                    throw DataUtils.convertToIOException(ex);
                }
            }
            
            @Override
            public void close() throws IOException {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                try {
                    this.val$rs.close();
                }
                catch (final SQLException ex) {
                    throw DataUtils.convertToIOException(ex);
                }
            }
            
            @Override
            public int read(final char[] array, final int n, final int n2) throws IOException {
                if (n2 == 0) {
                    return 0;
                }
                final int read = this.read();
                if (read == -1) {
                    return -1;
                }
                array[n] = (char)read;
                int i;
                for (i = 1; i < n2; ++i) {
                    final int read2 = this.read();
                    if (read2 == -1) {
                        break;
                    }
                    array[n + i] = (char)read2;
                }
                return i;
            }
        };
    }
    
    private static ResultSet getLobStream(final Connection connection, final String str, final int n) throws SQLException {
        final PreparedStatement prepareStatement = connection.prepareStatement("SELECT " + str + " FROM SYSTEM_LOB_STREAM WHERE ID=? ORDER BY PART");
        prepareStatement.setInt(1, n);
        return prepareStatement.executeQuery();
    }
    
    private void reset() {
        this.result = null;
        this.buffer = null;
        this.lineSeparatorString = System.lineSeparator();
        this.lineSeparator = this.lineSeparatorString.getBytes(this.charset);
    }
    
    private boolean excludeSchema(final Schema schema) {
        if (this.schemaNames != null && !this.schemaNames.contains(schema.getName())) {
            return true;
        }
        if (this.tables != null) {
            final Iterator<Table> iterator = schema.getAllTablesAndViews(this.session).iterator();
            while (iterator.hasNext()) {
                if (this.tables.contains(iterator.next())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    private boolean excludeTable(final Table table) {
        return this.tables != null && !this.tables.contains(table);
    }
    
    private void add(String str, final boolean b) throws IOException {
        if (str == null) {
            return;
        }
        if (this.lineSeparator.length > 1 || this.lineSeparator[0] != 10) {
            str = StringUtils.replaceAll(str, "\n", this.lineSeparatorString);
        }
        str += ";";
        if (this.out != null) {
            final byte[] bytes = str.getBytes(this.charset);
            final int roundUpInt = MathUtils.roundUpInt(bytes.length + this.lineSeparator.length, 16);
            this.buffer = Utils.copy(bytes, this.buffer);
            if (roundUpInt > this.buffer.length) {
                this.buffer = new byte[roundUpInt];
            }
            System.arraycopy(bytes, 0, this.buffer, 0, bytes.length);
            for (int i = bytes.length; i < roundUpInt - this.lineSeparator.length; ++i) {
                this.buffer[i] = 32;
            }
            for (int n = 0, j = roundUpInt - this.lineSeparator.length; j < roundUpInt; ++j, ++n) {
                this.buffer[j] = this.lineSeparator[n];
            }
            this.out.write(this.buffer, 0, roundUpInt);
            if (!b) {
                this.result.addRow(ValueVarchar.get(str));
            }
        }
        else {
            this.result.addRow(ValueVarchar.get(str));
        }
    }
    
    public void setSimple(final boolean simple) {
        this.simple = simple;
    }
    
    public void setWithColumns(final boolean withColumns) {
        this.withColumns = withColumns;
    }
    
    public void setVersion(final boolean version) {
        this.version = version;
    }
    
    public void setCharset(final Charset charset) {
        this.charset = charset;
    }
    
    @Override
    public int getType() {
        return 65;
    }
    
    static {
        BY_NAME_COMPARATOR = ((dbObject, dbObject2) -> {
            if (dbObject instanceof SchemaObject && dbObject2 instanceof SchemaObject) {
                ((SchemaObject)dbObject).getSchema().getName().compareTo(((SchemaObject)dbObject2).getSchema().getName());
                final int n;
                if (n != 0) {
                    return n;
                }
            }
            return dbObject.getName().compareTo(dbObject2.getName());
        });
    }
}
