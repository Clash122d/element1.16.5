// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import java.util.HashMap;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class CommandRewriter<C extends ClientboundPacketType>
{
    protected final Protocol<C, ?, ?, ?> protocol;
    protected final Map<String, CommandArgumentConsumer> parserHandlers;
    
    public CommandRewriter(final Protocol<C, ?, ?, ?> protocol) {
        this.parserHandlers = new HashMap<String, CommandArgumentConsumer>();
        this.protocol = protocol;
        this.parserHandlers.put("brigadier:double", wrapper -> {
            final byte propertyFlags = wrapper.passthrough((Type<Byte>)Types.BYTE);
            if ((propertyFlags & 0x1) != 0x0) {
                wrapper.passthrough((Type<Object>)Types.DOUBLE);
            }
            if ((propertyFlags & 0x2) != 0x0) {
                wrapper.passthrough((Type<Object>)Types.DOUBLE);
            }
            return;
        });
        this.parserHandlers.put("brigadier:float", wrapper -> {
            final byte propertyFlags2 = wrapper.passthrough((Type<Byte>)Types.BYTE);
            if ((propertyFlags2 & 0x1) != 0x0) {
                wrapper.passthrough((Type<Object>)Types.FLOAT);
            }
            if ((propertyFlags2 & 0x2) != 0x0) {
                wrapper.passthrough((Type<Object>)Types.FLOAT);
            }
            return;
        });
        this.parserHandlers.put("brigadier:integer", wrapper -> {
            final byte propertyFlags3 = wrapper.passthrough((Type<Byte>)Types.BYTE);
            if ((propertyFlags3 & 0x1) != 0x0) {
                wrapper.passthrough((Type<Object>)Types.INT);
            }
            if ((propertyFlags3 & 0x2) != 0x0) {
                wrapper.passthrough((Type<Object>)Types.INT);
            }
            return;
        });
        this.parserHandlers.put("brigadier:long", wrapper -> {
            final byte propertyFlags4 = wrapper.passthrough((Type<Byte>)Types.BYTE);
            if ((propertyFlags4 & 0x1) != 0x0) {
                wrapper.passthrough((Type<Object>)Types.LONG);
            }
            if ((propertyFlags4 & 0x2) != 0x0) {
                wrapper.passthrough((Type<Object>)Types.LONG);
            }
            return;
        });
        this.parserHandlers.put("brigadier:string", wrapper -> wrapper.passthrough((Type<Object>)Types.VAR_INT));
        this.parserHandlers.put("minecraft:entity", wrapper -> wrapper.passthrough((Type<Object>)Types.BYTE));
        this.parserHandlers.put("minecraft:score_holder", wrapper -> wrapper.passthrough((Type<Object>)Types.BYTE));
        this.parserHandlers.put("minecraft:resource", wrapper -> wrapper.passthrough(Types.STRING));
        this.parserHandlers.put("minecraft:resource_or_tag", wrapper -> wrapper.passthrough(Types.STRING));
        this.parserHandlers.put("minecraft:resource_or_tag_key", wrapper -> wrapper.passthrough(Types.STRING));
        this.parserHandlers.put("minecraft:resource_key", wrapper -> wrapper.passthrough(Types.STRING));
    }
    
    public void registerDeclareCommands(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                final byte flags = wrapper.passthrough((Type<Byte>)Types.BYTE);
                wrapper.passthrough(Types.VAR_INT_ARRAY_PRIMITIVE);
                if ((flags & 0x8) != 0x0) {
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                }
                final byte nodeType = (byte)(flags & 0x3);
                if (nodeType == 1 || nodeType == 2) {
                    wrapper.passthrough(Types.STRING);
                }
                if (nodeType == 2) {
                    final String argumentType = wrapper.read(Types.STRING);
                    final String newArgumentType = this.handleArgumentType(argumentType);
                    if (newArgumentType != null) {
                        wrapper.write(Types.STRING, newArgumentType);
                    }
                    this.handleArgument(wrapper, argumentType);
                }
                if ((flags & 0x10) != 0x0) {
                    wrapper.passthrough(Types.STRING);
                }
            }
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
        });
    }
    
    public void registerDeclareCommands1_19(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                final byte flags = wrapper.passthrough((Type<Byte>)Types.BYTE);
                wrapper.passthrough(Types.VAR_INT_ARRAY_PRIMITIVE);
                if ((flags & 0x8) != 0x0) {
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                }
                final byte nodeType = (byte)(flags & 0x3);
                if (nodeType == 1 || nodeType == 2) {
                    wrapper.passthrough(Types.STRING);
                }
                if (nodeType == 2) {
                    final int argumentTypeId = wrapper.read((Type<Integer>)Types.VAR_INT);
                    final String argumentType = this.argumentType(argumentTypeId);
                    if (argumentType == null) {
                        wrapper.write(Types.VAR_INT, this.mapInvalidArgumentType(argumentTypeId));
                    }
                    else {
                        final String newArgumentType = this.handleArgumentType(argumentType);
                        Preconditions.checkNotNull((Object)newArgumentType, "No mapping for argument type %s", new Object[] { argumentType });
                        wrapper.write(Types.VAR_INT, this.mappedArgumentTypeId(newArgumentType));
                        this.handleArgument(wrapper, argumentType);
                        if ((flags & 0x10) != 0x0) {
                            wrapper.passthrough(Types.STRING);
                        }
                    }
                }
            }
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
        });
    }
    
    public void handleArgument(final PacketWrapper wrapper, final String argumentType) {
        final CommandArgumentConsumer handler = this.parserHandlers.get(argumentType);
        if (handler != null) {
            handler.accept(wrapper);
        }
    }
    
    public String handleArgumentType(final String argumentType) {
        if (this.protocol.getMappingData() != null && this.protocol.getMappingData().getArgumentTypeMappings() != null) {
            return this.protocol.getMappingData().getArgumentTypeMappings().mappedIdentifier(argumentType);
        }
        return argumentType;
    }
    
    protected String argumentType(final int argumentTypeId) {
        final FullMappings mappings = this.protocol.getMappingData().getArgumentTypeMappings();
        final String identifier = mappings.identifier(argumentTypeId);
        Preconditions.checkArgument(identifier != null || argumentTypeId >= mappings.size(), "Unknown argument type id %s", new Object[] { argumentTypeId });
        return identifier;
    }
    
    protected int mappedArgumentTypeId(final String mappedArgumentType) {
        return this.protocol.getMappingData().getArgumentTypeMappings().mappedId(mappedArgumentType);
    }
    
    private int mapInvalidArgumentType(final int id) {
        if (id < 0) {
            return id;
        }
        final FullMappings mappings = this.protocol.getMappingData().getArgumentTypeMappings();
        final int idx = id - mappings.size();
        return mappings.mappedSize() + idx;
    }
    
    @FunctionalInterface
    public interface CommandArgumentConsumer
    {
        void accept(final PacketWrapper p0);
    }
}
