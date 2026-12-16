// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

public class FunctionalDependencyAnalysisSupportImpl implements FunctionalDependencyAnalysisSupport
{
    private final boolean supportsAnalysis;
    private final boolean supportsTableGroups;
    private final boolean supportsConstants;
    public static final FunctionalDependencyAnalysisSupportImpl NONE;
    public static final FunctionalDependencyAnalysisSupportImpl TABLE_REFERENCE;
    public static final FunctionalDependencyAnalysisSupportImpl TABLE_GROUP;
    public static final FunctionalDependencyAnalysisSupportImpl TABLE_GROUP_AND_CONSTANTS;
    
    public FunctionalDependencyAnalysisSupportImpl(final boolean supportsAnalysis, final boolean supportsTableGroups, final boolean supportsConstants) {
        this.supportsAnalysis = supportsAnalysis;
        this.supportsTableGroups = supportsTableGroups;
        this.supportsConstants = supportsConstants;
    }
    
    @Override
    public boolean supportsAnalysis() {
        return this.supportsAnalysis;
    }
    
    @Override
    public boolean supportsTableGroups() {
        return this.supportsTableGroups;
    }
    
    @Override
    public boolean supportsConstants() {
        return this.supportsConstants;
    }
    
    static {
        NONE = new FunctionalDependencyAnalysisSupportImpl(false, false, false);
        TABLE_REFERENCE = new FunctionalDependencyAnalysisSupportImpl(true, false, false);
        TABLE_GROUP = new FunctionalDependencyAnalysisSupportImpl(true, true, false);
        TABLE_GROUP_AND_CONSTANTS = new FunctionalDependencyAnalysisSupportImpl(true, true, true);
    }
}
