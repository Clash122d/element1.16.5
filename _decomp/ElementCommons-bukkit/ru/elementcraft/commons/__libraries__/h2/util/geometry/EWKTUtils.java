// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.geometry;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.ArrayList;
import java.io.ByteArrayOutputStream;

public final class EWKTUtils
{
    static final String[] TYPES;
    private static final String[] DIMENSION_SYSTEMS;
    
    public static String ewkb2ewkt(final byte[] array) {
        return ewkb2ewkt(array, EWKBUtils.getDimensionSystem(array));
    }
    
    public static String ewkb2ewkt(final byte[] array, final int n) {
        final StringBuilder sb = new StringBuilder();
        EWKBUtils.parseEWKB(array, new EWKTTarget(sb, n));
        return sb.toString();
    }
    
    public static byte[] ewkt2ewkb(final String s) {
        return ewkt2ewkb(s, getDimensionSystem(s));
    }
    
    public static byte[] ewkt2ewkb(final String s, final int n) {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        parseEWKT(s, new EWKBUtils.EWKBTarget(byteArrayOutputStream, n));
        return byteArrayOutputStream.toByteArray();
    }
    
    public static void parseEWKT(final String s, final GeometryUtils.Target target) {
        parseEWKT(new EWKTSource(s), target, 0, 0);
    }
    
    public static int parseGeometryType(final String s) {
        final EWKTSource ewktSource = new EWKTSource(s);
        final int type = ewktSource.readType();
        int dimensionSystem = 0;
        if (ewktSource.hasData()) {
            dimensionSystem = ewktSource.readDimensionSystem();
            if (ewktSource.hasData()) {
                throw new IllegalArgumentException();
            }
        }
        return dimensionSystem * 1000 + type;
    }
    
    public static int parseDimensionSystem(final String s) {
        final EWKTSource ewktSource = new EWKTSource(s);
        final int dimensionSystem = ewktSource.readDimensionSystem();
        if (ewktSource.hasData() || dimensionSystem == 0) {
            throw new IllegalArgumentException();
        }
        return dimensionSystem;
    }
    
    public static StringBuilder formatGeometryTypeAndDimensionSystem(final StringBuilder sb, final int n) {
        final int n2 = n % 1000;
        final int n3 = n / 1000;
        if (n2 < 1 || n2 > 7 || n3 < 0 || n3 > 3) {
            throw new IllegalArgumentException();
        }
        sb.append(EWKTUtils.TYPES[n2 - 1]);
        if (n3 != 0) {
            sb.append(' ').append(EWKTUtils.DIMENSION_SYSTEMS[n3]);
        }
        return sb;
    }
    
    private static void parseEWKT(final EWKTSource ewktSource, final GeometryUtils.Target target, final int n, int dimensionSystem) {
        if (n == 0) {
            target.init(ewktSource.readSRID());
        }
        int type = 0;
        switch (n) {
            default: {
                type = ewktSource.readType();
                dimensionSystem = ewktSource.readDimensionSystem();
                break;
            }
            case 4: {
                type = 1;
                break;
            }
            case 5: {
                type = 2;
                break;
            }
            case 6: {
                type = 3;
                break;
            }
        }
        target.dimensionSystem(dimensionSystem);
        switch (type) {
            case 1: {
                if (n != 0 && n != 4 && n != 7) {
                    throw new IllegalArgumentException();
                }
                final boolean empty = ewktSource.readEmpty();
                target.startPoint();
                if (empty) {
                    target.addCoordinate(Double.NaN, Double.NaN, Double.NaN, Double.NaN, 0, 1);
                    break;
                }
                addCoordinate(ewktSource, target, dimensionSystem, 0, 1);
                ewktSource.read(')');
                break;
            }
            case 2: {
                if (n != 0 && n != 5 && n != 7) {
                    throw new IllegalArgumentException();
                }
                if (ewktSource.readEmpty()) {
                    target.startLineString(0);
                    break;
                }
                final ArrayList<double[]> list = new ArrayList<double[]>();
                do {
                    list.add(readCoordinate(ewktSource, dimensionSystem));
                } while (ewktSource.hasMoreCoordinates());
                final int size = list.size();
                if (size < 0 || size == 1) {
                    throw new IllegalArgumentException();
                }
                target.startLineString(size);
                for (int i = 0; i < size; ++i) {
                    final double[] array = list.get(i);
                    target.addCoordinate(array[0], array[1], array[2], array[3], i, size);
                }
                break;
            }
            case 3: {
                if (n != 0 && n != 6 && n != 7) {
                    throw new IllegalArgumentException();
                }
                if (ewktSource.readEmpty()) {
                    target.startPolygon(0, 0);
                    break;
                }
                final ArrayList<double[]> ring = readRing(ewktSource, dimensionSystem);
                final ArrayList<ArrayList> list2 = new ArrayList<ArrayList>();
                while (ewktSource.hasMoreCoordinates()) {
                    list2.add(readRing(ewktSource, dimensionSystem));
                }
                final int size2 = list2.size();
                final int size3 = ring.size();
                if (size3 >= 1 && size3 <= 3) {
                    throw new IllegalArgumentException();
                }
                if (size3 == 0 && size2 > 0) {
                    throw new IllegalArgumentException();
                }
                target.startPolygon(size2, size3);
                if (size3 > 0) {
                    addRing(ring, target);
                    for (int j = 0; j < size2; ++j) {
                        final ArrayList list3 = list2.get(j);
                        final int size4 = list3.size();
                        if (size4 >= 1 && size4 <= 3) {
                            throw new IllegalArgumentException();
                        }
                        target.startPolygonInner(size4);
                        addRing(list3, target);
                    }
                    target.endNonEmptyPolygon();
                }
                break;
            }
            case 4:
            case 5:
            case 6: {
                parseCollection(ewktSource, target, type, n, dimensionSystem);
                break;
            }
            case 7: {
                parseCollection(ewktSource, target, 7, n, 0);
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        target.endObject(type);
        if (n == 0 && ewktSource.hasData()) {
            throw new IllegalArgumentException();
        }
    }
    
    private static void parseCollection(final EWKTSource ewktSource, final GeometryUtils.Target target, final int n, final int n2, final int n3) {
        if (n2 != 0 && n2 != 7) {
            throw new IllegalArgumentException();
        }
        if (ewktSource.readEmpty()) {
            target.startCollection(n, 0);
        }
        else if (n == 4 && ewktSource.hasCoordinate()) {
            parseMultiPointAlternative(ewktSource, target, n3);
        }
        else {
            final int itemCount = ewktSource.getItemCount();
            target.startCollection(n, itemCount);
            for (int i = 0; i < itemCount; ++i) {
                if (i > 0) {
                    ewktSource.read(',');
                }
                final GeometryUtils.Target startCollectionItem = target.startCollectionItem(i, itemCount);
                parseEWKT(ewktSource, startCollectionItem, n, n3);
                target.endCollectionItem(startCollectionItem, n, i, itemCount);
            }
            ewktSource.read(')');
        }
    }
    
    private static void parseMultiPointAlternative(final EWKTSource ewktSource, final GeometryUtils.Target target, final int n) {
        final ArrayList list = new ArrayList();
        do {
            list.add(readCoordinate(ewktSource, n));
        } while (ewktSource.hasMoreCoordinates());
        final int size = list.size();
        target.startCollection(4, size);
        for (int i = 0; i < list.size(); ++i) {
            final GeometryUtils.Target startCollectionItem = target.startCollectionItem(i, size);
            target.startPoint();
            final double[] array = list.get(i);
            target.addCoordinate(array[0], array[1], array[2], array[3], 0, 1);
            target.endCollectionItem(startCollectionItem, 4, i, size);
        }
    }
    
    private static ArrayList<double[]> readRing(final EWKTSource ewktSource, final int n) {
        if (ewktSource.readEmpty()) {
            return new ArrayList<double[]>(0);
        }
        final ArrayList list = new ArrayList();
        final double[] coordinate = readCoordinate(ewktSource, n);
        final double n2 = coordinate[0];
        final double n3 = coordinate[1];
        list.add(coordinate);
        while (ewktSource.hasMoreCoordinates()) {
            list.add(readCoordinate(ewktSource, n));
        }
        final int size = list.size();
        if (size < 4) {
            throw new IllegalArgumentException();
        }
        final double[] array = list.get(size - 1);
        final double n4 = array[0];
        final double n5 = array[1];
        if (n2 != n4 || n3 != n5) {
            throw new IllegalArgumentException();
        }
        return list;
    }
    
    private static void addRing(final ArrayList<double[]> list, final GeometryUtils.Target target) {
        for (int i = 0, size = list.size(); i < size; ++i) {
            final double[] array = list.get(i);
            target.addCoordinate(array[0], array[1], array[2], array[3], i, size);
        }
    }
    
    private static void addCoordinate(final EWKTSource ewktSource, final GeometryUtils.Target target, final int n, final int n2, final int n3) {
        target.addCoordinate(ewktSource.readCoordinate(), ewktSource.readCoordinate(), ((n & 0x1) != 0x0) ? ewktSource.readCoordinate() : Double.NaN, ((n & 0x2) != 0x0) ? ewktSource.readCoordinate() : Double.NaN, n2, n3);
    }
    
    private static double[] readCoordinate(final EWKTSource ewktSource, final int n) {
        return new double[] { ewktSource.readCoordinate(), ewktSource.readCoordinate(), ((n & 0x1) != 0x0) ? ewktSource.readCoordinate() : Double.NaN, ((n & 0x2) != 0x0) ? ewktSource.readCoordinate() : Double.NaN };
    }
    
    public static int getDimensionSystem(final String s) {
        final EWKTSource ewktSource = new EWKTSource(s);
        ewktSource.readSRID();
        ewktSource.readType();
        return ewktSource.readDimensionSystem();
    }
    
    private EWKTUtils() {
    }
    
    static {
        TYPES = new String[] { "POINT", "LINESTRING", "POLYGON", "MULTIPOINT", "MULTILINESTRING", "MULTIPOLYGON", "GEOMETRYCOLLECTION" };
        DIMENSION_SYSTEMS = new String[] { "XY", "Z", "M", "ZM" };
    }
    
    public static final class EWKTTarget extends GeometryUtils.Target
    {
        private final StringBuilder output;
        private final int dimensionSystem;
        private int type;
        private boolean inMulti;
        
        public EWKTTarget(final StringBuilder output, final int dimensionSystem) {
            this.output = output;
            this.dimensionSystem = dimensionSystem;
        }
        
        @Override
        protected void init(final int i) {
            if (i != 0) {
                this.output.append("SRID=").append(i).append(';');
            }
        }
        
        @Override
        protected void startPoint() {
            this.writeHeader(1);
        }
        
        @Override
        protected void startLineString(final int n) {
            this.writeHeader(2);
            if (n == 0) {
                this.output.append("EMPTY");
            }
        }
        
        @Override
        protected void startPolygon(final int n, final int n2) {
            this.writeHeader(3);
            if (n2 == 0) {
                this.output.append("EMPTY");
            }
            else {
                this.output.append('(');
            }
        }
        
        @Override
        protected void startPolygonInner(final int n) {
            this.output.append((n > 0) ? ", " : ", EMPTY");
        }
        
        @Override
        protected void endNonEmptyPolygon() {
            this.output.append(')');
        }
        
        @Override
        protected void startCollection(final int n, final int n2) {
            this.writeHeader(n);
            if (n2 == 0) {
                this.output.append("EMPTY");
            }
            if (n != 7) {
                this.inMulti = true;
            }
        }
        
        private void writeHeader(final int type) {
            this.type = type;
            if (this.inMulti) {
                return;
            }
            this.output.append(EWKTUtils.TYPES[type - 1]);
            switch (this.dimensionSystem) {
                case 1: {
                    this.output.append(" Z");
                    break;
                }
                case 2: {
                    this.output.append(" M");
                    break;
                }
                case 3: {
                    this.output.append(" ZM");
                    break;
                }
            }
            this.output.append(' ');
        }
        
        @Override
        protected GeometryUtils.Target startCollectionItem(final int n, final int n2) {
            if (n == 0) {
                this.output.append('(');
            }
            else {
                this.output.append(", ");
            }
            return this;
        }
        
        @Override
        protected void endCollectionItem(final GeometryUtils.Target target, final int n, final int n2, final int n3) {
            if (n2 + 1 == n3) {
                this.output.append(')');
            }
        }
        
        @Override
        protected void endObject(final int n) {
            switch (n) {
                case 4:
                case 5:
                case 6: {
                    this.inMulti = false;
                    break;
                }
            }
        }
        
        @Override
        protected void addCoordinate(final double v, final double v2, final double v3, final double v4, final int n, final int n2) {
            if (this.type == 1 && Double.isNaN(v) && Double.isNaN(v2) && Double.isNaN(v3) && Double.isNaN(v4)) {
                this.output.append("EMPTY");
                return;
            }
            if (n == 0) {
                this.output.append('(');
            }
            else {
                this.output.append(", ");
            }
            this.writeDouble(v);
            this.output.append(' ');
            this.writeDouble(v2);
            if ((this.dimensionSystem & 0x1) != 0x0) {
                this.output.append(' ');
                this.writeDouble(v3);
            }
            if ((this.dimensionSystem & 0x2) != 0x0) {
                this.output.append(' ');
                this.writeDouble(v4);
            }
            if (n + 1 == n2) {
                this.output.append(')');
            }
        }
        
        private void writeDouble(final double n) {
            final String string = Double.toString(GeometryUtils.checkFinite(n));
            if (string.endsWith(".0")) {
                this.output.append(string, 0, string.length() - 2);
            }
            else {
                final int index = string.indexOf(".0E");
                if (index < 0) {
                    this.output.append(string);
                }
                else {
                    this.output.append(string, 0, index).append(string, index + 2, string.length());
                }
            }
        }
    }
    
    private static final class EWKTSource
    {
        private final String ewkt;
        private int offset;
        
        EWKTSource(final String ewkt) {
            this.ewkt = ewkt;
        }
        
        int readSRID() {
            this.skipWS();
            int int1;
            if (this.ewkt.regionMatches(true, this.offset, "SRID=", 0, 5)) {
                this.offset += 5;
                final int index = this.ewkt.indexOf(59, 5);
                if (index < 0) {
                    throw new IllegalArgumentException();
                }
                int n;
                for (n = index; this.ewkt.charAt(n - 1) <= ' '; --n) {}
                int1 = Integer.parseInt(StringUtils.trimSubstring(this.ewkt, this.offset, n));
                this.offset = index + 1;
            }
            else {
                int1 = 0;
            }
            return int1;
        }
        
        void read(final char c) {
            this.skipWS();
            if (this.offset >= this.ewkt.length()) {
                throw new IllegalArgumentException();
            }
            if (this.ewkt.charAt(this.offset) != c) {
                throw new IllegalArgumentException();
            }
            ++this.offset;
        }
        
        int readType() {
            this.skipWS();
            if (this.offset >= this.ewkt.length()) {
                throw new IllegalArgumentException();
            }
            int n = 0;
            switch (this.ewkt.charAt(this.offset)) {
                case 'P':
                case 'p': {
                    n = this.match("POINT", 1);
                    if (n == 0) {
                        n = this.match("POLYGON", 3);
                        break;
                    }
                    break;
                }
                case 'L':
                case 'l': {
                    n = this.match("LINESTRING", 2);
                    break;
                }
                case 'M':
                case 'm': {
                    if (this.match("MULTI", 1) == 0) {
                        break;
                    }
                    n = this.match("POINT", 4);
                    if (n != 0) {
                        break;
                    }
                    n = this.match("POLYGON", 6);
                    if (n == 0) {
                        n = this.match("LINESTRING", 5);
                        break;
                    }
                    break;
                }
                case 'G':
                case 'g': {
                    n = this.match("GEOMETRYCOLLECTION", 7);
                    break;
                }
            }
            if (n == 0) {
                throw new IllegalArgumentException();
            }
            return n;
        }
        
        int readDimensionSystem() {
            final int offset = this.offset;
            this.skipWS();
            final int length = this.ewkt.length();
            if (this.offset >= length) {
                throw new IllegalArgumentException();
            }
            int n = 0;
            switch (this.ewkt.charAt(this.offset)) {
                case 'M':
                case 'm': {
                    n = 2;
                    ++this.offset;
                    break;
                }
                case 'Z':
                case 'z': {
                    ++this.offset;
                    if (this.offset >= length) {
                        n = 1;
                        break;
                    }
                    final char char1 = this.ewkt.charAt(this.offset);
                    if (char1 == 'M' || char1 == 'm') {
                        ++this.offset;
                        n = 3;
                        break;
                    }
                    n = 1;
                    break;
                }
                default: {
                    n = 0;
                    if (offset != this.offset) {
                        return n;
                    }
                    break;
                }
            }
            this.checkStringEnd(length);
            return n;
        }
        
        boolean readEmpty() {
            this.skipWS();
            final int length = this.ewkt.length();
            if (this.offset >= length) {
                throw new IllegalArgumentException();
            }
            if (this.ewkt.charAt(this.offset) == '(') {
                ++this.offset;
                return false;
            }
            if (this.match("EMPTY", 1) != 0) {
                this.checkStringEnd(length);
                return true;
            }
            throw new IllegalArgumentException();
        }
        
        private int match(final String other, int n) {
            final int length = other.length();
            if (this.offset <= this.ewkt.length() - length && this.ewkt.regionMatches(true, this.offset, other, 0, length)) {
                this.offset += length;
            }
            else {
                n = 0;
            }
            return n;
        }
        
        private void checkStringEnd(final int n) {
            if (this.offset < n) {
                final char char1 = this.ewkt.charAt(this.offset);
                if (char1 > ' ' && char1 != '(' && char1 != ')' && char1 != ',') {
                    throw new IllegalArgumentException();
                }
            }
        }
        
        public boolean hasCoordinate() {
            this.skipWS();
            return this.offset < this.ewkt.length() && isNumberStart(this.ewkt.charAt(this.offset));
        }
        
        public double readCoordinate() {
            this.skipWS();
            final int length = this.ewkt.length();
            if (this.offset >= length) {
                throw new IllegalArgumentException();
            }
            char c = this.ewkt.charAt(this.offset);
            if (!isNumberStart(c)) {
                throw new IllegalArgumentException();
            }
            final int beginIndex = this.offset++;
            while (this.offset < length && isNumberPart(c = this.ewkt.charAt(this.offset))) {
                ++this.offset;
            }
            if (this.offset < length && c > ' ' && c != ')' && c != ',') {
                throw new IllegalArgumentException();
            }
            final Double value = Double.parseDouble(this.ewkt.substring(beginIndex, this.offset));
            return (value == 0.0) ? 0.0 : value;
        }
        
        private static boolean isNumberStart(final char c) {
            if (c >= '0' && c <= '9') {
                return true;
            }
            switch (c) {
                case '+':
                case '-':
                case '.': {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        
        private static boolean isNumberPart(final char c) {
            if (c >= '0' && c <= '9') {
                return true;
            }
            switch (c) {
                case '+':
                case '-':
                case '.':
                case 'E':
                case 'e': {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        
        public boolean hasMoreCoordinates() {
            this.skipWS();
            if (this.offset >= this.ewkt.length()) {
                throw new IllegalArgumentException();
            }
            switch (this.ewkt.charAt(this.offset)) {
                case ',': {
                    ++this.offset;
                    return true;
                }
                case ')': {
                    ++this.offset;
                    return false;
                }
                default: {
                    throw new IllegalArgumentException();
                }
            }
        }
        
        boolean hasData() {
            this.skipWS();
            return this.offset < this.ewkt.length();
        }
        
        int getItemCount() {
            int n = 1;
            int i = this.offset;
            int n2 = 0;
            while (i < this.ewkt.length()) {
                switch (this.ewkt.charAt(i++)) {
                    case ',': {
                        if (n2 == 0) {
                            ++n;
                            continue;
                        }
                        continue;
                    }
                    case '(': {
                        ++n2;
                        continue;
                    }
                    case ')': {
                        if (--n2 < 0) {
                            return n;
                        }
                        continue;
                    }
                }
            }
            throw new IllegalArgumentException();
        }
        
        private void skipWS() {
            while (this.offset < this.ewkt.length() && this.ewkt.charAt(this.offset) <= ' ') {
                ++this.offset;
            }
        }
        
        @Override
        public String toString() {
            return new StringBuilder(this.ewkt.length() + 3).append(this.ewkt, 0, this.offset).append("<*>").append(this.ewkt, this.offset, this.ewkt.length()).toString();
        }
    }
}
