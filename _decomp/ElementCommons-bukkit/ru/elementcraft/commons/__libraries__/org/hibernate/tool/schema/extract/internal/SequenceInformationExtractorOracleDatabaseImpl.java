// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import java.sql.SQLException;
import java.sql.ResultSet;

public class SequenceInformationExtractorOracleDatabaseImpl extends SequenceInformationExtractorLegacyImpl
{
    public static final SequenceInformationExtractorOracleDatabaseImpl INSTANCE;
    
    @Override
    protected String sequenceCatalogColumn() {
        return null;
    }
    
    @Override
    protected String sequenceSchemaColumn() {
        return null;
    }
    
    @Override
    protected String sequenceStartValueColumn() {
        return null;
    }
    
    @Override
    protected String sequenceMinValueColumn() {
        return "min_value";
    }
    
    @Override
    protected String sequenceMaxValueColumn() {
        return "max_value";
    }
    
    @Override
    protected Number resultSetIncrementValue(final ResultSet resultSet) throws SQLException {
        return resultSet.getBigDecimal(this.sequenceIncrementColumn());
    }
    
    @Override
    protected Number resultSetMinValue(final ResultSet resultSet) throws SQLException {
        return resultSet.getBigDecimal(this.sequenceMinValueColumn());
    }
    
    @Override
    protected Number resultSetMaxValue(final ResultSet resultSet) throws SQLException {
        return resultSet.getBigDecimal(this.sequenceMaxValueColumn());
    }
    
    @Override
    protected String sequenceIncrementColumn() {
        return "increment_by";
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorOracleDatabaseImpl();
    }
}
