// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.tiny;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.util.ArrayList;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.ColumnFileReader;
import java.util.List;
import java.io.Reader;

public final class Tiny2FileReader
{
    private Tiny2FileReader() {
    }
    
    public static List<String> getNamespaces(final Reader reader) throws IOException {
        return getNamespaces(new ColumnFileReader(reader, '\t'));
    }
    
    private static List<String> getNamespaces(final ColumnFileReader reader) throws IOException {
        if (!reader.nextCol("tiny") || reader.nextIntCol() != 2 || reader.nextIntCol() < 0) {
            throw new IOException("invalid/unsupported tiny file: no tiny 2 header");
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
    
    private static void read(final ColumnFileReader reader, final MappingVisitor visitor) throws IOException {
        if (!reader.nextCol("tiny") || reader.nextIntCol() != 2 || reader.nextIntCol() < 0) {
            throw new IOException("invalid/unsupported tiny file: no tiny 2 header");
        }
        final String srcNamespace = reader.nextCol();
        final List<String> dstNamespaces = new ArrayList<String>();
        String dstNamespace;
        while ((dstNamespace = reader.nextCol()) != null) {
            dstNamespaces.add(dstNamespace);
        }
        final int dstNsCount = dstNamespaces.size();
        if (visitor.getFlags().contains(MappingFlag.NEEDS_MULTIPLE_PASSES)) {
            reader.mark();
        }
        boolean firstIteration = true;
        boolean escapeNames = false;
        while (true) {
            final boolean visitHeader = visitor.visitHeader();
            if (visitHeader) {
                visitor.visitNamespaces(srcNamespace, dstNamespaces);
            }
            if (visitHeader || firstIteration) {
                while (reader.nextLine(1)) {
                    if (!visitHeader) {
                        if (escapeNames || !reader.nextCol("escaped-names")) {
                            continue;
                        }
                        escapeNames = true;
                    }
                    else {
                        final String key = reader.nextCol();
                        if (key == null) {
                            throw new IOException("missing property key in line " + reader.getLineNumber());
                        }
                        final String value = reader.nextEscapedCol();
                        if (key.equals("escaped-names")) {
                            escapeNames = true;
                        }
                        visitor.visitMetadata(key, value);
                    }
                }
            }
            if (visitor.visitContent()) {
                while (reader.nextLine(0)) {
                    if (reader.nextCol("c")) {
                        final String srcName = reader.nextCol(escapeNames);
                        if (srcName == null || srcName.isEmpty()) {
                            throw new IOException("missing class-name-a in line " + reader.getLineNumber());
                        }
                        if (!visitor.visitClass(srcName)) {
                            continue;
                        }
                        readClass(reader, dstNsCount, escapeNames, visitor);
                    }
                }
            }
            if (visitor.visitEnd()) {
                return;
            }
            reader.reset();
            firstIteration = false;
        }
    }
    
    private static void readClass(final ColumnFileReader reader, final int dstNsCount, final boolean escapeNames, final MappingVisitor visitor) throws IOException {
        readDstNames(reader, MappedElementKind.CLASS, dstNsCount, escapeNames, visitor);
        if (!visitor.visitElementContent(MappedElementKind.CLASS)) {
            return;
        }
        while (reader.nextLine(1)) {
            if (reader.nextCol("f")) {
                final String srcDesc = reader.nextCol(escapeNames);
                if (srcDesc == null || srcDesc.isEmpty()) {
                    throw new IOException("missing field-desc-a in line " + reader.getLineNumber());
                }
                final String srcName = reader.nextCol(escapeNames);
                if (srcName == null || srcName.isEmpty()) {
                    throw new IOException("missing field-name-a in line " + reader.getLineNumber());
                }
                if (!visitor.visitField(srcName, srcDesc)) {
                    continue;
                }
                readElement(reader, MappedElementKind.FIELD, dstNsCount, escapeNames, visitor);
            }
            else if (reader.nextCol("m")) {
                final String srcDesc = reader.nextCol(escapeNames);
                if (srcDesc == null || srcDesc.isEmpty()) {
                    throw new IOException("missing method-desc-a in line " + reader.getLineNumber());
                }
                final String srcName = reader.nextCol(escapeNames);
                if (srcName == null || srcName.isEmpty()) {
                    throw new IOException("missing method-name-a in line " + reader.getLineNumber());
                }
                if (!visitor.visitMethod(srcName, srcDesc)) {
                    continue;
                }
                readMethod(reader, dstNsCount, escapeNames, visitor);
            }
            else {
                if (!reader.nextCol("c")) {
                    continue;
                }
                readComment(reader, MappedElementKind.CLASS, visitor);
            }
        }
    }
    
    private static void readMethod(final ColumnFileReader reader, final int dstNsCount, final boolean escapeNames, final MappingVisitor visitor) throws IOException {
        readDstNames(reader, MappedElementKind.METHOD, dstNsCount, escapeNames, visitor);
        if (!visitor.visitElementContent(MappedElementKind.METHOD)) {
            return;
        }
        while (reader.nextLine(2)) {
            if (reader.nextCol("p")) {
                final int lvIndex = reader.nextIntCol();
                if (lvIndex < 0) {
                    throw new IOException("missing/invalid parameter lv-index in line " + reader.getLineNumber());
                }
                String srcName = reader.nextCol(escapeNames);
                if (srcName == null) {
                    throw new IOException("missing var-name-a column in line " + reader.getLineNumber());
                }
                if (srcName.isEmpty()) {
                    srcName = null;
                }
                if (!visitor.visitMethodArg(-1, lvIndex, srcName)) {
                    continue;
                }
                readElement(reader, MappedElementKind.METHOD_ARG, dstNsCount, escapeNames, visitor);
            }
            else if (reader.nextCol("v")) {
                final int lvIndex = reader.nextIntCol();
                if (lvIndex < 0) {
                    throw new IOException("missing/invalid variable lv-index in line " + reader.getLineNumber());
                }
                final int startOpIdx = reader.nextIntCol();
                if (startOpIdx < 0) {
                    throw new IOException("missing/invalid variable lv-start-offset in line " + reader.getLineNumber());
                }
                final int lvtRowIndex = reader.nextIntCol();
                String srcName2 = reader.nextCol(escapeNames);
                if (srcName2 == null) {
                    throw new IOException("missing var-name-a column in line " + reader.getLineNumber());
                }
                if (srcName2.isEmpty()) {
                    srcName2 = null;
                }
                if (!visitor.visitMethodVar(lvtRowIndex, lvIndex, startOpIdx, -1, srcName2)) {
                    continue;
                }
                readElement(reader, MappedElementKind.METHOD_VAR, dstNsCount, escapeNames, visitor);
            }
            else {
                if (!reader.nextCol("c")) {
                    continue;
                }
                readComment(reader, MappedElementKind.METHOD, visitor);
            }
        }
    }
    
    private static void readElement(final ColumnFileReader reader, final MappedElementKind kind, final int dstNsCount, final boolean escapeNames, final MappingVisitor visitor) throws IOException {
        readDstNames(reader, kind, dstNsCount, escapeNames, visitor);
        if (!visitor.visitElementContent(kind)) {
            return;
        }
        while (reader.nextLine(kind.level + 1)) {
            if (reader.nextCol("c")) {
                readComment(reader, kind, visitor);
            }
        }
    }
    
    private static void readComment(final ColumnFileReader reader, final MappedElementKind subjectKind, final MappingVisitor visitor) throws IOException {
        final String comment = reader.nextEscapedCol();
        if (comment == null) {
            throw new IOException("missing comment in line " + reader.getLineNumber());
        }
        visitor.visitComment(subjectKind, comment);
    }
    
    private static void readDstNames(final ColumnFileReader reader, final MappedElementKind subjectKind, final int dstNsCount, final boolean escapeNames, final MappingVisitor visitor) throws IOException {
        for (int dstNs = 0; dstNs < dstNsCount; ++dstNs) {
            final String name = reader.nextCol(escapeNames);
            if (name == null) {
                throw new IOException("missing name columns in line " + reader.getLineNumber());
            }
            if (!name.isEmpty()) {
                visitor.visitDstName(subjectKind, dstNs, name);
            }
        }
    }
}
