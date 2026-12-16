// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.net.kyori.adventure.text.ComponentLike;
import lonelibs.net.kyori.adventure.text.event.HoverEventSource;
import lonelibs.net.kyori.adventure.text.event.HoverEvent;
import lonelibs.net.kyori.adventure.text.TextReplacementConfig;
import dev.lone.LoneLibs.chat.Comp;
import org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.TextComponent$Builder;
import org.bukkit.ChatColor;
import dev.lone.itemsadder.Main;
import java.util.Collection;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import com.google.gson.JsonElement;
import lonelibs.net.kyori.adventure.text.Component;
import lonelibs.net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.bukkit.entity.Player;
import lonelibs.net.kyori.adventure.key.Key;

public class hE implements U
{
    static final int CU = 13;
    private static final float CV = 6.0f;
    private final Key CW;
    private final int CX;
    int CY;
    int CZ;
    int Da;
    
    public hE() {
        this.CY = 0;
        this.CZ = 0;
        this.Da = 0;
        this.CW = Key.key(R.dT);
        this.CX = R.dS * 13;
    }
    
    public void au(final Player player) {
        rA.c(() -> {
            final JsonObject jsonObject = new JsonObject();
            final JsonArray jsonArray = new JsonArray();
            this.av(player2).iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                jsonArray.add(GsonComponentSerializer.gson().serializeToTree((Component)iterator.next()).toString());
            }
            jsonObject.add("pages", (JsonElement)jsonArray);
            jsonObject.addProperty("title", "ItemsAdder");
            jsonObject.addProperty("author", "ItemsAdder");
            rL.o(player2, G.W.toJson((JsonElement)jsonObject));
        });
    }
    
    private List<Component> av(final Player player) {
        final ArrayList list = new ArrayList();
        this.CY = 0;
        this.CZ = 0;
        this.Da = 0;
        final ArrayList list2 = new ArrayList();
        final ArrayList list3 = new ArrayList();
        final ArrayList list4 = new ArrayList();
        for (final Map.Entry<K, aS> entry : G.k().aT.ki.entrySet()) {
            if (entry.getValue().dh()) {
                if (player.hasPermission(entry.getValue().dk())) {
                    list2.add(entry.getValue());
                }
                else {
                    list3.add(entry.getValue());
                }
            }
        }
        list4.addAll(list2);
        list4.addAll(list3);
        Object o = Component.empty();
        for (aS as : list4) {
            if (this.Da > this.CX || this.CY >= 13 || (this.CZ == list4.size() - 1 && list4.size() > 1)) {
                list.add(o);
                o = Component.empty();
                this.CY = 0;
                this.Da = 0;
            }
            if (player.hasPermission(as.dk())) {
                o = this.a((Component)o, as, " " + as.dl());
            }
            else {
                o = this.a((Component)o, as, " " + Main.Ax.dR("no-permission-short"));
            }
            ++this.CY;
            ++this.CZ;
        }
        list.add(((Component)o).compact());
        return list;
    }
    
    @NotNull
    private Component a(final Component component, final aS as, String s) {
        final int n = (int)Math.ceil(as.getWidth() / 6.0f);
        if (n + s.length() > R.dS) {
            s = s.substring(0, Math.min(s.length(), R.dS) - 1) + "...";
        }
        s = ChatColor.BLACK + s;
        this.Da += n + bD(s);
        return component.append((Component)((TextComponent$Builder)Component.text(ChatColor.WHITE + as.dg()).toBuilder()).build()).append(this.a((Component)Component.text(s), as).font(this.CW));
    }
    
    private static int bD(final String s) {
        return ChatColor.stripColor(s).length();
    }
    
    private Component a(final Component component, final aS as) {
        if (hF.De) {
            return component.hoverEvent((HoverEventSource)HoverEvent.showText(Comp.text(hF.Df.replace("{id}", as.cc).replace("{placeholder}", as.dl())).replaceText((TextReplacementConfig)TextReplacementConfig.builder().match("\\{font_image\\}").replacement(textComponent$Builder -> textComponent$Builder.content(as2.r(false))).build())));
        }
        return component;
    }
}
