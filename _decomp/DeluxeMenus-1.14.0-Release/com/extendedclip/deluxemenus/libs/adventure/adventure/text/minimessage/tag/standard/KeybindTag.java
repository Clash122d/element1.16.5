// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.standard;

import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer.SerializableResolver;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.jetbrains.annotations.Nullable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.KeybindComponent;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.internal.serializer.Emitable;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.ParsingException;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.Component;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.Tag;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.Context;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver.TagResolver;

final class KeybindTag
{
    public static final String KEYBIND = "key";
    static final TagResolver RESOLVER;
    
    private KeybindTag() {
    }
    
    static Tag create(final ArgumentQueue args, final Context ctx) throws ParsingException {
        return Tag.inserting(Component.keybind(args.popOr("A keybind id is required").value()));
    }
    
    @Nullable
    static Emitable emit(final Component component) {
        if (!(component instanceof KeybindComponent)) {
            return null;
        }
        final String key = ((KeybindComponent)component).keybind();
        return emit -> emit.tag("key").argument(key);
    }
    
    static {
        RESOLVER = SerializableResolver.claimingComponent("key", KeybindTag::create, KeybindTag::emit);
    }
}
