// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.IdentNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.FunctionNode;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Module;

final class ModuleTreeImpl extends TreeImpl implements ModuleTree
{
    private final Module mod;
    private final List<? extends ImportEntryTree> imports;
    private final List<? extends ExportEntryTree> localExports;
    private final List<? extends ExportEntryTree> indirectExports;
    private final List<? extends ExportEntryTree> starExports;
    
    private ModuleTreeImpl(final FunctionNode func, final List<? extends ImportEntryTree> imports, final List<? extends ExportEntryTree> localExports, final List<? extends ExportEntryTree> indirectExports, final List<? extends ExportEntryTree> starExports) {
        super(func);
        assert func.getKind() == FunctionNode.Kind.MODULE : "module function node expected";
        this.mod = func.getModule();
        this.imports = imports;
        this.localExports = localExports;
        this.indirectExports = indirectExports;
        this.starExports = starExports;
    }
    
    static ModuleTreeImpl create(final FunctionNode func) {
        final Module mod = func.getModule();
        return new ModuleTreeImpl(func, ImportEntryTreeImpl.createImportList(mod.getImportEntries()), ExportEntryTreeImpl.createExportList(mod.getLocalExportEntries()), ExportEntryTreeImpl.createExportList(mod.getIndirectExportEntries()), ExportEntryTreeImpl.createExportList(mod.getStarExportEntries()));
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.MODULE;
    }
    
    @Override
    public List<? extends ImportEntryTree> getImportEntries() {
        return this.imports;
    }
    
    @Override
    public List<? extends ExportEntryTree> getLocalExportEntries() {
        return this.localExports;
    }
    
    @Override
    public List<? extends ExportEntryTree> getIndirectExportEntries() {
        return this.indirectExports;
    }
    
    @Override
    public List<? extends ExportEntryTree> getStarExportEntries() {
        return this.starExports;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitModule(this, data);
    }
    
    static IdentifierTree identOrNull(final IdentNode node) {
        return (node != null) ? new IdentifierTreeImpl(node) : null;
    }
}
