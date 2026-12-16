// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol;

import java.util.concurrent.ConcurrentHashMap;
import com.comphenix.protocol.collections.IntegerMap;
import java.util.Map;
import java.util.Collections;
import java.util.Collection;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;

class PacketTypeLookup
{
    private final ProtocolSenderLookup idLookup;
    private final ClassLookup classLookup;
    private final Multimap<String, PacketType> nameLookup;
    
    PacketTypeLookup() {
        this.idLookup = new ProtocolSenderLookup();
        this.classLookup = new ClassLookup();
        this.nameLookup = (Multimap<String, PacketType>)HashMultimap.create();
    }
    
    public PacketTypeLookup addPacketTypes(final Iterable<? extends PacketType> types) {
        Preconditions.checkNotNull((Object)types, (Object)"types cannot be NULL");
        for (final PacketType type : types) {
            if (type.getCurrentId() != -1) {
                this.idLookup.getMap(type.getProtocol(), type.getSender()).put(type.getCurrentId(), type);
                this.classLookup.getMap(type.getProtocol(), type.getSender()).put(type.getClassNames().get(0), type);
            }
            this.nameLookup.put((Object)type.name(), (Object)type);
        }
        return this;
    }
    
    @Deprecated
    public PacketType getFromLegacy(final int packetId) {
        return null;
    }
    
    public Collection<PacketType> getFromName(final String name) {
        return Collections.unmodifiableCollection((Collection<? extends PacketType>)this.nameLookup.get((Object)name));
    }
    
    @Deprecated
    public PacketType getFromLegacy(final int packetId, final PacketType.Sender preference) {
        return null;
    }
    
    @Deprecated
    public PacketType getFromCurrent(final PacketType.Protocol protocol, final PacketType.Sender sender, final int packetId) {
        return this.idLookup.getMap(protocol, sender).get(packetId);
    }
    
    public PacketType getFromCurrent(final PacketType.Protocol protocol, final PacketType.Sender sender, final String name) {
        final Map<String, PacketType> map = this.classLookup.getMap(protocol, sender);
        return map.get(name);
    }
    
    public ClassLookup getClassLookup() {
        return this.classLookup;
    }
    
    public static class ProtocolSenderLookup
    {
        public final IntegerMap<PacketType> HANDSHAKE_CLIENT;
        public final IntegerMap<PacketType> HANDSHAKE_SERVER;
        public final IntegerMap<PacketType> GAME_CLIENT;
        public final IntegerMap<PacketType> GAME_SERVER;
        public final IntegerMap<PacketType> STATUS_CLIENT;
        public final IntegerMap<PacketType> STATUS_SERVER;
        public final IntegerMap<PacketType> LOGIN_CLIENT;
        public final IntegerMap<PacketType> LOGIN_SERVER;
        public final IntegerMap<PacketType> CONFIGURATION_CLIENT;
        public final IntegerMap<PacketType> CONFIGURATION_SERVER;
        
        public ProtocolSenderLookup() {
            this.HANDSHAKE_CLIENT = new IntegerMap<PacketType>();
            this.HANDSHAKE_SERVER = new IntegerMap<PacketType>();
            this.GAME_CLIENT = new IntegerMap<PacketType>();
            this.GAME_SERVER = new IntegerMap<PacketType>();
            this.STATUS_CLIENT = new IntegerMap<PacketType>();
            this.STATUS_SERVER = new IntegerMap<PacketType>();
            this.LOGIN_CLIENT = new IntegerMap<PacketType>();
            this.LOGIN_SERVER = new IntegerMap<PacketType>();
            this.CONFIGURATION_CLIENT = new IntegerMap<PacketType>();
            this.CONFIGURATION_SERVER = new IntegerMap<PacketType>();
        }
        
        public IntegerMap<PacketType> getMap(final PacketType.Protocol protocol, final PacketType.Sender sender) {
            switch (protocol) {
                case HANDSHAKING: {
                    return (sender == PacketType.Sender.CLIENT) ? this.HANDSHAKE_CLIENT : this.HANDSHAKE_SERVER;
                }
                case PLAY: {
                    return (sender == PacketType.Sender.CLIENT) ? this.GAME_CLIENT : this.GAME_SERVER;
                }
                case STATUS: {
                    return (sender == PacketType.Sender.CLIENT) ? this.STATUS_CLIENT : this.STATUS_SERVER;
                }
                case LOGIN: {
                    return (sender == PacketType.Sender.CLIENT) ? this.LOGIN_CLIENT : this.LOGIN_SERVER;
                }
                case CONFIGURATION: {
                    return (sender == PacketType.Sender.CLIENT) ? this.CONFIGURATION_CLIENT : this.CONFIGURATION_SERVER;
                }
                default: {
                    throw new IllegalArgumentException("Unable to find protocol " + protocol);
                }
            }
        }
    }
    
    public static class ClassLookup
    {
        public final Map<String, PacketType> HANDSHAKE_CLIENT;
        public final Map<String, PacketType> HANDSHAKE_SERVER;
        public final Map<String, PacketType> GAME_CLIENT;
        public final Map<String, PacketType> GAME_SERVER;
        public final Map<String, PacketType> STATUS_CLIENT;
        public final Map<String, PacketType> STATUS_SERVER;
        public final Map<String, PacketType> LOGIN_CLIENT;
        public final Map<String, PacketType> LOGIN_SERVER;
        public final Map<String, PacketType> CONFIGURATION_CLIENT;
        public final Map<String, PacketType> CONFIGURATION_SERVER;
        
        public ClassLookup() {
            this.HANDSHAKE_CLIENT = new ConcurrentHashMap<String, PacketType>();
            this.HANDSHAKE_SERVER = new ConcurrentHashMap<String, PacketType>();
            this.GAME_CLIENT = new ConcurrentHashMap<String, PacketType>();
            this.GAME_SERVER = new ConcurrentHashMap<String, PacketType>();
            this.STATUS_CLIENT = new ConcurrentHashMap<String, PacketType>();
            this.STATUS_SERVER = new ConcurrentHashMap<String, PacketType>();
            this.LOGIN_CLIENT = new ConcurrentHashMap<String, PacketType>();
            this.LOGIN_SERVER = new ConcurrentHashMap<String, PacketType>();
            this.CONFIGURATION_CLIENT = new ConcurrentHashMap<String, PacketType>();
            this.CONFIGURATION_SERVER = new ConcurrentHashMap<String, PacketType>();
        }
        
        public Map<String, PacketType> getMap(final PacketType.Protocol protocol, final PacketType.Sender sender) {
            switch (protocol) {
                case HANDSHAKING: {
                    return (sender == PacketType.Sender.CLIENT) ? this.HANDSHAKE_CLIENT : this.HANDSHAKE_SERVER;
                }
                case PLAY: {
                    return (sender == PacketType.Sender.CLIENT) ? this.GAME_CLIENT : this.GAME_SERVER;
                }
                case STATUS: {
                    return (sender == PacketType.Sender.CLIENT) ? this.STATUS_CLIENT : this.STATUS_SERVER;
                }
                case LOGIN: {
                    return (sender == PacketType.Sender.CLIENT) ? this.LOGIN_CLIENT : this.LOGIN_SERVER;
                }
                case CONFIGURATION: {
                    return (sender == PacketType.Sender.CLIENT) ? this.CONFIGURATION_CLIENT : this.CONFIGURATION_SERVER;
                }
                default: {
                    throw new IllegalArgumentException("Unable to find protocol " + protocol);
                }
            }
        }
    }
}
