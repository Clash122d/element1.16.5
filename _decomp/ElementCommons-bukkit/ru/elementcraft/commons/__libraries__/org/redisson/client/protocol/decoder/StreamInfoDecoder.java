// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamMessageId;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor.StreamIdConvertor;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.StreamInfo;

public class StreamInfoDecoder implements MultiDecoder<StreamInfo<Object, Object>>
{
    private static final String LENGTH_KEY = "length";
    private static final String RADIX_TREE_KEYS_KEY = "radix-tree-keys";
    private static final String RADIX_TREE_NODES_KEY = "radix-tree-nodes";
    private static final String GROUPS_KEY = "groups";
    private static final String LAST_GENERATED_ID_KEY = "last-generated-id";
    private static final String FIRST_ENTRY_KEY = "first-entry";
    private static final String LAST_ENTRY_KEY = "last-entry";
    private static final String MAX_DELETED_ENTRY_ID = "max-deleted-entry-id";
    private static final String ENTRIES_ADDED = "entries-added";
    private static final String RECORDED_FIRST_ENTRY_ID = "recorded-first-entry-id";
    
    @Override
    public StreamInfo<Object, Object> decode(final List<Object> parts, final State state) {
        final Map<String, Object> map = IntStream.range(0, parts.size()).filter(i -> i % 2 == 0).mapToObj(i -> parts.subList(i, i + 2)).filter(p -> p.get(1) != null).collect(Collectors.toMap(e -> e.get(0), e -> e.get(1)));
        final StreamInfo<Object, Object> info = new StreamInfo<Object, Object>();
        info.setLength(map.get("length").intValue());
        info.setRadixTreeKeys(map.get("radix-tree-keys").intValue());
        info.setRadixTreeNodes(map.get("radix-tree-nodes").intValue());
        info.setGroups(map.get("groups").intValue());
        info.setLastGeneratedId(StreamIdConvertor.INSTANCE.convert(map.get("last-generated-id")));
        info.setMaxDeletedEntryId(StreamIdConvertor.INSTANCE.convert((Object)map.getOrDefault("max-deleted-entry-id", "0-0")));
        info.setRecordedFirstEntryId(StreamIdConvertor.INSTANCE.convert((Object)map.getOrDefault("recorded-first-entry-id", "0-0")));
        info.setEntriesAdded(map.getOrDefault("entries-added", -1L).intValue());
        final List<?> firstEntry = map.get("first-entry");
        if (firstEntry != null) {
            final StreamInfo.Entry<Object, Object> first = this.createStreamInfoEntry(firstEntry);
            info.setFirstEntry(first);
        }
        final List<?> lastEntry = map.get("last-entry");
        if (lastEntry != null) {
            final StreamInfo.Entry<Object, Object> last = this.createStreamInfoEntry(lastEntry);
            info.setLastEntry(last);
        }
        return info;
    }
    
    private StreamInfo.Entry<Object, Object> createStreamInfoEntry(final List<?> fieldValue) {
        final StreamMessageId id = StreamIdConvertor.INSTANCE.convert((Object)fieldValue.get(0));
        final Map<Object, Object> data = (Map<Object, Object>)fieldValue.get(1);
        return new StreamInfo.Entry<Object, Object>(id, data);
    }
}
