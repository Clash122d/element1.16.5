// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.parser;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IdentNode;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Module;
import java.util.List;

class ParserContextModuleNode extends ParserContextBaseNode
{
    private final String name;
    private final List<String> requestedModules;
    private final List<Module.ImportEntry> importEntries;
    private final List<Module.ExportEntry> localExportEntries;
    private final List<Module.ExportEntry> indirectExportEntries;
    private final List<Module.ExportEntry> starExportEntries;
    
    ParserContextModuleNode(final String name) {
        this.requestedModules = new ArrayList<String>();
        this.importEntries = new ArrayList<Module.ImportEntry>();
        this.localExportEntries = new ArrayList<Module.ExportEntry>();
        this.indirectExportEntries = new ArrayList<Module.ExportEntry>();
        this.starExportEntries = new ArrayList<Module.ExportEntry>();
        this.name = name;
    }
    
    public String getModuleName() {
        return this.name;
    }
    
    public void addModuleRequest(final IdentNode moduleRequest) {
        this.requestedModules.add(moduleRequest.getName());
    }
    
    public void addImportEntry(final Module.ImportEntry importEntry) {
        this.importEntries.add(importEntry);
    }
    
    public void addLocalExportEntry(final Module.ExportEntry exportEntry) {
        this.localExportEntries.add(exportEntry);
    }
    
    public void addIndirectExportEntry(final Module.ExportEntry exportEntry) {
        this.indirectExportEntries.add(exportEntry);
    }
    
    public void addStarExportEntry(final Module.ExportEntry exportEntry) {
        this.starExportEntries.add(exportEntry);
    }
    
    public Module createModule() {
        return new Module(this.requestedModules, this.importEntries, this.localExportEntries, this.indirectExportEntries, this.starExportEntries);
    }
}
