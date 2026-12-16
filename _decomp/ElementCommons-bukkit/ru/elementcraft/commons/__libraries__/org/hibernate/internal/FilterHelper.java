// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityNameUse;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.FilterPredicate;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Restrictable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import java.util.regex.Matcher;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Template;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class FilterHelper
{
    private static final Pattern FILTER_PARAMETER_PATTERN;
    private final String[] filterNames;
    private final String[] filterConditions;
    private final boolean[] filterAutoAliasFlags;
    private final Map<String, String>[] filterAliasTableMaps;
    private final List<String>[] parameterNames;
    private final Map<String, String> tableToEntityName;
    
    public FilterHelper(final List<FilterConfiguration> filters, final SessionFactoryImplementor factory) {
        this(filters, null, factory);
    }
    
    public FilterHelper(final List<FilterConfiguration> filters, final Map<String, String> tableToEntityName, final SessionFactoryImplementor factory) {
        int filterCount = filters.size();
        this.filterNames = new String[filterCount];
        this.filterConditions = new String[filterCount];
        this.filterAutoAliasFlags = new boolean[filterCount];
        this.filterAliasTableMaps = new Map[filterCount];
        this.parameterNames = new List[filterCount];
        this.tableToEntityName = tableToEntityName;
        filterCount = 0;
        for (FilterConfiguration filter : filters) {
            final String filterName = StringHelper.safeInterning(filter.getName());
            this.filterNames[filterCount] = filterName;
            this.filterConditions[filterCount] = StringHelper.safeInterning(filter.getCondition());
            this.filterAliasTableMaps[filterCount] = filter.getAliasTableMap(factory);
            this.filterAutoAliasFlags[filterCount] = false;
            if ((this.filterAliasTableMaps[filterCount].isEmpty() || isTableFromPersistentClass(this.filterAliasTableMaps[filterCount])) && filter.useAutoAliasInjection()) {
                final String autoAliasedCondition = Template.renderWhereStringTemplate(filter.getCondition(), "$FILTER_PLACEHOLDER$", factory.getJdbcServices().getDialect(), factory.getTypeConfiguration(), factory.getQueryEngine().getSqmFunctionRegistry());
                this.filterConditions[filterCount] = StringHelper.safeInterning(autoAliasedCondition);
                this.filterAutoAliasFlags[filterCount] = true;
            }
            final Matcher matcher = FilterHelper.FILTER_PARAMETER_PATTERN.matcher(this.filterConditions[filterCount]);
            String copy = this.filterConditions[filterCount];
            final List<String> filterParamNames = new ArrayList<String>();
            this.parameterNames[filterCount] = filterParamNames;
            boolean foundAny = false;
            while (matcher.find()) {
                final String parameterLabel = this.filterConditions[filterCount].substring(matcher.start() + 1, matcher.end());
                filterParamNames.add(parameterLabel);
                copy = copy.replace(":" + parameterLabel, ":" + filterName + "." + parameterLabel);
                foundAny = true;
            }
            if (foundAny) {
                this.filterConditions[filterCount] = StringHelper.safeInterning(copy);
            }
            ++filterCount;
        }
    }
    
    private static boolean isTableFromPersistentClass(final Map<String, String> aliasTableMap) {
        return aliasTableMap.size() == 1 && aliasTableMap.containsKey(null);
    }
    
    public String[] getFilterNames() {
        return this.filterNames;
    }
    
    public boolean isAffectedBy(final Map<String, Filter> enabledFilters) {
        return this.isAffectedBy(enabledFilters, false);
    }
    
    public boolean isAffectedBy(final Map<String, Filter> enabledFilters, final boolean onlyApplyForLoadByKey) {
        for (final String filterName : this.filterNames) {
            final Filter filter = enabledFilters.get(filterName);
            if (filter != null && (!onlyApplyForLoadByKey || filter.isAppliedToLoadByKey())) {
                return true;
            }
        }
        return false;
    }
    
    public static void applyBaseRestrictions(final Consumer<Predicate> predicateConsumer, final Restrictable restrictable, final TableGroup rootTableGroup, final boolean useIdentificationVariable, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationState astCreationState) {
        restrictable.applyBaseRestrictions(predicateConsumer, rootTableGroup, useIdentificationVariable, loadQueryInfluencers.getEnabledFilters(), astCreationState.applyOnlyLoadByKeyFilters(), null, astCreationState);
    }
    
    public void applyEnabledFilters(final Consumer<Predicate> predicateConsumer, final FilterAliasGenerator aliasGenerator, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        final FilterPredicate predicate = this.generateFilterPredicate(aliasGenerator, enabledFilters, onlyApplyLoadByKeyFilters, tableGroup, creationState);
        if (predicate != null) {
            predicateConsumer.accept(predicate);
        }
    }
    
    private FilterPredicate generateFilterPredicate(final FilterAliasGenerator aliasGenerator, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        final FilterPredicate filterPredicate = new FilterPredicate();
        for (int i = 0, max = this.filterNames.length; i < max; ++i) {
            final String filterName = this.filterNames[i];
            final FilterImpl enabledFilter = enabledFilters.get(filterName);
            if (enabledFilter != null && (!onlyApplyLoadByKeyFilters || enabledFilter.isAppliedToLoadByKey())) {
                filterPredicate.applyFragment(this.render(aliasGenerator, i, tableGroup, creationState), enabledFilter, this.parameterNames[i]);
            }
        }
        if (filterPredicate.isEmpty()) {
            return null;
        }
        return filterPredicate;
    }
    
    public String render(final FilterAliasGenerator aliasGenerator, final Map<String, Filter> enabledFilters) {
        final StringBuilder buffer = new StringBuilder();
        this.render(buffer, aliasGenerator, enabledFilters);
        return buffer.toString();
    }
    
    public void render(final StringBuilder buffer, final FilterAliasGenerator aliasGenerator, final Map<String, Filter> enabledFilters) {
        if (CollectionHelper.isEmpty(this.filterNames)) {
            return;
        }
        for (int i = 0, max = this.filterNames.length; i < max; ++i) {
            if (enabledFilters.containsKey(this.filterNames[i])) {
                final String condition = this.filterConditions[i];
                if (StringHelper.isNotEmpty(condition)) {
                    if (buffer.length() > 0) {
                        buffer.append(" and ");
                    }
                    buffer.append(this.render(aliasGenerator, i, null, null));
                }
            }
        }
    }
    
    private String render(final FilterAliasGenerator aliasGenerator, final int filterIndex, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        final Map<String, String> aliasTableMap = this.filterAliasTableMaps[filterIndex];
        String condition = this.filterConditions[filterIndex];
        if (aliasGenerator == null) {
            return StringHelper.replace(condition, "$FILTER_PLACEHOLDER$.", "");
        }
        if (this.filterAutoAliasFlags[filterIndex]) {
            final String tableName = aliasTableMap.get(null);
            final String newCondition = StringHelper.replace(condition, "$FILTER_PLACEHOLDER$", aliasGenerator.getAlias(tableName));
            if (creationState != null && this.tableToEntityName != null && !newCondition.equals(condition)) {
                creationState.registerEntityNameUsage(tableGroup, EntityNameUse.EXPRESSION, this.tableToEntityName.get((tableName == null) ? tableGroup.getPrimaryTableReference().getTableId() : tableName));
            }
            return newCondition;
        }
        if (isTableFromPersistentClass(aliasTableMap)) {
            final String tableName = aliasTableMap.get(null);
            final String newCondition = StringHelper.replace(condition, "{alias}", aliasGenerator.getAlias(tableName));
            if (creationState != null && !newCondition.equals(condition)) {
                creationState.registerEntityNameUsage(tableGroup, EntityNameUse.EXPRESSION, this.tableToEntityName.get((tableName == null) ? tableGroup.getPrimaryTableReference().getTableId() : tableName));
            }
            return newCondition;
        }
        for (Map.Entry<String, String> entry : aliasTableMap.entrySet()) {
            final String tableName2 = entry.getValue();
            final String newCondition2 = StringHelper.replace(condition, "{" + (String)entry.getKey(), aliasGenerator.getAlias(tableName2));
            if (creationState != null && !newCondition2.equals(condition)) {
                creationState.registerEntityNameUsage(tableGroup, EntityNameUse.EXPRESSION, this.tableToEntityName.get(tableName2));
            }
            condition = newCondition2;
        }
        return condition;
    }
    
    static {
        FILTER_PARAMETER_PATTERN = Pattern.compile(":(\\S+)(\\w+)");
    }
}
