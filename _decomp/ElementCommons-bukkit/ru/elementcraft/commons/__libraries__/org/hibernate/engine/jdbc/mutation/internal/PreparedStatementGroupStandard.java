// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import java.util.TreeMap;
import java.util.Comparator;
import java.sql.PreparedStatement;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.MutationStatementPreparer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcCoordinator;
import java.util.function.Predicate;
import java.util.function.BiConsumer;
import java.util.Locale;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import java.util.SortedMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;

public class PreparedStatementGroupStandard implements PreparedStatementGroup
{
    private final MutationType mutationType;
    private final MutationTarget<?> mutationTarget;
    private final List<PreparableMutationOperation> jdbcMutations;
    private final SharedSessionContractImplementor session;
    private final SortedMap<String, PreparedStatementDetails> statementMap;
    
    public PreparedStatementGroupStandard(final MutationType mutationType, final MutationTarget<?> mutationTarget, final GeneratedValuesMutationDelegate generatedValuesDelegate, final List<PreparableMutationOperation> jdbcMutations, final SharedSessionContractImplementor session) {
        this.mutationType = mutationType;
        this.mutationTarget = mutationTarget;
        this.jdbcMutations = jdbcMutations;
        this.session = session;
        this.statementMap = createStatementDetailsMap(jdbcMutations, mutationType, generatedValuesDelegate, session);
    }
    
    @Override
    public int getNumberOfStatements() {
        return this.jdbcMutations.size();
    }
    
    @Override
    public int getNumberOfActiveStatements() {
        int count = 0;
        for (final Map.Entry<String, PreparedStatementDetails> entry : this.statementMap.entrySet()) {
            if (entry.getValue().getStatement() != null) {
                ++count;
            }
        }
        return count;
    }
    
    @Override
    public PreparedStatementDetails getSingleStatementDetails() {
        throw new IllegalStateException(String.format(Locale.ROOT, "Statement group contained more than one statement - %s : %s", this.mutationType.name(), this.mutationTarget.getNavigableRole().getFullPath()));
    }
    
    @Override
    public void forEachStatement(final BiConsumer<String, PreparedStatementDetails> action) {
        this.statementMap.forEach(action);
    }
    
    @Override
    public PreparedStatementDetails getPreparedStatementDetails(final String tableName) {
        return this.statementMap.get(tableName);
    }
    
    @Override
    public PreparedStatementDetails resolvePreparedStatementDetails(final String tableName) {
        return this.statementMap.get(tableName);
    }
    
    @Override
    public boolean hasMatching(final Predicate<PreparedStatementDetails> filter) {
        for (final Map.Entry<String, PreparedStatementDetails> entry : this.statementMap.entrySet()) {
            if (filter.test(entry.getValue())) {
                return true;
            }
        }
        return false;
    }
    
    private static PreparedStatementDetails createPreparedStatementDetails(final PreparableMutationOperation jdbcMutation, final GeneratedValuesMutationDelegate generatedValuesDelegate, final SharedSessionContractImplementor session) {
        final JdbcCoordinator jdbcCoordinator = session.getJdbcCoordinator();
        final MutationStatementPreparer statementPreparer = jdbcCoordinator.getMutationStatementPreparer();
        final TableMapping tableDetails = jdbcMutation.getTableDetails();
        Supplier<PreparedStatement> jdbcStatementCreator;
        if (tableDetails.isIdentifierTable() && generatedValuesDelegate != null) {
            jdbcStatementCreator = (() -> generatedValuesDelegate.prepareStatement(jdbcMutation.getSqlString(), session));
        }
        else {
            jdbcStatementCreator = (() -> statementPreparer.prepareStatement(jdbcMutation.getSqlString(), jdbcMutation.isCallable()));
        }
        return new PreparedStatementDetailsStandard(jdbcMutation, jdbcMutation.getSqlString(), jdbcStatementCreator, jdbcMutation.getExpectation(), session.getJdbcServices());
    }
    
    @Override
    public void release() {
        this.statementMap.forEach((tableName, statementDetails) -> statementDetails.releaseStatement(this.session));
    }
    
    private static SortedMap<String, PreparedStatementDetails> createStatementDetailsMap(final List<PreparableMutationOperation> jdbcMutations, final MutationType mutationType, final GeneratedValuesMutationDelegate generatedValuesDelegate, final SharedSessionContractImplementor session) {
        Comparator<String> comparator;
        if (mutationType == MutationType.DELETE) {
            comparator = Comparator.comparingInt(tableName -> {
                final TableMapping tableMapping = locateTableMapping(jdbcMutations, tableName);
                if (tableMapping == null) {
                    return -1;
                }
                else {
                    return jdbcMutations.size() - tableMapping.getRelativePosition();
                }
            });
        }
        else {
            comparator = Comparator.comparingInt(tableName -> {
                final TableMapping tableMapping2 = locateTableMapping(jdbcMutations, tableName);
                if (tableMapping2 == null) {
                    return -1;
                }
                else {
                    return tableMapping2.getRelativePosition();
                }
            });
        }
        final TreeMap<String, PreparedStatementDetails> map = new TreeMap<String, PreparedStatementDetails>(comparator);
        for (final PreparableMutationOperation jdbcMutation : jdbcMutations) {
            map.put(jdbcMutation.getTableDetails().getTableName(), createPreparedStatementDetails(jdbcMutation, generatedValuesDelegate, session));
        }
        return map;
    }
    
    private static TableMapping locateTableMapping(final List<PreparableMutationOperation> jdbcMutations, final String name) {
        for (final PreparableMutationOperation jdbcMutation : jdbcMutations) {
            final TableMapping tableMapping = jdbcMutation.getTableDetails();
            if (tableMapping.getTableName().equals(name)) {
                return tableMapping;
            }
        }
        return null;
    }
}
