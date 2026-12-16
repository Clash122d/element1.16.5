// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.tiny;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MappingTree;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MemoryMappingTree;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.util.ArrayList;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.ColumnFileReader;
import java.util.List;
import java.io.Reader;

public final class Tiny1FileReader
{
    static final String nextIntermediaryClassProperty = "next-intermediary-class";
    static final String nextIntermediaryFieldProperty = "next-intermediary-field";
    static final String nextIntermediaryMethodProperty = "next-intermediary-method";
    
    private Tiny1FileReader() {
    }
    
    public static List<String> getNamespaces(final Reader reader) throws IOException {
        return getNamespaces(new ColumnFileReader(reader, '\t'));
    }
    
    private static List<String> getNamespaces(final ColumnFileReader reader) throws IOException {
        if (!reader.nextCol("v1")) {
            throw new IOException("invalid/unsupported tiny file: no tiny 1 header");
        }
        final List<String> ret = new ArrayList<String>();
        String ns;
        while ((ns = reader.nextCol()) != null) {
            ret.add(ns);
        }
        return ret;
    }
    
    public static void read(final Reader reader, final MappingVisitor visitor) throws IOException {
        read(new ColumnFileReader(reader, '\t'), visitor);
    }
    
    private static void read(final ColumnFileReader reader, MappingVisitor visitor) throws IOException {
        if (!reader.nextCol("v1")) {
            throw new IOException("invalid/unsupported tiny file: no tiny 1 header");
        }
        final String srcNamespace = reader.nextCol();
        final List<String> dstNamespaces = new ArrayList<String>();
        String dstNamespace;
        while ((dstNamespace = reader.nextCol()) != null) {
            dstNamespaces.add(dstNamespace);
        }
        final int dstNsCount = dstNamespaces.size();
        final Set<MappingFlag> flags = visitor.getFlags();
        MappingVisitor parentVisitor = null;
        if (flags.contains(MappingFlag.NEEDS_ELEMENT_UNIQUENESS) || flags.contains(MappingFlag.NEEDS_HEADER_METADATA)) {
            parentVisitor = visitor;
            visitor = new MemoryMappingTree();
        }
        else if (flags.contains(MappingFlag.NEEDS_MULTIPLE_PASSES)) {
            reader.mark();
        }
        while (true) {
            final boolean visitHeader = visitor.visitHeader();
            if (visitHeader) {
                visitor.visitNamespaces(srcNamespace, dstNamespaces);
            }
            if (visitor.visitContent()) {
                String lastClass = null;
                boolean lastClassDstNamed = false;
                boolean visitLastClass = false;
                while (reader.nextLine(0)) {
                    if (reader.nextCol("CLASS")) {
                        final String srcName = reader.nextCol();
                        if (srcName == null || srcName.isEmpty()) {
                            throw new IOException("missing class-name-a in line " + reader.getLineNumber());
                        }
                        if (lastClassDstNamed && srcName.equals(lastClass)) {
                            continue;
                        }
                        lastClass = srcName;
                        lastClassDstNamed = true;
                        visitLastClass = visitor.visitClass(srcName);
                        if (!visitLastClass) {
                            continue;
                        }
                        readDstNames(reader, MappedElementKind.CLASS, dstNsCount, visitor);
                        visitLastClass = visitor.visitElementContent(MappedElementKind.CLASS);
                    }
                    else {
                        final boolean isMethod;
                        if ((isMethod = reader.nextCol("METHOD")) || reader.nextCol("FIELD")) {
                            final String srcOwner = reader.nextCol();
                            if (srcOwner == null || srcOwner.isEmpty()) {
                                throw new IOException("missing class-name-a in line " + reader.getLineNumber());
                            }
                            if (!srcOwner.equals(lastClass)) {
                                lastClass = srcOwner;
                                lastClassDstNamed = false;
                                visitLastClass = (visitor.visitClass(srcOwner) && visitor.visitElementContent(MappedElementKind.CLASS));
                            }
                            if (!visitLastClass) {
                                continue;
                            }
                            final String srcDesc = reader.nextCol();
                            if (srcDesc == null || srcDesc.isEmpty()) {
                                throw new IOException("missing desc-a in line " + reader.getLineNumber());
                            }
                            final String srcName2 = reader.nextCol();
                            if (srcName2 == null || srcName2.isEmpty()) {
                                throw new IOException("missing name-a in line " + reader.getLineNumber());
                            }
                            if ((!isMethod || !visitor.visitMethod(srcName2, srcDesc)) && (isMethod || !visitor.visitField(srcName2, srcDesc))) {
                                continue;
                            }
                            final MappedElementKind kind = isMethod ? MappedElementKind.METHOD : MappedElementKind.FIELD;
                            readDstNames(reader, kind, dstNsCount, visitor);
                            visitor.visitElementContent(kind);
                        }
                        else {
                            final String line = reader.nextCol();
                            final String prefix = "# INTERMEDIARY-COUNTER ";
                            final String[] parts;
                            if (!line.startsWith("# INTERMEDIARY-COUNTER ") || (parts = line.substring("# INTERMEDIARY-COUNTER ".length()).split(" ")).length != 2) {
                                continue;
                            }
                            String property = null;
                            final String s = parts[0];
                            switch (s) {
                                case "class": {
                                    property = "next-intermediary-class";
                                    break;
                                }
                                case "field": {
                                    property = "next-intermediary-field";
                                    break;
                                }
                                case "method": {
                                    property = "next-intermediary-method";
                                    break;
                                }
                            }
                            if (property == null) {
                                continue;
                            }
                            visitor.visitMetadata(property, parts[1]);
                        }
                    }
                }
            }
            if (visitor.visitEnd()) {
                if (parentVisitor != null) {
                    ((MappingTree)visitor).accept(parentVisitor);
                }
                return;
            }
            reader.reset();
        }
    }
    
    private static void readDstNames(final ColumnFileReader reader, final MappedElementKind subjectKind, final int dstNsCount, final MappingVisitor visitor) throws IOException {
        for (int dstNs = 0; dstNs < dstNsCount; ++dstNs) {
            final String name = reader.nextCol();
            if (name == null) {
                throw new IOException("missing name columns in line " + reader.getLineNumber());
            }
            if (!name.isEmpty()) {
                visitor.visitDstName(subjectKind, dstNs, name);
            }
        }
    }
}
