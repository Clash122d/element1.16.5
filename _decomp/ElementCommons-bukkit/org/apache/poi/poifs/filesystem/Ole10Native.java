// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.filesystem;

import java.nio.charset.StandardCharsets;
import java.io.ByteArrayOutputStream;
import org.apache.poi.util.LittleEndianOutputStream;
import java.io.OutputStream;
import org.apache.poi.util.StringUtil;
import java.io.ByteArrayInputStream;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.util.LittleEndianByteArrayInputStream;
import java.io.InputStream;
import org.apache.poi.util.IOUtils;
import java.io.IOException;
import java.nio.charset.Charset;

public class Ole10Native
{
    public static final String OLE10_NATIVE = "\u0001Ole10Native";
    private static final Charset ISO1;
    private static final int MAX_RECORD_LENGTH = 100000000;
    private static final int MAX_STRING_LENGTH = 1024;
    private static final byte[] OLE_MARKER_BYTES;
    private static final String OLE_MARKER_NAME = "\u0001Ole";
    private int totalSize;
    private short flags1;
    private String label;
    private String fileName;
    private short flags2;
    private short unknown1;
    private String command;
    private byte[] dataBuffer;
    private String command2;
    private String label2;
    private String fileName2;
    private EncodingMode mode;
    
    public static Ole10Native createFromEmbeddedOleObject(final POIFSFileSystem poifs) throws IOException, Ole10NativeException {
        return createFromEmbeddedOleObject(poifs.getRoot());
    }
    
    public static Ole10Native createFromEmbeddedOleObject(final DirectoryNode directory) throws IOException, Ole10NativeException {
        final DocumentEntry nativeEntry = (DocumentEntry)directory.getEntry("\u0001Ole10Native");
        try (final DocumentInputStream dis = directory.createDocumentInputStream(nativeEntry)) {
            final byte[] data = IOUtils.toByteArray(dis, nativeEntry.getSize(), 100000000);
            return new Ole10Native(data, 0);
        }
    }
    
    public Ole10Native(final String label, final String filename, final String command, final byte[] data) {
        this.flags1 = 2;
        this.unknown1 = 3;
        this.setLabel(label);
        this.setFileName(filename);
        this.setCommand(command);
        this.command2 = command;
        this.setDataBuffer(data);
        this.mode = EncodingMode.parsed;
    }
    
    public Ole10Native(final byte[] data, final int offset) throws Ole10NativeException {
        this.flags1 = 2;
        this.unknown1 = 3;
        final LittleEndianByteArrayInputStream leis = new LittleEndianByteArrayInputStream(data, offset);
        this.totalSize = leis.readInt();
        leis.limit(this.totalSize + 4);
        leis.mark(0);
        try {
            this.flags1 = leis.readShort();
            if (this.flags1 == 2) {
                leis.mark(0);
                final boolean validFileName = !Character.isISOControl(leis.readByte());
                leis.reset();
                if (validFileName) {
                    this.readParsed(leis);
                }
                else {
                    this.readCompact(leis);
                }
            }
            else {
                leis.reset();
                this.readUnparsed(leis);
            }
        }
        catch (final IOException e) {
            throw new Ole10NativeException("Invalid Ole10Native", e);
        }
    }
    
    private void readParsed(final LittleEndianByteArrayInputStream leis) throws Ole10NativeException, IOException {
        this.mode = EncodingMode.parsed;
        this.label = readAsciiZ(leis);
        this.fileName = readAsciiZ(leis);
        this.flags2 = leis.readShort();
        this.unknown1 = leis.readShort();
        this.command = readAsciiLen(leis);
        this.dataBuffer = IOUtils.toByteArray(leis, leis.readInt(), 100000000);
        leis.mark(0);
        final short lowSize = leis.readShort();
        if (lowSize != 0) {
            leis.reset();
            this.command2 = readUtf16(leis);
            this.label2 = readUtf16(leis);
            this.fileName2 = readUtf16(leis);
        }
    }
    
    private void readCompact(final LittleEndianByteArrayInputStream leis) throws IOException {
        this.mode = EncodingMode.compact;
        this.dataBuffer = IOUtils.toByteArray(leis, this.totalSize - 2, 100000000);
    }
    
    private void readUnparsed(final LittleEndianByteArrayInputStream leis) throws IOException {
        this.mode = EncodingMode.unparsed;
        this.dataBuffer = IOUtils.toByteArray(leis, this.totalSize, 100000000);
    }
    
    public static void createOleMarkerEntry(final DirectoryEntry parent) throws IOException {
        if (!parent.hasEntry("\u0001Ole")) {
            parent.createDocument("\u0001Ole", new ByteArrayInputStream(Ole10Native.OLE_MARKER_BYTES));
        }
    }
    
    public static void createOleMarkerEntry(final POIFSFileSystem poifs) throws IOException {
        createOleMarkerEntry(poifs.getRoot());
    }
    
    private static String readAsciiZ(final LittleEndianInput is) throws Ole10NativeException {
        final byte[] buf = new byte[1024];
        for (int i = 0; i < buf.length; ++i) {
            if ((buf[i] = is.readByte()) == 0) {
                return StringUtil.getFromCompressedUnicode(buf, 0, i);
            }
        }
        throw new Ole10NativeException("AsciiZ string was not null terminated after 1024 bytes - Exiting.");
    }
    
    private static String readAsciiLen(final LittleEndianByteArrayInputStream leis) throws IOException {
        final int size = leis.readInt();
        final byte[] buf = IOUtils.toByteArray(leis, size, 1024);
        return (buf.length == 0) ? "" : StringUtil.getFromCompressedUnicode(buf, 0, size - 1);
    }
    
    private static String readUtf16(final LittleEndianByteArrayInputStream leis) throws IOException {
        final int size = leis.readInt();
        final byte[] buf = IOUtils.toByteArray(leis, size * 2, 1024);
        return StringUtil.getFromUnicodeLE(buf, 0, size);
    }
    
    public int getTotalSize() {
        return this.totalSize;
    }
    
    public short getFlags1() {
        return this.flags1;
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public String getFileName() {
        return this.fileName;
    }
    
    public short getFlags2() {
        return this.flags2;
    }
    
    public short getUnknown1() {
        return this.unknown1;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public int getDataSize() {
        return this.dataBuffer.length;
    }
    
    public byte[] getDataBuffer() {
        return this.dataBuffer;
    }
    
    public void writeOut(final OutputStream out) throws IOException {
        final LittleEndianOutputStream leosOut = new LittleEndianOutputStream(out);
        switch (this.mode) {
            case parsed: {
                final ByteArrayOutputStream bos = new ByteArrayOutputStream();
                try (final LittleEndianOutputStream leos = new LittleEndianOutputStream(bos)) {
                    leos.writeShort(this.getFlags1());
                    leos.write(this.getLabel().getBytes(Ole10Native.ISO1));
                    leos.write(0);
                    leos.write(this.getFileName().getBytes(Ole10Native.ISO1));
                    leos.write(0);
                    leos.writeShort(this.getFlags2());
                    leos.writeShort(this.getUnknown1());
                    leos.writeInt(this.getCommand().length() + 1);
                    leos.write(this.getCommand().getBytes(Ole10Native.ISO1));
                    leos.write(0);
                    leos.writeInt(this.getDataSize());
                    leos.write(this.getDataBuffer());
                    if (this.command2 == null || this.label2 == null || this.fileName2 == null) {
                        leos.writeShort(0);
                    }
                    else {
                        leos.writeUInt(this.command2.length());
                        leos.write(StringUtil.getToUnicodeLE(this.command2));
                        leos.writeUInt(this.label2.length());
                        leos.write(StringUtil.getToUnicodeLE(this.label2));
                        leos.writeUInt(this.fileName2.length());
                        leos.write(StringUtil.getToUnicodeLE(this.fileName2));
                    }
                }
                leosOut.writeInt(bos.size());
                bos.writeTo(out);
                break;
            }
            case compact: {
                leosOut.writeInt(this.getDataSize() + 2);
                leosOut.writeShort(this.getFlags1());
                out.write(this.getDataBuffer());
                break;
            }
            default: {
                leosOut.writeInt(this.getDataSize());
                out.write(this.getDataBuffer());
                break;
            }
        }
    }
    
    public void setFlags1(final short flags1) {
        this.flags1 = flags1;
    }
    
    public void setFlags2(final short flags2) {
        this.flags2 = flags2;
    }
    
    public void setLabel(final String label) {
        this.label = label;
    }
    
    public void setFileName(final String fileName) {
        this.fileName = fileName;
    }
    
    public void setCommand(final String command) {
        this.command = command;
    }
    
    public void setUnknown1(final short unknown1) {
        this.unknown1 = unknown1;
    }
    
    public void setDataBuffer(final byte[] dataBuffer) {
        this.dataBuffer = dataBuffer.clone();
    }
    
    public String getCommand2() {
        return this.command2;
    }
    
    public void setCommand2(final String command2) {
        this.command2 = command2;
    }
    
    public String getLabel2() {
        return this.label2;
    }
    
    public void setLabel2(final String label2) {
        this.label2 = label2;
    }
    
    public String getFileName2() {
        return this.fileName2;
    }
    
    public void setFileName2(final String fileName2) {
        this.fileName2 = fileName2;
    }
    
    static {
        ISO1 = StandardCharsets.ISO_8859_1;
        OLE_MARKER_BYTES = new byte[] { 1, 0, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 };
    }
    
    private enum EncodingMode
    {
        parsed, 
        unparsed, 
        compact;
    }
}
