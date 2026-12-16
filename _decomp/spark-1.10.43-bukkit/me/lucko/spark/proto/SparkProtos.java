// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.proto;

import java.util.List;
import me.lucko.spark.lib.protobuf.WireFormat;
import me.lucko.spark.lib.protobuf.MapEntryLite;
import me.lucko.spark.lib.protobuf.MessageLiteOrBuilder;
import java.util.Collections;
import java.util.Map;
import me.lucko.spark.lib.protobuf.MapFieldLite;
import me.lucko.spark.lib.protobuf.Internal;
import me.lucko.spark.lib.protobuf.MessageLite;
import me.lucko.spark.lib.protobuf.CodedInputStream;
import java.io.IOException;
import java.io.InputStream;
import me.lucko.spark.lib.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;
import me.lucko.spark.lib.protobuf.AbstractMessageLite;
import me.lucko.spark.lib.protobuf.ByteString;
import me.lucko.spark.lib.protobuf.Parser;
import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.lib.protobuf.ExtensionRegistryLite;

public final class SparkProtos
{
    private SparkProtos() {
    }
    
    public static void registerAllExtensions(final ExtensionRegistryLite registry) {
    }
    
    public static final class PlatformMetadata extends GeneratedMessageLite<PlatformMetadata, Builder> implements PlatformMetadataOrBuilder
    {
        public static final int TYPE_FIELD_NUMBER = 1;
        private int type_;
        public static final int NAME_FIELD_NUMBER = 2;
        private String name_;
        public static final int VERSION_FIELD_NUMBER = 3;
        private String version_;
        public static final int MINECRAFT_VERSION_FIELD_NUMBER = 4;
        private String minecraftVersion_;
        public static final int SPARK_VERSION_FIELD_NUMBER = 7;
        private int sparkVersion_;
        private static final PlatformMetadata DEFAULT_INSTANCE;
        private static volatile Parser<PlatformMetadata> PARSER;
        
        private PlatformMetadata() {
            this.name_ = "";
            this.version_ = "";
            this.minecraftVersion_ = "";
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
        
        @Override
        public String getMinecraftVersion() {
            return this.minecraftVersion_;
        }
        
        @Override
        public ByteString getMinecraftVersionBytes() {
            return ByteString.copyFromUtf8(this.minecraftVersion_);
        }
        
        private void setMinecraftVersion(final String value) {
            final Class<?> valueClass = value.getClass();
            this.minecraftVersion_ = value;
        }
        
        private void clearMinecraftVersion() {
            this.minecraftVersion_ = getDefaultInstance().getMinecraftVersion();
        }
        
        private void setMinecraftVersionBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.minecraftVersion_ = value.toStringUtf8();
        }
        
        @Override
        public int getSparkVersion() {
            return this.sparkVersion_;
        }
        
        private void setSparkVersion(final int value) {
            this.sparkVersion_ = value;
        }
        
        private void clearSparkVersion() {
            this.sparkVersion_ = 0;
        }
        
        public static PlatformMetadata parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static PlatformMetadata parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static PlatformMetadata parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static PlatformMetadata parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static PlatformMetadata parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static PlatformMetadata parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static PlatformMetadata parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static PlatformMetadata parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static PlatformMetadata parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(PlatformMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static PlatformMetadata parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(PlatformMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static PlatformMetadata parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static PlatformMetadata parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(PlatformMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)PlatformMetadata.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final PlatformMetadata prototype) {
            return PlatformMetadata.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new PlatformMetadata();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "type_", "name_", "version_", "minecraftVersion_", "sparkVersion_" };
                    final String info = "\u0000\u0005\u0000\u0000\u0001\u0007\u0005\u0000\u0000\u0000\u0001\f\u0002\u0208\u0003\u0208\u0004\u0208\u0007\u0004";
                    return GeneratedMessageLite.newMessageInfo(PlatformMetadata.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return PlatformMetadata.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<PlatformMetadata> parser = PlatformMetadata.PARSER;
                    if (parser == null) {
                        synchronized (PlatformMetadata.class) {
                            parser = PlatformMetadata.PARSER;
                            if (parser == null) {
                                parser = (PlatformMetadata.PARSER = new DefaultInstanceBasedParser<PlatformMetadata>(PlatformMetadata.DEFAULT_INSTANCE));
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
        
        public static PlatformMetadata getDefaultInstance() {
            return PlatformMetadata.DEFAULT_INSTANCE;
        }
        
        public static Parser<PlatformMetadata> parser() {
            return ((GeneratedMessageLite<PlatformMetadata, BuilderType>)PlatformMetadata.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final PlatformMetadata defaultInstance = new PlatformMetadata();
            GeneratedMessageLite.registerDefaultInstance(PlatformMetadata.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public enum Type implements Internal.EnumLite
        {
            SERVER(0), 
            CLIENT(1), 
            PROXY(2), 
            UNRECOGNIZED(-1);
            
            public static final int SERVER_VALUE = 0;
            public static final int CLIENT_VALUE = 1;
            public static final int PROXY_VALUE = 2;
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
                        return Type.SERVER;
                    }
                    case 1: {
                        return Type.CLIENT;
                    }
                    case 2: {
                        return Type.PROXY;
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
        
        public static final class Builder extends GeneratedMessageLite.Builder<PlatformMetadata, Builder> implements PlatformMetadataOrBuilder
        {
            private Builder() {
                super(PlatformMetadata.DEFAULT_INSTANCE);
            }
            
            @Override
            public int getTypeValue() {
                return ((PlatformMetadata)this.instance).getTypeValue();
            }
            
            public Builder setTypeValue(final int value) {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).setTypeValue(value);
                return this;
            }
            
            @Override
            public Type getType() {
                return ((PlatformMetadata)this.instance).getType();
            }
            
            public Builder setType(final Type value) {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).setType(value);
                return this;
            }
            
            public Builder clearType() {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).clearType();
                return this;
            }
            
            @Override
            public String getName() {
                return ((PlatformMetadata)this.instance).getName();
            }
            
            @Override
            public ByteString getNameBytes() {
                return ((PlatformMetadata)this.instance).getNameBytes();
            }
            
            public Builder setName(final String value) {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).setName(value);
                return this;
            }
            
            public Builder clearName() {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).clearName();
                return this;
            }
            
            public Builder setNameBytes(final ByteString value) {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).setNameBytes(value);
                return this;
            }
            
            @Override
            public String getVersion() {
                return ((PlatformMetadata)this.instance).getVersion();
            }
            
            @Override
            public ByteString getVersionBytes() {
                return ((PlatformMetadata)this.instance).getVersionBytes();
            }
            
            public Builder setVersion(final String value) {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).setVersion(value);
                return this;
            }
            
            public Builder clearVersion() {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).clearVersion();
                return this;
            }
            
            public Builder setVersionBytes(final ByteString value) {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).setVersionBytes(value);
                return this;
            }
            
            @Override
            public String getMinecraftVersion() {
                return ((PlatformMetadata)this.instance).getMinecraftVersion();
            }
            
            @Override
            public ByteString getMinecraftVersionBytes() {
                return ((PlatformMetadata)this.instance).getMinecraftVersionBytes();
            }
            
            public Builder setMinecraftVersion(final String value) {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).setMinecraftVersion(value);
                return this;
            }
            
            public Builder clearMinecraftVersion() {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).clearMinecraftVersion();
                return this;
            }
            
            public Builder setMinecraftVersionBytes(final ByteString value) {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).setMinecraftVersionBytes(value);
                return this;
            }
            
            @Override
            public int getSparkVersion() {
                return ((PlatformMetadata)this.instance).getSparkVersion();
            }
            
            public Builder setSparkVersion(final int value) {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).setSparkVersion(value);
                return this;
            }
            
            public Builder clearSparkVersion() {
                this.copyOnWrite();
                ((PlatformMetadata)this.instance).clearSparkVersion();
                return this;
            }
        }
    }
    
    public static final class SystemStatistics extends GeneratedMessageLite<SystemStatistics, Builder> implements SystemStatisticsOrBuilder
    {
        public static final int CPU_FIELD_NUMBER = 1;
        private Cpu cpu_;
        public static final int MEMORY_FIELD_NUMBER = 2;
        private Memory memory_;
        public static final int GC_FIELD_NUMBER = 3;
        private MapFieldLite<String, Gc> gc_;
        public static final int DISK_FIELD_NUMBER = 4;
        private Disk disk_;
        public static final int OS_FIELD_NUMBER = 5;
        private Os os_;
        public static final int JAVA_FIELD_NUMBER = 6;
        private Java java_;
        public static final int UPTIME_FIELD_NUMBER = 7;
        private long uptime_;
        public static final int NET_FIELD_NUMBER = 8;
        private MapFieldLite<String, NetInterface> net_;
        private static final SystemStatistics DEFAULT_INSTANCE;
        private static volatile Parser<SystemStatistics> PARSER;
        
        private SystemStatistics() {
            this.gc_ = MapFieldLite.emptyMapField();
            this.net_ = MapFieldLite.emptyMapField();
        }
        
        @Override
        public boolean hasCpu() {
            return this.cpu_ != null;
        }
        
        @Override
        public Cpu getCpu() {
            return (this.cpu_ == null) ? Cpu.getDefaultInstance() : this.cpu_;
        }
        
        private void setCpu(final Cpu value) {
            value.getClass();
            this.cpu_ = value;
        }
        
        private void mergeCpu(final Cpu value) {
            value.getClass();
            if (this.cpu_ != null && this.cpu_ != Cpu.getDefaultInstance()) {
                this.cpu_ = ((GeneratedMessageLite.Builder<Cpu, BuilderType>)Cpu.newBuilder(this.cpu_).mergeFrom(value)).buildPartial();
            }
            else {
                this.cpu_ = value;
            }
        }
        
        private void clearCpu() {
            this.cpu_ = null;
        }
        
        @Override
        public boolean hasMemory() {
            return this.memory_ != null;
        }
        
        @Override
        public Memory getMemory() {
            return (this.memory_ == null) ? Memory.getDefaultInstance() : this.memory_;
        }
        
        private void setMemory(final Memory value) {
            value.getClass();
            this.memory_ = value;
        }
        
        private void mergeMemory(final Memory value) {
            value.getClass();
            if (this.memory_ != null && this.memory_ != Memory.getDefaultInstance()) {
                this.memory_ = ((GeneratedMessageLite.Builder<Memory, BuilderType>)Memory.newBuilder(this.memory_).mergeFrom(value)).buildPartial();
            }
            else {
                this.memory_ = value;
            }
        }
        
        private void clearMemory() {
            this.memory_ = null;
        }
        
        private MapFieldLite<String, Gc> internalGetGc() {
            return this.gc_;
        }
        
        private MapFieldLite<String, Gc> internalGetMutableGc() {
            if (!this.gc_.isMutable()) {
                this.gc_ = this.gc_.mutableCopy();
            }
            return this.gc_;
        }
        
        @Override
        public int getGcCount() {
            return this.internalGetGc().size();
        }
        
        @Override
        public boolean containsGc(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetGc().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, Gc> getGc() {
            return this.getGcMap();
        }
        
        @Override
        public Map<String, Gc> getGcMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends Gc>)this.internalGetGc());
        }
        
        @Override
        public Gc getGcOrDefault(final String key, final Gc defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, Gc> map = this.internalGetGc();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public Gc getGcOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, Gc> map = this.internalGetGc();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, Gc> getMutableGcMap() {
            return this.internalGetMutableGc();
        }
        
        @Override
        public boolean hasDisk() {
            return this.disk_ != null;
        }
        
        @Override
        public Disk getDisk() {
            return (this.disk_ == null) ? Disk.getDefaultInstance() : this.disk_;
        }
        
        private void setDisk(final Disk value) {
            value.getClass();
            this.disk_ = value;
        }
        
        private void mergeDisk(final Disk value) {
            value.getClass();
            if (this.disk_ != null && this.disk_ != Disk.getDefaultInstance()) {
                this.disk_ = ((GeneratedMessageLite.Builder<Disk, BuilderType>)Disk.newBuilder(this.disk_).mergeFrom(value)).buildPartial();
            }
            else {
                this.disk_ = value;
            }
        }
        
        private void clearDisk() {
            this.disk_ = null;
        }
        
        @Override
        public boolean hasOs() {
            return this.os_ != null;
        }
        
        @Override
        public Os getOs() {
            return (this.os_ == null) ? Os.getDefaultInstance() : this.os_;
        }
        
        private void setOs(final Os value) {
            value.getClass();
            this.os_ = value;
        }
        
        private void mergeOs(final Os value) {
            value.getClass();
            if (this.os_ != null && this.os_ != Os.getDefaultInstance()) {
                this.os_ = ((GeneratedMessageLite.Builder<Os, BuilderType>)Os.newBuilder(this.os_).mergeFrom(value)).buildPartial();
            }
            else {
                this.os_ = value;
            }
        }
        
        private void clearOs() {
            this.os_ = null;
        }
        
        @Override
        public boolean hasJava() {
            return this.java_ != null;
        }
        
        @Override
        public Java getJava() {
            return (this.java_ == null) ? Java.getDefaultInstance() : this.java_;
        }
        
        private void setJava(final Java value) {
            value.getClass();
            this.java_ = value;
        }
        
        private void mergeJava(final Java value) {
            value.getClass();
            if (this.java_ != null && this.java_ != Java.getDefaultInstance()) {
                this.java_ = ((GeneratedMessageLite.Builder<Java, BuilderType>)Java.newBuilder(this.java_).mergeFrom(value)).buildPartial();
            }
            else {
                this.java_ = value;
            }
        }
        
        private void clearJava() {
            this.java_ = null;
        }
        
        @Override
        public long getUptime() {
            return this.uptime_;
        }
        
        private void setUptime(final long value) {
            this.uptime_ = value;
        }
        
        private void clearUptime() {
            this.uptime_ = 0L;
        }
        
        private MapFieldLite<String, NetInterface> internalGetNet() {
            return this.net_;
        }
        
        private MapFieldLite<String, NetInterface> internalGetMutableNet() {
            if (!this.net_.isMutable()) {
                this.net_ = this.net_.mutableCopy();
            }
            return this.net_;
        }
        
        @Override
        public int getNetCount() {
            return this.internalGetNet().size();
        }
        
        @Override
        public boolean containsNet(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetNet().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, NetInterface> getNet() {
            return this.getNetMap();
        }
        
        @Override
        public Map<String, NetInterface> getNetMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends NetInterface>)this.internalGetNet());
        }
        
        @Override
        public NetInterface getNetOrDefault(final String key, final NetInterface defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, NetInterface> map = this.internalGetNet();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public NetInterface getNetOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, NetInterface> map = this.internalGetNet();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, NetInterface> getMutableNetMap() {
            return this.internalGetMutableNet();
        }
        
        public static SystemStatistics parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static SystemStatistics parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SystemStatistics parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static SystemStatistics parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SystemStatistics parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static SystemStatistics parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static SystemStatistics parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static SystemStatistics parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static SystemStatistics parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(SystemStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static SystemStatistics parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(SystemStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static SystemStatistics parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static SystemStatistics parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(SystemStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)SystemStatistics.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final SystemStatistics prototype) {
            return SystemStatistics.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new SystemStatistics();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "cpu_", "memory_", "gc_", GcDefaultEntryHolder.defaultEntry, "disk_", "os_", "java_", "uptime_", "net_", NetDefaultEntryHolder.defaultEntry };
                    final String info = "\u0000\b\u0000\u0000\u0001\b\b\u0002\u0000\u0000\u0001\t\u0002\t\u00032\u0004\t\u0005\t\u0006\t\u0007\u0002\b2";
                    return GeneratedMessageLite.newMessageInfo(SystemStatistics.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return SystemStatistics.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<SystemStatistics> parser = SystemStatistics.PARSER;
                    if (parser == null) {
                        synchronized (SystemStatistics.class) {
                            parser = SystemStatistics.PARSER;
                            if (parser == null) {
                                parser = (SystemStatistics.PARSER = new DefaultInstanceBasedParser<SystemStatistics>(SystemStatistics.DEFAULT_INSTANCE));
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
        
        public static SystemStatistics getDefaultInstance() {
            return SystemStatistics.DEFAULT_INSTANCE;
        }
        
        public static Parser<SystemStatistics> parser() {
            return ((GeneratedMessageLite<SystemStatistics, BuilderType>)SystemStatistics.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final SystemStatistics defaultInstance = new SystemStatistics();
            GeneratedMessageLite.registerDefaultInstance(SystemStatistics.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Cpu extends GeneratedMessageLite<Cpu, Builder> implements CpuOrBuilder
        {
            public static final int THREADS_FIELD_NUMBER = 1;
            private int threads_;
            public static final int PROCESS_USAGE_FIELD_NUMBER = 2;
            private Usage processUsage_;
            public static final int SYSTEM_USAGE_FIELD_NUMBER = 3;
            private Usage systemUsage_;
            public static final int MODEL_NAME_FIELD_NUMBER = 4;
            private String modelName_;
            private static final Cpu DEFAULT_INSTANCE;
            private static volatile Parser<Cpu> PARSER;
            
            private Cpu() {
                this.modelName_ = "";
            }
            
            @Override
            public int getThreads() {
                return this.threads_;
            }
            
            private void setThreads(final int value) {
                this.threads_ = value;
            }
            
            private void clearThreads() {
                this.threads_ = 0;
            }
            
            @Override
            public boolean hasProcessUsage() {
                return this.processUsage_ != null;
            }
            
            @Override
            public Usage getProcessUsage() {
                return (this.processUsage_ == null) ? Usage.getDefaultInstance() : this.processUsage_;
            }
            
            private void setProcessUsage(final Usage value) {
                value.getClass();
                this.processUsage_ = value;
            }
            
            private void mergeProcessUsage(final Usage value) {
                value.getClass();
                if (this.processUsage_ != null && this.processUsage_ != Usage.getDefaultInstance()) {
                    this.processUsage_ = ((GeneratedMessageLite.Builder<Usage, BuilderType>)Usage.newBuilder(this.processUsage_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.processUsage_ = value;
                }
            }
            
            private void clearProcessUsage() {
                this.processUsage_ = null;
            }
            
            @Override
            public boolean hasSystemUsage() {
                return this.systemUsage_ != null;
            }
            
            @Override
            public Usage getSystemUsage() {
                return (this.systemUsage_ == null) ? Usage.getDefaultInstance() : this.systemUsage_;
            }
            
            private void setSystemUsage(final Usage value) {
                value.getClass();
                this.systemUsage_ = value;
            }
            
            private void mergeSystemUsage(final Usage value) {
                value.getClass();
                if (this.systemUsage_ != null && this.systemUsage_ != Usage.getDefaultInstance()) {
                    this.systemUsage_ = ((GeneratedMessageLite.Builder<Usage, BuilderType>)Usage.newBuilder(this.systemUsage_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.systemUsage_ = value;
                }
            }
            
            private void clearSystemUsage() {
                this.systemUsage_ = null;
            }
            
            @Override
            public String getModelName() {
                return this.modelName_;
            }
            
            @Override
            public ByteString getModelNameBytes() {
                return ByteString.copyFromUtf8(this.modelName_);
            }
            
            private void setModelName(final String value) {
                final Class<?> valueClass = value.getClass();
                this.modelName_ = value;
            }
            
            private void clearModelName() {
                this.modelName_ = getDefaultInstance().getModelName();
            }
            
            private void setModelNameBytes(final ByteString value) {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                this.modelName_ = value.toStringUtf8();
            }
            
            public static Cpu parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, data);
            }
            
            public static Cpu parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Cpu parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, data);
            }
            
            public static Cpu parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Cpu parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, data);
            }
            
            public static Cpu parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Cpu parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, input);
            }
            
            public static Cpu parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Cpu parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Cpu.DEFAULT_INSTANCE, input);
            }
            
            public static Cpu parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Cpu.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Cpu parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, input);
            }
            
            public static Cpu parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Cpu.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Cpu.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Cpu prototype) {
                return Cpu.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Cpu();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "threads_", "processUsage_", "systemUsage_", "modelName_" };
                        final String info = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\t\u0003\t\u0004\u0208";
                        return GeneratedMessageLite.newMessageInfo(Cpu.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Cpu.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Cpu> parser = Cpu.PARSER;
                        if (parser == null) {
                            synchronized (Cpu.class) {
                                parser = Cpu.PARSER;
                                if (parser == null) {
                                    parser = (Cpu.PARSER = new DefaultInstanceBasedParser<Cpu>(Cpu.DEFAULT_INSTANCE));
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
            
            public static Cpu getDefaultInstance() {
                return Cpu.DEFAULT_INSTANCE;
            }
            
            public static Parser<Cpu> parser() {
                return ((GeneratedMessageLite<Cpu, BuilderType>)Cpu.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Cpu defaultInstance = new Cpu();
                GeneratedMessageLite.registerDefaultInstance(Cpu.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Usage extends GeneratedMessageLite<Usage, Builder> implements UsageOrBuilder
            {
                public static final int LAST1M_FIELD_NUMBER = 1;
                private double last1M_;
                public static final int LAST15M_FIELD_NUMBER = 2;
                private double last15M_;
                private static final Usage DEFAULT_INSTANCE;
                private static volatile Parser<Usage> PARSER;
                
                private Usage() {
                }
                
                @Override
                public double getLast1M() {
                    return this.last1M_;
                }
                
                private void setLast1M(final double value) {
                    this.last1M_ = value;
                }
                
                private void clearLast1M() {
                    this.last1M_ = 0.0;
                }
                
                @Override
                public double getLast15M() {
                    return this.last15M_;
                }
                
                private void setLast15M(final double value) {
                    this.last15M_ = value;
                }
                
                private void clearLast15M() {
                    this.last15M_ = 0.0;
                }
                
                public static Usage parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, data);
                }
                
                public static Usage parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, data, extensionRegistry);
                }
                
                public static Usage parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, data);
                }
                
                public static Usage parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, data, extensionRegistry);
                }
                
                public static Usage parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, data);
                }
                
                public static Usage parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, data, extensionRegistry);
                }
                
                public static Usage parseFrom(final InputStream input) throws IOException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, input);
                }
                
                public static Usage parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, input, extensionRegistry);
                }
                
                public static Usage parseDelimitedFrom(final InputStream input) throws IOException {
                    return GeneratedMessageLite.parseDelimitedFrom(Usage.DEFAULT_INSTANCE, input);
                }
                
                public static Usage parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    return GeneratedMessageLite.parseDelimitedFrom(Usage.DEFAULT_INSTANCE, input, extensionRegistry);
                }
                
                public static Usage parseFrom(final CodedInputStream input) throws IOException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, input);
                }
                
                public static Usage parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    return GeneratedMessageLite.parseFrom(Usage.DEFAULT_INSTANCE, input, extensionRegistry);
                }
                
                public static Builder newBuilder() {
                    return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Usage.DEFAULT_INSTANCE).createBuilder();
                }
                
                public static Builder newBuilder(final Usage prototype) {
                    return Usage.DEFAULT_INSTANCE.createBuilder(prototype);
                }
                
                @Override
                protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                    switch (method) {
                        case NEW_MUTABLE_INSTANCE: {
                            return new Usage();
                        }
                        case NEW_BUILDER: {
                            return new Builder();
                        }
                        case BUILD_MESSAGE_INFO: {
                            final Object[] objects = { "last1M_", "last15M_" };
                            final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000";
                            return GeneratedMessageLite.newMessageInfo(Usage.DEFAULT_INSTANCE, info, objects);
                        }
                        case GET_DEFAULT_INSTANCE: {
                            return Usage.DEFAULT_INSTANCE;
                        }
                        case GET_PARSER: {
                            Parser<Usage> parser = Usage.PARSER;
                            if (parser == null) {
                                synchronized (Usage.class) {
                                    parser = Usage.PARSER;
                                    if (parser == null) {
                                        parser = (Usage.PARSER = new DefaultInstanceBasedParser<Usage>(Usage.DEFAULT_INSTANCE));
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
                
                public static Usage getDefaultInstance() {
                    return Usage.DEFAULT_INSTANCE;
                }
                
                public static Parser<Usage> parser() {
                    return ((GeneratedMessageLite<Usage, BuilderType>)Usage.DEFAULT_INSTANCE).getParserForType();
                }
                
                static {
                    final Usage defaultInstance = new Usage();
                    GeneratedMessageLite.registerDefaultInstance(Usage.class, DEFAULT_INSTANCE = defaultInstance);
                }
                
                public static final class Builder extends GeneratedMessageLite.Builder<Usage, Builder> implements UsageOrBuilder
                {
                    private Builder() {
                        super(Usage.DEFAULT_INSTANCE);
                    }
                    
                    @Override
                    public double getLast1M() {
                        return ((Usage)this.instance).getLast1M();
                    }
                    
                    public Builder setLast1M(final double value) {
                        this.copyOnWrite();
                        ((Usage)this.instance).setLast1M(value);
                        return this;
                    }
                    
                    public Builder clearLast1M() {
                        this.copyOnWrite();
                        ((Usage)this.instance).clearLast1M();
                        return this;
                    }
                    
                    @Override
                    public double getLast15M() {
                        return ((Usage)this.instance).getLast15M();
                    }
                    
                    public Builder setLast15M(final double value) {
                        this.copyOnWrite();
                        ((Usage)this.instance).setLast15M(value);
                        return this;
                    }
                    
                    public Builder clearLast15M() {
                        this.copyOnWrite();
                        ((Usage)this.instance).clearLast15M();
                        return this;
                    }
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Cpu, Builder> implements CpuOrBuilder
            {
                private Builder() {
                    super(Cpu.DEFAULT_INSTANCE);
                }
                
                @Override
                public int getThreads() {
                    return ((Cpu)this.instance).getThreads();
                }
                
                public Builder setThreads(final int value) {
                    this.copyOnWrite();
                    ((Cpu)this.instance).setThreads(value);
                    return this;
                }
                
                public Builder clearThreads() {
                    this.copyOnWrite();
                    ((Cpu)this.instance).clearThreads();
                    return this;
                }
                
                @Override
                public boolean hasProcessUsage() {
                    return ((Cpu)this.instance).hasProcessUsage();
                }
                
                @Override
                public Usage getProcessUsage() {
                    return ((Cpu)this.instance).getProcessUsage();
                }
                
                public Builder setProcessUsage(final Usage value) {
                    this.copyOnWrite();
                    ((Cpu)this.instance).setProcessUsage(value);
                    return this;
                }
                
                public Builder setProcessUsage(final Usage.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Cpu)this.instance).setProcessUsage(((GeneratedMessageLite.Builder<Usage, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeProcessUsage(final Usage value) {
                    this.copyOnWrite();
                    ((Cpu)this.instance).mergeProcessUsage(value);
                    return this;
                }
                
                public Builder clearProcessUsage() {
                    this.copyOnWrite();
                    ((Cpu)this.instance).clearProcessUsage();
                    return this;
                }
                
                @Override
                public boolean hasSystemUsage() {
                    return ((Cpu)this.instance).hasSystemUsage();
                }
                
                @Override
                public Usage getSystemUsage() {
                    return ((Cpu)this.instance).getSystemUsage();
                }
                
                public Builder setSystemUsage(final Usage value) {
                    this.copyOnWrite();
                    ((Cpu)this.instance).setSystemUsage(value);
                    return this;
                }
                
                public Builder setSystemUsage(final Usage.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Cpu)this.instance).setSystemUsage(((GeneratedMessageLite.Builder<Usage, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeSystemUsage(final Usage value) {
                    this.copyOnWrite();
                    ((Cpu)this.instance).mergeSystemUsage(value);
                    return this;
                }
                
                public Builder clearSystemUsage() {
                    this.copyOnWrite();
                    ((Cpu)this.instance).clearSystemUsage();
                    return this;
                }
                
                @Override
                public String getModelName() {
                    return ((Cpu)this.instance).getModelName();
                }
                
                @Override
                public ByteString getModelNameBytes() {
                    return ((Cpu)this.instance).getModelNameBytes();
                }
                
                public Builder setModelName(final String value) {
                    this.copyOnWrite();
                    ((Cpu)this.instance).setModelName(value);
                    return this;
                }
                
                public Builder clearModelName() {
                    this.copyOnWrite();
                    ((Cpu)this.instance).clearModelName();
                    return this;
                }
                
                public Builder setModelNameBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((Cpu)this.instance).setModelNameBytes(value);
                    return this;
                }
            }
            
            public interface UsageOrBuilder extends MessageLiteOrBuilder
            {
                double getLast1M();
                
                double getLast15M();
            }
        }
        
        public static final class Memory extends GeneratedMessageLite<Memory, Builder> implements MemoryOrBuilder
        {
            public static final int PHYSICAL_FIELD_NUMBER = 1;
            private MemoryPool physical_;
            public static final int SWAP_FIELD_NUMBER = 2;
            private MemoryPool swap_;
            private static final Memory DEFAULT_INSTANCE;
            private static volatile Parser<Memory> PARSER;
            
            private Memory() {
            }
            
            @Override
            public boolean hasPhysical() {
                return this.physical_ != null;
            }
            
            @Override
            public MemoryPool getPhysical() {
                return (this.physical_ == null) ? MemoryPool.getDefaultInstance() : this.physical_;
            }
            
            private void setPhysical(final MemoryPool value) {
                value.getClass();
                this.physical_ = value;
            }
            
            private void mergePhysical(final MemoryPool value) {
                value.getClass();
                if (this.physical_ != null && this.physical_ != MemoryPool.getDefaultInstance()) {
                    this.physical_ = ((GeneratedMessageLite.Builder<MemoryPool, BuilderType>)MemoryPool.newBuilder(this.physical_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.physical_ = value;
                }
            }
            
            private void clearPhysical() {
                this.physical_ = null;
            }
            
            @Override
            public boolean hasSwap() {
                return this.swap_ != null;
            }
            
            @Override
            public MemoryPool getSwap() {
                return (this.swap_ == null) ? MemoryPool.getDefaultInstance() : this.swap_;
            }
            
            private void setSwap(final MemoryPool value) {
                value.getClass();
                this.swap_ = value;
            }
            
            private void mergeSwap(final MemoryPool value) {
                value.getClass();
                if (this.swap_ != null && this.swap_ != MemoryPool.getDefaultInstance()) {
                    this.swap_ = ((GeneratedMessageLite.Builder<MemoryPool, BuilderType>)MemoryPool.newBuilder(this.swap_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.swap_ = value;
                }
            }
            
            private void clearSwap() {
                this.swap_ = null;
            }
            
            public static Memory parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data);
            }
            
            public static Memory parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Memory parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data);
            }
            
            public static Memory parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Memory parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data);
            }
            
            public static Memory parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Memory parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, input);
            }
            
            public static Memory parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Memory parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Memory.DEFAULT_INSTANCE, input);
            }
            
            public static Memory parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Memory.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Memory parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, input);
            }
            
            public static Memory parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Memory.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Memory prototype) {
                return Memory.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Memory();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "physical_", "swap_" };
                        final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t";
                        return GeneratedMessageLite.newMessageInfo(Memory.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Memory.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Memory> parser = Memory.PARSER;
                        if (parser == null) {
                            synchronized (Memory.class) {
                                parser = Memory.PARSER;
                                if (parser == null) {
                                    parser = (Memory.PARSER = new DefaultInstanceBasedParser<Memory>(Memory.DEFAULT_INSTANCE));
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
            
            public static Memory getDefaultInstance() {
                return Memory.DEFAULT_INSTANCE;
            }
            
            public static Parser<Memory> parser() {
                return ((GeneratedMessageLite<Memory, BuilderType>)Memory.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Memory defaultInstance = new Memory();
                GeneratedMessageLite.registerDefaultInstance(Memory.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class MemoryPool extends GeneratedMessageLite<MemoryPool, Builder> implements MemoryPoolOrBuilder
            {
                public static final int USED_FIELD_NUMBER = 1;
                private long used_;
                public static final int TOTAL_FIELD_NUMBER = 2;
                private long total_;
                private static final MemoryPool DEFAULT_INSTANCE;
                private static volatile Parser<MemoryPool> PARSER;
                
                private MemoryPool() {
                }
                
                @Override
                public long getUsed() {
                    return this.used_;
                }
                
                private void setUsed(final long value) {
                    this.used_ = value;
                }
                
                private void clearUsed() {
                    this.used_ = 0L;
                }
                
                @Override
                public long getTotal() {
                    return this.total_;
                }
                
                private void setTotal(final long value) {
                    this.total_ = value;
                }
                
                private void clearTotal() {
                    this.total_ = 0L;
                }
                
                public static MemoryPool parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data);
                }
                
                public static MemoryPool parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data, extensionRegistry);
                }
                
                public static MemoryPool parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data);
                }
                
                public static MemoryPool parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data, extensionRegistry);
                }
                
                public static MemoryPool parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data);
                }
                
                public static MemoryPool parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data, extensionRegistry);
                }
                
                public static MemoryPool parseFrom(final InputStream input) throws IOException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, input);
                }
                
                public static MemoryPool parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, input, extensionRegistry);
                }
                
                public static MemoryPool parseDelimitedFrom(final InputStream input) throws IOException {
                    return GeneratedMessageLite.parseDelimitedFrom(MemoryPool.DEFAULT_INSTANCE, input);
                }
                
                public static MemoryPool parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    return GeneratedMessageLite.parseDelimitedFrom(MemoryPool.DEFAULT_INSTANCE, input, extensionRegistry);
                }
                
                public static MemoryPool parseFrom(final CodedInputStream input) throws IOException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, input);
                }
                
                public static MemoryPool parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, input, extensionRegistry);
                }
                
                public static Builder newBuilder() {
                    return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)MemoryPool.DEFAULT_INSTANCE).createBuilder();
                }
                
                public static Builder newBuilder(final MemoryPool prototype) {
                    return MemoryPool.DEFAULT_INSTANCE.createBuilder(prototype);
                }
                
                @Override
                protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                    switch (method) {
                        case NEW_MUTABLE_INSTANCE: {
                            return new MemoryPool();
                        }
                        case NEW_BUILDER: {
                            return new Builder();
                        }
                        case BUILD_MESSAGE_INFO: {
                            final Object[] objects = { "used_", "total_" };
                            final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0002";
                            return GeneratedMessageLite.newMessageInfo(MemoryPool.DEFAULT_INSTANCE, info, objects);
                        }
                        case GET_DEFAULT_INSTANCE: {
                            return MemoryPool.DEFAULT_INSTANCE;
                        }
                        case GET_PARSER: {
                            Parser<MemoryPool> parser = MemoryPool.PARSER;
                            if (parser == null) {
                                synchronized (MemoryPool.class) {
                                    parser = MemoryPool.PARSER;
                                    if (parser == null) {
                                        parser = (MemoryPool.PARSER = new DefaultInstanceBasedParser<MemoryPool>(MemoryPool.DEFAULT_INSTANCE));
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
                
                public static MemoryPool getDefaultInstance() {
                    return MemoryPool.DEFAULT_INSTANCE;
                }
                
                public static Parser<MemoryPool> parser() {
                    return ((GeneratedMessageLite<MemoryPool, BuilderType>)MemoryPool.DEFAULT_INSTANCE).getParserForType();
                }
                
                static {
                    final MemoryPool defaultInstance = new MemoryPool();
                    GeneratedMessageLite.registerDefaultInstance(MemoryPool.class, DEFAULT_INSTANCE = defaultInstance);
                }
                
                public static final class Builder extends GeneratedMessageLite.Builder<MemoryPool, Builder> implements MemoryPoolOrBuilder
                {
                    private Builder() {
                        super(MemoryPool.DEFAULT_INSTANCE);
                    }
                    
                    @Override
                    public long getUsed() {
                        return ((MemoryPool)this.instance).getUsed();
                    }
                    
                    public Builder setUsed(final long value) {
                        this.copyOnWrite();
                        ((MemoryPool)this.instance).setUsed(value);
                        return this;
                    }
                    
                    public Builder clearUsed() {
                        this.copyOnWrite();
                        ((MemoryPool)this.instance).clearUsed();
                        return this;
                    }
                    
                    @Override
                    public long getTotal() {
                        return ((MemoryPool)this.instance).getTotal();
                    }
                    
                    public Builder setTotal(final long value) {
                        this.copyOnWrite();
                        ((MemoryPool)this.instance).setTotal(value);
                        return this;
                    }
                    
                    public Builder clearTotal() {
                        this.copyOnWrite();
                        ((MemoryPool)this.instance).clearTotal();
                        return this;
                    }
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Memory, Builder> implements MemoryOrBuilder
            {
                private Builder() {
                    super(Memory.DEFAULT_INSTANCE);
                }
                
                @Override
                public boolean hasPhysical() {
                    return ((Memory)this.instance).hasPhysical();
                }
                
                @Override
                public MemoryPool getPhysical() {
                    return ((Memory)this.instance).getPhysical();
                }
                
                public Builder setPhysical(final MemoryPool value) {
                    this.copyOnWrite();
                    ((Memory)this.instance).setPhysical(value);
                    return this;
                }
                
                public Builder setPhysical(final MemoryPool.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Memory)this.instance).setPhysical(((GeneratedMessageLite.Builder<MemoryPool, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergePhysical(final MemoryPool value) {
                    this.copyOnWrite();
                    ((Memory)this.instance).mergePhysical(value);
                    return this;
                }
                
                public Builder clearPhysical() {
                    this.copyOnWrite();
                    ((Memory)this.instance).clearPhysical();
                    return this;
                }
                
                @Override
                public boolean hasSwap() {
                    return ((Memory)this.instance).hasSwap();
                }
                
                @Override
                public MemoryPool getSwap() {
                    return ((Memory)this.instance).getSwap();
                }
                
                public Builder setSwap(final MemoryPool value) {
                    this.copyOnWrite();
                    ((Memory)this.instance).setSwap(value);
                    return this;
                }
                
                public Builder setSwap(final MemoryPool.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Memory)this.instance).setSwap(((GeneratedMessageLite.Builder<MemoryPool, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeSwap(final MemoryPool value) {
                    this.copyOnWrite();
                    ((Memory)this.instance).mergeSwap(value);
                    return this;
                }
                
                public Builder clearSwap() {
                    this.copyOnWrite();
                    ((Memory)this.instance).clearSwap();
                    return this;
                }
            }
            
            public interface MemoryPoolOrBuilder extends MessageLiteOrBuilder
            {
                long getUsed();
                
                long getTotal();
            }
        }
        
        public static final class Gc extends GeneratedMessageLite<Gc, Builder> implements GcOrBuilder
        {
            public static final int TOTAL_FIELD_NUMBER = 1;
            private long total_;
            public static final int AVG_TIME_FIELD_NUMBER = 2;
            private double avgTime_;
            public static final int AVG_FREQUENCY_FIELD_NUMBER = 3;
            private double avgFrequency_;
            private static final Gc DEFAULT_INSTANCE;
            private static volatile Parser<Gc> PARSER;
            
            private Gc() {
            }
            
            @Override
            public long getTotal() {
                return this.total_;
            }
            
            private void setTotal(final long value) {
                this.total_ = value;
            }
            
            private void clearTotal() {
                this.total_ = 0L;
            }
            
            @Override
            public double getAvgTime() {
                return this.avgTime_;
            }
            
            private void setAvgTime(final double value) {
                this.avgTime_ = value;
            }
            
            private void clearAvgTime() {
                this.avgTime_ = 0.0;
            }
            
            @Override
            public double getAvgFrequency() {
                return this.avgFrequency_;
            }
            
            private void setAvgFrequency(final double value) {
                this.avgFrequency_ = value;
            }
            
            private void clearAvgFrequency() {
                this.avgFrequency_ = 0.0;
            }
            
            public static Gc parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data);
            }
            
            public static Gc parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Gc parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data);
            }
            
            public static Gc parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Gc parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data);
            }
            
            public static Gc parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Gc parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, input);
            }
            
            public static Gc parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Gc parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Gc.DEFAULT_INSTANCE, input);
            }
            
            public static Gc parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Gc.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Gc parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, input);
            }
            
            public static Gc parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Gc.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Gc prototype) {
                return Gc.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Gc();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "total_", "avgTime_", "avgFrequency_" };
                        final String info = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0002\u0002\u0000\u0003\u0000";
                        return GeneratedMessageLite.newMessageInfo(Gc.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Gc.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Gc> parser = Gc.PARSER;
                        if (parser == null) {
                            synchronized (Gc.class) {
                                parser = Gc.PARSER;
                                if (parser == null) {
                                    parser = (Gc.PARSER = new DefaultInstanceBasedParser<Gc>(Gc.DEFAULT_INSTANCE));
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
            
            public static Gc getDefaultInstance() {
                return Gc.DEFAULT_INSTANCE;
            }
            
            public static Parser<Gc> parser() {
                return ((GeneratedMessageLite<Gc, BuilderType>)Gc.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Gc defaultInstance = new Gc();
                GeneratedMessageLite.registerDefaultInstance(Gc.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Gc, Builder> implements GcOrBuilder
            {
                private Builder() {
                    super(Gc.DEFAULT_INSTANCE);
                }
                
                @Override
                public long getTotal() {
                    return ((Gc)this.instance).getTotal();
                }
                
                public Builder setTotal(final long value) {
                    this.copyOnWrite();
                    ((Gc)this.instance).setTotal(value);
                    return this;
                }
                
                public Builder clearTotal() {
                    this.copyOnWrite();
                    ((Gc)this.instance).clearTotal();
                    return this;
                }
                
                @Override
                public double getAvgTime() {
                    return ((Gc)this.instance).getAvgTime();
                }
                
                public Builder setAvgTime(final double value) {
                    this.copyOnWrite();
                    ((Gc)this.instance).setAvgTime(value);
                    return this;
                }
                
                public Builder clearAvgTime() {
                    this.copyOnWrite();
                    ((Gc)this.instance).clearAvgTime();
                    return this;
                }
                
                @Override
                public double getAvgFrequency() {
                    return ((Gc)this.instance).getAvgFrequency();
                }
                
                public Builder setAvgFrequency(final double value) {
                    this.copyOnWrite();
                    ((Gc)this.instance).setAvgFrequency(value);
                    return this;
                }
                
                public Builder clearAvgFrequency() {
                    this.copyOnWrite();
                    ((Gc)this.instance).clearAvgFrequency();
                    return this;
                }
            }
        }
        
        public static final class Disk extends GeneratedMessageLite<Disk, Builder> implements DiskOrBuilder
        {
            public static final int USED_FIELD_NUMBER = 1;
            private long used_;
            public static final int TOTAL_FIELD_NUMBER = 2;
            private long total_;
            private static final Disk DEFAULT_INSTANCE;
            private static volatile Parser<Disk> PARSER;
            
            private Disk() {
            }
            
            @Override
            public long getUsed() {
                return this.used_;
            }
            
            private void setUsed(final long value) {
                this.used_ = value;
            }
            
            private void clearUsed() {
                this.used_ = 0L;
            }
            
            @Override
            public long getTotal() {
                return this.total_;
            }
            
            private void setTotal(final long value) {
                this.total_ = value;
            }
            
            private void clearTotal() {
                this.total_ = 0L;
            }
            
            public static Disk parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, data);
            }
            
            public static Disk parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Disk parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, data);
            }
            
            public static Disk parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Disk parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, data);
            }
            
            public static Disk parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Disk parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, input);
            }
            
            public static Disk parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Disk parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Disk.DEFAULT_INSTANCE, input);
            }
            
            public static Disk parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Disk.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Disk parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, input);
            }
            
            public static Disk parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Disk.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Disk.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Disk prototype) {
                return Disk.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Disk();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "used_", "total_" };
                        final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0002";
                        return GeneratedMessageLite.newMessageInfo(Disk.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Disk.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Disk> parser = Disk.PARSER;
                        if (parser == null) {
                            synchronized (Disk.class) {
                                parser = Disk.PARSER;
                                if (parser == null) {
                                    parser = (Disk.PARSER = new DefaultInstanceBasedParser<Disk>(Disk.DEFAULT_INSTANCE));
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
            
            public static Disk getDefaultInstance() {
                return Disk.DEFAULT_INSTANCE;
            }
            
            public static Parser<Disk> parser() {
                return ((GeneratedMessageLite<Disk, BuilderType>)Disk.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Disk defaultInstance = new Disk();
                GeneratedMessageLite.registerDefaultInstance(Disk.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Disk, Builder> implements DiskOrBuilder
            {
                private Builder() {
                    super(Disk.DEFAULT_INSTANCE);
                }
                
                @Override
                public long getUsed() {
                    return ((Disk)this.instance).getUsed();
                }
                
                public Builder setUsed(final long value) {
                    this.copyOnWrite();
                    ((Disk)this.instance).setUsed(value);
                    return this;
                }
                
                public Builder clearUsed() {
                    this.copyOnWrite();
                    ((Disk)this.instance).clearUsed();
                    return this;
                }
                
                @Override
                public long getTotal() {
                    return ((Disk)this.instance).getTotal();
                }
                
                public Builder setTotal(final long value) {
                    this.copyOnWrite();
                    ((Disk)this.instance).setTotal(value);
                    return this;
                }
                
                public Builder clearTotal() {
                    this.copyOnWrite();
                    ((Disk)this.instance).clearTotal();
                    return this;
                }
            }
        }
        
        public static final class Os extends GeneratedMessageLite<Os, Builder> implements OsOrBuilder
        {
            public static final int ARCH_FIELD_NUMBER = 1;
            private String arch_;
            public static final int NAME_FIELD_NUMBER = 2;
            private String name_;
            public static final int VERSION_FIELD_NUMBER = 3;
            private String version_;
            private static final Os DEFAULT_INSTANCE;
            private static volatile Parser<Os> PARSER;
            
            private Os() {
                this.arch_ = "";
                this.name_ = "";
                this.version_ = "";
            }
            
            @Override
            public String getArch() {
                return this.arch_;
            }
            
            @Override
            public ByteString getArchBytes() {
                return ByteString.copyFromUtf8(this.arch_);
            }
            
            private void setArch(final String value) {
                final Class<?> valueClass = value.getClass();
                this.arch_ = value;
            }
            
            private void clearArch() {
                this.arch_ = getDefaultInstance().getArch();
            }
            
            private void setArchBytes(final ByteString value) {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                this.arch_ = value.toStringUtf8();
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
            
            public static Os parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, data);
            }
            
            public static Os parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Os parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, data);
            }
            
            public static Os parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Os parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, data);
            }
            
            public static Os parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Os parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, input);
            }
            
            public static Os parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Os parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Os.DEFAULT_INSTANCE, input);
            }
            
            public static Os parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Os.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Os parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, input);
            }
            
            public static Os parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Os.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Os.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Os prototype) {
                return Os.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Os();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "arch_", "name_", "version_" };
                        final String info = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0208\u0002\u0208\u0003\u0208";
                        return GeneratedMessageLite.newMessageInfo(Os.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Os.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Os> parser = Os.PARSER;
                        if (parser == null) {
                            synchronized (Os.class) {
                                parser = Os.PARSER;
                                if (parser == null) {
                                    parser = (Os.PARSER = new DefaultInstanceBasedParser<Os>(Os.DEFAULT_INSTANCE));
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
            
            public static Os getDefaultInstance() {
                return Os.DEFAULT_INSTANCE;
            }
            
            public static Parser<Os> parser() {
                return ((GeneratedMessageLite<Os, BuilderType>)Os.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Os defaultInstance = new Os();
                GeneratedMessageLite.registerDefaultInstance(Os.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Os, Builder> implements OsOrBuilder
            {
                private Builder() {
                    super(Os.DEFAULT_INSTANCE);
                }
                
                @Override
                public String getArch() {
                    return ((Os)this.instance).getArch();
                }
                
                @Override
                public ByteString getArchBytes() {
                    return ((Os)this.instance).getArchBytes();
                }
                
                public Builder setArch(final String value) {
                    this.copyOnWrite();
                    ((Os)this.instance).setArch(value);
                    return this;
                }
                
                public Builder clearArch() {
                    this.copyOnWrite();
                    ((Os)this.instance).clearArch();
                    return this;
                }
                
                public Builder setArchBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((Os)this.instance).setArchBytes(value);
                    return this;
                }
                
                @Override
                public String getName() {
                    return ((Os)this.instance).getName();
                }
                
                @Override
                public ByteString getNameBytes() {
                    return ((Os)this.instance).getNameBytes();
                }
                
                public Builder setName(final String value) {
                    this.copyOnWrite();
                    ((Os)this.instance).setName(value);
                    return this;
                }
                
                public Builder clearName() {
                    this.copyOnWrite();
                    ((Os)this.instance).clearName();
                    return this;
                }
                
                public Builder setNameBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((Os)this.instance).setNameBytes(value);
                    return this;
                }
                
                @Override
                public String getVersion() {
                    return ((Os)this.instance).getVersion();
                }
                
                @Override
                public ByteString getVersionBytes() {
                    return ((Os)this.instance).getVersionBytes();
                }
                
                public Builder setVersion(final String value) {
                    this.copyOnWrite();
                    ((Os)this.instance).setVersion(value);
                    return this;
                }
                
                public Builder clearVersion() {
                    this.copyOnWrite();
                    ((Os)this.instance).clearVersion();
                    return this;
                }
                
                public Builder setVersionBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((Os)this.instance).setVersionBytes(value);
                    return this;
                }
            }
        }
        
        public static final class Java extends GeneratedMessageLite<Java, Builder> implements JavaOrBuilder
        {
            public static final int VENDOR_FIELD_NUMBER = 1;
            private String vendor_;
            public static final int VERSION_FIELD_NUMBER = 2;
            private String version_;
            public static final int VENDOR_VERSION_FIELD_NUMBER = 3;
            private String vendorVersion_;
            public static final int VM_ARGS_FIELD_NUMBER = 4;
            private String vmArgs_;
            private static final Java DEFAULT_INSTANCE;
            private static volatile Parser<Java> PARSER;
            
            private Java() {
                this.vendor_ = "";
                this.version_ = "";
                this.vendorVersion_ = "";
                this.vmArgs_ = "";
            }
            
            @Override
            public String getVendor() {
                return this.vendor_;
            }
            
            @Override
            public ByteString getVendorBytes() {
                return ByteString.copyFromUtf8(this.vendor_);
            }
            
            private void setVendor(final String value) {
                final Class<?> valueClass = value.getClass();
                this.vendor_ = value;
            }
            
            private void clearVendor() {
                this.vendor_ = getDefaultInstance().getVendor();
            }
            
            private void setVendorBytes(final ByteString value) {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                this.vendor_ = value.toStringUtf8();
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
            
            @Override
            public String getVendorVersion() {
                return this.vendorVersion_;
            }
            
            @Override
            public ByteString getVendorVersionBytes() {
                return ByteString.copyFromUtf8(this.vendorVersion_);
            }
            
            private void setVendorVersion(final String value) {
                final Class<?> valueClass = value.getClass();
                this.vendorVersion_ = value;
            }
            
            private void clearVendorVersion() {
                this.vendorVersion_ = getDefaultInstance().getVendorVersion();
            }
            
            private void setVendorVersionBytes(final ByteString value) {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                this.vendorVersion_ = value.toStringUtf8();
            }
            
            @Override
            public String getVmArgs() {
                return this.vmArgs_;
            }
            
            @Override
            public ByteString getVmArgsBytes() {
                return ByteString.copyFromUtf8(this.vmArgs_);
            }
            
            private void setVmArgs(final String value) {
                final Class<?> valueClass = value.getClass();
                this.vmArgs_ = value;
            }
            
            private void clearVmArgs() {
                this.vmArgs_ = getDefaultInstance().getVmArgs();
            }
            
            private void setVmArgsBytes(final ByteString value) {
                AbstractMessageLite.checkByteStringIsUtf8(value);
                this.vmArgs_ = value.toStringUtf8();
            }
            
            public static Java parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, data);
            }
            
            public static Java parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Java parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, data);
            }
            
            public static Java parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Java parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, data);
            }
            
            public static Java parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Java parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, input);
            }
            
            public static Java parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Java parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Java.DEFAULT_INSTANCE, input);
            }
            
            public static Java parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Java.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Java parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, input);
            }
            
            public static Java parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Java.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Java.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Java prototype) {
                return Java.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Java();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "vendor_", "version_", "vendorVersion_", "vmArgs_" };
                        final String info = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0208\u0002\u0208\u0003\u0208\u0004\u0208";
                        return GeneratedMessageLite.newMessageInfo(Java.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Java.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Java> parser = Java.PARSER;
                        if (parser == null) {
                            synchronized (Java.class) {
                                parser = Java.PARSER;
                                if (parser == null) {
                                    parser = (Java.PARSER = new DefaultInstanceBasedParser<Java>(Java.DEFAULT_INSTANCE));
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
            
            public static Java getDefaultInstance() {
                return Java.DEFAULT_INSTANCE;
            }
            
            public static Parser<Java> parser() {
                return ((GeneratedMessageLite<Java, BuilderType>)Java.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Java defaultInstance = new Java();
                GeneratedMessageLite.registerDefaultInstance(Java.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Java, Builder> implements JavaOrBuilder
            {
                private Builder() {
                    super(Java.DEFAULT_INSTANCE);
                }
                
                @Override
                public String getVendor() {
                    return ((Java)this.instance).getVendor();
                }
                
                @Override
                public ByteString getVendorBytes() {
                    return ((Java)this.instance).getVendorBytes();
                }
                
                public Builder setVendor(final String value) {
                    this.copyOnWrite();
                    ((Java)this.instance).setVendor(value);
                    return this;
                }
                
                public Builder clearVendor() {
                    this.copyOnWrite();
                    ((Java)this.instance).clearVendor();
                    return this;
                }
                
                public Builder setVendorBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((Java)this.instance).setVendorBytes(value);
                    return this;
                }
                
                @Override
                public String getVersion() {
                    return ((Java)this.instance).getVersion();
                }
                
                @Override
                public ByteString getVersionBytes() {
                    return ((Java)this.instance).getVersionBytes();
                }
                
                public Builder setVersion(final String value) {
                    this.copyOnWrite();
                    ((Java)this.instance).setVersion(value);
                    return this;
                }
                
                public Builder clearVersion() {
                    this.copyOnWrite();
                    ((Java)this.instance).clearVersion();
                    return this;
                }
                
                public Builder setVersionBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((Java)this.instance).setVersionBytes(value);
                    return this;
                }
                
                @Override
                public String getVendorVersion() {
                    return ((Java)this.instance).getVendorVersion();
                }
                
                @Override
                public ByteString getVendorVersionBytes() {
                    return ((Java)this.instance).getVendorVersionBytes();
                }
                
                public Builder setVendorVersion(final String value) {
                    this.copyOnWrite();
                    ((Java)this.instance).setVendorVersion(value);
                    return this;
                }
                
                public Builder clearVendorVersion() {
                    this.copyOnWrite();
                    ((Java)this.instance).clearVendorVersion();
                    return this;
                }
                
                public Builder setVendorVersionBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((Java)this.instance).setVendorVersionBytes(value);
                    return this;
                }
                
                @Override
                public String getVmArgs() {
                    return ((Java)this.instance).getVmArgs();
                }
                
                @Override
                public ByteString getVmArgsBytes() {
                    return ((Java)this.instance).getVmArgsBytes();
                }
                
                public Builder setVmArgs(final String value) {
                    this.copyOnWrite();
                    ((Java)this.instance).setVmArgs(value);
                    return this;
                }
                
                public Builder clearVmArgs() {
                    this.copyOnWrite();
                    ((Java)this.instance).clearVmArgs();
                    return this;
                }
                
                public Builder setVmArgsBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((Java)this.instance).setVmArgsBytes(value);
                    return this;
                }
            }
        }
        
        public static final class NetInterface extends GeneratedMessageLite<NetInterface, Builder> implements NetInterfaceOrBuilder
        {
            public static final int RX_BYTES_PER_SECOND_FIELD_NUMBER = 1;
            private RollingAverageValues rxBytesPerSecond_;
            public static final int TX_BYTES_PER_SECOND_FIELD_NUMBER = 2;
            private RollingAverageValues txBytesPerSecond_;
            public static final int RX_PACKETS_PER_SECOND_FIELD_NUMBER = 3;
            private RollingAverageValues rxPacketsPerSecond_;
            public static final int TX_PACKETS_PER_SECOND_FIELD_NUMBER = 4;
            private RollingAverageValues txPacketsPerSecond_;
            private static final NetInterface DEFAULT_INSTANCE;
            private static volatile Parser<NetInterface> PARSER;
            
            private NetInterface() {
            }
            
            @Override
            public boolean hasRxBytesPerSecond() {
                return this.rxBytesPerSecond_ != null;
            }
            
            @Override
            public RollingAverageValues getRxBytesPerSecond() {
                return (this.rxBytesPerSecond_ == null) ? RollingAverageValues.getDefaultInstance() : this.rxBytesPerSecond_;
            }
            
            private void setRxBytesPerSecond(final RollingAverageValues value) {
                value.getClass();
                this.rxBytesPerSecond_ = value;
            }
            
            private void mergeRxBytesPerSecond(final RollingAverageValues value) {
                value.getClass();
                if (this.rxBytesPerSecond_ != null && this.rxBytesPerSecond_ != RollingAverageValues.getDefaultInstance()) {
                    this.rxBytesPerSecond_ = ((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)RollingAverageValues.newBuilder(this.rxBytesPerSecond_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.rxBytesPerSecond_ = value;
                }
            }
            
            private void clearRxBytesPerSecond() {
                this.rxBytesPerSecond_ = null;
            }
            
            @Override
            public boolean hasTxBytesPerSecond() {
                return this.txBytesPerSecond_ != null;
            }
            
            @Override
            public RollingAverageValues getTxBytesPerSecond() {
                return (this.txBytesPerSecond_ == null) ? RollingAverageValues.getDefaultInstance() : this.txBytesPerSecond_;
            }
            
            private void setTxBytesPerSecond(final RollingAverageValues value) {
                value.getClass();
                this.txBytesPerSecond_ = value;
            }
            
            private void mergeTxBytesPerSecond(final RollingAverageValues value) {
                value.getClass();
                if (this.txBytesPerSecond_ != null && this.txBytesPerSecond_ != RollingAverageValues.getDefaultInstance()) {
                    this.txBytesPerSecond_ = ((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)RollingAverageValues.newBuilder(this.txBytesPerSecond_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.txBytesPerSecond_ = value;
                }
            }
            
            private void clearTxBytesPerSecond() {
                this.txBytesPerSecond_ = null;
            }
            
            @Override
            public boolean hasRxPacketsPerSecond() {
                return this.rxPacketsPerSecond_ != null;
            }
            
            @Override
            public RollingAverageValues getRxPacketsPerSecond() {
                return (this.rxPacketsPerSecond_ == null) ? RollingAverageValues.getDefaultInstance() : this.rxPacketsPerSecond_;
            }
            
            private void setRxPacketsPerSecond(final RollingAverageValues value) {
                value.getClass();
                this.rxPacketsPerSecond_ = value;
            }
            
            private void mergeRxPacketsPerSecond(final RollingAverageValues value) {
                value.getClass();
                if (this.rxPacketsPerSecond_ != null && this.rxPacketsPerSecond_ != RollingAverageValues.getDefaultInstance()) {
                    this.rxPacketsPerSecond_ = ((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)RollingAverageValues.newBuilder(this.rxPacketsPerSecond_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.rxPacketsPerSecond_ = value;
                }
            }
            
            private void clearRxPacketsPerSecond() {
                this.rxPacketsPerSecond_ = null;
            }
            
            @Override
            public boolean hasTxPacketsPerSecond() {
                return this.txPacketsPerSecond_ != null;
            }
            
            @Override
            public RollingAverageValues getTxPacketsPerSecond() {
                return (this.txPacketsPerSecond_ == null) ? RollingAverageValues.getDefaultInstance() : this.txPacketsPerSecond_;
            }
            
            private void setTxPacketsPerSecond(final RollingAverageValues value) {
                value.getClass();
                this.txPacketsPerSecond_ = value;
            }
            
            private void mergeTxPacketsPerSecond(final RollingAverageValues value) {
                value.getClass();
                if (this.txPacketsPerSecond_ != null && this.txPacketsPerSecond_ != RollingAverageValues.getDefaultInstance()) {
                    this.txPacketsPerSecond_ = ((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)RollingAverageValues.newBuilder(this.txPacketsPerSecond_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.txPacketsPerSecond_ = value;
                }
            }
            
            private void clearTxPacketsPerSecond() {
                this.txPacketsPerSecond_ = null;
            }
            
            public static NetInterface parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, data);
            }
            
            public static NetInterface parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static NetInterface parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, data);
            }
            
            public static NetInterface parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static NetInterface parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, data);
            }
            
            public static NetInterface parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static NetInterface parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, input);
            }
            
            public static NetInterface parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static NetInterface parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(NetInterface.DEFAULT_INSTANCE, input);
            }
            
            public static NetInterface parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(NetInterface.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static NetInterface parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, input);
            }
            
            public static NetInterface parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(NetInterface.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)NetInterface.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final NetInterface prototype) {
                return NetInterface.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new NetInterface();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "rxBytesPerSecond_", "txBytesPerSecond_", "rxPacketsPerSecond_", "txPacketsPerSecond_" };
                        final String info = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004\t";
                        return GeneratedMessageLite.newMessageInfo(NetInterface.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return NetInterface.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<NetInterface> parser = NetInterface.PARSER;
                        if (parser == null) {
                            synchronized (NetInterface.class) {
                                parser = NetInterface.PARSER;
                                if (parser == null) {
                                    parser = (NetInterface.PARSER = new DefaultInstanceBasedParser<NetInterface>(NetInterface.DEFAULT_INSTANCE));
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
            
            public static NetInterface getDefaultInstance() {
                return NetInterface.DEFAULT_INSTANCE;
            }
            
            public static Parser<NetInterface> parser() {
                return ((GeneratedMessageLite<NetInterface, BuilderType>)NetInterface.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final NetInterface defaultInstance = new NetInterface();
                GeneratedMessageLite.registerDefaultInstance(NetInterface.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<NetInterface, Builder> implements NetInterfaceOrBuilder
            {
                private Builder() {
                    super(NetInterface.DEFAULT_INSTANCE);
                }
                
                @Override
                public boolean hasRxBytesPerSecond() {
                    return ((NetInterface)this.instance).hasRxBytesPerSecond();
                }
                
                @Override
                public RollingAverageValues getRxBytesPerSecond() {
                    return ((NetInterface)this.instance).getRxBytesPerSecond();
                }
                
                public Builder setRxBytesPerSecond(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).setRxBytesPerSecond(value);
                    return this;
                }
                
                public Builder setRxBytesPerSecond(final RollingAverageValues.Builder builderForValue) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).setRxBytesPerSecond(((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeRxBytesPerSecond(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).mergeRxBytesPerSecond(value);
                    return this;
                }
                
                public Builder clearRxBytesPerSecond() {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).clearRxBytesPerSecond();
                    return this;
                }
                
                @Override
                public boolean hasTxBytesPerSecond() {
                    return ((NetInterface)this.instance).hasTxBytesPerSecond();
                }
                
                @Override
                public RollingAverageValues getTxBytesPerSecond() {
                    return ((NetInterface)this.instance).getTxBytesPerSecond();
                }
                
                public Builder setTxBytesPerSecond(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).setTxBytesPerSecond(value);
                    return this;
                }
                
                public Builder setTxBytesPerSecond(final RollingAverageValues.Builder builderForValue) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).setTxBytesPerSecond(((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeTxBytesPerSecond(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).mergeTxBytesPerSecond(value);
                    return this;
                }
                
                public Builder clearTxBytesPerSecond() {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).clearTxBytesPerSecond();
                    return this;
                }
                
                @Override
                public boolean hasRxPacketsPerSecond() {
                    return ((NetInterface)this.instance).hasRxPacketsPerSecond();
                }
                
                @Override
                public RollingAverageValues getRxPacketsPerSecond() {
                    return ((NetInterface)this.instance).getRxPacketsPerSecond();
                }
                
                public Builder setRxPacketsPerSecond(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).setRxPacketsPerSecond(value);
                    return this;
                }
                
                public Builder setRxPacketsPerSecond(final RollingAverageValues.Builder builderForValue) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).setRxPacketsPerSecond(((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeRxPacketsPerSecond(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).mergeRxPacketsPerSecond(value);
                    return this;
                }
                
                public Builder clearRxPacketsPerSecond() {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).clearRxPacketsPerSecond();
                    return this;
                }
                
                @Override
                public boolean hasTxPacketsPerSecond() {
                    return ((NetInterface)this.instance).hasTxPacketsPerSecond();
                }
                
                @Override
                public RollingAverageValues getTxPacketsPerSecond() {
                    return ((NetInterface)this.instance).getTxPacketsPerSecond();
                }
                
                public Builder setTxPacketsPerSecond(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).setTxPacketsPerSecond(value);
                    return this;
                }
                
                public Builder setTxPacketsPerSecond(final RollingAverageValues.Builder builderForValue) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).setTxPacketsPerSecond(((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeTxPacketsPerSecond(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).mergeTxPacketsPerSecond(value);
                    return this;
                }
                
                public Builder clearTxPacketsPerSecond() {
                    this.copyOnWrite();
                    ((NetInterface)this.instance).clearTxPacketsPerSecond();
                    return this;
                }
            }
        }
        
        private static final class GcDefaultEntryHolder
        {
            static final MapEntryLite<String, Gc> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Gc.getDefaultInstance());
            }
        }
        
        private static final class NetDefaultEntryHolder
        {
            static final MapEntryLite<String, NetInterface> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, NetInterface.getDefaultInstance());
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<SystemStatistics, Builder> implements SystemStatisticsOrBuilder
        {
            private Builder() {
                super(SystemStatistics.DEFAULT_INSTANCE);
            }
            
            @Override
            public boolean hasCpu() {
                return ((SystemStatistics)this.instance).hasCpu();
            }
            
            @Override
            public Cpu getCpu() {
                return ((SystemStatistics)this.instance).getCpu();
            }
            
            public Builder setCpu(final Cpu value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setCpu(value);
                return this;
            }
            
            public Builder setCpu(final Cpu.Builder builderForValue) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setCpu(((GeneratedMessageLite.Builder<Cpu, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeCpu(final Cpu value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).mergeCpu(value);
                return this;
            }
            
            public Builder clearCpu() {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).clearCpu();
                return this;
            }
            
            @Override
            public boolean hasMemory() {
                return ((SystemStatistics)this.instance).hasMemory();
            }
            
            @Override
            public Memory getMemory() {
                return ((SystemStatistics)this.instance).getMemory();
            }
            
            public Builder setMemory(final Memory value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setMemory(value);
                return this;
            }
            
            public Builder setMemory(final Memory.Builder builderForValue) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setMemory(((GeneratedMessageLite.Builder<Memory, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeMemory(final Memory value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).mergeMemory(value);
                return this;
            }
            
            public Builder clearMemory() {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).clearMemory();
                return this;
            }
            
            @Override
            public int getGcCount() {
                return ((SystemStatistics)this.instance).getGcMap().size();
            }
            
            @Override
            public boolean containsGc(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((SystemStatistics)this.instance).getGcMap().containsKey(key);
            }
            
            public Builder clearGc() {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).getMutableGcMap().clear();
                return this;
            }
            
            public Builder removeGc(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((SystemStatistics)this.instance).getMutableGcMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, Gc> getGc() {
                return this.getGcMap();
            }
            
            @Override
            public Map<String, Gc> getGcMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends Gc>)((SystemStatistics)this.instance).getGcMap());
            }
            
            @Override
            public Gc getGcOrDefault(final String key, final Gc defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, Gc> map = ((SystemStatistics)this.instance).getGcMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public Gc getGcOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, Gc> map = ((SystemStatistics)this.instance).getGcMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putGc(final String key, final Gc value) {
                final Class<?> keyClass = key.getClass();
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((SystemStatistics)this.instance).getMutableGcMap().put(key, value);
                return this;
            }
            
            public Builder putAllGc(final Map<String, Gc> values) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).getMutableGcMap().putAll(values);
                return this;
            }
            
            @Override
            public boolean hasDisk() {
                return ((SystemStatistics)this.instance).hasDisk();
            }
            
            @Override
            public Disk getDisk() {
                return ((SystemStatistics)this.instance).getDisk();
            }
            
            public Builder setDisk(final Disk value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setDisk(value);
                return this;
            }
            
            public Builder setDisk(final Disk.Builder builderForValue) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setDisk(((GeneratedMessageLite.Builder<Disk, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeDisk(final Disk value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).mergeDisk(value);
                return this;
            }
            
            public Builder clearDisk() {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).clearDisk();
                return this;
            }
            
            @Override
            public boolean hasOs() {
                return ((SystemStatistics)this.instance).hasOs();
            }
            
            @Override
            public Os getOs() {
                return ((SystemStatistics)this.instance).getOs();
            }
            
            public Builder setOs(final Os value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setOs(value);
                return this;
            }
            
            public Builder setOs(final Os.Builder builderForValue) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setOs(((GeneratedMessageLite.Builder<Os, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeOs(final Os value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).mergeOs(value);
                return this;
            }
            
            public Builder clearOs() {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).clearOs();
                return this;
            }
            
            @Override
            public boolean hasJava() {
                return ((SystemStatistics)this.instance).hasJava();
            }
            
            @Override
            public Java getJava() {
                return ((SystemStatistics)this.instance).getJava();
            }
            
            public Builder setJava(final Java value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setJava(value);
                return this;
            }
            
            public Builder setJava(final Java.Builder builderForValue) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setJava(((GeneratedMessageLite.Builder<Java, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeJava(final Java value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).mergeJava(value);
                return this;
            }
            
            public Builder clearJava() {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).clearJava();
                return this;
            }
            
            @Override
            public long getUptime() {
                return ((SystemStatistics)this.instance).getUptime();
            }
            
            public Builder setUptime(final long value) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).setUptime(value);
                return this;
            }
            
            public Builder clearUptime() {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).clearUptime();
                return this;
            }
            
            @Override
            public int getNetCount() {
                return ((SystemStatistics)this.instance).getNetMap().size();
            }
            
            @Override
            public boolean containsNet(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((SystemStatistics)this.instance).getNetMap().containsKey(key);
            }
            
            public Builder clearNet() {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).getMutableNetMap().clear();
                return this;
            }
            
            public Builder removeNet(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((SystemStatistics)this.instance).getMutableNetMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, NetInterface> getNet() {
                return this.getNetMap();
            }
            
            @Override
            public Map<String, NetInterface> getNetMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends NetInterface>)((SystemStatistics)this.instance).getNetMap());
            }
            
            @Override
            public NetInterface getNetOrDefault(final String key, final NetInterface defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, NetInterface> map = ((SystemStatistics)this.instance).getNetMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public NetInterface getNetOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, NetInterface> map = ((SystemStatistics)this.instance).getNetMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putNet(final String key, final NetInterface value) {
                final Class<?> keyClass = key.getClass();
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((SystemStatistics)this.instance).getMutableNetMap().put(key, value);
                return this;
            }
            
            public Builder putAllNet(final Map<String, NetInterface> values) {
                this.copyOnWrite();
                ((SystemStatistics)this.instance).getMutableNetMap().putAll(values);
                return this;
            }
        }
        
        public interface JavaOrBuilder extends MessageLiteOrBuilder
        {
            String getVendor();
            
            ByteString getVendorBytes();
            
            String getVersion();
            
            ByteString getVersionBytes();
            
            String getVendorVersion();
            
            ByteString getVendorVersionBytes();
            
            String getVmArgs();
            
            ByteString getVmArgsBytes();
        }
        
        public interface OsOrBuilder extends MessageLiteOrBuilder
        {
            String getArch();
            
            ByteString getArchBytes();
            
            String getName();
            
            ByteString getNameBytes();
            
            String getVersion();
            
            ByteString getVersionBytes();
        }
        
        public interface DiskOrBuilder extends MessageLiteOrBuilder
        {
            long getUsed();
            
            long getTotal();
        }
        
        public interface MemoryOrBuilder extends MessageLiteOrBuilder
        {
            boolean hasPhysical();
            
            Memory.MemoryPool getPhysical();
            
            boolean hasSwap();
            
            Memory.MemoryPool getSwap();
        }
        
        public interface CpuOrBuilder extends MessageLiteOrBuilder
        {
            int getThreads();
            
            boolean hasProcessUsage();
            
            Cpu.Usage getProcessUsage();
            
            boolean hasSystemUsage();
            
            Cpu.Usage getSystemUsage();
            
            String getModelName();
            
            ByteString getModelNameBytes();
        }
        
        public interface GcOrBuilder extends MessageLiteOrBuilder
        {
            long getTotal();
            
            double getAvgTime();
            
            double getAvgFrequency();
        }
        
        public interface NetInterfaceOrBuilder extends MessageLiteOrBuilder
        {
            boolean hasRxBytesPerSecond();
            
            RollingAverageValues getRxBytesPerSecond();
            
            boolean hasTxBytesPerSecond();
            
            RollingAverageValues getTxBytesPerSecond();
            
            boolean hasRxPacketsPerSecond();
            
            RollingAverageValues getRxPacketsPerSecond();
            
            boolean hasTxPacketsPerSecond();
            
            RollingAverageValues getTxPacketsPerSecond();
        }
    }
    
    public static final class PlatformStatistics extends GeneratedMessageLite<PlatformStatistics, Builder> implements PlatformStatisticsOrBuilder
    {
        public static final int MEMORY_FIELD_NUMBER = 1;
        private Memory memory_;
        public static final int GC_FIELD_NUMBER = 2;
        private MapFieldLite<String, Gc> gc_;
        public static final int UPTIME_FIELD_NUMBER = 3;
        private long uptime_;
        public static final int TPS_FIELD_NUMBER = 4;
        private Tps tps_;
        public static final int MSPT_FIELD_NUMBER = 5;
        private Mspt mspt_;
        public static final int PING_FIELD_NUMBER = 6;
        private Ping ping_;
        public static final int PLAYER_COUNT_FIELD_NUMBER = 7;
        private long playerCount_;
        public static final int WORLD_FIELD_NUMBER = 8;
        private WorldStatistics world_;
        private static final PlatformStatistics DEFAULT_INSTANCE;
        private static volatile Parser<PlatformStatistics> PARSER;
        
        private PlatformStatistics() {
            this.gc_ = MapFieldLite.emptyMapField();
        }
        
        @Override
        public boolean hasMemory() {
            return this.memory_ != null;
        }
        
        @Override
        public Memory getMemory() {
            return (this.memory_ == null) ? Memory.getDefaultInstance() : this.memory_;
        }
        
        private void setMemory(final Memory value) {
            value.getClass();
            this.memory_ = value;
        }
        
        private void mergeMemory(final Memory value) {
            value.getClass();
            if (this.memory_ != null && this.memory_ != Memory.getDefaultInstance()) {
                this.memory_ = ((GeneratedMessageLite.Builder<Memory, BuilderType>)Memory.newBuilder(this.memory_).mergeFrom(value)).buildPartial();
            }
            else {
                this.memory_ = value;
            }
        }
        
        private void clearMemory() {
            this.memory_ = null;
        }
        
        private MapFieldLite<String, Gc> internalGetGc() {
            return this.gc_;
        }
        
        private MapFieldLite<String, Gc> internalGetMutableGc() {
            if (!this.gc_.isMutable()) {
                this.gc_ = this.gc_.mutableCopy();
            }
            return this.gc_;
        }
        
        @Override
        public int getGcCount() {
            return this.internalGetGc().size();
        }
        
        @Override
        public boolean containsGc(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetGc().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, Gc> getGc() {
            return this.getGcMap();
        }
        
        @Override
        public Map<String, Gc> getGcMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends Gc>)this.internalGetGc());
        }
        
        @Override
        public Gc getGcOrDefault(final String key, final Gc defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, Gc> map = this.internalGetGc();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public Gc getGcOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, Gc> map = this.internalGetGc();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, Gc> getMutableGcMap() {
            return this.internalGetMutableGc();
        }
        
        @Override
        public long getUptime() {
            return this.uptime_;
        }
        
        private void setUptime(final long value) {
            this.uptime_ = value;
        }
        
        private void clearUptime() {
            this.uptime_ = 0L;
        }
        
        @Override
        public boolean hasTps() {
            return this.tps_ != null;
        }
        
        @Override
        public Tps getTps() {
            return (this.tps_ == null) ? Tps.getDefaultInstance() : this.tps_;
        }
        
        private void setTps(final Tps value) {
            value.getClass();
            this.tps_ = value;
        }
        
        private void mergeTps(final Tps value) {
            value.getClass();
            if (this.tps_ != null && this.tps_ != Tps.getDefaultInstance()) {
                this.tps_ = ((GeneratedMessageLite.Builder<Tps, BuilderType>)Tps.newBuilder(this.tps_).mergeFrom(value)).buildPartial();
            }
            else {
                this.tps_ = value;
            }
        }
        
        private void clearTps() {
            this.tps_ = null;
        }
        
        @Override
        public boolean hasMspt() {
            return this.mspt_ != null;
        }
        
        @Override
        public Mspt getMspt() {
            return (this.mspt_ == null) ? Mspt.getDefaultInstance() : this.mspt_;
        }
        
        private void setMspt(final Mspt value) {
            value.getClass();
            this.mspt_ = value;
        }
        
        private void mergeMspt(final Mspt value) {
            value.getClass();
            if (this.mspt_ != null && this.mspt_ != Mspt.getDefaultInstance()) {
                this.mspt_ = ((GeneratedMessageLite.Builder<Mspt, BuilderType>)Mspt.newBuilder(this.mspt_).mergeFrom(value)).buildPartial();
            }
            else {
                this.mspt_ = value;
            }
        }
        
        private void clearMspt() {
            this.mspt_ = null;
        }
        
        @Override
        public boolean hasPing() {
            return this.ping_ != null;
        }
        
        @Override
        public Ping getPing() {
            return (this.ping_ == null) ? Ping.getDefaultInstance() : this.ping_;
        }
        
        private void setPing(final Ping value) {
            value.getClass();
            this.ping_ = value;
        }
        
        private void mergePing(final Ping value) {
            value.getClass();
            if (this.ping_ != null && this.ping_ != Ping.getDefaultInstance()) {
                this.ping_ = ((GeneratedMessageLite.Builder<Ping, BuilderType>)Ping.newBuilder(this.ping_).mergeFrom(value)).buildPartial();
            }
            else {
                this.ping_ = value;
            }
        }
        
        private void clearPing() {
            this.ping_ = null;
        }
        
        @Override
        public long getPlayerCount() {
            return this.playerCount_;
        }
        
        private void setPlayerCount(final long value) {
            this.playerCount_ = value;
        }
        
        private void clearPlayerCount() {
            this.playerCount_ = 0L;
        }
        
        @Override
        public boolean hasWorld() {
            return this.world_ != null;
        }
        
        @Override
        public WorldStatistics getWorld() {
            return (this.world_ == null) ? WorldStatistics.getDefaultInstance() : this.world_;
        }
        
        private void setWorld(final WorldStatistics value) {
            value.getClass();
            this.world_ = value;
        }
        
        private void mergeWorld(final WorldStatistics value) {
            value.getClass();
            if (this.world_ != null && this.world_ != WorldStatistics.getDefaultInstance()) {
                this.world_ = ((GeneratedMessageLite.Builder<WorldStatistics, BuilderType>)WorldStatistics.newBuilder(this.world_).mergeFrom(value)).buildPartial();
            }
            else {
                this.world_ = value;
            }
        }
        
        private void clearWorld() {
            this.world_ = null;
        }
        
        public static PlatformStatistics parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static PlatformStatistics parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static PlatformStatistics parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static PlatformStatistics parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static PlatformStatistics parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static PlatformStatistics parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static PlatformStatistics parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static PlatformStatistics parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static PlatformStatistics parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(PlatformStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static PlatformStatistics parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(PlatformStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static PlatformStatistics parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static PlatformStatistics parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(PlatformStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)PlatformStatistics.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final PlatformStatistics prototype) {
            return PlatformStatistics.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new PlatformStatistics();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "memory_", "gc_", GcDefaultEntryHolder.defaultEntry, "uptime_", "tps_", "mspt_", "ping_", "playerCount_", "world_" };
                    final String info = "\u0000\b\u0000\u0000\u0001\b\b\u0001\u0000\u0000\u0001\t\u00022\u0003\u0002\u0004\t\u0005\t\u0006\t\u0007\u0002\b\t";
                    return GeneratedMessageLite.newMessageInfo(PlatformStatistics.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return PlatformStatistics.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<PlatformStatistics> parser = PlatformStatistics.PARSER;
                    if (parser == null) {
                        synchronized (PlatformStatistics.class) {
                            parser = PlatformStatistics.PARSER;
                            if (parser == null) {
                                parser = (PlatformStatistics.PARSER = new DefaultInstanceBasedParser<PlatformStatistics>(PlatformStatistics.DEFAULT_INSTANCE));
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
        
        public static PlatformStatistics getDefaultInstance() {
            return PlatformStatistics.DEFAULT_INSTANCE;
        }
        
        public static Parser<PlatformStatistics> parser() {
            return ((GeneratedMessageLite<PlatformStatistics, BuilderType>)PlatformStatistics.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final PlatformStatistics defaultInstance = new PlatformStatistics();
            GeneratedMessageLite.registerDefaultInstance(PlatformStatistics.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Memory extends GeneratedMessageLite<Memory, Builder> implements MemoryOrBuilder
        {
            public static final int HEAP_FIELD_NUMBER = 1;
            private MemoryPool heap_;
            private static final Memory DEFAULT_INSTANCE;
            private static volatile Parser<Memory> PARSER;
            
            private Memory() {
            }
            
            @Override
            public boolean hasHeap() {
                return this.heap_ != null;
            }
            
            @Override
            public MemoryPool getHeap() {
                return (this.heap_ == null) ? MemoryPool.getDefaultInstance() : this.heap_;
            }
            
            private void setHeap(final MemoryPool value) {
                value.getClass();
                this.heap_ = value;
            }
            
            private void mergeHeap(final MemoryPool value) {
                value.getClass();
                if (this.heap_ != null && this.heap_ != MemoryPool.getDefaultInstance()) {
                    this.heap_ = ((GeneratedMessageLite.Builder<MemoryPool, BuilderType>)MemoryPool.newBuilder(this.heap_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.heap_ = value;
                }
            }
            
            private void clearHeap() {
                this.heap_ = null;
            }
            
            public static Memory parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data);
            }
            
            public static Memory parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Memory parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data);
            }
            
            public static Memory parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Memory parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data);
            }
            
            public static Memory parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Memory parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, input);
            }
            
            public static Memory parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Memory parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Memory.DEFAULT_INSTANCE, input);
            }
            
            public static Memory parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Memory.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Memory parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, input);
            }
            
            public static Memory parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Memory.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Memory.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Memory prototype) {
                return Memory.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Memory();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "heap_" };
                        final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t";
                        return GeneratedMessageLite.newMessageInfo(Memory.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Memory.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Memory> parser = Memory.PARSER;
                        if (parser == null) {
                            synchronized (Memory.class) {
                                parser = Memory.PARSER;
                                if (parser == null) {
                                    parser = (Memory.PARSER = new DefaultInstanceBasedParser<Memory>(Memory.DEFAULT_INSTANCE));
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
            
            public static Memory getDefaultInstance() {
                return Memory.DEFAULT_INSTANCE;
            }
            
            public static Parser<Memory> parser() {
                return ((GeneratedMessageLite<Memory, BuilderType>)Memory.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Memory defaultInstance = new Memory();
                GeneratedMessageLite.registerDefaultInstance(Memory.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class MemoryPool extends GeneratedMessageLite<MemoryPool, Builder> implements MemoryPoolOrBuilder
            {
                public static final int USED_FIELD_NUMBER = 1;
                private long used_;
                public static final int TOTAL_FIELD_NUMBER = 2;
                private long total_;
                private static final MemoryPool DEFAULT_INSTANCE;
                private static volatile Parser<MemoryPool> PARSER;
                
                private MemoryPool() {
                }
                
                @Override
                public long getUsed() {
                    return this.used_;
                }
                
                private void setUsed(final long value) {
                    this.used_ = value;
                }
                
                private void clearUsed() {
                    this.used_ = 0L;
                }
                
                @Override
                public long getTotal() {
                    return this.total_;
                }
                
                private void setTotal(final long value) {
                    this.total_ = value;
                }
                
                private void clearTotal() {
                    this.total_ = 0L;
                }
                
                public static MemoryPool parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data);
                }
                
                public static MemoryPool parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data, extensionRegistry);
                }
                
                public static MemoryPool parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data);
                }
                
                public static MemoryPool parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data, extensionRegistry);
                }
                
                public static MemoryPool parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data);
                }
                
                public static MemoryPool parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, data, extensionRegistry);
                }
                
                public static MemoryPool parseFrom(final InputStream input) throws IOException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, input);
                }
                
                public static MemoryPool parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, input, extensionRegistry);
                }
                
                public static MemoryPool parseDelimitedFrom(final InputStream input) throws IOException {
                    return GeneratedMessageLite.parseDelimitedFrom(MemoryPool.DEFAULT_INSTANCE, input);
                }
                
                public static MemoryPool parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    return GeneratedMessageLite.parseDelimitedFrom(MemoryPool.DEFAULT_INSTANCE, input, extensionRegistry);
                }
                
                public static MemoryPool parseFrom(final CodedInputStream input) throws IOException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, input);
                }
                
                public static MemoryPool parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                    return GeneratedMessageLite.parseFrom(MemoryPool.DEFAULT_INSTANCE, input, extensionRegistry);
                }
                
                public static Builder newBuilder() {
                    return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)MemoryPool.DEFAULT_INSTANCE).createBuilder();
                }
                
                public static Builder newBuilder(final MemoryPool prototype) {
                    return MemoryPool.DEFAULT_INSTANCE.createBuilder(prototype);
                }
                
                @Override
                protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                    switch (method) {
                        case NEW_MUTABLE_INSTANCE: {
                            return new MemoryPool();
                        }
                        case NEW_BUILDER: {
                            return new Builder();
                        }
                        case BUILD_MESSAGE_INFO: {
                            final Object[] objects = { "used_", "total_" };
                            final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0002";
                            return GeneratedMessageLite.newMessageInfo(MemoryPool.DEFAULT_INSTANCE, info, objects);
                        }
                        case GET_DEFAULT_INSTANCE: {
                            return MemoryPool.DEFAULT_INSTANCE;
                        }
                        case GET_PARSER: {
                            Parser<MemoryPool> parser = MemoryPool.PARSER;
                            if (parser == null) {
                                synchronized (MemoryPool.class) {
                                    parser = MemoryPool.PARSER;
                                    if (parser == null) {
                                        parser = (MemoryPool.PARSER = new DefaultInstanceBasedParser<MemoryPool>(MemoryPool.DEFAULT_INSTANCE));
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
                
                public static MemoryPool getDefaultInstance() {
                    return MemoryPool.DEFAULT_INSTANCE;
                }
                
                public static Parser<MemoryPool> parser() {
                    return ((GeneratedMessageLite<MemoryPool, BuilderType>)MemoryPool.DEFAULT_INSTANCE).getParserForType();
                }
                
                static {
                    final MemoryPool defaultInstance = new MemoryPool();
                    GeneratedMessageLite.registerDefaultInstance(MemoryPool.class, DEFAULT_INSTANCE = defaultInstance);
                }
                
                public static final class Builder extends GeneratedMessageLite.Builder<MemoryPool, Builder> implements MemoryPoolOrBuilder
                {
                    private Builder() {
                        super(MemoryPool.DEFAULT_INSTANCE);
                    }
                    
                    @Override
                    public long getUsed() {
                        return ((MemoryPool)this.instance).getUsed();
                    }
                    
                    public Builder setUsed(final long value) {
                        this.copyOnWrite();
                        ((MemoryPool)this.instance).setUsed(value);
                        return this;
                    }
                    
                    public Builder clearUsed() {
                        this.copyOnWrite();
                        ((MemoryPool)this.instance).clearUsed();
                        return this;
                    }
                    
                    @Override
                    public long getTotal() {
                        return ((MemoryPool)this.instance).getTotal();
                    }
                    
                    public Builder setTotal(final long value) {
                        this.copyOnWrite();
                        ((MemoryPool)this.instance).setTotal(value);
                        return this;
                    }
                    
                    public Builder clearTotal() {
                        this.copyOnWrite();
                        ((MemoryPool)this.instance).clearTotal();
                        return this;
                    }
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Memory, Builder> implements MemoryOrBuilder
            {
                private Builder() {
                    super(Memory.DEFAULT_INSTANCE);
                }
                
                @Override
                public boolean hasHeap() {
                    return ((Memory)this.instance).hasHeap();
                }
                
                @Override
                public MemoryPool getHeap() {
                    return ((Memory)this.instance).getHeap();
                }
                
                public Builder setHeap(final MemoryPool value) {
                    this.copyOnWrite();
                    ((Memory)this.instance).setHeap(value);
                    return this;
                }
                
                public Builder setHeap(final MemoryPool.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Memory)this.instance).setHeap(((GeneratedMessageLite.Builder<MemoryPool, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeHeap(final MemoryPool value) {
                    this.copyOnWrite();
                    ((Memory)this.instance).mergeHeap(value);
                    return this;
                }
                
                public Builder clearHeap() {
                    this.copyOnWrite();
                    ((Memory)this.instance).clearHeap();
                    return this;
                }
            }
            
            public interface MemoryPoolOrBuilder extends MessageLiteOrBuilder
            {
                long getUsed();
                
                long getTotal();
            }
        }
        
        public static final class Gc extends GeneratedMessageLite<Gc, Builder> implements GcOrBuilder
        {
            public static final int TOTAL_FIELD_NUMBER = 1;
            private long total_;
            public static final int AVG_TIME_FIELD_NUMBER = 2;
            private double avgTime_;
            public static final int AVG_FREQUENCY_FIELD_NUMBER = 3;
            private double avgFrequency_;
            private static final Gc DEFAULT_INSTANCE;
            private static volatile Parser<Gc> PARSER;
            
            private Gc() {
            }
            
            @Override
            public long getTotal() {
                return this.total_;
            }
            
            private void setTotal(final long value) {
                this.total_ = value;
            }
            
            private void clearTotal() {
                this.total_ = 0L;
            }
            
            @Override
            public double getAvgTime() {
                return this.avgTime_;
            }
            
            private void setAvgTime(final double value) {
                this.avgTime_ = value;
            }
            
            private void clearAvgTime() {
                this.avgTime_ = 0.0;
            }
            
            @Override
            public double getAvgFrequency() {
                return this.avgFrequency_;
            }
            
            private void setAvgFrequency(final double value) {
                this.avgFrequency_ = value;
            }
            
            private void clearAvgFrequency() {
                this.avgFrequency_ = 0.0;
            }
            
            public static Gc parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data);
            }
            
            public static Gc parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Gc parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data);
            }
            
            public static Gc parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Gc parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data);
            }
            
            public static Gc parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Gc parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, input);
            }
            
            public static Gc parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Gc parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Gc.DEFAULT_INSTANCE, input);
            }
            
            public static Gc parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Gc.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Gc parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, input);
            }
            
            public static Gc parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Gc.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Gc.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Gc prototype) {
                return Gc.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Gc();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "total_", "avgTime_", "avgFrequency_" };
                        final String info = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0002\u0002\u0000\u0003\u0000";
                        return GeneratedMessageLite.newMessageInfo(Gc.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Gc.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Gc> parser = Gc.PARSER;
                        if (parser == null) {
                            synchronized (Gc.class) {
                                parser = Gc.PARSER;
                                if (parser == null) {
                                    parser = (Gc.PARSER = new DefaultInstanceBasedParser<Gc>(Gc.DEFAULT_INSTANCE));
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
            
            public static Gc getDefaultInstance() {
                return Gc.DEFAULT_INSTANCE;
            }
            
            public static Parser<Gc> parser() {
                return ((GeneratedMessageLite<Gc, BuilderType>)Gc.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Gc defaultInstance = new Gc();
                GeneratedMessageLite.registerDefaultInstance(Gc.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Gc, Builder> implements GcOrBuilder
            {
                private Builder() {
                    super(Gc.DEFAULT_INSTANCE);
                }
                
                @Override
                public long getTotal() {
                    return ((Gc)this.instance).getTotal();
                }
                
                public Builder setTotal(final long value) {
                    this.copyOnWrite();
                    ((Gc)this.instance).setTotal(value);
                    return this;
                }
                
                public Builder clearTotal() {
                    this.copyOnWrite();
                    ((Gc)this.instance).clearTotal();
                    return this;
                }
                
                @Override
                public double getAvgTime() {
                    return ((Gc)this.instance).getAvgTime();
                }
                
                public Builder setAvgTime(final double value) {
                    this.copyOnWrite();
                    ((Gc)this.instance).setAvgTime(value);
                    return this;
                }
                
                public Builder clearAvgTime() {
                    this.copyOnWrite();
                    ((Gc)this.instance).clearAvgTime();
                    return this;
                }
                
                @Override
                public double getAvgFrequency() {
                    return ((Gc)this.instance).getAvgFrequency();
                }
                
                public Builder setAvgFrequency(final double value) {
                    this.copyOnWrite();
                    ((Gc)this.instance).setAvgFrequency(value);
                    return this;
                }
                
                public Builder clearAvgFrequency() {
                    this.copyOnWrite();
                    ((Gc)this.instance).clearAvgFrequency();
                    return this;
                }
            }
        }
        
        public static final class Tps extends GeneratedMessageLite<Tps, Builder> implements TpsOrBuilder
        {
            public static final int LAST1M_FIELD_NUMBER = 1;
            private double last1M_;
            public static final int LAST5M_FIELD_NUMBER = 2;
            private double last5M_;
            public static final int LAST15M_FIELD_NUMBER = 3;
            private double last15M_;
            private static final Tps DEFAULT_INSTANCE;
            private static volatile Parser<Tps> PARSER;
            
            private Tps() {
            }
            
            @Override
            public double getLast1M() {
                return this.last1M_;
            }
            
            private void setLast1M(final double value) {
                this.last1M_ = value;
            }
            
            private void clearLast1M() {
                this.last1M_ = 0.0;
            }
            
            @Override
            public double getLast5M() {
                return this.last5M_;
            }
            
            private void setLast5M(final double value) {
                this.last5M_ = value;
            }
            
            private void clearLast5M() {
                this.last5M_ = 0.0;
            }
            
            @Override
            public double getLast15M() {
                return this.last15M_;
            }
            
            private void setLast15M(final double value) {
                this.last15M_ = value;
            }
            
            private void clearLast15M() {
                this.last15M_ = 0.0;
            }
            
            public static Tps parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, data);
            }
            
            public static Tps parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Tps parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, data);
            }
            
            public static Tps parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Tps parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, data);
            }
            
            public static Tps parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Tps parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, input);
            }
            
            public static Tps parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Tps parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Tps.DEFAULT_INSTANCE, input);
            }
            
            public static Tps parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Tps.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Tps parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, input);
            }
            
            public static Tps parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Tps.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Tps.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Tps prototype) {
                return Tps.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Tps();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "last1M_", "last5M_", "last15M_" };
                        final String info = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0000\u0002\u0000\u0003\u0000";
                        return GeneratedMessageLite.newMessageInfo(Tps.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Tps.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Tps> parser = Tps.PARSER;
                        if (parser == null) {
                            synchronized (Tps.class) {
                                parser = Tps.PARSER;
                                if (parser == null) {
                                    parser = (Tps.PARSER = new DefaultInstanceBasedParser<Tps>(Tps.DEFAULT_INSTANCE));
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
            
            public static Tps getDefaultInstance() {
                return Tps.DEFAULT_INSTANCE;
            }
            
            public static Parser<Tps> parser() {
                return ((GeneratedMessageLite<Tps, BuilderType>)Tps.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Tps defaultInstance = new Tps();
                GeneratedMessageLite.registerDefaultInstance(Tps.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Tps, Builder> implements TpsOrBuilder
            {
                private Builder() {
                    super(Tps.DEFAULT_INSTANCE);
                }
                
                @Override
                public double getLast1M() {
                    return ((Tps)this.instance).getLast1M();
                }
                
                public Builder setLast1M(final double value) {
                    this.copyOnWrite();
                    ((Tps)this.instance).setLast1M(value);
                    return this;
                }
                
                public Builder clearLast1M() {
                    this.copyOnWrite();
                    ((Tps)this.instance).clearLast1M();
                    return this;
                }
                
                @Override
                public double getLast5M() {
                    return ((Tps)this.instance).getLast5M();
                }
                
                public Builder setLast5M(final double value) {
                    this.copyOnWrite();
                    ((Tps)this.instance).setLast5M(value);
                    return this;
                }
                
                public Builder clearLast5M() {
                    this.copyOnWrite();
                    ((Tps)this.instance).clearLast5M();
                    return this;
                }
                
                @Override
                public double getLast15M() {
                    return ((Tps)this.instance).getLast15M();
                }
                
                public Builder setLast15M(final double value) {
                    this.copyOnWrite();
                    ((Tps)this.instance).setLast15M(value);
                    return this;
                }
                
                public Builder clearLast15M() {
                    this.copyOnWrite();
                    ((Tps)this.instance).clearLast15M();
                    return this;
                }
            }
        }
        
        public static final class Mspt extends GeneratedMessageLite<Mspt, Builder> implements MsptOrBuilder
        {
            public static final int LAST1M_FIELD_NUMBER = 1;
            private RollingAverageValues last1M_;
            public static final int LAST5M_FIELD_NUMBER = 2;
            private RollingAverageValues last5M_;
            private static final Mspt DEFAULT_INSTANCE;
            private static volatile Parser<Mspt> PARSER;
            
            private Mspt() {
            }
            
            @Override
            public boolean hasLast1M() {
                return this.last1M_ != null;
            }
            
            @Override
            public RollingAverageValues getLast1M() {
                return (this.last1M_ == null) ? RollingAverageValues.getDefaultInstance() : this.last1M_;
            }
            
            private void setLast1M(final RollingAverageValues value) {
                value.getClass();
                this.last1M_ = value;
            }
            
            private void mergeLast1M(final RollingAverageValues value) {
                value.getClass();
                if (this.last1M_ != null && this.last1M_ != RollingAverageValues.getDefaultInstance()) {
                    this.last1M_ = ((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)RollingAverageValues.newBuilder(this.last1M_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.last1M_ = value;
                }
            }
            
            private void clearLast1M() {
                this.last1M_ = null;
            }
            
            @Override
            public boolean hasLast5M() {
                return this.last5M_ != null;
            }
            
            @Override
            public RollingAverageValues getLast5M() {
                return (this.last5M_ == null) ? RollingAverageValues.getDefaultInstance() : this.last5M_;
            }
            
            private void setLast5M(final RollingAverageValues value) {
                value.getClass();
                this.last5M_ = value;
            }
            
            private void mergeLast5M(final RollingAverageValues value) {
                value.getClass();
                if (this.last5M_ != null && this.last5M_ != RollingAverageValues.getDefaultInstance()) {
                    this.last5M_ = ((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)RollingAverageValues.newBuilder(this.last5M_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.last5M_ = value;
                }
            }
            
            private void clearLast5M() {
                this.last5M_ = null;
            }
            
            public static Mspt parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, data);
            }
            
            public static Mspt parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Mspt parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, data);
            }
            
            public static Mspt parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Mspt parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, data);
            }
            
            public static Mspt parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Mspt parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, input);
            }
            
            public static Mspt parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Mspt parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Mspt.DEFAULT_INSTANCE, input);
            }
            
            public static Mspt parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Mspt.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Mspt parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, input);
            }
            
            public static Mspt parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Mspt.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Mspt.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Mspt prototype) {
                return Mspt.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Mspt();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "last1M_", "last5M_" };
                        final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t";
                        return GeneratedMessageLite.newMessageInfo(Mspt.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Mspt.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Mspt> parser = Mspt.PARSER;
                        if (parser == null) {
                            synchronized (Mspt.class) {
                                parser = Mspt.PARSER;
                                if (parser == null) {
                                    parser = (Mspt.PARSER = new DefaultInstanceBasedParser<Mspt>(Mspt.DEFAULT_INSTANCE));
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
            
            public static Mspt getDefaultInstance() {
                return Mspt.DEFAULT_INSTANCE;
            }
            
            public static Parser<Mspt> parser() {
                return ((GeneratedMessageLite<Mspt, BuilderType>)Mspt.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Mspt defaultInstance = new Mspt();
                GeneratedMessageLite.registerDefaultInstance(Mspt.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Mspt, Builder> implements MsptOrBuilder
            {
                private Builder() {
                    super(Mspt.DEFAULT_INSTANCE);
                }
                
                @Override
                public boolean hasLast1M() {
                    return ((Mspt)this.instance).hasLast1M();
                }
                
                @Override
                public RollingAverageValues getLast1M() {
                    return ((Mspt)this.instance).getLast1M();
                }
                
                public Builder setLast1M(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((Mspt)this.instance).setLast1M(value);
                    return this;
                }
                
                public Builder setLast1M(final RollingAverageValues.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Mspt)this.instance).setLast1M(((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeLast1M(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((Mspt)this.instance).mergeLast1M(value);
                    return this;
                }
                
                public Builder clearLast1M() {
                    this.copyOnWrite();
                    ((Mspt)this.instance).clearLast1M();
                    return this;
                }
                
                @Override
                public boolean hasLast5M() {
                    return ((Mspt)this.instance).hasLast5M();
                }
                
                @Override
                public RollingAverageValues getLast5M() {
                    return ((Mspt)this.instance).getLast5M();
                }
                
                public Builder setLast5M(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((Mspt)this.instance).setLast5M(value);
                    return this;
                }
                
                public Builder setLast5M(final RollingAverageValues.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Mspt)this.instance).setLast5M(((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeLast5M(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((Mspt)this.instance).mergeLast5M(value);
                    return this;
                }
                
                public Builder clearLast5M() {
                    this.copyOnWrite();
                    ((Mspt)this.instance).clearLast5M();
                    return this;
                }
            }
        }
        
        public static final class Ping extends GeneratedMessageLite<Ping, Builder> implements PingOrBuilder
        {
            public static final int LAST15M_FIELD_NUMBER = 1;
            private RollingAverageValues last15M_;
            private static final Ping DEFAULT_INSTANCE;
            private static volatile Parser<Ping> PARSER;
            
            private Ping() {
            }
            
            @Override
            public boolean hasLast15M() {
                return this.last15M_ != null;
            }
            
            @Override
            public RollingAverageValues getLast15M() {
                return (this.last15M_ == null) ? RollingAverageValues.getDefaultInstance() : this.last15M_;
            }
            
            private void setLast15M(final RollingAverageValues value) {
                value.getClass();
                this.last15M_ = value;
            }
            
            private void mergeLast15M(final RollingAverageValues value) {
                value.getClass();
                if (this.last15M_ != null && this.last15M_ != RollingAverageValues.getDefaultInstance()) {
                    this.last15M_ = ((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)RollingAverageValues.newBuilder(this.last15M_).mergeFrom(value)).buildPartial();
                }
                else {
                    this.last15M_ = value;
                }
            }
            
            private void clearLast15M() {
                this.last15M_ = null;
            }
            
            public static Ping parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, data);
            }
            
            public static Ping parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Ping parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, data);
            }
            
            public static Ping parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Ping parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, data);
            }
            
            public static Ping parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Ping parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, input);
            }
            
            public static Ping parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Ping parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Ping.DEFAULT_INSTANCE, input);
            }
            
            public static Ping parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Ping.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Ping parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, input);
            }
            
            public static Ping parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Ping.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Ping.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Ping prototype) {
                return Ping.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Ping();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "last15M_" };
                        final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t";
                        return GeneratedMessageLite.newMessageInfo(Ping.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Ping.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Ping> parser = Ping.PARSER;
                        if (parser == null) {
                            synchronized (Ping.class) {
                                parser = Ping.PARSER;
                                if (parser == null) {
                                    parser = (Ping.PARSER = new DefaultInstanceBasedParser<Ping>(Ping.DEFAULT_INSTANCE));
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
            
            public static Ping getDefaultInstance() {
                return Ping.DEFAULT_INSTANCE;
            }
            
            public static Parser<Ping> parser() {
                return ((GeneratedMessageLite<Ping, BuilderType>)Ping.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Ping defaultInstance = new Ping();
                GeneratedMessageLite.registerDefaultInstance(Ping.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Ping, Builder> implements PingOrBuilder
            {
                private Builder() {
                    super(Ping.DEFAULT_INSTANCE);
                }
                
                @Override
                public boolean hasLast15M() {
                    return ((Ping)this.instance).hasLast15M();
                }
                
                @Override
                public RollingAverageValues getLast15M() {
                    return ((Ping)this.instance).getLast15M();
                }
                
                public Builder setLast15M(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((Ping)this.instance).setLast15M(value);
                    return this;
                }
                
                public Builder setLast15M(final RollingAverageValues.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Ping)this.instance).setLast15M(((GeneratedMessageLite.Builder<RollingAverageValues, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder mergeLast15M(final RollingAverageValues value) {
                    this.copyOnWrite();
                    ((Ping)this.instance).mergeLast15M(value);
                    return this;
                }
                
                public Builder clearLast15M() {
                    this.copyOnWrite();
                    ((Ping)this.instance).clearLast15M();
                    return this;
                }
            }
        }
        
        private static final class GcDefaultEntryHolder
        {
            static final MapEntryLite<String, Gc> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Gc.getDefaultInstance());
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<PlatformStatistics, Builder> implements PlatformStatisticsOrBuilder
        {
            private Builder() {
                super(PlatformStatistics.DEFAULT_INSTANCE);
            }
            
            @Override
            public boolean hasMemory() {
                return ((PlatformStatistics)this.instance).hasMemory();
            }
            
            @Override
            public Memory getMemory() {
                return ((PlatformStatistics)this.instance).getMemory();
            }
            
            public Builder setMemory(final Memory value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setMemory(value);
                return this;
            }
            
            public Builder setMemory(final Memory.Builder builderForValue) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setMemory(((GeneratedMessageLite.Builder<Memory, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeMemory(final Memory value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).mergeMemory(value);
                return this;
            }
            
            public Builder clearMemory() {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).clearMemory();
                return this;
            }
            
            @Override
            public int getGcCount() {
                return ((PlatformStatistics)this.instance).getGcMap().size();
            }
            
            @Override
            public boolean containsGc(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((PlatformStatistics)this.instance).getGcMap().containsKey(key);
            }
            
            public Builder clearGc() {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).getMutableGcMap().clear();
                return this;
            }
            
            public Builder removeGc(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).getMutableGcMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, Gc> getGc() {
                return this.getGcMap();
            }
            
            @Override
            public Map<String, Gc> getGcMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends Gc>)((PlatformStatistics)this.instance).getGcMap());
            }
            
            @Override
            public Gc getGcOrDefault(final String key, final Gc defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, Gc> map = ((PlatformStatistics)this.instance).getGcMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public Gc getGcOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, Gc> map = ((PlatformStatistics)this.instance).getGcMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putGc(final String key, final Gc value) {
                final Class<?> keyClass = key.getClass();
                final Class<?> valueClass = value.getClass();
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).getMutableGcMap().put(key, value);
                return this;
            }
            
            public Builder putAllGc(final Map<String, Gc> values) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).getMutableGcMap().putAll(values);
                return this;
            }
            
            @Override
            public long getUptime() {
                return ((PlatformStatistics)this.instance).getUptime();
            }
            
            public Builder setUptime(final long value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setUptime(value);
                return this;
            }
            
            public Builder clearUptime() {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).clearUptime();
                return this;
            }
            
            @Override
            public boolean hasTps() {
                return ((PlatformStatistics)this.instance).hasTps();
            }
            
            @Override
            public Tps getTps() {
                return ((PlatformStatistics)this.instance).getTps();
            }
            
            public Builder setTps(final Tps value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setTps(value);
                return this;
            }
            
            public Builder setTps(final Tps.Builder builderForValue) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setTps(((GeneratedMessageLite.Builder<Tps, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeTps(final Tps value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).mergeTps(value);
                return this;
            }
            
            public Builder clearTps() {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).clearTps();
                return this;
            }
            
            @Override
            public boolean hasMspt() {
                return ((PlatformStatistics)this.instance).hasMspt();
            }
            
            @Override
            public Mspt getMspt() {
                return ((PlatformStatistics)this.instance).getMspt();
            }
            
            public Builder setMspt(final Mspt value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setMspt(value);
                return this;
            }
            
            public Builder setMspt(final Mspt.Builder builderForValue) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setMspt(((GeneratedMessageLite.Builder<Mspt, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeMspt(final Mspt value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).mergeMspt(value);
                return this;
            }
            
            public Builder clearMspt() {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).clearMspt();
                return this;
            }
            
            @Override
            public boolean hasPing() {
                return ((PlatformStatistics)this.instance).hasPing();
            }
            
            @Override
            public Ping getPing() {
                return ((PlatformStatistics)this.instance).getPing();
            }
            
            public Builder setPing(final Ping value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setPing(value);
                return this;
            }
            
            public Builder setPing(final Ping.Builder builderForValue) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setPing(((GeneratedMessageLite.Builder<Ping, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergePing(final Ping value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).mergePing(value);
                return this;
            }
            
            public Builder clearPing() {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).clearPing();
                return this;
            }
            
            @Override
            public long getPlayerCount() {
                return ((PlatformStatistics)this.instance).getPlayerCount();
            }
            
            public Builder setPlayerCount(final long value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setPlayerCount(value);
                return this;
            }
            
            public Builder clearPlayerCount() {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).clearPlayerCount();
                return this;
            }
            
            @Override
            public boolean hasWorld() {
                return ((PlatformStatistics)this.instance).hasWorld();
            }
            
            @Override
            public WorldStatistics getWorld() {
                return ((PlatformStatistics)this.instance).getWorld();
            }
            
            public Builder setWorld(final WorldStatistics value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setWorld(value);
                return this;
            }
            
            public Builder setWorld(final WorldStatistics.Builder builderForValue) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).setWorld(((GeneratedMessageLite.Builder<WorldStatistics, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeWorld(final WorldStatistics value) {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).mergeWorld(value);
                return this;
            }
            
            public Builder clearWorld() {
                this.copyOnWrite();
                ((PlatformStatistics)this.instance).clearWorld();
                return this;
            }
        }
        
        public interface PingOrBuilder extends MessageLiteOrBuilder
        {
            boolean hasLast15M();
            
            RollingAverageValues getLast15M();
        }
        
        public interface MsptOrBuilder extends MessageLiteOrBuilder
        {
            boolean hasLast1M();
            
            RollingAverageValues getLast1M();
            
            boolean hasLast5M();
            
            RollingAverageValues getLast5M();
        }
        
        public interface TpsOrBuilder extends MessageLiteOrBuilder
        {
            double getLast1M();
            
            double getLast5M();
            
            double getLast15M();
        }
        
        public interface MemoryOrBuilder extends MessageLiteOrBuilder
        {
            boolean hasHeap();
            
            Memory.MemoryPool getHeap();
        }
        
        public interface GcOrBuilder extends MessageLiteOrBuilder
        {
            long getTotal();
            
            double getAvgTime();
            
            double getAvgFrequency();
        }
    }
    
    public static final class WorldStatistics extends GeneratedMessageLite<WorldStatistics, Builder> implements WorldStatisticsOrBuilder
    {
        public static final int TOTAL_ENTITIES_FIELD_NUMBER = 1;
        private int totalEntities_;
        public static final int ENTITY_COUNTS_FIELD_NUMBER = 2;
        private MapFieldLite<String, Integer> entityCounts_;
        public static final int WORLDS_FIELD_NUMBER = 3;
        private Internal.ProtobufList<World> worlds_;
        private static final WorldStatistics DEFAULT_INSTANCE;
        private static volatile Parser<WorldStatistics> PARSER;
        
        private WorldStatistics() {
            this.entityCounts_ = MapFieldLite.emptyMapField();
            this.worlds_ = GeneratedMessageLite.emptyProtobufList();
        }
        
        @Override
        public int getTotalEntities() {
            return this.totalEntities_;
        }
        
        private void setTotalEntities(final int value) {
            this.totalEntities_ = value;
        }
        
        private void clearTotalEntities() {
            this.totalEntities_ = 0;
        }
        
        private MapFieldLite<String, Integer> internalGetEntityCounts() {
            return this.entityCounts_;
        }
        
        private MapFieldLite<String, Integer> internalGetMutableEntityCounts() {
            if (!this.entityCounts_.isMutable()) {
                this.entityCounts_ = this.entityCounts_.mutableCopy();
            }
            return this.entityCounts_;
        }
        
        @Override
        public int getEntityCountsCount() {
            return this.internalGetEntityCounts().size();
        }
        
        @Override
        public boolean containsEntityCounts(final String key) {
            final Class<?> keyClass = key.getClass();
            return this.internalGetEntityCounts().containsKey(key);
        }
        
        @Deprecated
        @Override
        public Map<String, Integer> getEntityCounts() {
            return this.getEntityCountsMap();
        }
        
        @Override
        public Map<String, Integer> getEntityCountsMap() {
            return Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)this.internalGetEntityCounts());
        }
        
        @Override
        public int getEntityCountsOrDefault(final String key, final int defaultValue) {
            final Class<?> keyClass = key.getClass();
            final Map<String, Integer> map = this.internalGetEntityCounts();
            return map.containsKey(key) ? map.get(key) : defaultValue;
        }
        
        @Override
        public int getEntityCountsOrThrow(final String key) {
            final Class<?> keyClass = key.getClass();
            final Map<String, Integer> map = this.internalGetEntityCounts();
            if (!map.containsKey(key)) {
                throw new IllegalArgumentException();
            }
            return map.get(key);
        }
        
        private Map<String, Integer> getMutableEntityCountsMap() {
            return this.internalGetMutableEntityCounts();
        }
        
        @Override
        public List<World> getWorldsList() {
            return this.worlds_;
        }
        
        public List<? extends WorldOrBuilder> getWorldsOrBuilderList() {
            return this.worlds_;
        }
        
        @Override
        public int getWorldsCount() {
            return this.worlds_.size();
        }
        
        @Override
        public World getWorlds(final int index) {
            return this.worlds_.get(index);
        }
        
        public WorldOrBuilder getWorldsOrBuilder(final int index) {
            return this.worlds_.get(index);
        }
        
        private void ensureWorldsIsMutable() {
            final Internal.ProtobufList<World> tmp = this.worlds_;
            if (!tmp.isModifiable()) {
                this.worlds_ = GeneratedMessageLite.mutableCopy(tmp);
            }
        }
        
        private void setWorlds(final int index, final World value) {
            value.getClass();
            this.ensureWorldsIsMutable();
            this.worlds_.set(index, value);
        }
        
        private void addWorlds(final World value) {
            value.getClass();
            this.ensureWorldsIsMutable();
            this.worlds_.add(value);
        }
        
        private void addWorlds(final int index, final World value) {
            value.getClass();
            this.ensureWorldsIsMutable();
            this.worlds_.add(index, value);
        }
        
        private void addAllWorlds(final Iterable<? extends World> values) {
            this.ensureWorldsIsMutable();
            AbstractMessageLite.addAll(values, this.worlds_);
        }
        
        private void clearWorlds() {
            this.worlds_ = GeneratedMessageLite.emptyProtobufList();
        }
        
        private void removeWorlds(final int index) {
            this.ensureWorldsIsMutable();
            this.worlds_.remove(index);
        }
        
        public static WorldStatistics parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static WorldStatistics parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static WorldStatistics parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static WorldStatistics parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static WorldStatistics parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static WorldStatistics parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static WorldStatistics parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static WorldStatistics parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static WorldStatistics parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(WorldStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static WorldStatistics parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(WorldStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static WorldStatistics parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static WorldStatistics parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(WorldStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)WorldStatistics.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final WorldStatistics prototype) {
            return WorldStatistics.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new WorldStatistics();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "totalEntities_", "entityCounts_", EntityCountsDefaultEntryHolder.defaultEntry, "worlds_", World.class };
                    final String info = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0001\u0000\u0001\u0004\u00022\u0003\u001b";
                    return GeneratedMessageLite.newMessageInfo(WorldStatistics.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return WorldStatistics.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<WorldStatistics> parser = WorldStatistics.PARSER;
                    if (parser == null) {
                        synchronized (WorldStatistics.class) {
                            parser = WorldStatistics.PARSER;
                            if (parser == null) {
                                parser = (WorldStatistics.PARSER = new DefaultInstanceBasedParser<WorldStatistics>(WorldStatistics.DEFAULT_INSTANCE));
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
        
        public static WorldStatistics getDefaultInstance() {
            return WorldStatistics.DEFAULT_INSTANCE;
        }
        
        public static Parser<WorldStatistics> parser() {
            return ((GeneratedMessageLite<WorldStatistics, BuilderType>)WorldStatistics.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final WorldStatistics defaultInstance = new WorldStatistics();
            GeneratedMessageLite.registerDefaultInstance(WorldStatistics.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class World extends GeneratedMessageLite<World, Builder> implements WorldOrBuilder
        {
            public static final int NAME_FIELD_NUMBER = 1;
            private String name_;
            public static final int TOTAL_ENTITIES_FIELD_NUMBER = 2;
            private int totalEntities_;
            public static final int REGIONS_FIELD_NUMBER = 3;
            private Internal.ProtobufList<Region> regions_;
            private static final World DEFAULT_INSTANCE;
            private static volatile Parser<World> PARSER;
            
            private World() {
                this.name_ = "";
                this.regions_ = GeneratedMessageLite.emptyProtobufList();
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
            public int getTotalEntities() {
                return this.totalEntities_;
            }
            
            private void setTotalEntities(final int value) {
                this.totalEntities_ = value;
            }
            
            private void clearTotalEntities() {
                this.totalEntities_ = 0;
            }
            
            @Override
            public List<Region> getRegionsList() {
                return this.regions_;
            }
            
            public List<? extends RegionOrBuilder> getRegionsOrBuilderList() {
                return this.regions_;
            }
            
            @Override
            public int getRegionsCount() {
                return this.regions_.size();
            }
            
            @Override
            public Region getRegions(final int index) {
                return this.regions_.get(index);
            }
            
            public RegionOrBuilder getRegionsOrBuilder(final int index) {
                return this.regions_.get(index);
            }
            
            private void ensureRegionsIsMutable() {
                final Internal.ProtobufList<Region> tmp = this.regions_;
                if (!tmp.isModifiable()) {
                    this.regions_ = GeneratedMessageLite.mutableCopy(tmp);
                }
            }
            
            private void setRegions(final int index, final Region value) {
                value.getClass();
                this.ensureRegionsIsMutable();
                this.regions_.set(index, value);
            }
            
            private void addRegions(final Region value) {
                value.getClass();
                this.ensureRegionsIsMutable();
                this.regions_.add(value);
            }
            
            private void addRegions(final int index, final Region value) {
                value.getClass();
                this.ensureRegionsIsMutable();
                this.regions_.add(index, value);
            }
            
            private void addAllRegions(final Iterable<? extends Region> values) {
                this.ensureRegionsIsMutable();
                AbstractMessageLite.addAll(values, this.regions_);
            }
            
            private void clearRegions() {
                this.regions_ = GeneratedMessageLite.emptyProtobufList();
            }
            
            private void removeRegions(final int index) {
                this.ensureRegionsIsMutable();
                this.regions_.remove(index);
            }
            
            public static World parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, data);
            }
            
            public static World parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static World parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, data);
            }
            
            public static World parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static World parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, data);
            }
            
            public static World parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static World parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, input);
            }
            
            public static World parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static World parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(World.DEFAULT_INSTANCE, input);
            }
            
            public static World parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(World.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static World parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, input);
            }
            
            public static World parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(World.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)World.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final World prototype) {
                return World.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new World();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "name_", "totalEntities_", "regions_", Region.class };
                        final String info = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0208\u0002\u0004\u0003\u001b";
                        return GeneratedMessageLite.newMessageInfo(World.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return World.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<World> parser = World.PARSER;
                        if (parser == null) {
                            synchronized (World.class) {
                                parser = World.PARSER;
                                if (parser == null) {
                                    parser = (World.PARSER = new DefaultInstanceBasedParser<World>(World.DEFAULT_INSTANCE));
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
            
            public static World getDefaultInstance() {
                return World.DEFAULT_INSTANCE;
            }
            
            public static Parser<World> parser() {
                return ((GeneratedMessageLite<World, BuilderType>)World.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final World defaultInstance = new World();
                GeneratedMessageLite.registerDefaultInstance(World.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<World, Builder> implements WorldOrBuilder
            {
                private Builder() {
                    super(World.DEFAULT_INSTANCE);
                }
                
                @Override
                public String getName() {
                    return ((World)this.instance).getName();
                }
                
                @Override
                public ByteString getNameBytes() {
                    return ((World)this.instance).getNameBytes();
                }
                
                public Builder setName(final String value) {
                    this.copyOnWrite();
                    ((World)this.instance).setName(value);
                    return this;
                }
                
                public Builder clearName() {
                    this.copyOnWrite();
                    ((World)this.instance).clearName();
                    return this;
                }
                
                public Builder setNameBytes(final ByteString value) {
                    this.copyOnWrite();
                    ((World)this.instance).setNameBytes(value);
                    return this;
                }
                
                @Override
                public int getTotalEntities() {
                    return ((World)this.instance).getTotalEntities();
                }
                
                public Builder setTotalEntities(final int value) {
                    this.copyOnWrite();
                    ((World)this.instance).setTotalEntities(value);
                    return this;
                }
                
                public Builder clearTotalEntities() {
                    this.copyOnWrite();
                    ((World)this.instance).clearTotalEntities();
                    return this;
                }
                
                @Override
                public List<Region> getRegionsList() {
                    return Collections.unmodifiableList((List<? extends Region>)((World)this.instance).getRegionsList());
                }
                
                @Override
                public int getRegionsCount() {
                    return ((World)this.instance).getRegionsCount();
                }
                
                @Override
                public Region getRegions(final int index) {
                    return ((World)this.instance).getRegions(index);
                }
                
                public Builder setRegions(final int index, final Region value) {
                    this.copyOnWrite();
                    ((World)this.instance).setRegions(index, value);
                    return this;
                }
                
                public Builder setRegions(final int index, final Region.Builder builderForValue) {
                    this.copyOnWrite();
                    ((World)this.instance).setRegions(index, ((GeneratedMessageLite.Builder<Region, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder addRegions(final Region value) {
                    this.copyOnWrite();
                    ((World)this.instance).addRegions(value);
                    return this;
                }
                
                public Builder addRegions(final int index, final Region value) {
                    this.copyOnWrite();
                    ((World)this.instance).addRegions(index, value);
                    return this;
                }
                
                public Builder addRegions(final Region.Builder builderForValue) {
                    this.copyOnWrite();
                    ((World)this.instance).addRegions(((GeneratedMessageLite.Builder<Region, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder addRegions(final int index, final Region.Builder builderForValue) {
                    this.copyOnWrite();
                    ((World)this.instance).addRegions(index, ((GeneratedMessageLite.Builder<Region, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder addAllRegions(final Iterable<? extends Region> values) {
                    this.copyOnWrite();
                    ((World)this.instance).addAllRegions(values);
                    return this;
                }
                
                public Builder clearRegions() {
                    this.copyOnWrite();
                    ((World)this.instance).clearRegions();
                    return this;
                }
                
                public Builder removeRegions(final int index) {
                    this.copyOnWrite();
                    ((World)this.instance).removeRegions(index);
                    return this;
                }
            }
        }
        
        public static final class Region extends GeneratedMessageLite<Region, Builder> implements RegionOrBuilder
        {
            public static final int TOTAL_ENTITIES_FIELD_NUMBER = 1;
            private int totalEntities_;
            public static final int CHUNKS_FIELD_NUMBER = 2;
            private Internal.ProtobufList<Chunk> chunks_;
            private static final Region DEFAULT_INSTANCE;
            private static volatile Parser<Region> PARSER;
            
            private Region() {
                this.chunks_ = GeneratedMessageLite.emptyProtobufList();
            }
            
            @Override
            public int getTotalEntities() {
                return this.totalEntities_;
            }
            
            private void setTotalEntities(final int value) {
                this.totalEntities_ = value;
            }
            
            private void clearTotalEntities() {
                this.totalEntities_ = 0;
            }
            
            @Override
            public List<Chunk> getChunksList() {
                return this.chunks_;
            }
            
            public List<? extends ChunkOrBuilder> getChunksOrBuilderList() {
                return this.chunks_;
            }
            
            @Override
            public int getChunksCount() {
                return this.chunks_.size();
            }
            
            @Override
            public Chunk getChunks(final int index) {
                return this.chunks_.get(index);
            }
            
            public ChunkOrBuilder getChunksOrBuilder(final int index) {
                return this.chunks_.get(index);
            }
            
            private void ensureChunksIsMutable() {
                final Internal.ProtobufList<Chunk> tmp = this.chunks_;
                if (!tmp.isModifiable()) {
                    this.chunks_ = GeneratedMessageLite.mutableCopy(tmp);
                }
            }
            
            private void setChunks(final int index, final Chunk value) {
                value.getClass();
                this.ensureChunksIsMutable();
                this.chunks_.set(index, value);
            }
            
            private void addChunks(final Chunk value) {
                value.getClass();
                this.ensureChunksIsMutable();
                this.chunks_.add(value);
            }
            
            private void addChunks(final int index, final Chunk value) {
                value.getClass();
                this.ensureChunksIsMutable();
                this.chunks_.add(index, value);
            }
            
            private void addAllChunks(final Iterable<? extends Chunk> values) {
                this.ensureChunksIsMutable();
                AbstractMessageLite.addAll(values, this.chunks_);
            }
            
            private void clearChunks() {
                this.chunks_ = GeneratedMessageLite.emptyProtobufList();
            }
            
            private void removeChunks(final int index) {
                this.ensureChunksIsMutable();
                this.chunks_.remove(index);
            }
            
            public static Region parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, data);
            }
            
            public static Region parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Region parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, data);
            }
            
            public static Region parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Region parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, data);
            }
            
            public static Region parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Region parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, input);
            }
            
            public static Region parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Region parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Region.DEFAULT_INSTANCE, input);
            }
            
            public static Region parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Region.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Region parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, input);
            }
            
            public static Region parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Region.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Region.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Region prototype) {
                return Region.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Region();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "totalEntities_", "chunks_", Chunk.class };
                        final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0002\u001b";
                        return GeneratedMessageLite.newMessageInfo(Region.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Region.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Region> parser = Region.PARSER;
                        if (parser == null) {
                            synchronized (Region.class) {
                                parser = Region.PARSER;
                                if (parser == null) {
                                    parser = (Region.PARSER = new DefaultInstanceBasedParser<Region>(Region.DEFAULT_INSTANCE));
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
            
            public static Region getDefaultInstance() {
                return Region.DEFAULT_INSTANCE;
            }
            
            public static Parser<Region> parser() {
                return ((GeneratedMessageLite<Region, BuilderType>)Region.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Region defaultInstance = new Region();
                GeneratedMessageLite.registerDefaultInstance(Region.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Region, Builder> implements RegionOrBuilder
            {
                private Builder() {
                    super(Region.DEFAULT_INSTANCE);
                }
                
                @Override
                public int getTotalEntities() {
                    return ((Region)this.instance).getTotalEntities();
                }
                
                public Builder setTotalEntities(final int value) {
                    this.copyOnWrite();
                    ((Region)this.instance).setTotalEntities(value);
                    return this;
                }
                
                public Builder clearTotalEntities() {
                    this.copyOnWrite();
                    ((Region)this.instance).clearTotalEntities();
                    return this;
                }
                
                @Override
                public List<Chunk> getChunksList() {
                    return Collections.unmodifiableList((List<? extends Chunk>)((Region)this.instance).getChunksList());
                }
                
                @Override
                public int getChunksCount() {
                    return ((Region)this.instance).getChunksCount();
                }
                
                @Override
                public Chunk getChunks(final int index) {
                    return ((Region)this.instance).getChunks(index);
                }
                
                public Builder setChunks(final int index, final Chunk value) {
                    this.copyOnWrite();
                    ((Region)this.instance).setChunks(index, value);
                    return this;
                }
                
                public Builder setChunks(final int index, final Chunk.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Region)this.instance).setChunks(index, ((GeneratedMessageLite.Builder<Chunk, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder addChunks(final Chunk value) {
                    this.copyOnWrite();
                    ((Region)this.instance).addChunks(value);
                    return this;
                }
                
                public Builder addChunks(final int index, final Chunk value) {
                    this.copyOnWrite();
                    ((Region)this.instance).addChunks(index, value);
                    return this;
                }
                
                public Builder addChunks(final Chunk.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Region)this.instance).addChunks(((GeneratedMessageLite.Builder<Chunk, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder addChunks(final int index, final Chunk.Builder builderForValue) {
                    this.copyOnWrite();
                    ((Region)this.instance).addChunks(index, ((GeneratedMessageLite.Builder<Chunk, BuilderType>)builderForValue).build());
                    return this;
                }
                
                public Builder addAllChunks(final Iterable<? extends Chunk> values) {
                    this.copyOnWrite();
                    ((Region)this.instance).addAllChunks(values);
                    return this;
                }
                
                public Builder clearChunks() {
                    this.copyOnWrite();
                    ((Region)this.instance).clearChunks();
                    return this;
                }
                
                public Builder removeChunks(final int index) {
                    this.copyOnWrite();
                    ((Region)this.instance).removeChunks(index);
                    return this;
                }
            }
        }
        
        public static final class Chunk extends GeneratedMessageLite<Chunk, Builder> implements ChunkOrBuilder
        {
            public static final int X_FIELD_NUMBER = 1;
            private int x_;
            public static final int Z_FIELD_NUMBER = 2;
            private int z_;
            public static final int TOTAL_ENTITIES_FIELD_NUMBER = 3;
            private int totalEntities_;
            public static final int ENTITY_COUNTS_FIELD_NUMBER = 4;
            private MapFieldLite<String, Integer> entityCounts_;
            private static final Chunk DEFAULT_INSTANCE;
            private static volatile Parser<Chunk> PARSER;
            
            private Chunk() {
                this.entityCounts_ = MapFieldLite.emptyMapField();
            }
            
            @Override
            public int getX() {
                return this.x_;
            }
            
            private void setX(final int value) {
                this.x_ = value;
            }
            
            private void clearX() {
                this.x_ = 0;
            }
            
            @Override
            public int getZ() {
                return this.z_;
            }
            
            private void setZ(final int value) {
                this.z_ = value;
            }
            
            private void clearZ() {
                this.z_ = 0;
            }
            
            @Override
            public int getTotalEntities() {
                return this.totalEntities_;
            }
            
            private void setTotalEntities(final int value) {
                this.totalEntities_ = value;
            }
            
            private void clearTotalEntities() {
                this.totalEntities_ = 0;
            }
            
            private MapFieldLite<String, Integer> internalGetEntityCounts() {
                return this.entityCounts_;
            }
            
            private MapFieldLite<String, Integer> internalGetMutableEntityCounts() {
                if (!this.entityCounts_.isMutable()) {
                    this.entityCounts_ = this.entityCounts_.mutableCopy();
                }
                return this.entityCounts_;
            }
            
            @Override
            public int getEntityCountsCount() {
                return this.internalGetEntityCounts().size();
            }
            
            @Override
            public boolean containsEntityCounts(final String key) {
                final Class<?> keyClass = key.getClass();
                return this.internalGetEntityCounts().containsKey(key);
            }
            
            @Deprecated
            @Override
            public Map<String, Integer> getEntityCounts() {
                return this.getEntityCountsMap();
            }
            
            @Override
            public Map<String, Integer> getEntityCountsMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)this.internalGetEntityCounts());
            }
            
            @Override
            public int getEntityCountsOrDefault(final String key, final int defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, Integer> map = this.internalGetEntityCounts();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public int getEntityCountsOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, Integer> map = this.internalGetEntityCounts();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            private Map<String, Integer> getMutableEntityCountsMap() {
                return this.internalGetMutableEntityCounts();
            }
            
            public static Chunk parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, data);
            }
            
            public static Chunk parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Chunk parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, data);
            }
            
            public static Chunk parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Chunk parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, data);
            }
            
            public static Chunk parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Chunk parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, input);
            }
            
            public static Chunk parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Chunk parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Chunk.DEFAULT_INSTANCE, input);
            }
            
            public static Chunk parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Chunk.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Chunk parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, input);
            }
            
            public static Chunk parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Chunk.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Chunk.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Chunk prototype) {
                return Chunk.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Chunk();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "x_", "z_", "totalEntities_", "entityCounts_", EntityCountsDefaultEntryHolder.defaultEntry };
                        final String info = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u00042";
                        return GeneratedMessageLite.newMessageInfo(Chunk.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Chunk.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Chunk> parser = Chunk.PARSER;
                        if (parser == null) {
                            synchronized (Chunk.class) {
                                parser = Chunk.PARSER;
                                if (parser == null) {
                                    parser = (Chunk.PARSER = new DefaultInstanceBasedParser<Chunk>(Chunk.DEFAULT_INSTANCE));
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
            
            public static Chunk getDefaultInstance() {
                return Chunk.DEFAULT_INSTANCE;
            }
            
            public static Parser<Chunk> parser() {
                return ((GeneratedMessageLite<Chunk, BuilderType>)Chunk.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Chunk defaultInstance = new Chunk();
                GeneratedMessageLite.registerDefaultInstance(Chunk.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            private static final class EntityCountsDefaultEntryHolder
            {
                static final MapEntryLite<String, Integer> defaultEntry;
                
                static {
                    defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.INT32, 0);
                }
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Chunk, Builder> implements ChunkOrBuilder
            {
                private Builder() {
                    super(Chunk.DEFAULT_INSTANCE);
                }
                
                @Override
                public int getX() {
                    return ((Chunk)this.instance).getX();
                }
                
                public Builder setX(final int value) {
                    this.copyOnWrite();
                    ((Chunk)this.instance).setX(value);
                    return this;
                }
                
                public Builder clearX() {
                    this.copyOnWrite();
                    ((Chunk)this.instance).clearX();
                    return this;
                }
                
                @Override
                public int getZ() {
                    return ((Chunk)this.instance).getZ();
                }
                
                public Builder setZ(final int value) {
                    this.copyOnWrite();
                    ((Chunk)this.instance).setZ(value);
                    return this;
                }
                
                public Builder clearZ() {
                    this.copyOnWrite();
                    ((Chunk)this.instance).clearZ();
                    return this;
                }
                
                @Override
                public int getTotalEntities() {
                    return ((Chunk)this.instance).getTotalEntities();
                }
                
                public Builder setTotalEntities(final int value) {
                    this.copyOnWrite();
                    ((Chunk)this.instance).setTotalEntities(value);
                    return this;
                }
                
                public Builder clearTotalEntities() {
                    this.copyOnWrite();
                    ((Chunk)this.instance).clearTotalEntities();
                    return this;
                }
                
                @Override
                public int getEntityCountsCount() {
                    return ((Chunk)this.instance).getEntityCountsMap().size();
                }
                
                @Override
                public boolean containsEntityCounts(final String key) {
                    final Class<?> keyClass = key.getClass();
                    return ((Chunk)this.instance).getEntityCountsMap().containsKey(key);
                }
                
                public Builder clearEntityCounts() {
                    this.copyOnWrite();
                    ((Chunk)this.instance).getMutableEntityCountsMap().clear();
                    return this;
                }
                
                public Builder removeEntityCounts(final String key) {
                    final Class<?> keyClass = key.getClass();
                    this.copyOnWrite();
                    ((Chunk)this.instance).getMutableEntityCountsMap().remove(key);
                    return this;
                }
                
                @Deprecated
                @Override
                public Map<String, Integer> getEntityCounts() {
                    return this.getEntityCountsMap();
                }
                
                @Override
                public Map<String, Integer> getEntityCountsMap() {
                    return Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)((Chunk)this.instance).getEntityCountsMap());
                }
                
                @Override
                public int getEntityCountsOrDefault(final String key, final int defaultValue) {
                    final Class<?> keyClass = key.getClass();
                    final Map<String, Integer> map = ((Chunk)this.instance).getEntityCountsMap();
                    return map.containsKey(key) ? map.get(key) : defaultValue;
                }
                
                @Override
                public int getEntityCountsOrThrow(final String key) {
                    final Class<?> keyClass = key.getClass();
                    final Map<String, Integer> map = ((Chunk)this.instance).getEntityCountsMap();
                    if (!map.containsKey(key)) {
                        throw new IllegalArgumentException();
                    }
                    return map.get(key);
                }
                
                public Builder putEntityCounts(final String key, final int value) {
                    final Class<?> keyClass = key.getClass();
                    this.copyOnWrite();
                    ((Chunk)this.instance).getMutableEntityCountsMap().put(key, value);
                    return this;
                }
                
                public Builder putAllEntityCounts(final Map<String, Integer> values) {
                    this.copyOnWrite();
                    ((Chunk)this.instance).getMutableEntityCountsMap().putAll(values);
                    return this;
                }
            }
        }
        
        private static final class EntityCountsDefaultEntryHolder
        {
            static final MapEntryLite<String, Integer> defaultEntry;
            
            static {
                defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.INT32, 0);
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<WorldStatistics, Builder> implements WorldStatisticsOrBuilder
        {
            private Builder() {
                super(WorldStatistics.DEFAULT_INSTANCE);
            }
            
            @Override
            public int getTotalEntities() {
                return ((WorldStatistics)this.instance).getTotalEntities();
            }
            
            public Builder setTotalEntities(final int value) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).setTotalEntities(value);
                return this;
            }
            
            public Builder clearTotalEntities() {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).clearTotalEntities();
                return this;
            }
            
            @Override
            public int getEntityCountsCount() {
                return ((WorldStatistics)this.instance).getEntityCountsMap().size();
            }
            
            @Override
            public boolean containsEntityCounts(final String key) {
                final Class<?> keyClass = key.getClass();
                return ((WorldStatistics)this.instance).getEntityCountsMap().containsKey(key);
            }
            
            public Builder clearEntityCounts() {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).getMutableEntityCountsMap().clear();
                return this;
            }
            
            public Builder removeEntityCounts(final String key) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((WorldStatistics)this.instance).getMutableEntityCountsMap().remove(key);
                return this;
            }
            
            @Deprecated
            @Override
            public Map<String, Integer> getEntityCounts() {
                return this.getEntityCountsMap();
            }
            
            @Override
            public Map<String, Integer> getEntityCountsMap() {
                return Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)((WorldStatistics)this.instance).getEntityCountsMap());
            }
            
            @Override
            public int getEntityCountsOrDefault(final String key, final int defaultValue) {
                final Class<?> keyClass = key.getClass();
                final Map<String, Integer> map = ((WorldStatistics)this.instance).getEntityCountsMap();
                return map.containsKey(key) ? map.get(key) : defaultValue;
            }
            
            @Override
            public int getEntityCountsOrThrow(final String key) {
                final Class<?> keyClass = key.getClass();
                final Map<String, Integer> map = ((WorldStatistics)this.instance).getEntityCountsMap();
                if (!map.containsKey(key)) {
                    throw new IllegalArgumentException();
                }
                return map.get(key);
            }
            
            public Builder putEntityCounts(final String key, final int value) {
                final Class<?> keyClass = key.getClass();
                this.copyOnWrite();
                ((WorldStatistics)this.instance).getMutableEntityCountsMap().put(key, value);
                return this;
            }
            
            public Builder putAllEntityCounts(final Map<String, Integer> values) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).getMutableEntityCountsMap().putAll(values);
                return this;
            }
            
            @Override
            public List<World> getWorldsList() {
                return Collections.unmodifiableList((List<? extends World>)((WorldStatistics)this.instance).getWorldsList());
            }
            
            @Override
            public int getWorldsCount() {
                return ((WorldStatistics)this.instance).getWorldsCount();
            }
            
            @Override
            public World getWorlds(final int index) {
                return ((WorldStatistics)this.instance).getWorlds(index);
            }
            
            public Builder setWorlds(final int index, final World value) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).setWorlds(index, value);
                return this;
            }
            
            public Builder setWorlds(final int index, final World.Builder builderForValue) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).setWorlds(index, ((GeneratedMessageLite.Builder<World, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addWorlds(final World value) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).addWorlds(value);
                return this;
            }
            
            public Builder addWorlds(final int index, final World value) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).addWorlds(index, value);
                return this;
            }
            
            public Builder addWorlds(final World.Builder builderForValue) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).addWorlds(((GeneratedMessageLite.Builder<World, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addWorlds(final int index, final World.Builder builderForValue) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).addWorlds(index, ((GeneratedMessageLite.Builder<World, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder addAllWorlds(final Iterable<? extends World> values) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).addAllWorlds(values);
                return this;
            }
            
            public Builder clearWorlds() {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).clearWorlds();
                return this;
            }
            
            public Builder removeWorlds(final int index) {
                this.copyOnWrite();
                ((WorldStatistics)this.instance).removeWorlds(index);
                return this;
            }
        }
        
        public interface ChunkOrBuilder extends MessageLiteOrBuilder
        {
            int getX();
            
            int getZ();
            
            int getTotalEntities();
            
            int getEntityCountsCount();
            
            boolean containsEntityCounts(final String p0);
            
            @Deprecated
            Map<String, Integer> getEntityCounts();
            
            Map<String, Integer> getEntityCountsMap();
            
            int getEntityCountsOrDefault(final String p0, final int p1);
            
            int getEntityCountsOrThrow(final String p0);
        }
        
        public interface RegionOrBuilder extends MessageLiteOrBuilder
        {
            int getTotalEntities();
            
            List<Chunk> getChunksList();
            
            Chunk getChunks(final int p0);
            
            int getChunksCount();
        }
        
        public interface WorldOrBuilder extends MessageLiteOrBuilder
        {
            String getName();
            
            ByteString getNameBytes();
            
            int getTotalEntities();
            
            List<Region> getRegionsList();
            
            Region getRegions(final int p0);
            
            int getRegionsCount();
        }
    }
    
    public static final class WindowStatistics extends GeneratedMessageLite<WindowStatistics, Builder> implements WindowStatisticsOrBuilder
    {
        public static final int TICKS_FIELD_NUMBER = 1;
        private int ticks_;
        public static final int CPU_PROCESS_FIELD_NUMBER = 2;
        private double cpuProcess_;
        public static final int CPU_SYSTEM_FIELD_NUMBER = 3;
        private double cpuSystem_;
        public static final int TPS_FIELD_NUMBER = 4;
        private double tps_;
        public static final int MSPT_MEDIAN_FIELD_NUMBER = 5;
        private double msptMedian_;
        public static final int MSPT_MAX_FIELD_NUMBER = 6;
        private double msptMax_;
        public static final int PLAYERS_FIELD_NUMBER = 7;
        private int players_;
        public static final int ENTITIES_FIELD_NUMBER = 8;
        private int entities_;
        public static final int TILE_ENTITIES_FIELD_NUMBER = 9;
        private int tileEntities_;
        public static final int CHUNKS_FIELD_NUMBER = 10;
        private int chunks_;
        public static final int START_TIME_FIELD_NUMBER = 11;
        private long startTime_;
        public static final int END_TIME_FIELD_NUMBER = 12;
        private long endTime_;
        public static final int DURATION_FIELD_NUMBER = 13;
        private int duration_;
        private static final WindowStatistics DEFAULT_INSTANCE;
        private static volatile Parser<WindowStatistics> PARSER;
        
        private WindowStatistics() {
        }
        
        @Override
        public int getTicks() {
            return this.ticks_;
        }
        
        private void setTicks(final int value) {
            this.ticks_ = value;
        }
        
        private void clearTicks() {
            this.ticks_ = 0;
        }
        
        @Override
        public double getCpuProcess() {
            return this.cpuProcess_;
        }
        
        private void setCpuProcess(final double value) {
            this.cpuProcess_ = value;
        }
        
        private void clearCpuProcess() {
            this.cpuProcess_ = 0.0;
        }
        
        @Override
        public double getCpuSystem() {
            return this.cpuSystem_;
        }
        
        private void setCpuSystem(final double value) {
            this.cpuSystem_ = value;
        }
        
        private void clearCpuSystem() {
            this.cpuSystem_ = 0.0;
        }
        
        @Override
        public double getTps() {
            return this.tps_;
        }
        
        private void setTps(final double value) {
            this.tps_ = value;
        }
        
        private void clearTps() {
            this.tps_ = 0.0;
        }
        
        @Override
        public double getMsptMedian() {
            return this.msptMedian_;
        }
        
        private void setMsptMedian(final double value) {
            this.msptMedian_ = value;
        }
        
        private void clearMsptMedian() {
            this.msptMedian_ = 0.0;
        }
        
        @Override
        public double getMsptMax() {
            return this.msptMax_;
        }
        
        private void setMsptMax(final double value) {
            this.msptMax_ = value;
        }
        
        private void clearMsptMax() {
            this.msptMax_ = 0.0;
        }
        
        @Override
        public int getPlayers() {
            return this.players_;
        }
        
        private void setPlayers(final int value) {
            this.players_ = value;
        }
        
        private void clearPlayers() {
            this.players_ = 0;
        }
        
        @Override
        public int getEntities() {
            return this.entities_;
        }
        
        private void setEntities(final int value) {
            this.entities_ = value;
        }
        
        private void clearEntities() {
            this.entities_ = 0;
        }
        
        @Override
        public int getTileEntities() {
            return this.tileEntities_;
        }
        
        private void setTileEntities(final int value) {
            this.tileEntities_ = value;
        }
        
        private void clearTileEntities() {
            this.tileEntities_ = 0;
        }
        
        @Override
        public int getChunks() {
            return this.chunks_;
        }
        
        private void setChunks(final int value) {
            this.chunks_ = value;
        }
        
        private void clearChunks() {
            this.chunks_ = 0;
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
        public int getDuration() {
            return this.duration_;
        }
        
        private void setDuration(final int value) {
            this.duration_ = value;
        }
        
        private void clearDuration() {
            this.duration_ = 0;
        }
        
        public static WindowStatistics parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static WindowStatistics parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static WindowStatistics parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static WindowStatistics parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static WindowStatistics parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static WindowStatistics parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static WindowStatistics parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static WindowStatistics parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static WindowStatistics parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(WindowStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static WindowStatistics parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(WindowStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static WindowStatistics parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static WindowStatistics parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(WindowStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)WindowStatistics.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final WindowStatistics prototype) {
            return WindowStatistics.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new WindowStatistics();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "ticks_", "cpuProcess_", "cpuSystem_", "tps_", "msptMedian_", "msptMax_", "players_", "entities_", "tileEntities_", "chunks_", "startTime_", "endTime_", "duration_" };
                    final String info = "\u0000\r\u0000\u0000\u0001\r\r\u0000\u0000\u0000\u0001\u0004\u0002\u0000\u0003\u0000\u0004\u0000\u0005\u0000\u0006\u0000\u0007\u0004\b\u0004\t\u0004\n\u0004\u000b\u0002\f\u0002\r\u0004";
                    return GeneratedMessageLite.newMessageInfo(WindowStatistics.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return WindowStatistics.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<WindowStatistics> parser = WindowStatistics.PARSER;
                    if (parser == null) {
                        synchronized (WindowStatistics.class) {
                            parser = WindowStatistics.PARSER;
                            if (parser == null) {
                                parser = (WindowStatistics.PARSER = new DefaultInstanceBasedParser<WindowStatistics>(WindowStatistics.DEFAULT_INSTANCE));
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
        
        public static WindowStatistics getDefaultInstance() {
            return WindowStatistics.DEFAULT_INSTANCE;
        }
        
        public static Parser<WindowStatistics> parser() {
            return ((GeneratedMessageLite<WindowStatistics, BuilderType>)WindowStatistics.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final WindowStatistics defaultInstance = new WindowStatistics();
            GeneratedMessageLite.registerDefaultInstance(WindowStatistics.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<WindowStatistics, Builder> implements WindowStatisticsOrBuilder
        {
            private Builder() {
                super(WindowStatistics.DEFAULT_INSTANCE);
            }
            
            @Override
            public int getTicks() {
                return ((WindowStatistics)this.instance).getTicks();
            }
            
            public Builder setTicks(final int value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setTicks(value);
                return this;
            }
            
            public Builder clearTicks() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearTicks();
                return this;
            }
            
            @Override
            public double getCpuProcess() {
                return ((WindowStatistics)this.instance).getCpuProcess();
            }
            
            public Builder setCpuProcess(final double value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setCpuProcess(value);
                return this;
            }
            
            public Builder clearCpuProcess() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearCpuProcess();
                return this;
            }
            
            @Override
            public double getCpuSystem() {
                return ((WindowStatistics)this.instance).getCpuSystem();
            }
            
            public Builder setCpuSystem(final double value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setCpuSystem(value);
                return this;
            }
            
            public Builder clearCpuSystem() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearCpuSystem();
                return this;
            }
            
            @Override
            public double getTps() {
                return ((WindowStatistics)this.instance).getTps();
            }
            
            public Builder setTps(final double value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setTps(value);
                return this;
            }
            
            public Builder clearTps() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearTps();
                return this;
            }
            
            @Override
            public double getMsptMedian() {
                return ((WindowStatistics)this.instance).getMsptMedian();
            }
            
            public Builder setMsptMedian(final double value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setMsptMedian(value);
                return this;
            }
            
            public Builder clearMsptMedian() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearMsptMedian();
                return this;
            }
            
            @Override
            public double getMsptMax() {
                return ((WindowStatistics)this.instance).getMsptMax();
            }
            
            public Builder setMsptMax(final double value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setMsptMax(value);
                return this;
            }
            
            public Builder clearMsptMax() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearMsptMax();
                return this;
            }
            
            @Override
            public int getPlayers() {
                return ((WindowStatistics)this.instance).getPlayers();
            }
            
            public Builder setPlayers(final int value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setPlayers(value);
                return this;
            }
            
            public Builder clearPlayers() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearPlayers();
                return this;
            }
            
            @Override
            public int getEntities() {
                return ((WindowStatistics)this.instance).getEntities();
            }
            
            public Builder setEntities(final int value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setEntities(value);
                return this;
            }
            
            public Builder clearEntities() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearEntities();
                return this;
            }
            
            @Override
            public int getTileEntities() {
                return ((WindowStatistics)this.instance).getTileEntities();
            }
            
            public Builder setTileEntities(final int value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setTileEntities(value);
                return this;
            }
            
            public Builder clearTileEntities() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearTileEntities();
                return this;
            }
            
            @Override
            public int getChunks() {
                return ((WindowStatistics)this.instance).getChunks();
            }
            
            public Builder setChunks(final int value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setChunks(value);
                return this;
            }
            
            public Builder clearChunks() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearChunks();
                return this;
            }
            
            @Override
            public long getStartTime() {
                return ((WindowStatistics)this.instance).getStartTime();
            }
            
            public Builder setStartTime(final long value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setStartTime(value);
                return this;
            }
            
            public Builder clearStartTime() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearStartTime();
                return this;
            }
            
            @Override
            public long getEndTime() {
                return ((WindowStatistics)this.instance).getEndTime();
            }
            
            public Builder setEndTime(final long value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setEndTime(value);
                return this;
            }
            
            public Builder clearEndTime() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearEndTime();
                return this;
            }
            
            @Override
            public int getDuration() {
                return ((WindowStatistics)this.instance).getDuration();
            }
            
            public Builder setDuration(final int value) {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).setDuration(value);
                return this;
            }
            
            public Builder clearDuration() {
                this.copyOnWrite();
                ((WindowStatistics)this.instance).clearDuration();
                return this;
            }
        }
    }
    
    public static final class RollingAverageValues extends GeneratedMessageLite<RollingAverageValues, Builder> implements RollingAverageValuesOrBuilder
    {
        public static final int MEAN_FIELD_NUMBER = 1;
        private double mean_;
        public static final int MAX_FIELD_NUMBER = 2;
        private double max_;
        public static final int MIN_FIELD_NUMBER = 3;
        private double min_;
        public static final int MEDIAN_FIELD_NUMBER = 4;
        private double median_;
        public static final int PERCENTILE95_FIELD_NUMBER = 5;
        private double percentile95_;
        private static final RollingAverageValues DEFAULT_INSTANCE;
        private static volatile Parser<RollingAverageValues> PARSER;
        
        private RollingAverageValues() {
        }
        
        @Override
        public double getMean() {
            return this.mean_;
        }
        
        private void setMean(final double value) {
            this.mean_ = value;
        }
        
        private void clearMean() {
            this.mean_ = 0.0;
        }
        
        @Override
        public double getMax() {
            return this.max_;
        }
        
        private void setMax(final double value) {
            this.max_ = value;
        }
        
        private void clearMax() {
            this.max_ = 0.0;
        }
        
        @Override
        public double getMin() {
            return this.min_;
        }
        
        private void setMin(final double value) {
            this.min_ = value;
        }
        
        private void clearMin() {
            this.min_ = 0.0;
        }
        
        @Override
        public double getMedian() {
            return this.median_;
        }
        
        private void setMedian(final double value) {
            this.median_ = value;
        }
        
        private void clearMedian() {
            this.median_ = 0.0;
        }
        
        @Override
        public double getPercentile95() {
            return this.percentile95_;
        }
        
        private void setPercentile95(final double value) {
            this.percentile95_ = value;
        }
        
        private void clearPercentile95() {
            this.percentile95_ = 0.0;
        }
        
        public static RollingAverageValues parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, data);
        }
        
        public static RollingAverageValues parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static RollingAverageValues parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, data);
        }
        
        public static RollingAverageValues parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static RollingAverageValues parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, data);
        }
        
        public static RollingAverageValues parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static RollingAverageValues parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, input);
        }
        
        public static RollingAverageValues parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static RollingAverageValues parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(RollingAverageValues.DEFAULT_INSTANCE, input);
        }
        
        public static RollingAverageValues parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(RollingAverageValues.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static RollingAverageValues parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, input);
        }
        
        public static RollingAverageValues parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(RollingAverageValues.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)RollingAverageValues.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final RollingAverageValues prototype) {
            return RollingAverageValues.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new RollingAverageValues();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "mean_", "max_", "min_", "median_", "percentile95_" };
                    final String info = "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0000\u0002\u0000\u0003\u0000\u0004\u0000\u0005\u0000";
                    return GeneratedMessageLite.newMessageInfo(RollingAverageValues.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return RollingAverageValues.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<RollingAverageValues> parser = RollingAverageValues.PARSER;
                    if (parser == null) {
                        synchronized (RollingAverageValues.class) {
                            parser = RollingAverageValues.PARSER;
                            if (parser == null) {
                                parser = (RollingAverageValues.PARSER = new DefaultInstanceBasedParser<RollingAverageValues>(RollingAverageValues.DEFAULT_INSTANCE));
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
        
        public static RollingAverageValues getDefaultInstance() {
            return RollingAverageValues.DEFAULT_INSTANCE;
        }
        
        public static Parser<RollingAverageValues> parser() {
            return ((GeneratedMessageLite<RollingAverageValues, BuilderType>)RollingAverageValues.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final RollingAverageValues defaultInstance = new RollingAverageValues();
            GeneratedMessageLite.registerDefaultInstance(RollingAverageValues.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<RollingAverageValues, Builder> implements RollingAverageValuesOrBuilder
        {
            private Builder() {
                super(RollingAverageValues.DEFAULT_INSTANCE);
            }
            
            @Override
            public double getMean() {
                return ((RollingAverageValues)this.instance).getMean();
            }
            
            public Builder setMean(final double value) {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).setMean(value);
                return this;
            }
            
            public Builder clearMean() {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).clearMean();
                return this;
            }
            
            @Override
            public double getMax() {
                return ((RollingAverageValues)this.instance).getMax();
            }
            
            public Builder setMax(final double value) {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).setMax(value);
                return this;
            }
            
            public Builder clearMax() {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).clearMax();
                return this;
            }
            
            @Override
            public double getMin() {
                return ((RollingAverageValues)this.instance).getMin();
            }
            
            public Builder setMin(final double value) {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).setMin(value);
                return this;
            }
            
            public Builder clearMin() {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).clearMin();
                return this;
            }
            
            @Override
            public double getMedian() {
                return ((RollingAverageValues)this.instance).getMedian();
            }
            
            public Builder setMedian(final double value) {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).setMedian(value);
                return this;
            }
            
            public Builder clearMedian() {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).clearMedian();
                return this;
            }
            
            @Override
            public double getPercentile95() {
                return ((RollingAverageValues)this.instance).getPercentile95();
            }
            
            public Builder setPercentile95(final double value) {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).setPercentile95(value);
                return this;
            }
            
            public Builder clearPercentile95() {
                this.copyOnWrite();
                ((RollingAverageValues)this.instance).clearPercentile95();
                return this;
            }
        }
    }
    
    public static final class CommandSenderMetadata extends GeneratedMessageLite<CommandSenderMetadata, Builder> implements CommandSenderMetadataOrBuilder
    {
        public static final int TYPE_FIELD_NUMBER = 1;
        private int type_;
        public static final int NAME_FIELD_NUMBER = 2;
        private String name_;
        public static final int UNIQUE_ID_FIELD_NUMBER = 3;
        private String uniqueId_;
        private static final CommandSenderMetadata DEFAULT_INSTANCE;
        private static volatile Parser<CommandSenderMetadata> PARSER;
        
        private CommandSenderMetadata() {
            this.name_ = "";
            this.uniqueId_ = "";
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
        public String getUniqueId() {
            return this.uniqueId_;
        }
        
        @Override
        public ByteString getUniqueIdBytes() {
            return ByteString.copyFromUtf8(this.uniqueId_);
        }
        
        private void setUniqueId(final String value) {
            final Class<?> valueClass = value.getClass();
            this.uniqueId_ = value;
        }
        
        private void clearUniqueId() {
            this.uniqueId_ = getDefaultInstance().getUniqueId();
        }
        
        private void setUniqueIdBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.uniqueId_ = value.toStringUtf8();
        }
        
        public static CommandSenderMetadata parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static CommandSenderMetadata parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static CommandSenderMetadata parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static CommandSenderMetadata parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static CommandSenderMetadata parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, data);
        }
        
        public static CommandSenderMetadata parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static CommandSenderMetadata parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static CommandSenderMetadata parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static CommandSenderMetadata parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(CommandSenderMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static CommandSenderMetadata parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(CommandSenderMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static CommandSenderMetadata parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, input);
        }
        
        public static CommandSenderMetadata parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(CommandSenderMetadata.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)CommandSenderMetadata.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final CommandSenderMetadata prototype) {
            return CommandSenderMetadata.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new CommandSenderMetadata();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "type_", "name_", "uniqueId_" };
                    final String info = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\u0208\u0003\u0208";
                    return GeneratedMessageLite.newMessageInfo(CommandSenderMetadata.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return CommandSenderMetadata.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<CommandSenderMetadata> parser = CommandSenderMetadata.PARSER;
                    if (parser == null) {
                        synchronized (CommandSenderMetadata.class) {
                            parser = CommandSenderMetadata.PARSER;
                            if (parser == null) {
                                parser = (CommandSenderMetadata.PARSER = new DefaultInstanceBasedParser<CommandSenderMetadata>(CommandSenderMetadata.DEFAULT_INSTANCE));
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
        
        public static CommandSenderMetadata getDefaultInstance() {
            return CommandSenderMetadata.DEFAULT_INSTANCE;
        }
        
        public static Parser<CommandSenderMetadata> parser() {
            return ((GeneratedMessageLite<CommandSenderMetadata, BuilderType>)CommandSenderMetadata.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final CommandSenderMetadata defaultInstance = new CommandSenderMetadata();
            GeneratedMessageLite.registerDefaultInstance(CommandSenderMetadata.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public enum Type implements Internal.EnumLite
        {
            OTHER(0), 
            PLAYER(1), 
            UNRECOGNIZED(-1);
            
            public static final int OTHER_VALUE = 0;
            public static final int PLAYER_VALUE = 1;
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
                        return Type.OTHER;
                    }
                    case 1: {
                        return Type.PLAYER;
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
        
        public static final class Builder extends GeneratedMessageLite.Builder<CommandSenderMetadata, Builder> implements CommandSenderMetadataOrBuilder
        {
            private Builder() {
                super(CommandSenderMetadata.DEFAULT_INSTANCE);
            }
            
            @Override
            public int getTypeValue() {
                return ((CommandSenderMetadata)this.instance).getTypeValue();
            }
            
            public Builder setTypeValue(final int value) {
                this.copyOnWrite();
                ((CommandSenderMetadata)this.instance).setTypeValue(value);
                return this;
            }
            
            @Override
            public Type getType() {
                return ((CommandSenderMetadata)this.instance).getType();
            }
            
            public Builder setType(final Type value) {
                this.copyOnWrite();
                ((CommandSenderMetadata)this.instance).setType(value);
                return this;
            }
            
            public Builder clearType() {
                this.copyOnWrite();
                ((CommandSenderMetadata)this.instance).clearType();
                return this;
            }
            
            @Override
            public String getName() {
                return ((CommandSenderMetadata)this.instance).getName();
            }
            
            @Override
            public ByteString getNameBytes() {
                return ((CommandSenderMetadata)this.instance).getNameBytes();
            }
            
            public Builder setName(final String value) {
                this.copyOnWrite();
                ((CommandSenderMetadata)this.instance).setName(value);
                return this;
            }
            
            public Builder clearName() {
                this.copyOnWrite();
                ((CommandSenderMetadata)this.instance).clearName();
                return this;
            }
            
            public Builder setNameBytes(final ByteString value) {
                this.copyOnWrite();
                ((CommandSenderMetadata)this.instance).setNameBytes(value);
                return this;
            }
            
            @Override
            public String getUniqueId() {
                return ((CommandSenderMetadata)this.instance).getUniqueId();
            }
            
            @Override
            public ByteString getUniqueIdBytes() {
                return ((CommandSenderMetadata)this.instance).getUniqueIdBytes();
            }
            
            public Builder setUniqueId(final String value) {
                this.copyOnWrite();
                ((CommandSenderMetadata)this.instance).setUniqueId(value);
                return this;
            }
            
            public Builder clearUniqueId() {
                this.copyOnWrite();
                ((CommandSenderMetadata)this.instance).clearUniqueId();
                return this;
            }
            
            public Builder setUniqueIdBytes(final ByteString value) {
                this.copyOnWrite();
                ((CommandSenderMetadata)this.instance).setUniqueIdBytes(value);
                return this;
            }
        }
    }
    
    public interface CommandSenderMetadataOrBuilder extends MessageLiteOrBuilder
    {
        int getTypeValue();
        
        CommandSenderMetadata.Type getType();
        
        String getName();
        
        ByteString getNameBytes();
        
        String getUniqueId();
        
        ByteString getUniqueIdBytes();
    }
    
    public interface RollingAverageValuesOrBuilder extends MessageLiteOrBuilder
    {
        double getMean();
        
        double getMax();
        
        double getMin();
        
        double getMedian();
        
        double getPercentile95();
    }
    
    public interface WindowStatisticsOrBuilder extends MessageLiteOrBuilder
    {
        int getTicks();
        
        double getCpuProcess();
        
        double getCpuSystem();
        
        double getTps();
        
        double getMsptMedian();
        
        double getMsptMax();
        
        int getPlayers();
        
        int getEntities();
        
        int getTileEntities();
        
        int getChunks();
        
        long getStartTime();
        
        long getEndTime();
        
        int getDuration();
    }
    
    public interface WorldStatisticsOrBuilder extends MessageLiteOrBuilder
    {
        int getTotalEntities();
        
        int getEntityCountsCount();
        
        boolean containsEntityCounts(final String p0);
        
        @Deprecated
        Map<String, Integer> getEntityCounts();
        
        Map<String, Integer> getEntityCountsMap();
        
        int getEntityCountsOrDefault(final String p0, final int p1);
        
        int getEntityCountsOrThrow(final String p0);
        
        List<WorldStatistics.World> getWorldsList();
        
        WorldStatistics.World getWorlds(final int p0);
        
        int getWorldsCount();
    }
    
    public interface PlatformStatisticsOrBuilder extends MessageLiteOrBuilder
    {
        boolean hasMemory();
        
        PlatformStatistics.Memory getMemory();
        
        int getGcCount();
        
        boolean containsGc(final String p0);
        
        @Deprecated
        Map<String, PlatformStatistics.Gc> getGc();
        
        Map<String, PlatformStatistics.Gc> getGcMap();
        
        PlatformStatistics.Gc getGcOrDefault(final String p0, final PlatformStatistics.Gc p1);
        
        PlatformStatistics.Gc getGcOrThrow(final String p0);
        
        long getUptime();
        
        boolean hasTps();
        
        PlatformStatistics.Tps getTps();
        
        boolean hasMspt();
        
        PlatformStatistics.Mspt getMspt();
        
        boolean hasPing();
        
        PlatformStatistics.Ping getPing();
        
        long getPlayerCount();
        
        boolean hasWorld();
        
        WorldStatistics getWorld();
    }
    
    public interface SystemStatisticsOrBuilder extends MessageLiteOrBuilder
    {
        boolean hasCpu();
        
        SystemStatistics.Cpu getCpu();
        
        boolean hasMemory();
        
        SystemStatistics.Memory getMemory();
        
        int getGcCount();
        
        boolean containsGc(final String p0);
        
        @Deprecated
        Map<String, SystemStatistics.Gc> getGc();
        
        Map<String, SystemStatistics.Gc> getGcMap();
        
        SystemStatistics.Gc getGcOrDefault(final String p0, final SystemStatistics.Gc p1);
        
        SystemStatistics.Gc getGcOrThrow(final String p0);
        
        boolean hasDisk();
        
        SystemStatistics.Disk getDisk();
        
        boolean hasOs();
        
        SystemStatistics.Os getOs();
        
        boolean hasJava();
        
        SystemStatistics.Java getJava();
        
        long getUptime();
        
        int getNetCount();
        
        boolean containsNet(final String p0);
        
        @Deprecated
        Map<String, SystemStatistics.NetInterface> getNet();
        
        Map<String, SystemStatistics.NetInterface> getNetMap();
        
        SystemStatistics.NetInterface getNetOrDefault(final String p0, final SystemStatistics.NetInterface p1);
        
        SystemStatistics.NetInterface getNetOrThrow(final String p0);
    }
    
    public interface PlatformMetadataOrBuilder extends MessageLiteOrBuilder
    {
        int getTypeValue();
        
        PlatformMetadata.Type getType();
        
        String getName();
        
        ByteString getNameBytes();
        
        String getVersion();
        
        ByteString getVersionBytes();
        
        String getMinecraftVersion();
        
        ByteString getMinecraftVersionBytes();
        
        int getSparkVersion();
    }
}
