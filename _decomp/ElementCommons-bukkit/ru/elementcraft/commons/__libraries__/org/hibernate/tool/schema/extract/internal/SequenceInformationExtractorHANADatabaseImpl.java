// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

public class SequenceInformationExtractorHANADatabaseImpl extends SequenceInformationExtractorLegacyImpl
{
    public static final SequenceInformationExtractorHANADatabaseImpl INSTANCE;
    
    @Override
    protected String sequenceCatalogColumn() {
        return null;
    }
    
    @Override
    protected String sequenceSchemaColumn() {
        return "schema_name";
    }
    
    @Override
    protected String sequenceStartValueColumn() {
        return "start_number";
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
    protected String sequenceIncrementColumn() {
        return "increment_by";
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorHANADatabaseImpl();
    }
}
