// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import java.sql.SQLException;
import java.sql.ResultSet;

public class SequenceNameExtractorImpl extends SequenceInformationExtractorLegacyImpl
{
    public static final SequenceNameExtractorImpl INSTANCE;
    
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
    
    @Override
    protected String sequenceStartValueColumn() {
        return null;
    }
    
    @Override
    protected String sequenceMinValueColumn() {
        return null;
    }
    
    @Override
    protected String sequenceMaxValueColumn() {
        return null;
    }
    
    @Override
    protected String sequenceIncrementColumn() {
        return null;
    }
    
    static {
        INSTANCE = new SequenceNameExtractorImpl();
    }
}
