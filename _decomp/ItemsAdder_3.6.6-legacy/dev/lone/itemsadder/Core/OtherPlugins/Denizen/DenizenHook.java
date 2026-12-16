// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Denizen;

import ia.m.di;
import com.denizenscript.denizencore.tags.Attribute;
import ia.m.eL;
import ia.m.G;
import com.denizenscript.denizencore.objects.Mechanism;
import java.util.Iterator;
import com.denizenscript.denizencore.scripts.commands.AbstractCommand;
import java.util.Map;
import com.denizenscript.denizencore.DenizenCore;
import ia.m.ru;
import com.denizenscript.denizen.scripts.commands.BukkitCommandRegistry;
import com.denizenscript.denizen.objects.LocationTag;
import com.denizenscript.denizencore.objects.core.ElementTag;
import com.denizenscript.denizen.objects.ItemTag;

public class DenizenHook
{
    public static void hook() {
        try {
            ItemTag.tagProcessor.registerTag((Class)ElementTag.class, "is_ia_item", (attribute, itemTag) -> new ElementTag(G.k().isCustomItem(itemTag.getItemStack())), new String[0]);
            ItemTag.tagProcessor.registerTag((Class)ElementTag.class, "is_ia_block", (attribute, itemTag) -> new ElementTag(G.k().d(itemTag.getItemStack())), new String[0]);
            ItemTag.tagProcessor.registerTag((Class)ElementTag.class, "ia_namespaced_id", (attribute, itemTag) -> {
                final eL c = G.k().c(itemTag.getItemStack());
                if (c == null) {
                    attribute.echoError("Not a custom ItemAdder item.");
                    return null;
                }
                return new ElementTag(c.getNamespacedID());
            }, new String[0]);
            LocationTag.tagProcessor.registerTag((Class)ElementTag.class, "is_ia_block", (attribute, locationTag) -> new ElementTag(G.isCustomBlock(locationTag.getBlock())), new String[0]);
            LocationTag.tagProcessor.registerTag((Class)ElementTag.class, "ia_namespaced_id", (attribute, locationTag) -> {
                final di b = G.k().b(locationTag.getBlock());
                if (!b.isCustomBlock(locationTag.getBlock())) {
                    attribute.echoError("Not a custom ItemAdder block.");
                    return null;
                }
                return new ElementTag(b.W(locationTag.getBlock()));
            }, new String[0]);
            ItemTag.tagProcessor.registerMechanism("ia_namespaced_id", true, (Class)ElementTag.class, (itemTag, mechanism, elementTag) -> {
                final eL n = G.k().n(elementTag.asString());
                if (n == null) {
                    mechanism.echoError("Not a custom ItemAdder item: " + elementTag.asString());
                    return;
                }
                itemTag.setItemStack(n.gD());
            }, new String[0]);
            BukkitCommandRegistry.registerCommand((Class)SetCustomBlock.class);
        }
        catch (final Throwable t) {
            ru.a("Error while hooking into Denizen", t);
        }
    }
    
    public static void unhook() {
        try {
            ItemTag.tagProcessor.registeredObjectTags.remove("is_ia_item");
            ItemTag.tagProcessor.registeredObjectTags.remove("is_ia_block");
            ItemTag.tagProcessor.registeredObjectTags.remove("ia_namespaced_id");
            LocationTag.tagProcessor.registeredObjectTags.remove("is_ia_block");
            LocationTag.tagProcessor.registeredObjectTags.remove("ia_namespaced_id");
            ItemTag.tagProcessor.registeredMechanisms.remove("ia_namespaced_id");
            LocationTag.tagProcessor.registeredMechanisms.remove("ia_namespaced_id");
            Object o = null;
            for (final Map.Entry<K, AbstractCommand> entry : DenizenCore.commandRegistry.instances.entrySet()) {
                if (entry.getValue().getClass().equals(SetCustomBlock.class)) {
                    o = entry.getKey();
                    break;
                }
            }
            if (o != null) {
                DenizenCore.commandRegistry.instances.remove(o);
                DenizenCore.commandRegistry.classes.remove(SetCustomBlock.class);
            }
        }
        catch (final Throwable t) {
            ru.a("Error while unhooking from Denizen", t);
        }
    }
}
