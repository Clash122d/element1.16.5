// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.chat;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shadow.kyori.examination.Examinable;
import net.skinsrestorer.shadow.kyori.adventure.internal.Internals;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.key.Key;

final class ChatTypeImpl implements ChatType
{
    private final Key key;
    
    ChatTypeImpl(@NotNull final Key key) {
        this.key = key;
    }
    
    @NotNull
    @Override
    public Key key() {
        return this.key;
    }
    
    @Override
    public String toString() {
        return Internals.toString(this);
    }
    
    static final class BoundImpl implements Bound
    {
        private final ChatType chatType;
        private final Component name;
        @Nullable
        private final Component target;
        
        BoundImpl(final ChatType chatType, final Component name, @Nullable final Component target) {
            this.chatType = chatType;
            this.name = name;
            this.target = target;
        }
        
        @NotNull
        @Override
        public ChatType type() {
            return this.chatType;
        }
        
        @NotNull
        @Override
        public Component name() {
            return this.name;
        }
        
        @Nullable
        @Override
        public Component target() {
            return this.target;
        }
        
        @Override
        public String toString() {
            return Internals.toString(this);
        }
    }
}
