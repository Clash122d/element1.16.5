// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph;

import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import me.yic.xc_libs.redis.jedis.graph.entities.Path;
import java.util.HashMap;
import java.util.Map;
import me.yic.xc_libs.redis.jedis.graph.entities.Point;
import me.yic.xc_libs.redis.jedis.BuilderFactory;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.graph.entities.Edge;
import me.yic.xc_libs.redis.jedis.graph.entities.GraphEntity;
import me.yic.xc_libs.redis.jedis.graph.entities.Node;
import java.util.Iterator;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import java.util.Collections;
import me.yic.xc_libs.redis.jedis.exceptions.JedisDataException;
import java.util.List;
import me.yic.xc_libs.redis.jedis.Builder;

class ResultSetBuilder extends Builder<ResultSet>
{
    private final GraphCache graphCache;
    private static final ScalarType[] SCALAR_TYPES;
    private static final ResultSet.ColumnType[] COLUMN_TYPES;
    
    ResultSetBuilder(final GraphCache cache) {
        this.graphCache = cache;
    }
    
    @Override
    public ResultSet build(final Object data) {
        final List<Object> rawResponse = (List<Object>)data;
        if (rawResponse.get(rawResponse.size() - 1) instanceof JedisDataException) {
            throw (JedisDataException)rawResponse.get(rawResponse.size() - 1);
        }
        Object headerObject;
        Object recordsObject;
        Object statisticsObject;
        if (rawResponse.size() == 1) {
            headerObject = Collections.emptyList();
            recordsObject = Collections.emptyList();
            statisticsObject = rawResponse.get(0);
        }
        else {
            if (rawResponse.size() != 3) {
                throw new JedisException("Unrecognized graph response format.");
            }
            headerObject = rawResponse.get(0);
            recordsObject = rawResponse.get(1);
            statisticsObject = rawResponse.get(2);
        }
        final HeaderImpl header = this.parseHeader(headerObject);
        final List<Record> records = this.parseRecords(header, recordsObject);
        final StatisticsImpl statistics = this.parseStatistics(statisticsObject);
        return new ResultSetImpl((Header)header, (List)records, (Statistics)statistics);
    }
    
    private List<Record> parseRecords(final Header header, final Object data) {
        final List<List<Object>> rawResultSet = (List<List<Object>>)data;
        if (rawResultSet == null || rawResultSet.isEmpty()) {
            return new ArrayList<Record>(0);
        }
        final List<Record> results = new ArrayList<Record>(rawResultSet.size());
        for (final List<Object> row : rawResultSet) {
            final List<Object> parsedRow = new ArrayList<Object>(row.size());
            for (int i = 0; i < row.size(); ++i) {
                final List<Object> obj = row.get(i);
                final ResultSet.ColumnType objType = header.getSchemaTypes().get(i);
                switch (objType) {
                    case NODE: {
                        parsedRow.add(this.deserializeNode(obj));
                        break;
                    }
                    case RELATION: {
                        parsedRow.add(this.deserializeEdge(obj));
                        break;
                    }
                    case SCALAR: {
                        parsedRow.add(this.deserializeScalar(obj));
                        break;
                    }
                    default: {
                        parsedRow.add(null);
                        break;
                    }
                }
            }
            final Record record = new RecordImpl(header.getSchemaNames(), parsedRow);
            results.add(record);
        }
        return results;
    }
    
    private Node deserializeNode(final List<Object> rawNodeData) {
        final List<Long> labelsIndices = rawNodeData.get(1);
        final List<List<Object>> rawProperties = rawNodeData.get(2);
        final Node node = new Node(labelsIndices.size(), rawProperties.size());
        this.deserializeGraphEntityId(node, rawNodeData.get(0));
        for (final Long labelIndex : labelsIndices) {
            final String label = this.graphCache.getLabel(labelIndex.intValue());
            node.addLabel(label);
        }
        this.deserializeGraphEntityProperties(node, rawProperties);
        return node;
    }
    
    private void deserializeGraphEntityId(final GraphEntity graphEntity, final long id) {
        graphEntity.setId(id);
    }
    
    private Edge deserializeEdge(final List<Object> rawEdgeData) {
        final List<List<Object>> rawProperties = rawEdgeData.get(4);
        final Edge edge = new Edge(rawProperties.size());
        this.deserializeGraphEntityId(edge, rawEdgeData.get(0));
        final String relationshipType = this.graphCache.getRelationshipType(rawEdgeData.get(1).intValue());
        edge.setRelationshipType(relationshipType);
        edge.setSource(rawEdgeData.get(2));
        edge.setDestination(rawEdgeData.get(3));
        this.deserializeGraphEntityProperties(edge, rawProperties);
        return edge;
    }
    
    private void deserializeGraphEntityProperties(final GraphEntity entity, final List<List<Object>> rawProperties) {
        for (final List<Object> rawProperty : rawProperties) {
            final String name = this.graphCache.getPropertyName(rawProperty.get(0).intValue());
            final List<Object> propertyScalar = rawProperty.subList(1, rawProperty.size());
            entity.addProperty(name, this.deserializeScalar(propertyScalar));
        }
    }
    
    private Object deserializeScalar(final List<Object> rawScalarData) {
        final ScalarType type = this.getValueTypeFromObject(rawScalarData.get(0));
        final Object obj = rawScalarData.get(1);
        switch (type) {
            case NULL: {
                return null;
            }
            case BOOLEAN: {
                return Boolean.parseBoolean(SafeEncoder.encode((byte[])obj));
            }
            case DOUBLE: {
                return BuilderFactory.DOUBLE.build(obj);
            }
            case INTEGER: {
                return obj;
            }
            case STRING: {
                return SafeEncoder.encode((byte[])obj);
            }
            case ARRAY: {
                return this.deserializeArray(obj);
            }
            case NODE: {
                return this.deserializeNode((List<Object>)obj);
            }
            case EDGE: {
                return this.deserializeEdge((List<Object>)obj);
            }
            case PATH: {
                return this.deserializePath(obj);
            }
            case MAP: {
                return this.deserializeMap(obj);
            }
            case POINT: {
                return this.deserializePoint(obj);
            }
            default: {
                return obj;
            }
        }
    }
    
    private Object deserializePoint(final Object rawScalarData) {
        return new Point(BuilderFactory.DOUBLE_LIST.build(rawScalarData));
    }
    
    private Map<String, Object> deserializeMap(final Object rawScalarData) {
        final List<Object> keyTypeValueEntries = (List<Object>)rawScalarData;
        final int size = keyTypeValueEntries.size();
        final Map<String, Object> map = new HashMap<String, Object>(size >> 1);
        for (int i = 0; i < size; i += 2) {
            final String key = SafeEncoder.encode(keyTypeValueEntries.get(i));
            final Object value = this.deserializeScalar(keyTypeValueEntries.get(i + 1));
            map.put(key, value);
        }
        return map;
    }
    
    private Path deserializePath(final Object rawScalarData) {
        final List<List<Object>> array = (List<List<Object>>)rawScalarData;
        final List<Node> nodes = (List<Node>)this.deserializeScalar(array.get(0));
        final List<Edge> edges = (List<Edge>)this.deserializeScalar(array.get(1));
        return new Path(nodes, edges);
    }
    
    private List<Object> deserializeArray(final Object rawScalarData) {
        final List<List<Object>> array = (List<List<Object>>)rawScalarData;
        final List<Object> res = new ArrayList<Object>(array.size());
        for (final List<Object> arrayValue : array) {
            res.add(this.deserializeScalar(arrayValue));
        }
        return res;
    }
    
    private ScalarType getValueTypeFromObject(final Object rawScalarType) {
        return getScalarType(((Long)rawScalarType).intValue());
    }
    
    private static ScalarType getScalarType(final int index) {
        try {
            return ResultSetBuilder.SCALAR_TYPES[index];
        }
        catch (final IndexOutOfBoundsException e) {
            throw new JedisException("Unrecognized response type");
        }
    }
    
    private HeaderImpl parseHeader(final Object data) {
        if (data == null) {
            return new HeaderImpl();
        }
        final List<List<Object>> list = (List<List<Object>>)data;
        final List<ResultSet.ColumnType> types = new ArrayList<ResultSet.ColumnType>(list.size());
        final List<String> texts = new ArrayList<String>(list.size());
        for (final List<Object> tuple : list) {
            types.add(ResultSetBuilder.COLUMN_TYPES[tuple.get(0).intValue()]);
            texts.add(SafeEncoder.encode(tuple.get(1)));
        }
        return new HeaderImpl((List)types, (List)texts);
    }
    
    private StatisticsImpl parseStatistics(final Object data) {
        final Map<String, String> map = (Map<String, String>)((List)data).stream().map(SafeEncoder::encode).map(s -> s.split(": ")).collect(Collectors.toMap(sa -> sa[0], sa -> sa[1]));
        return new StatisticsImpl((Map)map);
    }
    
    static {
        SCALAR_TYPES = ScalarType.values();
        COLUMN_TYPES = ResultSet.ColumnType.values();
    }
    
    private class ResultSetImpl implements ResultSet
    {
        private final Header header;
        private final List<Record> results;
        private final Statistics statistics;
        
        private ResultSetImpl(final Header header, final List<Record> results, final Statistics statistics) {
            this.header = header;
            this.results = results;
            this.statistics = statistics;
        }
        
        @Override
        public Header getHeader() {
            return this.header;
        }
        
        @Override
        public Statistics getStatistics() {
            return this.statistics;
        }
        
        @Override
        public int size() {
            return this.results.size();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ResultSetImpl)) {
                return false;
            }
            final ResultSetImpl resultSet = (ResultSetImpl)o;
            return Objects.equals(this.getHeader(), resultSet.getHeader()) && Objects.equals(this.getStatistics(), resultSet.getStatistics()) && Objects.equals(this.results, resultSet.results);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.getHeader(), this.getStatistics(), this.results);
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder("ResultSetImpl{");
            sb.append("header=").append(this.header);
            sb.append(", statistics=").append(this.statistics);
            sb.append(", results=").append(this.results);
            sb.append('}');
            return sb.toString();
        }
        
        @Override
        public Iterator<Record> iterator() {
            return this.results.iterator();
        }
    }
    
    private enum ScalarType
    {
        UNKNOWN, 
        NULL, 
        STRING, 
        INTEGER, 
        BOOLEAN, 
        DOUBLE, 
        ARRAY, 
        EDGE, 
        NODE, 
        PATH, 
        MAP, 
        POINT;
    }
    
    private class RecordImpl implements Record
    {
        private final List<String> header;
        private final List<Object> values;
        
        public RecordImpl(final List<String> header, final List<Object> values) {
            this.header = header;
            this.values = values;
        }
        
        @Override
        public <T> T getValue(final int index) {
            return (T)this.values.get(index);
        }
        
        @Override
        public <T> T getValue(final String key) {
            return this.getValue(this.header.indexOf(key));
        }
        
        @Override
        public String getString(final int index) {
            return this.values.get(index).toString();
        }
        
        @Override
        public String getString(final String key) {
            return this.getString(this.header.indexOf(key));
        }
        
        @Override
        public List<String> keys() {
            return this.header;
        }
        
        @Override
        public List<Object> values() {
            return this.values;
        }
        
        @Override
        public boolean containsKey(final String key) {
            return this.header.contains(key);
        }
        
        @Override
        public int size() {
            return this.header.size();
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof RecordImpl)) {
                return false;
            }
            final RecordImpl record = (RecordImpl)o;
            return Objects.equals(this.header, record.header) && Objects.equals(this.values, record.values);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.header, this.values);
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder("Record{");
            sb.append("values=").append(this.values);
            sb.append('}');
            return sb.toString();
        }
    }
    
    private class HeaderImpl implements Header
    {
        private final List<ResultSet.ColumnType> schemaTypes;
        private final List<String> schemaNames;
        
        private HeaderImpl() {
            this.schemaTypes = Collections.emptyList();
            this.schemaNames = Collections.emptyList();
        }
        
        private HeaderImpl(final List<ResultSet.ColumnType> schemaTypes, final List<String> schemaNames) {
            this.schemaTypes = schemaTypes;
            this.schemaNames = schemaNames;
        }
        
        @Override
        public List<String> getSchemaNames() {
            return this.schemaNames;
        }
        
        @Override
        public List<ResultSet.ColumnType> getSchemaTypes() {
            return this.schemaTypes;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof HeaderImpl)) {
                return false;
            }
            final HeaderImpl header = (HeaderImpl)o;
            return Objects.equals(this.getSchemaTypes(), header.getSchemaTypes()) && Objects.equals(this.getSchemaNames(), header.getSchemaNames());
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.getSchemaTypes(), this.getSchemaNames());
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder("HeaderImpl{");
            sb.append("schemaTypes=").append(this.schemaTypes);
            sb.append(", schemaNames=").append(this.schemaNames);
            sb.append('}');
            return sb.toString();
        }
    }
    
    private class StatisticsImpl implements Statistics
    {
        private final Map<String, String> statistics;
        
        private StatisticsImpl(final Map<String, String> statistics) {
            this.statistics = statistics;
        }
        
        public String getStringValue(final String label) {
            return this.statistics.get(label);
        }
        
        private int getIntValue(final String label) {
            final String value = this.getStringValue(label);
            return (value == null) ? 0 : Integer.parseInt(value);
        }
        
        @Override
        public int nodesCreated() {
            return this.getIntValue("Nodes created");
        }
        
        @Override
        public int nodesDeleted() {
            return this.getIntValue("Nodes deleted");
        }
        
        @Override
        public int indicesCreated() {
            return this.getIntValue("Indices created");
        }
        
        @Override
        public int indicesDeleted() {
            return this.getIntValue("Indices deleted");
        }
        
        @Override
        public int labelsAdded() {
            return this.getIntValue("Labels added");
        }
        
        @Override
        public int relationshipsDeleted() {
            return this.getIntValue("Relationships deleted");
        }
        
        @Override
        public int relationshipsCreated() {
            return this.getIntValue("Relationships created");
        }
        
        @Override
        public int propertiesSet() {
            return this.getIntValue("Properties set");
        }
        
        @Override
        public boolean cachedExecution() {
            return "1".equals(this.getStringValue("Cached execution"));
        }
        
        @Override
        public String queryIntervalExecutionTime() {
            return this.getStringValue("Query internal execution time");
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof StatisticsImpl)) {
                return false;
            }
            final StatisticsImpl that = (StatisticsImpl)o;
            return Objects.equals(this.statistics, that.statistics);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.statistics);
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder("Statistics{");
            sb.append(this.statistics);
            sb.append('}');
            return sb.toString();
        }
    }
}
