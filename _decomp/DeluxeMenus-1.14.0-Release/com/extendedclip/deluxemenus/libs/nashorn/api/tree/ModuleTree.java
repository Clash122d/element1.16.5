// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.List;

public interface ModuleTree extends Tree
{
    List<? extends ImportEntryTree> getImportEntries();
    
    List<? extends ExportEntryTree> getLocalExportEntries();
    
    List<? extends ExportEntryTree> getIndirectExportEntries();
    
    List<? extends ExportEntryTree> getStarExportEntries();
}
