// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.proto;

import me.lucko.spark.lib.protobuf.MessageLiteOrBuilder;
import me.lucko.spark.lib.protobuf.WireFormat;
import me.lucko.spark.lib.protobuf.MapEntryLite;
import me.lucko.spark.lib.protobuf.MessageLite;
import me.lucko.spark.lib.protobuf.CodedInputStream;
import java.io.IOException;
import java.io.InputStream;
import me.lucko.spark.lib.protobuf.ByteString;
import me.lucko.spark.lib.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import me.lucko.spark.lib.protobuf.AbstractMessageLite;
import java.util.List;
import me.lucko.spark.lib.protobuf.Parser;
import me.lucko.spark.lib.protobuf.MapFieldLite;
import me.lucko.spark.lib.protobuf.Internal;
import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.lib.protobuf.ExtensionRegistryLite;

public final class SparkSamplerProtos
{
    private SparkSamplerProtos() {
    }
    
    public static void registerAllExtensions(final ExtensionRegistryLite registry) {
    }
    
    public static final class SamplerData extends GeneratedMessageLite<SamplerData, Builder> implements SamplerDataOrBuilder
    {
        public static final int METADATA_FIELD_NUMBER = 1;
        private SamplerMetadata metadata_;
        public static final int THREADS_FIELD_NUMBER = 2;
        private Internal.ProtobufList<ThreadNode> threads_;
        public static final int CLASS_SOURCES_FIELD_NUMBER = 3;
        private MapFieldLite<String, String> classSources_;
        public static final int METHOD_SOURCES_FIELD_NUMBER = 4;
        private MapFieldLite<String, String> methodSources_;
        public static final int LINE_SOURCES_FIELD_NUMBER = 5;
        private MapFieldLite<String, String> lineSources_;
        public static final int TIME_WINDOWS_FIELD_NUMBER = 6;
        private Internal.IntList timeWindows_;
        private int timeWindowsMemoizedSerializedSize;
        public static final int TIME_WINDOW_STATISTICS_FIELD_NUMBER = 7;
        private MapFieldLite<Integer, SparkProtos.WindowStatistics> timeWindowStatistics_;
        public static final int CHANNEL_INFO_FIELD_NUMBER = 8;
        private SocketChannelInfo channelInfo_;
        private static final SamplerData DEFAULT_INSTANCE;
        private static volatile Parser<SamplerData> PARSER;
        
        private SamplerData() {
            this.classSources_ = MapFieldLite.emptyMapField();
            this.methodSources_ = MapFieldLite.emptyMapField();
            this.lineSources_ = MapFieldLite.emptyMapField();
            this.timeWindowsMemoizedSerializedSize = -1;
            this.timeWindowStatistics_ = MapFieldLite.emptyMapField();
            this.threads_ = GeneratedMessageLite.emptyProtobufList();
            this.timeWindows_ = GeneratedMessageLite.emptyIntList();
        }
        
        @Override
        public boolean hasMetadata() {
            return this.metadata_ != null;
        }
        
        @Override
        public SamplerMetadata getMetadata() {
            return (this.metadata_ == null) ? SamplerMetadata.getDefaultInstance() : this.metadata_;
        }
        
        private void setMetadata(final SamplerMetadata value) {
            value.getClass();
            this.metadata_ = value;
        }
        
        private void mergeMetadata(final SamplerMetadata value) {
            value.getClass();
            if (this.metadata_ != null && this.metadata_ != SamplerMetadata.getDefaultInstance()) {
                this.metadata_ = ((GeneratedMessageLite.Builder<SamplerMetadata, BuilderType>)SamplerMetadata.newBuilder(this.metadata_).mergeFrom(value)).buildPartial();
            }
            else {
                this.metadata_ = value;
            }
        }
        
        private void clearMetadata() {
            this.metadata_ = null;
        }
        
        @Override
        public List<ThreadNode> getThreadsList() {
            return this.threads_;
        }
        
        public List<? extends ThreadNodeOrBuilder> getThreadsOrBuilderList() {
            return this.threads_;
        }
        
        @Override
        public int getThreadsCount() {
            return this.threads_.size();
        }
        
        @Override
        public ThreadNode getThreads(final int index) {
            return this.threads_.get(index);
        }
        
        public ThreadNodeOrBuilder getThreadsOrBuilder(final int index) {
            return this.threads_.get(index);
        }
        
        private void ensureThreadsIsMutable() {
            final Internal.ProtobufList<ThreadNode> tmp = this.threads_;
            if (!tmp.isModifiable()) {
                this.threads_ = GeneratedMessageLite.mutableCopy(tmp);
            }
        }
        
        private void setThreads(final int index, final ThreadNode value) {
            value.getClass();
            this.ensureThreadsIsMutable();
            this.threads_.set(index, value);
        }
        
        private void addThreads(final ThreadNode value) {
            value.getClass();
            this.ensureThreadsIsMutable();
            this.threads_.add(value);
        }
        
        private void addThreads(final int index, final ThreadNode value) {
            value.getClass();
            this.ensureThreadsIsMutable();
            this.threads_.add(index, value);
        }
        
        private void addAllThreads(final Iterable<? extends ThreadNode> values) {
            this.ensureThreadsIsMutable();
            AbstractMessageLite.addAll(values, this.threads_);
        }
        
        private void clearThreads() {
            this.threads_ = GeneratedMessageLite.emptyProtobufList();
        }
        
        private void removeThreads(final int index) {
            this.ensureThreadsIsMutable();
            this.threads_.remove(index);
        }
        
        private MapFieldLite<String, String> internalGetClassSources() {
            return this.classSources_;
        }
        
        private MapFieldLite<String, String> internalGetMutableClassSources() {
            if (!this.classSources_.isMutable()) {
                this.classSources_ = this.classSources_.mutableCopy();
            }
            return this.classSources_;
        }
        
        @Override
        public int getClassSourcesCount() {
            return this.internalGetClassSources().size();
        }
        
        @Override
        public boolean containsClassSources(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetClassSources().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, String> getClassSources() {
            return this.getClassSourcesMap();
        }
        
        @Override
        public Map<String, String> getClassSourcesMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.internalGetClassSources());
        }
        
        @Override
        public String getClassSourcesOrDefault(final String key, final String defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetClassSources();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public String getClassSourcesOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetClassSources();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, String> getMutableClassSourcesMap() {
            return this.internalGetMutableClassSources();
        }
        
        private MapFieldLite<String, String> internalGetMethodSources() {
            return this.methodSources_;
        }
        
        private MapFieldLite<String, String> internalGetMutableMethodSources() {
            if (!this.methodSources_.isMutable()) {
                this.methodSources_ = this.methodSources_.mutableCopy();
            }
            return this.methodSources_;
        }
        
        @Override
        public int getMethodSourcesCount() {
            return this.internalGetMethodSources().size();
        }
        
        @Override
        public boolean containsMethodSources(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetMethodSources().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, String> getMethodSources() {
            return this.getMethodSourcesMap();
        }
        
        @Override
        public Map<String, String> getMethodSourcesMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.internalGetMethodSources());
        }
        
        @Override
        public String getMethodSourcesOrDefault(final String key, final String defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetMethodSources();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public String getMethodSourcesOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetMethodSources();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, String> getMutableMethodSourcesMap() {
            return this.internalGetMutableMethodSources();
        }
        
        private MapFieldLite<String, String> internalGetLineSources() {
            return this.lineSources_;
        }
        
        private MapFieldLite<String, String> internalGetMutableLineSources() {
            if (!this.lineSources_.isMutable()) {
                this.lineSources_ = this.lineSources_.mutableCopy();
            }
            return this.lineSources_;
        }
        
        @Override
        public int getLineSourcesCount() {
            return this.internalGetLineSources().size();
        }
        
        @Override
        public boolean containsLineSources(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetLineSources().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, String> getLineSources() {
            return this.getLineSourcesMap();
        }
        
        @Override
        public Map<String, String> getLineSourcesMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.internalGetLineSources());
        }
        
        @Override
        public String getLineSourcesOrDefault(final String key, final String defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetLineSources();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public String getLineSourcesOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetLineSources();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, String> getMutableLineSourcesMap() {
            return this.internalGetMutableLineSources();
        }
        
        @Override
        public List<Integer> getTimeWindowsList() {
            return this.timeWindows_;
        }
        
        @Override
        public int getTimeWindowsCount() {
            return this.timeWindows_.size();
        }
        
        @Override
        public int getTimeWindows(final int index) {
            return this.timeWindows_.getInt(index);
        }
        
        private void ensureTimeWindowsIsMutable() {
            final Internal.IntList tmp = this.timeWindows_;
            if (!tmp.isModifiable()) {
                this.timeWindows_ = GeneratedMessageLite.mutableCopy(tmp);
            }
        }
        
        private void setTimeWindows(final int index, final int value) {
            this.ensureTimeWindowsIsMutable();
            this.timeWindows_.setInt(index, value);
        }
        
        private void addTimeWindows(final int value) {
            this.ensureTimeWindowsIsMutable();
            this.timeWindows_.addInt(value);
        }
        
        private void addAllTimeWindows(final Iterable<? extends Integer> values) {
            this.ensureTimeWindowsIsMutable();
            AbstractMessageLite.addAll(values, this.timeWindows_);
        }
        
        private void clearTimeWindows() {
            this.timeWindows_ = GeneratedMessageLite.emptyIntList();
        }
        
        private MapFieldLite<Integer, SparkProtos.WindowStatistics> internalGetTimeWindowStatistics() {
            return this.timeWindowStatistics_;
        }
        
        private MapFieldLite<Integer, SparkProtos.WindowStatistics> internalGetMutableTimeWindowStatistics() {
            if (!this.timeWindowStatistics_.isMutable()) {
                this.timeWindowStatistics_ = this.timeWindowStatistics_.mutableCopy();
            }
            return this.timeWindowStatistics_;
        }
        
        @Override
        public int getTimeWindowStatisticsCount() {
            return this.internalGetTimeWindowStatistics().size();
        }
        
        @Override
        public boolean containsTimeWindowStatistics(final int key) {
            return this.internalGetTimeWindowStatistics().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<Integer, SparkProtos.WindowStatistics> getTimeWindowStatistics() {
            return this.getTimeWindowStatisticsMap();
        }
        
        @Override
        public Map<Integer, SparkProtos.WindowStatistics> getTimeWindowStatisticsMap() {
            return Collections.unmodifiableMap((Map<? extends Integer, ? extends SparkProtos.WindowStatistics>)this.internalGetTimeWindowStatistics());
        }
        
        @Override
        public SparkProtos.WindowStatistics getTimeWindowStatisticsOrDefault(final int key, final SparkProtos.WindowStatistics defaultValue) {
            final Map<Integer, SparkProtos.WindowStatistics> map = this.internalGetTimeWindowStatistics();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public SparkProtos.WindowStatistics getTimeWindowStatisticsOrThrow(final int key) {
            final Map<Integer, SparkProtos.WindowStatistics> map = this.internalGetTimeWindowStatistics();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<Integer, SparkProtos.WindowStatistics> getMutableTimeWindowStatisticsMap() {
            return this.internalGetMutableTimeWindowStatistics();
        }
        
        @Override
        public boolean hasChannelInfo() {
            return this.channelInfo_ != null;
        }
        
        @Override
        public SocketChannelInfo getChannelInfo() {
            return (this.channelInfo_ == null) ? SocketChannelInfo.getDefaultInstance() : this.channelInfo_;
        }
        
        private void setChannelInfo(final SocketChannelInfo value) {
            value.getClass();
            this.channelInfo_ = value;
        }
        
        private void mergeChannelInfo(final SocketChannelInfo value) {
            value.getClass();
            if (this.channelInfo_ != null && this.channelInfo_ != SocketChannelInfo.getDefaultInstance()) {
                this.channelInfo_ = ((GeneratedMessageLite.Builder<SocketChannelInfo, BuilderType>)SocketChannelInfo.newBuilder(this.channelInfo_).mergeFrom(value)).buildPartial();
            }
            else {
                this.channelInfo_ = value;
            }
        }
        
        private void clearChannelInfo() {
            this.channelInfo_ = null;
        }
        
        public static SamplerData parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, data);
        }
        
        public static SamplerData parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SamplerData parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, data);
        }
        
        public static SamplerData parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SamplerData parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, data);
        }
        
        public static SamplerData parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SamplerData parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, input);
        }
        
        public static SamplerData parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static SamplerData parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(SamplerData.DEFAULT_INSTANCE, input);
        }
        
        public static SamplerData parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(SamplerData.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static SamplerData parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, input);
        }
        
        public static SamplerData parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(SamplerData.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)SamplerData.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final SamplerData prototype) {
            return SamplerData.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new SamplerData();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "metadata_", "threads_", ThreadNode.class, "classSources_", ClassSourcesDefaultEntryHolder.defaultEntry, "methodSources_", MethodSourcesDefaultEntryHolder.defaultEntry, "lineSources_", LineSourcesDefaultEntryHolder.defaultEntry, "timeWindows_", "timeWindowStatistics_", TimeWindowStatisticsDefaultEntryHolder.defaultEntry, "channelInfo_" };
                    final String info = "\u0000\b\u0000\u0000\u0001\b\b\u0004\u0002\u0000\u0001\t\u0002\u001b\u00032\u00042\u00052\u0006'\u00072\b\t";
                    return GeneratedMessageLite.newMessageInfo(SamplerData.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return SamplerData.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<SamplerData> parser = SamplerData.PARSER;
                    if (parser == null) {
                        synchronized (SamplerData.class) {
                            parser = SamplerData.PARSER;
                            if (parser == null) {
                                parser = (SamplerData.PARSER = new DefaultInstanceBasedParser<SamplerData>(SamplerData.DEFAULT_INSTANCE));
                            }
                        }
                    }
                    return parser;
                }
                case GET_MEMOIZED_IS_INITIALIZED: {
                    return 1;
                }
                case SET_MEMOIZED_IS_INITIALIZED: {
                    return null;
                }
                default: {
                    throw new UnsupportedOperationException();
                }
            }
        }
        
        public static SamplerData getDefaultInstance() {
            return SamplerData.DEFAULT_INSTANCE;
        }
        
        public static Parser<SamplerData> parser() {
            return ((GeneratedMessageLite<SamplerData, BuilderType>)SamplerData.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final SamplerData defaultInstance = new SamplerData();
            GeneratedMessageLite.registerDefaultInstance(SamplerData.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        private static final class ClassSourcesDefaultEntryHolder
        {
            static final MapEntryLite<String, String> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");
            }
        }
        
        private static final class MethodSourcesDefaultEntryHolder
        {
            static final MapEntryLite<String, String> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");
            }
        }
        
        private static final class LineSourcesDefaultEntryHolder
        {
            static final MapEntryLite<String, String> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");
            }
        }
        
        private static final class TimeWindowStatisticsDefaultEntryHolder
        {
            static final MapEntryLite<Integer, SparkProtos.WindowStatistics> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.INT32, 0, WireFormat.FieldType.MESSAGE, SparkProtos.WindowStatistics.getDefaultInstance());
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<SamplerData, Builder> implements SamplerDataOrBuilder
        {
            private Builder() {
                super(SamplerData.DEFAULT_INSTANCE);
            }
            
            @Override
            public boolean hasMetadata() {
                return ((SamplerData)this.instance).hasMetadata();
            }
            
            @Override
            public SamplerMetadata getMetadata() {
                return ((SamplerData)this.instance).getMetadata();
            }
            
            public Builder setMetadata(final SamplerMetadata value) {
                this.copyOnWrite();
                ((SamplerData)this.instance).setMetadata(value);
                return this;
            }
            
            public Builder setMetadata(final SamplerMetadata.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerData)this.instance).setMetadata(((GeneratedMessageLite.Builder<SamplerMetadata, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeMetadata(final SamplerMetadata value) {
                this.copyOnWrite();
                ((SamplerData)this.instance).mergeMetadata(value);
                return this;
            }
            
            public Builder clearMetadata() {
                this.copyOnWrite();
                ((SamplerData)this.instance).clearMetadata();
                return this;
            }
            
            @Override
            public List<ThreadNode> getThreadsList() {
                return Collections.unmodifiableList((List<? extends ThreadNode>)((SamplerData)this.instance).getThreadsList());
            }
            
            @Override
            public int getThreadsCount() {
                return ((SamplerData)this.instance).getThreadsCount();
            }
            
            @Override
            public ThreadNode getThreads(final int index) {
                return ((SamplerData)this.instance).getThreads(index);
            }
            
            public Builder setThreads(final int index, final ThreadNode value) {
                this.copyOnWrite();
                ((SamplerData)this.instance).setThreads(index, value);
                return this;
            }
            
            public Builder setThreads(final int index, final ThreadNode.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerData)this.instance).setThreads(index, ((GeneratedMessageLite.Builder<ThreadNode, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addThreads(final ThreadNode value) {
                this.copyOnWrite();
                ((SamplerData)this.instance).addThreads(value);
                return this;
            }
            
            public Builder addThreads(final int index, final ThreadNode value) {
                this.copyOnWrite();
                ((SamplerData)this.instance).addThreads(index, value);
                return this;
            }
            
            public Builder addThreads(final ThreadNode.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerData)this.instance).addThreads(((GeneratedMessageLite.Builder<ThreadNode, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addThreads(final int index, final ThreadNode.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerData)this.instance).addThreads(index, ((GeneratedMessageLite.Builder<ThreadNode, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addAllThreads(final Iterable<? extends ThreadNode> values) {
                this.copyOnWrite();
                ((SamplerData)this.instance).addAllThreads(values);
                return this;
            }
            
            public Builder clearThreads() {
                this.copyOnWrite();
                ((SamplerData)this.instance).clearThreads();
                return this;
            }
            
            public Builder removeThreads(final int index) {
                this.copyOnWrite();
                ((SamplerData)this.instance).removeThreads(index);
                return this;
            }
            
            @Override
            public int getClassSourcesCount() {
                return ((SamplerData)this.instance).getClassSourcesMap().size();
            }
            
            @Override
            public boolean containsClassSources(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((SamplerData)this.instance).getClassSourcesMap().containsKey(key);
            }
            
            public Builder clearClassSources() {
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableClassSourcesMap().clear();
                return this;
            }
            
            public Builder removeClassSources(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableClassSourcesMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, String> getClassSources() {
                return this.getClassSourcesMap();
            }
            
            @Override
            public Map<String, String> getClassSourcesMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends String>)((SamplerData)this.instance).getClassSourcesMap());
            }
            
            @Override
            public String getClassSourcesOrDefault(final String key, final String defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerData)this.instance).getClassSourcesMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public String getClassSourcesOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerData)this.instance).getClassSourcesMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putClassSources(final String key, final String value) {
                final Class<?> keyClass = key.getClass();
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableClassSourcesMap().put(key, value);
                return this;
            }
            
            public Builder putAllClassSources(final Map<String, String> values) {
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableClassSourcesMap().putAll(values);
                return this;
            }
            
            @Override
            public int getMethodSourcesCount() {
                return ((SamplerData)this.instance).getMethodSourcesMap().size();
            }
            
            @Override
            public boolean containsMethodSources(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((SamplerData)this.instance).getMethodSourcesMap().containsKey(key);
            }
            
            public Builder clearMethodSources() {
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableMethodSourcesMap().clear();
                return this;
            }
            
            public Builder removeMethodSources(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableMethodSourcesMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, String> getMethodSources() {
                return this.getMethodSourcesMap();
            }
            
            @Override
            public Map<String, String> getMethodSourcesMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends String>)((SamplerData)this.instance).getMethodSourcesMap());
            }
            
            @Override
            public String getMethodSourcesOrDefault(final String key, final String defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerData)this.instance).getMethodSourcesMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public String getMethodSourcesOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerData)this.instance).getMethodSourcesMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putMethodSources(final String key, final String value) {
                final Class<?> keyClass = key.getClass();
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableMethodSourcesMap().put(key, value);
                return this;
            }
            
            public Builder putAllMethodSources(final Map<String, String> values) {
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableMethodSourcesMap().putAll(values);
                return this;
            }
            
            @Override
            public int getLineSourcesCount() {
                return ((SamplerData)this.instance).getLineSourcesMap().size();
            }
            
            @Override
            public boolean containsLineSources(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((SamplerData)this.instance).getLineSourcesMap().containsKey(key);
            }
            
            public Builder clearLineSources() {
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableLineSourcesMap().clear();
                return this;
            }
            
            public Builder removeLineSources(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableLineSourcesMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, String> getLineSources() {
                return this.getLineSourcesMap();
            }
            
            @Override
            public Map<String, String> getLineSourcesMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends String>)((SamplerData)this.instance).getLineSourcesMap());
            }
            
            @Override
            public String getLineSourcesOrDefault(final String key, final String defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerData)this.instance).getLineSourcesMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public String getLineSourcesOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerData)this.instance).getLineSourcesMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putLineSources(final String key, final String value) {
                final Class<?> keyClass = key.getClass();
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableLineSourcesMap().put(key, value);
                return this;
            }
            
            public Builder putAllLineSources(final Map<String, String> values) {
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableLineSourcesMap().putAll(values);
                return this;
            }
            
            @Override
            public List<Integer> getTimeWindowsList() {
                return Collections.unmodifiableList((List<? extends Integer>)((SamplerData)this.instance).getTimeWindowsList());
            }
            
            @Override
            public int getTimeWindowsCount() {
                return ((SamplerData)this.instance).getTimeWindowsCount();
            }
            
            @Override
            public int getTimeWindows(final int index) {
                return ((SamplerData)this.instance).getTimeWindows(index);
            }
            
            public Builder setTimeWindows(final int index, final int value) {
                this.copyOnWrite();
                ((SamplerData)this.instance).setTimeWindows(index, value);
                return this;
            }
            
            public Builder addTimeWindows(final int value) {
                this.copyOnWrite();
                ((SamplerData)this.instance).addTimeWindows(value);
                return this;
            }
            
            public Builder addAllTimeWindows(final Iterable<? extends Integer> values) {
                this.copyOnWrite();
                ((SamplerData)this.instance).addAllTimeWindows(values);
                return this;
            }
            
            public Builder clearTimeWindows() {
                this.copyOnWrite();
                ((SamplerData)this.instance).clearTimeWindows();
                return this;
            }
            
            @Override
            public int getTimeWindowStatisticsCount() {
                return ((SamplerData)this.instance).getTimeWindowStatisticsMap().size();
            }
            
            @Override
            public boolean containsTimeWindowStatistics(final int key) {
                return ((SamplerData)this.instance).getTimeWindowStatisticsMap().containsKey(key);
            }
            
            public Builder clearTimeWindowStatistics() {
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableTimeWindowStatisticsMap().clear();
                return this;
            }
            
            public Builder removeTimeWindowStatistics(final int key) {
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableTimeWindowStatisticsMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<Integer, SparkProtos.WindowStatistics> getTimeWindowStatistics() {
                return this.getTimeWindowStatisticsMap();
            }
            
            @Override
            public Map<Integer, SparkProtos.WindowStatistics> getTimeWindowStatisticsMap() {
                return Collections.unmodifiableMap((Map<? extends Integer, ? extends SparkProtos.WindowStatistics>)((SamplerData)this.instance).getTimeWindowStatisticsMap());
            }
            
            @Override
            public SparkProtos.WindowStatistics getTimeWindowStatisticsOrDefault(final int key, final SparkProtos.WindowStatistics defaultValue) {
                final Map<Integer, SparkProtos.WindowStatistics> map = ((SamplerData)this.instance).getTimeWindowStatisticsMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public SparkProtos.WindowStatistics getTimeWindowStatisticsOrThrow(final int key) {
                final Map<Integer, SparkProtos.WindowStatistics> map = ((SamplerData)this.instance).getTimeWindowStatisticsMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putTimeWindowStatistics(final int key, final SparkProtos.WindowStatistics value) {
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableTimeWindowStatisticsMap().put(key, value);
                return this;
            }
            
            public Builder putAllTimeWindowStatistics(final Map<Integer, SparkProtos.WindowStatistics> values) {
                this.copyOnWrite();
                ((SamplerData)this.instance).getMutableTimeWindowStatisticsMap().putAll(values);
                return this;
            }
            
            @Override
            public boolean hasChannelInfo() {
                return ((SamplerData)this.instance).hasChannelInfo();
            }
            
            @Override
            public SocketChannelInfo getChannelInfo() {
                return ((SamplerData)this.instance).getChannelInfo();
            }
            
            public Builder setChannelInfo(final SocketChannelInfo value) {
                this.copyOnWrite();
                ((SamplerData)this.instance).setChannelInfo(value);
                return this;
            }
            
            public Builder setChannelInfo(final SocketChannelInfo.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerData)this.instance).setChannelInfo(((GeneratedMessageLite.Builder<SocketChannelInfo, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeChannelInfo(final SocketChannelInfo value) {
                this.copyOnWrite();
                ((SamplerData)this.instance).mergeChannelInfo(value);
                return this;
            }
            
            public Builder clearChannelInfo() {
                this.copyOnWrite();
                ((SamplerData)this.instance).clearChannelInfo();
                return this;
            }
        }
    }
    
    public static final class SamplerMetadata extends GeneratedMessageLite<SamplerMetadata, Builder> implements SamplerMetadataOrBuilder
    {
        public static final int CREATOR_FIELD_NUMBER = 1;
        private SparkProtos.CommandSenderMetadata creator_;
        public static final int START_TIME_FIELD_NUMBER = 2;
        private long startTime_;
        public static final int INTERVAL_FIELD_NUMBER = 3;
        private int interval_;
        public static final int THREAD_DUMPER_FIELD_NUMBER = 4;
        private ThreadDumper threadDumper_;
        public static final int DATA_AGGREGATOR_FIELD_NUMBER = 5;
        private DataAggregator dataAggregator_;
        public static final int COMMENT_FIELD_NUMBER = 6;
        private String comment_;
        public static final int PLATFORM_METADATA_FIELD_NUMBER = 7;
        private SparkProtos.PlatformMetadata platformMetadata_;
        public static final int PLATFORM_STATISTICS_FIELD_NUMBER = 8;
        private SparkProtos.PlatformStatistics platformStatistics_;
        public static final int SYSTEM_STATISTICS_FIELD_NUMBER = 9;
        private SparkProtos.SystemStatistics systemStatistics_;
        public static final int SERVER_CONFIGURATIONS_FIELD_NUMBER = 10;
        private MapFieldLite<String, String> serverConfigurations_;
        public static final int END_TIME_FIELD_NUMBER = 11;
        private long endTime_;
        public static final int NUMBER_OF_TICKS_FIELD_NUMBER = 12;
        private int numberOfTicks_;
        public static final int SOURCES_FIELD_NUMBER = 13;
        private MapFieldLite<String, SourceMetadata> sources_;
        public static final int EXTRA_PLATFORM_METADATA_FIELD_NUMBER = 14;
        private MapFieldLite<String, String> extraPlatformMetadata_;
        public static final int SAMPLER_MODE_FIELD_NUMBER = 15;
        private int samplerMode_;
        private static final SamplerMetadata DEFAULT_INSTANCE;
        private static volatile Parser<SamplerMetadata> PARSER;
        
        private SamplerMetadata() {
            this.serverConfigurations_ = MapFieldLite.emptyMapField();
            this.sources_ = MapFieldLite.emptyMapField();
            this.extraPlatformMetadata_ = MapFieldLite.emptyMapField();
            this.comment_ = "";
        }
        
        @Override
        public boolean hasCreator() {
            return this.creator_ != null;
        }
        
        @Override
        public SparkProtos.CommandSenderMetadata getCreator() {
            return (this.creator_ == null) ? SparkProtos.CommandSenderMetadata.getDefaultInstance() : this.creator_;
        }
        
        private void setCreator(final SparkProtos.CommandSenderMetadata value) {
            value.getClass();
            this.creator_ = value;
        }
        
        private void mergeCreator(final SparkProtos.CommandSenderMetadata value) {
            value.getClass();
            if (this.creator_ != null && this.creator_ != SparkProtos.CommandSenderMetadata.getDefaultInstance()) {
                this.creator_ = ((GeneratedMessageLite.Builder<SparkProtos.CommandSenderMetadata, BuilderType>)SparkProtos.CommandSenderMetadata.newBuilder(this.creator_).mergeFrom(value)).buildPartial();
            }
            else {
                this.creator_ = value;
            }
        }
        
        private void clearCreator() {
            this.creator_ = null;
        }
        
        @Override
        public long getStartTime() {
            return this.startTime_;
        }
        
        private void setStartTime(final long value) {
            this.startTime_ = value;
        }
        
        private void clearStartTime() {
            this.startTime_ = 0L;
        }
        
        @Override
        public int getInterval() {
            return this.interval_;
        }
        
        private void setInterval(final int value) {
            this.interval_ = value;
        }
        
        private void clearInterval() {
            this.interval_ = 0;
        }
        
        @Override
        public boolean hasThreadDumper() {
            return this.threadDumper_ != null;
        }
        
        @Override
        public ThreadDumper getThreadDumper() {
            return (this.threadDumper_ == null) ? ThreadDumper.getDefaultInstance() : this.threadDumper_;
        }
        
        private void setThreadDumper(final ThreadDumper value) {
            value.getClass();
            this.threadDumper_ = value;
        }
        
        private void mergeThreadDumper(final ThreadDumper value) {
            value.getClass();
            if (this.threadDumper_ != null && this.threadDumper_ != ThreadDumper.getDefaultInstance()) {
                this.threadDumper_ = ((GeneratedMessageLite.Builder<ThreadDumper, BuilderType>)ThreadDumper.newBuilder(this.threadDumper_).mergeFrom(value)).buildPartial();
            }
            else {
                this.threadDumper_ = value;
            }
        }
        
        private void clearThreadDumper() {
            this.threadDumper_ = null;
        }
        
        @Override
        public boolean hasDataAggregator() {
            return this.dataAggregator_ != null;
        }
        
        @Override
        public DataAggregator getDataAggregator() {
            return (this.dataAggregator_ == null) ? DataAggregator.getDefaultInstance() : this.dataAggregator_;
        }
        
        private void setDataAggregator(final DataAggregator value) {
            value.getClass();
            this.dataAggregator_ = value;
        }
        
        private void mergeDataAggregator(final DataAggregator value) {
            value.getClass();
            if (this.dataAggregator_ != null && this.dataAggregator_ != DataAggregator.getDefaultInstance()) {
                this.dataAggregator_ = ((GeneratedMessageLite.Builder<DataAggregator, BuilderType>)DataAggregator.newBuilder(this.dataAggregator_).mergeFrom(value)).buildPartial();
            }
            else {
                this.dataAggregator_ = value;
            }
        }
        
        private void clearDataAggregator() {
            this.dataAggregator_ = null;
        }
        
        @Override
        public String getComment() {
            return this.comment_;
        }
        
        @Override
        public ByteString getCommentBytes() {
            return ByteString.copyFromUtf8(this.comment_);
        }
        
        private void setComment(final String value) {
            final Class<?> valueClass = value.getClass();
            this.comment_ = value;
        }
        
        private void clearComment() {
            this.comment_ = getDefaultInstance().getComment();
        }
        
        private void setCommentBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.comment_ = value.toStringUtf8();
        }
        
        @Override
        public boolean hasPlatformMetadata() {
            return this.platformMetadata_ != null;
        }
        
        @Override
        public SparkProtos.PlatformMetadata getPlatformMetadata() {
            return (this.platformMetadata_ == null) ? SparkProtos.PlatformMetadata.getDefaultInstance() : this.platformMetadata_;
        }
        
        private void setPlatformMetadata(final SparkProtos.PlatformMetadata value) {
            value.getClass();
            this.platformMetadata_ = value;
        }
        
        private void mergePlatformMetadata(final SparkProtos.PlatformMetadata value) {
            value.getClass();
            if (this.platformMetadata_ != null && this.platformMetadata_ != SparkProtos.PlatformMetadata.getDefaultInstance()) {
                this.platformMetadata_ = ((GeneratedMessageLite.Builder<SparkProtos.PlatformMetadata, BuilderType>)SparkProtos.PlatformMetadata.newBuilder(this.platformMetadata_).mergeFrom(value)).buildPartial();
            }
            else {
                this.platformMetadata_ = value;
            }
        }
        
        private void clearPlatformMetadata() {
            this.platformMetadata_ = null;
        }
        
        @Override
        public boolean hasPlatformStatistics() {
            return this.platformStatistics_ != null;
        }
        
        @Override
        public SparkProtos.PlatformStatistics getPlatformStatistics() {
            return (this.platformStatistics_ == null) ? SparkProtos.PlatformStatistics.getDefaultInstance() : this.platformStatistics_;
        }
        
        private void setPlatformStatistics(final SparkProtos.PlatformStatistics value) {
            value.getClass();
            this.platformStatistics_ = value;
        }
        
        private void mergePlatformStatistics(final SparkProtos.PlatformStatistics value) {
            value.getClass();
            if (this.platformStatistics_ != null && this.platformStatistics_ != SparkProtos.PlatformStatistics.getDefaultInstance()) {
                this.platformStatistics_ = ((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics, BuilderType>)SparkProtos.PlatformStatistics.newBuilder(this.platformStatistics_).mergeFrom(value)).buildPartial();
            }
            else {
                this.platformStatistics_ = value;
            }
        }
        
        private void clearPlatformStatistics() {
            this.platformStatistics_ = null;
        }
        
        @Override
        public boolean hasSystemStatistics() {
            return this.systemStatistics_ != null;
        }
        
        @Override
        public SparkProtos.SystemStatistics getSystemStatistics() {
            return (this.systemStatistics_ == null) ? SparkProtos.SystemStatistics.getDefaultInstance() : this.systemStatistics_;
        }
        
        private void setSystemStatistics(final SparkProtos.SystemStatistics value) {
            value.getClass();
            this.systemStatistics_ = value;
        }
        
        private void mergeSystemStatistics(final SparkProtos.SystemStatistics value) {
            value.getClass();
            if (this.systemStatistics_ != null && this.systemStatistics_ != SparkProtos.SystemStatistics.getDefaultInstance()) {
                this.systemStatistics_ = ((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics, BuilderType>)SparkProtos.SystemStatistics.newBuilder(this.systemStatistics_).mergeFrom(value)).buildPartial();
            }
            else {
                this.systemStatistics_ = value;
            }
        }
        
        private void clearSystemStatistics() {
            this.systemStatistics_ = null;
        }
        
        private MapFieldLite<String, String> internalGetServerConfigurations() {
            return this.serverConfigurations_;
        }
        
        private MapFieldLite<String, String> internalGetMutableServerConfigurations() {
            if (!this.serverConfigurations_.isMutable()) {
                this.serverConfigurations_ = this.serverConfigurations_.mutableCopy();
            }
            return this.serverConfigurations_;
        }
        
        @Override
        public int getServerConfigurationsCount() {
            return this.internalGetServerConfigurations().size();
        }
        
        @Override
        public boolean containsServerConfigurations(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetServerConfigurations().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, String> getServerConfigurations() {
            return this.getServerConfigurationsMap();
        }
        
        @Override
        public Map<String, String> getServerConfigurationsMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.internalGetServerConfigurations());
        }
        
        @Override
        public String getServerConfigurationsOrDefault(final String key, final String defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetServerConfigurations();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public String getServerConfigurationsOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetServerConfigurations();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, String> getMutableServerConfigurationsMap() {
            return this.internalGetMutableServerConfigurations();
        }
        
        @Override
        public long getEndTime() {
            return this.endTime_;
        }
        
        private void setEndTime(final long value) {
            this.endTime_ = value;
        }
        
        private void clearEndTime() {
            this.endTime_ = 0L;
        }
        
        @Override
        public int getNumberOfTicks() {
            return this.numberOfTicks_;
        }
        
        private void setNumberOfTicks(final int value) {
            this.numberOfTicks_ = value;
        }
        
        private void clearNumberOfTicks() {
            this.numberOfTicks_ = 0;
        }
        
        private MapFieldLite<String, SourceMetadata> internalGetSources() {
            return this.sources_;
        }
        
        private MapFieldLite<String, SourceMetadata> internalGetMutableSources() {
            if (!this.sources_.isMutable()) {
                this.sources_ = this.sources_.mutableCopy();
            }
            return this.sources_;
        }
        
        @Override
        public int getSourcesCount() {
            return this.internalGetSources().size();
        }
        
        @Override
        public boolean containsSources(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetSources().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, SourceMetadata> getSources() {
            return this.getSourcesMap();
        }
        
        @Override
        public Map<String, SourceMetadata> getSourcesMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends SourceMetadata>)this.internalGetSources());
        }
        
        @Override
        public SourceMetadata getSourcesOrDefault(final String key, final SourceMetadata defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, SourceMetadata> map = this.internalGetSources();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public SourceMetadata getSourcesOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, SourceMetadata> map = this.internalGetSources();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, SourceMetadata> getMutableSourcesMap() {
            return this.internalGetMutableSources();
        }
        
        private MapFieldLite<String, String> internalGetExtraPlatformMetadata() {
            return this.extraPlatformMetadata_;
        }
        
        private MapFieldLite<String, String> internalGetMutableExtraPlatformMetadata() {
            if (!this.extraPlatformMetadata_.isMutable()) {
                this.extraPlatformMetadata_ = this.extraPlatformMetadata_.mutableCopy();
            }
            return this.extraPlatformMetadata_;
        }
        
        @Override
        public int getExtraPlatformMetadataCount() {
            return this.internalGetExtraPlatformMetadata().size();
        }
        
        @Override
        public boolean containsExtraPlatformMetadata(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetExtraPlatformMetadata().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, String> getExtraPlatformMetadata() {
            return this.getExtraPlatformMetadataMap();
        }
        
        @Override
        public Map<String, String> getExtraPlatformMetadataMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.internalGetExtraPlatformMetadata());
        }
        
        @Override
        public String getExtraPlatformMetadataOrDefault(final String key, final String defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetExtraPlatformMetadata();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public String getExtraPlatformMetadataOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, String> map = this.internalGetExtraPlatformMetadata();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, String> getMutableExtraPlatformMetadataMap() {
            return this.internalGetMutableExtraPlatformMetadata();
        }
        
        @Override
        public int getSamplerModeValue() {
            return this.samplerMode_;
        }
        
        @Override
        public SamplerMode getSamplerMode() {
            final SamplerMode result = SamplerMode.forNumber(this.samplerMode_);
            return (result == null) ? SamplerMode.UNRECOGNIZED : result;
        }
        
        private void setSamplerModeValue(final int value) {
            this.samplerMode_ = value;
        }
        
        private void setSamplerMode(final SamplerMode value) {
            this.samplerMode_ = value.getNumber();
        }
        
        private void clearSamplerMode() {
            this.samplerMode_ = 0;
        }
        
        public static SamplerMetadata parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static SamplerMetadata parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SamplerMetadata parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static SamplerMetadata parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SamplerMetadata parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static SamplerMetadata parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SamplerMetadata parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static SamplerMetadata parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static SamplerMetadata parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(SamplerMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static SamplerMetadata parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(SamplerMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static SamplerMetadata parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static SamplerMetadata parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(SamplerMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)SamplerMetadata.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final SamplerMetadata prototype) {
            return SamplerMetadata.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new SamplerMetadata();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "creator_", "startTime_", "interval_", "threadDumper_", "dataAggregator_", "comment_", "platformMetadata_", "platformStatistics_", "systemStatistics_", "serverConfigurations_", ServerConfigurationsDefaultEntryHolder.defaultEntry, "endTime_", "numberOfTicks_", "sources_", SourcesDefaultEntryHolder.defaultEntry, "extraPlatformMetadata_", ExtraPlatformMetadataDefaultEntryHolder.defaultEntry, "samplerMode_" };
                    final String info = "\u0000\u000f\u0000\u0000\u0001\u000f\u000f\u0003\u0000\u0000\u0001\t\u0002\u0002\u0003\u0004\u0004\t\u0005\t\u0006\u0208\u0007\t\b\t\t\t\n2\u000b\u0002\f\u0004\r2\u000e2\u000f\f";
                    return GeneratedMessageLite.newMessageInfo(SamplerMetadata.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return SamplerMetadata.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<SamplerMetadata> parser = SamplerMetadata.PARSER;
                    if (parser == null) {
                        synchronized (SamplerMetadata.class) {
                            parser = SamplerMetadata.PARSER;
                            if (parser == null) {
                                parser = (SamplerMetadata.PARSER = new DefaultInstanceBasedParser<SamplerMetadata>(SamplerMetadata.DEFAULT_INSTANCE));
                            }
                        }
                    }
                    return parser;
                }
                case GET_MEMOIZED_IS_INITIALIZED: {
                    return 1;
                }
                case SET_MEMOIZED_IS_INITIALIZED: {
                    return null;
                }
                default: {
                    throw new UnsupportedOperationException();
                }
            }
        }
        
        public static SamplerMetadata getDefaultInstance() {
            return SamplerMetadata.DEFAULT_INSTANCE;
        }
        
        public static Parser<SamplerMetadata> parser() {
            return ((GeneratedMessageLite<SamplerMetadata, BuilderType>)SamplerMetadata.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final SamplerMetadata defaultInstance = new SamplerMetadata();
            GeneratedMessageLite.registerDefaultInstance(SamplerMetadata.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public enum SamplerMode implements Internal.EnumLite
        {
            EXECUTION(0), 
            ALLOCATION(1), 
            UNRECOGNIZED(-1);
            
            public static final int EXECUTION_VALUE = 0;
            public static final int ALLOCATION_VALUE = 1;
            private static final Internal.EnumLiteMap<SamplerMode> internalValueMap;
            private final int value;
            
            @Override
            public final int getNumber() {
                if (this == SamplerMode.UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }
            
            @Deprecated
            public static SamplerMode valueOf(final int value) {
                return forNumber(value);
            }
            
            public static SamplerMode forNumber(final int value) {
                switch (value) {
                    case 0: {
                        return SamplerMode.EXECUTION;
                    }
                    case 1: {
                        return SamplerMode.ALLOCATION;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            public static Internal.EnumLiteMap<SamplerMode> internalGetValueMap() {
                return SamplerMode.internalValueMap;
            }
            
            public static Internal.EnumVerifier internalGetVerifier() {
                return SamplerModeVerifier.INSTANCE;
            }
            
            private SamplerMode(final int value) {
                this.value = value;
            }
            
            static {
                internalValueMap = new Internal.EnumLiteMap<SamplerMode>() {
                    @Override
                    public SamplerMode findValueByNumber(final int number) {
                        return SamplerMode.forNumber(number);
                    }
                };
            }
            
            private static final class SamplerModeVerifier implements Internal.EnumVerifier
            {
                static final Internal.EnumVerifier INSTANCE;
                
                @Override
                public boolean isInRange(final int number) {
                    return SamplerMode.forNumber(number) != null;
                }
                
                static {
                    INSTANCE = new SamplerModeVerifier();
                }
            }
        }
        
        public static final class ThreadDumper extends GeneratedMessageLite<ThreadDumper, Builder> implements ThreadDumperOrBuilder
        {
            public static final int TYPE_FIELD_NUMBER = 1;
            private int type_;
            public static final int IDS_FIELD_NUMBER = 2;
            private Internal.LongList ids_;
            private int idsMemoizedSerializedSize;
            public static final int PATTERNS_FIELD_NUMBER = 3;
            private Internal.ProtobufList<String> patterns_;
            private static final ThreadDumper DEFAULT_INSTANCE;
            private static volatile Parser<ThreadDumper> PARSER;
            
            private ThreadDumper() {
                this.idsMemoizedSerializedSize = -1;
                this.ids_ = GeneratedMessageLite.emptyLongList();
                this.patterns_ = GeneratedMessageLite.emptyProtobufList();
            }
            
            @Override
            public int getTypeValue() {
                return this.type_;
            }
            
            @Override
            public Type getType() {
                final Type result = Type.forNumber(this.type_);
                return (result == null) ? Type.UNRECOGNIZED : result;
            }
            
            private void setTypeValue(final int value) {
                this.type_ = value;
            }
            
            private void setType(final Type value) {
                this.type_ = value.getNumber();
            }
            
            private void clearType() {
                this.type_ = 0;
            }
            
            @Override
            public List<Long> getIdsList() {
                return this.ids_;
            }
            
            @Override
            public int getIdsCount() {
                return this.ids_.size();
            }
            
            @Override
            public long getIds(final int index) {
                return this.ids_.getLong(index);
            }
            
            private void ensureIdsIsMutable() {
                final Internal.LongList tmp = this.ids_;
                if (!tmp.isModifiable()) {
                    this.ids_ = GeneratedMessageLite.mutableCopy(tmp);
                }
            }
            
            private void setIds(final int index, final long value) {
                this.ensureIdsIsMutable();
                this.ids_.setLong(index, value);
            }
            
            private void addIds(final long value) {
                this.ensureIdsIsMutable();
                this.ids_.addLong(value);
            }
            
            private void addAllIds(final Iterable<? extends Long> values) {
                this.ensureIdsIsMutable();
                AbstractMessageLite.addAll(values, this.ids_);
            }
            
            private void clearIds() {
                this.ids_ = GeneratedMessageLite.emptyLongList();
            }
            
            @Override
            public List<String> getPatternsList() {
                return this.patterns_;
            }
            
            @Override
            public int getPatternsCount() {
                return this.patterns_.size();
            }
            
            @Override
            public String getPatterns(final int index) {
                return this.patterns_.get(index);
            }
            
            @Override
            public ByteString getPatternsBytes(final int index) {
                return ByteString.copyFromUtf8(this.patterns_.get(index));
            }
            
            private void ensurePatternsIsMutable() {
                final Internal.ProtobufList<String> tmp = this.patterns_;
                if (!tmp.isModifiable()) {
                    this.patterns_ = GeneratedMessageLite.mutableCopy(tmp);
                }
            }
            
            private void setPatterns(final int index, final String value) {
                final Class<?> valueClass = value.getClass();
                this.ensurePatternsIsMutable();
                this.patterns_.set(index, value);
            }
            
            private void addPatterns(final String value) {
                final Class<?> valueClass = value.getClass();
                this.ensurePatternsIsMutable();
                this.patterns_.add(value);
            }
            
            private void addAllPatterns(final Iterable<String> values) {
                this.ensurePatternsIsMutable();
                AbstractMessageLite.addAll(values, this.patterns_);
            }
            
            private void clearPatterns() {
                this.patterns_ = GeneratedMessageLite.emptyProtobufList();
            }
            
            private void addPatternsBytes(final ByteString value) {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                this.ensurePatternsIsMutable();
                this.patterns_.add(value.toStringUtf8());
            }
            
            public static ThreadDumper parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, data);
            }
            
            public static ThreadDumper parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static ThreadDumper parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, data);
            }
            
            public static ThreadDumper parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static ThreadDumper parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, data);
            }
            
            public static ThreadDumper parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static ThreadDumper parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, input);
            }
            
            public static ThreadDumper parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static ThreadDumper parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(ThreadDumper.DEFAULT_INSTANCE, input);
            }
            
            public static ThreadDumper parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(ThreadDumper.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static ThreadDumper parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, input);
            }
            
            public static ThreadDumper parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(ThreadDumper.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)ThreadDumper.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final ThreadDumper prototype) {
                return ThreadDumper.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new ThreadDumper();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "type_", "ids_", "patterns_" };
                        final String info = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0002\u0000\u0001\f\u0002%\u0003\u021a";
                        return GeneratedMessageLite.newMessageInfo(ThreadDumper.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return ThreadDumper.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<ThreadDumper> parser = ThreadDumper.PARSER;
                        if (parser == null) {
                            synchronized (ThreadDumper.class) {
                                parser = ThreadDumper.PARSER;
                                if (parser == null) {
                                    parser = (ThreadDumper.PARSER = new DefaultInstanceBasedParser<ThreadDumper>(ThreadDumper.DEFAULT_INSTANCE));
                                }
                            }
                        }
                        return parser;
                    }
                    case GET_MEMOIZED_IS_INITIALIZED: {
                        return 1;
                    }
                    case SET_MEMOIZED_IS_INITIALIZED: {
                        return null;
                    }
                    default: {
                        throw new UnsupportedOperationException();
                    }
                }
            }
            
            public static ThreadDumper getDefaultInstance() {
                return ThreadDumper.DEFAULT_INSTANCE;
            }
            
            public static Parser<ThreadDumper> parser() {
                return ((GeneratedMessageLite<ThreadDumper, BuilderType>)ThreadDumper.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final ThreadDumper defaultInstance = new ThreadDumper();
                GeneratedMessageLite.registerDefaultInstance(ThreadDumper.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public enum Type implements Internal.EnumLite
            {
                ALL(0), 
                SPECIFIC(1), 
                REGEX(2), 
                UNRECOGNIZED(-1);
                
                public static final int ALL_VALUE = 0;
                public static final int SPECIFIC_VALUE = 1;
                public static final int REGEX_VALUE = 2;
                private static final Internal.EnumLiteMap<Type> internalValueMap;
                private final int value;
                
                @Override
                public final int getNumber() {
                    if (this == Type.UNRECOGNIZED) {
                        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                    }
                    return this.value;
                }
                
                @Deprecated
                public static Type valueOf(final int value) {
                    return forNumber(value);
                }
                
                public static Type forNumber(final int value) {
                    switch (value) {
                        case 0: {
                            return Type.ALL;
                        }
                        case 1: {
                            return Type.SPECIFIC;
                        }
                        case 2: {
                            return Type.REGEX;
                        }
                        default: {
                            return null;
                        }
                    }
                }
                
                public static Internal.EnumLiteMap<Type> internalGetValueMap() {
                    return Type.internalValueMap;
                }
                
                public static Internal.EnumVerifier internalGetVerifier() {
                    return TypeVerifier.INSTANCE;
                }
                
                private Type(final int value) {
                    this.value = value;
                }
                
                static {
                    internalValueMap = new Internal.EnumLiteMap<Type>() {
                        @Override
                        public Type findValueByNumber(final int number) {
                            return Type.forNumber(number);
                        }
                    };
                }
                
                private static final class TypeVerifier implements Internal.EnumVerifier
                {
                    static final Internal.EnumVerifier INSTANCE;
                    
                    @Override
                    public boolean isInRange(final int number) {
                        return Type.forNumber(number) != null;
                    }
                    
                    static {
                        INSTANCE = new TypeVerifier();
                    }
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<ThreadDumper, Builder> implements ThreadDumperOrBuilder
            {
                private Builder() {
                    super(ThreadDumper.DEFAULT_INSTANCE);
                }
                
                @Override
                public int getTypeValue() {
                    return ((ThreadDumper)this.instance).getTypeValue();
                }
                
                public Builder setTypeValue(final int value) {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).setTypeValue(value);
                    return this;
                }
                
                @Override
                public Type getType() {
                    return ((ThreadDumper)this.instance).getType();
                }
                
                public Builder setType(final Type value) {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).setType(value);
                    return this;
                }
                
                public Builder clearType() {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).clearType();
                    return this;
                }
                
                @Override
                public List<Long> getIdsList() {
                    return Collections.unmodifiableList((List<? extends Long>)((ThreadDumper)this.instance).getIdsList());
                }
                
                @Override
                public int getIdsCount() {
                    return ((ThreadDumper)this.instance).getIdsCount();
                }
                
                @Override
                public long getIds(final int index) {
                    return ((ThreadDumper)this.instance).getIds(index);
                }
                
                public Builder setIds(final int index, final long value) {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).setIds(index, value);
                    return this;
                }
                
                public Builder addIds(final long value) {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).addIds(value);
                    return this;
                }
                
                public Builder addAllIds(final Iterable<? extends Long> values) {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).addAllIds(values);
                    return this;
                }
                
                public Builder clearIds() {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).clearIds();
                    return this;
                }
                
                @Override
                public List<String> getPatternsList() {
                    return Collections.unmodifiableList((List<? extends String>)((ThreadDumper)this.instance).getPatternsList());
                }
                
                @Override
                public int getPatternsCount() {
                    return ((ThreadDumper)this.instance).getPatternsCount();
                }
                
                @Override
                public String getPatterns(final int index) {
                    return ((ThreadDumper)this.instance).getPatterns(index);
                }
                
                @Override
                public ByteString getPatternsBytes(final int index) {
                    return ((ThreadDumper)this.instance).getPatternsBytes(index);
                }
                
                public Builder setPatterns(final int index, final String value) {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).setPatterns(index, value);
                    return this;
                }
                
                public Builder addPatterns(final String value) {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).addPatterns(value);
                    return this;
                }
                
                public Builder addAllPatterns(final Iterable<String> values) {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).addAllPatterns(values);
                    return this;
                }
                
                public Builder clearPatterns() {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).clearPatterns();
                    return this;
                }
                
                public Builder addPatternsBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((ThreadDumper)this.instance).addPatternsBytes(value);
                    return this;
                }
            }
        }
        
        public static final class DataAggregator extends GeneratedMessageLite<DataAggregator, Builder> implements DataAggregatorOrBuilder
        {
            public static final int TYPE_FIELD_NUMBER = 1;
            private int type_;
            public static final int THREAD_GROUPER_FIELD_NUMBER = 2;
            private int threadGrouper_;
            public static final int TICK_LENGTH_THRESHOLD_FIELD_NUMBER = 3;
            private long tickLengthThreshold_;
            public static final int NUMBER_OF_INCLUDED_TICKS_FIELD_NUMBER = 4;
            private int numberOfIncludedTicks_;
            private static final DataAggregator DEFAULT_INSTANCE;
            private static volatile Parser<DataAggregator> PARSER;
            
            private DataAggregator() {
            }
            
            @Override
            public int getTypeValue() {
                return this.type_;
            }
            
            @Override
            public Type getType() {
                final Type result = Type.forNumber(this.type_);
                return (result == null) ? Type.UNRECOGNIZED : result;
            }
            
            private void setTypeValue(final int value) {
                this.type_ = value;
            }
            
            private void setType(final Type value) {
                this.type_ = value.getNumber();
            }
            
            private void clearType() {
                this.type_ = 0;
            }
            
            @Override
            public int getThreadGrouperValue() {
                return this.threadGrouper_;
            }
            
            @Override
            public ThreadGrouper getThreadGrouper() {
                final ThreadGrouper result = ThreadGrouper.forNumber(this.threadGrouper_);
                return (result == null) ? ThreadGrouper.UNRECOGNIZED : result;
            }
            
            private void setThreadGrouperValue(final int value) {
                this.threadGrouper_ = value;
            }
            
            private void setThreadGrouper(final ThreadGrouper value) {
                this.threadGrouper_ = value.getNumber();
            }
            
            private void clearThreadGrouper() {
                this.threadGrouper_ = 0;
            }
            
            @Override
            public long getTickLengthThreshold() {
                return this.tickLengthThreshold_;
            }
            
            private void setTickLengthThreshold(final long value) {
                this.tickLengthThreshold_ = value;
            }
            
            private void clearTickLengthThreshold() {
                this.tickLengthThreshold_ = 0L;
            }
            
            @Override
            public int getNumberOfIncludedTicks() {
                return this.numberOfIncludedTicks_;
            }
            
            private void setNumberOfIncludedTicks(final int value) {
                this.numberOfIncludedTicks_ = value;
            }
            
            private void clearNumberOfIncludedTicks() {
                this.numberOfIncludedTicks_ = 0;
            }
            
            public static DataAggregator parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, data);
            }
            
            public static DataAggregator parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static DataAggregator parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, data);
            }
            
            public static DataAggregator parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static DataAggregator parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, data);
            }
            
            public static DataAggregator parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static DataAggregator parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, input);
            }
            
            public static DataAggregator parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static DataAggregator parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(DataAggregator.DEFAULT_INSTANCE, input);
            }
            
            public static DataAggregator parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(DataAggregator.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static DataAggregator parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, input);
            }
            
            public static DataAggregator parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(DataAggregator.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)DataAggregator.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final DataAggregator prototype) {
                return DataAggregator.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new DataAggregator();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "type_", "threadGrouper_", "tickLengthThreshold_", "numberOfIncludedTicks_" };
                        final String info = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002\f\u0003\u0002\u0004\u0004";
                        return GeneratedMessageLite.newMessageInfo(DataAggregator.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return DataAggregator.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<DataAggregator> parser = DataAggregator.PARSER;
                        if (parser == null) {
                            synchronized (DataAggregator.class) {
                                parser = DataAggregator.PARSER;
                                if (parser == null) {
                                    parser = (DataAggregator.PARSER = new DefaultInstanceBasedParser<DataAggregator>(DataAggregator.DEFAULT_INSTANCE));
                                }
                            }
                        }
                        return parser;
                    }
                    case GET_MEMOIZED_IS_INITIALIZED: {
                        return 1;
                    }
                    case SET_MEMOIZED_IS_INITIALIZED: {
                        return null;
                    }
                    default: {
                        throw new UnsupportedOperationException();
                    }
                }
            }
            
            public static DataAggregator getDefaultInstance() {
                return DataAggregator.DEFAULT_INSTANCE;
            }
            
            public static Parser<DataAggregator> parser() {
                return ((GeneratedMessageLite<DataAggregator, BuilderType>)DataAggregator.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final DataAggregator defaultInstance = new DataAggregator();
                GeneratedMessageLite.registerDefaultInstance(DataAggregator.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public enum Type implements Internal.EnumLite
            {
                SIMPLE(0), 
                TICKED(1), 
                UNRECOGNIZED(-1);
                
                public static final int SIMPLE_VALUE = 0;
                public static final int TICKED_VALUE = 1;
                private static final Internal.EnumLiteMap<Type> internalValueMap;
                private final int value;
                
                @Override
                public final int getNumber() {
                    if (this == Type.UNRECOGNIZED) {
                        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                    }
                    return this.value;
                }
                
                @Deprecated
                public static Type valueOf(final int value) {
                    return forNumber(value);
                }
                
                public static Type forNumber(final int value) {
                    switch (value) {
                        case 0: {
                            return Type.SIMPLE;
                        }
                        case 1: {
                            return Type.TICKED;
                        }
                        default: {
                            return null;
                        }
                    }
                }
                
                public static Internal.EnumLiteMap<Type> internalGetValueMap() {
                    return Type.internalValueMap;
                }
                
                public static Internal.EnumVerifier internalGetVerifier() {
                    return TypeVerifier.INSTANCE;
                }
                
                private Type(final int value) {
                    this.value = value;
                }
                
                static {
                    internalValueMap = new Internal.EnumLiteMap<Type>() {
                        @Override
                        public Type findValueByNumber(final int number) {
                            return Type.forNumber(number);
                        }
                    };
                }
                
                private static final class TypeVerifier implements Internal.EnumVerifier
                {
                    static final Internal.EnumVerifier INSTANCE;
                    
                    @Override
                    public boolean isInRange(final int number) {
                        return Type.forNumber(number) != null;
                    }
                    
                    static {
                        INSTANCE = new TypeVerifier();
                    }
                }
            }
            
            public enum ThreadGrouper implements Internal.EnumLite
            {
                BY_NAME(0), 
                BY_POOL(1), 
                AS_ONE(2), 
                UNRECOGNIZED(-1);
                
                public static final int BY_NAME_VALUE = 0;
                public static final int BY_POOL_VALUE = 1;
                public static final int AS_ONE_VALUE = 2;
                private static final Internal.EnumLiteMap<ThreadGrouper> internalValueMap;
                private final int value;
                
                @Override
                public final int getNumber() {
                    if (this == ThreadGrouper.UNRECOGNIZED) {
                        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                    }
                    return this.value;
                }
                
                @Deprecated
                public static ThreadGrouper valueOf(final int value) {
                    return forNumber(value);
                }
                
                public static ThreadGrouper forNumber(final int value) {
                    switch (value) {
                        case 0: {
                            return ThreadGrouper.BY_NAME;
                        }
                        case 1: {
                            return ThreadGrouper.BY_POOL;
                        }
                        case 2: {
                            return ThreadGrouper.AS_ONE;
                        }
                        default: {
                            return null;
                        }
                    }
                }
                
                public static Internal.EnumLiteMap<ThreadGrouper> internalGetValueMap() {
                    return ThreadGrouper.internalValueMap;
                }
                
                public static Internal.EnumVerifier internalGetVerifier() {
                    return ThreadGrouperVerifier.INSTANCE;
                }
                
                private ThreadGrouper(final int value) {
                    this.value = value;
                }
                
                static {
                    internalValueMap = new Internal.EnumLiteMap<ThreadGrouper>() {
                        @Override
                        public ThreadGrouper findValueByNumber(final int number) {
                            return ThreadGrouper.forNumber(number);
                        }
                    };
                }
                
                private static final class ThreadGrouperVerifier implements Internal.EnumVerifier
                {
                    static final Internal.EnumVerifier INSTANCE;
                    
                    @Override
                    public boolean isInRange(final int number) {
                        return ThreadGrouper.forNumber(number) != null;
                    }
                    
                    static {
                        INSTANCE = new ThreadGrouperVerifier();
                    }
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<DataAggregator, Builder> implements DataAggregatorOrBuilder
            {
                private Builder() {
                    super(DataAggregator.DEFAULT_INSTANCE);
                }
                
                @Override
                public int getTypeValue() {
                    return ((DataAggregator)this.instance).getTypeValue();
                }
                
                public Builder setTypeValue(final int value) {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).setTypeValue(value);
                    return this;
                }
                
                @Override
                public Type getType() {
                    return ((DataAggregator)this.instance).getType();
                }
                
                public Builder setType(final Type value) {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).setType(value);
                    return this;
                }
                
                public Builder clearType() {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).clearType();
                    return this;
                }
                
                @Override
                public int getThreadGrouperValue() {
                    return ((DataAggregator)this.instance).getThreadGrouperValue();
                }
                
                public Builder setThreadGrouperValue(final int value) {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).setThreadGrouperValue(value);
                    return this;
                }
                
                @Override
                public ThreadGrouper getThreadGrouper() {
                    return ((DataAggregator)this.instance).getThreadGrouper();
                }
                
                public Builder setThreadGrouper(final ThreadGrouper value) {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).setThreadGrouper(value);
                    return this;
                }
                
                public Builder clearThreadGrouper() {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).clearThreadGrouper();
                    return this;
                }
                
                @Override
                public long getTickLengthThreshold() {
                    return ((DataAggregator)this.instance).getTickLengthThreshold();
                }
                
                public Builder setTickLengthThreshold(final long value) {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).setTickLengthThreshold(value);
                    return this;
                }
                
                public Builder clearTickLengthThreshold() {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).clearTickLengthThreshold();
                    return this;
                }
                
                @Override
                public int getNumberOfIncludedTicks() {
                    return ((DataAggregator)this.instance).getNumberOfIncludedTicks();
                }
                
                public Builder setNumberOfIncludedTicks(final int value) {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).setNumberOfIncludedTicks(value);
                    return this;
                }
                
                public Builder clearNumberOfIncludedTicks() {
                    this.copyOnWrite();
                    ((DataAggregator)this.instance).clearNumberOfIncludedTicks();
                    return this;
                }
            }
        }
        
        public static final class SourceMetadata extends GeneratedMessageLite<SourceMetadata, Builder> implements SourceMetadataOrBuilder
        {
            public static final int NAME_FIELD_NUMBER = 1;
            private String name_;
            public static final int VERSION_FIELD_NUMBER = 2;
            private String version_;
            private static final SourceMetadata DEFAULT_INSTANCE;
            private static volatile Parser<SourceMetadata> PARSER;
            
            private SourceMetadata() {
                this.name_ = "";
                this.version_ = "";
            }
            
            @Override
            public String getName() {
                return this.name_;
            }
            
            @Override
            public ByteString getNameBytes() {
                return ByteString.copyFromUtf8(this.name_);
            }
            
            private void setName(final String value) {
                final Class<?> valueClass = value.getClass();
                this.name_ = value;
            }
            
            private void clearName() {
                this.name_ = getDefaultInstance().getName();
            }
            
            private void setNameBytes(final ByteString value) {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                this.name_ = value.toStringUtf8();
            }
            
            @Override
            public String getVersion() {
                return this.version_;
            }
            
            @Override
            public ByteString getVersionBytes() {
                return ByteString.copyFromUtf8(this.version_);
            }
            
            private void setVersion(final String value) {
                final Class<?> valueClass = value.getClass();
                this.version_ = value;
            }
            
            private void clearVersion() {
                this.version_ = getDefaultInstance().getVersion();
            }
            
            private void setVersionBytes(final ByteString value) {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                this.version_ = value.toStringUtf8();
            }
            
            public static SourceMetadata parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, data);
            }
            
            public static SourceMetadata parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static SourceMetadata parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, data);
            }
            
            public static SourceMetadata parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static SourceMetadata parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, data);
            }
            
            public static SourceMetadata parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static SourceMetadata parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, input);
            }
            
            public static SourceMetadata parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static SourceMetadata parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(SourceMetadata.DEFAULT_INSTANCE, input);
            }
            
            public static SourceMetadata parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(SourceMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static SourceMetadata parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, input);
            }
            
            public static SourceMetadata parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(SourceMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)SourceMetadata.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final SourceMetadata prototype) {
                return SourceMetadata.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new SourceMetadata();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "name_", "version_" };
                        final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\u0208";
                        return GeneratedMessageLite.newMessageInfo(SourceMetadata.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return SourceMetadata.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<SourceMetadata> parser = SourceMetadata.PARSER;
                        if (parser == null) {
                            synchronized (SourceMetadata.class) {
                                parser = SourceMetadata.PARSER;
                                if (parser == null) {
                                    parser = (SourceMetadata.PARSER = new DefaultInstanceBasedParser<SourceMetadata>(SourceMetadata.DEFAULT_INSTANCE));
                                }
                            }
                        }
                        return parser;
                    }
                    case GET_MEMOIZED_IS_INITIALIZED: {
                        return 1;
                    }
                    case SET_MEMOIZED_IS_INITIALIZED: {
                        return null;
                    }
                    default: {
                        throw new UnsupportedOperationException();
                    }
                }
            }
            
            public static SourceMetadata getDefaultInstance() {
                return SourceMetadata.DEFAULT_INSTANCE;
            }
            
            public static Parser<SourceMetadata> parser() {
                return ((GeneratedMessageLite<SourceMetadata, BuilderType>)SourceMetadata.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final SourceMetadata defaultInstance = new SourceMetadata();
                GeneratedMessageLite.registerDefaultInstance(SourceMetadata.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<SourceMetadata, Builder> implements SourceMetadataOrBuilder
            {
                private Builder() {
                    super(SourceMetadata.DEFAULT_INSTANCE);
                }
                
                @Override
                public String getName() {
                    return ((SourceMetadata)this.instance).getName();
                }
                
                @Override
                public ByteString getNameBytes() {
                    return ((SourceMetadata)this.instance).getNameBytes();
                }
                
                public Builder setName(final String value) {
                    this.copyOnWrite();
                    ((SourceMetadata)this.instance).setName(value);
                    return this;
                }
                
                public Builder clearName() {
                    this.copyOnWrite();
                    ((SourceMetadata)this.instance).clearName();
                    return this;
                }
                
                public Builder setNameBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((SourceMetadata)this.instance).setNameBytes(value);
                    return this;
                }
                
                @Override
                public String getVersion() {
                    return ((SourceMetadata)this.instance).getVersion();
                }
                
                @Override
                public ByteString getVersionBytes() {
                    return ((SourceMetadata)this.instance).getVersionBytes();
                }
                
                public Builder setVersion(final String value) {
                    this.copyOnWrite();
                    ((SourceMetadata)this.instance).setVersion(value);
                    return this;
                }
                
                public Builder clearVersion() {
                    this.copyOnWrite();
                    ((SourceMetadata)this.instance).clearVersion();
                    return this;
                }
                
                public Builder setVersionBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((SourceMetadata)this.instance).setVersionBytes(value);
                    return this;
                }
            }
        }
        
        private static final class ServerConfigurationsDefaultEntryHolder
        {
            static final MapEntryLite<String, String> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");
            }
        }
        
        private static final class SourcesDefaultEntryHolder
        {
            static final MapEntryLite<String, SourceMetadata> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, SourceMetadata.getDefaultInstance());
            }
        }
        
        private static final class ExtraPlatformMetadataDefaultEntryHolder
        {
            static final MapEntryLite<String, String> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<SamplerMetadata, Builder> implements SamplerMetadataOrBuilder
        {
            private Builder() {
                super(SamplerMetadata.DEFAULT_INSTANCE);
            }
            
            @Override
            public boolean hasCreator() {
                return ((SamplerMetadata)this.instance).hasCreator();
            }
            
            @Override
            public SparkProtos.CommandSenderMetadata getCreator() {
                return ((SamplerMetadata)this.instance).getCreator();
            }
            
            public Builder setCreator(final SparkProtos.CommandSenderMetadata value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setCreator(value);
                return this;
            }
            
            public Builder setCreator(final SparkProtos.CommandSenderMetadata.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setCreator(((GeneratedMessageLite.Builder<SparkProtos.CommandSenderMetadata, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeCreator(final SparkProtos.CommandSenderMetadata value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).mergeCreator(value);
                return this;
            }
            
            public Builder clearCreator() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearCreator();
                return this;
            }
            
            @Override
            public long getStartTime() {
                return ((SamplerMetadata)this.instance).getStartTime();
            }
            
            public Builder setStartTime(final long value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setStartTime(value);
                return this;
            }
            
            public Builder clearStartTime() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearStartTime();
                return this;
            }
            
            @Override
            public int getInterval() {
                return ((SamplerMetadata)this.instance).getInterval();
            }
            
            public Builder setInterval(final int value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setInterval(value);
                return this;
            }
            
            public Builder clearInterval() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearInterval();
                return this;
            }
            
            @Override
            public boolean hasThreadDumper() {
                return ((SamplerMetadata)this.instance).hasThreadDumper();
            }
            
            @Override
            public ThreadDumper getThreadDumper() {
                return ((SamplerMetadata)this.instance).getThreadDumper();
            }
            
            public Builder setThreadDumper(final ThreadDumper value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setThreadDumper(value);
                return this;
            }
            
            public Builder setThreadDumper(final ThreadDumper.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setThreadDumper(((GeneratedMessageLite.Builder<ThreadDumper, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeThreadDumper(final ThreadDumper value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).mergeThreadDumper(value);
                return this;
            }
            
            public Builder clearThreadDumper() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearThreadDumper();
                return this;
            }
            
            @Override
            public boolean hasDataAggregator() {
                return ((SamplerMetadata)this.instance).hasDataAggregator();
            }
            
            @Override
            public DataAggregator getDataAggregator() {
                return ((SamplerMetadata)this.instance).getDataAggregator();
            }
            
            public Builder setDataAggregator(final DataAggregator value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setDataAggregator(value);
                return this;
            }
            
            public Builder setDataAggregator(final DataAggregator.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setDataAggregator(((GeneratedMessageLite.Builder<DataAggregator, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeDataAggregator(final DataAggregator value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).mergeDataAggregator(value);
                return this;
            }
            
            public Builder clearDataAggregator() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearDataAggregator();
                return this;
            }
            
            @Override
            public String getComment() {
                return ((SamplerMetadata)this.instance).getComment();
            }
            
            @Override
            public ByteString getCommentBytes() {
                return ((SamplerMetadata)this.instance).getCommentBytes();
            }
            
            public Builder setComment(final String value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setComment(value);
                return this;
            }
            
            public Builder clearComment() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearComment();
                return this;
            }
            
            public Builder setCommentBytes(final ByteString value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setCommentBytes(value);
                return this;
            }
            
            @Override
            public boolean hasPlatformMetadata() {
                return ((SamplerMetadata)this.instance).hasPlatformMetadata();
            }
            
            @Override
            public SparkProtos.PlatformMetadata getPlatformMetadata() {
                return ((SamplerMetadata)this.instance).getPlatformMetadata();
            }
            
            public Builder setPlatformMetadata(final SparkProtos.PlatformMetadata value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setPlatformMetadata(value);
                return this;
            }
            
            public Builder setPlatformMetadata(final SparkProtos.PlatformMetadata.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setPlatformMetadata(((GeneratedMessageLite.Builder<SparkProtos.PlatformMetadata, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergePlatformMetadata(final SparkProtos.PlatformMetadata value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).mergePlatformMetadata(value);
                return this;
            }
            
            public Builder clearPlatformMetadata() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearPlatformMetadata();
                return this;
            }
            
            @Override
            public boolean hasPlatformStatistics() {
                return ((SamplerMetadata)this.instance).hasPlatformStatistics();
            }
            
            @Override
            public SparkProtos.PlatformStatistics getPlatformStatistics() {
                return ((SamplerMetadata)this.instance).getPlatformStatistics();
            }
            
            public Builder setPlatformStatistics(final SparkProtos.PlatformStatistics value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setPlatformStatistics(value);
                return this;
            }
            
            public Builder setPlatformStatistics(final SparkProtos.PlatformStatistics.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setPlatformStatistics(((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergePlatformStatistics(final SparkProtos.PlatformStatistics value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).mergePlatformStatistics(value);
                return this;
            }
            
            public Builder clearPlatformStatistics() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearPlatformStatistics();
                return this;
            }
            
            @Override
            public boolean hasSystemStatistics() {
                return ((SamplerMetadata)this.instance).hasSystemStatistics();
            }
            
            @Override
            public SparkProtos.SystemStatistics getSystemStatistics() {
                return ((SamplerMetadata)this.instance).getSystemStatistics();
            }
            
            public Builder setSystemStatistics(final SparkProtos.SystemStatistics value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setSystemStatistics(value);
                return this;
            }
            
            public Builder setSystemStatistics(final SparkProtos.SystemStatistics.Builder builderForValue) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setSystemStatistics(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeSystemStatistics(final SparkProtos.SystemStatistics value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).mergeSystemStatistics(value);
                return this;
            }
            
            public Builder clearSystemStatistics() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearSystemStatistics();
                return this;
            }
            
            @Override
            public int getServerConfigurationsCount() {
                return ((SamplerMetadata)this.instance).getServerConfigurationsMap().size();
            }
            
            @Override
            public boolean containsServerConfigurations(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((SamplerMetadata)this.instance).getServerConfigurationsMap().containsKey(key);
            }
            
            public Builder clearServerConfigurations() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableServerConfigurationsMap().clear();
                return this;
            }
            
            public Builder removeServerConfigurations(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableServerConfigurationsMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, String> getServerConfigurations() {
                return this.getServerConfigurationsMap();
            }
            
            @Override
            public Map<String, String> getServerConfigurationsMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends String>)((SamplerMetadata)this.instance).getServerConfigurationsMap());
            }
            
            @Override
            public String getServerConfigurationsOrDefault(final String key, final String defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerMetadata)this.instance).getServerConfigurationsMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public String getServerConfigurationsOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerMetadata)this.instance).getServerConfigurationsMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putServerConfigurations(final String key, final String value) {
                final Class<?> keyClass = key.getClass();
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableServerConfigurationsMap().put(key, value);
                return this;
            }
            
            public Builder putAllServerConfigurations(final Map<String, String> values) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableServerConfigurationsMap().putAll(values);
                return this;
            }
            
            @Override
            public long getEndTime() {
                return ((SamplerMetadata)this.instance).getEndTime();
            }
            
            public Builder setEndTime(final long value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setEndTime(value);
                return this;
            }
            
            public Builder clearEndTime() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearEndTime();
                return this;
            }
            
            @Override
            public int getNumberOfTicks() {
                return ((SamplerMetadata)this.instance).getNumberOfTicks();
            }
            
            public Builder setNumberOfTicks(final int value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setNumberOfTicks(value);
                return this;
            }
            
            public Builder clearNumberOfTicks() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearNumberOfTicks();
                return this;
            }
            
            @Override
            public int getSourcesCount() {
                return ((SamplerMetadata)this.instance).getSourcesMap().size();
            }
            
            @Override
            public boolean containsSources(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((SamplerMetadata)this.instance).getSourcesMap().containsKey(key);
            }
            
            public Builder clearSources() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableSourcesMap().clear();
                return this;
            }
            
            public Builder removeSources(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableSourcesMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, SourceMetadata> getSources() {
                return this.getSourcesMap();
            }
            
            @Override
            public Map<String, SourceMetadata> getSourcesMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends SourceMetadata>)((SamplerMetadata)this.instance).getSourcesMap());
            }
            
            @Override
            public SourceMetadata getSourcesOrDefault(final String key, final SourceMetadata defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, SourceMetadata> map = ((SamplerMetadata)this.instance).getSourcesMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public SourceMetadata getSourcesOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, SourceMetadata> map = ((SamplerMetadata)this.instance).getSourcesMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putSources(final String key, final SourceMetadata value) {
                final Class<?> keyClass = key.getClass();
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableSourcesMap().put(key, value);
                return this;
            }
            
            public Builder putAllSources(final Map<String, SourceMetadata> values) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableSourcesMap().putAll(values);
                return this;
            }
            
            @Override
            public int getExtraPlatformMetadataCount() {
                return ((SamplerMetadata)this.instance).getExtraPlatformMetadataMap().size();
            }
            
            @Override
            public boolean containsExtraPlatformMetadata(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((SamplerMetadata)this.instance).getExtraPlatformMetadataMap().containsKey(key);
            }
            
            public Builder clearExtraPlatformMetadata() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableExtraPlatformMetadataMap().clear();
                return this;
            }
            
            public Builder removeExtraPlatformMetadata(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableExtraPlatformMetadataMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, String> getExtraPlatformMetadata() {
                return this.getExtraPlatformMetadataMap();
            }
            
            @Override
            public Map<String, String> getExtraPlatformMetadataMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends String>)((SamplerMetadata)this.instance).getExtraPlatformMetadataMap());
            }
            
            @Override
            public String getExtraPlatformMetadataOrDefault(final String key, final String defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerMetadata)this.instance).getExtraPlatformMetadataMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public String getExtraPlatformMetadataOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, String> map = ((SamplerMetadata)this.instance).getExtraPlatformMetadataMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putExtraPlatformMetadata(final String key, final String value) {
                final Class<?> keyClass = key.getClass();
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableExtraPlatformMetadataMap().put(key, value);
                return this;
            }
            
            public Builder putAllExtraPlatformMetadata(final Map<String, String> values) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).getMutableExtraPlatformMetadataMap().putAll(values);
                return this;
            }
            
            @Override
            public int getSamplerModeValue() {
                return ((SamplerMetadata)this.instance).getSamplerModeValue();
            }
            
            public Builder setSamplerModeValue(final int value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setSamplerModeValue(value);
                return this;
            }
            
            @Override
            public SamplerMode getSamplerMode() {
                return ((SamplerMetadata)this.instance).getSamplerMode();
            }
            
            public Builder setSamplerMode(final SamplerMode value) {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).setSamplerMode(value);
                return this;
            }
            
            public Builder clearSamplerMode() {
                this.copyOnWrite();
                ((SamplerMetadata)this.instance).clearSamplerMode();
                return this;
            }
        }
        
        public interface DataAggregatorOrBuilder extends MessageLiteOrBuilder
        {
            int getTypeValue();
            
            DataAggregator.Type getType();
            
            int getThreadGrouperValue();
            
            DataAggregator.ThreadGrouper getThreadGrouper();
            
            long getTickLengthThreshold();
            
            int getNumberOfIncludedTicks();
        }
        
        public interface ThreadDumperOrBuilder extends MessageLiteOrBuilder
        {
            int getTypeValue();
            
            ThreadDumper.Type getType();
            
            List<Long> getIdsList();
            
            int getIdsCount();
            
            long getIds(final int p0);
            
            List<String> getPatternsList();
            
            int getPatternsCount();
            
            String getPatterns(final int p0);
            
            ByteString getPatternsBytes(final int p0);
        }
        
        public interface SourceMetadataOrBuilder extends MessageLiteOrBuilder
        {
            String getName();
            
            ByteString getNameBytes();
            
            String getVersion();
            
            ByteString getVersionBytes();
        }
    }
    
    public static final class ThreadNode extends GeneratedMessageLite<ThreadNode, Builder> implements ThreadNodeOrBuilder
    {
        public static final int NAME_FIELD_NUMBER = 1;
        private String name_;
        public static final int CHILDREN_FIELD_NUMBER = 3;
        private Internal.ProtobufList<StackTraceNode> children_;
        public static final int TIMES_FIELD_NUMBER = 4;
        private Internal.DoubleList times_;
        private int timesMemoizedSerializedSize;
        public static final int CHILDREN_REFS_FIELD_NUMBER = 5;
        private Internal.IntList childrenRefs_;
        private int childrenRefsMemoizedSerializedSize;
        private static final ThreadNode DEFAULT_INSTANCE;
        private static volatile Parser<ThreadNode> PARSER;
        
        private ThreadNode() {
            this.timesMemoizedSerializedSize = -1;
            this.childrenRefsMemoizedSerializedSize = -1;
            this.name_ = "";
            this.children_ = GeneratedMessageLite.emptyProtobufList();
            this.times_ = GeneratedMessageLite.emptyDoubleList();
            this.childrenRefs_ = GeneratedMessageLite.emptyIntList();
        }
        
        @Override
        public String getName() {
            return this.name_;
        }
        
        @Override
        public ByteString getNameBytes() {
            return ByteString.copyFromUtf8(this.name_);
        }
        
        private void setName(final String value) {
            final Class<?> valueClass = value.getClass();
            this.name_ = value;
        }
        
        private void clearName() {
            this.name_ = getDefaultInstance().getName();
        }
        
        private void setNameBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.name_ = value.toStringUtf8();
        }
        
        @Override
        public List<StackTraceNode> getChildrenList() {
            return this.children_;
        }
        
        public List<? extends StackTraceNodeOrBuilder> getChildrenOrBuilderList() {
            return this.children_;
        }
        
        @Override
        public int getChildrenCount() {
            return this.children_.size();
        }
        
        @Override
        public StackTraceNode getChildren(final int index) {
            return this.children_.get(index);
        }
        
        public StackTraceNodeOrBuilder getChildrenOrBuilder(final int index) {
            return this.children_.get(index);
        }
        
        private void ensureChildrenIsMutable() {
            final Internal.ProtobufList<StackTraceNode> tmp = this.children_;
            if (!tmp.isModifiable()) {
                this.children_ = GeneratedMessageLite.mutableCopy(tmp);
            }
        }
        
        private void setChildren(final int index, final StackTraceNode value) {
            value.getClass();
            this.ensureChildrenIsMutable();
            this.children_.set(index, value);
        }
        
        private void addChildren(final StackTraceNode value) {
            value.getClass();
            this.ensureChildrenIsMutable();
            this.children_.add(value);
        }
        
        private void addChildren(final int index, final StackTraceNode value) {
            value.getClass();
            this.ensureChildrenIsMutable();
            this.children_.add(index, value);
        }
        
        private void addAllChildren(final Iterable<? extends StackTraceNode> values) {
            this.ensureChildrenIsMutable();
            AbstractMessageLite.addAll(values, this.children_);
        }
        
        private void clearChildren() {
            this.children_ = GeneratedMessageLite.emptyProtobufList();
        }
        
        private void removeChildren(final int index) {
            this.ensureChildrenIsMutable();
            this.children_.remove(index);
        }
        
        @Override
        public List<Double> getTimesList() {
            return this.times_;
        }
        
        @Override
        public int getTimesCount() {
            return this.times_.size();
        }
        
        @Override
        public double getTimes(final int index) {
            return this.times_.getDouble(index);
        }
        
        private void ensureTimesIsMutable() {
            final Internal.DoubleList tmp = this.times_;
            if (!tmp.isModifiable()) {
                this.times_ = GeneratedMessageLite.mutableCopy(tmp);
            }
        }
        
        private void setTimes(final int index, final double value) {
            this.ensureTimesIsMutable();
            this.times_.setDouble(index, value);
        }
        
        private void addTimes(final double value) {
            this.ensureTimesIsMutable();
            this.times_.addDouble(value);
        }
        
        private void addAllTimes(final Iterable<? extends Double> values) {
            this.ensureTimesIsMutable();
            AbstractMessageLite.addAll(values, this.times_);
        }
        
        private void clearTimes() {
            this.times_ = GeneratedMessageLite.emptyDoubleList();
        }
        
        @Override
        public List<Integer> getChildrenRefsList() {
            return this.childrenRefs_;
        }
        
        @Override
        public int getChildrenRefsCount() {
            return this.childrenRefs_.size();
        }
        
        @Override
        public int getChildrenRefs(final int index) {
            return this.childrenRefs_.getInt(index);
        }
        
        private void ensureChildrenRefsIsMutable() {
            final Internal.IntList tmp = this.childrenRefs_;
            if (!tmp.isModifiable()) {
                this.childrenRefs_ = GeneratedMessageLite.mutableCopy(tmp);
            }
        }
        
        private void setChildrenRefs(final int index, final int value) {
            this.ensureChildrenRefsIsMutable();
            this.childrenRefs_.setInt(index, value);
        }
        
        private void addChildrenRefs(final int value) {
            this.ensureChildrenRefsIsMutable();
            this.childrenRefs_.addInt(value);
        }
        
        private void addAllChildrenRefs(final Iterable<? extends Integer> values) {
            this.ensureChildrenRefsIsMutable();
            AbstractMessageLite.addAll(values, this.childrenRefs_);
        }
        
        private void clearChildrenRefs() {
            this.childrenRefs_ = GeneratedMessageLite.emptyIntList();
        }
        
        public static ThreadNode parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, data);
        }
        
        public static ThreadNode parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ThreadNode parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, data);
        }
        
        public static ThreadNode parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ThreadNode parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, data);
        }
        
        public static ThreadNode parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ThreadNode parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, input);
        }
        
        public static ThreadNode parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ThreadNode parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ThreadNode.DEFAULT_INSTANCE, input);
        }
        
        public static ThreadNode parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ThreadNode.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ThreadNode parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, input);
        }
        
        public static ThreadNode parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ThreadNode.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)ThreadNode.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final ThreadNode prototype) {
            return ThreadNode.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new ThreadNode();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "name_", "children_", StackTraceNode.class, "times_", "childrenRefs_" };
                    final String info = "\u0000\u0004\u0000\u0000\u0001\u0005\u0004\u0000\u0003\u0000\u0001\u0208\u0003\u001b\u0004#\u0005'";
                    return GeneratedMessageLite.newMessageInfo(ThreadNode.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return ThreadNode.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<ThreadNode> parser = ThreadNode.PARSER;
                    if (parser == null) {
                        synchronized (ThreadNode.class) {
                            parser = ThreadNode.PARSER;
                            if (parser == null) {
                                parser = (ThreadNode.PARSER = new DefaultInstanceBasedParser<ThreadNode>(ThreadNode.DEFAULT_INSTANCE));
                            }
                        }
                    }
                    return parser;
                }
                case GET_MEMOIZED_IS_INITIALIZED: {
                    return 1;
                }
                case SET_MEMOIZED_IS_INITIALIZED: {
                    return null;
                }
                default: {
                    throw new UnsupportedOperationException();
                }
            }
        }
        
        public static ThreadNode getDefaultInstance() {
            return ThreadNode.DEFAULT_INSTANCE;
        }
        
        public static Parser<ThreadNode> parser() {
            return ((GeneratedMessageLite<ThreadNode, BuilderType>)ThreadNode.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final ThreadNode defaultInstance = new ThreadNode();
            GeneratedMessageLite.registerDefaultInstance(ThreadNode.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<ThreadNode, Builder> implements ThreadNodeOrBuilder
        {
            private Builder() {
                super(ThreadNode.DEFAULT_INSTANCE);
            }
            
            @Override
            public String getName() {
                return ((ThreadNode)this.instance).getName();
            }
            
            @Override
            public ByteString getNameBytes() {
                return ((ThreadNode)this.instance).getNameBytes();
            }
            
            public Builder setName(final String value) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).setName(value);
                return this;
            }
            
            public Builder clearName() {
                this.copyOnWrite();
                ((ThreadNode)this.instance).clearName();
                return this;
            }
            
            public Builder setNameBytes(final ByteString value) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).setNameBytes(value);
                return this;
            }
            
            @Override
            public List<StackTraceNode> getChildrenList() {
                return Collections.unmodifiableList((List<? extends StackTraceNode>)((ThreadNode)this.instance).getChildrenList());
            }
            
            @Override
            public int getChildrenCount() {
                return ((ThreadNode)this.instance).getChildrenCount();
            }
            
            @Override
            public StackTraceNode getChildren(final int index) {
                return ((ThreadNode)this.instance).getChildren(index);
            }
            
            public Builder setChildren(final int index, final StackTraceNode value) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).setChildren(index, value);
                return this;
            }
            
            public Builder setChildren(final int index, final StackTraceNode.Builder builderForValue) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).setChildren(index, ((GeneratedMessageLite.Builder<StackTraceNode, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addChildren(final StackTraceNode value) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).addChildren(value);
                return this;
            }
            
            public Builder addChildren(final int index, final StackTraceNode value) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).addChildren(index, value);
                return this;
            }
            
            public Builder addChildren(final StackTraceNode.Builder builderForValue) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).addChildren(((GeneratedMessageLite.Builder<StackTraceNode, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addChildren(final int index, final StackTraceNode.Builder builderForValue) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).addChildren(index, ((GeneratedMessageLite.Builder<StackTraceNode, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addAllChildren(final Iterable<? extends StackTraceNode> values) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).addAllChildren(values);
                return this;
            }
            
            public Builder clearChildren() {
                this.copyOnWrite();
                ((ThreadNode)this.instance).clearChildren();
                return this;
            }
            
            public Builder removeChildren(final int index) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).removeChildren(index);
                return this;
            }
            
            @Override
            public List<Double> getTimesList() {
                return Collections.unmodifiableList((List<? extends Double>)((ThreadNode)this.instance).getTimesList());
            }
            
            @Override
            public int getTimesCount() {
                return ((ThreadNode)this.instance).getTimesCount();
            }
            
            @Override
            public double getTimes(final int index) {
                return ((ThreadNode)this.instance).getTimes(index);
            }
            
            public Builder setTimes(final int index, final double value) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).setTimes(index, value);
                return this;
            }
            
            public Builder addTimes(final double value) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).addTimes(value);
                return this;
            }
            
            public Builder addAllTimes(final Iterable<? extends Double> values) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).addAllTimes(values);
                return this;
            }
            
            public Builder clearTimes() {
                this.copyOnWrite();
                ((ThreadNode)this.instance).clearTimes();
                return this;
            }
            
            @Override
            public List<Integer> getChildrenRefsList() {
                return Collections.unmodifiableList((List<? extends Integer>)((ThreadNode)this.instance).getChildrenRefsList());
            }
            
            @Override
            public int getChildrenRefsCount() {
                return ((ThreadNode)this.instance).getChildrenRefsCount();
            }
            
            @Override
            public int getChildrenRefs(final int index) {
                return ((ThreadNode)this.instance).getChildrenRefs(index);
            }
            
            public Builder setChildrenRefs(final int index, final int value) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).setChildrenRefs(index, value);
                return this;
            }
            
            public Builder addChildrenRefs(final int value) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).addChildrenRefs(value);
                return this;
            }
            
            public Builder addAllChildrenRefs(final Iterable<? extends Integer> values) {
                this.copyOnWrite();
                ((ThreadNode)this.instance).addAllChildrenRefs(values);
                return this;
            }
            
            public Builder clearChildrenRefs() {
                this.copyOnWrite();
                ((ThreadNode)this.instance).clearChildrenRefs();
                return this;
            }
        }
    }
    
    public static final class StackTraceNode extends GeneratedMessageLite<StackTraceNode, Builder> implements StackTraceNodeOrBuilder
    {
        public static final int CLASS_NAME_FIELD_NUMBER = 3;
        private String className_;
        public static final int METHOD_NAME_FIELD_NUMBER = 4;
        private String methodName_;
        public static final int PARENT_LINE_NUMBER_FIELD_NUMBER = 5;
        private int parentLineNumber_;
        public static final int LINE_NUMBER_FIELD_NUMBER = 6;
        private int lineNumber_;
        public static final int METHOD_DESC_FIELD_NUMBER = 7;
        private String methodDesc_;
        public static final int TIMES_FIELD_NUMBER = 8;
        private Internal.DoubleList times_;
        private int timesMemoizedSerializedSize;
        public static final int CHILDREN_REFS_FIELD_NUMBER = 9;
        private Internal.IntList childrenRefs_;
        private int childrenRefsMemoizedSerializedSize;
        private static final StackTraceNode DEFAULT_INSTANCE;
        private static volatile Parser<StackTraceNode> PARSER;
        
        private StackTraceNode() {
            this.timesMemoizedSerializedSize = -1;
            this.childrenRefsMemoizedSerializedSize = -1;
            this.className_ = "";
            this.methodName_ = "";
            this.methodDesc_ = "";
            this.times_ = GeneratedMessageLite.emptyDoubleList();
            this.childrenRefs_ = GeneratedMessageLite.emptyIntList();
        }
        
        @Override
        public String getClassName() {
            return this.className_;
        }
        
        @Override
        public ByteString getClassNameBytes() {
            return ByteString.copyFromUtf8(this.className_);
        }
        
        private void setClassName(final String value) {
            final Class<?> valueClass = value.getClass();
            this.className_ = value;
        }
        
        private void clearClassName() {
            this.className_ = getDefaultInstance().getClassName();
        }
        
        private void setClassNameBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.className_ = value.toStringUtf8();
        }
        
        @Override
        public String getMethodName() {
            return this.methodName_;
        }
        
        @Override
        public ByteString getMethodNameBytes() {
            return ByteString.copyFromUtf8(this.methodName_);
        }
        
        private void setMethodName(final String value) {
            final Class<?> valueClass = value.getClass();
            this.methodName_ = value;
        }
        
        private void clearMethodName() {
            this.methodName_ = getDefaultInstance().getMethodName();
        }
        
        private void setMethodNameBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.methodName_ = value.toStringUtf8();
        }
        
        @Override
        public int getParentLineNumber() {
            return this.parentLineNumber_;
        }
        
        private void setParentLineNumber(final int value) {
            this.parentLineNumber_ = value;
        }
        
        private void clearParentLineNumber() {
            this.parentLineNumber_ = 0;
        }
        
        @Override
        public int getLineNumber() {
            return this.lineNumber_;
        }
        
        private void setLineNumber(final int value) {
            this.lineNumber_ = value;
        }
        
        private void clearLineNumber() {
            this.lineNumber_ = 0;
        }
        
        @Override
        public String getMethodDesc() {
            return this.methodDesc_;
        }
        
        @Override
        public ByteString getMethodDescBytes() {
            return ByteString.copyFromUtf8(this.methodDesc_);
        }
        
        private void setMethodDesc(final String value) {
            final Class<?> valueClass = value.getClass();
            this.methodDesc_ = value;
        }
        
        private void clearMethodDesc() {
            this.methodDesc_ = getDefaultInstance().getMethodDesc();
        }
        
        private void setMethodDescBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.methodDesc_ = value.toStringUtf8();
        }
        
        @Override
        public List<Double> getTimesList() {
            return this.times_;
        }
        
        @Override
        public int getTimesCount() {
            return this.times_.size();
        }
        
        @Override
        public double getTimes(final int index) {
            return this.times_.getDouble(index);
        }
        
        private void ensureTimesIsMutable() {
            final Internal.DoubleList tmp = this.times_;
            if (!tmp.isModifiable()) {
                this.times_ = GeneratedMessageLite.mutableCopy(tmp);
            }
        }
        
        private void setTimes(final int index, final double value) {
            this.ensureTimesIsMutable();
            this.times_.setDouble(index, value);
        }
        
        private void addTimes(final double value) {
            this.ensureTimesIsMutable();
            this.times_.addDouble(value);
        }
        
        private void addAllTimes(final Iterable<? extends Double> values) {
            this.ensureTimesIsMutable();
            AbstractMessageLite.addAll(values, this.times_);
        }
        
        private void clearTimes() {
            this.times_ = GeneratedMessageLite.emptyDoubleList();
        }
        
        @Override
        public List<Integer> getChildrenRefsList() {
            return this.childrenRefs_;
        }
        
        @Override
        public int getChildrenRefsCount() {
            return this.childrenRefs_.size();
        }
        
        @Override
        public int getChildrenRefs(final int index) {
            return this.childrenRefs_.getInt(index);
        }
        
        private void ensureChildrenRefsIsMutable() {
            final Internal.IntList tmp = this.childrenRefs_;
            if (!tmp.isModifiable()) {
                this.childrenRefs_ = GeneratedMessageLite.mutableCopy(tmp);
            }
        }
        
        private void setChildrenRefs(final int index, final int value) {
            this.ensureChildrenRefsIsMutable();
            this.childrenRefs_.setInt(index, value);
        }
        
        private void addChildrenRefs(final int value) {
            this.ensureChildrenRefsIsMutable();
            this.childrenRefs_.addInt(value);
        }
        
        private void addAllChildrenRefs(final Iterable<? extends Integer> values) {
            this.ensureChildrenRefsIsMutable();
            AbstractMessageLite.addAll(values, this.childrenRefs_);
        }
        
        private void clearChildrenRefs() {
            this.childrenRefs_ = GeneratedMessageLite.emptyIntList();
        }
        
        public static StackTraceNode parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, data);
        }
        
        public static StackTraceNode parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static StackTraceNode parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, data);
        }
        
        public static StackTraceNode parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static StackTraceNode parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, data);
        }
        
        public static StackTraceNode parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static StackTraceNode parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, input);
        }
        
        public static StackTraceNode parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static StackTraceNode parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(StackTraceNode.DEFAULT_INSTANCE, input);
        }
        
        public static StackTraceNode parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(StackTraceNode.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static StackTraceNode parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, input);
        }
        
        public static StackTraceNode parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(StackTraceNode.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)StackTraceNode.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final StackTraceNode prototype) {
            return StackTraceNode.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new StackTraceNode();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "className_", "methodName_", "parentLineNumber_", "lineNumber_", "methodDesc_", "times_", "childrenRefs_" };
                    final String info = "\u0000\u0007\u0000\u0000\u0003\t\u0007\u0000\u0002\u0000\u0003\u0208\u0004\u0208\u0005\u0004\u0006\u0004\u0007\u0208\b#\t'";
                    return GeneratedMessageLite.newMessageInfo(StackTraceNode.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return StackTraceNode.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<StackTraceNode> parser = StackTraceNode.PARSER;
                    if (parser == null) {
                        synchronized (StackTraceNode.class) {
                            parser = StackTraceNode.PARSER;
                            if (parser == null) {
                                parser = (StackTraceNode.PARSER = new DefaultInstanceBasedParser<StackTraceNode>(StackTraceNode.DEFAULT_INSTANCE));
                            }
                        }
                    }
                    return parser;
                }
                case GET_MEMOIZED_IS_INITIALIZED: {
                    return 1;
                }
                case SET_MEMOIZED_IS_INITIALIZED: {
                    return null;
                }
                default: {
                    throw new UnsupportedOperationException();
                }
            }
        }
        
        public static StackTraceNode getDefaultInstance() {
            return StackTraceNode.DEFAULT_INSTANCE;
        }
        
        public static Parser<StackTraceNode> parser() {
            return ((GeneratedMessageLite<StackTraceNode, BuilderType>)StackTraceNode.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final StackTraceNode defaultInstance = new StackTraceNode();
            GeneratedMessageLite.registerDefaultInstance(StackTraceNode.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<StackTraceNode, Builder> implements StackTraceNodeOrBuilder
        {
            private Builder() {
                super(StackTraceNode.DEFAULT_INSTANCE);
            }
            
            @Override
            public String getClassName() {
                return ((StackTraceNode)this.instance).getClassName();
            }
            
            @Override
            public ByteString getClassNameBytes() {
                return ((StackTraceNode)this.instance).getClassNameBytes();
            }
            
            public Builder setClassName(final String value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setClassName(value);
                return this;
            }
            
            public Builder clearClassName() {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).clearClassName();
                return this;
            }
            
            public Builder setClassNameBytes(final ByteString value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setClassNameBytes(value);
                return this;
            }
            
            @Override
            public String getMethodName() {
                return ((StackTraceNode)this.instance).getMethodName();
            }
            
            @Override
            public ByteString getMethodNameBytes() {
                return ((StackTraceNode)this.instance).getMethodNameBytes();
            }
            
            public Builder setMethodName(final String value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setMethodName(value);
                return this;
            }
            
            public Builder clearMethodName() {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).clearMethodName();
                return this;
            }
            
            public Builder setMethodNameBytes(final ByteString value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setMethodNameBytes(value);
                return this;
            }
            
            @Override
            public int getParentLineNumber() {
                return ((StackTraceNode)this.instance).getParentLineNumber();
            }
            
            public Builder setParentLineNumber(final int value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setParentLineNumber(value);
                return this;
            }
            
            public Builder clearParentLineNumber() {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).clearParentLineNumber();
                return this;
            }
            
            @Override
            public int getLineNumber() {
                return ((StackTraceNode)this.instance).getLineNumber();
            }
            
            public Builder setLineNumber(final int value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setLineNumber(value);
                return this;
            }
            
            public Builder clearLineNumber() {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).clearLineNumber();
                return this;
            }
            
            @Override
            public String getMethodDesc() {
                return ((StackTraceNode)this.instance).getMethodDesc();
            }
            
            @Override
            public ByteString getMethodDescBytes() {
                return ((StackTraceNode)this.instance).getMethodDescBytes();
            }
            
            public Builder setMethodDesc(final String value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setMethodDesc(value);
                return this;
            }
            
            public Builder clearMethodDesc() {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).clearMethodDesc();
                return this;
            }
            
            public Builder setMethodDescBytes(final ByteString value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setMethodDescBytes(value);
                return this;
            }
            
            @Override
            public List<Double> getTimesList() {
                return Collections.unmodifiableList((List<? extends Double>)((StackTraceNode)this.instance).getTimesList());
            }
            
            @Override
            public int getTimesCount() {
                return ((StackTraceNode)this.instance).getTimesCount();
            }
            
            @Override
            public double getTimes(final int index) {
                return ((StackTraceNode)this.instance).getTimes(index);
            }
            
            public Builder setTimes(final int index, final double value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setTimes(index, value);
                return this;
            }
            
            public Builder addTimes(final double value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).addTimes(value);
                return this;
            }
            
            public Builder addAllTimes(final Iterable<? extends Double> values) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).addAllTimes(values);
                return this;
            }
            
            public Builder clearTimes() {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).clearTimes();
                return this;
            }
            
            @Override
            public List<Integer> getChildrenRefsList() {
                return Collections.unmodifiableList((List<? extends Integer>)((StackTraceNode)this.instance).getChildrenRefsList());
            }
            
            @Override
            public int getChildrenRefsCount() {
                return ((StackTraceNode)this.instance).getChildrenRefsCount();
            }
            
            @Override
            public int getChildrenRefs(final int index) {
                return ((StackTraceNode)this.instance).getChildrenRefs(index);
            }
            
            public Builder setChildrenRefs(final int index, final int value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).setChildrenRefs(index, value);
                return this;
            }
            
            public Builder addChildrenRefs(final int value) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).addChildrenRefs(value);
                return this;
            }
            
            public Builder addAllChildrenRefs(final Iterable<? extends Integer> values) {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).addAllChildrenRefs(values);
                return this;
            }
            
            public Builder clearChildrenRefs() {
                this.copyOnWrite();
                ((StackTraceNode)this.instance).clearChildrenRefs();
                return this;
            }
        }
    }
    
    public static final class SocketChannelInfo extends GeneratedMessageLite<SocketChannelInfo, Builder> implements SocketChannelInfoOrBuilder
    {
        public static final int CHANNEL_ID_FIELD_NUMBER = 1;
        private String channelId_;
        public static final int PUBLIC_KEY_FIELD_NUMBER = 2;
        private ByteString publicKey_;
        private static final SocketChannelInfo DEFAULT_INSTANCE;
        private static volatile Parser<SocketChannelInfo> PARSER;
        
        private SocketChannelInfo() {
            this.channelId_ = "";
            this.publicKey_ = ByteString.EMPTY;
        }
        
        @Override
        public String getChannelId() {
            return this.channelId_;
        }
        
        @Override
        public ByteString getChannelIdBytes() {
            return ByteString.copyFromUtf8(this.channelId_);
        }
        
        private void setChannelId(final String value) {
            final Class<?> valueClass = value.getClass();
            this.channelId_ = value;
        }
        
        private void clearChannelId() {
            this.channelId_ = getDefaultInstance().getChannelId();
        }
        
        private void setChannelIdBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.channelId_ = value.toStringUtf8();
        }
        
        @Override
        public ByteString getPublicKey() {
            return this.publicKey_;
        }
        
        private void setPublicKey(final ByteString value) {
            final Class<?> valueClass = value.getClass();
            this.publicKey_ = value;
        }
        
        private void clearPublicKey() {
            this.publicKey_ = getDefaultInstance().getPublicKey();
        }
        
        public static SocketChannelInfo parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, data);
        }
        
        public static SocketChannelInfo parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SocketChannelInfo parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, data);
        }
        
        public static SocketChannelInfo parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SocketChannelInfo parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, data);
        }
        
        public static SocketChannelInfo parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SocketChannelInfo parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, input);
        }
        
        public static SocketChannelInfo parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static SocketChannelInfo parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(SocketChannelInfo.DEFAULT_INSTANCE, input);
        }
        
        public static SocketChannelInfo parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(SocketChannelInfo.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static SocketChannelInfo parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, input);
        }
        
        public static SocketChannelInfo parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(SocketChannelInfo.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)SocketChannelInfo.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final SocketChannelInfo prototype) {
            return SocketChannelInfo.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new SocketChannelInfo();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "channelId_", "publicKey_" };
                    final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\n";
                    return GeneratedMessageLite.newMessageInfo(SocketChannelInfo.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return SocketChannelInfo.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<SocketChannelInfo> parser = SocketChannelInfo.PARSER;
                    if (parser == null) {
                        synchronized (SocketChannelInfo.class) {
                            parser = SocketChannelInfo.PARSER;
                            if (parser == null) {
                                parser = (SocketChannelInfo.PARSER = new DefaultInstanceBasedParser<SocketChannelInfo>(SocketChannelInfo.DEFAULT_INSTANCE));
                            }
                        }
                    }
                    return parser;
                }
                case GET_MEMOIZED_IS_INITIALIZED: {
                    return 1;
                }
                case SET_MEMOIZED_IS_INITIALIZED: {
                    return null;
                }
                default: {
                    throw new UnsupportedOperationException();
                }
            }
        }
        
        public static SocketChannelInfo getDefaultInstance() {
            return SocketChannelInfo.DEFAULT_INSTANCE;
        }
        
        public static Parser<SocketChannelInfo> parser() {
            return ((GeneratedMessageLite<SocketChannelInfo, BuilderType>)SocketChannelInfo.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final SocketChannelInfo defaultInstance = new SocketChannelInfo();
            GeneratedMessageLite.registerDefaultInstance(SocketChannelInfo.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<SocketChannelInfo, Builder> implements SocketChannelInfoOrBuilder
        {
            private Builder() {
                super(SocketChannelInfo.DEFAULT_INSTANCE);
            }
            
            @Override
            public String getChannelId() {
                return ((SocketChannelInfo)this.instance).getChannelId();
            }
            
            @Override
            public ByteString getChannelIdBytes() {
                return ((SocketChannelInfo)this.instance).getChannelIdBytes();
            }
            
            public Builder setChannelId(final String value) {
                this.copyOnWrite();
                ((SocketChannelInfo)this.instance).setChannelId(value);
                return this;
            }
            
            public Builder clearChannelId() {
                this.copyOnWrite();
                ((SocketChannelInfo)this.instance).clearChannelId();
                return this;
            }
            
            public Builder setChannelIdBytes(final ByteString value) {
                this.copyOnWrite();
                ((SocketChannelInfo)this.instance).setChannelIdBytes(value);
                return this;
            }
            
            @Override
            public ByteString getPublicKey() {
                return ((SocketChannelInfo)this.instance).getPublicKey();
            }
            
            public Builder setPublicKey(final ByteString value) {
                this.copyOnWrite();
                ((SocketChannelInfo)this.instance).setPublicKey(value);
                return this;
            }
            
            public Builder clearPublicKey() {
                this.copyOnWrite();
                ((SocketChannelInfo)this.instance).clearPublicKey();
                return this;
            }
        }
    }
    
    public interface SocketChannelInfoOrBuilder extends MessageLiteOrBuilder
    {
        String getChannelId();
        
        ByteString getChannelIdBytes();
        
        ByteString getPublicKey();
    }
    
    public interface StackTraceNodeOrBuilder extends MessageLiteOrBuilder
    {
        String getClassName();
        
        ByteString getClassNameBytes();
        
        String getMethodName();
        
        ByteString getMethodNameBytes();
        
        int getParentLineNumber();
        
        int getLineNumber();
        
        String getMethodDesc();
        
        ByteString getMethodDescBytes();
        
        List<Double> getTimesList();
        
        int getTimesCount();
        
        double getTimes(final int p0);
        
        List<Integer> getChildrenRefsList();
        
        int getChildrenRefsCount();
        
        int getChildrenRefs(final int p0);
    }
    
    public interface ThreadNodeOrBuilder extends MessageLiteOrBuilder
    {
        String getName();
        
        ByteString getNameBytes();
        
        List<StackTraceNode> getChildrenList();
        
        StackTraceNode getChildren(final int p0);
        
        int getChildrenCount();
        
        List<Double> getTimesList();
        
        int getTimesCount();
        
        double getTimes(final int p0);
        
        List<Integer> getChildrenRefsList();
        
        int getChildrenRefsCount();
        
        int getChildrenRefs(final int p0);
    }
    
    public interface SamplerMetadataOrBuilder extends MessageLiteOrBuilder
    {
        boolean hasCreator();
        
        SparkProtos.CommandSenderMetadata getCreator();
        
        long getStartTime();
        
        int getInterval();
        
        boolean hasThreadDumper();
        
        SamplerMetadata.ThreadDumper getThreadDumper();
        
        boolean hasDataAggregator();
        
        SamplerMetadata.DataAggregator getDataAggregator();
        
        String getComment();
        
        ByteString getCommentBytes();
        
        boolean hasPlatformMetadata();
        
        SparkProtos.PlatformMetadata getPlatformMetadata();
        
        boolean hasPlatformStatistics();
        
        SparkProtos.PlatformStatistics getPlatformStatistics();
        
        boolean hasSystemStatistics();
        
        SparkProtos.SystemStatistics getSystemStatistics();
        
        int getServerConfigurationsCount();
        
        boolean containsServerConfigurations(final String p0);
        
        @Deprecated
        Map<String, String> getServerConfigurations();
        
        Map<String, String> getServerConfigurationsMap();
        
        String getServerConfigurationsOrDefault(final String p0, final String p1);
        
        String getServerConfigurationsOrThrow(final String p0);
        
        long getEndTime();
        
        int getNumberOfTicks();
        
        int getSourcesCount();
        
        boolean containsSources(final String p0);
        
        @Deprecated
        Map<String, SamplerMetadata.SourceMetadata> getSources();
        
        Map<String, SamplerMetadata.SourceMetadata> getSourcesMap();
        
        SamplerMetadata.SourceMetadata getSourcesOrDefault(final String p0, final SamplerMetadata.SourceMetadata p1);
        
        SamplerMetadata.SourceMetadata getSourcesOrThrow(final String p0);
        
        int getExtraPlatformMetadataCount();
        
        boolean containsExtraPlatformMetadata(final String p0);
        
        @Deprecated
        Map<String, String> getExtraPlatformMetadata();
        
        Map<String, String> getExtraPlatformMetadataMap();
        
        String getExtraPlatformMetadataOrDefault(final String p0, final String p1);
        
        String getExtraPlatformMetadataOrThrow(final String p0);
        
        int getSamplerModeValue();
        
        SamplerMetadata.SamplerMode getSamplerMode();
    }
    
    public interface SamplerDataOrBuilder extends MessageLiteOrBuilder
    {
        boolean hasMetadata();
        
        SamplerMetadata getMetadata();
        
        List<ThreadNode> getThreadsList();
        
        ThreadNode getThreads(final int p0);
        
        int getThreadsCount();
        
        int getClassSourcesCount();
        
        boolean containsClassSources(final String p0);
        
        @Deprecated
        Map<String, String> getClassSources();
        
        Map<String, String> getClassSourcesMap();
        
        String getClassSourcesOrDefault(final String p0, final String p1);
        
        String getClassSourcesOrThrow(final String p0);
        
        int getMethodSourcesCount();
        
        boolean containsMethodSources(final String p0);
        
        @Deprecated
        Map<String, String> getMethodSources();
        
        Map<String, String> getMethodSourcesMap();
        
        String getMethodSourcesOrDefault(final String p0, final String p1);
        
        String getMethodSourcesOrThrow(final String p0);
        
        int getLineSourcesCount();
        
        boolean containsLineSources(final String p0);
        
        @Deprecated
        Map<String, String> getLineSources();
        
        Map<String, String> getLineSourcesMap();
        
        String getLineSourcesOrDefault(final String p0, final String p1);
        
        String getLineSourcesOrThrow(final String p0);
        
        List<Integer> getTimeWindowsList();
        
        int getTimeWindowsCount();
        
        int getTimeWindows(final int p0);
        
        int getTimeWindowStatisticsCount();
        
        boolean containsTimeWindowStatistics(final int p0);
        
        @Deprecated
        Map<Integer, SparkProtos.WindowStatistics> getTimeWindowStatistics();
        
        Map<Integer, SparkProtos.WindowStatistics> getTimeWindowStatisticsMap();
        
        SparkProtos.WindowStatistics getTimeWindowStatisticsOrDefault(final int p0, final SparkProtos.WindowStatistics p1);
        
        SparkProtos.WindowStatistics getTimeWindowStatisticsOrThrow(final int p0);
        
        boolean hasChannelInfo();
        
        SocketChannelInfo getChannelInfo();
    }
}
