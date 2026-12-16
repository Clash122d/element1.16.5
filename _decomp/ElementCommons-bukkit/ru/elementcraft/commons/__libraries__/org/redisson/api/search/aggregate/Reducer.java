// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate;

import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;

public interface Reducer
{
    default Reducer avg(final String fieldName) {
        return new ReducerParams("AVG", new String[] { fieldName });
    }
    
    default Reducer sum(final String fieldName) {
        return new ReducerParams("SUM", new String[] { fieldName });
    }
    
    default Reducer max(final String fieldName) {
        return new ReducerParams("MAX", new String[] { fieldName });
    }
    
    default Reducer min(final String fieldName) {
        return new ReducerParams("MIN", new String[] { fieldName });
    }
    
    default Reducer quantile(final String fieldName, final Double percent) {
        return new ReducerParams("QUANTILE", new String[] { fieldName, percent.toString() });
    }
    
    default Reducer count() {
        return new ReducerParams("COUNT", new String[0]);
    }
    
    default Reducer countDistinct(final String fieldName) {
        return new ReducerParams("COUNT", new String[] { fieldName });
    }
    
    default Reducer countDistinctish(final String fieldName) {
        return new ReducerParams("COUNT_DISTINCTISH", new String[] { fieldName });
    }
    
    default Reducer firstValue(final String fieldName) {
        return new ReducerParams("FIRST_VALUE", new String[] { fieldName });
    }
    
    default Reducer firstValue(final String fieldName, final String sortFieldName, final SortOrder sortOrder) {
        return new ReducerParams("FIRST_VALUE", new String[] { fieldName, "BY", sortFieldName, sortOrder.toString() });
    }
    
    default Reducer randomSample(final String fieldName, final int size) {
        return new ReducerParams("FIRST_VALUE", new String[] { fieldName, Integer.toString(size) });
    }
    
    default Reducer stddev(final String fieldName) {
        return new ReducerParams("STDDEV", new String[] { fieldName });
    }
    
    default Reducer toList(final String fieldName) {
        return new ReducerParams("TOLIST", new String[] { fieldName });
    }
    
    default Reducer custom(final String functionName, final String... args) {
        return new ReducerParams(functionName, args);
    }
    
    Reducer as(final String p0);
}
