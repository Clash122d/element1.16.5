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

final class ImportEntryTreeImpl extends TreeImpl implements ImportEntryTree
{
    private final long startPos;
    private final long endPos;
    private final IdentifierTree moduleRequest;
    private final IdentifierTree importName;
    private final IdentifierTree localName;
    
    private ImportEntryTreeImpl(final long startPos, final long endPos, final IdentifierTree moduleRequest, final IdentifierTree importName, final IdentifierTree localName) {
        super(null);
        this.startPos = startPos;
        this.endPos = endPos;
        this.moduleRequest = moduleRequest;
        this.importName = importName;
        this.localName = localName;
    }
    
    private static ImportEntryTreeImpl createImportEntry(final Module.ImportEntry entry) {
        return new ImportEntryTreeImpl(entry.getStartPosition(), entry.getEndPosition(), ModuleTreeImpl.identOrNull(entry.getModuleRequest()), ModuleTreeImpl.identOrNull(entry.getImportName()), ModuleTreeImpl.identOrNull(entry.getLocalName()));
    }
    
    static List<ImportEntryTreeImpl> createImportList(final List<Module.ImportEntry> importList) {
        return importList.stream().map((Function<? super Object, ?>)ImportEntryTreeImpl::createImportEntry).collect((Collector<? super Object, ?, List<ImportEntryTreeImpl>>)Collectors.toList());
    }
    
    @Override
    public Tree.Kind getKind() {
        return Tree.Kind.IMPORT_ENTRY;
    }
    
    @Override
    public <R, D> R accept(final TreeVisitor<R, D> visitor, final D data) {
        return visitor.visitImportEntry(this, data);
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
