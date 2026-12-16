// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.stream;

import java.util.Map;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import java.time.Duration;

public interface StreamMultiReadGroupArgs
{
    StreamMultiReadGroupArgs noAck();
    
    StreamMultiReadGroupArgs count(final int p0);
    
    StreamMultiReadGroupArgs timeout(final Duration p0);
    
    default StreamMultiReadGroupArgs greaterThan(final StreamMessageId id1, final String stream2, final StreamMessageId id2) {
        return greaterThan(id1, Collections.singletonMap(stream2, id2));
    }
    
    default StreamMultiReadGroupArgs greaterThan(final StreamMessageId id1, final String stream2, final StreamMessageId id2, final String stream3, final StreamMessageId id3) {
        final Map<String, StreamMessageId> map = new HashMap<String, StreamMessageId>();
        map.put(stream2, id2);
        map.put(stream3, id3);
        return greaterThan(id1, map);
    }
    
    default StreamMultiReadGroupArgs greaterThan(final StreamMessageId id1, final String stream2, final StreamMessageId id2, final String stream3, final StreamMessageId id3, final String stream4, final StreamMessageId id4) {
        final Map<String, StreamMessageId> map = new HashMap<String, StreamMessageId>();
        map.put(stream2, id2);
        map.put(stream3, id3);
        map.put(stream4, id4);
        return greaterThan(id1, map);
    }
    
    default StreamMultiReadGroupArgs greaterThan(final StreamMessageId id1, final String stream2, final StreamMessageId id2, final String stream3, final StreamMessageId id3, final String stream4, final StreamMessageId id4, final String stream5, final StreamMessageId id5) {
        final Map<String, StreamMessageId> map = new HashMap<String, StreamMessageId>();
        map.put(stream2, id2);
        map.put(stream3, id3);
        map.put(stream4, id4);
        map.put(stream5, id5);
        return greaterThan(id1, map);
    }
    
    default StreamMultiReadGroupArgs greaterThan(final StreamMessageId id, final Map<String, StreamMessageId> offsets) {
        return new StreamMultiReadGroupParams(id, offsets);
    }
}
