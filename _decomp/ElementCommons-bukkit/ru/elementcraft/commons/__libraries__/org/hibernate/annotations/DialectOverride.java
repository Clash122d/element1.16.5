// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Annotation;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface DialectOverride
{
    @Target({ ElementType.ANNOTATION_TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface OverridesAnnotation {
        Class<? extends Annotation> value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface SQLDeleteAlls {
        SQLDeleteAll[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(SQLDeleteAlls.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLDeleteAll.class)
    public @interface SQLDeleteAll {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLDeleteAll override();
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Version {
        int major();
        
        int minor() default 0;
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface SQLDeletes {
        SQLDelete[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(SQLDeletes.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLDelete.class)
    public @interface SQLDelete {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLDelete override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface SQLUpdates {
        SQLUpdate[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(SQLUpdates.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLUpdate.class)
    public @interface SQLUpdate {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLUpdate override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface SQLInserts {
        SQLInsert[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(SQLInserts.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLInsert.class)
    public @interface SQLInsert {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLInsert override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface SQLSelects {
        SQLSelect[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(SQLSelects.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLSelect.class)
    public @interface SQLSelect {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLSelect override();
    }
    
    @Target({ ElementType.PACKAGE, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface FilterDefOverrides {
        FilterDefs[] value();
    }
    
    @Target({ ElementType.PACKAGE, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(FilterDefOverrides.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FilterDefs.class)
    public @interface FilterDefs {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.FilterDefs override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface FilterOverrides {
        Filters[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(FilterOverrides.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Filters.class)
    public @interface Filters {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Filters override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface SQLRestrictions {
        SQLRestriction[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(SQLRestrictions.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLRestriction.class)
    public @interface SQLRestriction {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLRestriction override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Wheres {
        Where[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(Wheres.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Where.class)
    @Deprecated(since = "6.3")
    public @interface Where {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Where override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface JoinFormulas {
        JoinFormula[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(JoinFormulas.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JoinFormula.class)
    public @interface JoinFormula {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.JoinFormula override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Formulas {
        Formula[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(Formulas.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Formula.class)
    public @interface Formula {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Formula override();
    }
    
    @Target({ ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DiscriminatorFormulas {
        DiscriminatorFormula[] value();
    }
    
    @Target({ ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(DiscriminatorFormulas.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.DiscriminatorFormula.class)
    public @interface DiscriminatorFormula {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.DiscriminatorFormula override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface GeneratedColumns {
        GeneratedColumn[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(GeneratedColumns.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.GeneratedColumn.class)
    public @interface GeneratedColumn {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.GeneratedColumn override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface ColumnDefaults {
        ColumnDefault[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(ColumnDefaults.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ColumnDefault.class)
    public @interface ColumnDefault {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ColumnDefault override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface SQLOrders {
        SQLOrder[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(SQLOrders.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLOrder.class)
    public @interface SQLOrder {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.SQLOrder override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface OrderBys {
        OrderBy[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(OrderBys.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy.class)
    @Deprecated(since = "6.3", forRemoval = true)
    public @interface OrderBy {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.OrderBy override();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Checks {
        Check[] value();
    }
    
    @Target({ ElementType.METHOD, ElementType.FIELD, ElementType.TYPE })
    @Retention(RetentionPolicy.RUNTIME)
    @Repeatable(Checks.class)
    @OverridesAnnotation(ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Check.class)
    public @interface Check {
        Class<? extends Dialect> dialect();
        
        Version before() default @Version(major = Integer.MAX_VALUE);
        
        Version sameOrAfter() default @Version(major = Integer.MIN_VALUE);
        
        ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Check override();
    }
}
