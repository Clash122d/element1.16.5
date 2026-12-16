// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.async.jfr;

import java.util.Iterator;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.util.HashMap;
import java.nio.file.Path;
import me.lucko.spark.common.sampler.async.AsyncStackTraceElement;
import java.util.Map;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.io.Closeable;

public class JfrReader implements Closeable
{
    private static final int BUFFER_SIZE = 2097152;
    private static final int CHUNK_HEADER_SIZE = 68;
    private static final int CHUNK_SIGNATURE = 1179406848;
    private final FileChannel ch;
    private ByteBuffer buf;
    private long filePosition;
    public boolean incomplete;
    public long startNanos;
    public long endNanos;
    public long startTicks;
    public long ticksPerSec;
    public final Dictionary<JfrClass> types;
    public final Map<String, JfrClass> typesByName;
    public final Map<Long, String> threads;
    public final Dictionary<ClassRef> classes;
    public final Dictionary<byte[]> symbols;
    public final Dictionary<MethodRef> methods;
    public final Dictionary<StackTrace> stackTraces;
    public final Dictionary<AsyncStackTraceElement> stackFrames;
    public final Map<Integer, String> frameTypes;
    public final Map<Integer, String> threadStates;
    public final Map<String, String> settings;
    private int executionSample;
    private int nativeMethodSample;
    private int allocationInNewTLAB;
    private int allocationOutsideTLAB;
    private int allocationSample;
    private int monitorEnter;
    private int threadPark;
    private int activeSetting;
    private boolean activeSettingHasStack;
    
    public JfrReader(final Path path) throws IOException {
        this.startNanos = Long.MAX_VALUE;
        this.endNanos = Long.MIN_VALUE;
        this.startTicks = Long.MAX_VALUE;
        this.types = new Dictionary<JfrClass>();
        this.typesByName = new HashMap<String, JfrClass>();
        this.threads = new HashMap<Long, String>();
        this.classes = new Dictionary<ClassRef>();
        this.symbols = new Dictionary<byte[]>();
        this.methods = new Dictionary<MethodRef>();
        this.stackTraces = new Dictionary<StackTrace>();
        this.stackFrames = new Dictionary<AsyncStackTraceElement>();
        this.frameTypes = new HashMap<Integer, String>();
        this.threadStates = new HashMap<Integer, String>();
        this.settings = new HashMap<String, String>();
        this.ch = FileChannel.open(path, StandardOpenOption.READ);
        (this.buf = ByteBuffer.allocateDirect(2097152)).flip();
        this.ensureBytes(68);
        if (!this.readChunk(0)) {
            throw new IOException("Incomplete JFR file");
        }
    }
    
    @Override
    public void close() throws IOException {
        this.ch.close();
    }
    
    public long durationNanos() {
        return this.endNanos - this.startNanos;
    }
    
    public List<Event> readAllEvents() throws IOException {
        return this.readAllEvents((Class<Event>)null);
    }
    
    public <E extends Event> List<E> readAllEvents(final Class<E> cls) throws IOException {
        final ArrayList<E> events = new ArrayList<E>();
        E event;
        while ((event = this.readEvent(cls)) != null) {
            events.add(event);
        }
        Collections.sort(events);
        return events;
    }
    
    public Event readEvent() throws IOException {
        return this.readEvent((Class<Event>)null);
    }
    
    public <E extends Event> E readEvent(final Class<E> cls) throws IOException {
        while (this.ensureBytes(68)) {
            int pos = this.buf.position();
            final int size = this.getVarint();
            final int type = this.getVarint();
            if (type == 76 && this.buf.getInt(pos) == 1179406848) {
                if (this.readChunk(pos)) {
                    continue;
                }
                break;
            }
            else {
                if (type == this.executionSample || type == this.nativeMethodSample) {
                    if (cls == null || cls == ExecutionSample.class) {
                        return (E)this.readExecutionSample();
                    }
                }
                else if (type == this.allocationInNewTLAB) {
                    if (cls == null || cls == AllocationSample.class) {
                        return (E)this.readAllocationSample(true);
                    }
                }
                else if (type == this.allocationOutsideTLAB || type == this.allocationSample) {
                    if (cls == null || cls == AllocationSample.class) {
                        return (E)this.readAllocationSample(false);
                    }
                }
                else if (type == this.monitorEnter) {
                    if (cls == null || cls == ContendedLock.class) {
                        return (E)this.readContendedLock(false);
                    }
                }
                else if (type == this.threadPark) {
                    if (cls == null || cls == ContendedLock.class) {
                        return (E)this.readContendedLock(true);
                    }
                }
                else if (type == this.activeSetting) {
                    this.readActiveSetting();
                }
                if ((pos += size) <= this.buf.limit()) {
                    this.buf.position();
                }
                else {
                    this.seek(this.filePosition + pos);
                }
            }
        }
        return null;
    }
    
    private ExecutionSample readExecutionSample() {
        final long time = this.getVarlong();
        final int tid = this.getVarint();
        final int stackTraceId = this.getVarint();
        final int threadState = this.getVarint();
        return new ExecutionSample(time, tid, stackTraceId, threadState);
    }
    
    private AllocationSample readAllocationSample(final boolean tlab) {
        final long time = this.getVarlong();
        final int tid = this.getVarint();
        final int stackTraceId = this.getVarint();
        final int classId = this.getVarint();
        final long allocationSize = this.getVarlong();
        final long tlabSize = tlab ? this.getVarlong() : 0L;
        return new AllocationSample(time, tid, stackTraceId, classId, allocationSize, tlabSize);
    }
    
    private ContendedLock readContendedLock(final boolean hasTimeout) {
        final long time = this.getVarlong();
        final long duration = this.getVarlong();
        final int tid = this.getVarint();
        final int stackTraceId = this.getVarint();
        final int classId = this.getVarint();
        if (hasTimeout) {
            this.getVarlong();
        }
        final long until = this.getVarlong();
        final long address = this.getVarlong();
        return new ContendedLock(time, tid, stackTraceId, duration, classId);
    }
    
    private void readActiveSetting() {
        final long time = this.getVarlong();
        final long duration = this.getVarlong();
        final int tid = this.getVarint();
        if (this.activeSettingHasStack) {
            this.getVarint();
        }
        final long id = this.getVarlong();
        final String name = this.getString();
        final String value = this.getString();
        this.settings.put(name, value);
    }
    
    private boolean readChunk(final int pos) throws IOException {
        if (pos + 68 > this.buf.limit() || this.buf.getInt(pos) != 1179406848) {
            throw new IOException("Not a valid JFR file");
        }
        final int version = this.buf.getInt(pos + 4);
        if (version < 131072 || version > 196607) {
            throw new IOException("Unsupported JFR version: " + (version >>> 16) + "." + (version & 0xFFFF));
        }
        final long cpOffset = this.buf.getLong(pos + 16);
        final long metaOffset = this.buf.getLong(pos + 24);
        if (cpOffset == 0L || metaOffset == 0L) {
            this.incomplete = true;
            return false;
        }
        this.startNanos = Math.min(this.startNanos, this.buf.getLong(pos + 32));
        this.endNanos = Math.max(this.endNanos, this.buf.getLong(pos + 32) + this.buf.getLong(pos + 40));
        this.startTicks = Math.min(this.startTicks, this.buf.getLong(pos + 48));
        this.ticksPerSec = this.buf.getLong(pos + 56);
        this.types.clear();
        this.typesByName.clear();
        final long chunkStart = this.filePosition + pos;
        this.readMeta(chunkStart + metaOffset);
        this.readConstantPool(chunkStart + cpOffset);
        this.cacheEventTypes();
        this.seek(chunkStart + 68L);
        return true;
    }
    
    private void readMeta(final long metaOffset) throws IOException {
        this.seek(metaOffset);
        this.ensureBytes(5);
        this.ensureBytes(this.getVarint() - this.buf.position());
        this.getVarint();
        this.getVarlong();
        this.getVarlong();
        this.getVarlong();
        final String[] strings = new String[this.getVarint()];
        for (int i = 0; i < strings.length; ++i) {
            strings[i] = this.getString();
        }
        this.readElement(strings);
    }
    
    private Element readElement(final String[] strings) {
        final String name = strings[this.getVarint()];
        final int attributeCount = this.getVarint();
        final Map<String, String> attributes = new HashMap<String, String>(attributeCount);
        for (int i = 0; i < attributeCount; ++i) {
            attributes.put(strings[this.getVarint()], strings[this.getVarint()]);
        }
        final Element e = this.createElement(name, attributes);
        for (int childCount = this.getVarint(), j = 0; j < childCount; ++j) {
            e.addChild(this.readElement(strings));
        }
        return e;
    }
    
    private Element createElement(final String name, final Map<String, String> attributes) {
        switch (name) {
            case "class": {
                final JfrClass type = new JfrClass(attributes);
                if (!attributes.containsKey("superType")) {
                    this.types.put(type.id, type);
                }
                this.typesByName.put(type.name, type);
                return type;
            }
            case "field": {
                return new JfrField(attributes);
            }
            default: {
                return new Element();
            }
        }
    }
    
    private void readConstantPool(long cpOffset) throws IOException {
        long delta;
        do {
            this.seek(cpOffset);
            this.ensureBytes(5);
            this.ensureBytes(this.getVarint() - this.buf.position());
            this.getVarint();
            this.getVarlong();
            this.getVarlong();
            delta = this.getVarlong();
            this.getVarint();
            for (int poolCount = this.getVarint(), i = 0; i < poolCount; ++i) {
                final int type = this.getVarint();
                this.readConstants(this.types.get(type));
            }
        } while (delta != 0L && (cpOffset += delta) > 0L);
    }
    
    private void readConstants(final JfrClass type) {
        final String name = type.name;
        switch (name) {
            case "jdk.types.ChunkHeader": {
                this.buf.position();
                break;
            }
            case "java.lang.Thread": {
                this.readThreads(type.field("group") != null);
                break;
            }
            case "java.lang.Class": {
                this.readClasses(type.field("hidden") != null);
                break;
            }
            case "jdk.types.Symbol": {
                this.readSymbols();
                break;
            }
            case "jdk.types.Method": {
                this.readMethods();
                break;
            }
            case "jdk.types.StackTrace": {
                this.readStackTraces();
                break;
            }
            case "jdk.types.FrameType": {
                this.readMap(this.frameTypes);
                break;
            }
            case "jdk.types.ThreadState": {
                this.readMap(this.threadStates);
                break;
            }
            default: {
                this.readOtherConstants(type.fields);
                break;
            }
        }
    }
    
    private void readThreads(final boolean hasGroup) {
        for (int count = this.getVarint(), i = 0; i < count; ++i) {
            final long id = this.getVarlong();
            final String osName = this.getString();
            final int osThreadId = this.getVarint();
            final String javaName = this.getString();
            final long javaThreadId = this.getVarlong();
            if (hasGroup) {
                this.getVarlong();
            }
            this.threads.put(id, (javaName != null) ? javaName : osName);
        }
    }
    
    private void readClasses(final boolean hasHidden) {
        for (int count = this.classes.preallocate(this.getVarint()), i = 0; i < count; ++i) {
            final long id = this.getVarlong();
            final long loader = this.getVarlong();
            final long name = this.getVarlong();
            final long pkg = this.getVarlong();
            final int modifiers = this.getVarint();
            if (hasHidden) {
                this.getVarint();
            }
            this.classes.put(id, new ClassRef(name));
        }
    }
    
    private void readMethods() {
        final int count = this.methods.preallocate(this.getVarint());
        for (int i = 0; i < count; ++i) {
            final long id = this.getVarlong();
            final long cls = this.getVarlong();
            final long name = this.getVarlong();
            final long sig = this.getVarlong();
            final int modifiers = this.getVarint();
            final int hidden = this.getVarint();
            this.methods.put(id, new MethodRef(cls, name, sig));
        }
        this.stackFrames.preallocate(count);
    }
    
    private void readStackTraces() {
        for (int count = this.stackTraces.preallocate(this.getVarint()), i = 0; i < count; ++i) {
            final long id = this.getVarlong();
            final int truncated = this.getVarint();
            final StackTrace stackTrace = this.readStackTrace();
            this.stackTraces.put(id, stackTrace);
        }
    }
    
    private StackTrace readStackTrace() {
        final int depth = this.getVarint();
        final long[] methods = new long[depth];
        final byte[] types = new byte[depth];
        final int[] locations = new int[depth];
        for (int i = 0; i < depth; ++i) {
            methods[i] = this.getVarlong();
            final int line = this.getVarint();
            final int bci = this.getVarint();
            locations[i] = (line << 16 | (bci & 0xFFFF));
            types[i] = this.buf.get();
        }
        return new StackTrace(methods, types, locations);
    }
    
    private void readSymbols() {
        for (int count = this.symbols.preallocate(this.getVarint()), i = 0; i < count; ++i) {
            final long id = this.getVarlong();
            if (this.buf.get() != 3) {
                throw new IllegalArgumentException("Invalid symbol encoding");
            }
            this.symbols.put(id, this.getBytes());
        }
    }
    
    private void readMap(final Map<Integer, String> map) {
        for (int count = this.getVarint(), i = 0; i < count; ++i) {
            map.put(this.getVarint(), this.getString());
        }
    }
    
    private void readOtherConstants(final List<JfrField> fields) {
        final int stringType = this.getTypeId("java.lang.String");
        final boolean[] numeric = new boolean[fields.size()];
        for (int i = 0; i < numeric.length; ++i) {
            final JfrField f = fields.get(i);
            numeric[i] = (f.constantPool || f.type != stringType);
        }
        for (int count = this.getVarint(), j = 0; j < count; ++j) {
            this.getVarlong();
            this.readFields(numeric);
        }
    }
    
    private void readFields(final boolean[] numeric) {
        for (final boolean n : numeric) {
            if (n) {
                this.getVarlong();
            }
            else {
                this.getString();
            }
        }
    }
    
    private void cacheEventTypes() {
        this.executionSample = this.getTypeId("jdk.ExecutionSample");
        this.nativeMethodSample = this.getTypeId("jdk.NativeMethodSample");
        this.allocationInNewTLAB = this.getTypeId("jdk.ObjectAllocationInNewTLAB");
        this.allocationOutsideTLAB = this.getTypeId("jdk.ObjectAllocationOutsideTLAB");
        this.allocationSample = this.getTypeId("jdk.ObjectAllocationSample");
        this.monitorEnter = this.getTypeId("jdk.JavaMonitorEnter");
        this.threadPark = this.getTypeId("jdk.ThreadPark");
        this.activeSetting = this.getTypeId("jdk.ActiveSetting");
        this.activeSettingHasStack = (this.activeSetting >= 0 && this.typesByName.get("jdk.ActiveSetting").field("stackTrace") != null);
    }
    
    private int getTypeId(final String typeName) {
        final JfrClass type = this.typesByName.get(typeName);
        return (type != null) ? type.id : -1;
    }
    
    private int getVarint() {
        int result = 0;
        int shift = 0;
        while (true) {
            final byte b = this.buf.get();
            result |= (b & 0x7F) << shift;
            if (b >= 0) {
                break;
            }
            shift += 7;
        }
        return result;
    }
    
    private long getVarlong() {
        long result = 0L;
        for (int shift = 0; shift < 56; shift += 7) {
            final byte b = this.buf.get();
            result |= ((long)b & 0x7FL) << shift;
            if (b >= 0) {
                return result;
            }
        }
        return result | ((long)this.buf.get() & 0xFFL) << 56;
    }
    
    private String getString() {
        switch (this.buf.get()) {
            case 0: {
                return null;
            }
            case 1: {
                return "";
            }
            case 3: {
                return new String(this.getBytes(), StandardCharsets.UTF_8);
            }
            case 4: {
                final char[] chars = new char[this.getVarint()];
                for (int i = 0; i < chars.length; ++i) {
                    chars[i] = (char)this.getVarint();
                }
                return new String(chars);
            }
            case 5: {
                return new String(this.getBytes(), StandardCharsets.ISO_8859_1);
            }
            default: {
                throw new IllegalArgumentException("Invalid string encoding");
            }
        }
    }
    
    private byte[] getBytes() {
        final byte[] bytes = new byte[this.getVarint()];
        this.buf.get(bytes);
        return bytes;
    }
    
    private void seek(final long pos) throws IOException {
        this.filePosition = pos;
        this.ch.position(pos);
        this.buf.rewind().flip();
    }
    
    private boolean ensureBytes(final int needed) throws IOException {
        if (this.buf.remaining() >= needed) {
            return true;
        }
        this.filePosition += this.buf.position();
        if (this.buf.capacity() < needed) {
            final ByteBuffer newBuf = ByteBuffer.allocateDirect(needed);
            newBuf.put(this.buf);
            this.buf = newBuf;
        }
        else {
            this.buf.compact();
        }
        while (this.ch.read(this.buf) > 0 && this.buf.position() < needed) {}
        this.buf.flip();
        return this.buf.limit() > 0;
    }
    
    public static class ClassRef
    {
        public final long name;
        
        public ClassRef(final long name) {
            this.name = name;
        }
    }
    
    static class Element
    {
        void addChild(final Element e) {
        }
    }
    
    static class JfrClass extends Element
    {
        final int id;
        final String name;
        final List<JfrField> fields;
        
        JfrClass(final Map<String, String> attributes) {
            this.id = Integer.parseInt(attributes.get("id"));
            this.name = attributes.get("name");
            this.fields = new ArrayList<JfrField>(2);
        }
        
        @Override
        void addChild(final Element e) {
            if (e instanceof JfrField) {
                this.fields.add((JfrField)e);
            }
        }
        
        JfrField field(final String name) {
            for (final JfrField field : this.fields) {
                if (field.name.equals(name)) {
                    return field;
                }
            }
            return null;
        }
    }
    
    static class JfrField extends Element
    {
        final String name;
        final int type;
        final boolean constantPool;
        
        JfrField(final Map<String, String> attributes) {
            this.name = attributes.get("name");
            this.type = Integer.parseInt(attributes.get("class"));
            this.constantPool = "true".equals(attributes.get("constantPool"));
        }
    }
    
    public static class MethodRef
    {
        public final long cls;
        public final long name;
        public final long sig;
        
        public MethodRef(final long cls, final long name, final long sig) {
            this.cls = cls;
            this.name = name;
            this.sig = sig;
        }
    }
    
    public static class StackTrace
    {
        public final long[] methods;
        public final byte[] types;
        public final int[] locations;
        
        public StackTrace(final long[] methods, final byte[] types, final int[] locations) {
            this.methods = methods;
            this.types = types;
            this.locations = locations;
        }
    }
    
    public abstract static class Event implements Comparable<Event>
    {
        public final long time;
        public final int tid;
        public final int stackTraceId;
        
        protected Event(final long time, final int tid, final int stackTraceId) {
            this.time = time;
            this.tid = tid;
            this.stackTraceId = stackTraceId;
        }
        
        @Override
        public int compareTo(final Event o) {
            return Long.compare(this.time, o.time);
        }
        
        @Override
        public int hashCode() {
            return this.stackTraceId;
        }
        
        public boolean sameGroup(final Event o) {
            return this.getClass() == o.getClass();
        }
        
        public long value() {
            return 1L;
        }
    }
    
    public static class EventAggregator
    {
        private static final int INITIAL_CAPACITY = 1024;
        private final boolean threads;
        private final boolean total;
        private Event[] keys;
        private long[] values;
        private int size;
        
        public EventAggregator(final boolean threads, final boolean total) {
            this.threads = threads;
            this.total = total;
            this.keys = new Event[1024];
            this.values = new long[1024];
        }
        
        public void collect(final Event e) {
            int mask;
            int i;
            for (mask = this.keys.length - 1, i = (this.hashCode(e) & mask); this.keys[i] != null; i = (i + 1 & mask)) {
                if (this.sameGroup(this.keys[i], e)) {
                    final long[] values = this.values;
                    final int n = i;
                    values[n] += (this.total ? e.value() : 1L);
                    return;
                }
            }
            this.keys[i] = e;
            this.values[i] = (this.total ? e.value() : 1L);
            if (++this.size * 2 > this.keys.length) {
                this.resize(this.keys.length * 2);
            }
        }
        
        public long getValue(final Event e) {
            int mask;
            int i;
            for (mask = this.keys.length - 1, i = (this.hashCode(e) & mask); this.keys[i] != null && !this.sameGroup(this.keys[i], e); i = (i + 1 & mask)) {}
            return this.values[i];
        }
        
        public void forEach(final Visitor visitor) {
            for (int i = 0; i < this.keys.length; ++i) {
                if (this.keys[i] != null) {
                    visitor.visit(this.keys[i], this.values[i]);
                }
            }
        }
        
        private int hashCode(final Event e) {
            return e.hashCode() + (this.threads ? (e.tid * 31) : 0);
        }
        
        private boolean sameGroup(final Event e1, final Event e2) {
            return e1.stackTraceId == e2.stackTraceId && (!this.threads || e1.tid == e2.tid) && e1.sameGroup(e2);
        }
        
        private void resize(final int newCapacity) {
            final Event[] newKeys = new Event[newCapacity];
            final long[] newValues = new long[newCapacity];
            final int mask = newKeys.length - 1;
            for (int i = 0; i < this.keys.length; ++i) {
                if (this.keys[i] != null) {
                    int j;
                    for (j = (this.hashCode(this.keys[i]) & mask); newKeys[j] != null; j = (j + 1 & mask)) {}
                    newKeys[j] = this.keys[i];
                    newValues[j] = this.values[i];
                }
            }
            this.keys = newKeys;
            this.values = newValues;
        }
        
        public interface Visitor
        {
            void visit(final Event p0, final long p1);
        }
    }
    
    public static class AllocationSample extends Event
    {
        public final int classId;
        public final long allocationSize;
        public final long tlabSize;
        
        public AllocationSample(final long time, final int tid, final int stackTraceId, final int classId, final long allocationSize, final long tlabSize) {
            super(time, tid, stackTraceId);
            this.classId = classId;
            this.allocationSize = allocationSize;
            this.tlabSize = tlabSize;
        }
        
        @Override
        public int hashCode() {
            return this.classId * 127 + this.stackTraceId + ((this.tlabSize == 0L) ? 17 : 0);
        }
        
        @Override
        public boolean sameGroup(final Event o) {
            if (o instanceof AllocationSample) {
                final AllocationSample a = (AllocationSample)o;
                return this.classId == a.classId && this.tlabSize == 0L == (a.tlabSize == 0L);
            }
            return false;
        }
        
        @Override
        public long value() {
            return (this.tlabSize != 0L) ? this.tlabSize : this.allocationSize;
        }
    }
    
    public static class ContendedLock extends Event
    {
        public final long duration;
        public final int classId;
        
        public ContendedLock(final long time, final int tid, final int stackTraceId, final long duration, final int classId) {
            super(time, tid, stackTraceId);
            this.duration = duration;
            this.classId = classId;
        }
        
        @Override
        public int hashCode() {
            return this.classId * 127 + this.stackTraceId;
        }
        
        @Override
        public boolean sameGroup(final Event o) {
            if (o instanceof ContendedLock) {
                final ContendedLock c = (ContendedLock)o;
                return this.classId == c.classId;
            }
            return false;
        }
        
        @Override
        public long value() {
            return this.duration;
        }
    }
    
    public static class ExecutionSample extends Event
    {
        public final int threadState;
        
        public ExecutionSample(final long time, final int tid, final int stackTraceId, final int threadState) {
            super(time, tid, stackTraceId);
            this.threadState = threadState;
        }
    }
}
