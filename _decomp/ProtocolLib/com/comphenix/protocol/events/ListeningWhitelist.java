// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.events;

import java.util.Arrays;
import com.google.common.collect.Sets;
import com.google.common.base.Objects;
import java.util.Collections;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import com.comphenix.protocol.PacketType;
import java.util.Set;
import com.comphenix.protocol.injector.GamePhase;

public class ListeningWhitelist
{
    public static final ListeningWhitelist EMPTY_WHITELIST;
    private final ListenerPriority priority;
    private final GamePhase gamePhase;
    private final Set<ListenerOptions> options;
    private final Set<PacketType> types;
    
    private ListeningWhitelist(final Builder builder) {
        this.priority = builder.priority;
        this.types = builder.types;
        this.gamePhase = builder.gamePhase;
        this.options = builder.options;
    }
    
    private ListeningWhitelist(final ListenerPriority priority) {
        this.priority = priority;
        this.types = new HashSet<PacketType>();
        this.gamePhase = GamePhase.PLAYING;
        this.options = EnumSet.noneOf(ListenerOptions.class);
    }
    
    public static boolean isEmpty(final ListeningWhitelist whitelist) {
        return whitelist == ListeningWhitelist.EMPTY_WHITELIST || whitelist == null || whitelist.getTypes().isEmpty();
    }
    
    public static Builder newBuilder() {
        return new Builder((ListeningWhitelist)null);
    }
    
    public static Builder newBuilder(final ListeningWhitelist template) {
        return new Builder(template);
    }
    
    private static <T> Set<T> safeSet(final Collection<T> set) {
        if (set != null) {
            return new HashSet<T>((Collection<? extends T>)set);
        }
        return Collections.emptySet();
    }
    
    public boolean isEnabled() {
        return this.types != null && this.types.size() > 0;
    }
    
    public ListenerPriority getPriority() {
        return this.priority;
    }
    
    public Set<PacketType> getTypes() {
        return this.types;
    }
    
    public GamePhase getGamePhase() {
        return this.gamePhase;
    }
    
    public Set<ListenerOptions> getOptions() {
        return Collections.unmodifiableSet((Set<? extends ListenerOptions>)this.options);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.priority, this.types, this.gamePhase, this.options });
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof ListeningWhitelist) {
            final ListeningWhitelist other = (ListeningWhitelist)obj;
            return Objects.equal((Object)this.priority, (Object)other.priority) && Objects.equal((Object)this.types, (Object)other.types) && Objects.equal((Object)this.gamePhase, (Object)other.gamePhase) && Objects.equal((Object)this.options, (Object)other.options);
        }
        return false;
    }
    
    @Override
    public String toString() {
        if (this == ListeningWhitelist.EMPTY_WHITELIST) {
            return "EMPTY_WHITELIST";
        }
        return "ListeningWhitelist[priority=" + this.priority + ", packets=" + this.types + ", gamephase=" + this.gamePhase + ", options=" + this.options + "]";
    }
    
    static {
        EMPTY_WHITELIST = new ListeningWhitelist(ListenerPriority.LOW);
    }
    
    public static class Builder
    {
        private ListenerPriority priority;
        private Set<PacketType> types;
        private GamePhase gamePhase;
        private Set<ListenerOptions> options;
        
        private Builder(final ListeningWhitelist template) {
            this.priority = ListenerPriority.NORMAL;
            this.types = new HashSet<PacketType>();
            this.gamePhase = GamePhase.PLAYING;
            this.options = new HashSet<ListenerOptions>();
            if (template != null) {
                this.priority(template.getPriority());
                this.gamePhase(template.getGamePhase());
                this.types(template.getTypes());
                this.options(template.getOptions());
            }
        }
        
        public Builder priority(final ListenerPriority priority) {
            this.priority = priority;
            return this;
        }
        
        public Builder monitor() {
            return this.priority(ListenerPriority.MONITOR);
        }
        
        public Builder normal() {
            return this.priority(ListenerPriority.NORMAL);
        }
        
        public Builder lowest() {
            return this.priority(ListenerPriority.LOWEST);
        }
        
        public Builder low() {
            return this.priority(ListenerPriority.LOW);
        }
        
        public Builder highest() {
            return this.priority(ListenerPriority.HIGHEST);
        }
        
        public Builder high() {
            return this.priority(ListenerPriority.HIGH);
        }
        
        public Builder types(final PacketType... types) {
            this.types = (Set<PacketType>)safeSet((Collection<Object>)Sets.newHashSet((Object[])types));
            return this;
        }
        
        public Builder types(final Collection<PacketType> types) {
            this.types = (Set<PacketType>)safeSet((Collection<Object>)types);
            return this;
        }
        
        @Deprecated
        public Builder gamePhase(final GamePhase gamePhase) {
            this.gamePhase = gamePhase;
            return this;
        }
        
        @Deprecated
        public Builder gamePhaseBoth() {
            return this.gamePhase(GamePhase.BOTH);
        }
        
        public Builder options(final Set<ListenerOptions> options) {
            this.options = (Set<ListenerOptions>)safeSet((Collection<Object>)options);
            return this;
        }
        
        public Builder options(final Collection<ListenerOptions> options) {
            this.options = (Set<ListenerOptions>)safeSet((Collection<Object>)options);
            return this;
        }
        
        public Builder options(final ListenerOptions[] serverOptions) {
            this.options = (Set<ListenerOptions>)safeSet((Collection<Object>)Sets.newHashSet((Object[])serverOptions));
            return this;
        }
        
        public Builder mergeOptions(final ListenerOptions... serverOptions) {
            return this.mergeOptions(Arrays.asList(serverOptions));
        }
        
        public Builder mergeOptions(final Collection<ListenerOptions> serverOptions) {
            if (this.options == null) {
                return this.options(serverOptions);
            }
            this.options.addAll(serverOptions);
            return this;
        }
        
        public ListeningWhitelist build() {
            return new ListeningWhitelist(this, null);
        }
    }
}
