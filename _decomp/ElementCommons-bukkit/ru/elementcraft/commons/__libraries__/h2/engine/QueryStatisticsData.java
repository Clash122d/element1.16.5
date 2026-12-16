// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import java.util.Iterator;
import java.util.Map;
import java.util.HashSet;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Comparator;

public class QueryStatisticsData
{
    private static final Comparator<QueryEntry> QUERY_ENTRY_COMPARATOR;
    private final HashMap<String, QueryEntry> map;
    private int maxQueryEntries;
    
    public QueryStatisticsData(final int maxQueryEntries) {
        this.map = new HashMap<String, QueryEntry>();
        this.maxQueryEntries = maxQueryEntries;
    }
    
    public synchronized void setMaxQueryEntries(final int maxQueryEntries) {
        this.maxQueryEntries = maxQueryEntries;
    }
    
    public synchronized List<QueryEntry> getQueries() {
        final ArrayList list = new ArrayList((Collection<? extends E>)this.map.values());
        list.sort(QueryStatisticsData.QUERY_ENTRY_COMPARATOR);
        return list.subList(0, Math.min(list.size(), this.maxQueryEntries));
    }
    
    public synchronized void update(final String s, final long n, final long n2) {
        QueryEntry value = this.map.get(s);
        if (value == null) {
            value = new QueryEntry(s);
            this.map.put(s, value);
        }
        value.update(n, n2);
        if (this.map.size() > this.maxQueryEntries * 1.5f) {
            final ArrayList list = new ArrayList(this.map.values());
            list.sort(QueryStatisticsData.QUERY_ENTRY_COMPARATOR);
            final HashSet set = new HashSet(list.subList(0, list.size() / 3));
            final Iterator<Map.Entry<String, QueryEntry>> iterator = this.map.entrySet().iterator();
            while (iterator.hasNext()) {
                if (set.contains(((Map.Entry<K, Object>)iterator.next()).getValue())) {
                    iterator.remove();
                }
            }
        }
    }
    
    static {
        QUERY_ENTRY_COMPARATOR = Comparator.comparingLong(queryEntry -> queryEntry.lastUpdateTime);
    }
    
    public static final class QueryEntry
    {
        public final String sqlStatement;
        public int count;
        public long lastUpdateTime;
        public long executionTimeMinNanos;
        public long executionTimeMaxNanos;
        public long executionTimeCumulativeNanos;
        public long rowCountMin;
        public long rowCountMax;
        public long rowCountCumulative;
        public double executionTimeMeanNanos;
        public double rowCountMean;
        private double executionTimeM2Nanos;
        private double rowCountM2;
        
        public QueryEntry(final String sqlStatement) {
            this.sqlStatement = sqlStatement;
        }
        
        void update(final long n, final long n2) {
            ++this.count;
            this.executionTimeMinNanos = Math.min(n, this.executionTimeMinNanos);
            this.executionTimeMaxNanos = Math.max(n, this.executionTimeMaxNanos);
            this.rowCountMin = Math.min(n2, this.rowCountMin);
            this.rowCountMax = Math.max(n2, this.rowCountMax);
            final double n3 = n2 - this.rowCountMean;
            this.rowCountMean += n3 / this.count;
            this.rowCountM2 += n3 * (n2 - this.rowCountMean);
            final double n4 = n - this.executionTimeMeanNanos;
            this.executionTimeMeanNanos += n4 / this.count;
            this.executionTimeM2Nanos += n4 * (n - this.executionTimeMeanNanos);
            this.executionTimeCumulativeNanos += n;
            this.rowCountCumulative += n2;
            this.lastUpdateTime = System.currentTimeMillis();
        }
        
        public double getExecutionTimeStandardDeviation() {
            return Math.sqrt(this.executionTimeM2Nanos / this.count);
        }
        
        public double getRowCountStandardDeviation() {
            return Math.sqrt(this.rowCountM2 / this.count);
        }
    }
}
