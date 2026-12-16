// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

public class SequenceInformationExtractorHSQLDBDatabaseImpl extends SequenceInformationExtractorLegacyImpl
{
    public static final SequenceInformationExtractorHSQLDBDatabaseImpl INSTANCE;
    
    @Override
    protected String sequenceStartValueColumn() {
        return "start_with";
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorHSQLDBDatabaseImpl();
    }
}
