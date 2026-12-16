// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface ImportEntryTree extends Tree
{
    IdentifierTree getModuleRequest();
    
    IdentifierTree getImportName();
    
    IdentifierTree getLocalName();
}
