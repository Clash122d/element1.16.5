// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.proto;

import me.lucko.spark.lib.protobuf.MessageLiteOrBuilder;
import me.lucko.spark.lib.protobuf.Internal;
import me.lucko.spark.lib.protobuf.AbstractMessageLite;
import me.lucko.spark.lib.protobuf.MessageLite;
import me.lucko.spark.lib.protobuf.CodedInputStream;
import java.io.IOException;
import java.io.InputStream;
import me.lucko.spark.lib.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;
import me.lucko.spark.lib.protobuf.Parser;
import me.lucko.spark.lib.protobuf.ByteString;
import me.lucko.spark.lib.protobuf.GeneratedMessageLite;
import me.lucko.spark.lib.protobuf.ExtensionRegistryLite;

public final class SparkWebSocketProtos
{
    private SparkWebSocketProtos() {
    }
    
    public static void registerAllExtensions(final ExtensionRegistryLite registry) {
    }
    
    public static final class RawPacket extends GeneratedMessageLite<RawPacket, Builder> implements RawPacketOrBuilder
    {
        public static final int VERSION_FIELD_NUMBER = 1;
        private int version_;
        public static final int PUBLIC_KEY_FIELD_NUMBER = 2;
        private ByteString publicKey_;
        public static final int SIGNATURE_FIELD_NUMBER = 3;
        private ByteString signature_;
        public static final int MESSAGE_FIELD_NUMBER = 4;
        private ByteString message_;
        private static final RawPacket DEFAULT_INSTANCE;
        private static volatile Parser<RawPacket> PARSER;
        
        private RawPacket() {
            this.publicKey_ = ByteString.EMPTY;
            this.signature_ = ByteString.EMPTY;
            this.message_ = ByteString.EMPTY;
        }
        
        @Override
        public int getVersion() {
            return this.version_;
        }
        
        private void setVersion(final int value) {
            this.version_ = value;
        }
        
        private void clearVersion() {
            this.version_ = 0;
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
        
        @Override
        public ByteString getSignature() {
            return this.signature_;
        }
        
        private void setSignature(final ByteString value) {
            final Class<?> valueClass = value.getClass();
            this.signature_ = value;
        }
        
        private void clearSignature() {
            this.signature_ = getDefaultInstance().getSignature();
        }
        
        @Override
        public ByteString getMessage() {
            return this.message_;
        }
        
        private void setMessage(final ByteString value) {
            final Class<?> valueClass = value.getClass();
            this.message_ = value;
        }
        
        private void clearMessage() {
            this.message_ = getDefaultInstance().getMessage();
        }
        
        public static RawPacket parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, data);
        }
        
        public static RawPacket parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static RawPacket parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, data);
        }
        
        public static RawPacket parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static RawPacket parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, data);
        }
        
        public static RawPacket parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static RawPacket parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, input);
        }
        
        public static RawPacket parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static RawPacket parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(RawPacket.DEFAULT_INSTANCE, input);
        }
        
        public static RawPacket parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(RawPacket.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static RawPacket parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, input);
        }
        
        public static RawPacket parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(RawPacket.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)RawPacket.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final RawPacket prototype) {
            return RawPacket.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new RawPacket();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "version_", "publicKey_", "signature_", "message_" };
                    final String info = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\n\u0003\n\u0004\n";
                    return GeneratedMessageLite.newMessageInfo(RawPacket.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return RawPacket.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<RawPacket> parser = RawPacket.PARSER;
                    if (parser == null) {
                        synchronized (RawPacket.class) {
                            parser = RawPacket.PARSER;
                            if (parser == null) {
                                parser = (RawPacket.PARSER = new DefaultInstanceBasedParser<RawPacket>(RawPacket.DEFAULT_INSTANCE));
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
        
        public static RawPacket getDefaultInstance() {
            return RawPacket.DEFAULT_INSTANCE;
        }
        
        public static Parser<RawPacket> parser() {
            return ((GeneratedMessageLite<RawPacket, BuilderType>)RawPacket.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final RawPacket defaultInstance = new RawPacket();
            GeneratedMessageLite.registerDefaultInstance(RawPacket.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<RawPacket, Builder> implements RawPacketOrBuilder
        {
            private Builder() {
                super(RawPacket.DEFAULT_INSTANCE);
            }
            
            @Override
            public int getVersion() {
                return ((RawPacket)this.instance).getVersion();
            }
            
            public Builder setVersion(final int value) {
                this.copyOnWrite();
                ((RawPacket)this.instance).setVersion(value);
                return this;
            }
            
            public Builder clearVersion() {
                this.copyOnWrite();
                ((RawPacket)this.instance).clearVersion();
                return this;
            }
            
            @Override
            public ByteString getPublicKey() {
                return ((RawPacket)this.instance).getPublicKey();
            }
            
            public Builder setPublicKey(final ByteString value) {
                this.copyOnWrite();
                ((RawPacket)this.instance).setPublicKey(value);
                return this;
            }
            
            public Builder clearPublicKey() {
                this.copyOnWrite();
                ((RawPacket)this.instance).clearPublicKey();
                return this;
            }
            
            @Override
            public ByteString getSignature() {
                return ((RawPacket)this.instance).getSignature();
            }
            
            public Builder setSignature(final ByteString value) {
                this.copyOnWrite();
                ((RawPacket)this.instance).setSignature(value);
                return this;
            }
            
            public Builder clearSignature() {
                this.copyOnWrite();
                ((RawPacket)this.instance).clearSignature();
                return this;
            }
            
            @Override
            public ByteString getMessage() {
                return ((RawPacket)this.instance).getMessage();
            }
            
            public Builder setMessage(final ByteString value) {
                this.copyOnWrite();
                ((RawPacket)this.instance).setMessage(value);
                return this;
            }
            
            public Builder clearMessage() {
                this.copyOnWrite();
                ((RawPacket)this.instance).clearMessage();
                return this;
            }
        }
    }
    
    public static final class PacketWrapper extends GeneratedMessageLite<PacketWrapper, Builder> implements PacketWrapperOrBuilder
    {
        private int packetCase_;
        private Object packet_;
        public static final int SERVER_PONG_FIELD_NUMBER = 1;
        public static final int SERVER_CONNECT_RESPONSE_FIELD_NUMBER = 2;
        public static final int SERVER_UPDATE_SAMPLER_FIELD_NUMBER = 3;
        public static final int SERVER_UPDATE_STATISTICS_FIELD_NUMBER = 4;
        public static final int CLIENT_PING_FIELD_NUMBER = 10;
        public static final int CLIENT_CONNECT_FIELD_NUMBER = 11;
        private static final PacketWrapper DEFAULT_INSTANCE;
        private static volatile Parser<PacketWrapper> PARSER;
        
        private PacketWrapper() {
            this.packetCase_ = 0;
        }
        
        @Override
        public PacketCase getPacketCase() {
            return PacketCase.forNumber(this.packetCase_);
        }
        
        private void clearPacket() {
            this.packetCase_ = 0;
            this.packet_ = null;
        }
        
        @Override
        public boolean hasServerPong() {
            return this.packetCase_ == 1;
        }
        
        @Override
        public ServerPong getServerPong() {
            if (this.packetCase_ == 1) {
                return (ServerPong)this.packet_;
            }
            return ServerPong.getDefaultInstance();
        }
        
        private void setServerPong(final ServerPong value) {
            value.getClass();
            this.packet_ = value;
            this.packetCase_ = 1;
        }
        
        private void mergeServerPong(final ServerPong value) {
            value.getClass();
            if (this.packetCase_ == 1 && this.packet_ != ServerPong.getDefaultInstance()) {
                this.packet_ = ((GeneratedMessageLite.Builder<Object, BuilderType>)ServerPong.newBuilder((ServerPong)this.packet_).mergeFrom(value)).buildPartial();
            }
            else {
                this.packet_ = value;
            }
            this.packetCase_ = 1;
        }
        
        private void clearServerPong() {
            if (this.packetCase_ == 1) {
                this.packetCase_ = 0;
                this.packet_ = null;
            }
        }
        
        @Override
        public boolean hasServerConnectResponse() {
            return this.packetCase_ == 2;
        }
        
        @Override
        public ServerConnectResponse getServerConnectResponse() {
            if (this.packetCase_ == 2) {
                return (ServerConnectResponse)this.packet_;
            }
            return ServerConnectResponse.getDefaultInstance();
        }
        
        private void setServerConnectResponse(final ServerConnectResponse value) {
            value.getClass();
            this.packet_ = value;
            this.packetCase_ = 2;
        }
        
        private void mergeServerConnectResponse(final ServerConnectResponse value) {
            value.getClass();
            if (this.packetCase_ == 2 && this.packet_ != ServerConnectResponse.getDefaultInstance()) {
                this.packet_ = ((GeneratedMessageLite.Builder<Object, BuilderType>)ServerConnectResponse.newBuilder((ServerConnectResponse)this.packet_).mergeFrom(value)).buildPartial();
            }
            else {
                this.packet_ = value;
            }
            this.packetCase_ = 2;
        }
        
        private void clearServerConnectResponse() {
            if (this.packetCase_ == 2) {
                this.packetCase_ = 0;
                this.packet_ = null;
            }
        }
        
        @Override
        public boolean hasServerUpdateSampler() {
            return this.packetCase_ == 3;
        }
        
        @Override
        public ServerUpdateSamplerData getServerUpdateSampler() {
            if (this.packetCase_ == 3) {
                return (ServerUpdateSamplerData)this.packet_;
            }
            return ServerUpdateSamplerData.getDefaultInstance();
        }
        
        private void setServerUpdateSampler(final ServerUpdateSamplerData value) {
            value.getClass();
            this.packet_ = value;
            this.packetCase_ = 3;
        }
        
        private void mergeServerUpdateSampler(final ServerUpdateSamplerData value) {
            value.getClass();
            if (this.packetCase_ == 3 && this.packet_ != ServerUpdateSamplerData.getDefaultInstance()) {
                this.packet_ = ((GeneratedMessageLite.Builder<Object, BuilderType>)ServerUpdateSamplerData.newBuilder((ServerUpdateSamplerData)this.packet_).mergeFrom(value)).buildPartial();
            }
            else {
                this.packet_ = value;
            }
            this.packetCase_ = 3;
        }
        
        private void clearServerUpdateSampler() {
            if (this.packetCase_ == 3) {
                this.packetCase_ = 0;
                this.packet_ = null;
            }
        }
        
        @Override
        public boolean hasServerUpdateStatistics() {
            return this.packetCase_ == 4;
        }
        
        @Override
        public ServerUpdateStatistics getServerUpdateStatistics() {
            if (this.packetCase_ == 4) {
                return (ServerUpdateStatistics)this.packet_;
            }
            return ServerUpdateStatistics.getDefaultInstance();
        }
        
        private void setServerUpdateStatistics(final ServerUpdateStatistics value) {
            value.getClass();
            this.packet_ = value;
            this.packetCase_ = 4;
        }
        
        private void mergeServerUpdateStatistics(final ServerUpdateStatistics value) {
            value.getClass();
            if (this.packetCase_ == 4 && this.packet_ != ServerUpdateStatistics.getDefaultInstance()) {
                this.packet_ = ((GeneratedMessageLite.Builder<Object, BuilderType>)ServerUpdateStatistics.newBuilder((ServerUpdateStatistics)this.packet_).mergeFrom(value)).buildPartial();
            }
            else {
                this.packet_ = value;
            }
            this.packetCase_ = 4;
        }
        
        private void clearServerUpdateStatistics() {
            if (this.packetCase_ == 4) {
                this.packetCase_ = 0;
                this.packet_ = null;
            }
        }
        
        @Override
        public boolean hasClientPing() {
            return this.packetCase_ == 10;
        }
        
        @Override
        public ClientPing getClientPing() {
            if (this.packetCase_ == 10) {
                return (ClientPing)this.packet_;
            }
            return ClientPing.getDefaultInstance();
        }
        
        private void setClientPing(final ClientPing value) {
            value.getClass();
            this.packet_ = value;
            this.packetCase_ = 10;
        }
        
        private void mergeClientPing(final ClientPing value) {
            value.getClass();
            if (this.packetCase_ == 10 && this.packet_ != ClientPing.getDefaultInstance()) {
                this.packet_ = ((GeneratedMessageLite.Builder<Object, BuilderType>)ClientPing.newBuilder((ClientPing)this.packet_).mergeFrom(value)).buildPartial();
            }
            else {
                this.packet_ = value;
            }
            this.packetCase_ = 10;
        }
        
        private void clearClientPing() {
            if (this.packetCase_ == 10) {
                this.packetCase_ = 0;
                this.packet_ = null;
            }
        }
        
        @Override
        public boolean hasClientConnect() {
            return this.packetCase_ == 11;
        }
        
        @Override
        public ClientConnect getClientConnect() {
            if (this.packetCase_ == 11) {
                return (ClientConnect)this.packet_;
            }
            return ClientConnect.getDefaultInstance();
        }
        
        private void setClientConnect(final ClientConnect value) {
            value.getClass();
            this.packet_ = value;
            this.packetCase_ = 11;
        }
        
        private void mergeClientConnect(final ClientConnect value) {
            value.getClass();
            if (this.packetCase_ == 11 && this.packet_ != ClientConnect.getDefaultInstance()) {
                this.packet_ = ((GeneratedMessageLite.Builder<Object, BuilderType>)ClientConnect.newBuilder((ClientConnect)this.packet_).mergeFrom(value)).buildPartial();
            }
            else {
                this.packet_ = value;
            }
            this.packetCase_ = 11;
        }
        
        private void clearClientConnect() {
            if (this.packetCase_ == 11) {
                this.packetCase_ = 0;
                this.packet_ = null;
            }
        }
        
        public static PacketWrapper parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, data);
        }
        
        public static PacketWrapper parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static PacketWrapper parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, data);
        }
        
        public static PacketWrapper parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static PacketWrapper parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, data);
        }
        
        public static PacketWrapper parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static PacketWrapper parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, input);
        }
        
        public static PacketWrapper parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static PacketWrapper parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(PacketWrapper.DEFAULT_INSTANCE, input);
        }
        
        public static PacketWrapper parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(PacketWrapper.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static PacketWrapper parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, input);
        }
        
        public static PacketWrapper parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(PacketWrapper.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)PacketWrapper.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final PacketWrapper prototype) {
            return PacketWrapper.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new PacketWrapper();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "packet_", "packetCase_", ServerPong.class, ServerConnectResponse.class, ServerUpdateSamplerData.class, ServerUpdateStatistics.class, ClientPing.class, ClientConnect.class };
                    final String info = "\u0000\u0006\u0001\u0000\u0001\u000b\u0006\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\n<\u0000\u000b<\u0000";
                    return GeneratedMessageLite.newMessageInfo(PacketWrapper.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return PacketWrapper.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<PacketWrapper> parser = PacketWrapper.PARSER;
                    if (parser == null) {
                        synchronized (PacketWrapper.class) {
                            parser = PacketWrapper.PARSER;
                            if (parser == null) {
                                parser = (PacketWrapper.PARSER = new DefaultInstanceBasedParser<PacketWrapper>(PacketWrapper.DEFAULT_INSTANCE));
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
        
        public static PacketWrapper getDefaultInstance() {
            return PacketWrapper.DEFAULT_INSTANCE;
        }
        
        public static Parser<PacketWrapper> parser() {
            return ((GeneratedMessageLite<PacketWrapper, BuilderType>)PacketWrapper.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final PacketWrapper defaultInstance = new PacketWrapper();
            GeneratedMessageLite.registerDefaultInstance(PacketWrapper.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public enum PacketCase
        {
            SERVER_PONG(1), 
            SERVER_CONNECT_RESPONSE(2), 
            SERVER_UPDATE_SAMPLER(3), 
            SERVER_UPDATE_STATISTICS(4), 
            CLIENT_PING(10), 
            CLIENT_CONNECT(11), 
            PACKET_NOT_SET(0);
            
            private final int value;
            
            private PacketCase(final int value) {
                this.value = value;
            }
            
            @Deprecated
            public static PacketCase valueOf(final int value) {
                return forNumber(value);
            }
            
            public static PacketCase forNumber(final int value) {
                switch (value) {
                    case 1: {
                        return PacketCase.SERVER_PONG;
                    }
                    case 2: {
                        return PacketCase.SERVER_CONNECT_RESPONSE;
                    }
                    case 3: {
                        return PacketCase.SERVER_UPDATE_SAMPLER;
                    }
                    case 4: {
                        return PacketCase.SERVER_UPDATE_STATISTICS;
                    }
                    case 10: {
                        return PacketCase.CLIENT_PING;
                    }
                    case 11: {
                        return PacketCase.CLIENT_CONNECT;
                    }
                    case 0: {
                        return PacketCase.PACKET_NOT_SET;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            public int getNumber() {
                return this.value;
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<PacketWrapper, Builder> implements PacketWrapperOrBuilder
        {
            private Builder() {
                super(PacketWrapper.DEFAULT_INSTANCE);
            }
            
            @Override
            public PacketCase getPacketCase() {
                return ((PacketWrapper)this.instance).getPacketCase();
            }
            
            public Builder clearPacket() {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).clearPacket();
                return this;
            }
            
            @Override
            public boolean hasServerPong() {
                return ((PacketWrapper)this.instance).hasServerPong();
            }
            
            @Override
            public ServerPong getServerPong() {
                return ((PacketWrapper)this.instance).getServerPong();
            }
            
            public Builder setServerPong(final ServerPong value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setServerPong(value);
                return this;
            }
            
            public Builder setServerPong(final ServerPong.Builder builderForValue) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setServerPong(((GeneratedMessageLite.Builder<ServerPong, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeServerPong(final ServerPong value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).mergeServerPong(value);
                return this;
            }
            
            public Builder clearServerPong() {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).clearServerPong();
                return this;
            }
            
            @Override
            public boolean hasServerConnectResponse() {
                return ((PacketWrapper)this.instance).hasServerConnectResponse();
            }
            
            @Override
            public ServerConnectResponse getServerConnectResponse() {
                return ((PacketWrapper)this.instance).getServerConnectResponse();
            }
            
            public Builder setServerConnectResponse(final ServerConnectResponse value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setServerConnectResponse(value);
                return this;
            }
            
            public Builder setServerConnectResponse(final ServerConnectResponse.Builder builderForValue) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setServerConnectResponse(((GeneratedMessageLite.Builder<ServerConnectResponse, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeServerConnectResponse(final ServerConnectResponse value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).mergeServerConnectResponse(value);
                return this;
            }
            
            public Builder clearServerConnectResponse() {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).clearServerConnectResponse();
                return this;
            }
            
            @Override
            public boolean hasServerUpdateSampler() {
                return ((PacketWrapper)this.instance).hasServerUpdateSampler();
            }
            
            @Override
            public ServerUpdateSamplerData getServerUpdateSampler() {
                return ((PacketWrapper)this.instance).getServerUpdateSampler();
            }
            
            public Builder setServerUpdateSampler(final ServerUpdateSamplerData value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setServerUpdateSampler(value);
                return this;
            }
            
            public Builder setServerUpdateSampler(final ServerUpdateSamplerData.Builder builderForValue) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setServerUpdateSampler(((GeneratedMessageLite.Builder<ServerUpdateSamplerData, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeServerUpdateSampler(final ServerUpdateSamplerData value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).mergeServerUpdateSampler(value);
                return this;
            }
            
            public Builder clearServerUpdateSampler() {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).clearServerUpdateSampler();
                return this;
            }
            
            @Override
            public boolean hasServerUpdateStatistics() {
                return ((PacketWrapper)this.instance).hasServerUpdateStatistics();
            }
            
            @Override
            public ServerUpdateStatistics getServerUpdateStatistics() {
                return ((PacketWrapper)this.instance).getServerUpdateStatistics();
            }
            
            public Builder setServerUpdateStatistics(final ServerUpdateStatistics value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setServerUpdateStatistics(value);
                return this;
            }
            
            public Builder setServerUpdateStatistics(final ServerUpdateStatistics.Builder builderForValue) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setServerUpdateStatistics(((GeneratedMessageLite.Builder<ServerUpdateStatistics, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeServerUpdateStatistics(final ServerUpdateStatistics value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).mergeServerUpdateStatistics(value);
                return this;
            }
            
            public Builder clearServerUpdateStatistics() {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).clearServerUpdateStatistics();
                return this;
            }
            
            @Override
            public boolean hasClientPing() {
                return ((PacketWrapper)this.instance).hasClientPing();
            }
            
            @Override
            public ClientPing getClientPing() {
                return ((PacketWrapper)this.instance).getClientPing();
            }
            
            public Builder setClientPing(final ClientPing value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setClientPing(value);
                return this;
            }
            
            public Builder setClientPing(final ClientPing.Builder builderForValue) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setClientPing(((GeneratedMessageLite.Builder<ClientPing, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeClientPing(final ClientPing value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).mergeClientPing(value);
                return this;
            }
            
            public Builder clearClientPing() {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).clearClientPing();
                return this;
            }
            
            @Override
            public boolean hasClientConnect() {
                return ((PacketWrapper)this.instance).hasClientConnect();
            }
            
            @Override
            public ClientConnect getClientConnect() {
                return ((PacketWrapper)this.instance).getClientConnect();
            }
            
            public Builder setClientConnect(final ClientConnect value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setClientConnect(value);
                return this;
            }
            
            public Builder setClientConnect(final ClientConnect.Builder builderForValue) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).setClientConnect(((GeneratedMessageLite.Builder<ClientConnect, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeClientConnect(final ClientConnect value) {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).mergeClientConnect(value);
                return this;
            }
            
            public Builder clearClientConnect() {
                this.copyOnWrite();
                ((PacketWrapper)this.instance).clearClientConnect();
                return this;
            }
        }
    }
    
    public static final class ServerPong extends GeneratedMessageLite<ServerPong, Builder> implements ServerPongOrBuilder
    {
        public static final int OK_FIELD_NUMBER = 1;
        private boolean ok_;
        public static final int DATA_FIELD_NUMBER = 2;
        private int data_;
        private static final ServerPong DEFAULT_INSTANCE;
        private static volatile Parser<ServerPong> PARSER;
        
        private ServerPong() {
        }
        
        @Override
        public boolean getOk() {
            return this.ok_;
        }
        
        private void setOk(final boolean value) {
            this.ok_ = value;
        }
        
        private void clearOk() {
            this.ok_ = false;
        }
        
        @Override
        public int getData() {
            return this.data_;
        }
        
        private void setData(final int value) {
            this.data_ = value;
        }
        
        private void clearData() {
            this.data_ = 0;
        }
        
        public static ServerPong parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, data);
        }
        
        public static ServerPong parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerPong parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, data);
        }
        
        public static ServerPong parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerPong parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, data);
        }
        
        public static ServerPong parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerPong parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, input);
        }
        
        public static ServerPong parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ServerPong parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ServerPong.DEFAULT_INSTANCE, input);
        }
        
        public static ServerPong parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ServerPong.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ServerPong parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, input);
        }
        
        public static ServerPong parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerPong.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)ServerPong.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final ServerPong prototype) {
            return ServerPong.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new ServerPong();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "ok_", "data_" };
                    final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0004";
                    return GeneratedMessageLite.newMessageInfo(ServerPong.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return ServerPong.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<ServerPong> parser = ServerPong.PARSER;
                    if (parser == null) {
                        synchronized (ServerPong.class) {
                            parser = ServerPong.PARSER;
                            if (parser == null) {
                                parser = (ServerPong.PARSER = new DefaultInstanceBasedParser<ServerPong>(ServerPong.DEFAULT_INSTANCE));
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
        
        public static ServerPong getDefaultInstance() {
            return ServerPong.DEFAULT_INSTANCE;
        }
        
        public static Parser<ServerPong> parser() {
            return ((GeneratedMessageLite<ServerPong, BuilderType>)ServerPong.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final ServerPong defaultInstance = new ServerPong();
            GeneratedMessageLite.registerDefaultInstance(ServerPong.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<ServerPong, Builder> implements ServerPongOrBuilder
        {
            private Builder() {
                super(ServerPong.DEFAULT_INSTANCE);
            }
            
            @Override
            public boolean getOk() {
                return ((ServerPong)this.instance).getOk();
            }
            
            public Builder setOk(final boolean value) {
                this.copyOnWrite();
                ((ServerPong)this.instance).setOk(value);
                return this;
            }
            
            public Builder clearOk() {
                this.copyOnWrite();
                ((ServerPong)this.instance).clearOk();
                return this;
            }
            
            @Override
            public int getData() {
                return ((ServerPong)this.instance).getData();
            }
            
            public Builder setData(final int value) {
                this.copyOnWrite();
                ((ServerPong)this.instance).setData(value);
                return this;
            }
            
            public Builder clearData() {
                this.copyOnWrite();
                ((ServerPong)this.instance).clearData();
                return this;
            }
        }
    }
    
    public static final class ServerConnectResponse extends GeneratedMessageLite<ServerConnectResponse, Builder> implements ServerConnectResponseOrBuilder
    {
        public static final int CLIENT_ID_FIELD_NUMBER = 1;
        private String clientId_;
        public static final int STATE_FIELD_NUMBER = 2;
        private int state_;
        public static final int SETTINGS_FIELD_NUMBER = 3;
        private Settings settings_;
        public static final int LAST_PAYLOAD_ID_FIELD_NUMBER = 4;
        private String lastPayloadId_;
        private static final ServerConnectResponse DEFAULT_INSTANCE;
        private static volatile Parser<ServerConnectResponse> PARSER;
        
        private ServerConnectResponse() {
            this.clientId_ = "";
            this.lastPayloadId_ = "";
        }
        
        @Override
        public String getClientId() {
            return this.clientId_;
        }
        
        @Override
        public ByteString getClientIdBytes() {
            return ByteString.copyFromUtf8(this.clientId_);
        }
        
        private void setClientId(final String value) {
            final Class<?> valueClass = value.getClass();
            this.clientId_ = value;
        }
        
        private void clearClientId() {
            this.clientId_ = getDefaultInstance().getClientId();
        }
        
        private void setClientIdBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.clientId_ = value.toStringUtf8();
        }
        
        @Override
        public int getStateValue() {
            return this.state_;
        }
        
        @Override
        public State getState() {
            final State result = State.forNumber(this.state_);
            return (result == null) ? State.UNRECOGNIZED : result;
        }
        
        private void setStateValue(final int value) {
            this.state_ = value;
        }
        
        private void setState(final State value) {
            this.state_ = value.getNumber();
        }
        
        private void clearState() {
            this.state_ = 0;
        }
        
        @Override
        public boolean hasSettings() {
            return this.settings_ != null;
        }
        
        @Override
        public Settings getSettings() {
            return (this.settings_ == null) ? Settings.getDefaultInstance() : this.settings_;
        }
        
        private void setSettings(final Settings value) {
            value.getClass();
            this.settings_ = value;
        }
        
        private void mergeSettings(final Settings value) {
            value.getClass();
            if (this.settings_ != null && this.settings_ != Settings.getDefaultInstance()) {
                this.settings_ = ((GeneratedMessageLite.Builder<Settings, BuilderType>)Settings.newBuilder(this.settings_).mergeFrom(value)).buildPartial();
            }
            else {
                this.settings_ = value;
            }
        }
        
        private void clearSettings() {
            this.settings_ = null;
        }
        
        @Override
        public String getLastPayloadId() {
            return this.lastPayloadId_;
        }
        
        @Override
        public ByteString getLastPayloadIdBytes() {
            return ByteString.copyFromUtf8(this.lastPayloadId_);
        }
        
        private void setLastPayloadId(final String value) {
            final Class<?> valueClass = value.getClass();
            this.lastPayloadId_ = value;
        }
        
        private void clearLastPayloadId() {
            this.lastPayloadId_ = getDefaultInstance().getLastPayloadId();
        }
        
        private void setLastPayloadIdBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.lastPayloadId_ = value.toStringUtf8();
        }
        
        public static ServerConnectResponse parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, data);
        }
        
        public static ServerConnectResponse parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerConnectResponse parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, data);
        }
        
        public static ServerConnectResponse parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerConnectResponse parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, data);
        }
        
        public static ServerConnectResponse parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerConnectResponse parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, input);
        }
        
        public static ServerConnectResponse parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ServerConnectResponse parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ServerConnectResponse.DEFAULT_INSTANCE, input);
        }
        
        public static ServerConnectResponse parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ServerConnectResponse.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ServerConnectResponse parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, input);
        }
        
        public static ServerConnectResponse parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerConnectResponse.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)ServerConnectResponse.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final ServerConnectResponse prototype) {
            return ServerConnectResponse.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new ServerConnectResponse();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "clientId_", "state_", "settings_", "lastPayloadId_" };
                    final String info = "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0208\u0002\f\u0003\t\u0004\u0208";
                    return GeneratedMessageLite.newMessageInfo(ServerConnectResponse.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return ServerConnectResponse.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<ServerConnectResponse> parser = ServerConnectResponse.PARSER;
                    if (parser == null) {
                        synchronized (ServerConnectResponse.class) {
                            parser = ServerConnectResponse.PARSER;
                            if (parser == null) {
                                parser = (ServerConnectResponse.PARSER = new DefaultInstanceBasedParser<ServerConnectResponse>(ServerConnectResponse.DEFAULT_INSTANCE));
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
        
        public static ServerConnectResponse getDefaultInstance() {
            return ServerConnectResponse.DEFAULT_INSTANCE;
        }
        
        public static Parser<ServerConnectResponse> parser() {
            return ((GeneratedMessageLite<ServerConnectResponse, BuilderType>)ServerConnectResponse.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final ServerConnectResponse defaultInstance = new ServerConnectResponse();
            GeneratedMessageLite.registerDefaultInstance(ServerConnectResponse.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public enum State implements Internal.EnumLite
        {
            ACCEPTED(0), 
            UNTRUSTED(1), 
            REJECTED(2), 
            UNRECOGNIZED(-1);
            
            public static final int ACCEPTED_VALUE = 0;
            public static final int UNTRUSTED_VALUE = 1;
            public static final int REJECTED_VALUE = 2;
            private static final Internal.EnumLiteMap<State> internalValueMap;
            private final int value;
            
            @Override
            public final int getNumber() {
                if (this == State.UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }
            
            @Deprecated
            public static State valueOf(final int value) {
                return forNumber(value);
            }
            
            public static State forNumber(final int value) {
                switch (value) {
                    case 0: {
                        return State.ACCEPTED;
                    }
                    case 1: {
                        return State.UNTRUSTED;
                    }
                    case 2: {
                        return State.REJECTED;
                    }
                    default: {
                        return null;
                    }
                }
            }
            
            public static Internal.EnumLiteMap<State> internalGetValueMap() {
                return State.internalValueMap;
            }
            
            public static Internal.EnumVerifier internalGetVerifier() {
                return StateVerifier.INSTANCE;
            }
            
            private State(final int value) {
                this.value = value;
            }
            
            static {
                internalValueMap = new Internal.EnumLiteMap<State>() {
                    @Override
                    public State findValueByNumber(final int number) {
                        return State.forNumber(number);
                    }
                };
            }
            
            private static final class StateVerifier implements Internal.EnumVerifier
            {
                static final Internal.EnumVerifier INSTANCE;
                
                @Override
                public boolean isInRange(final int number) {
                    return State.forNumber(number) != null;
                }
                
                static {
                    INSTANCE = new StateVerifier();
                }
            }
        }
        
        public static final class Settings extends GeneratedMessageLite<Settings, Builder> implements SettingsOrBuilder
        {
            public static final int STATISTICS_INTERVAL_FIELD_NUMBER = 1;
            private int statisticsInterval_;
            public static final int SAMPLER_INTERVAL_FIELD_NUMBER = 2;
            private int samplerInterval_;
            private static final Settings DEFAULT_INSTANCE;
            private static volatile Parser<Settings> PARSER;
            
            private Settings() {
            }
            
            @Override
            public int getStatisticsInterval() {
                return this.statisticsInterval_;
            }
            
            private void setStatisticsInterval(final int value) {
                this.statisticsInterval_ = value;
            }
            
            private void clearStatisticsInterval() {
                this.statisticsInterval_ = 0;
            }
            
            @Override
            public int getSamplerInterval() {
                return this.samplerInterval_;
            }
            
            private void setSamplerInterval(final int value) {
                this.samplerInterval_ = value;
            }
            
            private void clearSamplerInterval() {
                this.samplerInterval_ = 0;
            }
            
            public static Settings parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, data);
            }
            
            public static Settings parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Settings parseFrom(final ByteString data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, data);
            }
            
            public static Settings parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Settings parseFrom(final byte[] data) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, data);
            }
            
            public static Settings parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, data, extensionRegistry);
            }
            
            public static Settings parseFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, input);
            }
            
            public static Settings parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Settings parseDelimitedFrom(final InputStream input) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Settings.DEFAULT_INSTANCE, input);
            }
            
            public static Settings parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseDelimitedFrom(Settings.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Settings parseFrom(final CodedInputStream input) throws IOException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, input);
            }
            
            public static Settings parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
                return GeneratedMessageLite.parseFrom(Settings.DEFAULT_INSTANCE, input, extensionRegistry);
            }
            
            public static Builder newBuilder() {
                return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)Settings.DEFAULT_INSTANCE).createBuilder();
            }
            
            public static Builder newBuilder(final Settings prototype) {
                return Settings.DEFAULT_INSTANCE.createBuilder(prototype);
            }
            
            @Override
            protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
                switch (method) {
                    case NEW_MUTABLE_INSTANCE: {
                        return new Settings();
                    }
                    case NEW_BUILDER: {
                        return new Builder();
                    }
                    case BUILD_MESSAGE_INFO: {
                        final Object[] objects = { "statisticsInterval_", "samplerInterval_" };
                        final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\u0004";
                        return GeneratedMessageLite.newMessageInfo(Settings.DEFAULT_INSTANCE, info, objects);
                    }
                    case GET_DEFAULT_INSTANCE: {
                        return Settings.DEFAULT_INSTANCE;
                    }
                    case GET_PARSER: {
                        Parser<Settings> parser = Settings.PARSER;
                        if (parser == null) {
                            synchronized (Settings.class) {
                                parser = Settings.PARSER;
                                if (parser == null) {
                                    parser = (Settings.PARSER = new DefaultInstanceBasedParser<Settings>(Settings.DEFAULT_INSTANCE));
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
            
            public static Settings getDefaultInstance() {
                return Settings.DEFAULT_INSTANCE;
            }
            
            public static Parser<Settings> parser() {
                return ((GeneratedMessageLite<Settings, BuilderType>)Settings.DEFAULT_INSTANCE).getParserForType();
            }
            
            static {
                final Settings defaultInstance = new Settings();
                GeneratedMessageLite.registerDefaultInstance(Settings.class, DEFAULT_INSTANCE = defaultInstance);
            }
            
            public static final class Builder extends GeneratedMessageLite.Builder<Settings, Builder> implements SettingsOrBuilder
            {
                private Builder() {
                    super(Settings.DEFAULT_INSTANCE);
                }
                
                @Override
                public int getStatisticsInterval() {
                    return ((Settings)this.instance).getStatisticsInterval();
                }
                
                public Builder setStatisticsInterval(final int value) {
                    this.copyOnWrite();
                    ((Settings)this.instance).setStatisticsInterval(value);
                    return this;
                }
                
                public Builder clearStatisticsInterval() {
                    this.copyOnWrite();
                    ((Settings)this.instance).clearStatisticsInterval();
                    return this;
                }
                
                @Override
                public int getSamplerInterval() {
                    return ((Settings)this.instance).getSamplerInterval();
                }
                
                public Builder setSamplerInterval(final int value) {
                    this.copyOnWrite();
                    ((Settings)this.instance).setSamplerInterval(value);
                    return this;
                }
                
                public Builder clearSamplerInterval() {
                    this.copyOnWrite();
                    ((Settings)this.instance).clearSamplerInterval();
                    return this;
                }
            }
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<ServerConnectResponse, Builder> implements ServerConnectResponseOrBuilder
        {
            private Builder() {
                super(ServerConnectResponse.DEFAULT_INSTANCE);
            }
            
            @Override
            public String getClientId() {
                return ((ServerConnectResponse)this.instance).getClientId();
            }
            
            @Override
            public ByteString getClientIdBytes() {
                return ((ServerConnectResponse)this.instance).getClientIdBytes();
            }
            
            public Builder setClientId(final String value) {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).setClientId(value);
                return this;
            }
            
            public Builder clearClientId() {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).clearClientId();
                return this;
            }
            
            public Builder setClientIdBytes(final ByteString value) {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).setClientIdBytes(value);
                return this;
            }
            
            @Override
            public int getStateValue() {
                return ((ServerConnectResponse)this.instance).getStateValue();
            }
            
            public Builder setStateValue(final int value) {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).setStateValue(value);
                return this;
            }
            
            @Override
            public State getState() {
                return ((ServerConnectResponse)this.instance).getState();
            }
            
            public Builder setState(final State value) {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).setState(value);
                return this;
            }
            
            public Builder clearState() {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).clearState();
                return this;
            }
            
            @Override
            public boolean hasSettings() {
                return ((ServerConnectResponse)this.instance).hasSettings();
            }
            
            @Override
            public Settings getSettings() {
                return ((ServerConnectResponse)this.instance).getSettings();
            }
            
            public Builder setSettings(final Settings value) {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).setSettings(value);
                return this;
            }
            
            public Builder setSettings(final Settings.Builder builderForValue) {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).setSettings(((GeneratedMessageLite.Builder<Settings, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeSettings(final Settings value) {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).mergeSettings(value);
                return this;
            }
            
            public Builder clearSettings() {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).clearSettings();
                return this;
            }
            
            @Override
            public String getLastPayloadId() {
                return ((ServerConnectResponse)this.instance).getLastPayloadId();
            }
            
            @Override
            public ByteString getLastPayloadIdBytes() {
                return ((ServerConnectResponse)this.instance).getLastPayloadIdBytes();
            }
            
            public Builder setLastPayloadId(final String value) {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).setLastPayloadId(value);
                return this;
            }
            
            public Builder clearLastPayloadId() {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).clearLastPayloadId();
                return this;
            }
            
            public Builder setLastPayloadIdBytes(final ByteString value) {
                this.copyOnWrite();
                ((ServerConnectResponse)this.instance).setLastPayloadIdBytes(value);
                return this;
            }
        }
        
        public interface SettingsOrBuilder extends MessageLiteOrBuilder
        {
            int getStatisticsInterval();
            
            int getSamplerInterval();
        }
    }
    
    public static final class ServerUpdateSamplerData extends GeneratedMessageLite<ServerUpdateSamplerData, Builder> implements ServerUpdateSamplerDataOrBuilder
    {
        public static final int PAYLOAD_ID_FIELD_NUMBER = 1;
        private String payloadId_;
        private static final ServerUpdateSamplerData DEFAULT_INSTANCE;
        private static volatile Parser<ServerUpdateSamplerData> PARSER;
        
        private ServerUpdateSamplerData() {
            this.payloadId_ = "";
        }
        
        @Override
        public String getPayloadId() {
            return this.payloadId_;
        }
        
        @Override
        public ByteString getPayloadIdBytes() {
            return ByteString.copyFromUtf8(this.payloadId_);
        }
        
        private void setPayloadId(final String value) {
            final Class<?> valueClass = value.getClass();
            this.payloadId_ = value;
        }
        
        private void clearPayloadId() {
            this.payloadId_ = getDefaultInstance().getPayloadId();
        }
        
        private void setPayloadIdBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.payloadId_ = value.toStringUtf8();
        }
        
        public static ServerUpdateSamplerData parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, data);
        }
        
        public static ServerUpdateSamplerData parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerUpdateSamplerData parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, data);
        }
        
        public static ServerUpdateSamplerData parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerUpdateSamplerData parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, data);
        }
        
        public static ServerUpdateSamplerData parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerUpdateSamplerData parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, input);
        }
        
        public static ServerUpdateSamplerData parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ServerUpdateSamplerData parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, input);
        }
        
        public static ServerUpdateSamplerData parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ServerUpdateSamplerData parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, input);
        }
        
        public static ServerUpdateSamplerData parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerUpdateSamplerData.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)ServerUpdateSamplerData.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final ServerUpdateSamplerData prototype) {
            return ServerUpdateSamplerData.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new ServerUpdateSamplerData();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "payloadId_" };
                    final String info = "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0208";
                    return GeneratedMessageLite.newMessageInfo(ServerUpdateSamplerData.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return ServerUpdateSamplerData.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<ServerUpdateSamplerData> parser = ServerUpdateSamplerData.PARSER;
                    if (parser == null) {
                        synchronized (ServerUpdateSamplerData.class) {
                            parser = ServerUpdateSamplerData.PARSER;
                            if (parser == null) {
                                parser = (ServerUpdateSamplerData.PARSER = new DefaultInstanceBasedParser<ServerUpdateSamplerData>(ServerUpdateSamplerData.DEFAULT_INSTANCE));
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
        
        public static ServerUpdateSamplerData getDefaultInstance() {
            return ServerUpdateSamplerData.DEFAULT_INSTANCE;
        }
        
        public static Parser<ServerUpdateSamplerData> parser() {
            return ((GeneratedMessageLite<ServerUpdateSamplerData, BuilderType>)ServerUpdateSamplerData.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final ServerUpdateSamplerData defaultInstance = new ServerUpdateSamplerData();
            GeneratedMessageLite.registerDefaultInstance(ServerUpdateSamplerData.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<ServerUpdateSamplerData, Builder> implements ServerUpdateSamplerDataOrBuilder
        {
            private Builder() {
                super(ServerUpdateSamplerData.DEFAULT_INSTANCE);
            }
            
            @Override
            public String getPayloadId() {
                return ((ServerUpdateSamplerData)this.instance).getPayloadId();
            }
            
            @Override
            public ByteString getPayloadIdBytes() {
                return ((ServerUpdateSamplerData)this.instance).getPayloadIdBytes();
            }
            
            public Builder setPayloadId(final String value) {
                this.copyOnWrite();
                ((ServerUpdateSamplerData)this.instance).setPayloadId(value);
                return this;
            }
            
            public Builder clearPayloadId() {
                this.copyOnWrite();
                ((ServerUpdateSamplerData)this.instance).clearPayloadId();
                return this;
            }
            
            public Builder setPayloadIdBytes(final ByteString value) {
                this.copyOnWrite();
                ((ServerUpdateSamplerData)this.instance).setPayloadIdBytes(value);
                return this;
            }
        }
    }
    
    public static final class ServerUpdateStatistics extends GeneratedMessageLite<ServerUpdateStatistics, Builder> implements ServerUpdateStatisticsOrBuilder
    {
        public static final int PLATFORM_FIELD_NUMBER = 1;
        private SparkProtos.PlatformStatistics platform_;
        public static final int SYSTEM_FIELD_NUMBER = 2;
        private SparkProtos.SystemStatistics system_;
        private static final ServerUpdateStatistics DEFAULT_INSTANCE;
        private static volatile Parser<ServerUpdateStatistics> PARSER;
        
        private ServerUpdateStatistics() {
        }
        
        @Override
        public boolean hasPlatform() {
            return this.platform_ != null;
        }
        
        @Override
        public SparkProtos.PlatformStatistics getPlatform() {
            return (this.platform_ == null) ? SparkProtos.PlatformStatistics.getDefaultInstance() : this.platform_;
        }
        
        private void setPlatform(final SparkProtos.PlatformStatistics value) {
            value.getClass();
            this.platform_ = value;
        }
        
        private void mergePlatform(final SparkProtos.PlatformStatistics value) {
            value.getClass();
            if (this.platform_ != null && this.platform_ != SparkProtos.PlatformStatistics.getDefaultInstance()) {
                this.platform_ = ((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics, BuilderType>)SparkProtos.PlatformStatistics.newBuilder(this.platform_).mergeFrom(value)).buildPartial();
            }
            else {
                this.platform_ = value;
            }
        }
        
        private void clearPlatform() {
            this.platform_ = null;
        }
        
        @Override
        public boolean hasSystem() {
            return this.system_ != null;
        }
        
        @Override
        public SparkProtos.SystemStatistics getSystem() {
            return (this.system_ == null) ? SparkProtos.SystemStatistics.getDefaultInstance() : this.system_;
        }
        
        private void setSystem(final SparkProtos.SystemStatistics value) {
            value.getClass();
            this.system_ = value;
        }
        
        private void mergeSystem(final SparkProtos.SystemStatistics value) {
            value.getClass();
            if (this.system_ != null && this.system_ != SparkProtos.SystemStatistics.getDefaultInstance()) {
                this.system_ = ((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics, BuilderType>)SparkProtos.SystemStatistics.newBuilder(this.system_).mergeFrom(value)).buildPartial();
            }
            else {
                this.system_ = value;
            }
        }
        
        private void clearSystem() {
            this.system_ = null;
        }
        
        public static ServerUpdateStatistics parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static ServerUpdateStatistics parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerUpdateStatistics parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static ServerUpdateStatistics parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerUpdateStatistics parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, data);
        }
        
        public static ServerUpdateStatistics parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ServerUpdateStatistics parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static ServerUpdateStatistics parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ServerUpdateStatistics parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static ServerUpdateStatistics parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ServerUpdateStatistics parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, input);
        }
        
        public static ServerUpdateStatistics parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ServerUpdateStatistics.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)ServerUpdateStatistics.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final ServerUpdateStatistics prototype) {
            return ServerUpdateStatistics.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new ServerUpdateStatistics();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "platform_", "system_" };
                    final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t";
                    return GeneratedMessageLite.newMessageInfo(ServerUpdateStatistics.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return ServerUpdateStatistics.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<ServerUpdateStatistics> parser = ServerUpdateStatistics.PARSER;
                    if (parser == null) {
                        synchronized (ServerUpdateStatistics.class) {
                            parser = ServerUpdateStatistics.PARSER;
                            if (parser == null) {
                                parser = (ServerUpdateStatistics.PARSER = new DefaultInstanceBasedParser<ServerUpdateStatistics>(ServerUpdateStatistics.DEFAULT_INSTANCE));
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
        
        public static ServerUpdateStatistics getDefaultInstance() {
            return ServerUpdateStatistics.DEFAULT_INSTANCE;
        }
        
        public static Parser<ServerUpdateStatistics> parser() {
            return ((GeneratedMessageLite<ServerUpdateStatistics, BuilderType>)ServerUpdateStatistics.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final ServerUpdateStatistics defaultInstance = new ServerUpdateStatistics();
            GeneratedMessageLite.registerDefaultInstance(ServerUpdateStatistics.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<ServerUpdateStatistics, Builder> implements ServerUpdateStatisticsOrBuilder
        {
            private Builder() {
                super(ServerUpdateStatistics.DEFAULT_INSTANCE);
            }
            
            @Override
            public boolean hasPlatform() {
                return ((ServerUpdateStatistics)this.instance).hasPlatform();
            }
            
            @Override
            public SparkProtos.PlatformStatistics getPlatform() {
                return ((ServerUpdateStatistics)this.instance).getPlatform();
            }
            
            public Builder setPlatform(final SparkProtos.PlatformStatistics value) {
                this.copyOnWrite();
                ((ServerUpdateStatistics)this.instance).setPlatform(value);
                return this;
            }
            
            public Builder setPlatform(final SparkProtos.PlatformStatistics.Builder builderForValue) {
                this.copyOnWrite();
                ((ServerUpdateStatistics)this.instance).setPlatform(((GeneratedMessageLite.Builder<SparkProtos.PlatformStatistics, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergePlatform(final SparkProtos.PlatformStatistics value) {
                this.copyOnWrite();
                ((ServerUpdateStatistics)this.instance).mergePlatform(value);
                return this;
            }
            
            public Builder clearPlatform() {
                this.copyOnWrite();
                ((ServerUpdateStatistics)this.instance).clearPlatform();
                return this;
            }
            
            @Override
            public boolean hasSystem() {
                return ((ServerUpdateStatistics)this.instance).hasSystem();
            }
            
            @Override
            public SparkProtos.SystemStatistics getSystem() {
                return ((ServerUpdateStatistics)this.instance).getSystem();
            }
            
            public Builder setSystem(final SparkProtos.SystemStatistics value) {
                this.copyOnWrite();
                ((ServerUpdateStatistics)this.instance).setSystem(value);
                return this;
            }
            
            public Builder setSystem(final SparkProtos.SystemStatistics.Builder builderForValue) {
                this.copyOnWrite();
                ((ServerUpdateStatistics)this.instance).setSystem(((GeneratedMessageLite.Builder<SparkProtos.SystemStatistics, BuilderType>)builderForValue).build());
                return this;
            }
            
            public Builder mergeSystem(final SparkProtos.SystemStatistics value) {
                this.copyOnWrite();
                ((ServerUpdateStatistics)this.instance).mergeSystem(value);
                return this;
            }
            
            public Builder clearSystem() {
                this.copyOnWrite();
                ((ServerUpdateStatistics)this.instance).clearSystem();
                return this;
            }
        }
    }
    
    public static final class ClientConnect extends GeneratedMessageLite<ClientConnect, Builder> implements ClientConnectOrBuilder
    {
        public static final int CLIENT_ID_FIELD_NUMBER = 1;
        private String clientId_;
        public static final int DESCRIPTION_FIELD_NUMBER = 2;
        private String description_;
        private static final ClientConnect DEFAULT_INSTANCE;
        private static volatile Parser<ClientConnect> PARSER;
        
        private ClientConnect() {
            this.clientId_ = "";
            this.description_ = "";
        }
        
        @Override
        public String getClientId() {
            return this.clientId_;
        }
        
        @Override
        public ByteString getClientIdBytes() {
            return ByteString.copyFromUtf8(this.clientId_);
        }
        
        private void setClientId(final String value) {
            final Class<?> valueClass = value.getClass();
            this.clientId_ = value;
        }
        
        private void clearClientId() {
            this.clientId_ = getDefaultInstance().getClientId();
        }
        
        private void setClientIdBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.clientId_ = value.toStringUtf8();
        }
        
        @Override
        public String getDescription() {
            return this.description_;
        }
        
        @Override
        public ByteString getDescriptionBytes() {
            return ByteString.copyFromUtf8(this.description_);
        }
        
        private void setDescription(final String value) {
            final Class<?> valueClass = value.getClass();
            this.description_ = value;
        }
        
        private void clearDescription() {
            this.description_ = getDefaultInstance().getDescription();
        }
        
        private void setDescriptionBytes(final ByteString value) {
            AbstractMessageLite.checkByteStringIsUtf8(value);
            this.description_ = value.toStringUtf8();
        }
        
        public static ClientConnect parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, data);
        }
        
        public static ClientConnect parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ClientConnect parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, data);
        }
        
        public static ClientConnect parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ClientConnect parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, data);
        }
        
        public static ClientConnect parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ClientConnect parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, input);
        }
        
        public static ClientConnect parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ClientConnect parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ClientConnect.DEFAULT_INSTANCE, input);
        }
        
        public static ClientConnect parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ClientConnect.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ClientConnect parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, input);
        }
        
        public static ClientConnect parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ClientConnect.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)ClientConnect.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final ClientConnect prototype) {
            return ClientConnect.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new ClientConnect();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "clientId_", "description_" };
                    final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0208\u0002\u0208";
                    return GeneratedMessageLite.newMessageInfo(ClientConnect.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return ClientConnect.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<ClientConnect> parser = ClientConnect.PARSER;
                    if (parser == null) {
                        synchronized (ClientConnect.class) {
                            parser = ClientConnect.PARSER;
                            if (parser == null) {
                                parser = (ClientConnect.PARSER = new DefaultInstanceBasedParser<ClientConnect>(ClientConnect.DEFAULT_INSTANCE));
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
        
        public static ClientConnect getDefaultInstance() {
            return ClientConnect.DEFAULT_INSTANCE;
        }
        
        public static Parser<ClientConnect> parser() {
            return ((GeneratedMessageLite<ClientConnect, BuilderType>)ClientConnect.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final ClientConnect defaultInstance = new ClientConnect();
            GeneratedMessageLite.registerDefaultInstance(ClientConnect.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<ClientConnect, Builder> implements ClientConnectOrBuilder
        {
            private Builder() {
                super(ClientConnect.DEFAULT_INSTANCE);
            }
            
            @Override
            public String getClientId() {
                return ((ClientConnect)this.instance).getClientId();
            }
            
            @Override
            public ByteString getClientIdBytes() {
                return ((ClientConnect)this.instance).getClientIdBytes();
            }
            
            public Builder setClientId(final String value) {
                this.copyOnWrite();
                ((ClientConnect)this.instance).setClientId(value);
                return this;
            }
            
            public Builder clearClientId() {
                this.copyOnWrite();
                ((ClientConnect)this.instance).clearClientId();
                return this;
            }
            
            public Builder setClientIdBytes(final ByteString value) {
                this.copyOnWrite();
                ((ClientConnect)this.instance).setClientIdBytes(value);
                return this;
            }
            
            @Override
            public String getDescription() {
                return ((ClientConnect)this.instance).getDescription();
            }
            
            @Override
            public ByteString getDescriptionBytes() {
                return ((ClientConnect)this.instance).getDescriptionBytes();
            }
            
            public Builder setDescription(final String value) {
                this.copyOnWrite();
                ((ClientConnect)this.instance).setDescription(value);
                return this;
            }
            
            public Builder clearDescription() {
                this.copyOnWrite();
                ((ClientConnect)this.instance).clearDescription();
                return this;
            }
            
            public Builder setDescriptionBytes(final ByteString value) {
                this.copyOnWrite();
                ((ClientConnect)this.instance).setDescriptionBytes(value);
                return this;
            }
        }
    }
    
    public static final class ClientPing extends GeneratedMessageLite<ClientPing, Builder> implements ClientPingOrBuilder
    {
        public static final int OK_FIELD_NUMBER = 1;
        private boolean ok_;
        public static final int DATA_FIELD_NUMBER = 2;
        private int data_;
        private static final ClientPing DEFAULT_INSTANCE;
        private static volatile Parser<ClientPing> PARSER;
        
        private ClientPing() {
        }
        
        @Override
        public boolean getOk() {
            return this.ok_;
        }
        
        private void setOk(final boolean value) {
            this.ok_ = value;
        }
        
        private void clearOk() {
            this.ok_ = false;
        }
        
        @Override
        public int getData() {
            return this.data_;
        }
        
        private void setData(final int value) {
            this.data_ = value;
        }
        
        private void clearData() {
            this.data_ = 0;
        }
        
        public static ClientPing parseFrom(final ByteBuffer data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, data);
        }
        
        public static ClientPing parseFrom(final ByteBuffer data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ClientPing parseFrom(final ByteString data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, data);
        }
        
        public static ClientPing parseFrom(final ByteString data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ClientPing parseFrom(final byte[] data) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, data);
        }
        
        public static ClientPing parseFrom(final byte[] data, final ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, data, extensionRegistry);
        }
        
        public static ClientPing parseFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, input);
        }
        
        public static ClientPing parseFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ClientPing parseDelimitedFrom(final InputStream input) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ClientPing.DEFAULT_INSTANCE, input);
        }
        
        public static ClientPing parseDelimitedFrom(final InputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseDelimitedFrom(ClientPing.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static ClientPing parseFrom(final CodedInputStream input) throws IOException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, input);
        }
        
        public static ClientPing parseFrom(final CodedInputStream input, final ExtensionRegistryLite extensionRegistry) throws IOException {
            return GeneratedMessageLite.parseFrom(ClientPing.DEFAULT_INSTANCE, input, extensionRegistry);
        }
        
        public static Builder newBuilder() {
            return ((GeneratedMessageLite<GeneratedMessageLite, GeneratedMessageLite.Builder>)ClientPing.DEFAULT_INSTANCE).createBuilder();
        }
        
        public static Builder newBuilder(final ClientPing prototype) {
            return ClientPing.DEFAULT_INSTANCE.createBuilder(prototype);
        }
        
        @Override
        protected final Object dynamicMethod(final MethodToInvoke method, final Object arg0, final Object arg1) {
            switch (method) {
                case NEW_MUTABLE_INSTANCE: {
                    return new ClientPing();
                }
                case NEW_BUILDER: {
                    return new Builder();
                }
                case BUILD_MESSAGE_INFO: {
                    final Object[] objects = { "ok_", "data_" };
                    final String info = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u0004";
                    return GeneratedMessageLite.newMessageInfo(ClientPing.DEFAULT_INSTANCE, info, objects);
                }
                case GET_DEFAULT_INSTANCE: {
                    return ClientPing.DEFAULT_INSTANCE;
                }
                case GET_PARSER: {
                    Parser<ClientPing> parser = ClientPing.PARSER;
                    if (parser == null) {
                        synchronized (ClientPing.class) {
                            parser = ClientPing.PARSER;
                            if (parser == null) {
                                parser = (ClientPing.PARSER = new DefaultInstanceBasedParser<ClientPing>(ClientPing.DEFAULT_INSTANCE));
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
        
        public static ClientPing getDefaultInstance() {
            return ClientPing.DEFAULT_INSTANCE;
        }
        
        public static Parser<ClientPing> parser() {
            return ((GeneratedMessageLite<ClientPing, BuilderType>)ClientPing.DEFAULT_INSTANCE).getParserForType();
        }
        
        static {
            final ClientPing defaultInstance = new ClientPing();
            GeneratedMessageLite.registerDefaultInstance(ClientPing.class, DEFAULT_INSTANCE = defaultInstance);
        }
        
        public static final class Builder extends GeneratedMessageLite.Builder<ClientPing, Builder> implements ClientPingOrBuilder
        {
            private Builder() {
                super(ClientPing.DEFAULT_INSTANCE);
            }
            
            @Override
            public boolean getOk() {
                return ((ClientPing)this.instance).getOk();
            }
            
            public Builder setOk(final boolean value) {
                this.copyOnWrite();
                ((ClientPing)this.instance).setOk(value);
                return this;
            }
            
            public Builder clearOk() {
                this.copyOnWrite();
                ((ClientPing)this.instance).clearOk();
                return this;
            }
            
            @Override
            public int getData() {
                return ((ClientPing)this.instance).getData();
            }
            
            public Builder setData(final int value) {
                this.copyOnWrite();
                ((ClientPing)this.instance).setData(value);
                return this;
            }
            
            public Builder clearData() {
                this.copyOnWrite();
                ((ClientPing)this.instance).clearData();
                return this;
            }
        }
    }
    
    public interface ClientPingOrBuilder extends MessageLiteOrBuilder
    {
        boolean getOk();
        
        int getData();
    }
    
    public interface ClientConnectOrBuilder extends MessageLiteOrBuilder
    {
        String getClientId();
        
        ByteString getClientIdBytes();
        
        String getDescription();
        
        ByteString getDescriptionBytes();
    }
    
    public interface ServerUpdateStatisticsOrBuilder extends MessageLiteOrBuilder
    {
        boolean hasPlatform();
        
        SparkProtos.PlatformStatistics getPlatform();
        
        boolean hasSystem();
        
        SparkProtos.SystemStatistics getSystem();
    }
    
    public interface ServerUpdateSamplerDataOrBuilder extends MessageLiteOrBuilder
    {
        String getPayloadId();
        
        ByteString getPayloadIdBytes();
    }
    
    public interface ServerConnectResponseOrBuilder extends MessageLiteOrBuilder
    {
        String getClientId();
        
        ByteString getClientIdBytes();
        
        int getStateValue();
        
        ServerConnectResponse.State getState();
        
        boolean hasSettings();
        
        ServerConnectResponse.Settings getSettings();
        
        String getLastPayloadId();
        
        ByteString getLastPayloadIdBytes();
    }
    
    public interface ServerPongOrBuilder extends MessageLiteOrBuilder
    {
        boolean getOk();
        
        int getData();
    }
    
    public interface PacketWrapperOrBuilder extends MessageLiteOrBuilder
    {
        boolean hasServerPong();
        
        ServerPong getServerPong();
        
        boolean hasServerConnectResponse();
        
        ServerConnectResponse getServerConnectResponse();
        
        boolean hasServerUpdateSampler();
        
        ServerUpdateSamplerData getServerUpdateSampler();
        
        boolean hasServerUpdateStatistics();
        
        ServerUpdateStatistics getServerUpdateStatistics();
        
        boolean hasClientPing();
        
        ClientPing getClientPing();
        
        boolean hasClientConnect();
        
        ClientConnect getClientConnect();
        
        PacketWrapper.PacketCase getPacketCase();
    }
    
    public interface RawPacketOrBuilder extends MessageLiteOrBuilder
    {
        int getVersion();
        
        ByteString getPublicKey();
        
        ByteString getSignature();
        
        ByteString getMessage();
    }
}
