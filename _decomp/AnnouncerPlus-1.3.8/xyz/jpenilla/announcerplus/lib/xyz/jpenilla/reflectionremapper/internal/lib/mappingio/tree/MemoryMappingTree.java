// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree;

import java.util.Objects;
import java.util.IdentityHashMap;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import java.util.Arrays;
import java.io.IOException;
import java.util.Set;
import java.util.Deque;
import java.util.HashSet;
import java.util.ArrayDeque;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.List;

public final class MemoryMappingTree implements VisitableMappingTree
{
    private boolean indexByDstNames;
    private String srcNamespace;
    private List<String> dstNamespaces;
    private final List<MappingTree.MetadataEntry> metadata;
    private final Map<String, ClassEntry> classesBySrcName;
    private Map<String, ClassEntry>[] classesByDstNames;
    private HierarchyInfoProvider<?> hierarchyInfo;
    private int srcNsMap;
    private int[] dstNameMap;
    private Entry<?> currentEntry;
    private ClassEntry currentClass;
    private MethodEntry currentMethod;
    private Map<GlobalMemberKey, MemberEntry<?>> pendingMembers;
    
    public MemoryMappingTree() {
        this(false);
    }
    
    public MemoryMappingTree(final boolean indexByDstNames) {
        this.dstNamespaces = Collections.emptyList();
        this.metadata = new ArrayList<MappingTree.MetadataEntry>();
        this.classesBySrcName = new LinkedHashMap<String, ClassEntry>();
        this.indexByDstNames = indexByDstNames;
    }
    
    public MemoryMappingTree(final MappingTree src) {
        this.dstNamespaces = Collections.emptyList();
        this.metadata = new ArrayList<MappingTree.MetadataEntry>();
        this.classesBySrcName = new LinkedHashMap<String, ClassEntry>();
        if (src instanceof MemoryMappingTree) {
            this.indexByDstNames = ((MemoryMappingTree)src).indexByDstNames;
        }
        this.setSrcNamespace(src.getSrcNamespace());
        this.setDstNamespaces(src.getDstNamespaces());
        for (final MappingTree.MetadataEntry entry : src.getMetadata()) {
            this.addMetadata(entry);
        }
        for (final MappingTree.ClassMapping cls : src.getClasses()) {
            this.addClass(cls);
        }
    }
    
    public void setIndexByDstNames(final boolean indexByDstNames) {
        if (indexByDstNames == this.indexByDstNames) {
            return;
        }
        if (!indexByDstNames) {
            this.classesByDstNames = null;
        }
        else if (this.dstNamespaces != null) {
            this.initClassesByDstNames();
        }
        this.indexByDstNames = indexByDstNames;
    }
    
    private void initClassesByDstNames() {
        this.classesByDstNames = new Map[this.dstNamespaces.size()];
        for (int i = 0; i < this.classesByDstNames.length; ++i) {
            this.classesByDstNames[i] = new HashMap<String, ClassEntry>(this.classesBySrcName.size());
        }
        for (final ClassEntry cls : this.classesBySrcName.values()) {
            for (int j = 0; j < cls.dstNames.length; ++j) {
                final String dstName = cls.dstNames[j];
                if (dstName != null) {
                    this.classesByDstNames[j].put(dstName, cls);
                }
            }
        }
    }
    
    @ApiStatus.Experimental
    public void setHierarchyInfoProvider(@Nullable final HierarchyInfoProvider<?> provider) {
        this.hierarchyInfo = provider;
        if (provider != null) {
            this.propagateNames(provider);
        }
    }
    
    @Nullable
    @Override
    public String getSrcNamespace() {
        return this.srcNamespace;
    }
    
    @Nullable
    @Override
    public String setSrcNamespace(final String namespace) {
        final String ret = this.srcNamespace;
        this.srcNamespace = namespace;
        return ret;
    }
    
    @Override
    public List<String> getDstNamespaces() {
        return this.dstNamespaces;
    }
    
    @Override
    public List<String> setDstNamespaces(final List<String> namespaces) {
        if (!this.classesBySrcName.isEmpty()) {
            final int newSize = namespaces.size();
            final int[] nameMap = new int[newSize];
            for (int i = 0; i < newSize; ++i) {
                final String newNs = namespaces.get(i);
                if (newNs.equals(this.srcNamespace)) {
                    throw new IllegalArgumentException("can't use the same namespace for src and dst");
                }
                final int oldNsIdx = this.dstNamespaces.indexOf(newNs);
                nameMap[i] = oldNsIdx;
            }
            boolean useResize = true;
            for (int j = 0; j < newSize; ++j) {
                final int src = nameMap[j];
                if (src != j && (src >= 0 || j >= this.dstNamespaces.size())) {
                    useResize = false;
                    break;
                }
            }
            if (useResize) {
                this.resizeDstNames(newSize);
            }
            else {
                this.updateDstNames(nameMap);
            }
        }
        final List<String> ret = this.dstNamespaces;
        this.dstNamespaces = namespaces;
        if (this.indexByDstNames) {
            this.initClassesByDstNames();
        }
        return ret;
    }
    
    private void resizeDstNames(final int newSize) {
        for (final ClassEntry cls : this.classesBySrcName.values()) {
            cls.resizeDstNames(newSize);
            for (final FieldEntry field : cls.getFields()) {
                field.resizeDstNames(newSize);
            }
            for (final MethodEntry method : cls.getMethods()) {
                method.resizeDstNames(newSize);
                for (final MethodArgEntry arg : method.getArgs()) {
                    arg.resizeDstNames(newSize);
                }
                for (final MethodVarEntry var : method.getVars()) {
                    var.resizeDstNames(newSize);
                }
            }
        }
    }
    
    private void updateDstNames(final int[] nameMap) {
        for (final ClassEntry cls : this.classesBySrcName.values()) {
            cls.updateDstNames(nameMap);
            for (final FieldEntry field : cls.getFields()) {
                field.updateDstNames(nameMap);
            }
            for (final MethodEntry method : cls.getMethods()) {
                method.updateDstNames(nameMap);
                for (final MethodArgEntry arg : method.getArgs()) {
                    arg.updateDstNames(nameMap);
                }
                for (final MethodVarEntry var : method.getVars()) {
                    var.updateDstNames(nameMap);
                }
            }
        }
    }
    
    @Override
    public List<? extends MappingTree.MetadataEntry> getMetadata() {
        return this.metadata;
    }
    
    @Override
    public List<? extends MappingTree.MetadataEntry> getMetadata(final String key) {
        return Collections.unmodifiableList((List<? extends MappingTree.MetadataEntry>)this.metadata.stream().filter(entry -> entry.getKey().equals(key)).collect((Collector<? super Object, ?, List<? extends T>>)Collectors.toList()));
    }
    
    @Override
    public void addMetadata(final MappingTree.MetadataEntry entry) {
        this.metadata.add(entry);
    }
    
    @Override
    public boolean removeMetadata(final String key) {
        return this.metadata.removeIf(entry -> entry.getKey().equals(key));
    }
    
    @Override
    public Collection<? extends MappingTree.ClassMapping> getClasses() {
        return this.classesBySrcName.values();
    }
    
    @Nullable
    @Override
    public MappingTree.ClassMapping getClass(final String srcName) {
        return this.classesBySrcName.get(srcName);
    }
    
    @Nullable
    @Override
    public MappingTree.ClassMapping getClass(final String name, final int namespace) {
        if (namespace < 0 || !this.indexByDstNames) {
            return super.getClass(name, namespace);
        }
        return this.classesByDstNames[namespace].get(name);
    }
    
    @Override
    public MappingTree.ClassMapping addClass(final MappingTree.ClassMapping cls) {
        ClassEntry entry = (ClassEntry)((cls instanceof ClassEntry && cls.getTree() == this) ? cls : new ClassEntry(this, cls, this.getSrcNsEquivalent(cls)));
        final ClassEntry ret = this.classesBySrcName.putIfAbsent(cls.getSrcName(), entry);
        if (ret != null) {
            ret.copyFrom(entry, false);
            entry = ret;
        }
        if (this.indexByDstNames) {
            for (int i = 0; i < entry.dstNames.length; ++i) {
                final String dstName = entry.dstNames[i];
                if (dstName != null) {
                    this.classesByDstNames[i].put(dstName, entry);
                }
            }
        }
        return entry;
    }
    
    private int getSrcNsEquivalent(final MappingTree.ElementMapping mapping) {
        final int ret = mapping.getTree().getNamespaceId(this.srcNamespace);
        if (ret == -2) {
            throw new UnsupportedOperationException("can't find source namespace in referenced mapping tree");
        }
        return ret;
    }
    
    @Nullable
    @Override
    public MappingTree.ClassMapping removeClass(final String srcName) {
        final ClassEntry ret = this.classesBySrcName.remove(srcName);
        if (ret != null && this.indexByDstNames) {
            for (int i = 0; i < ret.dstNames.length; ++i) {
                final String dstName = ret.dstNames[i];
                if (dstName != null) {
                    this.classesByDstNames[i].remove(dstName);
                }
            }
        }
        return ret;
    }
    
    @Override
    public void accept(final MappingVisitor visitor, final VisitOrder order) throws IOException {
        do {
            if (visitor.visitHeader()) {
                visitor.visitNamespaces(this.srcNamespace, this.dstNamespaces);
                Collection<MappingTree.MetadataEntry> metadataToVisit = this.metadata;
                if (visitor.getFlags().contains(MappingFlag.NEEDS_METADATA_UNIQUENESS)) {
                    final Deque<MappingTree.MetadataEntry> uniqueMetadata = new ArrayDeque<MappingTree.MetadataEntry>();
                    final Set<String> addedKeys = new HashSet<String>();
                    for (int i = this.metadata.size() - 1; i >= 0; --i) {
                        final MappingTree.MetadataEntry entry = this.metadata.get(i);
                        if (!addedKeys.contains(entry.getKey())) {
                            addedKeys.add(entry.getKey());
                            uniqueMetadata.addFirst(entry);
                        }
                    }
                    metadataToVisit = uniqueMetadata;
                }
                for (final MappingTree.MetadataEntry entry2 : metadataToVisit) {
                    visitor.visitMetadata(entry2.getKey(), entry2.getValue());
                }
            }
            if (visitor.visitContent()) {
                final Set<MappingFlag> flags = visitor.getFlags();
                final boolean supplyFieldDstDescs = flags.contains(MappingFlag.NEEDS_DST_FIELD_DESC);
                final boolean supplyMethodDstDescs = flags.contains(MappingFlag.NEEDS_DST_METHOD_DESC);
                for (final ClassEntry cls : order.sortClasses(this.classesBySrcName.values())) {
                    cls.accept(visitor, order, supplyFieldDstDescs, supplyMethodDstDescs);
                }
            }
        } while (!visitor.visitEnd());
    }
    
    @Override
    public void reset() {
        this.currentEntry = null;
        this.currentClass = null;
        this.currentMethod = null;
    }
    
    @Override
    public void visitNamespaces(final String srcNamespace, final List<String> dstNamespaces) {
        this.srcNsMap = -1;
        this.dstNameMap = new int[dstNamespaces.size()];
        if (this.srcNamespace != null) {
            if (!srcNamespace.equals(this.srcNamespace)) {
                this.srcNsMap = this.dstNamespaces.indexOf(srcNamespace);
                if (this.srcNsMap < 0) {
                    throw new UnsupportedOperationException("can't merge with disassociated src namespace");
                }
            }
            int newDstNamespaces = 0;
            for (int i = 0; i < this.dstNameMap.length; ++i) {
                final String dstNs = dstNamespaces.get(i);
                int idx;
                if (dstNs.equals(srcNamespace)) {
                    idx = -1;
                }
                else {
                    idx = this.dstNamespaces.indexOf(dstNs);
                    if (idx < 0) {
                        if (dstNs.equals(this.srcNamespace)) {
                            throw new UnsupportedOperationException("can't merge with existing src namespace in new dst namespaces");
                        }
                        if (newDstNamespaces == 0) {
                            this.dstNamespaces = new ArrayList<String>(this.dstNamespaces);
                        }
                        idx = this.dstNamespaces.size();
                        this.dstNamespaces.add(dstNs);
                        ++newDstNamespaces;
                    }
                }
                this.dstNameMap[i] = idx;
            }
            if (newDstNamespaces > 0) {
                final int newSize = this.dstNamespaces.size();
                this.resizeDstNames(newSize);
                if (this.indexByDstNames) {
                    this.classesByDstNames = Arrays.copyOf(this.classesByDstNames, newSize);
                    for (int j = newSize - newDstNamespaces; j < this.classesByDstNames.length; ++j) {
                        this.classesByDstNames[j] = new HashMap<String, ClassEntry>(this.classesBySrcName.size());
                    }
                }
            }
        }
        else {
            this.srcNamespace = srcNamespace;
            this.dstNamespaces = dstNamespaces;
            for (int k = 0; k < this.dstNameMap.length; ++k) {
                this.dstNameMap[k] = (dstNamespaces.get(k).equals(srcNamespace) ? -1 : k);
            }
            if (this.indexByDstNames) {
                this.initClassesByDstNames();
            }
        }
    }
    
    @Override
    public void visitMetadata(final String key, @Nullable final String value) {
        final MetadataEntryImpl entry = new MetadataEntryImpl(key, value);
        this.addMetadata(entry);
    }
    
    @Override
    public boolean visitClass(final String srcName) {
        this.currentMethod = null;
        ClassEntry cls = (ClassEntry)this.getClass(srcName, this.srcNsMap);
        if (cls == null) {
            if (this.srcNsMap >= 0) {
                cls = new ClassEntry(this, null);
                cls.setDstName(srcName, this.srcNsMap);
            }
            else {
                cls = new ClassEntry(this, srcName);
                this.classesBySrcName.put(srcName, cls);
            }
        }
        final ClassEntry classEntry = cls;
        this.currentClass = classEntry;
        this.currentEntry = classEntry;
        return true;
    }
    
    @Override
    public boolean visitField(final String srcName, @Nullable final String srcDesc) {
        if (this.currentClass == null) {
            throw new UnsupportedOperationException("Tried to visit field before owning class");
        }
        this.currentMethod = null;
        FieldEntry field = this.currentClass.getField(srcName, srcDesc, this.srcNsMap);
        if (field == null) {
            if (this.srcNsMap >= 0) {
                field = (FieldEntry)this.queuePendingMember(srcName, srcDesc, true);
            }
            else {
                field = new FieldEntry(this.currentClass, srcName, srcDesc);
                field = this.currentClass.addField(field);
            }
        }
        else if (srcDesc != null && field.srcDesc == null) {
            field.setSrcDesc(this.mapDesc(srcDesc, this.srcNsMap, -1));
        }
        this.currentEntry = field;
        return true;
    }
    
    @Override
    public boolean visitMethod(final String srcName, @Nullable final String srcDesc) {
        if (this.currentClass == null) {
            throw new UnsupportedOperationException("Tried to visit method before owning class");
        }
        MethodEntry method = this.currentClass.getMethod(srcName, srcDesc, this.srcNsMap);
        if (method == null) {
            if (this.srcNsMap >= 0) {
                method = (MethodEntry)this.queuePendingMember(srcName, srcDesc, false);
            }
            else {
                method = new MethodEntry(this.currentClass, srcName, srcDesc);
                method = this.currentClass.addMethod(method);
            }
        }
        else if (srcDesc != null && (method.srcDesc == null || (method.srcDesc.endsWith(")") && !srcDesc.endsWith(")")))) {
            method.setSrcDesc(this.mapDesc(srcDesc, this.srcNsMap, -1));
        }
        final MethodEntry methodEntry = method;
        this.currentMethod = methodEntry;
        this.currentEntry = methodEntry;
        return true;
    }
    
    private MemberEntry<?> queuePendingMember(final String name, @Nullable final String desc, final boolean isField) {
        if (this.pendingMembers == null) {
            this.pendingMembers = new HashMap<GlobalMemberKey, MemberEntry<?>>();
        }
        final GlobalMemberKey key = new GlobalMemberKey(this.currentClass, name, desc, isField);
        MemberEntry<?> member = this.pendingMembers.get(key);
        if (member == null) {
            if (isField) {
                member = new FieldEntry(this.currentClass, null, desc);
            }
            else {
                member = new MethodEntry(this.currentClass, null, desc);
            }
            this.pendingMembers.put(key, member);
        }
        if (this.srcNsMap >= 0) {
            member.setDstName(name, this.srcNsMap);
        }
        return member;
    }
    
    private void addPendingMember(final MemberEntry<?> member) {
        final String name = member.getName(this.srcNsMap);
        if (name == null) {
            return;
        }
        final String desc = member.getDesc(this.srcNsMap);
        if (member.getKind() == MappedElementKind.FIELD) {
            final FieldEntry field = member.getOwner().getField(name, desc);
            if (field == null) {
                member.srcName = name;
                member.setSrcDesc(desc);
            }
            else {
                field.copyFrom((FieldEntry)member, false);
            }
        }
        else {
            final MethodEntry method = member.getOwner().getMethod(name, desc);
            if (method == null) {
                member.srcName = name;
                member.setSrcDesc(desc);
            }
            else {
                method.copyFrom((MethodEntry)member, false);
            }
        }
    }
    
    @Override
    public boolean visitMethodArg(final int argPosition, final int lvIndex, @Nullable final String srcName) {
        if (this.currentMethod == null) {
            throw new UnsupportedOperationException("Tried to visit method argument before owning method");
        }
        MethodArgEntry arg = this.currentMethod.getArg(argPosition, lvIndex, srcName);
        if (arg == null) {
            arg = new MethodArgEntry(this.currentMethod, argPosition, lvIndex, srcName);
            arg = this.currentMethod.addArg(arg);
        }
        else {
            if (argPosition >= 0 && arg.argPosition < 0) {
                arg.setArgPosition(argPosition);
            }
            if (lvIndex >= 0 && arg.lvIndex < 0) {
                arg.setLvIndex(lvIndex);
            }
            if (srcName != null) {
                assert !srcName.isEmpty();
                arg.setSrcName(srcName);
            }
        }
        this.currentEntry = arg;
        return true;
    }
    
    @Override
    public boolean visitMethodVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) {
        if (this.currentMethod == null) {
            throw new UnsupportedOperationException("Tried to visit method variable before owning method");
        }
        MethodVarEntry var = this.currentMethod.getVar(lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName);
        if (var == null) {
            var = new MethodVarEntry(this.currentMethod, lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName);
            var = this.currentMethod.addVar(var);
        }
        else {
            if (lvtRowIndex >= 0 && var.lvtRowIndex < 0) {
                var.setLvtRowIndex(lvtRowIndex);
            }
            if (lvIndex >= 0 && startOpIdx >= 0 && (var.lvIndex < 0 || var.startOpIdx < 0)) {
                var.setLvIndex(lvIndex, startOpIdx, endOpIdx);
            }
            if (srcName != null) {
                assert !srcName.isEmpty();
                var.setSrcName(srcName);
            }
        }
        this.currentEntry = var;
        return true;
    }
    
    @Override
    public boolean visitEnd() {
        this.currentEntry = null;
        this.currentClass = null;
        this.currentMethod = null;
        if (this.pendingMembers != null) {
            for (final MemberEntry<?> member : this.pendingMembers.values()) {
                this.addPendingMember(member);
            }
            this.pendingMembers = null;
        }
        if (this.hierarchyInfo != null) {
            this.propagateNames(this.hierarchyInfo);
        }
        return true;
    }
    
    private <T> void propagateNames(final HierarchyInfoProvider<T> provider) {
        final int nsId = this.getNamespaceId(provider.getNamespace());
        if (nsId == -2) {
            return;
        }
        final Set<MethodEntry> processed = Collections.newSetFromMap(new IdentityHashMap<MethodEntry, Boolean>());
        for (final ClassEntry cls : this.classesBySrcName.values()) {
            for (final MethodEntry method : cls.getMethods()) {
                final String name = method.getName(nsId);
                if (name != null) {
                    if (name.startsWith("<")) {
                        continue;
                    }
                    if (!processed.add(method)) {
                        continue;
                    }
                    final T hierarchy = provider.getMethodHierarchy(method);
                    if (provider.getHierarchySize(hierarchy) <= 1) {
                        continue;
                    }
                    final Collection<? extends MappingTree.MethodMapping> hierarchyMethods = provider.getHierarchyMethods(hierarchy, this);
                    if (hierarchyMethods.size() <= 1) {
                        continue;
                    }
                    final String[] dstNames = new String[this.dstNamespaces.size()];
                    int rem = dstNames.length;
                Label_0307:
                    for (final MappingTree.MethodMapping m : hierarchyMethods) {
                        for (int i = 0; i < dstNames.length; ++i) {
                            if (dstNames[i] == null) {
                                final String curName = m.getDstName(i);
                                if (curName != null) {
                                    dstNames[i] = curName;
                                    if (--rem == 0) {
                                        break Label_0307;
                                    }
                                }
                            }
                        }
                    }
                    for (final MappingTree.MethodMapping m : hierarchyMethods) {
                        processed.add((MethodEntry)m);
                        for (int i = 0; i < dstNames.length; ++i) {
                            final String curName = dstNames[i];
                            if (curName != null) {
                                m.setDstName(curName, i);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void visitDstName(final MappedElementKind targetKind, int namespace, final String name) {
        namespace = this.dstNameMap[namespace];
        if (this.currentEntry == null) {
            throw new UnsupportedOperationException("Tried to visit mapped name before owner");
        }
        if (namespace < 0) {
            if (name.equals(this.currentEntry.getSrcName())) {
                return;
            }
            switch (this.currentEntry.getKind()) {
                case CLASS: {
                    assert this.currentClass == this.currentEntry;
                    if (this.currentClass.srcName == null) {
                        this.currentClass.srcName = name;
                        break;
                    }
                    throw new UnsupportedOperationException("can't change src name for " + this.currentEntry.getKind());
                }
                case METHOD_ARG: {
                    ((MethodArgEntry)this.currentEntry).setSrcName(name);
                    break;
                }
                case METHOD_VAR: {
                    ((MethodVarEntry)this.currentEntry).setSrcName(name);
                    break;
                }
                default: {
                    throw new UnsupportedOperationException("can't change src name for " + this.currentEntry.getKind());
                }
            }
        }
        else {
            this.currentEntry.setDstName(name, namespace);
        }
    }
    
    @Override
    public boolean visitElementContent(final MappedElementKind targetKind) throws IOException {
        return targetKind != MappedElementKind.CLASS || this.currentClass.getSrcName() != null;
    }
    
    @Override
    public void visitComment(final MappedElementKind targetKind, final String comment) {
        Entry<?> entry = null;
        switch (targetKind) {
            case CLASS: {
                entry = this.currentClass;
                break;
            }
            case METHOD: {
                entry = this.currentMethod;
                break;
            }
            default: {
                entry = this.currentEntry;
                break;
            }
        }
        if (entry == null) {
            throw new UnsupportedOperationException("Tried to visit comment before owning target");
        }
        entry.setComment(comment);
    }
    
    abstract static class Entry<T extends Entry<T>> implements MappingTree.ElementMapping
    {
        protected String srcName;
        protected String[] dstNames;
        protected String comment;
        
        protected Entry(final MemoryMappingTree tree, final String srcName) {
            this.srcName = srcName;
            this.dstNames = new String[tree.dstNamespaces.size()];
        }
        
        protected Entry(final MemoryMappingTree tree, final MappingTree.ElementMapping src, final int srcNsEquivalent) {
            this(tree, src.getName(srcNsEquivalent));
            for (int i = 0; i < this.dstNames.length; ++i) {
                final int dstNsEquivalent = src.getTree().getNamespaceId(tree.dstNamespaces.get(i));
                if (dstNsEquivalent != -2) {
                    this.setDstName(src.getDstName(dstNsEquivalent), i);
                }
            }
            this.setComment(src.getComment());
        }
        
        public abstract MappedElementKind getKind();
        
        @Override
        public final String getSrcName() {
            return this.srcName;
        }
        
        @Nullable
        @Override
        public final String getDstName(final int namespace) {
            return this.dstNames[namespace];
        }
        
        @Override
        public void setDstName(final String name, final int namespace) {
            this.dstNames[namespace] = name;
        }
        
        void resizeDstNames(final int newSize) {
            this.dstNames = Arrays.copyOf(this.dstNames, newSize);
        }
        
        void updateDstNames(final int[] map) {
            final String[] newDstNames = new String[map.length];
            for (int i = 0; i < map.length; ++i) {
                final int src = map[i];
                if (src >= 0) {
                    newDstNames[i] = this.dstNames[src];
                }
            }
            this.dstNames = newDstNames;
        }
        
        @Nullable
        @Override
        public final String getComment() {
            return this.comment;
        }
        
        @Override
        public final void setComment(final String comment) {
            this.comment = comment;
        }
        
        protected final boolean acceptElement(final MappingVisitor visitor, @Nullable final String[] dstDescs) throws IOException {
            final MappedElementKind kind = this.getKind();
            for (int i = 0; i < this.dstNames.length; ++i) {
                final String dstName = this.dstNames[i];
                if (dstName != null) {
                    visitor.visitDstName(kind, i, dstName);
                }
            }
            if (dstDescs != null) {
                for (int i = 0; i < dstDescs.length; ++i) {
                    final String dstDesc = dstDescs[i];
                    if (dstDesc != null) {
                        visitor.visitDstDesc(kind, i, dstDesc);
                    }
                }
            }
            if (!visitor.visitElementContent(kind)) {
                return false;
            }
            if (this.comment != null) {
                visitor.visitComment(kind, this.comment);
            }
            return true;
        }
        
        protected void copyFrom(final T o, final boolean replace) {
            for (int i = 0; i < this.dstNames.length; ++i) {
                if (o.dstNames[i] != null && (replace || this.dstNames[i] == null)) {
                    this.dstNames[i] = o.dstNames[i];
                }
            }
            if (o.comment != null && (replace || this.comment == null)) {
                this.comment = o.comment;
            }
        }
    }
    
    static final class ClassEntry extends Entry<ClassEntry> implements MappingTree.ClassMapping
    {
        private static final byte FLAG_HAS_ANY_FIELD_DESC = 1;
        private static final byte FLAG_MISSES_ANY_FIELD_DESC = 2;
        private static final byte FLAG_HAS_ANY_METHOD_DESC = 4;
        private static final byte FLAG_MISSES_ANY_METHOD_DESC = 8;
        protected final MemoryMappingTree tree;
        private Map<MemberKey, FieldEntry> fields;
        private Map<MemberKey, MethodEntry> methods;
        private byte flags;
        
        ClassEntry(final MemoryMappingTree tree, final String srcName) {
            super(tree, srcName);
            this.fields = null;
            this.methods = null;
            this.tree = tree;
        }
        
        ClassEntry(final MemoryMappingTree tree, final MappingTree.ClassMapping src, final int srcNsEquivalent) {
            super(tree, src, srcNsEquivalent);
            this.fields = null;
            this.methods = null;
            this.tree = tree;
            for (final MappingTree.FieldMapping field : src.getFields()) {
                this.addField(field);
            }
            for (final MappingTree.MethodMapping method : src.getMethods()) {
                this.addMethod(method);
            }
        }
        
        @Override
        public MappedElementKind getKind() {
            return MappedElementKind.CLASS;
        }
        
        @Override
        public MemoryMappingTree getTree() {
            return this.tree;
        }
        
        @Override
        public void setDstName(final String name, final int namespace) {
            if (this.tree.indexByDstNames) {
                final String oldName = this.dstNames[namespace];
                if (!Objects.equals(name, oldName)) {
                    final Map<String, ClassEntry> map = this.tree.classesByDstNames[namespace];
                    if (oldName != null) {
                        map.remove(oldName);
                    }
                    if (name != null) {
                        map.put(name, this);
                    }
                    else {
                        map.remove(oldName);
                    }
                }
            }
            super.setDstName(name, namespace);
        }
        
        @Override
        public Collection<FieldEntry> getFields() {
            if (this.fields == null) {
                return (Collection<FieldEntry>)Collections.emptyList();
            }
            return this.fields.values();
        }
        
        @Nullable
        @Override
        public FieldEntry getField(final String srcName, @Nullable final String srcDesc) {
            return getMember(srcName, srcDesc, this.fields, this.flags, 1, 2);
        }
        
        @Nullable
        @Override
        public FieldEntry getField(final String name, @Nullable final String desc, final int namespace) {
            return (FieldEntry)super.getField(name, desc, namespace);
        }
        
        @Override
        public FieldEntry addField(final MappingTree.FieldMapping field) {
            final FieldEntry entry = (FieldEntry)((field instanceof FieldEntry && field.getOwner() == this) ? field : new FieldEntry(this, field, this.tree.getSrcNsEquivalent(field)));
            if (this.fields == null) {
                this.fields = new LinkedHashMap<MemberKey, FieldEntry>();
            }
            return this.addMember(entry, this.fields, 1, 2);
        }
        
        @Nullable
        @Override
        public FieldEntry removeField(final String srcName, @Nullable final String srcDesc) {
            final FieldEntry ret = this.getField(srcName, srcDesc);
            if (ret != null) {
                this.fields.remove(ret.key);
            }
            return ret;
        }
        
        @Override
        public Collection<MethodEntry> getMethods() {
            if (this.methods == null) {
                return (Collection<MethodEntry>)Collections.emptyList();
            }
            return this.methods.values();
        }
        
        @Nullable
        @Override
        public MethodEntry getMethod(final String srcName, @Nullable final String srcDesc) {
            return getMember(srcName, srcDesc, this.methods, this.flags, 4, 8);
        }
        
        @Nullable
        @Override
        public MethodEntry getMethod(final String name, @Nullable final String desc, final int namespace) {
            return (MethodEntry)super.getMethod(name, desc, namespace);
        }
        
        @Override
        public MethodEntry addMethod(final MappingTree.MethodMapping method) {
            final MethodEntry entry = (MethodEntry)((method instanceof MethodEntry && method.getOwner() == this) ? method : new MethodEntry(this, method, this.tree.getSrcNsEquivalent(method)));
            if (this.methods == null) {
                this.methods = new LinkedHashMap<MemberKey, MethodEntry>();
            }
            return this.addMember(entry, this.methods, 4, 8);
        }
        
        @Nullable
        @Override
        public MethodEntry removeMethod(final String srcName, @Nullable final String srcDesc) {
            final MethodEntry ret = this.getMethod(srcName, srcDesc);
            if (ret != null) {
                this.methods.remove(ret.key);
            }
            return ret;
        }
        
        private static <T extends MemberEntry<T>> T getMember(final String srcName, @Nullable final String srcDesc, @Nullable final Map<MemberKey, T> map, final int flags, final int flagHasAny, final int flagMissesAny) {
            if (map == null) {
                return null;
            }
            final boolean hasAnyDesc = (flags & flagHasAny) != 0x0;
            final boolean missedAnyDesc = (flags & flagMissesAny) != 0x0;
            if (srcDesc == null) {
                if (missedAnyDesc) {
                    final T ret = map.get(new MemberKey(srcName, null));
                    if (ret != null) {
                        return ret;
                    }
                }
                if (hasAnyDesc) {
                    for (final T entry : map.values()) {
                        if (entry.srcName.equals(srcName)) {
                            return entry;
                        }
                    }
                }
            }
            else if (srcDesc.endsWith(")")) {
                if (missedAnyDesc) {
                    T ret = map.get(new MemberKey(srcName, srcDesc));
                    if (ret != null) {
                        return ret;
                    }
                    ret = map.get(new MemberKey(srcName, null));
                    if (ret != null) {
                        return ret;
                    }
                }
                if (hasAnyDesc) {
                    for (final T entry : map.values()) {
                        if (entry.srcName.equals(srcName) && entry.srcDesc.startsWith(srcDesc)) {
                            return entry;
                        }
                    }
                }
            }
            else {
                if (hasAnyDesc) {
                    final T ret = map.get(new MemberKey(srcName, srcDesc));
                    if (ret != null) {
                        return ret;
                    }
                }
                if (missedAnyDesc) {
                    final T ret = map.get(new MemberKey(srcName, null));
                    if (ret != null) {
                        return ret;
                    }
                    if (srcDesc.indexOf(41) >= 0) {
                        for (final T entry2 : map.values()) {
                            if (entry2.srcName.equals(srcName) && srcDesc.startsWith(entry2.srcDesc)) {
                                return entry2;
                            }
                        }
                    }
                }
            }
            return null;
        }
        
        private <T extends MemberEntry<T>> T addMember(T entry, final Map<MemberKey, T> map, final int flagHasAny, final int flagMissesAny) {
            T ret = map.putIfAbsent(entry.key, entry);
            if (ret != null) {
                ret.copyFrom(entry, false);
                return ret;
            }
            if (entry.srcDesc != null && !entry.srcDesc.endsWith(")")) {
                this.flags |= (byte)flagHasAny;
                if ((this.flags & flagMissesAny) != 0x0) {
                    ret = map.remove(new MemberKey(this.srcName, null));
                    if (ret != null) {
                        ret.key = entry.key;
                        ret.srcDesc = entry.srcDesc;
                        map.put(ret.key, ret);
                        ret.copyFrom(entry, false);
                        entry = ret;
                    }
                }
                return entry;
            }
            if ((this.flags & flagHasAny) != 0x0) {
                for (final T prevEntry : map.values()) {
                    if (prevEntry != entry && prevEntry.srcName.equals(this.srcName) && (entry.srcDesc == null || prevEntry.srcDesc.startsWith(entry.srcDesc))) {
                        map.remove(entry.key);
                        prevEntry.copyFrom(entry, false);
                        return prevEntry;
                    }
                }
            }
            this.flags |= (byte)flagMissesAny;
            return entry;
        }
        
        void accept(final MappingVisitor visitor, final VisitOrder order, final boolean supplyFieldDstDescs, final boolean supplyMethodDstDescs) throws IOException {
            if (visitor.visitClass(this.srcName) && this.acceptElement(visitor, null)) {
                final boolean methodsFirst = order.isMethodsFirst() && this.fields != null && this.methods != null;
                if (!methodsFirst && this.fields != null) {
                    for (final FieldEntry field : order.sortFields(this.fields.values())) {
                        field.accept(visitor, supplyFieldDstDescs);
                    }
                }
                if (this.methods != null) {
                    for (final MethodEntry method : order.sortMethods(this.methods.values())) {
                        method.accept(visitor, order, supplyMethodDstDescs);
                    }
                }
                if (methodsFirst) {
                    for (final FieldEntry field : order.sortFields(this.fields.values())) {
                        field.accept(visitor, supplyFieldDstDescs);
                    }
                }
            }
        }
        
        @Override
        protected void copyFrom(final ClassEntry o, final boolean replace) {
            super.copyFrom(o, replace);
            if (o.fields != null) {
                for (final FieldEntry oField : o.fields.values()) {
                    final FieldEntry field = this.getField(oField.srcName, oField.srcDesc);
                    if (field == null) {
                        this.addField(oField);
                    }
                    else {
                        if (oField.srcDesc != null && field.srcDesc == null) {
                            this.fields.remove(field.key);
                            field.key = oField.key;
                            field.srcDesc = oField.srcDesc;
                            this.fields.put(field.key, field);
                            this.flags |= 0x1;
                        }
                        field.copyFrom(oField, replace);
                    }
                }
            }
            if (o.methods != null) {
                for (final MethodEntry oMethod : o.methods.values()) {
                    final MethodEntry method = this.getMethod(oMethod.srcName, oMethod.srcDesc);
                    if (method == null) {
                        this.addMethod(oMethod);
                    }
                    else {
                        if (oMethod.srcDesc != null && method.srcDesc == null) {
                            this.methods.remove(method.key);
                            method.key = oMethod.key;
                            method.srcDesc = oMethod.srcDesc;
                            this.methods.put(method.key, method);
                            this.flags |= 0x4;
                        }
                        method.copyFrom(oMethod, replace);
                    }
                }
            }
        }
        
        @Override
        public String toString() {
            return this.srcName;
        }
    }
    
    abstract static class MemberEntry<T extends MemberEntry<T>> extends Entry<T> implements MappingTree.MemberMapping
    {
        protected final ClassEntry owner;
        protected String srcDesc;
        MemberKey key;
        
        protected MemberEntry(final ClassEntry owner, final String srcName, @Nullable final String srcDesc) {
            super(owner.tree, srcName);
            this.owner = owner;
            this.srcDesc = srcDesc;
            this.key = new MemberKey(srcName, srcDesc);
        }
        
        protected MemberEntry(final ClassEntry owner, final MappingTree.MemberMapping src, final int srcNsEquivalent) {
            super(owner.tree, src, srcNsEquivalent);
            this.owner = owner;
            this.srcDesc = src.getDesc(srcNsEquivalent);
            this.key = new MemberKey(this.srcName, this.srcDesc);
        }
        
        @Override
        public MappingTree getTree() {
            return this.owner.tree;
        }
        
        @Override
        public final ClassEntry getOwner() {
            return this.owner;
        }
        
        @Nullable
        @Override
        public final String getSrcDesc() {
            return this.srcDesc;
        }
        
        protected final boolean acceptMember(final MappingVisitor visitor, final boolean supplyDstDescs) throws IOException {
            String[] dstDescs;
            if (!supplyDstDescs || this.srcDesc == null) {
                dstDescs = null;
            }
            else {
                final MappingTree tree = this.owner.tree;
                dstDescs = new String[tree.getDstNamespaces().size()];
                for (int i = 0; i < dstDescs.length; ++i) {
                    dstDescs[i] = tree.mapDesc(this.srcDesc, i);
                }
            }
            return this.acceptElement(visitor, dstDescs);
        }
    }
    
    static final class FieldEntry extends MemberEntry<FieldEntry> implements MappingTree.FieldMapping
    {
        FieldEntry(final ClassEntry owner, final String srcName, @Nullable final String srcDesc) {
            super(owner, srcName, srcDesc);
        }
        
        FieldEntry(final ClassEntry owner, final MappingTree.FieldMapping src, final int srcNsEquivalent) {
            super(owner, src, srcNsEquivalent);
        }
        
        @Override
        public MappedElementKind getKind() {
            return MappedElementKind.FIELD;
        }
        
        @Override
        public void setSrcDesc(@Nullable final String desc) {
            if (Objects.equals(desc, this.srcDesc)) {
                return;
            }
            final MemberKey newKey = new MemberKey(this.srcName, desc);
            if (this.owner.fields.containsKey(newKey)) {
                throw new IllegalArgumentException("conflicting name+desc after changing desc to " + desc + " for " + this);
            }
            this.owner.fields.remove(this.key);
            this.srcDesc = desc;
            this.key = newKey;
            this.owner.fields.put(newKey, this);
            if (desc != null) {
                this.owner.flags |= 0x1;
            }
            else {
                this.owner.flags |= 0x2;
            }
        }
        
        void accept(final MappingVisitor visitor, final boolean supplyDstDescs) throws IOException {
            if (visitor.visitField(this.srcName, this.srcDesc)) {
                this.acceptMember(visitor, supplyDstDescs);
            }
        }
        
        @Override
        public String toString() {
            return String.format("%s;;%s", this.srcName, this.srcDesc);
        }
    }
    
    static final class MethodEntry extends MemberEntry<MethodEntry> implements MappingTree.MethodMapping
    {
        private List<MethodArgEntry> args;
        private List<MethodVarEntry> vars;
        
        MethodEntry(final ClassEntry owner, final String srcName, @Nullable final String srcDesc) {
            super(owner, srcName, srcDesc);
            this.args = null;
            this.vars = null;
        }
        
        MethodEntry(final ClassEntry owner, final MappingTree.MethodMapping src, final int srcNsEquivalent) {
            super(owner, src, srcNsEquivalent);
            this.args = null;
            this.vars = null;
            for (final MappingTree.MethodArgMapping arg : src.getArgs()) {
                this.addArg(arg);
            }
            for (final MappingTree.MethodVarMapping var : src.getVars()) {
                this.addVar(var);
            }
        }
        
        @Override
        public MappedElementKind getKind() {
            return MappedElementKind.METHOD;
        }
        
        @Override
        public void setSrcDesc(@Nullable final String desc) {
            if (Objects.equals(desc, this.srcDesc)) {
                return;
            }
            final MemberKey newKey = new MemberKey(this.srcName, desc);
            if (this.owner.methods.containsKey(newKey)) {
                throw new IllegalArgumentException("conflicting name+desc after changing desc to " + desc + " for " + this);
            }
            this.owner.methods.remove(this.key);
            this.srcDesc = desc;
            this.key = newKey;
            this.owner.methods.put(newKey, this);
            if (desc != null && !desc.endsWith(")")) {
                this.owner.flags |= 0x4;
            }
            else {
                this.owner.flags |= 0x8;
            }
        }
        
        @Override
        public Collection<MethodArgEntry> getArgs() {
            if (this.args == null) {
                return (Collection<MethodArgEntry>)Collections.emptyList();
            }
            return this.args;
        }
        
        @Nullable
        @Override
        public MethodArgEntry getArg(final int argPosition, final int lvIndex, @Nullable final String srcName) {
            if (this.args == null) {
                return null;
            }
            if (argPosition >= 0 || lvIndex >= 0) {
                for (final MethodArgEntry entry : this.args) {
                    if ((argPosition >= 0 && entry.argPosition == argPosition) || (lvIndex >= 0 && entry.lvIndex == lvIndex)) {
                        if (srcName != null && entry.srcName != null && !srcName.equals(entry.srcName)) {
                            continue;
                        }
                        return entry;
                    }
                }
            }
            if (srcName != null) {
                for (final MethodArgEntry entry : this.args) {
                    if (srcName.equals(entry.srcName) && (argPosition < 0 || entry.argPosition < 0) && (lvIndex < 0 || entry.lvIndex < 0)) {
                        return entry;
                    }
                }
            }
            return null;
        }
        
        @Override
        public MethodArgEntry addArg(final MappingTree.MethodArgMapping arg) {
            final MethodArgEntry entry = (MethodArgEntry)((arg instanceof MethodArgEntry && arg.getMethod() == this) ? arg : new MethodArgEntry(this, arg, this.owner.tree.getSrcNsEquivalent(arg)));
            final MethodArgEntry prev = this.getArg(arg.getArgPosition(), arg.getLvIndex(), arg.getSrcName());
            if (prev == null) {
                if (this.args == null) {
                    this.args = new ArrayList<MethodArgEntry>();
                }
                this.args.add(entry);
            }
            else {
                this.updateArg(prev, entry, false);
            }
            return entry;
        }
        
        private void updateArg(final MethodArgEntry existing, final MethodArgEntry toAdd, final boolean replace) {
            if (toAdd.argPosition >= 0 && existing.argPosition < 0) {
                existing.setArgPosition(toAdd.argPosition);
            }
            if (toAdd.lvIndex >= 0 && existing.lvIndex < 0) {
                existing.setLvIndex(toAdd.getLvIndex());
            }
            existing.copyFrom(toAdd, replace);
        }
        
        @Nullable
        @Override
        public MethodArgEntry removeArg(final int argPosition, final int lvIndex, @Nullable final String srcName) {
            final MethodArgEntry ret = this.getArg(argPosition, lvIndex, srcName);
            if (ret != null) {
                this.args.remove(ret);
            }
            return ret;
        }
        
        @Override
        public Collection<MethodVarEntry> getVars() {
            if (this.vars == null) {
                return (Collection<MethodVarEntry>)Collections.emptyList();
            }
            return this.vars;
        }
        
        @Nullable
        @Override
        public MethodVarEntry getVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) {
            if (this.vars == null) {
                return null;
            }
            if (lvtRowIndex >= 0) {
                boolean hasMissing = false;
                for (final MethodVarEntry entry : this.vars) {
                    if (entry.lvtRowIndex == lvtRowIndex) {
                        return entry;
                    }
                    if (entry.lvtRowIndex >= 0) {
                        continue;
                    }
                    hasMissing = true;
                }
                if (!hasMissing) {
                    return null;
                }
            }
            if (lvIndex >= 0) {
                boolean hasMissing = false;
                MethodVarEntry bestMatch = null;
                for (final MethodVarEntry entry2 : this.vars) {
                    if (lvtRowIndex < 0 || entry2.lvtRowIndex < 0 || lvtRowIndex == entry2.lvtRowIndex) {
                        if (srcName != null && entry2.srcName != null && !srcName.equals(entry2.srcName)) {
                            continue;
                        }
                        if (entry2.lvIndex != lvIndex) {
                            if (entry2.lvIndex >= 0) {
                                continue;
                            }
                            hasMissing = true;
                        }
                        else if (startOpIdx >= 0 && endOpIdx >= 0 && entry2.startOpIdx >= 0 && entry2.endOpIdx >= 0) {
                            if (startOpIdx >= entry2.endOpIdx) {
                                continue;
                            }
                            if (endOpIdx <= entry2.startOpIdx) {
                                continue;
                            }
                            return entry2;
                        }
                        else {
                            if (endOpIdx >= 0 && entry2.startOpIdx >= 0 && endOpIdx <= entry2.startOpIdx) {
                                continue;
                            }
                            if (entry2.endOpIdx >= 0 && startOpIdx >= 0 && entry2.endOpIdx <= startOpIdx) {
                                continue;
                            }
                            if (startOpIdx < 0 || startOpIdx == entry2.startOpIdx) {
                                return entry2;
                            }
                            if (bestMatch != null && (entry2.startOpIdx < 0 || Math.abs(entry2.startOpIdx - startOpIdx) >= Math.abs(bestMatch.startOpIdx - startOpIdx))) {
                                continue;
                            }
                            bestMatch = entry2;
                        }
                    }
                }
                if (!hasMissing || bestMatch != null) {
                    return bestMatch;
                }
            }
            if (srcName != null) {
                for (final MethodVarEntry entry3 : this.vars) {
                    if (srcName.equals(entry3.srcName) && (lvtRowIndex < 0 || entry3.lvtRowIndex < 0) && (lvIndex < 0 || entry3.lvIndex < 0)) {
                        return entry3;
                    }
                }
            }
            return null;
        }
        
        @Override
        public MethodVarEntry addVar(final MappingTree.MethodVarMapping var) {
            final MethodVarEntry entry = (MethodVarEntry)((var instanceof MethodVarEntry && var.getMethod() == this) ? var : new MethodVarEntry(this, var, this.owner.tree.getSrcNsEquivalent(var)));
            final MethodVarEntry prev = this.getVar(var.getLvtRowIndex(), var.getLvIndex(), var.getStartOpIdx(), var.getEndOpIdx(), var.getSrcName());
            if (prev == null) {
                if (this.vars == null) {
                    this.vars = new ArrayList<MethodVarEntry>();
                }
                this.vars.add(entry);
            }
            else {
                this.updateVar(prev, entry, false);
            }
            return entry;
        }
        
        private void updateVar(final MethodVarEntry existing, final MethodVarEntry toAdd, final boolean replace) {
            if (toAdd.lvtRowIndex >= 0 && existing.lvtRowIndex < 0) {
                existing.setLvtRowIndex(toAdd.lvtRowIndex);
            }
            if (toAdd.lvIndex >= 0 && toAdd.startOpIdx >= 0 && (existing.lvIndex < 0 || existing.startOpIdx < 0)) {
                existing.setLvIndex(toAdd.lvIndex, toAdd.startOpIdx, toAdd.endOpIdx);
            }
            existing.copyFrom(toAdd, replace);
        }
        
        @Nullable
        @Override
        public MethodVarEntry removeVar(final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) {
            final MethodVarEntry ret = this.getVar(lvtRowIndex, lvIndex, startOpIdx, endOpIdx, srcName);
            if (ret != null) {
                this.vars.remove(ret);
            }
            return ret;
        }
        
        void accept(final MappingVisitor visitor, final VisitOrder order, final boolean supplyDstDescs) throws IOException {
            if (visitor.visitMethod(this.srcName, this.srcDesc) && this.acceptMember(visitor, supplyDstDescs)) {
                final boolean varsFirst = order.isMethodVarsFirst() && this.args != null && this.vars != null;
                if (!varsFirst && this.args != null) {
                    for (final MethodArgEntry arg : order.sortMethodArgs(this.args)) {
                        arg.accept(visitor);
                    }
                }
                if (this.vars != null) {
                    for (final MethodVarEntry var : order.sortMethodVars(this.vars)) {
                        var.accept(visitor);
                    }
                }
                if (varsFirst) {
                    for (final MethodArgEntry arg : order.sortMethodArgs(this.args)) {
                        arg.accept(visitor);
                    }
                }
            }
        }
        
        @Override
        protected void copyFrom(final MethodEntry o, final boolean replace) {
            super.copyFrom(o, replace);
            if (o.args != null) {
                for (final MethodArgEntry oArg : o.args) {
                    final MethodArgEntry arg = this.getArg(oArg.argPosition, oArg.lvIndex, oArg.srcName);
                    if (arg == null) {
                        this.addArg(oArg);
                    }
                    else {
                        this.updateArg(arg, oArg, replace);
                    }
                }
            }
            if (o.vars != null) {
                for (final MethodVarEntry oVar : o.vars) {
                    final MethodVarEntry var = this.getVar(oVar.lvtRowIndex, oVar.lvIndex, oVar.startOpIdx, oVar.endOpIdx, oVar.srcName);
                    if (var == null) {
                        this.addVar(oVar);
                    }
                    else {
                        this.updateVar(var, oVar, replace);
                    }
                }
            }
        }
        
        @Override
        public String toString() {
            return String.format("%s%s", this.srcName, this.srcDesc);
        }
    }
    
    static final class MethodArgEntry extends Entry<MethodArgEntry> implements MappingTree.MethodArgMapping
    {
        private final MethodEntry method;
        private int argPosition;
        private int lvIndex;
        
        MethodArgEntry(final MethodEntry method, final int argPosition, final int lvIndex, @Nullable final String srcName) {
            super(method.owner.tree, srcName);
            this.method = method;
            this.argPosition = argPosition;
            this.lvIndex = lvIndex;
        }
        
        MethodArgEntry(final MethodEntry method, final MappingTree.MethodArgMapping src, final int srcNsEquivalent) {
            super(method.owner.tree, src, srcNsEquivalent);
            this.method = method;
            this.argPosition = src.getArgPosition();
            this.lvIndex = src.getLvIndex();
        }
        
        @Override
        public MappingTree getTree() {
            return this.method.owner.tree;
        }
        
        @Override
        public MappedElementKind getKind() {
            return MappedElementKind.METHOD_ARG;
        }
        
        @Override
        public MethodEntry getMethod() {
            return this.method;
        }
        
        @Override
        public int getArgPosition() {
            return this.argPosition;
        }
        
        @Override
        public void setArgPosition(final int position) {
            this.argPosition = position;
        }
        
        @Override
        public int getLvIndex() {
            return this.lvIndex;
        }
        
        @Override
        public void setLvIndex(final int index) {
            this.lvIndex = index;
        }
        
        public void setSrcName(@Nullable final String name) {
            this.srcName = name;
        }
        
        void accept(final MappingVisitor visitor) throws IOException {
            if (visitor.visitMethodArg(this.argPosition, this.lvIndex, this.srcName)) {
                this.acceptElement(visitor, null);
            }
        }
        
        @Override
        protected void copyFrom(final MethodArgEntry o, final boolean replace) {
            super.copyFrom(o, replace);
            if (o.srcName != null && (replace || this.srcName == null)) {
                this.srcName = o.srcName;
            }
        }
        
        @Override
        public String toString() {
            return String.format("%d/%d:%s", this.argPosition, this.lvIndex, this.srcName);
        }
    }
    
    static final class MethodVarEntry extends Entry<MethodVarEntry> implements MappingTree.MethodVarMapping
    {
        private final MethodEntry method;
        private int lvtRowIndex;
        private int lvIndex;
        private int startOpIdx;
        private int endOpIdx;
        
        MethodVarEntry(final MethodEntry method, final int lvtRowIndex, final int lvIndex, final int startOpIdx, final int endOpIdx, @Nullable final String srcName) {
            super(method.owner.tree, srcName);
            this.method = method;
            this.lvtRowIndex = lvtRowIndex;
            this.lvIndex = lvIndex;
            this.startOpIdx = startOpIdx;
            this.endOpIdx = endOpIdx;
        }
        
        MethodVarEntry(final MethodEntry method, final MappingTree.MethodVarMapping src, final int srcNs) {
            super(method.owner.tree, src, srcNs);
            this.method = method;
            this.lvtRowIndex = src.getLvtRowIndex();
            this.lvIndex = src.getLvIndex();
            this.startOpIdx = src.getStartOpIdx();
            this.endOpIdx = src.getEndOpIdx();
        }
        
        @Override
        public MappingTree getTree() {
            return this.method.owner.tree;
        }
        
        @Override
        public MappedElementKind getKind() {
            return MappedElementKind.METHOD_VAR;
        }
        
        @Override
        public MethodEntry getMethod() {
            return this.method;
        }
        
        @Override
        public int getLvtRowIndex() {
            return this.lvtRowIndex;
        }
        
        @Override
        public void setLvtRowIndex(final int index) {
            this.lvtRowIndex = index;
        }
        
        @Override
        public int getLvIndex() {
            return this.lvIndex;
        }
        
        @Override
        public int getStartOpIdx() {
            return this.startOpIdx;
        }
        
        @Override
        public int getEndOpIdx() {
            return this.endOpIdx;
        }
        
        @Override
        public void setLvIndex(final int lvIndex, final int startOpIdx, final int endOpIdx) {
            this.lvIndex = lvIndex;
            this.startOpIdx = startOpIdx;
            this.endOpIdx = endOpIdx;
        }
        
        public void setSrcName(@Nullable final String name) {
            this.srcName = name;
        }
        
        void accept(final MappingVisitor visitor) throws IOException {
            if (visitor.visitMethodVar(this.lvtRowIndex, this.lvIndex, this.startOpIdx, this.endOpIdx, this.srcName)) {
                this.acceptElement(visitor, null);
            }
        }
        
        @Override
        protected void copyFrom(final MethodVarEntry o, final boolean replace) {
            super.copyFrom(o, replace);
            if (o.srcName != null && (replace || this.srcName == null)) {
                this.srcName = o.srcName;
            }
        }
        
        @Override
        public String toString() {
            return String.format("%d/%d@%d-%d:%s", this.lvtRowIndex, this.lvIndex, this.startOpIdx, this.endOpIdx, this.srcName);
        }
    }
    
    static final class MemberKey
    {
        private final String name;
        private final String desc;
        private final int hash;
        
        MemberKey(final String name, @Nullable final String desc) {
            this.name = name;
            this.desc = desc;
            if (desc == null) {
                this.hash = name.hashCode();
            }
            else {
                this.hash = name.hashCode() * 257 + desc.hashCode();
            }
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null || obj.getClass() != MemberKey.class) {
                return false;
            }
            final MemberKey o = (MemberKey)obj;
            return this.name.equals(o.name) && Objects.equals(this.desc, o.desc);
        }
        
        @Override
        public int hashCode() {
            return this.hash;
        }
        
        @Override
        public String toString() {
            return String.format("%s.%s", this.name, this.desc);
        }
    }
    
    static final class MetadataEntryImpl implements MappingTree.MetadataEntry
    {
        final String key;
        final String value;
        
        MetadataEntryImpl(final String key, @Nullable final String value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public String getKey() {
            return this.key;
        }
        
        @Override
        public String getValue() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof MetadataEntryImpl)) {
                return false;
            }
            final MetadataEntryImpl entry = (MetadataEntryImpl)other;
            return this.key.equals(entry.key) && this.value.equals(entry.value);
        }
        
        @Override
        public int hashCode() {
            return this.key.hashCode() | this.value.hashCode();
        }
        
        @Override
        public String toString() {
            return this.key + ":" + this.value;
        }
    }
    
    static final class GlobalMemberKey
    {
        private final ClassEntry owner;
        private final String name;
        private final String desc;
        private final boolean isField;
        
        GlobalMemberKey(final ClassEntry owner, final String name, @Nullable final String desc, final boolean isField) {
            this.owner = owner;
            this.name = name;
            this.desc = desc;
            this.isField = isField;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null || obj.getClass() != GlobalMemberKey.class) {
                return false;
            }
            final GlobalMemberKey o = (GlobalMemberKey)obj;
            return this.owner == o.owner && this.name.equals(o.name) && Objects.equals(this.desc, o.desc) && this.isField == o.isField;
        }
        
        @Override
        public int hashCode() {
            int ret = this.owner.hashCode() * 31 + this.name.hashCode();
            if (this.desc != null) {
                ret |= this.desc.hashCode();
            }
            if (this.isField) {
                ++ret;
            }
            return ret;
        }
        
        @Override
        public String toString() {
            return String.format("%s.%s.%s", this.owner, this.name, this.desc);
        }
    }
}
