// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.scan.spi.ScanOptions;

public class StandardScanOptions implements ScanOptions
{
    private final boolean detectClassesInRoot;
    private final boolean detectClassesInNonRoot;
    private final boolean detectHibernateMappingFiles;
    
    public StandardScanOptions() {
        this("hbm,class", false);
    }
    
    public StandardScanOptions(final String explicitDetectionSetting, final boolean persistenceUnitExcludeUnlistedClassesValue) {
        if (explicitDetectionSetting == null) {
            this.detectHibernateMappingFiles = true;
            this.detectClassesInRoot = !persistenceUnitExcludeUnlistedClassesValue;
            this.detectClassesInNonRoot = true;
        }
        else {
            this.detectHibernateMappingFiles = explicitDetectionSetting.contains("hbm");
            this.detectClassesInRoot = explicitDetectionSetting.contains("class");
            this.detectClassesInNonRoot = this.detectClassesInRoot;
        }
    }
    
    @Override
    public boolean canDetectUnlistedClassesInRoot() {
        return this.detectClassesInRoot;
    }
    
    @Override
    public boolean canDetectUnlistedClassesInNonRoot() {
        return this.detectClassesInNonRoot;
    }
    
    @Override
    public boolean canDetectHibernateMappingFiles() {
        return this.detectHibernateMappingFiles;
    }
}
