// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.index;

import java.util.List;
import java.util.Map;

public class IndexInfo
{
    private String name;
    private Map<String, Object> options;
    private Map<String, Object> definition;
    private List<Map<String, Object>> attributes;
    private Map<String, Object> gcStats;
    private Map<String, Object> cursorStats;
    private Map<String, Object> dialectStats;
    private Double docs;
    private Double maxDocId;
    private Double terms;
    private Double records;
    private Double invertedSize;
    private Double vectorIndexSize;
    private Double totalInvertedIndexBlocks;
    private Double offsetVectorsSize;
    private Double docTableSize;
    private Double sortableValuesSize;
    private Double keyTableSize;
    private Double recordsPerDocAverage;
    private Double bytesPerRecordAverage;
    private Double offsetsPerTermAverage;
    private Double offsetBitsPerRecordAverage;
    private Long hashIndexingFailures;
    private Double totalIndexingTime;
    private Long indexing;
    private Double percentIndexed;
    private Long numberOfUses;
    
    public String getName() {
        return this.name;
    }
    
    public IndexInfo setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Map<String, Object> getOptions() {
        return this.options;
    }
    
    public IndexInfo setOptions(final Map<String, Object> options) {
        this.options = options;
        return this;
    }
    
    public Map<String, Object> getDefinition() {
        return this.definition;
    }
    
    public IndexInfo setDefinition(final Map<String, Object> definition) {
        this.definition = definition;
        return this;
    }
    
    public List<Map<String, Object>> getAttributes() {
        return this.attributes;
    }
    
    public IndexInfo setAttributes(final List<Map<String, Object>> attributes) {
        this.attributes = attributes;
        return this;
    }
    
    public Map<String, Object> getGcStats() {
        return this.gcStats;
    }
    
    public IndexInfo setGcStats(final Map<String, Object> gcStats) {
        this.gcStats = gcStats;
        return this;
    }
    
    public Map<String, Object> getCursorStats() {
        return this.cursorStats;
    }
    
    public IndexInfo setCursorStats(final Map<String, Object> cursorStats) {
        this.cursorStats = cursorStats;
        return this;
    }
    
    public Map<String, Object> getDialectStats() {
        return this.dialectStats;
    }
    
    public IndexInfo setDialectStats(final Map<String, Object> dialectStats) {
        this.dialectStats = dialectStats;
        return this;
    }
    
    public Double getDocs() {
        return this.docs;
    }
    
    public IndexInfo setDocs(final Double docs) {
        this.docs = docs;
        return this;
    }
    
    public Double getMaxDocId() {
        return this.maxDocId;
    }
    
    public IndexInfo setMaxDocId(final Double maxDocId) {
        this.maxDocId = maxDocId;
        return this;
    }
    
    public Double getTerms() {
        return this.terms;
    }
    
    public IndexInfo setTerms(final Double terms) {
        this.terms = terms;
        return this;
    }
    
    public Double getRecords() {
        return this.records;
    }
    
    public IndexInfo setRecords(final Double records) {
        this.records = records;
        return this;
    }
    
    public Double getInvertedSize() {
        return this.invertedSize;
    }
    
    public IndexInfo setInvertedSize(final Double invertedSize) {
        this.invertedSize = invertedSize;
        return this;
    }
    
    public Double getVectorIndexSize() {
        return this.vectorIndexSize;
    }
    
    public IndexInfo setVectorIndexSize(final Double vectorIndexSize) {
        this.vectorIndexSize = vectorIndexSize;
        return this;
    }
    
    public Double getTotalInvertedIndexBlocks() {
        return this.totalInvertedIndexBlocks;
    }
    
    public IndexInfo setTotalInvertedIndexBlocks(final Double totalInvertedIndexBlocks) {
        this.totalInvertedIndexBlocks = totalInvertedIndexBlocks;
        return this;
    }
    
    public Double getOffsetVectorsSize() {
        return this.offsetVectorsSize;
    }
    
    public IndexInfo setOffsetVectorsSize(final Double offsetVectorsSize) {
        this.offsetVectorsSize = offsetVectorsSize;
        return this;
    }
    
    public Double getDocTableSize() {
        return this.docTableSize;
    }
    
    public IndexInfo setDocTableSize(final Double docTableSize) {
        this.docTableSize = docTableSize;
        return this;
    }
    
    public Double getSortableValuesSize() {
        return this.sortableValuesSize;
    }
    
    public IndexInfo setSortableValuesSize(final Double sortableValuesSize) {
        this.sortableValuesSize = sortableValuesSize;
        return this;
    }
    
    public Double getKeyTableSize() {
        return this.keyTableSize;
    }
    
    public IndexInfo setKeyTableSize(final Double keyTableSize) {
        this.keyTableSize = keyTableSize;
        return this;
    }
    
    public Double getRecordsPerDocAverage() {
        return this.recordsPerDocAverage;
    }
    
    public IndexInfo setRecordsPerDocAverage(final Double recordsPerDocAverage) {
        this.recordsPerDocAverage = recordsPerDocAverage;
        return this;
    }
    
    public Double getBytesPerRecordAverage() {
        return this.bytesPerRecordAverage;
    }
    
    public IndexInfo setBytesPerRecordAverage(final Double bytesPerRecordAverage) {
        this.bytesPerRecordAverage = bytesPerRecordAverage;
        return this;
    }
    
    public Double getOffsetsPerTermAverage() {
        return this.offsetsPerTermAverage;
    }
    
    public IndexInfo setOffsetsPerTermAverage(final Double offsetsPerTermAverage) {
        this.offsetsPerTermAverage = offsetsPerTermAverage;
        return this;
    }
    
    public Double getOffsetBitsPerRecordAverage() {
        return this.offsetBitsPerRecordAverage;
    }
    
    public IndexInfo setOffsetBitsPerRecordAverage(final Double offsetBitsPerRecordAverage) {
        this.offsetBitsPerRecordAverage = offsetBitsPerRecordAverage;
        return this;
    }
    
    public Long getHashIndexingFailures() {
        return this.hashIndexingFailures;
    }
    
    public IndexInfo setHashIndexingFailures(final Long hashIndexingFailures) {
        this.hashIndexingFailures = hashIndexingFailures;
        return this;
    }
    
    public Double getTotalIndexingTime() {
        return this.totalIndexingTime;
    }
    
    public IndexInfo setTotalIndexingTime(final Double totalIndexingTime) {
        this.totalIndexingTime = totalIndexingTime;
        return this;
    }
    
    public Long getIndexing() {
        return this.indexing;
    }
    
    public IndexInfo setIndexing(final Long indexing) {
        this.indexing = indexing;
        return this;
    }
    
    public Double getPercentIndexed() {
        return this.percentIndexed;
    }
    
    public IndexInfo setPercentIndexed(final Double percentIndexed) {
        this.percentIndexed = percentIndexed;
        return this;
    }
    
    public Long getNumberOfUses() {
        return this.numberOfUses;
    }
    
    public IndexInfo setNumberOfUses(final Long numberOfUses) {
        this.numberOfUses = numberOfUses;
        return this;
    }
    
    @Override
    public String toString() {
        return "IndexInfo{name='" + this.name + '\'' + ", options=" + this.options + ", definition=" + this.definition + ", attributes=" + this.attributes + ", gcStats=" + this.gcStats + ", cursorStats=" + this.cursorStats + ", dialectStats=" + this.dialectStats + ", docs=" + this.docs + ", maxDocId=" + this.maxDocId + ", terms=" + this.terms + ", records=" + this.records + ", invertedSize=" + this.invertedSize + ", vectorIndexSize=" + this.vectorIndexSize + ", totalInvertedIndexBlocks=" + this.totalInvertedIndexBlocks + ", offsetVectorsSize=" + this.offsetVectorsSize + ", docTableSize=" + this.docTableSize + ", sortableValuesSize=" + this.sortableValuesSize + ", keyTableSize=" + this.keyTableSize + ", recordsPerDocAverage=" + this.recordsPerDocAverage + ", bytesPerRecordAverage=" + this.bytesPerRecordAverage + ", offsetsPerTermAverage=" + this.offsetsPerTermAverage + ", offsetBitsPerRecordAverage=" + this.offsetBitsPerRecordAverage + ", hashIndexingFailures=" + this.hashIndexingFailures + ", totalIndexingTime=" + this.totalIndexingTime + ", indexing=" + this.indexing + ", percentIndexed=" + this.percentIndexed + ", numberOfUses=" + this.numberOfUses + '}';
    }
}
