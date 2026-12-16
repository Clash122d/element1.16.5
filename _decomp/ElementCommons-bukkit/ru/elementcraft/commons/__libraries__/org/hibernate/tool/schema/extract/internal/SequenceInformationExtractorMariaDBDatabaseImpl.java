// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import java.sql.ResultSet;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import java.util.Iterator;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;

public class SequenceInformationExtractorMariaDBDatabaseImpl extends SequenceInformationExtractorLegacyImpl
{
    public static final SequenceInformationExtractorMariaDBDatabaseImpl INSTANCE;
    private static final String SQL_SEQUENCE_QUERY = "SELECT '%1$s' as sequence_name, minimum_value, maximum_value, start_value, increment, cache_size FROM %2$s ";
    private static final String UNION_ALL = "UNION ALL ";
    
    @Override
    public Iterable<SequenceInformation> extractMetadata(final ExtractionContext extractionContext) throws SQLException {
        final String lookupSql = extractionContext.getJdbcEnvironment().getDialect().getQuerySequencesString();
        if (lookupSql == null) {
            return SequenceInformationExtractorNoOpImpl.INSTANCE.extractMetadata(extractionContext);
        }
        final List<String> sequenceNames = extractionContext.getQueryResults(lookupSql, null, resultSet -> {
            final List<String> sequences = new ArrayList<String>();
            while (resultSet.next()) {
                sequences.add(this.resultSetSequenceName(resultSet));
            }
            return sequences;
        });
        if (!sequenceNames.isEmpty()) {
            final StringBuilder sequenceInfoQueryBuilder = new StringBuilder();
            for (final String sequenceName : sequenceNames) {
                if (sequenceInfoQueryBuilder.length() > 0) {
                    sequenceInfoQueryBuilder.append("UNION ALL ");
                }
                sequenceInfoQueryBuilder.append(String.format("SELECT '%1$s' as sequence_name, minimum_value, maximum_value, start_value, increment, cache_size FROM %2$s ", sequenceName, Identifier.toIdentifier(sequenceName)));
            }
            return extractionContext.getQueryResults(sequenceInfoQueryBuilder.toString(), null, resultSet -> {
                final List<SequenceInformation> sequenceInformationList = new ArrayList<SequenceInformation>();
                final IdentifierHelper identifierHelper = extractionContext.getJdbcEnvironment().getIdentifierHelper();
                while (resultSet.next()) {
                    new SequenceInformationImpl(new QualifiedSequenceName(null, null, identifierHelper.toIdentifier(this.resultSetSequenceName(resultSet))), this.resultSetStartValueSize(resultSet), this.resultSetMinValue(resultSet), this.resultSetMaxValue(resultSet), this.resultSetIncrementValue(resultSet));
                    final SequenceInformationImpl sequenceInformationImpl;
                    final SequenceInformation sequenceInformation = sequenceInformationImpl;
                    sequenceInformationList.add(sequenceInformation);
                }
                return sequenceInformationList;
            });
        }
        return (Iterable<SequenceInformation>)Collections.emptyList();
    }
    
    @Override
    protected String resultSetSequenceName(final ResultSet resultSet) throws SQLException {
        return resultSet.getString(1);
    }
    
    @Override
    protected String sequenceCatalogColumn() {
        return null;
    }
    
    @Override
    protected String sequenceSchemaColumn() {
        return null;
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorMariaDBDatabaseImpl();
    }
}
