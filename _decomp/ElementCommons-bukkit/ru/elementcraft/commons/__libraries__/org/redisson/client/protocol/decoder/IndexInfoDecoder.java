// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder;

import ru.elementcraft.commons.__libraries__.org.redisson.api.search.index.IndexInfo;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.client.handler.State;
import java.util.List;

public class IndexInfoDecoder implements MultiDecoder<Object>
{
    @Override
    public Object decode(final List<Object> parts, final State state) {
        if (!parts.isEmpty() && parts.get(0) instanceof Map) {
            return parts;
        }
        final Map<String, Object> result = (Map<String, Object>)MultiDecoder.newLinkedHashMap(parts.size() / 2);
        for (int i = 0; i < parts.size(); ++i) {
            if (i % 2 != 0) {
                result.put(parts.get(i - 1), parts.get(i));
            }
        }
        if (state.getLevel() == 0) {
            final IndexInfo ii = new IndexInfo();
            ii.setName(result.get("index_name"));
            ii.setOptions(result.get("index_options"));
            ii.setDefinition(result.get("index_definition"));
            ii.setAttributes(result.get("attributes"));
            ii.setDocs(this.toDouble(result, "num_docs"));
            ii.setMaxDocId(this.toDouble(result, "max_doc_id"));
            ii.setTerms(this.toDouble(result, "num_terms"));
            ii.setRecords(this.toDouble(result, "num_records"));
            ii.setInvertedSize(this.toDouble(result, "inverted_sz_mb"));
            ii.setVectorIndexSize(this.toDouble(result, "vector_index_sz_mb"));
            ii.setTotalInvertedIndexBlocks(this.toDouble(result, "total_inverted_index_blocks"));
            ii.setOffsetVectorsSize(this.toDouble(result, "offset_vectors_sz_mb"));
            ii.setDocTableSize(this.toDouble(result, "doc_table_size_mb"));
            ii.setSortableValuesSize(this.toDouble(result, "sortable_values_size_mb"));
            ii.setKeyTableSize(this.toDouble(result, "key_table_size_mb"));
            ii.setRecordsPerDocAverage(this.toDouble(result, "records_per_doc_avg"));
            ii.setBytesPerRecordAverage(this.toDouble(result, "bytes_per_record_avg"));
            ii.setOffsetsPerTermAverage(this.toDouble(result, "offsets_per_term_avg"));
            ii.setOffsetBitsPerRecordAverage(this.toDouble(result, "offset_bits_per_record_avg"));
            ii.setHashIndexingFailures(this.toLong(result, "hash_indexing_failures"));
            ii.setTotalIndexingTime(this.toDouble(result, "total_indexing_time"));
            ii.setIndexing(this.toLong(result, "indexing"));
            ii.setPercentIndexed(this.toDouble(result, "percent_indexed"));
            ii.setNumberOfUses(this.toLong(result, "number_of_uses"));
            ii.setGcStats(result.get("gc_stats"));
            ii.setCursorStats(result.get("cursor_stats"));
            ii.setDialectStats(result.get("dialect_stats"));
            return ii;
        }
        return result;
    }
    
    private Long toLong(final Map<String, Object> result, final String prop) {
        final Object val = result.getOrDefault(prop, "nan");
        final String valstring = val.toString();
        if (valstring.contains("nan") || valstring.contains("inf")) {
            return 0L;
        }
        if (val instanceof Double) {
            final Double d = (Double)val;
            return d.longValue();
        }
        return Long.valueOf(valstring);
    }
    
    private Double toDouble(final Map<String, Object> result, final String prop) {
        final Object val = result.getOrDefault(prop, "nan");
        final String valstring = val.toString();
        if (valstring.contains("nan")) {
            return 0.0;
        }
        if (!valstring.contains("inf")) {
            return Double.valueOf(valstring);
        }
        if (valstring.contains("-")) {
            return Double.NEGATIVE_INFINITY;
        }
        return Double.POSITIVE_INFINITY;
    }
}
