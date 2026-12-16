// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.proguard;

import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappedElementKind;
import java.util.Collections;
import java.io.CharArrayReader;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingFlag;
import java.io.BufferedReader;
import java.io.IOException;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.MappingVisitor;
import java.io.Reader;

public final class ProGuardFileReader
{
    private ProGuardFileReader() {
    }
    
    public static void read(final Reader reader, final MappingVisitor visitor) throws IOException {
        read(reader, "source", "target", visitor);
    }
    
    public static void read(final Reader reader, final String sourceNs, final String targetNs, final MappingVisitor visitor) throws IOException {
        final BufferedReader br = (BufferedReader)((reader instanceof BufferedReader) ? reader : new BufferedReader(reader));
        read(br, sourceNs, targetNs, visitor);
    }
    
    private static void read(BufferedReader reader, final String sourceNs, final String targetNs, final MappingVisitor visitor) throws IOException {
        CharArrayReader parentReader = null;
        if (visitor.getFlags().contains(MappingFlag.NEEDS_MULTIPLE_PASSES)) {
            char[] buffer;
            int pos;
            int len;
            for (buffer = new char[100000], pos = 0; (len = reader.read(buffer, pos, buffer.length - pos)) >= 0; buffer = Arrays.copyOf(buffer, buffer.length * 2)) {
                pos += len;
                if (pos == buffer.length) {}
            }
            parentReader = new CharArrayReader(buffer, 0, pos);
            reader = new BufferedReader(parentReader);
        }
        StringBuilder tmp = null;
        while (true) {
            final boolean visitHeader = visitor.visitHeader();
            if (visitHeader) {
                visitor.visitNamespaces(sourceNs, Collections.singletonList(targetNs));
            }
            if (visitor.visitContent()) {
                if (tmp == null) {
                    tmp = new StringBuilder();
                }
                boolean visitClass = false;
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (!line.isEmpty()) {
                        if (line.startsWith("#")) {
                            continue;
                        }
                        if (line.endsWith(":")) {
                            final int pos2 = line.indexOf(" -> ");
                            if (pos2 < 0) {
                                throw new IOException("invalid proguard line (invalid separator): " + line);
                            }
                            if (pos2 == 0) {
                                throw new IOException("invalid proguard line (empty src class): " + line);
                            }
                            if (pos2 + 4 + 1 >= line.length()) {
                                throw new IOException("invalid proguard line (empty dst class): " + line);
                            }
                            final String name = line.substring(0, pos2).replace('.', '/');
                            visitClass = visitor.visitClass(name);
                            if (!visitClass) {
                                continue;
                            }
                            final String mappedName = line.substring(pos2 + 4, line.length() - 1).replace('.', '/');
                            visitor.visitDstName(MappedElementKind.CLASS, 0, mappedName);
                            visitClass = visitor.visitElementContent(MappedElementKind.CLASS);
                        }
                        else {
                            if (!visitClass) {
                                continue;
                            }
                            final String[] parts = line.split(" ");
                            if (parts.length != 4) {
                                throw new IOException("invalid proguard line (extra columns): " + line);
                            }
                            if (parts[0].isEmpty()) {
                                throw new IOException("invalid proguard line (empty type): " + line);
                            }
                            if (parts[1].isEmpty()) {
                                throw new IOException("invalid proguard line (empty src member): " + line);
                            }
                            if (!parts[2].equals("->")) {
                                throw new IOException("invalid proguard line (invalid separator): " + line);
                            }
                            if (parts[3].isEmpty()) {
                                throw new IOException("invalid proguard line (empty dst member): " + line);
                            }
                            if (parts[1].indexOf(40) < 0) {
                                final String name = parts[1];
                                final String desc = pgTypeToAsm(parts[0], tmp);
                                if (!visitor.visitField(name, desc)) {
                                    continue;
                                }
                                final String mappedName2 = parts[3];
                                visitor.visitDstName(MappedElementKind.FIELD, 0, mappedName2);
                                visitor.visitElementContent(MappedElementKind.FIELD);
                            }
                            else {
                                final String part0 = parts[0];
                                int pos3 = part0.indexOf(58);
                                String retType;
                                if (pos3 == -1) {
                                    retType = part0;
                                }
                                else {
                                    final int pos4 = part0.indexOf(58, pos3 + 1);
                                    assert pos4 != -1;
                                    retType = part0.substring(pos4 + 1);
                                }
                                final String part2 = parts[1];
                                pos3 = part2.indexOf(40);
                                final int pos5 = part2.indexOf(41, pos3 + 1);
                                assert pos5 != -1;
                                if (part2.lastIndexOf(46, pos3 - 1) >= 0 || part2.length() != pos5 + 1) {
                                    continue;
                                }
                                final String name2 = part2.substring(0, pos3);
                                final String argDesc = part2.substring(pos3, pos5 + 1);
                                final String desc2 = pgDescToAsm(argDesc, retType, tmp);
                                if (!visitor.visitMethod(name2, desc2)) {
                                    continue;
                                }
                                final String mappedName3 = parts[3];
                                visitor.visitDstName(MappedElementKind.METHOD, 0, mappedName3);
                                visitor.visitElementContent(MappedElementKind.METHOD);
                            }
                        }
                    }
                }
            }
            if (visitor.visitEnd()) {
                return;
            }
            if (parentReader == null) {
                throw new IllegalStateException("repeated visitation requested without NEEDS_MULTIPLE_PASSES");
            }
            parentReader.reset();
            reader = new BufferedReader(parentReader);
        }
    }
    
    private static String pgDescToAsm(final String pgArgDesc, final String pgRetType, final StringBuilder tmp) {
        tmp.setLength();
        tmp.append('(');
        if (pgArgDesc.length() > 2) {
            int startPos = 1;
            boolean abort = false;
            do {
                int endPos = pgArgDesc.indexOf(44, startPos);
                if (endPos < 0) {
                    endPos = pgArgDesc.length() - 1;
                    abort = true;
                }
                appendPgTypeToAsm(pgArgDesc.substring(startPos, endPos), tmp);
                startPos = endPos + 1;
            } while (!abort);
        }
        tmp.append(')');
        if (pgRetType != null) {
            appendPgTypeToAsm(pgRetType, tmp);
        }
        return tmp.toString();
    }
    
    private static String pgTypeToAsm(final String type, final StringBuilder tmp) {
        tmp.setLength();
        appendPgTypeToAsm(type, tmp);
        return tmp.toString();
    }
    
    private static void appendPgTypeToAsm(String type, final StringBuilder out) {
        assert !type.isEmpty();
        final int arrayStart = type.indexOf(91);
        if (arrayStart != -1) {
            assert type.substring(arrayStart).matches("(\\[\\])+");
            for (int arrayDimensions = (type.length() - arrayStart) / 2, i = 0; i < arrayDimensions; ++i) {
                out.append('[');
            }
            type = type.substring(0, arrayStart);
        }
        final String s = type;
        switch (s) {
            case "void": {
                out.append('V');
                break;
            }
            case "boolean": {
                out.append('Z');
                break;
            }
            case "char": {
                out.append('C');
                break;
            }
            case "byte": {
                out.append('B');
                break;
            }
            case "short": {
                out.append('S');
                break;
            }
            case "int": {
                out.append('I');
                break;
            }
            case "float": {
                out.append('F');
                break;
            }
            case "long": {
                out.append('J');
                break;
            }
            case "double": {
                out.append('D');
                break;
            }
            default: {
                out.append('L');
                out.append(type.replace('.', '/'));
                out.append(';');
                break;
            }
        }
    }
}
