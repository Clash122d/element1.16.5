// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject;

import java.util.Iterator;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.condition.Condition;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSet;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.ORCondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.GTCondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.GECondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.LECondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.LTCondition;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonObject;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonSetMultimap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import ru.elementcraft.commons.__libraries__.org.redisson.RedissonScoredSortedSet;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.EQCondition;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RScoredSortedSet;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.NamingScheme;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.ANDCondition;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;

public class LiveObjectSearch
{
    private final CommandAsyncExecutor commandExecutor;
    
    public LiveObjectSearch(final CommandAsyncExecutor commandExecutor) {
        this.commandExecutor = commandExecutor;
    }
    
    private Set<Object> traverseAnd(final ANDCondition condition, final NamingScheme namingScheme, final Class<?> entityClass) {
        final Set<Object> allIds = new HashSet<Object>();
        final List<String> eqNames = new ArrayList<String>();
        final Map<RScoredSortedSet<Object>, Number> gtNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        final Map<RScoredSortedSet<Object>, Number> geNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        final Map<RScoredSortedSet<Object>, Number> ltNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        final Map<RScoredSortedSet<Object>, Number> leNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        final Map<RScoredSortedSet<Object>, Number> eqNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        for (final Condition cond : condition.getConditions()) {
            if (cond instanceof EQCondition) {
                final EQCondition eqc = (EQCondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, eqc.getName());
                if (eqc.getValue() instanceof Number) {
                    final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                    eqNumericNames.put(values, (Number)eqc.getValue());
                }
                else {
                    final RSetMultimap<Object, Object> map = new RedissonSetMultimap<Object, Object>(namingScheme.getCodec(), this.commandExecutor, indexName);
                    final RSet<Object> values2 = map.get(eqc.getValue());
                    eqNames.add(((RedissonObject)values2).getRawName());
                }
            }
            if (cond instanceof LTCondition) {
                final LTCondition ltc = (LTCondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, ltc.getName());
                final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                ltNumericNames.put(values, ltc.getValue());
            }
            if (cond instanceof LECondition) {
                final LECondition lec = (LECondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, lec.getName());
                final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                leNumericNames.put(values, lec.getValue());
            }
            if (cond instanceof GECondition) {
                final GECondition gec = (GECondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, gec.getName());
                final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                geNumericNames.put(values, gec.getValue());
            }
            if (cond instanceof GTCondition) {
                final GTCondition gtc = (GTCondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, gtc.getName());
                final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                gtNumericNames.put(values, gtc.getValue());
            }
            if (cond instanceof ORCondition) {
                final Collection<Object> ids = this.traverseOr((ORCondition)cond, namingScheme, entityClass);
                if (ids.isEmpty()) {
                    return Collections.emptySet();
                }
                if (!allIds.isEmpty()) {
                    allIds.retainAll(ids);
                }
                else {
                    allIds.addAll(ids);
                }
                if (allIds.isEmpty()) {
                    return Collections.emptySet();
                }
            }
        }
        if (!eqNames.isEmpty()) {
            final RSet<Object> set = new RedissonSet<Object>(this.commandExecutor, eqNames.get(0), null);
            final Set<Object> intersect = set.readIntersection((String[])eqNames.toArray(new String[eqNames.size()]));
            if (!allIds.isEmpty()) {
                allIds.retainAll(intersect);
                if (allIds.isEmpty()) {
                    return Collections.emptySet();
                }
            }
            else {
                allIds.addAll(intersect);
            }
            if (allIds.isEmpty()) {
                return allIds;
            }
        }
        if (!this.checkValueRange(allIds, eqNumericNames, (r, v) -> r.valueRange(v.doubleValue(), true, v.doubleValue(), true))) {
            return Collections.emptySet();
        }
        if (!this.checkValueRange(allIds, gtNumericNames, (r, v) -> r.valueRange(v.doubleValue(), false, Double.POSITIVE_INFINITY, false))) {
            return Collections.emptySet();
        }
        if (!this.checkValueRange(allIds, geNumericNames, (r, v) -> r.valueRange(v.doubleValue(), true, Double.POSITIVE_INFINITY, false))) {
            return Collections.emptySet();
        }
        if (!this.checkValueRange(allIds, ltNumericNames, (r, v) -> r.valueRange(Double.NEGATIVE_INFINITY, false, v.doubleValue(), false))) {
            return Collections.emptySet();
        }
        if (!this.checkValueRange(allIds, leNumericNames, (r, v) -> r.valueRange(Double.NEGATIVE_INFINITY, false, v.doubleValue(), true))) {
            return Collections.emptySet();
        }
        return allIds;
    }
    
    private boolean checkValueRange(final Set<Object> allIds, final Map<RScoredSortedSet<Object>, Number> numericNames, final BiFunction<RScoredSortedSet<Object>, Number, Collection<Object>> func) {
        if (numericNames.isEmpty()) {
            return true;
        }
        for (final Map.Entry<RScoredSortedSet<Object>, Number> e : numericNames.entrySet()) {
            final Collection<Object> gtIds = func.apply(e.getKey(), e.getValue());
            if (gtIds.isEmpty()) {
                return false;
            }
            if (!allIds.isEmpty()) {
                allIds.retainAll(gtIds);
                if (allIds.isEmpty()) {
                    return false;
                }
                continue;
            }
            else {
                allIds.addAll(gtIds);
            }
        }
        return true;
    }
    
    private Set<Object> traverseOr(final ORCondition condition, final NamingScheme namingScheme, final Class<?> entityClass) {
        final Set<Object> allIds = new HashSet<Object>();
        final List<String> eqNames = new ArrayList<String>();
        final Map<RScoredSortedSet<Object>, Number> ltNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        final Map<RScoredSortedSet<Object>, Number> leNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        final Map<RScoredSortedSet<Object>, Number> gtNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        final Map<RScoredSortedSet<Object>, Number> geNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        final Map<RScoredSortedSet<Object>, Number> eqNumericNames = new HashMap<RScoredSortedSet<Object>, Number>();
        for (final Condition cond : condition.getConditions()) {
            if (cond instanceof EQCondition) {
                final EQCondition eqc = (EQCondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, eqc.getName());
                if (eqc.getValue() instanceof Number) {
                    final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                    eqNumericNames.put(values, (Number)eqc.getValue());
                }
                else {
                    final RSetMultimap<Object, Object> map = new RedissonSetMultimap<Object, Object>(namingScheme.getCodec(), this.commandExecutor, indexName);
                    final RSet<Object> values2 = map.get(eqc.getValue());
                    eqNames.add(((RedissonObject)values2).getRawName());
                }
            }
            if (cond instanceof GTCondition) {
                final GTCondition gtc = (GTCondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, gtc.getName());
                final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                gtNumericNames.put(values, gtc.getValue());
            }
            if (cond instanceof GECondition) {
                final GECondition gec = (GECondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, gec.getName());
                final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                geNumericNames.put(values, gec.getValue());
            }
            if (cond instanceof LTCondition) {
                final LTCondition ltc = (LTCondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, ltc.getName());
                final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                ltNumericNames.put(values, ltc.getValue());
            }
            if (cond instanceof LECondition) {
                final LECondition lec = (LECondition)cond;
                final String indexName = namingScheme.getIndexName(entityClass, lec.getName());
                final RScoredSortedSet<Object> values = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                leNumericNames.put(values, lec.getValue());
            }
            if (cond instanceof ANDCondition) {
                final Collection<Object> ids = this.traverseAnd((ANDCondition)cond, namingScheme, entityClass);
                allIds.addAll(ids);
            }
        }
        if (!eqNames.isEmpty()) {
            final RSet<Object> set = new RedissonSet<Object>(this.commandExecutor, eqNames.get(0), null);
            allIds.addAll(set.readUnion((String[])eqNames.toArray(new String[eqNames.size()])));
        }
        for (final Map.Entry<RScoredSortedSet<Object>, Number> e : eqNumericNames.entrySet()) {
            final Collection<Object> ids2 = e.getKey().valueRange(e.getValue().doubleValue(), true, e.getValue().doubleValue(), true);
            allIds.addAll(ids2);
        }
        for (final Map.Entry<RScoredSortedSet<Object>, Number> e : gtNumericNames.entrySet()) {
            final Collection<Object> ids2 = e.getKey().valueRange(e.getValue().doubleValue(), false, Double.POSITIVE_INFINITY, false);
            allIds.addAll(ids2);
        }
        for (final Map.Entry<RScoredSortedSet<Object>, Number> e : geNumericNames.entrySet()) {
            final Collection<Object> ids2 = e.getKey().valueRange(e.getValue().doubleValue(), true, Double.POSITIVE_INFINITY, false);
            allIds.addAll(ids2);
        }
        for (final Map.Entry<RScoredSortedSet<Object>, Number> e : ltNumericNames.entrySet()) {
            final Collection<Object> ids2 = e.getKey().valueRange(Double.NEGATIVE_INFINITY, false, e.getValue().doubleValue(), false);
            allIds.addAll(ids2);
        }
        for (final Map.Entry<RScoredSortedSet<Object>, Number> e : leNumericNames.entrySet()) {
            final Collection<Object> ids2 = e.getKey().valueRange(Double.NEGATIVE_INFINITY, false, e.getValue().doubleValue(), true);
            allIds.addAll(ids2);
        }
        return allIds;
    }
    
    public Set<Object> find(final Class<?> entityClass, final Condition condition) {
        final NamingScheme namingScheme = this.commandExecutor.getObjectBuilder().getNamingScheme(entityClass);
        if (condition instanceof EQCondition) {
            final EQCondition c = (EQCondition)condition;
            final String indexName = namingScheme.getIndexName(entityClass, c.getName());
            if (c.getValue() instanceof Number) {
                final RScoredSortedSet<Object> set = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                final double v = ((Number)c.getValue()).doubleValue();
                final Collection<Object> gtIds = set.valueRange(v, true, v, true);
                return new HashSet<Object>(gtIds);
            }
            final RSetMultimap<Object, Object> map = new RedissonSetMultimap<Object, Object>(namingScheme.getCodec(), this.commandExecutor, indexName);
            return map.getAll(c.getValue());
        }
        else {
            if (condition instanceof GTCondition) {
                final GTCondition c2 = (GTCondition)condition;
                final String indexName = namingScheme.getIndexName(entityClass, c2.getName());
                final RScoredSortedSet<Object> set = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                final Collection<Object> gtIds2 = set.valueRange(c2.getValue().doubleValue(), false, Double.POSITIVE_INFINITY, false);
                return new HashSet<Object>(gtIds2);
            }
            if (condition instanceof GECondition) {
                final GECondition c3 = (GECondition)condition;
                final String indexName = namingScheme.getIndexName(entityClass, c3.getName());
                final RScoredSortedSet<Object> set = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                final Collection<Object> gtIds2 = set.valueRange(c3.getValue().doubleValue(), true, Double.POSITIVE_INFINITY, false);
                return new HashSet<Object>(gtIds2);
            }
            if (condition instanceof LTCondition) {
                final LTCondition c4 = (LTCondition)condition;
                final String indexName = namingScheme.getIndexName(entityClass, c4.getName());
                final RScoredSortedSet<Object> set = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                final Collection<Object> gtIds2 = set.valueRange(Double.NEGATIVE_INFINITY, false, c4.getValue().doubleValue(), false);
                return new HashSet<Object>(gtIds2);
            }
            if (condition instanceof LECondition) {
                final LECondition c5 = (LECondition)condition;
                final String indexName = namingScheme.getIndexName(entityClass, c5.getName());
                final RScoredSortedSet<Object> set = new RedissonScoredSortedSet<Object>(namingScheme.getCodec(), this.commandExecutor, indexName, null);
                final Collection<Object> gtIds2 = set.valueRange(Double.NEGATIVE_INFINITY, false, c5.getValue().doubleValue(), true);
                return new HashSet<Object>(gtIds2);
            }
            if (condition instanceof ORCondition) {
                return this.traverseOr((ORCondition)condition, namingScheme, entityClass);
            }
            if (condition instanceof ANDCondition) {
                return this.traverseAnd((ANDCondition)condition, namingScheme, entityClass);
            }
            throw new IllegalArgumentException();
        }
    }
}
