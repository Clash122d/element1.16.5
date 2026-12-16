// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

public class SequenceInformationExtractorDerbyDatabaseImpl extends SequenceInformationExtractorLegacyImpl
{
    public static final SequenceInformationExtractorDerbyDatabaseImpl INSTANCE;
    
    @Override
    protected String sequenceNameColumn() {
        return "sequencename";
    }
    
    @Override
    protected String sequenceCatalogColumn() {
        return null;
    }
    
    @Override
    protected String sequenceStartValueColumn() {
        return "startvalue";
    }
    
    @Override
    protected String sequenceMinValueColumn() {
        return "minimumvalue";
    }
    
    @Override
    protected String sequenceMaxValueColumn() {
        return "maximumvalue";
    }
    
    static {
        INSTANCE = new SequenceInformationExtractorDerbyDatabaseImpl();
    }
}
