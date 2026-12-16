// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.aggr;

import java.util.List;

public class Reducers
{
    public static Reducer count() {
        return new Reducer() {
            @Override
            public String getName() {
                return "COUNT";
            }
        };
    }
    
    private static Reducer singleFieldReducer(final String name, final String field) {
        return new Reducer(field) {
            @Override
            public String getName() {
                return name;
            }
        };
    }
    
    public static Reducer count_distinct(final String field) {
        return singleFieldReducer("COUNT_DISTINCT", field);
    }
    
    public static Reducer count_distinctish(final String field) {
        return singleFieldReducer("COUNT_DISTINCTISH", field);
    }
    
    public static Reducer sum(final String field) {
        return singleFieldReducer("SUM", field);
    }
    
    public static Reducer min(final String field) {
        return singleFieldReducer("MIN", field);
    }
    
    public static Reducer max(final String field) {
        return singleFieldReducer("MAX", field);
    }
    
    public static Reducer avg(final String field) {
        return singleFieldReducer("AVG", field);
    }
    
    public static Reducer stddev(final String field) {
        return singleFieldReducer("STDDEV", field);
    }
    
    public static Reducer quantile(final String field, final double percentile) {
        return new Reducer(field) {
            @Override
            public String getName() {
                return "QUANTILE";
            }
            
            @Override
            protected List<String> getOwnArgs() {
                final List<String> args = super.getOwnArgs();
                args.add(Double.toString(percentile));
                return args;
            }
        };
    }
    
    public static Reducer first_value(final String field, final SortedField sortBy) {
        return new Reducer(field) {
            @Override
            public String getName() {
                return "FIRST_VALUE";
            }
            
            @Override
            protected List<String> getOwnArgs() {
                final List<String> args = super.getOwnArgs();
                if (sortBy != null) {
                    args.add("BY");
                    args.add(sortBy.getField());
                    args.add(sortBy.getOrder());
                }
                return args;
            }
        };
    }
    
    public static Reducer first_value(final String field) {
        return first_value(field, null);
    }
    
    public static Reducer to_list(final String field) {
        return singleFieldReducer("TOLIST", field);
    }
    
    public static Reducer random_sample(final String field, final int size) {
        return new Reducer(field) {
            @Override
            public String getName() {
                return "RANDOM_SAMPLE";
            }
            
            @Override
            protected List<String> getOwnArgs() {
                final List<String> args = super.getOwnArgs();
                args.add(Integer.toString(size));
                return args;
            }
        };
    }
}
