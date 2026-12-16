// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.query;

import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionList;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionLocalAndGlobal;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.Comparison;
import ru.elementcraft.commons.__libraries__.h2.expression.Parameter;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.DataAnalysisOperation;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.table.TableView;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import java.util.BitSet;
import java.util.Comparator;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.h2.expression.Alias;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CoalesceFunction;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.index.QueryExpressionIndex;
import ru.elementcraft.commons.__libraries__.h2.table.TableType;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.table.IndexColumn;
import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.LazyResult;
import ru.elementcraft.commons.__libraries__.h2.result.ResultTarget;
import ru.elementcraft.commons.__libraries__.h2.expression.condition.ConditionAndOr;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.Wildcard;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.Window;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;

public class Select extends Query
{
    TableFilter topTableFilter;
    private final ArrayList<TableFilter> filters;
    private final ArrayList<TableFilter> topFilters;
    private Select parentSelect;
    private Expression condition;
    private Expression having;
    private Expression qualify;
    private Expression[] distinctExpressions;
    private int[] distinctIndexes;
    private ArrayList<Expression> group;
    int[] groupIndex;
    boolean[] groupByExpression;
    SelectGroups groupData;
    private int havingIndex;
    private int qualifyIndex;
    private int[] groupByCopies;
    private boolean isExplicitTable;
    boolean isGroupQuery;
    private boolean isGroupSortedQuery;
    private boolean isWindowQuery;
    private boolean isForUpdate;
    private double cost;
    private boolean isQuickAggregateQuery;
    private boolean isDistinctQuery;
    private boolean sortUsingIndex;
    private boolean isGroupWindowStage2;
    private HashMap<String, Window> windows;
    
    public Select(final SessionLocal sessionLocal, final Select parentSelect) {
        super(sessionLocal);
        this.filters = Utils.newSmallArrayList();
        this.topFilters = Utils.newSmallArrayList();
        this.parentSelect = parentSelect;
    }
    
    @Override
    public boolean isUnion() {
        return false;
    }
    
    public void addTableFilter(final TableFilter tableFilter, final boolean b) {
        this.filters.add(tableFilter);
        if (b) {
            this.topFilters.add(tableFilter);
        }
    }
    
    public ArrayList<TableFilter> getTopFilters() {
        return this.topFilters;
    }
    
    public void setExpressions(final ArrayList<Expression> expressions) {
        this.expressions = expressions;
    }
    
    public void setExplicitTable() {
        this.setWildcard();
        this.isExplicitTable = true;
    }
    
    public void setWildcard() {
        (this.expressions = new ArrayList<Expression>(1)).add(new Wildcard(null, null));
    }
    
    public void setGroupQuery() {
        this.isGroupQuery = true;
    }
    
    public void setWindowQuery() {
        this.isWindowQuery = true;
    }
    
    public void setGroupBy(final ArrayList<Expression> group) {
        this.group = group;
    }
    
    public ArrayList<Expression> getGroupBy() {
        return this.group;
    }
    
    public SelectGroups getGroupDataIfCurrent(final boolean b) {
        return (this.groupData != null && (b || this.groupData.isCurrentGroup())) ? this.groupData : null;
    }
    
    public void setDistinct() {
        if (this.distinctExpressions != null) {
            throw DbException.getUnsupportedException("DISTINCT ON together with DISTINCT");
        }
        this.distinct = true;
    }
    
    public void setDistinct(final Expression[] distinctExpressions) {
        if (this.distinct) {
            throw DbException.getUnsupportedException("DISTINCT ON together with DISTINCT");
        }
        this.distinctExpressions = distinctExpressions;
    }
    
    @Override
    public boolean isAnyDistinct() {
        return this.distinct || this.distinctExpressions != null;
    }
    
    public boolean addWindow(final String key, final Window value) {
        if (this.windows == null) {
            this.windows = new HashMap<String, Window>();
        }
        return this.windows.put(key, value) == null;
    }
    
    public Window getWindow(final String key) {
        return (this.windows != null) ? this.windows.get(key) : null;
    }
    
    public void addCondition(final Expression condition) {
        if (this.condition == null) {
            this.condition = condition;
        }
        else {
            this.condition = new ConditionAndOr(0, condition, this.condition);
        }
    }
    
    public Expression getCondition() {
        return this.condition;
    }
    
    private LazyResult queryGroupSorted(final int n, final ResultTarget resultTarget, final long n2, final boolean b) {
        final LazyResultGroupSorted lazyResultGroupSorted = new LazyResultGroupSorted(this.expressionArray, n);
        skipOffset(lazyResultGroupSorted, n2, b);
        if (resultTarget == null) {
            return lazyResultGroupSorted;
        }
        while (lazyResultGroupSorted.next()) {
            resultTarget.addRow(lazyResultGroupSorted.currentRow());
        }
        return null;
    }
    
    Value[] createGroupSortedRow(final Value[] array, final int n) {
        final Value[] constructGroupResultRow = this.constructGroupResultRow(array, n);
        if (this.isHavingNullOrFalse(constructGroupResultRow)) {
            return null;
        }
        return this.rowForResult(constructGroupResultRow, n);
    }
    
    private Value[] rowForResult(final Value[] original, final int n) {
        if (n == this.resultColumnCount) {
            return original;
        }
        return Arrays.copyOf(original, this.resultColumnCount);
    }
    
    private boolean isHavingNullOrFalse(final Value[] array) {
        return this.havingIndex >= 0 && !array[this.havingIndex].isTrue();
    }
    
    private Index getGroupSortedIndex() {
        if (this.groupIndex == null || this.groupByExpression == null) {
            return null;
        }
        final ArrayList<Index> indexes = this.topTableFilter.getTable().getIndexes();
        if (indexes != null) {
            for (final Index index : indexes) {
                if (index.getIndexType().isScan()) {
                    continue;
                }
                if (index.getIndexType().isHash()) {
                    continue;
                }
                if (this.isGroupSortedIndex(this.topTableFilter, index)) {
                    return index;
                }
            }
        }
        return null;
    }
    
    private boolean isGroupSortedIndex(final TableFilter tableFilter, final Index index) {
        final Column[] columns = index.getColumns();
        final boolean[] array = new boolean[columns.length];
    Label_0128:
        for (int i = 0; i < this.expressions.size(); ++i) {
            if (this.groupByExpression[i]) {
                final Expression nonAliasExpression = this.expressions.get(i).getNonAliasExpression();
                if (!(nonAliasExpression instanceof ExpressionColumn)) {
                    return false;
                }
                final ExpressionColumn expressionColumn = (ExpressionColumn)nonAliasExpression;
                for (int j = 0; j < columns.length; ++j) {
                    if (tableFilter == expressionColumn.getTableFilter() && columns[j].equals(expressionColumn.getColumn())) {
                        array[j] = true;
                        continue Label_0128;
                    }
                }
                return false;
            }
        }
        for (int k = 1; k < array.length; ++k) {
            if (!array[k - 1] && array[k]) {
                return false;
            }
        }
        return true;
    }
    
    boolean isConditionMetForUpdate() {
        if (this.isConditionMet()) {
            final int size = this.filters.size();
            boolean b = true;
            for (int i = 0; i < size; ++i) {
                final TableFilter tableFilter = this.filters.get(i);
                if (!tableFilter.isJoinOuter() && !tableFilter.isJoinOuterIndirect()) {
                    final Row value = tableFilter.get();
                    final Table table = tableFilter.getTable();
                    if (table.isRowLockable()) {
                        final Row lockRow = table.lockRow(this.session, value);
                        if (lockRow == null) {
                            return false;
                        }
                        if (!value.hasSharedData(lockRow)) {
                            tableFilter.set(lockRow);
                            b = false;
                        }
                    }
                }
            }
            return b || this.isConditionMet();
        }
        return false;
    }
    
    boolean isConditionMet() {
        return this.condition == null || this.condition.getBooleanValue(this.session);
    }
    
    private void queryWindow(final int n, final LocalResult localResult, final long n2, final boolean b) {
        this.initGroupData(n);
        try {
            this.gatherGroup(n, 2);
            this.processGroupResult(n, localResult, n2, b, false);
        }
        finally {
            this.groupData.reset();
        }
    }
    
    private void queryGroupWindow(final int n, final LocalResult localResult, final long n2, final boolean b) {
        this.initGroupData(n);
        try {
            this.gatherGroup(n, 1);
            try {
                this.isGroupWindowStage2 = true;
                while (this.groupData.next() != null) {
                    if (this.havingIndex < 0 || this.expressions.get(this.havingIndex).getBooleanValue(this.session)) {
                        this.updateAgg(n, 2);
                    }
                    else {
                        this.groupData.remove();
                    }
                }
                this.groupData.done();
                this.processGroupResult(n, localResult, n2, b, false);
            }
            finally {
                this.isGroupWindowStage2 = false;
            }
        }
        finally {
            this.groupData.reset();
        }
    }
    
    private void queryGroup(final int n, final LocalResult localResult, final long n2, final boolean b) {
        this.initGroupData(n);
        try {
            this.gatherGroup(n, 1);
            this.processGroupResult(n, localResult, n2, b, true);
        }
        finally {
            this.groupData.reset();
        }
    }
    
    private void initGroupData(final int n) {
        if (this.groupData == null) {
            this.setGroupData(SelectGroups.getInstance(this.session, this.expressions, this.isGroupQuery, this.groupIndex));
        }
        else {
            this.updateAgg(n, 0);
        }
        this.groupData.reset();
    }
    
    void setGroupData(final SelectGroups groupData) {
        this.groupData = groupData;
        this.topTableFilter.visit(tableFilter2 -> {
            tableFilter2.getSelect();
            final Select select;
            if (select != null) {
                select.groupData = groupData2;
            }
        });
    }
    
    private void gatherGroup(final int n, final int n2) {
        long n3 = 0L;
        this.setCurrentRowNumber(0L);
        while (this.topTableFilter.next()) {
            this.setCurrentRowNumber(n3 + 1L);
            if (this.isForUpdate) {
                if (!this.isConditionMetForUpdate()) {
                    continue;
                }
            }
            else if (!this.isConditionMet()) {
                continue;
            }
            ++n3;
            this.groupData.nextSource();
            this.updateAgg(n, n2);
        }
        this.groupData.done();
    }
    
    void updateAgg(final int n, final int n2) {
        for (int i = 0; i < n; ++i) {
            if ((this.groupByExpression == null || !this.groupByExpression[i]) && (this.groupByCopies == null || this.groupByCopies[i] < 0)) {
                this.expressions.get(i).updateAggregate(this.session, n2);
            }
        }
    }
    
    private void processGroupResult(final int n, final LocalResult localResult, long n2, final boolean b, final boolean b2) {
        ValueRow next;
        while ((next = this.groupData.next()) != null) {
            final Value[] constructGroupResultRow = this.constructGroupResultRow(next.getList(), n);
            if (b2 && this.isHavingNullOrFalse(constructGroupResultRow)) {
                continue;
            }
            if (this.qualifyIndex >= 0 && !constructGroupResultRow[this.qualifyIndex].isTrue()) {
                continue;
            }
            if (b && n2 > 0L) {
                --n2;
            }
            else {
                localResult.addRow(this.rowForResult(constructGroupResultRow, n));
            }
        }
    }
    
    private Value[] constructGroupResultRow(final Value[] array, final int n) {
        final Value[] array2 = new Value[n];
        if (this.groupIndex != null) {
            for (int i = 0; i < this.groupIndex.length; ++i) {
                array2[this.groupIndex[i]] = array[i];
            }
        }
        for (int j = 0; j < n; ++j) {
            if (this.groupByExpression == null || !this.groupByExpression[j]) {
                if (this.groupByCopies != null) {
                    final int n2 = this.groupByCopies[j];
                    if (n2 >= 0) {
                        array2[j] = array2[n2];
                        continue;
                    }
                }
                array2[j] = this.expressions.get(j).getValue(this.session);
            }
        }
        return array2;
    }
    
    private Index getSortIndex() {
        if (this.sort == null) {
            return null;
        }
        final ArrayList<Object> smallArrayList = Utils.newSmallArrayList();
        final int[] queryColumnIndexes = this.sort.getQueryColumnIndexes();
        final int length = queryColumnIndexes.length;
        final int[] array = new int[length];
        int i = 0;
        int n = 0;
        while (i < length) {
            final int index = queryColumnIndexes[i];
            if (index < 0 || index >= this.expressions.size()) {
                throw DbException.getInvalidValueException("ORDER BY", index + 1);
            }
            final Expression nonAliasExpression = this.expressions.get(index).getNonAliasExpression();
            if (!nonAliasExpression.isConstant()) {
                if (!(nonAliasExpression instanceof ExpressionColumn)) {
                    return null;
                }
                final ExpressionColumn expressionColumn = (ExpressionColumn)nonAliasExpression;
                if (expressionColumn.getTableFilter() != this.topTableFilter) {
                    return null;
                }
                smallArrayList.add(expressionColumn.getColumn());
                array[n++] = i;
            }
            ++i;
        }
        final Column[] array2 = smallArrayList.toArray(new Column[0]);
        if (array2.length == 0) {
            return this.topTableFilter.getTable().getScanIndex(this.session);
        }
        final ArrayList<Index> indexes = this.topTableFilter.getTable().getIndexes();
        if (indexes != null) {
            final int[] sortTypesWithNullOrdering = this.sort.getSortTypesWithNullOrdering();
            final DefaultNullOrdering defaultNullOrdering = this.session.getDatabase().getDefaultNullOrdering();
        Label_0246:
            for (final Index index2 : indexes) {
                if (index2.getCreateSQL() == null) {
                    continue;
                }
                if (index2.getIndexType().isHash()) {
                    continue;
                }
                final IndexColumn[] indexColumns = index2.getIndexColumns();
                if (indexColumns.length < array2.length) {
                    continue;
                }
                for (int j = 0; j < array2.length; ++j) {
                    final IndexColumn indexColumn = indexColumns[j];
                    final Column column = array2[j];
                    if (indexColumn.column != column) {
                        continue Label_0246;
                    }
                    final int n2 = sortTypesWithNullOrdering[array[j]];
                    if (column.isNullable()) {
                        if (defaultNullOrdering.addExplicitNullOrdering(indexColumn.sortType) != n2) {
                            continue Label_0246;
                        }
                    }
                    else if ((indexColumn.sortType & 0x1) != (n2 & 0x1)) {
                        continue Label_0246;
                    }
                }
                return index2;
            }
        }
        if (array2.length == 1 && array2[0].getColumnId() == -1) {
            final Index scanIndex = this.topTableFilter.getTable().getScanIndex(this.session);
            if (scanIndex.isRowIdIndex()) {
                return scanIndex;
            }
        }
        return null;
    }
    
    private void queryDistinct(final ResultTarget resultTarget, long n, long n2, final boolean b, final boolean b2) {
        if (n2 > 0L && n > 0L) {
            n2 += n;
            if (n2 < 0L) {
                n2 = Long.MAX_VALUE;
            }
        }
        long n3 = 0L;
        this.setCurrentRowNumber(0L);
        final Index index = this.topTableFilter.getIndex();
        SearchRow row = null;
        final int columnId = index.getColumns()[0].getColumnId();
        if (!b2) {
            n = 0L;
        }
        while (true) {
            this.setCurrentRowNumber(++n3);
            final Cursor next = index.findNext(this.session, row, null);
            if (!next.next()) {
                break;
            }
            final Value value = next.getSearchRow().getValue(columnId);
            if (row == null) {
                row = index.getRowFactory().createRow();
            }
            row.setValue(columnId, value);
            if (n > 0L) {
                --n;
            }
            else {
                resultTarget.addRow(value);
                if ((this.sort == null || this.sortUsingIndex) && n2 > 0L && n3 >= n2 && !b) {
                    break;
                }
                continue;
            }
        }
    }
    
    private LazyResult queryFlat(final int n, final ResultTarget resultTarget, final long n2, long n3, final boolean b, final boolean b2) {
        if (n3 > 0L && n2 > 0L && !b2) {
            n3 += n2;
            if (n3 < 0L) {
                n3 = Long.MAX_VALUE;
            }
        }
        final LazyResultQueryFlat lazyResultQueryFlat = new LazyResultQueryFlat(this.expressionArray, n, this.isForUpdate);
        skipOffset(lazyResultQueryFlat, n2, b2);
        if (resultTarget == null) {
            return lazyResultQueryFlat;
        }
        if (n3 < 0L || (this.sort != null && !this.sortUsingIndex) || (b && !b2)) {
            n3 = Long.MAX_VALUE;
        }
        Value[] currentRow = null;
        while (resultTarget.getRowCount() < n3 && lazyResultQueryFlat.next()) {
            currentRow = lazyResultQueryFlat.currentRow();
            resultTarget.addRow(currentRow);
        }
        if (n3 != Long.MAX_VALUE && b && this.sort != null && currentRow != null) {
            final Value[] array = currentRow;
            while (lazyResultQueryFlat.next()) {
                final Value[] currentRow2 = lazyResultQueryFlat.currentRow();
                if (this.sort.compare(array, currentRow2) != 0) {
                    break;
                }
                resultTarget.addRow(currentRow2);
            }
            resultTarget.limitsWereApplied();
        }
        return null;
    }
    
    private static void skipOffset(final LazyResultSelect lazyResultSelect, long n, final boolean b) {
        if (b) {
            while (n > 0L && lazyResultSelect.skip()) {
                --n;
            }
        }
    }
    
    private void queryQuick(final int n, final ResultTarget resultTarget, final boolean b) {
        final Value[] array = new Value[n];
        for (int i = 0; i < n; ++i) {
            array[i] = this.expressions.get(i).getValue(this.session);
        }
        if (!b) {
            resultTarget.addRow(array);
        }
    }
    
    @Override
    protected ResultInterface queryWithoutCache(final long n, final ResultTarget resultTarget) {
        this.disableLazyForJoinSubqueries(this.topTableFilter);
        final OffsetFetch offsetFetch = this.getOffsetFetch(n);
        long offset = offsetFetch.offset;
        final long fetch = offsetFetch.fetch;
        final boolean fetchPercent = offsetFetch.fetchPercent;
        final boolean b = this.session.isLazyQueryExecution() && resultTarget == null && !this.isForUpdate && !this.isQuickAggregateQuery && fetch != 0L && !fetchPercent && !this.withTies && offset == 0L && this.isReadOnly();
        final int size = this.expressions.size();
        LocalResult localResult = null;
        if (!b && (resultTarget == null || !this.session.getDatabase().getSettings().optimizeInsertFromSelect)) {
            localResult = this.createLocalResult(localResult);
        }
        boolean b2 = !fetchPercent;
        if (this.sort != null && (!this.sortUsingIndex || this.isAnyDistinct())) {
            localResult = this.createLocalResult(localResult);
            localResult.setSortOrder(this.sort);
            if (!this.sortUsingIndex) {
                b2 = false;
            }
        }
        if (this.distinct) {
            if (!this.isDistinctQuery) {
                b2 = false;
                localResult = this.createLocalResult(localResult);
                localResult.setDistinct();
            }
        }
        else if (this.distinctExpressions != null) {
            b2 = false;
            localResult = this.createLocalResult(localResult);
            localResult.setDistinct(this.distinctIndexes);
        }
        if (this.isWindowQuery || (this.isGroupQuery && !this.isGroupSortedQuery)) {
            localResult = this.createLocalResult(localResult);
        }
        if (!b && (fetch >= 0L || offset > 0L)) {
            localResult = this.createLocalResult(localResult);
        }
        this.topTableFilter.startQuery(this.session);
        this.topTableFilter.reset();
        this.topTableFilter.lock(this.session);
        final ResultTarget resultTarget2 = (localResult != null) ? localResult : resultTarget;
        final boolean detailMessage = b & resultTarget2 == null;
        LazyResult lazyResult = null;
        if (fetch != 0L) {
            final long n2 = fetchPercent ? -1L : fetch;
            if (this.isQuickAggregateQuery) {
                this.queryQuick(size, resultTarget2, b2 && offset > 0L);
            }
            else if (this.isWindowQuery) {
                if (this.isGroupQuery) {
                    this.queryGroupWindow(size, localResult, offset, b2);
                }
                else {
                    this.queryWindow(size, localResult, offset, b2);
                }
            }
            else if (this.isGroupQuery) {
                if (this.isGroupSortedQuery) {
                    lazyResult = this.queryGroupSorted(size, resultTarget2, offset, b2);
                }
                else {
                    this.queryGroup(size, localResult, offset, b2);
                }
            }
            else if (this.isDistinctQuery) {
                this.queryDistinct(resultTarget2, offset, n2, this.withTies, b2);
            }
            else {
                lazyResult = this.queryFlat(size, resultTarget2, offset, n2, this.withTies, b2);
            }
            if (b2) {
                offset = 0L;
            }
        }
        assert detailMessage == (lazyResult != null) : detailMessage;
        if (lazyResult != null) {
            if (fetch > 0L) {
                lazyResult.setLimit(fetch);
            }
            if (this.randomAccessResult) {
                return this.convertToDistinct(lazyResult);
            }
            return lazyResult;
        }
        else {
            if (localResult != null) {
                return this.finishResult(localResult, offset, fetch, fetchPercent, resultTarget);
            }
            return null;
        }
    }
    
    private void disableLazyForJoinSubqueries(final TableFilter tableFilter) {
        if (this.session.isLazyQueryExecution()) {
            tableFilter.visit(tableFilter4 -> {
                if (tableFilter4 != tableFilter2 && tableFilter4.getTable().getTableType() == TableType.VIEW) {
                    final QueryExpressionIndex queryExpressionIndex = (QueryExpressionIndex)tableFilter4.getIndex();
                    if (queryExpressionIndex != null && queryExpressionIndex.getQuery() != null) {
                        queryExpressionIndex.getQuery().setNeverLazy(true);
                    }
                }
            });
        }
    }
    
    private LocalResult createLocalResult(final LocalResult localResult) {
        return (localResult != null) ? localResult : new LocalResult(this.session, this.expressionArray, this.visibleColumnCount, this.resultColumnCount);
    }
    
    private void expandColumnList() {
        int i = 0;
        while (i < this.expressions.size()) {
            final Expression expression = this.expressions.get(i);
            if (!(expression instanceof Wildcard)) {
                ++i;
            }
            else {
                this.expressions.remove(i);
                final Wildcard wildcard = (Wildcard)expression;
                final String tableAlias = wildcard.getTableAlias();
                final boolean b = wildcard.getExceptColumns() != null;
                HashMap<Column, ExpressionColumn> hashMap = null;
                if (tableAlias == null) {
                    if (b) {
                        final Iterator<TableFilter> iterator = this.filters.iterator();
                        while (iterator.hasNext()) {
                            wildcard.mapColumns(iterator.next(), 1, 0);
                        }
                        hashMap = wildcard.mapExceptColumns();
                    }
                    final Iterator<TableFilter> iterator2 = this.filters.iterator();
                    while (iterator2.hasNext()) {
                        i = this.expandColumnList(iterator2.next(), i, false, hashMap);
                    }
                }
                else {
                    final Database database = this.session.getDatabase();
                    final String schemaName = wildcard.getSchemaName();
                    TableFilter tableFilter = null;
                    for (final TableFilter tableFilter2 : this.filters) {
                        if (database.equalsIdentifiers(tableAlias, tableFilter2.getTableAlias()) && (schemaName == null || database.equalsIdentifiers(schemaName, tableFilter2.getSchemaName()))) {
                            if (b) {
                                wildcard.mapColumns(tableFilter2, 1, 0);
                                hashMap = wildcard.mapExceptColumns();
                            }
                            tableFilter = tableFilter2;
                            break;
                        }
                    }
                    if (tableFilter == null) {
                        throw DbException.get(42102, tableAlias);
                    }
                    i = this.expandColumnList(tableFilter, i, true, hashMap);
                }
            }
        }
    }
    
    private int expandColumnList(final TableFilter tableFilter, int n, final boolean b, final HashMap<Column, ExpressionColumn> hashMap) {
        final String schemaName = tableFilter.getSchemaName();
        final String tableAlias = tableFilter.getTableAlias();
        if (b) {
            final Column[] columns = tableFilter.getTable().getColumns();
            for (int length = columns.length, i = 0; i < length; ++i) {
                n = this.addExpandedColumn(tableFilter, n, hashMap, schemaName, tableAlias, columns[i]);
            }
        }
        else {
            final LinkedHashMap<Column, Column> commonJoinColumns = tableFilter.getCommonJoinColumns();
            if (commonJoinColumns != null) {
                final TableFilter commonJoinColumnsFilter = tableFilter.getCommonJoinColumnsFilter();
                final String schemaName2 = commonJoinColumnsFilter.getSchemaName();
                final String tableAlias2 = commonJoinColumnsFilter.getTableAlias();
                for (final Map.Entry entry : commonJoinColumns.entrySet()) {
                    final Column key = (Column)entry.getKey();
                    final Column key2 = (Column)entry.getValue();
                    if (!tableFilter.isCommonJoinColumnToExclude(key2) && (hashMap == null || (hashMap.remove(key) == null && hashMap.remove(key2) == null))) {
                        final Database database = this.session.getDatabase();
                        Expression element;
                        if (key == key2 || (DataType.hasTotalOrdering(key.getType().getValueType()) && DataType.hasTotalOrdering(key2.getType().getValueType()))) {
                            element = new ExpressionColumn(database, schemaName2, tableAlias2, commonJoinColumnsFilter.getColumnName(key2));
                        }
                        else {
                            element = new Alias(new CoalesceFunction(0, new Expression[] { new ExpressionColumn(database, schemaName, tableAlias, tableFilter.getColumnName(key)), new ExpressionColumn(database, schemaName2, tableAlias2, commonJoinColumnsFilter.getColumnName(key2)) }), key.getName(), true);
                        }
                        this.expressions.add(n++, element);
                    }
                }
            }
            for (final Column key3 : tableFilter.getTable().getColumns()) {
                if ((commonJoinColumns == null || !commonJoinColumns.containsKey(key3)) && !tableFilter.isCommonJoinColumnToExclude(key3)) {
                    n = this.addExpandedColumn(tableFilter, n, hashMap, schemaName, tableAlias, key3);
                }
            }
        }
        return n;
    }
    
    private int addExpandedColumn(final TableFilter tableFilter, int n, final HashMap<Column, ExpressionColumn> hashMap, final String s, final String s2, final Column key) {
        if ((hashMap == null || hashMap.remove(key) == null) && key.getVisible()) {
            this.expressions.add(n++, new ExpressionColumn(this.session.getDatabase(), s, s2, tableFilter.getColumnName(key)));
        }
        return n;
    }
    
    @Override
    public void init() {
        if (this.checkInit) {
            throw DbException.getInternalError();
        }
        this.filters.sort(TableFilter.ORDER_IN_FROM_COMPARATOR);
        this.expandColumnList();
        if ((this.visibleColumnCount = this.expressions.size()) > 16384) {
            throw DbException.get(54011, "16384");
        }
        ArrayList list;
        if (this.distinctExpressions != null || this.orderList != null || this.group != null) {
            list = new ArrayList(this.visibleColumnCount);
            for (int i = 0; i < this.visibleColumnCount; ++i) {
                list.add(this.expressions.get(i).getNonAliasExpression().getSQL(0, 2));
            }
        }
        else {
            list = null;
        }
        if (this.distinctExpressions != null) {
            final BitSet set = new BitSet();
            final Expression[] distinctExpressions = this.distinctExpressions;
            for (int length = distinctExpressions.length, j = 0; j < length; ++j) {
                set.set(this.initExpression(list, distinctExpressions[j], false, this.filters));
            }
            int nextSetBit = 0;
            final int cardinality = set.cardinality();
            this.distinctIndexes = new int[cardinality];
            for (int k = 0; k < cardinality; ++k) {
                nextSetBit = set.nextSetBit(nextSetBit);
                this.distinctIndexes[k] = nextSetBit;
                ++nextSetBit;
            }
        }
        if (this.orderList != null) {
            this.initOrder(list, this.isAnyDistinct(), this.filters);
        }
        this.resultColumnCount = this.expressions.size();
        if (this.having != null) {
            this.expressions.add(this.having);
            this.havingIndex = this.expressions.size() - 1;
            this.having = null;
        }
        else {
            this.havingIndex = -1;
        }
        if (this.qualify != null) {
            this.expressions.add(this.qualify);
            this.qualifyIndex = this.expressions.size() - 1;
            this.qualify = null;
        }
        else {
            this.qualifyIndex = -1;
        }
        if (this.withTies && !this.hasOrder()) {
            throw DbException.get(90122);
        }
        final Database database = this.session.getDatabase();
        if (this.group != null) {
            final int size = this.group.size();
            final int size2 = list.size();
            final int size3 = this.expressions.size();
            if (size3 > size2) {
                list.ensureCapacity(size3);
                for (int l = size2; l < size3; ++l) {
                    list.add(this.expressions.get(l).getSQL(0, 2));
                }
            }
            this.groupIndex = new int[size];
            for (int index = 0; index < size; ++index) {
                final Expression e = this.group.get(index);
                String s = e.getSQL(0, 2);
                int n = -1;
                for (int index2 = 0; index2 < size2; ++index2) {
                    if (database.equalsIdentifiers((String)list.get(index2), s)) {
                        n = this.mergeGroupByExpressions(database, index2, list, false);
                        break;
                    }
                }
                if (n < 0) {
                    for (int index3 = 0; index3 < size2; ++index3) {
                        final Expression expression = this.expressions.get(index3);
                        if (database.equalsIdentifiers(s, expression.getAlias(this.session, index3))) {
                            n = this.mergeGroupByExpressions(database, index3, list, true);
                            break;
                        }
                        s = e.getAlias(this.session, index3);
                        if (database.equalsIdentifiers(s, expression.getAlias(this.session, index3))) {
                            n = this.mergeGroupByExpressions(database, index3, list, true);
                            break;
                        }
                    }
                }
                if (n < 0) {
                    this.groupIndex[index] = this.expressions.size();
                    this.expressions.add(e);
                }
                else {
                    this.groupIndex[index] = n;
                }
            }
            Label_0794: {
                if (this.groupByCopies != null) {
                    final int[] groupByCopies = this.groupByCopies;
                    for (int length2 = groupByCopies.length, n2 = 0; n2 < length2; ++n2) {
                        if (groupByCopies[n2] >= 0) {
                            break Label_0794;
                        }
                    }
                    this.groupByCopies = null;
                }
            }
            this.groupByExpression = new boolean[this.expressions.size()];
            final int[] groupIndex = this.groupIndex;
            for (int length3 = groupIndex.length, n3 = 0; n3 < length3; ++n3) {
                this.groupByExpression[groupIndex[n3]] = true;
            }
            this.group = null;
        }
        final Iterator<TableFilter> iterator = this.filters.iterator();
        while (iterator.hasNext()) {
            this.mapColumns(iterator.next(), 0);
        }
        this.mapCondition(this.havingIndex);
        this.mapCondition(this.qualifyIndex);
        this.checkInit = true;
    }
    
    private void mapCondition(final int index) {
        if (index >= 0) {
            this.expressions.get(index).mapColumns(new SelectListColumnResolver(this), 0, 0);
        }
    }
    
    private int mergeGroupByExpressions(final Database database, int index, final ArrayList<String> list, final boolean b) {
        if (this.groupByCopies != null) {
            final int n = this.groupByCopies[index];
            if (n >= 0) {
                return n;
            }
            if (n == -2) {
                return index;
            }
        }
        else {
            Arrays.fill(this.groupByCopies = new int[list.size()], -1);
        }
        final String s = (String)list.get(index);
        if (b) {
            for (int i = 0; i < index; ++i) {
                if (database.equalsIdentifiers(s, (String)list.get(i))) {
                    index = i;
                    break;
                }
            }
        }
        for (int size = list.size(), j = index + 1; j < size; ++j) {
            if (database.equalsIdentifiers(s, (String)list.get(j))) {
                this.groupByCopies[j] = index;
            }
        }
        this.groupByCopies[index] = -2;
        return index;
    }
    
    @Override
    public void prepareExpressions() {
        if (this.orderList != null) {
            this.prepareOrder(this.orderList, this.expressions.size());
        }
        final Mode.ExpressionNames expressionNames = this.session.getMode().expressionNames;
        if (expressionNames == Mode.ExpressionNames.ORIGINAL_SQL || expressionNames == Mode.ExpressionNames.POSTGRESQL_STYLE) {
            this.optimizeExpressionsAndPreserveAliases();
        }
        else {
            for (int i = 0; i < this.expressions.size(); ++i) {
                this.expressions.set(i, this.expressions.get(i).optimize(this.session));
            }
        }
        if (this.sort != null) {
            this.cleanupOrder();
        }
        if (this.condition != null) {
            this.condition = this.condition.optimizeCondition(this.session);
        }
        if (this.isGroupQuery && this.groupIndex == null && this.havingIndex < 0 && this.qualifyIndex < 0 && this.condition == null && this.filters.size() == 1) {
            this.isQuickAggregateQuery = this.isEverything(ExpressionVisitor.getOptimizableVisitor(this.filters.get(0).getTable()));
        }
        this.expressionArray = this.expressions.toArray(new Expression[0]);
    }
    
    @Override
    public void preparePlan() {
        if (this.condition != null) {
            for (final TableFilter tableFilter : this.filters) {
                if (!tableFilter.isJoinOuter() && !tableFilter.isJoinOuterIndirect()) {
                    this.condition.createIndexConditions(this.session, tableFilter);
                }
            }
        }
        this.cost = this.preparePlan(this.session.isParsingCreateView());
        if (this.distinct && this.session.getDatabase().getSettings().optimizeDistinct && !this.isGroupQuery && this.filters.size() == 1 && this.expressions.size() == 1 && this.condition == null) {
            final Expression nonAliasExpression = this.expressions.get(0).getNonAliasExpression();
            if (nonAliasExpression instanceof ExpressionColumn) {
                final Column column = ((ExpressionColumn)nonAliasExpression).getColumn();
                final int selectivity = column.getSelectivity();
                final Index indexForColumn = this.topTableFilter.getTable().getIndexForColumn(column, false, true);
                if (indexForColumn != null && selectivity != 50 && selectivity < 20) {
                    final Index index = this.topTableFilter.getIndex();
                    if (index == null || index.getIndexType().isScan() || indexForColumn == index) {
                        this.topTableFilter.setIndex(indexForColumn);
                        this.isDistinctQuery = true;
                    }
                }
            }
        }
        if (this.sort != null && !this.isQuickAggregateQuery && !this.isGroupQuery) {
            final Index sortIndex = this.getSortIndex();
            final Index index2 = this.topTableFilter.getIndex();
            if (sortIndex != null && index2 != null) {
                if (index2.getIndexType().isScan() || index2 == sortIndex) {
                    this.topTableFilter.setIndex(sortIndex);
                    if (!this.topTableFilter.hasInComparisons()) {
                        this.sortUsingIndex = true;
                    }
                }
                else if (sortIndex.getIndexColumns() != null && sortIndex.getIndexColumns().length >= index2.getIndexColumns().length) {
                    final IndexColumn[] indexColumns = sortIndex.getIndexColumns();
                    final IndexColumn[] indexColumns2 = index2.getIndexColumns();
                    boolean b = false;
                    for (int i = 0; i < indexColumns2.length; ++i) {
                        if (indexColumns[i].column != indexColumns2[i].column) {
                            b = false;
                            break;
                        }
                        if (indexColumns[i].sortType != indexColumns2[i].sortType) {
                            b = true;
                        }
                    }
                    if (b) {
                        this.topTableFilter.setIndex(sortIndex);
                        this.sortUsingIndex = true;
                    }
                }
            }
            if (this.sortUsingIndex && this.isForUpdate && !this.topTableFilter.getIndex().isRowIdIndex()) {
                this.sortUsingIndex = false;
            }
        }
        if (!this.isQuickAggregateQuery && this.isGroupQuery) {
            final Index groupSortedIndex = this.getGroupSortedIndex();
            if (groupSortedIndex != null) {
                final Index index3 = this.topTableFilter.getIndex();
                if (index3 != null && (index3.getIndexType().isScan() || index3 == groupSortedIndex)) {
                    this.topTableFilter.setIndex(groupSortedIndex);
                    this.isGroupSortedQuery = true;
                }
            }
        }
        this.isPrepared = true;
    }
    
    private void optimizeExpressionsAndPreserveAliases() {
        for (int i = 0; i < this.expressions.size(); ++i) {
            final Expression expression = this.expressions.get(i);
            Expression element;
            if (i < this.visibleColumnCount) {
                final String alias = expression.getAlias(this.session, i);
                element = expression.optimize(this.session);
                if (!element.getAlias(this.session, i).equals(alias)) {
                    element = new Alias(element, alias, true);
                }
            }
            else {
                element = expression.optimize(this.session);
            }
            this.expressions.set(i, element);
        }
    }
    
    @Override
    public double getCost() {
        return this.cost;
    }
    
    @Override
    public HashSet<Table> getTables() {
        final HashSet set = new HashSet();
        final Iterator<TableFilter> iterator = this.filters.iterator();
        while (iterator.hasNext()) {
            set.add(iterator.next().getTable());
        }
        return set;
    }
    
    @Override
    public void fireBeforeSelectTriggers() {
        final Iterator<TableFilter> iterator = this.filters.iterator();
        while (iterator.hasNext()) {
            iterator.next().getTable().fire(this.session, 8, true);
        }
    }
    
    private double preparePlan(final boolean b) {
        final TableFilter[] array2;
        final TableFilter[] array = array2 = this.topFilters.toArray(new TableFilter[0]);
        for (final TableFilter tableFilter : array2) {
            tableFilter.createIndexConditions();
            tableFilter.setFullCondition(this.condition);
        }
        final Optimizer optimizer = new Optimizer(array, this.condition, this.session);
        optimizer.optimize(b);
        this.topTableFilter = optimizer.getTopFilter();
        final double cost = optimizer.getCost();
        this.setEvaluatableRecursive(this.topTableFilter);
        if (!b) {
            this.topTableFilter.prepare();
        }
        return cost;
    }
    
    private void setEvaluatableRecursive(TableFilter join) {
        while (join != null) {
            join.setEvaluatable(join, true);
            if (this.condition != null) {
                this.condition.setEvaluatable(join, true);
            }
            final TableFilter nestedJoin = join.getNestedJoin();
            if (nestedJoin != null) {
                this.setEvaluatableRecursive(nestedJoin);
            }
            final Expression joinCondition = join.getJoinCondition();
            if (joinCondition != null && !joinCondition.isEverything(ExpressionVisitor.EVALUATABLE_VISITOR)) {
                final Expression optimize = joinCondition.optimize(this.session);
                if (!join.isJoinOuter() && !join.isJoinOuterIndirect()) {
                    join.removeJoinCondition();
                    this.addCondition(optimize);
                }
            }
            final Expression filterCondition = join.getFilterCondition();
            if (filterCondition != null && !filterCondition.isEverything(ExpressionVisitor.EVALUATABLE_VISITOR)) {
                join.removeFilterCondition();
                this.addCondition(filterCondition);
            }
            final Iterator<Expression> iterator = this.expressions.iterator();
            while (iterator.hasNext()) {
                iterator.next().setEvaluatable(join, true);
            }
            join = join.getJoin();
        }
    }
    
    @Override
    public String getPlanSQL(final int n) {
        final Expression[] array = this.expressions.toArray(new Expression[0]);
        final StringBuilder sb = new StringBuilder();
        final Iterator<TableFilter> iterator = this.topFilters.iterator();
        while (iterator.hasNext()) {
            final Table table = iterator.next().getTable();
            final TableView tableView = (table instanceof TableView) ? ((TableView)table) : null;
            if (tableView != null && tableView.isRecursive() && tableView.isTableExpression()) {
                if (!tableView.isTemporary()) {
                    continue;
                }
                sb.append("WITH RECURSIVE ");
                table.getSchema().getSQL(sb, n).append('.');
                ParserUtil.quoteIdentifier(sb, table.getName(), n).append('(');
                Column.writeColumns(sb, table.getColumns(), n);
                sb.append(") AS ");
                table.getSQL(sb, n).append('\n');
            }
        }
        if (this.isExplicitTable) {
            sb.append("TABLE ");
            this.filters.get(0).getPlanSQL(sb, false, n);
        }
        else {
            sb.append("SELECT");
            if (this.isAnyDistinct()) {
                sb.append(" DISTINCT");
                if (this.distinctExpressions != null) {
                    Expression.writeExpressions(sb.append(" ON("), this.distinctExpressions, n).append(')');
                }
            }
            for (int i = 0; i < this.visibleColumnCount; ++i) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append('\n');
                StringUtils.indent(sb, array[i].getSQL(n, 2), 4, false);
            }
            final TableFilter topTableFilter = this.topTableFilter;
            if (topTableFilter == null) {
                final int size = this.topFilters.size();
                if (size != 1 || !this.topFilters.get(0).isNoFromClauseFilter()) {
                    sb.append("\nFROM ");
                    boolean planFromFilter = false;
                    for (int j = 0; j < size; ++j) {
                        planFromFilter = getPlanFromFilter(sb, n, this.topFilters.get(j), planFromFilter);
                    }
                }
            }
            else if (!topTableFilter.isNoFromClauseFilter()) {
                getPlanFromFilter(sb.append("\nFROM "), n, topTableFilter, false);
            }
            if (this.condition != null) {
                getFilterSQL(sb, "\nWHERE ", this.condition, n);
            }
            Label_0669: {
                if (this.groupIndex != null) {
                    sb.append("\nGROUP BY ");
                    for (int k = 0; k < this.groupIndex.length; ++k) {
                        if (k > 0) {
                            sb.append(", ");
                        }
                        array[this.groupIndex[k]].getNonAliasExpression().getUnenclosedSQL(sb, n);
                    }
                }
                else if (this.group != null) {
                    sb.append("\nGROUP BY ");
                    for (int l = 0; l < this.group.size(); ++l) {
                        if (l > 0) {
                            sb.append(", ");
                        }
                        this.group.get(l).getUnenclosedSQL(sb, n);
                    }
                }
                else if (this.isGroupQuery && this.having == null && this.havingIndex < 0) {
                    for (int n2 = 0; n2 < this.visibleColumnCount; ++n2) {
                        if (containsAggregate(array[n2])) {
                            break Label_0669;
                        }
                    }
                    sb.append("\nGROUP BY ()");
                }
            }
            getFilterSQL(sb, "\nHAVING ", array, this.having, this.havingIndex, n);
            getFilterSQL(sb, "\nQUALIFY ", array, this.qualify, this.qualifyIndex, n);
        }
        this.appendEndOfQueryToSQL(sb, n, array);
        if (this.isForUpdate) {
            sb.append("\nFOR UPDATE");
        }
        if ((n & 0x8) != 0x0) {
            if (this.isQuickAggregateQuery) {
                sb.append("\n/* direct lookup */");
            }
            if (this.isDistinctQuery) {
                sb.append("\n/* distinct */");
            }
            if (this.sortUsingIndex) {
                sb.append("\n/* index sorted */");
            }
            if (this.isGroupQuery && this.isGroupSortedQuery) {
                sb.append("\n/* group sorted */");
            }
        }
        return sb.toString();
    }
    
    private static boolean getPlanFromFilter(final StringBuilder sb, final int n, TableFilter join, boolean b) {
        do {
            if (b) {
                sb.append('\n');
            }
            join.getPlanSQL(sb, b, n);
            b = true;
        } while ((join = join.getJoin()) != null);
        return b;
    }
    
    private static void getFilterSQL(final StringBuilder sb, final String s, final Expression[] array, final Expression expression, final int n, final int n2) {
        if (expression != null) {
            getFilterSQL(sb, s, expression, n2);
        }
        else if (n >= 0) {
            getFilterSQL(sb, s, array[n], n2);
        }
    }
    
    private static void getFilterSQL(final StringBuilder sb, final String str, final Expression expression, final int n) {
        expression.getNonAliasExpression().getUnenclosedSQL(sb.append(str), n);
    }
    
    private static boolean containsAggregate(final Expression expression) {
        if (expression instanceof DataAnalysisOperation && ((DataAnalysisOperation)expression).isAggregate()) {
            return true;
        }
        for (int i = 0; i < expression.getSubexpressionCount(); ++i) {
            if (containsAggregate(expression.getSubexpression(i))) {
                return true;
            }
        }
        return false;
    }
    
    public void setHaving(final Expression having) {
        this.having = having;
    }
    
    public Expression getHaving() {
        return this.having;
    }
    
    public void setQualify(final Expression qualify) {
        this.qualify = qualify;
    }
    
    public Expression getQualify() {
        return this.qualify;
    }
    
    public TableFilter getTopTableFilter() {
        return this.topTableFilter;
    }
    
    @Override
    public void setForUpdate(final boolean isForUpdate) {
        if (isForUpdate && (this.isAnyDistinct() || this.isGroupQuery)) {
            throw DbException.get(90145);
        }
        this.isForUpdate = isForUpdate;
    }
    
    @Override
    public void mapColumns(final ColumnResolver columnResolver, final int n) {
        final Iterator<Expression> iterator = this.expressions.iterator();
        while (iterator.hasNext()) {
            iterator.next().mapColumns(columnResolver, n, 0);
        }
        if (this.condition != null) {
            this.condition.mapColumns(columnResolver, n, 0);
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        final Iterator<Expression> iterator = this.expressions.iterator();
        while (iterator.hasNext()) {
            iterator.next().setEvaluatable(tableFilter, b);
        }
        if (this.condition != null) {
            this.condition.setEvaluatable(tableFilter, b);
        }
    }
    
    public boolean isQuickAggregateQuery() {
        return this.isQuickAggregateQuery;
    }
    
    public boolean isGroupQuery() {
        return this.isGroupQuery;
    }
    
    public boolean isWindowQuery() {
        return this.isWindowQuery;
    }
    
    public boolean isGroupWindowStage2() {
        return this.isGroupWindowStage2;
    }
    
    @Override
    public void addGlobalCondition(final Parameter parameter, final int index, final int n) {
        this.addParameter(parameter);
        final Expression nonAliasExpression = this.expressions.get(index).getNonAliasExpression();
        Comparison comparison;
        if (nonAliasExpression.isEverything(ExpressionVisitor.QUERY_COMPARABLE_VISITOR)) {
            comparison = new Comparison(n, nonAliasExpression, parameter, false);
        }
        else {
            comparison = new Comparison(6, parameter, parameter, false);
        }
        final Expression optimize = comparison.optimize(this.session);
        if (this.isWindowQuery) {
            this.qualify = addGlobalCondition(this.qualify, optimize);
        }
        else if (this.isGroupQuery) {
            for (int n2 = 0; this.groupIndex != null && n2 < this.groupIndex.length; ++n2) {
                if (this.groupIndex[n2] == index) {
                    this.condition = addGlobalCondition(this.condition, optimize);
                    return;
                }
            }
            if (this.havingIndex >= 0) {
                this.having = this.expressions.get(this.havingIndex);
            }
            this.having = addGlobalCondition(this.having, optimize);
        }
        else {
            this.condition = addGlobalCondition(this.condition, optimize);
        }
    }
    
    private static Expression addGlobalCondition(final Expression expression, final Expression expression2) {
        if (!(expression instanceof ConditionLocalAndGlobal)) {
            return new ConditionLocalAndGlobal(expression, expression2);
        }
        Expression subexpression;
        Expression expression3;
        if (expression.getSubexpressionCount() == 1) {
            subexpression = null;
            expression3 = expression.getSubexpression(0);
        }
        else {
            subexpression = expression.getSubexpression(0);
            expression3 = expression.getSubexpression(1);
        }
        return new ConditionLocalAndGlobal(subexpression, new ConditionAndOr(0, expression3, expression2));
    }
    
    @Override
    public void updateAggregate(final SessionLocal sessionLocal, final int n) {
        final Iterator<Expression> iterator = this.expressions.iterator();
        while (iterator.hasNext()) {
            iterator.next().updateAggregate(sessionLocal, n);
        }
        if (this.condition != null) {
            this.condition.updateAggregate(sessionLocal, n);
        }
        if (this.having != null) {
            this.having.updateAggregate(sessionLocal, n);
        }
        if (this.qualify != null) {
            this.qualify.updateAggregate(sessionLocal, n);
        }
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        switch (expressionVisitor.getType()) {
            case 2: {
                if (this.isForUpdate) {
                    return false;
                }
                final Iterator<TableFilter> iterator = this.filters.iterator();
                while (iterator.hasNext()) {
                    if (!iterator.next().getTable().isDeterministic()) {
                        return false;
                    }
                }
                break;
            }
            case 4: {
                final Iterator<TableFilter> iterator2 = this.filters.iterator();
                while (iterator2.hasNext()) {
                    expressionVisitor.addDataModificationId(iterator2.next().getTable().getMaxDataModificationId());
                }
                break;
            }
            case 3: {
                if (!this.session.getDatabase().getSettings().optimizeEvaluatableSubqueries) {
                    return false;
                }
                break;
            }
            case 7: {
                final Iterator<TableFilter> iterator3 = this.filters.iterator();
                while (iterator3.hasNext()) {
                    final Table table = iterator3.next().getTable();
                    expressionVisitor.addDependency(table);
                    table.addDependencies(expressionVisitor.getDependencies());
                }
                break;
            }
        }
        final ExpressionVisitor incrementQueryLevel = expressionVisitor.incrementQueryLevel(1);
        final Iterator<Expression> iterator4 = this.expressions.iterator();
        while (iterator4.hasNext()) {
            if (!iterator4.next().isEverything(incrementQueryLevel)) {
                return false;
            }
        }
        return (this.condition == null || this.condition.isEverything(incrementQueryLevel)) && (this.having == null || this.having.isEverything(incrementQueryLevel)) && (this.qualify == null || this.qualify.isEverything(incrementQueryLevel));
    }
    
    @Override
    public boolean isCacheable() {
        return !this.isForUpdate;
    }
    
    @Override
    public boolean allowGlobalConditions() {
        return this.offsetExpr == null && this.fetchExpr == null && this.distinctExpressions == null;
    }
    
    public SortOrder getSortOrder() {
        return this.sort;
    }
    
    public Select getParentSelect() {
        return this.parentSelect;
    }
    
    @Override
    public boolean isConstantQuery() {
        if (!super.isConstantQuery() || this.distinctExpressions != null || this.condition != null || this.isGroupQuery || this.isWindowQuery || !this.isNoFromClause()) {
            return false;
        }
        for (int i = 0; i < this.visibleColumnCount; ++i) {
            if (!this.expressions.get(i).isConstant()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public Expression getIfSingleRow() {
        if (this.offsetExpr != null || this.fetchExpr != null || this.condition != null || this.isGroupQuery || this.isWindowQuery || !this.isNoFromClause()) {
            return null;
        }
        if (this.visibleColumnCount == 1) {
            return this.expressions.get(0);
        }
        final Expression[] array = new Expression[this.visibleColumnCount];
        for (int i = 0; i < this.visibleColumnCount; ++i) {
            array[i] = this.expressions.get(i);
        }
        return new ExpressionList(array, false);
    }
    
    private boolean isNoFromClause() {
        if (this.topTableFilter != null) {
            return this.topTableFilter.isNoFromClauseFilter();
        }
        return this.topFilters.size() == 1 && this.topFilters.get(0).isNoFromClauseFilter();
    }
    
    private abstract class LazyResultSelect extends LazyResult
    {
        long rowNumber;
        int columnCount;
        
        LazyResultSelect(final Expression[] array, final int columnCount) {
            super(Select.this.getSession(), array);
            this.columnCount = columnCount;
            Select.this.setCurrentRowNumber(0L);
        }
        
        @Override
        public final int getVisibleColumnCount() {
            return Select.this.visibleColumnCount;
        }
        
        @Override
        public void reset() {
            super.reset();
            Select.this.topTableFilter.reset();
            Select.this.setCurrentRowNumber(0L);
            this.rowNumber = 0L;
        }
    }
    
    private final class LazyResultQueryFlat extends LazyResultSelect
    {
        private boolean forUpdate;
        
        LazyResultQueryFlat(final Expression[] array, final int n, final boolean forUpdate) {
            super(array, n);
            this.forUpdate = forUpdate;
        }
        
        @Override
        protected Value[] fetchNextRow() {
            while (Select.this.topTableFilter.next()) {
                Select.this.setCurrentRowNumber(this.rowNumber + 1L);
                if (this.forUpdate) {
                    if (!Select.this.isConditionMetForUpdate()) {
                        continue;
                    }
                }
                else if (!Select.this.isConditionMet()) {
                    continue;
                }
                ++this.rowNumber;
                final Value[] array = new Value[this.columnCount];
                for (int i = 0; i < this.columnCount; ++i) {
                    array[i] = Select.this.expressions.get(i).getValue(Select.this.getSession());
                }
                return array;
            }
            return null;
        }
        
        @Override
        protected boolean skipNextRow() {
            while (Select.this.topTableFilter.next()) {
                Select.this.setCurrentRowNumber(this.rowNumber + 1L);
                if (Select.this.isConditionMet()) {
                    ++this.rowNumber;
                    return true;
                }
            }
            return false;
        }
    }
    
    private final class LazyResultGroupSorted extends LazyResultSelect
    {
        private Value[] previousKeyValues;
        
        LazyResultGroupSorted(final Expression[] array, final int n) {
            super(array, n);
            if (Select.this.groupData == null) {
                Select.this.setGroupData(SelectGroups.getInstance(Select.this.getSession(), Select.this.expressions, Select.this.isGroupQuery, Select.this.groupIndex));
            }
            else {
                Select.this.updateAgg(n, 0);
                Select.this.groupData.resetLazy();
            }
        }
        
        @Override
        public void reset() {
            super.reset();
            Select.this.groupData.resetLazy();
            this.previousKeyValues = null;
        }
        
        @Override
        protected Value[] fetchNextRow() {
            while (Select.this.topTableFilter.next()) {
                Select.this.setCurrentRowNumber(this.rowNumber + 1L);
                if (Select.this.isConditionMet()) {
                    ++this.rowNumber;
                    final int length = Select.this.groupIndex.length;
                    final Value[] array = new Value[length];
                    for (int i = 0; i < length; ++i) {
                        array[i] = Select.this.expressions.get(Select.this.groupIndex[i]).getValue(Select.this.getSession());
                    }
                    Value[] groupSortedRow = null;
                    if (this.previousKeyValues == null) {
                        this.previousKeyValues = array;
                        Select.this.groupData.nextLazyGroup();
                    }
                    else {
                        final SessionLocal session = Select.this.getSession();
                        for (int j = 0; j < length; ++j) {
                            if (session.compare(this.previousKeyValues[j], array[j]) != 0) {
                                groupSortedRow = Select.this.createGroupSortedRow(this.previousKeyValues, this.columnCount);
                                this.previousKeyValues = array;
                                Select.this.groupData.nextLazyGroup();
                                break;
                            }
                        }
                    }
                    Select.this.groupData.nextLazyRow();
                    Select.this.updateAgg(this.columnCount, 1);
                    if (groupSortedRow != null) {
                        return groupSortedRow;
                    }
                    continue;
                }
            }
            Value[] groupSortedRow2 = null;
            if (this.previousKeyValues != null) {
                groupSortedRow2 = Select.this.createGroupSortedRow(this.previousKeyValues, this.columnCount);
                this.previousKeyValues = null;
            }
            return groupSortedRow2;
        }
    }
}
