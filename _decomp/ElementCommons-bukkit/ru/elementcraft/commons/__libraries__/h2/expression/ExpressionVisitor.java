// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import java.util.HashSet;

public final class ExpressionVisitor
{
    public static final int INDEPENDENT = 0;
    public static final ExpressionVisitor INDEPENDENT_VISITOR;
    public static final int OPTIMIZABLE_AGGREGATE = 1;
    public static final int DETERMINISTIC = 2;
    public static final ExpressionVisitor DETERMINISTIC_VISITOR;
    public static final int EVALUATABLE = 3;
    public static final ExpressionVisitor EVALUATABLE_VISITOR;
    private static final int CACHED = 8;
    private static final ExpressionVisitor[] INDEPENDENT_VISITORS;
    private static final ExpressionVisitor[] EVALUATABLE_VISITORS;
    public static final int SET_MAX_DATA_MODIFICATION_ID = 4;
    public static final int READONLY = 5;
    public static final ExpressionVisitor READONLY_VISITOR;
    public static final int NOT_FROM_RESOLVER = 6;
    public static final int GET_DEPENDENCIES = 7;
    public static final int QUERY_COMPARABLE = 8;
    public static final int GET_COLUMNS1 = 9;
    public static final int GET_COLUMNS2 = 10;
    public static final int DECREMENT_QUERY_LEVEL = 11;
    public static final ExpressionVisitor QUERY_COMPARABLE_VISITOR;
    private final int type;
    private final int queryLevel;
    private final HashSet<?> set;
    private final AllColumnsForPlan columns1;
    private final Table table;
    private final long[] maxDataModificationId;
    private final ColumnResolver resolver;
    
    private ExpressionVisitor(final int type, final int queryLevel, final HashSet<?> set, final AllColumnsForPlan columns1, final Table table, final ColumnResolver resolver, final long[] maxDataModificationId) {
        this.type = type;
        this.queryLevel = queryLevel;
        this.set = set;
        this.columns1 = columns1;
        this.table = table;
        this.resolver = resolver;
        this.maxDataModificationId = maxDataModificationId;
    }
    
    private ExpressionVisitor(final int type) {
        this.type = type;
        this.queryLevel = 0;
        this.set = null;
        this.columns1 = null;
        this.table = null;
        this.resolver = null;
        this.maxDataModificationId = null;
    }
    
    private ExpressionVisitor(final int type, final int queryLevel) {
        this.type = type;
        this.queryLevel = queryLevel;
        this.set = null;
        this.columns1 = null;
        this.table = null;
        this.resolver = null;
        this.maxDataModificationId = null;
    }
    
    public static ExpressionVisitor getDependenciesVisitor(final HashSet<DbObject> set) {
        return new ExpressionVisitor(7, 0, set, null, null, null, null);
    }
    
    public static ExpressionVisitor getOptimizableVisitor(final Table table) {
        return new ExpressionVisitor(1, 0, null, null, table, null, null);
    }
    
    public static ExpressionVisitor getNotFromResolverVisitor(final ColumnResolver columnResolver) {
        return new ExpressionVisitor(6, 0, null, null, null, columnResolver, null);
    }
    
    public static ExpressionVisitor getColumnsVisitor(final AllColumnsForPlan allColumnsForPlan) {
        return new ExpressionVisitor(9, 0, null, allColumnsForPlan, null, null, null);
    }
    
    public static ExpressionVisitor getColumnsVisitor(final HashSet<Column> set, final Table table) {
        return new ExpressionVisitor(10, 0, set, null, table, null, null);
    }
    
    public static ExpressionVisitor getMaxModificationIdVisitor() {
        return new ExpressionVisitor(4, 0, null, null, null, null, new long[1]);
    }
    
    public static ExpressionVisitor getDecrementQueryLevelVisitor(final HashSet<ColumnResolver> set, final int n) {
        return new ExpressionVisitor(11, n, set, null, null, null, null);
    }
    
    public void addDependency(final DbObject e) {
        this.set.add(e);
    }
    
    void addColumn1(final Column column) {
        this.columns1.add(column);
    }
    
    void addColumn2(final Column e) {
        if (this.table == null || this.table == e.getTable()) {
            this.set.add(e);
        }
    }
    
    public HashSet<DbObject> getDependencies() {
        return (HashSet<DbObject>)this.set;
    }
    
    public ExpressionVisitor incrementQueryLevel(int n) {
        if (this.type == 0) {
            n += this.queryLevel;
            return (n < 8) ? ExpressionVisitor.INDEPENDENT_VISITORS[n] : new ExpressionVisitor(0, n);
        }
        if (this.type == 3) {
            n += this.queryLevel;
            return (n < 8) ? ExpressionVisitor.EVALUATABLE_VISITORS[n] : new ExpressionVisitor(3, n);
        }
        return this;
    }
    
    public ColumnResolver getResolver() {
        return this.resolver;
    }
    
    public HashSet<ColumnResolver> getColumnResolvers() {
        return (HashSet<ColumnResolver>)this.set;
    }
    
    public void addDataModificationId(final long n) {
        if (n > this.maxDataModificationId[0]) {
            this.maxDataModificationId[0] = n;
        }
    }
    
    public long getMaxDataModificationId() {
        return this.maxDataModificationId[0];
    }
    
    int getQueryLevel() {
        assert this.type == 11;
        return this.queryLevel;
    }
    
    public Table getTable() {
        return this.table;
    }
    
    public int getType() {
        return this.type;
    }
    
    public static void allColumnsForTableFilters(final TableFilter[] array, final AllColumnsForPlan allColumnsForPlan) {
        for (final TableFilter tableFilter : array) {
            if (tableFilter.getSelect() != null) {
                tableFilter.getSelect().isEverything(getColumnsVisitor(allColumnsForPlan));
            }
        }
    }
    
    static {
        INDEPENDENT_VISITOR = new ExpressionVisitor(0);
        DETERMINISTIC_VISITOR = new ExpressionVisitor(2);
        EVALUATABLE_VISITOR = new ExpressionVisitor(3);
        final ExpressionVisitor[] independent_VISITORS = new ExpressionVisitor[8];
        independent_VISITORS[0] = ExpressionVisitor.INDEPENDENT_VISITOR;
        for (int i = 1; i < 8; ++i) {
            independent_VISITORS[i] = new ExpressionVisitor(0, i);
        }
        INDEPENDENT_VISITORS = independent_VISITORS;
        final ExpressionVisitor[] evaluatable_VISITORS = new ExpressionVisitor[8];
        evaluatable_VISITORS[0] = ExpressionVisitor.EVALUATABLE_VISITOR;
        for (int j = 1; j < 8; ++j) {
            evaluatable_VISITORS[j] = new ExpressionVisitor(3, j);
        }
        EVALUATABLE_VISITORS = evaluatable_VISITORS;
        READONLY_VISITOR = new ExpressionVisitor(5);
        QUERY_COMPARABLE_VISITOR = new ExpressionVisitor(8);
    }
}
