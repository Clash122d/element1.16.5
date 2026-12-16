// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.proto;

import me.lucko.spark.lib.protobuf.MessageLiteOrBuilder;
import java.util.Collections;
import me.lucko.spark.lib.protobuf.MessageLite;
import me.lucko.spark.lib.protobuf.CodedInputStream;
import java.io.IOException;
import java.io.InputStream;
import me.lucko.spark.lib.protobuf.ByteString;
import me.lucko.spark.lib.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;
import me.lucko.spark.lib.protobuf.AbstractMessageLite;
import java.util.List;
import me.lucko.spark.lib.protobuf.Parser;
import me.lucko.spark.lib.protobuf.Internal;
import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.lib.protobuf.ExtensionRegistryLite;

public final class SparkHeapProtos
{
    private SparkHeapProtos() {
    }
    
    public static void registerAllExtensions(final ExtensionRegistryLite registry) {
    }
    
    public static final class HeapData extends GeneratedMessageLite<HeapData, Builder> implements HeapDataOrBuilder
    {
        public static final int METADATA_FIELD_NUMBER = 1;
        private HeapMetadata metadata_;
        public static final int ENTRIES_FIELD_NUMBER = 2;
        private Internal.ProtobufList<HeapEntry> entries_;
        private static final HeapData DEFAULT_INSTANCE;
        private static volatile Parser<HeapData> PARSER;
        
        private HeapData() {
            this.entries_ = GeneratedMessageLite.emptyProtobufList();
        }
        
        @Override
        public boolean hasMetadata() {
            return this.metadata_ != null;
        }
        
        @Override
        public HeapMetadata getMetadata() {
            return (this.metadata_ == null) ? HeapMetadata.getDefaultInstance() : this.metadata_;
        }
        
        private void setMetadata(final HeapMetadata value) {
            value.getClass();
            this.metadata_ = value;
        }
        
        private void mergeMetadata(final HeapMetadata value) {
            value.getClass();
            if (this.metadata_ != null && this.metadata_ != HeapMetadata.getDefaultInstance()) {
                this.metadata_ = ((GeneratedMessageLite.Builder<HeapMetadata, BuilderType>)HeapMetadata.newBuilder(this.metadata_).mergeFrom(value)).buildPartial();
            }
            else {
                this.metadata_ = value;
            }
        }
        
        private void clearMetadata() {
            this.metadata_ = null;
        }
        
        @Override
        public List<HeapEntry> getEntriesList() {
            return this.entries_;
        }
        
        public List<? extends HeapEntryOrBuilder> getEntriesOrBuilderList() {
            return this.entries_;
        }
        
        @Override
        public int getEntriesCount() {
            return this.entries_.size();
        }
        
        @Override
        public HeapEntry getEntries(final int index) {
            return this.entries_.get(index);
        }
        
        public HeapEntryOrBuilder getEntriesOrBuilder(final int index) {
            return this.entries_.get(index);
        }
        
        private void ensureEntriesIsMutable() {
            final Internal.ProtobufList<HeapEntry> tmp = this.entries_;
            if (!tmp.isModifiable()) {
                this.entries_ = GeneratedMessageLite.mutableCopy(tmp);
            }
        }
        
        private void setEntries(final int index, final HeapEntry value) {
            value.getClass();
            this.ensureEntriesIsMutable();
            this.entries_.set(index, value);
        }
        
        private void addEntries(final HeapEntry value) {
            value.getClass();
            this.ensureEntriesIsMutable();
            this.entries_.add(value);
        }
        
        private void addEntries(final int index, final HeapEntry value) {
            value.getClass();
            this.ensureEntriesIsMutable();
            this.entries_.add(index, value);
        }
        
        private void addAllEntries(final Iterable<? extends HeapEntry> values) {
            this.ensureEntriesIsMutable();
            AbstractMessageLite.addAll(values, this.entries_);
        }
        
        private void clearEntries() {
            this.entries_ = GeneratedMessageLite.emptyProtobufList();
        }
        
        private void removeEntries(final int index) {
            this.ensureEntriesIsMutable();
            this.entries_.remove(index);
        }
        
        public static HeapData parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, data);
        }
        
        public static HeapData parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static HeapData parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, data);
        }
        
        public static HeapData parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static HeapData parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, data);
        }
        
        public static HeapData parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static HeapData parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, input);
        }
        
        public static HeapData parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static HeapData parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(HeapData.DEFAULT_INSTANCE, input);
        }
        
        public static HeapData parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(HeapData.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static HeapData parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, input);
        }
        
        public static HeapData parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapData.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)HeapData.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final HeapData prototype) {
            return HeapData.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new HeapData();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "metadata_", "entries_", HeapEntry.class };
                    final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\t\u0002\u001b";
                    return GeneratedMessageLite.newMessageInfo(HeapData.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return HeapData.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<HeapData> parser = HeapData.PARSER;
                    if (parser == null) {
                        synchronized (HeapData.class) {
                            parser = HeapData.PARSER;
                            if (parser == null) {
                                parser = (HeapData.PARSER = new DefaultInstanceBasedParser<HeapData>(HeapData.DEFAULT_INSTANCE));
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
        
        public static HeapData getDefaultInstance() {
            return HeapData.DEFAULT_INSTANCE;
        }
        
        public static Parser<HeapData> parser() {
            return ((GeneratedMessageLite<HeapData, BuilderType>)HeapData.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final HeapData defaultInstance = new HeapData();
            GeneratedMessageLite.registerDefaultInstance(HeapData.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<HeapData, Builder> implements HeapDataOrBuilder
        {
            private Builder() {
                super(HeapData.DEFAULT_INSTANCE);
            }
            
            @Override
            public boolean hasMetadata() {
                return ((HeapData)this.instance).hasMetadata();
            }
            
            @Override
            public HeapMetadata getMetadata() {
                return ((HeapData)this.instance).getMetadata();
            }
            
            public Builder setMetadata(final HeapMetadata value) {
                this.copyOnWrite();
                ((HeapData)this.instance).setMetadata(value);
                return this;
            }
            
            public Builder setMetadata(final HeapMetadata.Builder builderForValue) {
                this.copyOnWrite();
                ((HeapData)this.instance).setMetadata(((GeneratedMessageLite.Builder<HeapMetadata, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeMetadata(final HeapMetadata value) {
                this.copyOnWrite();
                ((HeapData)this.instance).mergeMetadata(value);
                return this;
            }
            
            public Builder clearMetadata() {
                this.copyOnWrite();
                ((HeapData)this.instance).clearMetadata();
                return this;
            }
            
            @Override
            public List<HeapEntry> getEntriesList() {
                return Collections.unmodifiableList((List<? extends HeapEntry>)((HeapData)this.instance).getEntriesList());
            }
            
            @Override
            public int getEntriesCount() {
                return ((HeapData)this.instance).getEntriesCount();
            }
            
            @Override
            public HeapEntry getEntries(final int index) {
                return ((HeapData)this.instance).getEntries(index);
            }
            
            public Builder setEntries(final int index, final HeapEntry value) {
                this.copyOnWrite();
                ((HeapData)this.instance).setEntries(index, value);
                return this;
            }
            
            public Builder setEntries(final int index, final HeapEntry.Builder builderForValue) {
                this.copyOnWrite();
                ((HeapData)this.instance).setEntries(index, ((GeneratedMessageLite.Builder<HeapEntry, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addEntries(final HeapEntry value) {
                this.copyOnWrite();
                ((HeapData)this.instance).addEntries(value);
                return this;
            }
            
            public Builder addEntries(final int index, final HeapEntry value) {
                this.copyOnWrite();
                ((HeapData)this.instance).addEntries(index, value);
                return this;
            }
            
            public Builder addEntries(final HeapEntry.Builder builderForValue) {
                this.copyOnWrite();
                ((HeapData)this.instance).addEntries(((GeneratedMessageLite.Builder<HeapEntry, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addEntries(final int index, final HeapEntry.Builder builderForValue) {
                this.copyOnWrite();
                ((HeapData)this.instance).addEntries(index, ((GeneratedMessageLite.Builder<HeapEntry, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addAllEntries(final Iterable<? extends HeapEntry> values) {
                this.copyOnWrite();
                ((HeapData)this.instance).addAllEntries(values);
                return this;
            }
            
            public Builder clearEntries() {
                this.copyOnWrite();
                ((HeapData)this.instance).clearEntries();
                return this;
            }
            
            public Builder removeEntries(final int index) {
                this.copyOnWrite();
                ((HeapData)this.instance).removeEntries(index);
                return this;
            }
        }
    }
    
    public static final class HeapMetadata extends GeneratedMessageLite<HeapMetadata, Builder> implements HeapMetadataOrBuilder
    {
        public static final int CREATOR_FIELD_NUMBER = 1;
        private SparkProtos.CommandSenderMetadata creator_;
        public static final int PLATFORM_METADATA_FIELD_NUMBER = 2;
        private SparkProtos.PlatformMetadata platformMetadata_;
        public static final int PLATFORM_STATISTICS_FIELD_NUMBER = 3;
        private SparkProtos.PlatformStatistics platformStatistics_;
        public static final int SYSTEM_STATISTICS_FIELD_NUMBER = 4;
        private SparkProtos.SystemStatistics systemStatistics_;
        private static final HeapMetadata DEFAULT_INSTANCE;
        private static volatile Parser<HeapMetadata> PARSER;
        
        private HeapMetadata() {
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
        
        public static HeapMetadata parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static HeapMetadata parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static HeapMetadata parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static HeapMetadata parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static HeapMetadata parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static HeapMetadata parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static HeapMetadata parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static HeapMetadata parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static HeapMetadata parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(HeapMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static HeapMetadata parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(HeapMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static HeapMetadata parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static HeapMetadata parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)HeapMetadata.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final HeapMetadata prototype) {
            return HeapMetadata.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new HeapMetadata();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "creator_", "platformMetadata_", "platformStatistics_", "systemStatistics_" };
                    final String info = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004\t";
                    return GeneratedMessageLite.newMessageInfo(HeapMetadata.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return HeapMetadata.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<HeapMetadata> parser = HeapMetadata.PARSER;
                    if (parser == null) {
                        synchronized (HeapMetadata.class) {
                            parser = HeapMetadata.PARSER;
                            if (parser == null) {
                                parser = (HeapMetadata.PARSER = new DefaultInstanceBasedParser<HeapMetadata>(HeapMetadata.DEFAULT_INSTANCE));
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
        
        public static HeapMetadata getDefaultInstance() {
            return HeapMetadata.DEFAULT_INSTANCE;
        }
        
        public static Parser<HeapMetadata> parser() {
            return ((GeneratedMessageLite<HeapMetadata, BuilderType>)HeapMetadata.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final HeapMetadata defaultInstance = new HeapMetadata();
            GeneratedMessageLite.registerDefaultInstance(HeapMetadata.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<HeapMetadata, Builder> implements HeapMetadataOrBuilder
        {
            private Builder() {
                super(HeapMetadata.DEFAULT_INSTANCE);
            }
            
            @Override
            public boolean hasCreator() {
                return ((HeapMetadata)this.instance).hasCreator();
            }
            
            @Override
            public SparkProtos.CommandSenderMetadata getCreator() {
                return ((HeapMetadata)this.instance).getCreator();
            }
            
            public Builder setCreator(final SparkProtos.CommandSenderMetadata value) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).setCreator(value);
                return this;
            }
            
            public Builder setCreator(final SparkProtos.CommandSenderMetadata.Builder builderForValue) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).setCreator(((GeneratedMessageLite.Builder<SparkProtos.CommandSenderMetadata, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeCreator(final SparkProtos.CommandSenderMetadata value) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).mergeCreator(value);
                return this;
            }
            
            public Builder clearCreator() {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).clearCreator();
                return this;
            }
            
            @Override
            public boolean hasPlatformMetadata() {
                return ((HeapMetadata)this.instance).hasPlatformMetadata();
            }
            
            @Override
            public SparkProtos.PlatformMetadata getPlatformMetadata() {
                return ((HeapMetadata)this.instance).getPlatformMetadata();
            }
            
            public Builder setPlatformMetadata(final SparkProtos.PlatformMetadata value) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).setPlatformMetadata(value);
                return this;
            }
            
            public Builder setPlatformMetadata(final SparkProtos.PlatformMetadata.Builder builderForValue) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).setPlatformMetadata(((GeneratedMessageLite.Builder<SparkProtos.PlatformMetadata, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergePlatformMetadata(final SparkProtos.PlatformMetadata value) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).mergePlatformMetadata(value);
                return this;
            }
            
            public Builder clearPlatformMetadata() {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).clearPlatformMetadata();
                return this;
            }
            
            @Override
            public boolean hasPlatformStatistics() {
                return ((HeapMetadata)this.instance).hasPlatformStatistics();
            }
            
            @Override
            public SparkProtos.PlatformStatistics getPlatformStatistics() {
                return ((HeapMetadata)this.instance).getPlatformStatistics();
            }
            
            public Builder setPlatformStatistics(final SparkProtos.PlatformStatistics value) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).setPlatformStatistics(value);
                return this;
            }
            
            public Builder setPlatformStatistics(final SparkProtos.PlatformStatistics.Builder builderForValue) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).setPlatformStatistics(((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergePlatformStatistics(final SparkProtos.PlatformStatistics value) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).mergePlatformStatistics(value);
                return this;
            }
            
            public Builder clearPlatformStatistics() {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).clearPlatformStatistics();
                return this;
            }
            
            @Override
            public boolean hasSystemStatistics() {
                return ((HeapMetadata)this.instance).hasSystemStatistics();
            }
            
            @Override
            public SparkProtos.SystemStatistics getSystemStatistics() {
                return ((HeapMetadata)this.instance).getSystemStatistics();
            }
            
            public Builder setSystemStatistics(final SparkProtos.SystemStatistics value) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).setSystemStatistics(value);
                return this;
            }
            
            public Builder setSystemStatistics(final SparkProtos.SystemStatistics.Builder builderForValue) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).setSystemStatistics(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeSystemStatistics(final SparkProtos.SystemStatistics value) {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).mergeSystemStatistics(value);
                return this;
            }
            
            public Builder clearSystemStatistics() {
                this.copyOnWrite();
                ((HeapMetadata)this.instance).clearSystemStatistics();
                return this;
            }
        }
    }
    
    public static final class HeapEntry extends GeneratedMessageLite<HeapEntry, Builder> implements HeapEntryOrBuilder
    {
        public static final int ORDER_FIELD_NUMBER = 1;
        private int order_;
        public static final int INSTANCES_FIELD_NUMBER = 2;
        private int instances_;
        public static final int SIZE_FIELD_NUMBER = 3;
        private long size_;
        public static final int TYPE_FIELD_NUMBER = 4;
        private String type_;
        private static final HeapEntry DEFAULT_INSTANCE;
        private static volatile Parser<HeapEntry> PARSER;
        
        private HeapEntry() {
            this.type_ = "";
        }
        
        @Override
        public int getOrder() {
            return this.order_;
        }
        
        private void setOrder(final int value) {
            this.order_ = value;
        }
        
        private void clearOrder() {
            this.order_ = 0;
        }
        
        @Override
        public int getInstances() {
            return this.instances_;
        }
        
        private void setInstances(final int value) {
            this.instances_ = value;
        }
        
        private void clearInstances() {
            this.instances_ = 0;
        }
        
        @Override
        public long getSize() {
            return this.size_;
        }
        
        private void setSize(final long value) {
            this.size_ = value;
        }
        
        private void clearSize() {
            this.size_ = 0L;
        }
        
        @Override
        public String getType() {
            return this.type_;
        }
        
        @Override
        public ByteString getTypeBytes() {
            return ByteString.copyFromUtf8(this.type_);
        }
        
        private void setType(final String value) {
            final Class<?> valueClass = value.getClass();
            this.type_ = value;
        }
        
        private void clearType() {
            this.type_ = getDefaultInstance().getType();
        }
        
        private void setTypeBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.type_ = value.toStringUtf8();
        }
        
        public static HeapEntry parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, data);
        }
        
        public static HeapEntry parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static HeapEntry parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, data);
        }
        
        public static HeapEntry parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static HeapEntry parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, data);
        }
        
        public static HeapEntry parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static HeapEntry parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, input);
        }
        
        public static HeapEntry parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static HeapEntry parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(HeapEntry.DEFAULT_INSTANCE, input);
        }
        
        public static HeapEntry parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(HeapEntry.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static HeapEntry parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, input);
        }
        
        public static HeapEntry parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(HeapEntry.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)HeapEntry.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final HeapEntry prototype) {
            return HeapEntry.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new HeapEntry();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "order_", "instances_", "size_", "type_" };
                    final String info = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0002\u0004\u0208";
                    return GeneratedMessageLite.newMessageInfo(HeapEntry.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return HeapEntry.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<HeapEntry> parser = HeapEntry.PARSER;
                    if (parser == null) {
                        synchronized (HeapEntry.class) {
                            parser = HeapEntry.PARSER;
                            if (parser == null) {
                                parser = (HeapEntry.PARSER = new DefaultInstanceBasedParser<HeapEntry>(HeapEntry.DEFAULT_INSTANCE));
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
        
        public static HeapEntry getDefaultInstance() {
            return HeapEntry.DEFAULT_INSTANCE;
        }
        
        public static Parser<HeapEntry> parser() {
            return ((GeneratedMessageLite<HeapEntry, BuilderType>)HeapEntry.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final HeapEntry defaultInstance = new HeapEntry();
            GeneratedMessageLite.registerDefaultInstance(HeapEntry.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<HeapEntry, Builder> implements HeapEntryOrBuilder
        {
            private Builder() {
                super(HeapEntry.DEFAULT_INSTANCE);
            }
            
            @Override
            public int getOrder() {
                return ((HeapEntry)this.instance).getOrder();
            }
            
            public Builder setOrder(final int value) {
                this.copyOnWrite();
                ((HeapEntry)this.instance).setOrder(value);
                return this;
            }
            
            public Builder clearOrder() {
                this.copyOnWrite();
                ((HeapEntry)this.instance).clearOrder();
                return this;
            }
            
            @Override
            public int getInstances() {
                return ((HeapEntry)this.instance).getInstances();
            }
            
            public Builder setInstances(final int value) {
                this.copyOnWrite();
                ((HeapEntry)this.instance).setInstances(value);
                return this;
            }
            
            public Builder clearInstances() {
                this.copyOnWrite();
                ((HeapEntry)this.instance).clearInstances();
                return this;
            }
            
            @Override
            public long getSize() {
                return ((HeapEntry)this.instance).getSize();
            }
            
            public Builder setSize(final long value) {
                this.copyOnWrite();
                ((HeapEntry)this.instance).setSize(value);
                return this;
            }
            
            public Builder clearSize() {
                this.copyOnWrite();
                ((HeapEntry)this.instance).clearSize();
                return this;
            }
            
            @Override
            public String getType() {
                return ((HeapEntry)this.instance).getType();
            }
            
            @Override
            public ByteString getTypeBytes() {
                return ((HeapEntry)this.instance).getTypeBytes();
            }
            
            public Builder setType(final String value) {
                this.copyOnWrite();
                ((HeapEntry)this.instance).setType(value);
                return this;
            }
            
            public Builder clearType() {
                this.copyOnWrite();
                ((HeapEntry)this.instance).clearType();
                return this;
            }
            
            public Builder setTypeBytes(final ByteString value) {
                this.copyOnWrite();
                ((HeapEntry)this.instance).setTypeBytes(value);
                return this;
            }
        }
    }
    
    public interface HeapEntryOrBuilder extends MessageLiteOrBuilder
    {
        int getOrder();
        
        int getInstances();
        
        long getSize();
        
        String getType();
        
        ByteString getTypeBytes();
    }
    
    public interface HeapMetadataOrBuilder extends MessageLiteOrBuilder
    {
        boolean hasCreator();
        
        SparkProtos.CommandSenderMetadata getCreator();
        
        boolean hasPlatformMetadata();
        
        SparkProtos.PlatformMetadata getPlatformMetadata();
        
        boolean hasPlatformStatistics();
        
        SparkProtos.PlatformStatistics getPlatformStatistics();
        
        boolean hasSystemStatistics();
        
        SparkProtos.SystemStatistics getSystemStatistics();
    }
    
    public interface HeapDataOrBuilder extends MessageLiteOrBuilder
    {
        boolean hasMetadata();
        
        HeapMetadata getMetadata();
        
        List<HeapEntry> getEntriesList();
        
        HeapEntry getEntries(final int p0);
        
        int getEntriesCount();
    }
}
