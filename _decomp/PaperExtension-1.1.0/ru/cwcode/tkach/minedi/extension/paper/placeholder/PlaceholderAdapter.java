// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.extension.paper.placeholder;

import ru.cwcode.cwutils.text.StringToObjectParser;
import java.util.Iterator;
import org.jetbrains.annotations.Nullable;
import org.bukkit.OfflinePlayer;
import ru.cwcode.cwutils.collections.CollectionUtils;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import revxrsal.asm.MethodCaller;
import java.util.ArrayList;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.cwcode.tkach.minedi.extension.paper.PaperExtension;

public class PlaceholderAdapter
{
    private final PaperExtension extension;
    private final Map<String, List<MethodData>> placeholders;
    
    public PlaceholderAdapter(final PaperExtension extension) {
        this.placeholders = new HashMap<String, List<MethodData>>();
        this.extension = extension;
    }
    
    public void register(final Object source, final Method method, final String identifier) {
        method.setAccessible(true);
        this.placeholders.computeIfAbsent(identifier, s -> new ArrayList()).add(new MethodData(method.getParameterTypes(), MethodCaller.wrap(method).bindTo(source)));
        this.extension.addDelayedTask(() -> new PlaceholderExpansion() {
            final /* synthetic */ String val$identifier;
            
            @NotNull
            public String getIdentifier() {
                return this.val$identifier;
            }
            
            public String getRequiredPlugin() {
                return PlaceholderAdapter.this.extension.getPlugin().getName();
            }
            
            @NotNull
            public String getAuthor() {
                return CollectionUtils.toString(PlaceholderAdapter.this.extension.getPlugin().getDescription().getAuthors());
            }
            
            @NotNull
            public String getVersion() {
                return PlaceholderAdapter.this.extension.getPlugin().getDescription().getVersion();
            }
            
            @Nullable
            public String onRequest(final OfflinePlayer player, @NotNull final String params) {
                return PlaceholderAdapter.this.onRequest(this.getIdentifier(), player, params);
            }
        }.register());
    }
    
    protected String onRequest(final String identifier, @Nullable final OfflinePlayer player, final String params) {
        try {
            for (final MethodData methodData : this.placeholders.get(identifier)) {
                final String[] strParameters = params.split("_");
                final Object[] adapt = this.adapt(player, methodData.parameters(), strParameters);
                if (adapt == null) {
                    continue;
                }
                final Object call = methodData.boundMethodCaller().call(adapt);
                if (call == null) {
                    return null;
                }
                return call.toString();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
            return e.getMessage();
        }
        return null;
    }
    
    protected Object[] adapt(@Nullable final OfflinePlayer player, final Class<?>[] types, String[] strParameters) {
        if (strParameters.length == 1 && strParameters[0].isEmpty()) {
            strParameters = new String[0];
        }
        final int hasPlayer = (types.length > 0 && OfflinePlayer.class.isAssignableFrom(types[0])) ? 1 : 0;
        if (types.length == 1 + hasPlayer && types[hasPlayer].equals(String.class.arrayType())) {
            return (hasPlayer > 0) ? new Object[] { player, strParameters } : new Object[] { strParameters };
        }
        if (types.length < strParameters.length + hasPlayer) {
            return null;
        }
        final Object[] adapted = new Object[types.length];
        if (hasPlayer > 0) {
            adapted[0] = player;
        }
        for (int i = hasPlayer; i < types.length; ++i) {
            final Class<?> clazz = types[i];
            if (strParameters.length == i - hasPlayer) {
                break;
            }
            final String strParameter = strParameters[i - hasPlayer];
            final Object parsed = StringToObjectParser.parse(strParameter, (Class)clazz);
            if (parsed == null) {
                throw new IllegalArgumentException("Unsupported type: " + String.valueOf(clazz));
            }
            adapted[i] = parsed;
        }
        return adapted;
    }
}
