// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Module;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;

final class ExportEntryTreeImpl extends TreeImpl implements ExportEntryTree
{
    private final long startPos;
    private final long endPos;
    private final IdentifierTree exportName;
    private final IdentifierTree moduleRequest;
    private final IdentifierTree importName;
    private final IdentifierTree localName;
    
    private ExportEntryTreeImpl(final long startPos, final long endPos, final IdentifierTree exportName, final IdentifierTree moduleRequest, final IdentifierTree importName, final IdentifierTree localName) {
        super(null);
        this.startPos = startPos;
        this.endPos = endPos;
        this.exportName = exportName;
        this.moduleRequest = moduleRequest;
        this.importName = importName;
        this.localName = localName;
    }
    
    private static ExportEntryTreeImpl createExportEntry(final Module.ExportEntry entry) {
        return new ExportEntryTreeImpl(entry.getStartPosition(), entry.getEndPosition(), ModuleTreeImpl.identOrNull(entry.getExportName()), ModuleTreeImpl.identOrNull(entry.getModuleRequest()), ModuleTreeImpl.identOrNull(entry.getImportName()), ModuleTreeImpl.identOrNull(entry.getLocalName()));
    }
    
    static List<ExportEntryTreeImpl> createExportList(final List<Module.ExportEntry> exportList) {
        return exportList.stream().map((Function<? super Object, ?>)ExportEntryTreeImpl::createExportEntry).collect((Collector<? super Object, ?, List<ExportEntryTreeImpl>>)Collectors.toList());
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.EXPORT_ENTRY;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitExportEntry(this, data);
    }
    
    @Override
    public long getStartPosition() {
        return this.startPos;
    }
    
    @Override
    public long getEndPosition() {
        return this.endPos;
    }
    
    @Override
    public IdentifierTree getExportName() {
        return this.exportName;
    }
    
    @Override
    public IdentifierTree getModuleRequest() {
        return this.moduleRequest;
    }
    
    @Override
    public IdentifierTree getImportName() {
        return this.importName;
    }
    
    @Override
    public IdentifierTree getLocalName() {
        return this.localName;
    }
}
