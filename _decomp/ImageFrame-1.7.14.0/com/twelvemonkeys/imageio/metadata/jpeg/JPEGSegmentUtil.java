// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.jpeg;

import java.util.HashMap;
import com.twelvemonkeys.imageio.metadata.Entry;
import com.twelvemonkeys.imageio.metadata.Directory;
import java.util.Iterator;
import com.twelvemonkeys.imageio.color.ColorProfiles;
import com.twelvemonkeys.imageio.metadata.psd.PSDReader;
import com.twelvemonkeys.imageio.metadata.xmp.XMPReader;
import com.twelvemonkeys.imageio.stream.ByteArrayImageInputStream;
import com.twelvemonkeys.imageio.metadata.tiff.TIFFReader;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.ByteArrayOutputStream;
import javax.imageio.IIOException;
import java.nio.charset.StandardCharsets;
import java.io.EOFException;
import java.util.ArrayList;
import com.twelvemonkeys.lang.Validate;
import java.io.IOException;
import java.util.Collections;
import javax.imageio.stream.ImageInputStream;
import java.util.Map;
import java.util.List;

public final class JPEGSegmentUtil
{
    public static final List<String> ALL_IDS;
    public static final Map<Integer, List<String>> ALL_SEGMENTS;
    public static final Map<Integer, List<String>> APP_SEGMENTS;
    
    private JPEGSegmentUtil() {
    }
    
    public static List<JPEGSegment> readSegments(final ImageInputStream imageInputStream, final int i, final String o) throws IOException {
        return readSegments(imageInputStream, Collections.singletonMap(i, (o != null) ? Collections.singletonList(o) : JPEGSegmentUtil.ALL_IDS));
    }
    
    public static List<JPEGSegment> readSegments(final ImageInputStream imageInputStream, final Map<Integer, List<String>> map) throws IOException {
        readSOI(Validate.notNull(imageInputStream, "stream"));
        List<Object> emptyList = Collections.emptyList();
        try {
            JPEGSegment segment;
            do {
                segment = readSegment(imageInputStream, map);
                if (isRequested(segment, map)) {
                    if (emptyList == Collections.EMPTY_LIST) {
                        emptyList = new ArrayList<Object>();
                    }
                    emptyList.add(segment);
                }
            } while (!isImageDone(segment));
        }
        catch (final EOFException ex) {}
        return (List<JPEGSegment>)emptyList;
    }
    
    private static boolean isRequested(final JPEGSegment jpegSegment, final Map<Integer, List<String>> map) {
        return map.containsKey(jpegSegment.marker) && ((jpegSegment.identifier() == null && map.get(jpegSegment.marker) == null) || containsSafe(jpegSegment, map));
    }
    
    private static boolean containsSafe(final JPEGSegment jpegSegment, final Map<Integer, List<String>> map) {
        final List list = map.get(jpegSegment.marker);
        return list != null && list.contains(jpegSegment.identifier());
    }
    
    private static boolean isImageDone(final JPEGSegment jpegSegment) {
        return jpegSegment.marker == 65498 || jpegSegment.marker == 65497 || jpegSegment.marker == 65496;
    }
    
    static String asNullTerminatedAsciiString(final byte[] array, final int n) {
        for (int i = 0; i < array.length - n; ++i) {
            if (array[n + i] == 0 || i > 255) {
                return asAsciiString(array, n, n + i);
            }
        }
        return null;
    }
    
    static String asAsciiString(final byte[] bytes, final int offset, final int length) {
        return new String(bytes, offset, length, StandardCharsets.US_ASCII);
    }
    
    static void readSOI(final ImageInputStream imageInputStream) throws IOException {
        if (imageInputStream.readUnsignedShort() != 65496) {
            throw new IIOException("Not a JPEG stream");
        }
    }
    
    static JPEGSegment readSegment(final ImageInputStream imageInputStream, final Map<Integer, List<String>> map) throws IOException {
        int i = imageInputStream.readUnsignedByte();
        while (!isKnownJPEGMarker(i)) {
            while (i != 255) {
                i = imageInputStream.readUnsignedByte();
            }
            for (i = (0xFF00 | imageInputStream.readUnsignedByte()); i == 65535; i = (0xFF00 | imageInputStream.readUnsignedByte())) {}
        }
        if ((i >> 8 & 0xFF) != 0xFF) {
            throw new IIOException(String.format("Bad marker: %04x", i));
        }
        final int unsignedShort = imageInputStream.readUnsignedShort();
        byte[] byteArray;
        if (map.containsKey(i)) {
            byteArray = new byte[Math.max(0, unsignedShort - 2)];
            imageInputStream.readFully(byteArray);
        }
        else if (JPEGSegment.isAppSegmentMarker(i)) {
            final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(32);
            int read;
            while ((read = imageInputStream.read()) > 0) {
                byteArrayOutputStream.write(read);
            }
            byteArray = byteArrayOutputStream.toByteArray();
            imageInputStream.skipBytes(unsignedShort - 3 - byteArray.length);
        }
        else {
            byteArray = null;
            imageInputStream.skipBytes(unsignedShort - 2);
        }
        return new JPEGSegment(i, byteArray, unsignedShort);
    }
    
    public static boolean isKnownJPEGMarker(final int n) {
        switch (n) {
            case 65281:
            case 65472:
            case 65473:
            case 65474:
            case 65475:
            case 65476:
            case 65477:
            case 65478:
            case 65479:
            case 65481:
            case 65482:
            case 65483:
            case 65484:
            case 65485:
            case 65486:
            case 65487:
            case 65496:
            case 65497:
            case 65498:
            case 65499:
            case 65500:
            case 65501:
            case 65502:
            case 65503:
            case 65504:
            case 65505:
            case 65506:
            case 65507:
            case 65508:
            case 65509:
            case 65510:
            case 65511:
            case 65512:
            case 65513:
            case 65514:
            case 65515:
            case 65516:
            case 65517:
            case 65518:
            case 65519:
            case 65527:
            case 65528:
            case 65534: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public static void main(final String[] array) throws IOException {
        for (final String s : array) {
            if (array.length > 1) {
                System.out.println("File: " + s);
                System.out.println("------");
            }
            for (final JPEGSegment obj : readSegments(ImageIO.createImageInputStream(new File(s)), JPEGSegmentUtil.ALL_SEGMENTS)) {
                System.err.println("segment: " + obj);
                if ("Exif".equals(obj.identifier())) {
                    System.err.println("EXIF: " + new TIFFReader().read(new ByteArrayImageInputStream(obj.data, obj.offset() + 1, obj.length() - 1)));
                }
                else if ("http://ns.adobe.com/xap/1.0/".equals(obj.identifier())) {
                    System.err.println("XMP: " + new XMPReader().read(new ByteArrayImageInputStream(obj.data, obj.offset(), obj.length())));
                    System.err.println(TIFFReader.HexDump.dump(obj.data));
                }
                else if ("Photoshop 3.0".equals(obj.identifier())) {
                    final Directory read = new PSDReader().read(new ByteArrayImageInputStream(obj.data, obj.offset(), obj.length()));
                    final Entry entryById = read.getEntryById(1039);
                    if (entryById != null) {
                        System.err.println("ICC Profile: " + ColorProfiles.createProfile((byte[])entryById.getValue()));
                    }
                    System.err.println("PSD: " + read);
                    System.err.println(TIFFReader.HexDump.dump(obj.data));
                }
                else {
                    if ("ICC_PROFILE".equals(obj.identifier())) {
                        continue;
                    }
                    System.err.println(TIFFReader.HexDump.dump(obj.data));
                }
            }
            if (array.length > 1) {
                System.out.println("------");
                System.out.println();
            }
        }
    }
    
    static {
        ALL_IDS = Collections.unmodifiableList((List<? extends String>)new AllIdsList());
        ALL_SEGMENTS = Collections.unmodifiableMap((Map<? extends Integer, ? extends List<String>>)new AllSegmentsMap());
        APP_SEGMENTS = Collections.unmodifiableMap((Map<? extends Integer, ? extends List<String>>)new AllAppSegmentsMap());
    }
    
    private static class AllIdsList extends ArrayList<String>
    {
        @Override
        public String toString() {
            return "[All ids]";
        }
        
        @Override
        public boolean contains(final Object o) {
            return true;
        }
    }
    
    private static class AllSegmentsMap extends HashMap<Integer, List<String>>
    {
        @Override
        public String toString() {
            return "{All segments}";
        }
        
        @Override
        public List<String> get(final Object o) {
            return (o instanceof Integer && JPEGSegment.isAppSegmentMarker((int)o)) ? JPEGSegmentUtil.ALL_IDS : null;
        }
        
        @Override
        public boolean containsKey(final Object o) {
            return true;
        }
    }
    
    private static class AllAppSegmentsMap extends HashMap<Integer, List<String>>
    {
        @Override
        public String toString() {
            return "{All APPn segments}";
        }
        
        @Override
        public List<String> get(final Object o) {
            return this.containsKey(o) ? JPEGSegmentUtil.ALL_IDS : null;
        }
        
        @Override
        public boolean containsKey(final Object o) {
            return o instanceof Integer && JPEGSegment.isAppSegmentMarker((int)o);
        }
    }
}
