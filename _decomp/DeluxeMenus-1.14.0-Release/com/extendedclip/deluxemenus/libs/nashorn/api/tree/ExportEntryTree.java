// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface ExportEntryTree extends Tree
{
    IdentifierTree getExportName();
    
    IdentifierTree getModuleRequest();
    
    IdentifierTree getImportName();
    
    IdentifierTree getLocalName();
}
