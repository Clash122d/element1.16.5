// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.IdentifierHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ExtractionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformationExtractor;

public class SequenceInformationExtractorLegacyImpl implements SequenceInformationExtractor
{
    public static final SequenceInformationExtractorLegacyImpl INSTANCE;
    
    @Override
    public Iterable<SequenceInformation> extractMetadata(final ExtractionContext extractionContext) throws SQLException {
        final String lookupSql = extractionContext.getJdbcEnvironment().getDialect().getQuerySequencesString();
        if (lookupSql == null) {
            return SequenceInformationExtractorNoOpImpl.INSTANCE.extractMetadata(extractionContext);
        }
        return extractionContext.getQueryResults(lookupSql, null, resultSet -> {
            final IdentifierHelper identifierHelper = extractionContext.getJdbcEnvironment().getIdentifierHelper();
            final ArrayList<SequenceInformation> sequenceInformationList = new ArrayList<SequenceInformation>();
            while (resultSet.next()) {
                new SequenceInformationImpl(new QualifiedSequenceName(identifierHelper.toIdentifier(this.resultSetCatalogName(resultSet)), identifierHelper.toIdentifier(this.resultSetSchemaName(resultSet)), identifierHelper.toIdentifier(this.resultSetSequenceName(resultSet))), this.resultSetStartValueSize(resultSet), this.resultSetMinValue(resultSet), this.resultSetMaxValue(resultSet), this.resultSetIncrementValue(resultSet));
                final SequenceInformationImpl sequenceInformationImpl;
                final Object o;
                ((List<SequenceInformationImpl>)o).add(sequenceInformationImpl);
            }
            return sequenceInformationList;
        });
    }
    
    protected String sequenceNameColumn() {
        return "sequence_name";
    }
    
    protected String sequenceCatalogColumn() {
        return "sequence_catalog";
    }
    
    protected String sequenceSchemaColumn() {
        return "sequence_schema";
    }
    
    protected String sequenceStartValueColumn() {
        return "start_value";
    }
    
    protected String sequenceMinValueColumn() {
        return "minimum_value";
    }
    
    protected String sequenceMaxValueColumn() {
        return "maximum_value";
    }
    
    protected String sequenceIncrementColumn() {
        return "increment";
    }
    
    protected String resultSetSequenceName(final ResultSet resultSet) throws SQLException {
        return resultSet.getString(this.sequenceNameColumn());
    }
    
    protected String resultSetCatalogName(final ResultSet resultSet) throws SQLException {
        final String column = this.sequenceCatalogColumn();
        return (column != null) ? resultSet.getString(column) : null;
    }
    
    protected String resultSetSchemaName(final ResultSet resultSet) throws SQLException {
        final String column = this.sequenceSchemaColumn();
        return (column != null) ? resultSet.getString(column) : null;
    }
    
    protected Number resultSetStartValueSize(final ResultSet resultSet) throws SQLException {
        final String column = this.sequenceStartValueColumn();
        return (column != null) ? Long.valueOf(resultSet.getLong(column)) : null;
    }
    
    protected Number resultSetMinValue(final ResultSet resultSet) throws SQLException {
        final String column = this.sequenceMinValueColumn();
        return (column != null) ? Long.valueOf(resultSet.getLong(column)) : null;
    }
    
    protected Number resultSetMaxValue(final ResultSet resultSet) throws SQLException {
        final String column = this.sequenceMaxValueColumn();
        return (column != null) ? Long.valueOf(resultSet.getLong(column)) : null;
    }
    
    protected Number resultSetIncrementValue(final ResultSet resultSet) throws SQLException {
        final String column = this.sequenceIncrementColumn();
        return (column != null) ? Long.valueOf(resultSet.getLong(column)) : null;
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorLegacyImpl();
    }
}
