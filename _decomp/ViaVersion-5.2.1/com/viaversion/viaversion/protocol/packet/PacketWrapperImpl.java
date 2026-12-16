// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocol.packet;

import java.util.Objects;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import io.netty.channel.ChannelFuture;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.util.PipelineUtil;
import com.viaversion.viaversion.exception.CancelException;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.Types;
import java.util.Collection;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.type.TypeConverter;
import java.io.IOException;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.exception.InformativeException;
import java.util.Iterator;
import com.viaversion.viaversion.api.type.Type;
import java.util.ArrayList;
import java.util.ArrayDeque;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.connection.UserConnection;
import io.netty.buffer.ByteBuf;
import java.util.List;
import java.util.Deque;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;

public class PacketWrapperImpl implements PacketWrapper
{
    private final Deque<PacketValue<?>> readableObjects;
    private final List<PacketValue<?>> packetValues;
    private final ByteBuf inputBuffer;
    private final UserConnection userConnection;
    private boolean send;
    private PacketType packetType;
    private int id;
    
    public PacketWrapperImpl(final int packetId, final ByteBuf inputBuffer, final UserConnection userConnection) {
        this.readableObjects = new ArrayDeque<PacketValue<?>>();
        this.packetValues = new ArrayList<PacketValue<?>>();
        this.send = true;
        this.id = packetId;
        this.inputBuffer = inputBuffer;
        this.userConnection = userConnection;
    }
    
    public PacketWrapperImpl(final PacketType packetType, final ByteBuf inputBuffer, final UserConnection userConnection) {
        this.readableObjects = new ArrayDeque<PacketValue<?>>();
        this.packetValues = new ArrayList<PacketValue<?>>();
        this.send = true;
        this.packetType = packetType;
        this.id = ((packetType != null) ? packetType.getId() : -1);
        this.inputBuffer = inputBuffer;
        this.userConnection = userConnection;
    }
    
    @Override
    public <T> T get(final Type<T> type, final int index) throws InformativeException {
        int currentIndex = 0;
        for (final PacketValue<?> packetValue : this.packetValues) {
            if (packetValue.type() != type) {
                continue;
            }
            if (currentIndex == index) {
                return (T)packetValue.value();
            }
            ++currentIndex;
        }
        throw this.createInformativeException(new ArrayIndexOutOfBoundsException("Could not find type " + type.getTypeName() + " at " + index), type, index);
    }
    
    @Override
    public boolean is(final Type type, final int index) {
        int currentIndex = 0;
        for (final PacketValue<?> packetValue : this.packetValues) {
            if (packetValue.type() != type) {
                continue;
            }
            if (currentIndex == index) {
                return true;
            }
            ++currentIndex;
        }
        return false;
    }
    
    @Override
    public boolean isReadable(final Type type, final int index) {
        int currentIndex = 0;
        for (final PacketValue<?> packetValue : this.readableObjects) {
            if (packetValue.type().getBaseClass() != type.getBaseClass()) {
                continue;
            }
            if (currentIndex == index) {
                return true;
            }
            ++currentIndex;
        }
        return false;
    }
    
    @Override
    public <T> void set(final Type<T> type, final int index, final T value) throws InformativeException {
        int currentIndex = 0;
        for (final PacketValue packetValue : this.packetValues) {
            if (packetValue.type() != type) {
                continue;
            }
            if (currentIndex == index) {
                packetValue.setValue(value);
                return;
            }
            ++currentIndex;
        }
        throw this.createInformativeException(new ArrayIndexOutOfBoundsException("Could not find type " + type.getTypeName() + " at " + index), type, index);
    }
    
    @Override
    public <T> T read(final Type<T> type) {
        return (T)(this.readableObjects.isEmpty() ? this.readFromBuffer((Type<Object>)type) : this.pollReadableObject(type).value);
    }
    
    private <T> T readFromBuffer(final Type<T> type) {
        Preconditions.checkNotNull((Object)this.inputBuffer, (Object)"This packet does not have an input buffer.");
        try {
            return type.read(this.inputBuffer);
        }
        catch (final Exception e) {
            throw this.createInformativeException(e, type, this.packetValues.size() + 1);
        }
    }
    
    private <T> PacketValue<T> pollReadableObject(final Type<T> type) {
        final PacketValue<?> readValue = this.readableObjects.poll();
        final Type<?> readType = readValue.type();
        if (readType == type || (type.getBaseClass() == readType.getBaseClass() && type.getOutputClass() == readType.getOutputClass())) {
            return (PacketValue<T>)readValue;
        }
        throw this.createInformativeException(new IOException("Unable to read type " + type.getTypeName() + ", found " + readValue.type().getTypeName()), type, this.readableObjects.size());
    }
    
    @Override
    public <T> void write(final Type<T> type, final T value) {
        this.packetValues.add(new PacketValue<Object>((Type<Object>)type, value));
    }
    
    private <T> T attemptTransform(final Type<T> expectedType, final Object value) {
        if (value != null && !expectedType.getOutputClass().isAssignableFrom(value.getClass())) {
            if (expectedType instanceof final TypeConverter typeConverter) {
                return typeConverter.from(value);
            }
            Via.getPlatform().getLogger().warning("Possible type mismatch: " + value.getClass().getName() + " -> " + expectedType.getOutputClass());
        }
        return (T)value;
    }
    
    @Override
    public <T> T passthrough(final Type<T> type) throws InformativeException {
        if (this.readableObjects.isEmpty()) {
            final T value = (T)this.readFromBuffer((Type<Object>)type);
            this.packetValues.add(new PacketValue<Object>((Type<Object>)type, value));
            return value;
        }
        final PacketValue<T> value2 = this.pollReadableObject(type);
        this.packetValues.add(value2);
        return value2.value;
    }
    
    @Override
    public <T> T passthroughAndMap(final Type<?> type, final Type<T> mappedType) throws InformativeException {
        if (type == mappedType) {
            return this.passthrough(mappedType);
        }
        final Object value = this.read(type);
        final T mappedValue = this.attemptTransform(mappedType, value);
        this.write(mappedType, mappedValue);
        return mappedValue;
    }
    
    @Override
    public void passthroughAll() throws InformativeException {
        this.packetValues.addAll(this.readableObjects);
        this.readableObjects.clear();
        if (this.inputBuffer.isReadable()) {
            this.passthrough(Types.REMAINING_BYTES);
        }
    }
    
    @Override
    public void writeToBuffer(final ByteBuf buffer) throws InformativeException {
        this.writeProcessedValues(buffer);
        if (this.inputBuffer != null) {
            buffer.writeBytes(this.inputBuffer);
        }
    }
    
    public boolean areStoredPacketValuesEmpty() {
        return this.packetValues.isEmpty() && this.readableObjects.isEmpty();
    }
    
    public void writeProcessedValues(final ByteBuf buffer) throws InformativeException {
        if (this.id != -1) {
            Types.VAR_INT.writePrimitive(buffer, this.id);
        }
        if (!this.readableObjects.isEmpty()) {
            this.packetValues.addAll(this.readableObjects);
            this.readableObjects.clear();
        }
        for (int i = 0; i < this.packetValues.size(); ++i) {
            final PacketValue<?> packetValue = this.packetValues.get(i);
            try {
                packetValue.write(buffer);
            }
            catch (final Exception e) {
                throw this.createInformativeException(e, packetValue.type(), i);
            }
        }
    }
    
    private InformativeException createInformativeException(final Exception cause, final Type<?> type, final int index) {
        return new InformativeException(cause).set("Packet Type", this.packetType).set("Index", index).set("Type", type.getTypeName()).set("Data", this.packetValues).set("Packet ID", this.id);
    }
    
    @Override
    public void clearInputBuffer() {
        if (this.inputBuffer != null) {
            this.inputBuffer.clear();
        }
        this.readableObjects.clear();
    }
    
    @Override
    public void clearPacket() {
        this.clearInputBuffer();
        this.packetValues.clear();
    }
    
    @Override
    public void send(final Class<? extends Protocol> protocol, final boolean skipCurrentPipeline) throws InformativeException {
        this.send0(protocol, skipCurrentPipeline, true);
    }
    
    @Override
    public void scheduleSend(final Class<? extends Protocol> protocol, final boolean skipCurrentPipeline) throws InformativeException {
        this.send0(protocol, skipCurrentPipeline, false);
    }
    
    private void send0(final Class<? extends Protocol> protocol, final boolean skipCurrentPipeline, final boolean currentThread) throws InformativeException {
        if (this.isCancelled()) {
            return;
        }
        final UserConnection connection = this.user();
        if (currentThread) {
            this.sendNow(protocol, skipCurrentPipeline);
        }
        else {
            connection.getChannel().eventLoop().submit(() -> this.sendNow(protocol, skipCurrentPipeline));
        }
    }
    
    private void sendNow(final Class<? extends Protocol> protocol, final boolean skipCurrentPipeline) throws InformativeException {
        try {
            final ByteBuf output = this.constructPacket(protocol, skipCurrentPipeline, Direction.CLIENTBOUND);
            this.user().sendRawPacket(output);
        }
        catch (final InformativeException e) {
            throw e;
        }
        catch (final CancelException ex) {}
        catch (final Exception e2) {
            if (!PipelineUtil.containsCause(e2, CancelException.class)) {
                throw new InformativeException(e2);
            }
        }
    }
    
    private ByteBuf constructPacket(final Class<? extends Protocol> protocolClass, final boolean skipCurrentPipeline, final Direction direction) throws InformativeException, CancelException {
        this.resetReader();
        final ProtocolInfo protocolInfo = this.user().getProtocolInfo();
        final List<Protocol> protocols = protocolInfo.getPipeline().pipes(protocolClass, skipCurrentPipeline, direction);
        this.apply(direction, protocolInfo.getState(direction), protocols);
        final ByteBuf output = this.allocateOutputBuffer();
        try {
            this.writeToBuffer(output);
            return output.retain();
        }
        finally {
            output.release();
        }
    }
    
    @Override
    public ChannelFuture sendFuture(final Class<? extends Protocol> protocolClass) throws InformativeException {
        if (!this.isCancelled()) {
            ByteBuf output;
            try {
                output = this.constructPacket(protocolClass, true, Direction.CLIENTBOUND);
            }
            catch (final CancelException e) {
                return this.user().getChannel().newFailedFuture((Throwable)new RuntimeException("Cancelled packet"));
            }
            return this.user().sendRawPacketFuture(output);
        }
        return this.cancelledFuture();
    }
    
    @Override
    public void sendRaw() throws InformativeException {
        this.sendRaw(true);
    }
    
    @Override
    public ChannelFuture sendFutureRaw() throws InformativeException {
        if (this.isCancelled()) {
            return this.cancelledFuture();
        }
        final ByteBuf output = this.allocateOutputBuffer();
        try {
            this.writeToBuffer(output);
            return this.user().sendRawPacketFuture(output.retain());
        }
        finally {
            output.release();
        }
    }
    
    @Override
    public void scheduleSendRaw() throws InformativeException {
        this.sendRaw(false);
    }
    
    private void sendRaw(final boolean currentThread) throws InformativeException {
        if (this.isCancelled()) {
            return;
        }
        final ByteBuf output = this.allocateOutputBuffer();
        try {
            this.writeToBuffer(output);
            if (currentThread) {
                this.user().sendRawPacket(output.retain());
            }
            else {
                this.user().scheduleSendRawPacket(output.retain());
            }
        }
        finally {
            output.release();
        }
    }
    
    private ByteBuf allocateOutputBuffer() {
        if (this.inputBuffer == null) {
            return this.user().getChannel().alloc().buffer();
        }
        return this.inputBuffer.alloc().buffer(Math.max(this.inputBuffer.readableBytes(), 256));
    }
    
    private ChannelFuture cancelledFuture() {
        return this.user().getChannel().newFailedFuture((Throwable)new RuntimeException("Tried to send cancelled packet"));
    }
    
    @Override
    public PacketWrapperImpl create(final int packetId) {
        return new PacketWrapperImpl(packetId, null, this.user());
    }
    
    @Override
    public PacketWrapperImpl create(final int packetId, final PacketHandler handler) throws InformativeException {
        final PacketWrapperImpl wrapper = this.create(packetId);
        handler.handle(wrapper);
        return wrapper;
    }
    
    @Override
    public void apply(final Direction direction, State state, final List<Protocol> pipeline) throws InformativeException, CancelException {
        for (int i = 0, size = pipeline.size(); i < size; ++i) {
            final Protocol<?, ?, ?, ?> protocol = pipeline.get(i);
            protocol.transform(direction, state, this);
            this.resetReader();
            if (this.packetType != null) {
                state = this.packetType.state();
            }
        }
    }
    
    @Override
    public boolean isCancelled() {
        return !this.send;
    }
    
    @Override
    public void setCancelled(final boolean cancel) {
        this.send = !cancel;
    }
    
    @Override
    public UserConnection user() {
        return this.userConnection;
    }
    
    @Override
    public void resetReader() {
        for (int i = this.packetValues.size() - 1; i >= 0; --i) {
            this.readableObjects.addFirst(this.packetValues.get(i));
        }
        this.packetValues.clear();
    }
    
    @Override
    public void sendToServerRaw() throws InformativeException {
        this.sendToServerRaw(true);
    }
    
    @Override
    public void scheduleSendToServerRaw() throws InformativeException {
        this.sendToServerRaw(false);
    }
    
    private void sendToServerRaw(final boolean currentThread) throws InformativeException {
        if (this.isCancelled()) {
            return;
        }
        final ByteBuf output = this.allocateOutputBuffer();
        try {
            this.writeToBuffer(output);
            if (currentThread) {
                this.user().sendRawPacketToServer(output.retain());
            }
            else {
                this.user().scheduleSendRawPacketToServer(output.retain());
            }
        }
        finally {
            output.release();
        }
    }
    
    @Override
    public void sendToServer(final Class<? extends Protocol> protocol, final boolean skipCurrentPipeline) throws InformativeException {
        this.sendToServer0(protocol, skipCurrentPipeline, true);
    }
    
    @Override
    public void scheduleSendToServer(final Class<? extends Protocol> protocol, final boolean skipCurrentPipeline) throws InformativeException {
        this.sendToServer0(protocol, skipCurrentPipeline, false);
    }
    
    private void sendToServer0(final Class<? extends Protocol> protocol, final boolean skipCurrentPipeline, final boolean currentThread) throws InformativeException {
        if (this.isCancelled()) {
            return;
        }
        final UserConnection connection = this.user();
        if (currentThread) {
            try {
                final ByteBuf output = this.constructPacket(protocol, skipCurrentPipeline, Direction.SERVERBOUND);
                connection.sendRawPacketToServer(output);
            }
            catch (final InformativeException e) {
                throw e;
            }
            catch (final CancelException ex) {}
            catch (final Exception e2) {
                if (!PipelineUtil.containsCause(e2, CancelException.class)) {
                    throw new InformativeException(e2);
                }
            }
            return;
        }
        connection.getChannel().eventLoop().submit(() -> {
            try {
                final ByteBuf output2 = this.constructPacket(protocol, skipCurrentPipeline, Direction.SERVERBOUND);
                connection.sendRawPacketToServer(output2);
            }
            catch (final InformativeException e3) {
                throw e3;
            }
            catch (final CancelException ex2) {}
            catch (final Exception e4) {
                if (!PipelineUtil.containsCause(e4, CancelException.class)) {
                    throw new InformativeException(e4);
                }
            }
        });
    }
    
    @Override
    public PacketType getPacketType() {
        return this.packetType;
    }
    
    @Override
    public void setPacketType(final PacketType packetType) {
        this.packetType = packetType;
        this.id = ((packetType != null) ? packetType.getId() : -1);
    }
    
    @Override
    public int getId() {
        return this.id;
    }
    
    @Deprecated
    @Override
    public void setId(final int id) {
        this.packetType = null;
        this.id = id;
    }
    
    public ByteBuf getInputBuffer() {
        return this.inputBuffer;
    }
    
    @Override
    public String toString() {
        return "PacketWrapper{type=" + this.packetType + ", id=" + this.id + ", values=" + this.packetValues + ", readable=" + this.readableObjects;
    }
    
    public static final class PacketValue<T>
    {
        private final Type<T> type;
        private T value;
        
        private PacketValue(final Type<T> type, final T value) {
            this.type = type;
            this.value = value;
        }
        
        public Type<T> type() {
            return this.type;
        }
        
        public Object value() {
            return this.value;
        }
        
        public void write(final ByteBuf buffer) throws Exception {
            this.type.write(buffer, this.value);
        }
        
        public void setValue(final T value) {
            this.value = value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final PacketValue<?> that = (PacketValue<?>)o;
            return this.type.equals(that.type) && Objects.equals(this.value, that.value);
        }
        
        @Override
        public int hashCode() {
            int result = this.type.hashCode();
            result = 31 * result + ((this.value != null) ? this.value.hashCode() : 0);
            return result;
        }
        
        @Override
        public String toString() {
            return "{" + this.type + ": " + this.value;
        }
    }
}
