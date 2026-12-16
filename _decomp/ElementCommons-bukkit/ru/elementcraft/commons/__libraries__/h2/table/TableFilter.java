// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueSmallint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTinyint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionAndOr;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCondition;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.index.IndexCursor;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.Comparator;

public class TableFilter implements ColumnResolver
{
    private static final int BEFORE_FIRST = 0;
    private static final int FOUND = 1;
    private static final int AFTER_LAST = 2;
    private static final int NULL_ROW = 3;
    public static final Comparator<TableFilter> ORDER_IN_FROM_COMPARATOR;
    private static final TableFilterVisitor JOI_VISITOR;
    protected boolean joinOuterIndirect;
    private SessionLocal session;
    private final Table table;
    private final Select select;
    private String alias;
    private Index index;
    private final IndexHints indexHints;
    private int[] masks;
    private int scanCount;
    private boolean evaluatable;
    private boolean used;
    private final IndexCursor cursor;
    private final ArrayList<IndexCondition> indexConditions;
    private Expression filterCondition;
    private Expression joinCondition;
    private SearchRow currentSearchRow;
    private Row current;
    private int state;
    private TableFilter join;
    private boolean joinOuter;
    private TableFilter nestedJoin;
    private LinkedHashMap<Column, Column> commonJoinColumns;
    private TableFilter commonJoinColumnsFilter;
    private ArrayList<Column> commonJoinColumnsToExclude;
    private boolean foundOne;
    private Expression fullCondition;
    private final int hashCode;
    private final int orderInFrom;
    private LinkedHashMap<Column, String> derivedColumnMap;
    
    public TableFilter(final SessionLocal session, final Table table, final String alias, final boolean b, final Select select, final int orderInFrom, final IndexHints indexHints) {
        this.indexConditions = Utils.newSmallArrayList();
        this.session = session;
        this.table = table;
        this.alias = alias;
        this.select = select;
        this.cursor = new IndexCursor();
        if (!b) {
            session.getUser().checkTableRight(table, 1);
        }
        this.hashCode = session.nextObjectId();
        this.orderInFrom = orderInFrom;
        this.indexHints = indexHints;
    }
    
    public int getOrderInFrom() {
        return this.orderInFrom;
    }
    
    public IndexCursor getIndexCursor() {
        return this.cursor;
    }
    
    @Override
    public Select getSelect() {
        return this.select;
    }
    
    public Table getTable() {
        return this.table;
    }
    
    public void lock(final SessionLocal sessionLocal) {
        this.table.lock(sessionLocal, 0);
        if (this.join != null) {
            this.join.lock(sessionLocal);
        }
    }
    
    public PlanItem getBestPlanItem(final SessionLocal sessionLocal, final TableFilter[] array, int n, final AllColumnsForPlan allColumnsForPlan) {
        PlanItem planItem = null;
        SortOrder sortOrder = null;
        if (this.select != null) {
            sortOrder = this.select.getSortOrder();
        }
        if (this.indexConditions.isEmpty()) {
            planItem = new PlanItem();
            planItem.setIndex(this.table.getScanIndex(sessionLocal, null, array, n, sortOrder, allColumnsForPlan));
            planItem.cost = planItem.getIndex().getCost(sessionLocal, null, array, n, sortOrder, allColumnsForPlan);
        }
        int[] masks = new int[this.table.getColumns().length];
        for (final IndexCondition indexCondition : this.indexConditions) {
            if (indexCondition.isEvaluatable()) {
                if (indexCondition.isAlwaysFalse()) {
                    masks = null;
                    break;
                }
                final int columnId = indexCondition.getColumn().getColumnId();
                if (columnId < 0) {
                    continue;
                }
                final int[] array2 = masks;
                final int n2 = columnId;
                array2[n2] |= indexCondition.getMask(this.indexConditions);
            }
        }
        PlanItem bestPlanItem = this.table.getBestPlanItem(sessionLocal, masks, array, n, sortOrder, allColumnsForPlan);
        bestPlanItem.setMasks(masks);
        final PlanItem planItem2 = bestPlanItem;
        planItem2.cost -= bestPlanItem.cost * this.indexConditions.size() / 100.0 / (n + 1);
        if (planItem != null && planItem.cost < bestPlanItem.cost) {
            bestPlanItem = planItem;
        }
        if (this.nestedJoin != null) {
            this.setEvaluatable(true);
            bestPlanItem.setNestedJoinPlan(this.nestedJoin.getBestPlanItem(sessionLocal, array, n, allColumnsForPlan));
            final PlanItem planItem3 = bestPlanItem;
            planItem3.cost += bestPlanItem.cost * bestPlanItem.getNestedJoinPlan().cost;
        }
        if (this.join != null) {
            this.setEvaluatable(true);
            do {
                ++n;
            } while (array[n] != this.join);
            bestPlanItem.setJoinPlan(this.join.getBestPlanItem(sessionLocal, array, n, allColumnsForPlan));
            final PlanItem planItem4 = bestPlanItem;
            planItem4.cost += bestPlanItem.cost * bestPlanItem.getJoinPlan().cost;
        }
        return bestPlanItem;
    }
    
    public void setPlanItem(final PlanItem planItem) {
        if (planItem == null) {
            return;
        }
        this.setIndex(planItem.getIndex());
        this.masks = planItem.getMasks();
        if (this.nestedJoin != null) {
            if (planItem.getNestedJoinPlan() != null) {
                this.nestedJoin.setPlanItem(planItem.getNestedJoinPlan());
            }
            else {
                this.nestedJoin.setScanIndexes();
            }
        }
        if (this.join != null) {
            if (planItem.getJoinPlan() != null) {
                this.join.setPlanItem(planItem.getJoinPlan());
            }
            else {
                this.join.setScanIndexes();
            }
        }
    }
    
    private void setScanIndexes() {
        if (this.index == null) {
            this.setIndex(this.table.getScanIndex(this.session));
        }
        if (this.join != null) {
            this.join.setScanIndexes();
        }
        if (this.nestedJoin != null) {
            this.nestedJoin.setScanIndexes();
        }
    }
    
    public void prepare() {
        for (int i = 0; i < this.indexConditions.size(); ++i) {
            final IndexCondition indexCondition = this.indexConditions.get(i);
            if (!indexCondition.isAlwaysFalse()) {
                final Column column = indexCondition.getColumn();
                if (column.getColumnId() >= 0 && this.index.getColumnIndex(column) < 0) {
                    this.indexConditions.remove(i);
                    --i;
                }
            }
        }
        if (this.nestedJoin != null) {
            if (this.nestedJoin == this) {
                throw DbException.getInternalError("self join");
            }
            this.nestedJoin.prepare();
        }
        if (this.join != null) {
            if (this.join == this) {
                throw DbException.getInternalError("self join");
            }
            this.join.prepare();
        }
        if (this.filterCondition != null) {
            this.filterCondition = this.filterCondition.optimizeCondition(this.session);
        }
        if (this.joinCondition != null) {
            this.joinCondition = this.joinCondition.optimizeCondition(this.session);
        }
    }
    
    public void startQuery(final SessionLocal session) {
        this.session = session;
        this.scanCount = 0;
        if (this.nestedJoin != null) {
            this.nestedJoin.startQuery(session);
        }
        if (this.join != null) {
            this.join.startQuery(session);
        }
    }
    
    public void reset() {
        if (this.nestedJoin != null) {
            this.nestedJoin.reset();
        }
        if (this.join != null) {
            this.join.reset();
        }
        this.state = 0;
        this.foundOne = false;
    }
    
    public boolean next() {
        if (this.state == 2) {
            return false;
        }
        if (this.state == 0) {
            this.cursor.find(this.session, this.indexConditions);
            if (!this.cursor.isAlwaysFalse()) {
                if (this.nestedJoin != null) {
                    this.nestedJoin.reset();
                }
                if (this.join != null) {
                    this.join.reset();
                }
            }
        }
        else if (this.join != null && this.join.next()) {
            return true;
        }
        while (true) {
            while (this.state != 3) {
                if (this.cursor.isAlwaysFalse()) {
                    this.state = 2;
                }
                else if (this.nestedJoin != null) {
                    if (this.state == 0) {
                        this.state = 1;
                    }
                }
                else {
                    if ((++this.scanCount & 0xFFF) == 0x0) {
                        this.checkTimeout();
                    }
                    if (this.cursor.next()) {
                        this.currentSearchRow = this.cursor.getSearchRow();
                        this.current = null;
                        this.state = 1;
                    }
                    else {
                        this.state = 2;
                    }
                }
                if (this.nestedJoin != null && this.state == 1 && !this.nestedJoin.next()) {
                    this.state = 2;
                    if (!this.joinOuter || this.foundOne) {
                        continue;
                    }
                }
                if (this.state == 2) {
                    if (!this.joinOuter || this.foundOne) {
                        this.state = 2;
                        return false;
                    }
                    this.setNullRow();
                }
                if (!this.isOk(this.filterCondition)) {
                    continue;
                }
                final boolean ok = this.isOk(this.joinCondition);
                if (this.state == 1) {
                    if (!ok) {
                        continue;
                    }
                    this.foundOne = true;
                }
                if (this.join != null) {
                    this.join.reset();
                    if (!this.join.next()) {
                        continue;
                    }
                }
                if (this.state == 3 || ok) {
                    return true;
                }
            }
            continue;
        }
    }
    
    public boolean isNullRow() {
        return this.state == 3;
    }
    
    protected void setNullRow() {
        this.state = 3;
        this.current = this.table.getNullRow();
        this.currentSearchRow = this.current;
        if (this.nestedJoin != null) {
            this.nestedJoin.visit(TableFilter::setNullRow);
        }
    }
    
    private void checkTimeout() {
        this.session.checkCanceled();
    }
    
    boolean isOk(final Expression expression) {
        return expression == null || expression.getBooleanValue(this.session);
    }
    
    public Row get() {
        if (this.current == null && this.currentSearchRow != null) {
            this.current = this.cursor.get();
        }
        return this.current;
    }
    
    public void set(final Row row) {
        this.current = row;
        this.currentSearchRow = row;
    }
    
    @Override
    public String getTableAlias() {
        if (this.alias != null) {
            return this.alias;
        }
        return this.table.getName();
    }
    
    public void addIndexCondition(final IndexCondition e) {
        this.indexConditions.add(e);
    }
    
    public void addFilterCondition(final Expression expression, final boolean b) {
        if (b) {
            if (this.joinCondition == null) {
                this.joinCondition = expression;
            }
            else {
                this.joinCondition = new ConditionAndOr(0, this.joinCondition, expression);
            }
        }
        else if (this.filterCondition == null) {
            this.filterCondition = expression;
        }
        else {
            this.filterCondition = new ConditionAndOr(0, this.filterCondition, expression);
        }
    }
    
    public void addJoin(final TableFilter join, final boolean joinOuter, final Expression expression) {
        if (expression != null) {
            expression.mapColumns(this, 0, 0);
            final MapColumnsVisitor mapColumnsVisitor = new MapColumnsVisitor(expression);
            this.visit(mapColumnsVisitor);
            join.visit(mapColumnsVisitor);
        }
        if (this.join == null) {
            this.join = join;
            join.joinOuter = joinOuter;
            if (joinOuter) {
                join.visit(TableFilter.JOI_VISITOR);
            }
            if (expression != null) {
                join.mapAndAddFilter(expression);
            }
        }
        else {
            this.join.addJoin(join, joinOuter, expression);
        }
    }
    
    public void setNestedJoin(final TableFilter nestedJoin) {
        this.nestedJoin = nestedJoin;
    }
    
    public void mapAndAddFilter(final Expression expression) {
        expression.mapColumns(this, 0, 0);
        this.addFilterCondition(expression, true);
        if (this.nestedJoin != null) {
            expression.mapColumns(this.nestedJoin, 0, 0);
        }
        if (this.join != null) {
            this.join.mapAndAddFilter(expression);
        }
    }
    
    public void createIndexConditions() {
        if (this.joinCondition != null) {
            this.joinCondition = this.joinCondition.optimizeCondition(this.session);
            if (this.joinCondition != null) {
                this.joinCondition.createIndexConditions(this.session, this);
                if (this.nestedJoin != null) {
                    this.joinCondition.createIndexConditions(this.session, this.nestedJoin);
                }
            }
        }
        if (this.join != null) {
            this.join.createIndexConditions();
        }
        if (this.nestedJoin != null) {
            this.nestedJoin.createIndexConditions();
        }
    }
    
    public TableFilter getJoin() {
        return this.join;
    }
    
    public boolean isJoinOuter() {
        return this.joinOuter;
    }
    
    public boolean isJoinOuterIndirect() {
        return this.joinOuterIndirect;
    }
    
    public StringBuilder getPlanSQL(final StringBuilder sb, final boolean b, final int n) {
        if (b) {
            if (this.joinOuter) {
                sb.append("LEFT OUTER JOIN ");
            }
            else {
                sb.append("INNER JOIN ");
            }
        }
        if (this.nestedJoin != null) {
            final StringBuilder sb2 = new StringBuilder();
            TableFilter tableFilter = this.nestedJoin;
            do {
                tableFilter.getPlanSQL(sb2, tableFilter != this.nestedJoin, n).append('\n');
                tableFilter = tableFilter.getJoin();
            } while (tableFilter != null);
            final String string = sb2.toString();
            final boolean b2 = !string.startsWith("(");
            if (b2) {
                sb.append("(\n");
            }
            StringUtils.indent(sb, string, 4, false);
            if (b2) {
                sb.append(')');
            }
            if (b) {
                sb.append(" ON ");
                if (this.joinCondition == null) {
                    sb.append("1=1");
                }
                else {
                    this.joinCondition.getUnenclosedSQL(sb, n);
                }
            }
            return sb;
        }
        if (this.table instanceof TableView && ((TableView)this.table).isRecursive()) {
            this.table.getSchema().getSQL(sb, n).append('.');
            ParserUtil.quoteIdentifier(sb, this.table.getName(), n);
        }
        else {
            this.table.getSQL(sb, n);
        }
        if (this.table instanceof TableView && ((TableView)this.table).isInvalid()) {
            throw DbException.get(90109, this.table.getName(), "not compiled");
        }
        if (this.alias != null) {
            sb.append(' ');
            ParserUtil.quoteIdentifier(sb, this.alias, n);
            if (this.derivedColumnMap != null) {
                sb.append('(');
                int n2 = 0;
                for (final String s : this.derivedColumnMap.values()) {
                    if (n2 != 0) {
                        sb.append(", ");
                    }
                    n2 = 1;
                    ParserUtil.quoteIdentifier(sb, s, n);
                }
                sb.append(')');
            }
        }
        if (this.indexHints != null) {
            sb.append(" USE INDEX (");
            int n3 = 1;
            for (final String s2 : this.indexHints.getAllowedIndexes()) {
                if (n3 == 0) {
                    sb.append(", ");
                }
                else {
                    n3 = 0;
                }
                ParserUtil.quoteIdentifier(sb, s2, n);
            }
            sb.append(")");
        }
        if (this.index != null && (n & 0x8) != 0x0) {
            sb.append('\n');
            final StringBuilder append = new StringBuilder().append("/* ").append(this.index.getPlanSQL());
            if (!this.indexConditions.isEmpty()) {
                append.append(": ");
                for (int i = 0; i < this.indexConditions.size(); ++i) {
                    if (i > 0) {
                        append.append("\n    AND ");
                    }
                    append.append(this.indexConditions.get(i).getSQL(11));
                }
            }
            if (append.indexOf("\n", 3) >= 0) {
                append.append('\n');
            }
            StringUtils.indent(sb, append.append(" */").toString(), 4, false);
        }
        if (b) {
            sb.append("\n    ON ");
            if (this.joinCondition == null) {
                sb.append("1=1");
            }
            else {
                this.joinCondition.getUnenclosedSQL(sb, n);
            }
        }
        if ((n & 0x8) != 0x0) {
            if (this.filterCondition != null) {
                sb.append('\n');
                StringUtils.indent(sb, "/* WHERE " + this.filterCondition.getSQL(11, 2) + "\n*/", 4, false);
            }
            if (this.scanCount > 0) {
                sb.append("\n    /* scanCount: ").append(this.scanCount).append(" */");
            }
        }
        return sb;
    }
    
    void removeUnusableIndexConditions() {
        for (int i = 0; i < this.indexConditions.size(); ++i) {
            final IndexCondition indexCondition = this.indexConditions.get(i);
            if (indexCondition.getMask(this.indexConditions) == 0 || !indexCondition.isEvaluatable()) {
                this.indexConditions.remove(i--);
            }
        }
    }
    
    public int[] getMasks() {
        return this.masks;
    }
    
    public ArrayList<IndexCondition> getIndexConditions() {
        return this.indexConditions;
    }
    
    public Index getIndex() {
        return this.index;
    }
    
    public void setIndex(final Index index) {
        this.index = index;
        this.cursor.setIndex(index);
    }
    
    public void setUsed(final boolean used) {
        this.used = used;
    }
    
    public boolean isUsed() {
        return this.used;
    }
    
    public void removeJoin() {
        this.join = null;
    }
    
    public Expression getJoinCondition() {
        return this.joinCondition;
    }
    
    public void removeJoinCondition() {
        this.joinCondition = null;
    }
    
    public Expression getFilterCondition() {
        return this.filterCondition;
    }
    
    public void removeFilterCondition() {
        this.filterCondition = null;
    }
    
    public void setFullCondition(final Expression expression) {
        this.fullCondition = expression;
        if (this.join != null) {
            this.join.setFullCondition(expression);
        }
    }
    
    void optimizeFullCondition() {
        if (!this.joinOuter && this.fullCondition != null) {
            this.fullCondition.addFilterConditions(this);
            if (this.nestedJoin != null) {
                this.nestedJoin.optimizeFullCondition();
            }
            if (this.join != null) {
                this.join.optimizeFullCondition();
            }
        }
    }
    
    public void setEvaluatable(final TableFilter tableFilter, final boolean evaluatable) {
        tableFilter.setEvaluatable(evaluatable);
        if (this.filterCondition != null) {
            this.filterCondition.setEvaluatable(tableFilter, evaluatable);
        }
        if (this.joinCondition != null) {
            this.joinCondition.setEvaluatable(tableFilter, evaluatable);
        }
        if (this.nestedJoin != null && this == tableFilter) {
            this.nestedJoin.setEvaluatable(this.nestedJoin, evaluatable);
        }
        if (this.join != null) {
            this.join.setEvaluatable(tableFilter, evaluatable);
        }
    }
    
    public void setEvaluatable(final boolean evaluatable) {
        this.evaluatable = evaluatable;
    }
    
    @Override
    public String getSchemaName() {
        if (this.alias == null && !(this.table instanceof VirtualTable)) {
            return this.table.getSchema().getName();
        }
        return null;
    }
    
    @Override
    public Column[] getColumns() {
        return this.table.getColumns();
    }
    
    @Override
    public Column findColumn(final String s) {
        if (this.derivedColumnMap != null) {
            final Database database = this.session.getDatabase();
            for (final Map.Entry entry : this.derivedColumnMap.entrySet()) {
                if (database.equalsIdentifiers((String)entry.getValue(), s)) {
                    return (Column)entry.getKey();
                }
            }
            return null;
        }
        return this.table.findColumn(s);
    }
    
    @Override
    public String getColumnName(final Column key) {
        final LinkedHashMap<Column, String> derivedColumnMap = this.derivedColumnMap;
        return (String)((derivedColumnMap != null) ? derivedColumnMap.get(key) : key.getName());
    }
    
    @Override
    public boolean hasDerivedColumnList() {
        return this.derivedColumnMap != null;
    }
    
    public Column getColumn(final String s, final boolean b) {
        final LinkedHashMap<Column, String> derivedColumnMap = this.derivedColumnMap;
        if (derivedColumnMap == null) {
            return this.table.getColumn(s, b);
        }
        final Database database = this.session.getDatabase();
        for (final Map.Entry entry : derivedColumnMap.entrySet()) {
            if (database.equalsIdentifiers(s, (String)entry.getValue())) {
                return (Column)entry.getKey();
            }
        }
        if (b) {
            return null;
        }
        throw DbException.get(42122, s);
    }
    
    @Override
    public Column[] getSystemColumns() {
        if (!this.session.getDatabase().getMode().systemColumns) {
            return null;
        }
        return new Column[] { new Column("oid", TypeInfo.TYPE_INTEGER, this.table, 0), new Column("ctid", TypeInfo.TYPE_VARCHAR, this.table, 0) };
    }
    
    @Override
    public Column getRowIdColumn() {
        return this.table.getRowIdColumn();
    }
    
    @Override
    public Value getValue(final Column column) {
        if (this.currentSearchRow == null) {
            return null;
        }
        final int columnId = column.getColumnId();
        if (columnId == -1) {
            return ValueBigint.get(this.currentSearchRow.getKey());
        }
        if (this.current == null) {
            final Value value = this.currentSearchRow.getValue(columnId);
            if (value != null) {
                return value;
            }
            if (columnId == column.getTable().getMainIndexColumn()) {
                return this.getDelegatedValue(column);
            }
            this.current = this.cursor.get();
            if (this.current == null) {
                return ValueNull.INSTANCE;
            }
        }
        return this.current.getValue(columnId);
    }
    
    private Value getDelegatedValue(final Column column) {
        final long key = this.currentSearchRow.getKey();
        switch (column.getType().getValueType()) {
            case 9: {
                return ValueTinyint.get((byte)key);
            }
            case 10: {
                return ValueSmallint.get((short)key);
            }
            case 11: {
                return ValueInteger.get((int)key);
            }
            case 12: {
                return ValueBigint.get(key);
            }
            default: {
                throw DbException.getInternalError();
            }
        }
    }
    
    @Override
    public TableFilter getTableFilter() {
        return this;
    }
    
    public void setAlias(final String alias) {
        this.alias = alias;
    }
    
    public void setDerivedColumns(final ArrayList<String> list) {
        final Column[] columns = this.getColumns();
        final int length = columns.length;
        if (length != list.size()) {
            throw DbException.get(21002);
        }
        final LinkedHashMap derivedColumnMap = new LinkedHashMap();
        for (int i = 0; i < length; ++i) {
            final String value = list.get(i);
            for (int j = 0; j < i; ++j) {
                if (value.equals(list.get(j))) {
                    throw DbException.get(42121, value);
                }
            }
            derivedColumnMap.put(columns[i], value);
        }
        this.derivedColumnMap = derivedColumnMap;
    }
    
    @Override
    public String toString() {
        return (this.alias != null) ? this.alias : this.table.toString();
    }
    
    public void addCommonJoinColumns(final Column key, final Column value, final TableFilter commonJoinColumnsFilter) {
        if (this.commonJoinColumns == null) {
            this.commonJoinColumns = new LinkedHashMap<Column, Column>();
            this.commonJoinColumnsFilter = commonJoinColumnsFilter;
        }
        else {
            assert this.commonJoinColumnsFilter == commonJoinColumnsFilter;
        }
        this.commonJoinColumns.put(key, value);
    }
    
    public void addCommonJoinColumnToExclude(final Column e) {
        if (this.commonJoinColumnsToExclude == null) {
            this.commonJoinColumnsToExclude = Utils.newSmallArrayList();
        }
        this.commonJoinColumnsToExclude.add(e);
    }
    
    public LinkedHashMap<Column, Column> getCommonJoinColumns() {
        return this.commonJoinColumns;
    }
    
    public TableFilter getCommonJoinColumnsFilter() {
        return this.commonJoinColumnsFilter;
    }
    
    public boolean isCommonJoinColumnToExclude(final Column o) {
        return this.commonJoinColumnsToExclude != null && this.commonJoinColumnsToExclude.contains(o);
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    public boolean hasInComparisons() {
        final Iterator<IndexCondition> iterator = this.indexConditions.iterator();
        while (iterator.hasNext()) {
            final int compareType = iterator.next().getCompareType();
            if (compareType == 11 || compareType == 10) {
                return true;
            }
        }
        return false;
    }
    
    public TableFilter getNestedJoin() {
        return this.nestedJoin;
    }
    
    public void visit(final TableFilterVisitor tableFilterVisitor) {
        TableFilter join = this;
        do {
            tableFilterVisitor.accept(join);
            final TableFilter nestedJoin = join.nestedJoin;
            if (nestedJoin != null) {
                nestedJoin.visit(tableFilterVisitor);
            }
            join = join.join;
        } while (join != null);
    }
    
    public boolean isEvaluatable() {
        return this.evaluatable;
    }
    
    public SessionLocal getSession() {
        return this.session;
    }
    
    public IndexHints getIndexHints() {
        return this.indexHints;
    }
    
    public boolean isNoFromClauseFilter() {
        return this.table instanceof DualTable && this.join == null && this.nestedJoin == null && this.joinCondition == null && this.filterCondition == null;
    }
    
    static {
        ORDER_IN_FROM_COMPARATOR = Comparator.comparing((Function<? super TableFilter, ? extends Comparable>)TableFilter::getOrderInFrom);
        JOI_VISITOR = (tableFilter -> tableFilter.joinOuterIndirect = true);
    }
    
    private static final class MapColumnsVisitor implements TableFilterVisitor
    {
        private final Expression on;
        
        MapColumnsVisitor(final Expression on) {
            this.on = on;
        }
        
        @Override
        public void accept(final TableFilter tableFilter) {
            this.on.mapColumns(tableFilter, 0, 0);
        }
    }
    
    public interface TableFilterVisitor
    {
        void accept(final TableFilter p0);
    }
}
