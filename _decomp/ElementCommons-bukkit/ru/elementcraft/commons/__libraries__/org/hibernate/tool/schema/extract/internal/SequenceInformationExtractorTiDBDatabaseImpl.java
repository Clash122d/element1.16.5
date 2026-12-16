// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import java.sql.SQLException;
import java.util.Iterator;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;

public class SequenceInformationExtractorTiDBDatabaseImpl extends SequenceInformationExtractorLegacyImpl
{
    public static final SequenceInformationExtractorTiDBDatabaseImpl INSTANCE;
    private static final String SQL_SEQUENCE_QUERY = "SELECT '%1$s' AS sequence_name, MIN_VALUE AS minimum_value, MAX_VALUE AS maximum_value, START AS start_value, INCREMENT AS increment FROM information_schema.sequences WHERE sequence_name = '%1$s' AND sequence_schema = database()";
    private static final String UNION_ALL = "UNION ALL ";
    
    @Override
    public Iterable<SequenceInformation> extractMetadata(final ExtractionContext extractionContext) throws SQLException {
        final String lookupSql = extractionContext.getJdbcEnvironment().getDialect().getQuerySequencesString();
        if (lookupSql == null) {
            return SequenceInformationExtractorNoOpImpl.INSTANCE.extractMetadata(extractionContext);
        }
        final IdentifierHelper identifierHelper = extractionContext.getJdbcEnvironment().getIdentifierHelper();
        final List<SequenceInformation> sequenceInformationList = new ArrayList<SequenceInformation>();
        final List<String> sequenceNames = new ArrayList<String>();
        try (final Statement statement = extractionContext.getJdbcConnection().createStatement();
             final ResultSet resultSet = statement.executeQuery(lookupSql)) {
            while (resultSet.next()) {
                sequenceNames.add(this.resultSetSequenceName(resultSet));
            }
        }
        if (!sequenceNames.isEmpty()) {
            final StringBuilder sequenceInfoQueryBuilder = new StringBuilder();
            for (final String sequenceName : sequenceNames) {
                if (sequenceInfoQueryBuilder.length() > 0) {
                    sequenceInfoQueryBuilder.append("UNION ALL ");
                }
                sequenceInfoQueryBuilder.append(String.format("SELECT '%1$s' AS sequence_name, MIN_VALUE AS minimum_value, MAX_VALUE AS maximum_value, START AS start_value, INCREMENT AS increment FROM information_schema.sequences WHERE sequence_name = '%1$s' AND sequence_schema = database()", sequenceName));
            }
            try (final Statement statement2 = extractionContext.getJdbcConnection().createStatement();
                 final ResultSet resultSet2 = statement2.executeQuery(sequenceInfoQueryBuilder.toString())) {
                while (resultSet2.next()) {
                    final SequenceInformation sequenceInformation = new SequenceInformationImpl(new QualifiedSequenceName(null, null, identifierHelper.toIdentifier(this.resultSetSequenceName(resultSet2))), this.resultSetStartValueSize(resultSet2), this.resultSetMinValue(resultSet2), this.resultSetMaxValue(resultSet2), this.resultSetIncrementValue(resultSet2));
                    sequenceInformationList.add(sequenceInformation);
                }
            }
        }
        return sequenceInformationList;
    }
    
    @Override
    protected String sequenceNameColumn() {
        return "sequence_name";
    }
    
    @Override
    protected String sequenceIncrementColumn() {
        return "increment";
    }
    
    @Override
    protected String resultSetSequenceName(final ResultSet resultSet) throws SQLException {
        return resultSet.getString(this.sequenceNameColumn());
    }
    
    @Override
    protected Number resultSetIncrementValue(final ResultSet resultSet) throws SQLException {
        final String column = this.sequenceIncrementColumn();
        return (column != null) ? Long.valueOf(resultSet.getLong(column)) : null;
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorTiDBDatabaseImpl();
    }
}
