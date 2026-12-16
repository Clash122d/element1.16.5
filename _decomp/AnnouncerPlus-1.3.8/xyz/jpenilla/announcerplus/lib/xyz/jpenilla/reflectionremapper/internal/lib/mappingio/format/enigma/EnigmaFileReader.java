// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.enigma;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MappingTree;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.tree.MemoryMappingTree;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.ColumnFileReader;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.io.Reader;

public final class EnigmaFileReader
{
    private EnigmaFileReader() {
    }
    
    public static void read(final Reader reader, final MappingVisitor visitor) throws IOException {
        read(reader, "source", "target", visitor);
    }
    
    public static void read(final Reader reader, final String sourceNs, final String targetNs, final MappingVisitor visitor) throws IOException {
        read(new ColumnFileReader(reader, ' '), sourceNs, targetNs, visitor);
    }
    
    public static void read(final ColumnFileReader reader, final String sourceNs, final String targetNs, MappingVisitor visitor) throws IOException {
        final Set<MappingFlag> flags = visitor.getFlags();
        MappingVisitor parentVisitor = null;
        if (flags.contains(MappingFlag.NEEDS_ELEMENT_UNIQUENESS) || flags.contains(MappingFlag.NEEDS_MULTIPLE_PASSES)) {
            parentVisitor = visitor;
            visitor = new MemoryMappingTree();
        }
        if (visitor.visitHeader()) {
            visitor.visitNamespaces(sourceNs, Collections.singletonList(targetNs));
        }
        if (visitor.visitContent()) {
            final StringBuilder commentSb = new StringBuilder(200);
            final MappingVisitor finalVisitor = visitor;
            do {
                if (reader.nextCol("CLASS")) {
                    readClass(reader, 0, null, null, commentSb, finalVisitor);
                }
            } while (reader.nextLine(0));
        }
        if (visitor.visitEnd() && parentVisitor == null) {
            return;
        }
        if (parentVisitor == null) {
            throw new IllegalStateException("repeated visitation requested without NEEDS_MULTIPLE_PASSES");
        }
        if (parentVisitor != null) {
            ((MappingTree)visitor).accept(parentVisitor);
        }
    }
    
    private static void readClass(final ColumnFileReader reader, final int indent, final String outerSrcClass, String outerDstClass, final StringBuilder commentSb, final MappingVisitor visitor) throws IOException {
        final String srcInnerName = reader.nextCol();
        if (srcInnerName == null || srcInnerName.isEmpty()) {
            throw new IOException("missing class-name-a in line " + reader.getLineNumber());
        }
        String srcName = srcInnerName;
        if (outerSrcClass != null && srcInnerName.indexOf(36) < 0) {
            srcName = String.format("%s$%s", outerSrcClass, srcInnerName);
        }
        String dstName;
        String dstInnerName = dstName = reader.nextCol();
        if (outerDstClass != null || (dstInnerName != null && outerSrcClass != null)) {
            if (dstInnerName == null) {
                dstInnerName = srcInnerName;
            }
            if (outerDstClass == null) {
                outerDstClass = outerSrcClass;
            }
            dstName = String.format("%s$%s", outerDstClass, dstInnerName);
        }
        readClassBody(reader, indent, srcName, dstName, commentSb, visitor);
    }
    
    private static void readClassBody(final ColumnFileReader reader, final int indent, final String srcClass, final String dstClass, final StringBuilder commentSb, final MappingVisitor visitor) throws IOException {
        boolean visited = false;
        int state = 0;
        while (reader.nextLine(indent + 1)) {
            if (reader.nextCol("CLASS")) {
                if (!visited || commentSb.length() > 0) {
                    visitClass(srcClass, dstClass, state, commentSb, visitor);
                    visited = true;
                }
                readClass(reader, indent + 1, srcClass, dstClass, commentSb, visitor);
                state = 0;
            }
            else if (reader.nextCol("COMMENT")) {
                readComment(reader, commentSb);
            }
            else {
                final boolean isMethod;
                if (!(isMethod = reader.nextCol("METHOD")) && !reader.nextCol("FIELD")) {
                    continue;
                }
                state = visitClass(srcClass, dstClass, state, commentSb, visitor);
                visited = true;
                if (state < 0) {
                    continue;
                }
                final String srcName = reader.nextCol();
                if (srcName == null || srcName.isEmpty()) {
                    throw new IOException("missing field-name-a in line " + reader.getLineNumber());
                }
                final String dstNameOrSrcDesc = reader.nextCol();
                if (dstNameOrSrcDesc == null || dstNameOrSrcDesc.isEmpty()) {
                    throw new IOException("missing field-desc-b in line " + reader.getLineNumber());
                }
                String srcDesc = reader.nextCol();
                String dstName;
                if (srcDesc == null) {
                    dstName = null;
                    srcDesc = dstNameOrSrcDesc;
                }
                else {
                    dstName = dstNameOrSrcDesc;
                }
                if (isMethod && visitor.visitMethod(srcName, srcDesc)) {
                    if (dstName != null && !dstName.isEmpty()) {
                        visitor.visitDstName(MappedElementKind.METHOD, 0, dstName);
                    }
                    readMethod(reader, indent, commentSb, visitor);
                }
                else {
                    if (isMethod || !visitor.visitField(srcName, srcDesc)) {
                        continue;
                    }
                    if (dstName != null && !dstName.isEmpty()) {
                        visitor.visitDstName(MappedElementKind.FIELD, 0, dstName);
                    }
                    readElement(reader, MappedElementKind.FIELD, indent, commentSb, visitor);
                }
            }
        }
        if (!visited || commentSb.length() > 0) {
            visitClass(srcClass, dstClass, state, commentSb, visitor);
        }
    }
    
    private static int visitClass(final String srcClass, final String dstClass, int state, final StringBuilder commentSb, final MappingVisitor visitor) throws IOException {
        if (state == 0) {
            boolean visitContent = visitor.visitClass(srcClass);
            if (visitContent) {
                if (dstClass != null && !dstClass.isEmpty()) {
                    visitor.visitDstName(MappedElementKind.CLASS, 0, dstClass);
                }
                visitContent = visitor.visitElementContent(MappedElementKind.CLASS);
            }
            state = (visitContent ? 1 : -1);
            if (commentSb.length() > 0) {
                if (state > 0) {
                    visitor.visitComment(MappedElementKind.CLASS, commentSb.toString());
                }
                commentSb.setLength();
            }
        }
        return state;
    }
    
    private static void readMethod(final ColumnFileReader reader, final int indent, final StringBuilder commentSb, final MappingVisitor visitor) throws IOException {
        if (!visitor.visitElementContent(MappedElementKind.METHOD)) {
            return;
        }
        while (reader.nextLine(indent + 2)) {
            if (reader.nextCol("COMMENT")) {
                readComment(reader, commentSb);
            }
            else {
                submitComment(MappedElementKind.METHOD, commentSb, visitor);
                if (!reader.nextCol("ARG")) {
                    continue;
                }
                final int lvIndex = reader.nextIntCol();
                if (lvIndex < 0) {
                    throw new IOException("missing/invalid parameter lv-index in line " + reader.getLineNumber());
                }
                if (!visitor.visitMethodArg(-1, lvIndex, null)) {
                    continue;
                }
                final String dstName = reader.nextCol();
                if (dstName != null && !dstName.isEmpty()) {
                    visitor.visitDstName(MappedElementKind.METHOD_ARG, 0, dstName);
                }
                readElement(reader, MappedElementKind.METHOD_ARG, indent, commentSb, visitor);
            }
        }
        submitComment(MappedElementKind.METHOD, commentSb, visitor);
    }
    
    private static void readElement(final ColumnFileReader reader, final MappedElementKind kind, final int indent, final StringBuilder commentSb, final MappingVisitor visitor) throws IOException {
        if (!visitor.visitElementContent(kind)) {
            return;
        }
        while (reader.nextLine(indent + kind.level + 1)) {
            if (reader.nextCol("COMMENT")) {
                readComment(reader, commentSb);
            }
        }
        submitComment(kind, commentSb, visitor);
    }
    
    private static void readComment(final ColumnFileReader reader, final StringBuilder commentSb) throws IOException {
        if (commentSb.length() > 0) {
            commentSb.append('\n');
        }
        final String comment = reader.nextCols(true);
        if (comment != null) {
            commentSb.append(comment);
        }
    }
    
    private static void submitComment(final MappedElementKind kind, final StringBuilder commentSb, final MappingVisitor visitor) throws IOException {
        if (commentSb.length() == 0) {
            return;
        }
        visitor.visitComment(kind, commentSb.toString());
        commentSb.setLength();
    }
}
