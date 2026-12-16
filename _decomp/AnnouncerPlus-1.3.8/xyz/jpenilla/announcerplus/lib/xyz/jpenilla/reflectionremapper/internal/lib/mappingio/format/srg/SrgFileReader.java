// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.srg;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MappingTree;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MemoryMappingTree;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.MappingFormat;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.ColumnFileReader;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.io.Reader;

public final class SrgFileReader
{
    private SrgFileReader() {
    }
    
    public static void read(final Reader reader, final MappingVisitor visitor) throws IOException {
        read(reader, "source", "target", visitor);
    }
    
    public static void read(final Reader reader, final String sourceNs, final String targetNs, final MappingVisitor visitor) throws IOException {
        read(new ColumnFileReader(reader, ' '), sourceNs, targetNs, visitor);
    }
    
    private static void read(final ColumnFileReader reader, final String sourceNs, final String targetNs, MappingVisitor visitor) throws IOException {
        final Set<MappingFlag> flags = visitor.getFlags();
        MappingVisitor parentVisitor = null;
        MappingFormat format = MappingFormat.SRG_FILE;
        if (flags.contains(MappingFlag.NEEDS_ELEMENT_UNIQUENESS)) {
            parentVisitor = visitor;
            visitor = new MemoryMappingTree();
        }
        else if (flags.contains(MappingFlag.NEEDS_MULTIPLE_PASSES)) {
            reader.mark();
        }
        while (true) {
            final boolean visitHeader = visitor.visitHeader();
            if (visitHeader) {
                visitor.visitNamespaces(sourceNs, Collections.singletonList(targetNs));
            }
            if (visitor.visitContent()) {
                String lastClass = null;
                boolean visitLastClass = false;
                do {
                    if (reader.nextCol("CL:")) {
                        final String srcName = reader.nextCol();
                        if (srcName == null || srcName.isEmpty()) {
                            throw new IOException("missing class-name-a in line " + reader.getLineNumber());
                        }
                        if (srcName.equals(lastClass)) {
                            continue;
                        }
                        lastClass = srcName;
                        visitLastClass = visitor.visitClass(srcName);
                        if (!visitLastClass) {
                            continue;
                        }
                        final String dstName = reader.nextCol();
                        if (dstName == null || dstName.isEmpty()) {
                            throw new IOException("missing class-name-b in line " + reader.getLineNumber());
                        }
                        visitor.visitDstName(MappedElementKind.CLASS, 0, dstName);
                        visitLastClass = visitor.visitElementContent(MappedElementKind.CLASS);
                    }
                    else {
                        final boolean isMethod;
                        if (!(isMethod = reader.nextCol("MD:")) && !reader.nextCol("FD:")) {
                            continue;
                        }
                        final String src = reader.nextCol();
                        if (src == null) {
                            throw new IOException("missing class/name a in line " + reader.getLineNumber());
                        }
                        final int srcSepPos = src.lastIndexOf(47);
                        if (srcSepPos <= 0 || srcSepPos == src.length() - 1) {
                            throw new IOException("invalid class/name a in line " + reader.getLineNumber());
                        }
                        final String[] cols = new String[3];
                        for (int i = 0; i < 3; ++i) {
                            cols[i] = reader.nextCol();
                        }
                        if (!isMethod && cols[1] != null && cols[2] != null) {
                            format = MappingFormat.XSRG_FILE;
                        }
                        String srcDesc;
                        String dstName2;
                        String dstDesc;
                        if (isMethod || format == MappingFormat.XSRG_FILE) {
                            srcDesc = cols[0];
                            if (srcDesc == null || srcDesc.isEmpty()) {
                                throw new IOException("missing desc a in line " + reader.getLineNumber());
                            }
                            dstName2 = cols[1];
                            dstDesc = cols[2];
                            if (dstDesc == null || dstDesc.isEmpty()) {
                                throw new IOException("missing desc b in line " + reader.getLineNumber());
                            }
                        }
                        else {
                            srcDesc = null;
                            dstName2 = cols[0];
                            dstDesc = null;
                        }
                        if (dstName2 == null) {
                            throw new IOException("missing class/name b in line " + reader.getLineNumber());
                        }
                        final int dstSepPos = dstName2.lastIndexOf(47);
                        if (dstSepPos <= 0 || dstSepPos == dstName2.length() - 1) {
                            throw new IOException("invalid class/name b in line " + reader.getLineNumber());
                        }
                        final String srcOwner = src.substring(0, srcSepPos);
                        if (!srcOwner.equals(lastClass)) {
                            lastClass = srcOwner;
                            visitLastClass = visitor.visitClass(srcOwner);
                            if (visitLastClass) {
                                visitor.visitDstName(MappedElementKind.CLASS, 0, dstName2.substring(0, dstSepPos));
                                visitLastClass = visitor.visitElementContent(MappedElementKind.CLASS);
                            }
                        }
                        if (!visitLastClass) {
                            continue;
                        }
                        final String srcName2 = src.substring(srcSepPos + 1);
                        if ((!isMethod || !visitor.visitMethod(srcName2, srcDesc)) && (isMethod || !visitor.visitField(srcName2, srcDesc))) {
                            continue;
                        }
                        final MappedElementKind kind = isMethod ? MappedElementKind.METHOD : MappedElementKind.FIELD;
                        visitor.visitDstName(kind, 0, dstName2.substring(dstSepPos + 1));
                        visitor.visitDstDesc(kind, 0, dstDesc);
                        visitor.visitElementContent(kind);
                    }
                } while (reader.nextLine(0));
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
}
