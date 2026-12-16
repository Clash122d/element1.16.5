// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search.querybuilder;

import java.util.function.Function;
import java.util.Arrays;

public class QueryBuilders
{
    private QueryBuilders() {
        throw new InstantiationError("Must not instantiate this class");
    }
    
    public static QueryNode intersect(final Node... n) {
        return new IntersectNode().add(n);
    }
    
    public static QueryNode intersect(final String field, final Value... values) {
        return new IntersectNode().add(field, values);
    }
    
    public static QueryNode intersect(final String field, final String stringValue) {
        return intersect(field, Values.value(stringValue));
    }
    
    public static QueryNode union(final Node... n) {
        return new UnionNode().add(n);
    }
    
    public static QueryNode union(final String field, final Value... values) {
        return new UnionNode().add(field, values);
    }
    
    public static QueryNode union(final String field, final String... values) {
        return union(field, (Value[])Arrays.stream(values).map((Function<? super String, ?>)Values::value).toArray());
    }
    
    public static QueryNode disjunct(final Node... n) {
        return new DisjunctNode().add(n);
    }
    
    public static QueryNode disjunct(final String field, final Value... values) {
        return new DisjunctNode().add(field, values);
    }
    
    public static QueryNode disjunct(final String field, final String... values) {
        return disjunct(field, (Value[])Arrays.stream(values).map((Function<? super String, ?>)Values::value).toArray());
    }
    
    public static QueryNode disjunctUnion(final Node... n) {
        return new DisjunctUnionNode().add(n);
    }
    
    public static QueryNode disjunctUnion(final String field, final Value... values) {
        return new DisjunctUnionNode().add(field, values);
    }
    
    public static QueryNode disjunctUnion(final String field, final String... values) {
        return disjunctUnion(field, (Value[])Arrays.stream(values).map((Function<? super String, ?>)Values::value).toArray());
    }
    
    public static QueryNode optional(final Node... n) {
        return new OptionalNode().add(n);
    }
    
    public static QueryNode optional(final String field, final Value... values) {
        return new OptionalNode().add(field, values);
    }
}
