// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.message.Trace;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.command.query.AllColumnsForPlan;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import java.util.HashMap;

public class Plan
{
    private final TableFilter[] filters;
    private final HashMap<TableFilter, PlanItem> planItems;
    private final Expression[] allConditions;
    private final TableFilter[] allFilters;
    
    public Plan(final TableFilter[] array, final int n, final Expression e) {
        this.planItems = new HashMap<TableFilter, PlanItem>();
        System.arraycopy(array, 0, this.filters = new TableFilter[n], 0, n);
        final ArrayList list = new ArrayList();
        final ArrayList list2 = new ArrayList();
        if (e != null) {
            list.add(e);
        }
        for (int i = 0; i < n; ++i) {
            array[i].visit(e2 -> {
                list3.add(e2);
                if (e2.getJoinCondition() != null) {
                    list4.add(e2.getJoinCondition());
                }
                return;
            });
        }
        this.allConditions = list.toArray(new Expression[0]);
        this.allFilters = list2.toArray(new TableFilter[0]);
    }
    
    public PlanItem getItem(final TableFilter key) {
        return this.planItems.get(key);
    }
    
    public TableFilter[] getFilters() {
        return this.filters;
    }
    
    public void removeUnusableIndexConditions() {
        for (int i = 0; i < this.allFilters.length; ++i) {
            final TableFilter tableFilter = this.allFilters[i];
            this.setEvaluatable(tableFilter, true);
            if (i < this.allFilters.length - 1) {
                tableFilter.optimizeFullCondition();
            }
            tableFilter.removeUnusableIndexConditions();
        }
        final TableFilter[] allFilters = this.allFilters;
        for (int length = allFilters.length, j = 0; j < length; ++j) {
            this.setEvaluatable(allFilters[j], false);
        }
    }
    
    public double calculateCost(final SessionLocal sessionLocal, final AllColumnsForPlan allColumnsForPlan) {
        final Trace trace = sessionLocal.getTrace();
        if (trace.isDebugEnabled()) {
            trace.debug("Plan       : calculate cost for plan {0}", Arrays.toString(this.allFilters));
        }
        double d = 1.0;
        boolean b = false;
        for (int i = 0; i < this.allFilters.length; ++i) {
            final TableFilter key = this.allFilters[i];
            if (trace.isDebugEnabled()) {
                trace.debug("Plan       :   for table filter {0}", key);
            }
            final PlanItem bestPlanItem = key.getBestPlanItem(sessionLocal, this.allFilters, i, allColumnsForPlan);
            this.planItems.put(key, bestPlanItem);
            if (trace.isDebugEnabled()) {
                trace.debug("Plan       :   best plan item cost {0} index {1}", bestPlanItem.cost, bestPlanItem.getIndex().getPlanSQL());
            }
            d += d * bestPlanItem.cost;
            this.setEvaluatable(key, true);
            final Expression joinCondition = key.getJoinCondition();
            if (joinCondition != null && !joinCondition.isEverything(ExpressionVisitor.EVALUATABLE_VISITOR)) {
                b = true;
                break;
            }
        }
        if (b) {
            d = Double.POSITIVE_INFINITY;
        }
        if (trace.isDebugEnabled()) {
            sessionLocal.getTrace().debug("Plan       : plan cost {0}", d);
        }
        final TableFilter[] allFilters = this.allFilters;
        for (int length = allFilters.length, j = 0; j < length; ++j) {
            this.setEvaluatable(allFilters[j], false);
        }
        return d;
    }
    
    private void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        tableFilter.setEvaluatable(tableFilter, b);
        final Expression[] allConditions = this.allConditions;
        for (int length = allConditions.length, i = 0; i < length; ++i) {
            allConditions[i].setEvaluatable(tableFilter, b);
        }
    }
}
