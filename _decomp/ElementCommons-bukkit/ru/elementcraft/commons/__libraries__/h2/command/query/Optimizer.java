// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.query;

import ru.elementcraft.commons.__libraries__.h2.util.Permutations;
import java.util.Random;
import ru.elementcraft.commons.__libraries__.h2.table.Plan;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import java.util.BitSet;

class Optimizer
{
    private static final int MAX_BRUTE_FORCE_FILTERS = 7;
    private static final int MAX_BRUTE_FORCE = 2000;
    private static final int MAX_GENETIC = 500;
    private long startNs;
    private BitSet switched;
    private final TableFilter[] filters;
    private final Expression condition;
    private final SessionLocal session;
    private Plan bestPlan;
    private TableFilter topFilter;
    private double cost;
    private Random random;
    private final AllColumnsForPlan allColumnsSet;
    
    Optimizer(final TableFilter[] filters, final Expression condition, final SessionLocal session) {
        this.filters = filters;
        this.condition = condition;
        this.session = session;
        this.allColumnsSet = new AllColumnsForPlan(filters);
    }
    
    private static int getMaxBruteForceFilters(final int n) {
        int n2 = 0;
        for (int n3 = n, n4 = n; n3 > 0 && n4 * (n3 * (n3 - 1) / 2) < 2000; --n3, n4 *= n3, ++n2) {}
        return n2;
    }
    
    private void calculateBestPlan() {
        this.cost = -1.0;
        if (this.filters.length == 1) {
            this.testPlan(this.filters);
        }
        else {
            this.startNs = System.nanoTime();
            if (this.filters.length <= 7) {
                this.calculateBruteForceAll();
            }
            else {
                this.calculateBruteForceSome();
                this.random = new Random(0L);
                this.calculateGenetic();
            }
        }
    }
    
    private void calculateFakePlan() {
        this.cost = -1.0;
        this.bestPlan = new Plan(this.filters, this.filters.length, this.condition);
    }
    
    private boolean canStop(final int n) {
        return (n & 0x7F) == 0x0 && this.cost >= 0.0 && System.nanoTime() - this.startNs > this.cost * 100000.0;
    }
    
    private void calculateBruteForceAll() {
        final TableFilter[] array = new TableFilter[this.filters.length];
        final Permutations<TableFilter> create = Permutations.create(this.filters, array);
        for (int n = 0; !this.canStop(n) && create.next(); ++n) {
            this.testPlan(array);
        }
    }
    
    private void calculateBruteForceSome() {
        final int maxBruteForceFilters = getMaxBruteForceFilters(this.filters.length);
        final TableFilter[] array = new TableFilter[this.filters.length];
        final Permutations<TableFilter> create = Permutations.create(this.filters, array, maxBruteForceFilters);
        for (int n = 0; !this.canStop(n) && create.next(); ++n) {
            final TableFilter[] filters = this.filters;
            for (int length = filters.length, i = 0; i < length; ++i) {
                filters[i].setUsed(false);
            }
            for (int j = 0; j < maxBruteForceFilters; ++j) {
                array[j].setUsed(true);
            }
            for (int k = maxBruteForceFilters; k < this.filters.length; ++k) {
                double n2 = -1.0;
                int n3 = -1;
                for (int l = 0; l < this.filters.length; ++l) {
                    if (!this.filters[l].isUsed()) {
                        if (k == this.filters.length - 1) {
                            n3 = l;
                            break;
                        }
                        array[k] = this.filters[l];
                        final double calculateCost = new Plan(array, k + 1, this.condition).calculateCost(this.session, this.allColumnsSet);
                        if (n2 < 0.0 || calculateCost < n2) {
                            n2 = calculateCost;
                            n3 = l;
                        }
                    }
                }
                this.filters[n3].setUsed(true);
                array[k] = this.filters[n3];
            }
            this.testPlan(array);
        }
    }
    
    private void calculateGenetic() {
        final TableFilter[] array = new TableFilter[this.filters.length];
        final TableFilter[] array2 = new TableFilter[this.filters.length];
        for (int n = 0; n < 500 && !this.canStop(n); ++n) {
            int n2 = ((n & 0x7F) == 0x0) ? 1 : 0;
            if (n2 == 0) {
                System.arraycopy(array, 0, array2, 0, this.filters.length);
                if (!this.shuffleTwo(array2)) {
                    n2 = 1;
                }
            }
            if (n2 != 0) {
                this.switched = new BitSet();
                System.arraycopy(this.filters, 0, array, 0, this.filters.length);
                this.shuffleAll(array);
                System.arraycopy(array, 0, array2, 0, this.filters.length);
            }
            if (this.testPlan(array2)) {
                this.switched = new BitSet();
                System.arraycopy(array2, 0, array, 0, this.filters.length);
            }
        }
    }
    
    private boolean testPlan(final TableFilter[] array) {
        final Plan bestPlan = new Plan(array, array.length, this.condition);
        final double calculateCost = bestPlan.calculateCost(this.session, this.allColumnsSet);
        if (this.cost < 0.0 || calculateCost < this.cost) {
            this.cost = calculateCost;
            this.bestPlan = bestPlan;
            return true;
        }
        return false;
    }
    
    private void shuffleAll(final TableFilter[] array) {
        for (int i = 0; i < array.length - 1; ++i) {
            final int n = i + this.random.nextInt(array.length - i);
            if (n != i) {
                final TableFilter tableFilter = array[i];
                array[i] = array[n];
                array[n] = tableFilter;
            }
        }
    }
    
    private boolean shuffleTwo(final TableFilter[] array) {
        int nextInt = 0;
        int nextInt2 = 0;
        int i;
        for (i = 0; i < 20; ++i) {
            nextInt = this.random.nextInt(array.length);
            nextInt2 = this.random.nextInt(array.length);
            if (nextInt != nextInt2) {
                if (nextInt < nextInt2) {
                    final int n = nextInt;
                    nextInt = nextInt2;
                    nextInt2 = n;
                }
                final int n2 = nextInt * array.length + nextInt2;
                if (!this.switched.get(n2)) {
                    this.switched.set(n2);
                    break;
                }
            }
        }
        if (i == 20) {
            return false;
        }
        final TableFilter tableFilter = array[nextInt];
        array[nextInt] = array[nextInt2];
        array[nextInt2] = tableFilter;
        return true;
    }
    
    void optimize(final boolean b) {
        if (b) {
            this.calculateFakePlan();
        }
        else {
            this.calculateBestPlan();
            this.bestPlan.removeUnusableIndexConditions();
        }
        final TableFilter[] filters = this.bestPlan.getFilters();
        this.topFilter = filters[0];
        for (int i = 0; i < filters.length - 1; ++i) {
            filters[i].addJoin(filters[i + 1], false, null);
        }
        if (b) {
            return;
        }
        for (final TableFilter tableFilter : filters) {
            tableFilter.setPlanItem(this.bestPlan.getItem(tableFilter));
        }
    }
    
    public TableFilter getTopFilter() {
        return this.topFilter;
    }
    
    double getCost() {
        return this.cost;
    }
}
