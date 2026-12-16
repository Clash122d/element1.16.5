// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.convertors;

import lombok.Generated;

public class ConvertorResult
{
    private int successCount;
    private int skippedCount;
    private int failedCount;
    
    public ConvertorResult() {
        this(0, 0, 0);
    }
    
    public ConvertorResult(final int successCount, final int skippedCount, final int failedCount) {
        this.successCount = successCount;
        this.skippedCount = skippedCount;
        this.failedCount = failedCount;
    }
    
    public static ConvertorResult createFailed() {
        return new ConvertorResult();
    }
    
    public int getTotalCount() {
        return this.successCount + this.skippedCount + this.failedCount;
    }
    
    public void addSuccess() {
        ++this.successCount;
    }
    
    public void addSkipped() {
        ++this.skippedCount;
    }
    
    public void addFailed() {
        ++this.failedCount;
    }
    
    @Generated
    public int getSuccessCount() {
        return this.successCount;
    }
    
    @Generated
    public int getSkippedCount() {
        return this.skippedCount;
    }
    
    @Generated
    public int getFailedCount() {
        return this.failedCount;
    }
}
