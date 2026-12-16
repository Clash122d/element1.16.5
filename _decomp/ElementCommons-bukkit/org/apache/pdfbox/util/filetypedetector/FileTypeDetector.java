// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util.filetypedetector;

import org.apache.pdfbox.util.Charsets;
import java.io.IOException;
import java.io.BufferedInputStream;

public final class FileTypeDetector
{
    private static final ByteTrie<FileType> root;
    
    private FileTypeDetector() {
    }
    
    public static FileType detectFileType(final BufferedInputStream inputStream) throws IOException {
        if (!inputStream.markSupported()) {
            throw new IOException("Stream must support mark/reset");
        }
        final int maxByteCount = FileTypeDetector.root.getMaxDepth();
        inputStream.mark(maxByteCount);
        final byte[] bytes = new byte[maxByteCount];
        final int bytesRead = inputStream.read(bytes);
        if (bytesRead == -1) {
            throw new IOException("Stream ended before file's magic number could be determined.");
        }
        inputStream.reset();
        return FileTypeDetector.root.find(bytes);
    }
    
    public static FileType detectFileType(final byte[] fileBytes) throws IOException {
        return FileTypeDetector.root.find(fileBytes);
    }
    
    static {
        (root = new ByteTrie<FileType>()).setDefaultValue(FileType.UNKNOWN);
        FileTypeDetector.root.addPath(FileType.JPEG, new byte[][] { { -1, -40 } });
        FileTypeDetector.root.addPath(FileType.TIFF, new byte[][] { "II".getBytes(Charsets.ISO_8859_1), { 42, 0 } });
        FileTypeDetector.root.addPath(FileType.TIFF, new byte[][] { "MM".getBytes(Charsets.ISO_8859_1), { 0, 42 } });
        FileTypeDetector.root.addPath(FileType.PSD, new byte[][] { "8BPS".getBytes(Charsets.ISO_8859_1) });
        FileTypeDetector.root.addPath(FileType.PNG, new byte[][] { { -119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82 } });
        FileTypeDetector.root.addPath(FileType.BMP, new byte[][] { "BM".getBytes(Charsets.ISO_8859_1) });
        FileTypeDetector.root.addPath(FileType.GIF, new byte[][] { "GIF87a".getBytes(Charsets.ISO_8859_1) });
        FileTypeDetector.root.addPath(FileType.GIF, new byte[][] { "GIF89a".getBytes(Charsets.ISO_8859_1) });
        FileTypeDetector.root.addPath(FileType.ICO, new byte[][] { { 0, 0, 1, 0 } });
        FileTypeDetector.root.addPath(FileType.PCX, new byte[][] { { 10, 0, 1 } });
        FileTypeDetector.root.addPath(FileType.PCX, new byte[][] { { 10, 2, 1 } });
        FileTypeDetector.root.addPath(FileType.PCX, new byte[][] { { 10, 3, 1 } });
        FileTypeDetector.root.addPath(FileType.PCX, new byte[][] { { 10, 5, 1 } });
        FileTypeDetector.root.addPath(FileType.RIFF, new byte[][] { "RIFF".getBytes(Charsets.ISO_8859_1) });
        FileTypeDetector.root.addPath(FileType.CRW, new byte[][] { "II".getBytes(Charsets.ISO_8859_1), { 26, 0, 0, 0 }, "HEAPCCDR".getBytes(Charsets.ISO_8859_1) });
        FileTypeDetector.root.addPath(FileType.CR2, new byte[][] { "II".getBytes(Charsets.ISO_8859_1), { 42, 0, 16, 0, 0, 0, 67, 82 } });
        FileTypeDetector.root.addPath(FileType.NEF, new byte[][] { "MM".getBytes(Charsets.ISO_8859_1), { 0, 42, 0, 0, 0, -128, 0 } });
        FileTypeDetector.root.addPath(FileType.ORF, new byte[][] { "IIRO".getBytes(Charsets.ISO_8859_1), { 8, 0 } });
        FileTypeDetector.root.addPath(FileType.ORF, new byte[][] { "IIRS".getBytes(Charsets.ISO_8859_1), { 8, 0 } });
        FileTypeDetector.root.addPath(FileType.RAF, new byte[][] { "FUJIFILMCCD-RAW".getBytes(Charsets.ISO_8859_1) });
        FileTypeDetector.root.addPath(FileType.RW2, new byte[][] { "II".getBytes(Charsets.ISO_8859_1), { 85, 0 } });
    }
}
