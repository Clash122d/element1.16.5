// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.srg;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.MappingFormat;
import java.io.CharArrayReader;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.util.Arrays;
import java.util.ArrayList;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.ColumnFileReader;
import java.util.List;
import java.io.Reader;

public final class TsrgFileReader
{
    private TsrgFileReader() {
    }
    
    public static List<String> getNamespaces(final Reader reader) throws IOException {
        return getNamespaces(new ColumnFileReader(reader, ' '));
    }
    
    private static List<String> getNamespaces(final ColumnFileReader reader) throws IOException {
        if (reader.nextCol("tsrg2")) {
            final List<String> ret = new ArrayList<String>();
            String ns;
            while ((ns = reader.nextCol()) != null) {
                ret.add(ns);
            }
            return ret;
        }
        return Arrays.asList("source", "target");
    }
    
    public static void read(final Reader reader, final MappingVisitor visitor) throws IOException {
        read(reader, "source", "target", visitor);
    }
    
    public static void read(final Reader r, final String sourceNs, final String targetNs, final MappingVisitor visitor) throws IOException {
        CharArrayReader parentReader = null;
        ColumnFileReader reader;
        if (visitor.getFlags().contains(MappingFlag.NEEDS_MULTIPLE_PASSES)) {
            char[] buffer;
            int pos;
            int len;
            for (buffer = new char[100000], pos = 0; (len = r.read(buffer, pos, buffer.length - pos)) >= 0; buffer = Arrays.copyOf(buffer, buffer.length * 2)) {
                pos += len;
                if (pos == buffer.length) {}
            }
            parentReader = new CharArrayReader(buffer, 0, pos);
            reader = new ColumnFileReader(parentReader, ' ');
        }
        else {
            reader = new ColumnFileReader(r, ' ');
        }
        MappingFormat format = MappingFormat.TSRG_FILE;
        if (reader.nextCol("tsrg2")) {
            format = MappingFormat.TSRG_2_FILE;
        }
        String srcNamespace;
        List<String> dstNamespaces;
        if (format == MappingFormat.TSRG_2_FILE) {
            srcNamespace = reader.nextCol();
            dstNamespaces = new ArrayList<String>();
            String dstNamespace;
            while ((dstNamespace = reader.nextCol()) != null) {
                dstNamespaces.add(dstNamespace);
            }
            reader.nextLine(0);
        }
        else {
            srcNamespace = sourceNs;
            dstNamespaces = Collections.singletonList(targetNs);
        }
        final int dstNsCount = dstNamespaces.size();
        final List<String> nameTmp = (dstNamespaces.size() > 1) ? new ArrayList<String>(dstNamespaces.size() - 1) : null;
        while (true) {
            final boolean visitHeader = visitor.visitHeader();
            if (visitHeader) {
                visitor.visitNamespaces(srcNamespace, dstNamespaces);
            }
            if (visitor.visitContent()) {
                String lastClass = null;
                boolean visitLastClass = false;
                do {
                    if (reader.hasExtraIndents()) {
                        continue;
                    }
                    reader.mark();
                    final String line = reader.nextCols(false);
                    if (line == null && reader.isAtEof()) {
                        continue;
                    }
                    reader.reset();
                    final String[] parts = line.split("((?<= )|(?= ))");
                    if (format != MappingFormat.TSRG_2_FILE && parts.length >= 4 && !parts[3].startsWith("#")) {
                        format = MappingFormat.CSRG_FILE;
                        final String clsName = parts[0];
                        if (clsName.isEmpty()) {
                            throw new IOException("missing class-name-a in line " + reader.getLineNumber());
                        }
                        if (!clsName.equals(lastClass)) {
                            lastClass = clsName;
                            visitLastClass = (visitor.visitClass(clsName) && visitor.visitElementContent(MappedElementKind.CLASS));
                        }
                        if (!visitLastClass) {
                            continue;
                        }
                        if (parts.length >= 6 && !parts[5].startsWith("#")) {
                            final String dstName = (parts.length == 6) ? null : parts[6];
                            if (dstName == null || dstName.isEmpty() || dstName.startsWith("#")) {
                                throw new IOException("missing method-name-b in line " + reader.getLineNumber());
                            }
                            if (!visitor.visitMethod(parts[2], parts[4])) {
                                continue;
                            }
                            visitor.visitDstName(MappedElementKind.METHOD, 0, dstName);
                        }
                        else {
                            if (parts.length < 4) {
                                throw new IllegalStateException("invalid CSRG line: " + line);
                            }
                            final String dstName = (parts.length == 4) ? null : parts[4];
                            if (dstName == null || dstName.isEmpty() || dstName.startsWith("#")) {
                                throw new IOException("missing field-name-b in line " + reader.getLineNumber());
                            }
                            if (!visitor.visitField(parts[2], null)) {
                                continue;
                            }
                            visitor.visitDstName(MappedElementKind.FIELD, 0, dstName);
                        }
                    }
                    else {
                        final String srcName = reader.nextCol();
                        if (srcName == null) {
                            continue;
                        }
                        if (srcName.endsWith("/")) {
                            continue;
                        }
                        if (srcName.isEmpty()) {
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
                        visitLastClass = readClass(reader, format == MappingFormat.TSRG_2_FILE, dstNsCount, nameTmp, visitor);
                    }
                } while (reader.nextLine(0));
            }
            if (visitor.visitEnd()) {
                return;
            }
            if (parentReader == null) {
                throw new IllegalStateException("repeated visitation requested without NEEDS_MULTIPLE_PASSES");
            }
            parentReader.reset();
            reader = new ColumnFileReader(parentReader, ' ');
        }
    }
    
    private static boolean readClass(final ColumnFileReader reader, final boolean isTsrg2, final int dstNsCount, final List<String> nameTmp, final MappingVisitor visitor) throws IOException {
        readDstNames(reader, MappedElementKind.CLASS, 0, dstNsCount, visitor);
        if (!visitor.visitElementContent(MappedElementKind.CLASS)) {
            return false;
        }
        while (reader.nextLine(1)) {
            if (reader.hasExtraIndents()) {
                continue;
            }
            final String srcName = reader.nextCol();
            if (srcName == null || srcName.isEmpty()) {
                throw new IOException("missing name-a in line " + reader.getLineNumber());
            }
            final String arg = reader.nextCol();
            if (arg == null) {
                throw new IOException("missing desc/name-b in line " + reader.getLineNumber());
            }
            if (arg.startsWith("(")) {
                if (!visitor.visitMethod(srcName, arg)) {
                    continue;
                }
                readMethod(reader, dstNsCount, visitor);
            }
            else if (!isTsrg2) {
                if (!visitor.visitField(srcName, null)) {
                    continue;
                }
                if (arg.isEmpty()) {
                    throw new IOException("missing field-name-b in line " + reader.getLineNumber());
                }
                visitor.visitDstName(MappedElementKind.FIELD, 0, arg);
                readElement(reader, MappedElementKind.FIELD, 1, dstNsCount, visitor);
            }
            else {
                for (int i = 0; i < dstNsCount - 1; ++i) {
                    final String name = reader.nextCol();
                    if (name == null) {
                        throw new IOException("missing name columns in line " + reader.getLineNumber());
                    }
                    if (name.isEmpty()) {
                        throw new IOException("missing destination name in line " + reader.getLineNumber());
                    }
                    nameTmp.add(name);
                }
                final String lastName = reader.nextCol();
                int offset;
                String desc;
                if (lastName == null) {
                    offset = 1;
                    desc = null;
                }
                else {
                    offset = 0;
                    desc = arg;
                    if (desc.isEmpty()) {
                        throw new IOException("empty field desc in line " + reader.getLineNumber());
                    }
                }
                if (visitor.visitField(srcName, desc)) {
                    if (lastName == null && !arg.isEmpty()) {
                        visitor.visitDstName(MappedElementKind.FIELD, 0, arg);
                    }
                    for (int j = 0; j < dstNsCount - 1; ++j) {
                        final String name2 = nameTmp.get(j);
                        if (!name2.isEmpty()) {
                            visitor.visitDstName(MappedElementKind.FIELD, j + offset, name2);
                        }
                    }
                    if (lastName != null && !lastName.isEmpty()) {
                        visitor.visitDstName(MappedElementKind.FIELD, dstNsCount - 1, lastName);
                    }
                    visitor.visitElementContent(MappedElementKind.FIELD);
                }
                if (nameTmp == null) {
                    continue;
                }
                nameTmp.clear();
            }
        }
        return true;
    }
    
    private static void readMethod(final ColumnFileReader reader, final int dstNsCount, final MappingVisitor visitor) throws IOException {
        readDstNames(reader, MappedElementKind.METHOD, 0, dstNsCount, visitor);
        if (!visitor.visitElementContent(MappedElementKind.METHOD)) {
            return;
        }
        while (reader.nextLine(2)) {
            if (reader.hasExtraIndents()) {
                continue;
            }
            if (reader.nextCol("static")) {
                continue;
            }
            final int lvIndex = reader.nextIntCol();
            if (lvIndex < 0) {
                throw new IOException("missing/invalid parameter lv-index in line " + reader.getLineNumber());
            }
            String srcName = reader.nextCol();
            if (srcName == null) {
                throw new IOException("missing var-name-a column in line " + reader.getLineNumber());
            }
            if (srcName.isEmpty()) {
                srcName = null;
            }
            if (!visitor.visitMethodArg(-1, lvIndex, srcName)) {
                continue;
            }
            readElement(reader, MappedElementKind.METHOD_ARG, 0, dstNsCount, visitor);
        }
    }
    
    private static void readElement(final ColumnFileReader reader, final MappedElementKind kind, final int dstNsOffset, final int dstNsCount, final MappingVisitor visitor) throws IOException {
        readDstNames(reader, kind, dstNsOffset, dstNsCount, visitor);
        visitor.visitElementContent(kind);
    }
    
    private static void readDstNames(final ColumnFileReader reader, final MappedElementKind subjectKind, final int dstNsOffset, final int dstNsCount, final MappingVisitor visitor) throws IOException {
        for (int dstNs = dstNsOffset; dstNs < dstNsCount; ++dstNs) {
            final String name = reader.nextCol();
            if (name == null) {
                throw new IOException("missing name columns in line " + reader.getLineNumber());
            }
            if (name.isEmpty()) {
                throw new IOException("missing destination name in line " + reader.getLineNumber());
            }
            visitor.visitDstName(subjectKind, dstNs, name);
        }
    }
}
