// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage;

import java.util.Iterator;
import java.io.IOException;
import net.skinsrestorer.shadow.google.gson.JsonElement;
import java.io.Reader;
import net.skinsrestorer.shadow.google.gson.JsonObject;
import java.io.InputStreamReader;
import java.util.Objects;
import java.io.InputStream;
import net.skinsrestorer.shadow.google.gson.Gson;
import java.util.HashMap;
import net.skinsrestorer.api.property.SkinIdentifier;
import java.util.Locale;
import net.skinsrestorer.api.property.InputDataResult;
import java.util.Optional;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.Map;

public class HardcodedSkins
{
    private static final Map<String, SkinProperty> SKINS;
    
    public static Optional<InputDataResult> getHardcodedSkin(final String input) {
        final String lowerCaseName = input.toLowerCase(Locale.ROOT);
        return Optional.ofNullable(HardcodedSkins.SKINS.get(lowerCaseName)).map(property -> InputDataResult.of(SkinIdentifier.ofCustom(lowerCaseName), property));
    }
    
    static {
        SKINS = new HashMap<String, SkinProperty>();
        final Gson gson = new Gson();
        try (final InputStream in = Objects.requireNonNull(HardcodedSkins.class.getClassLoader().getResourceAsStream("hardcoded_skins.json"));
             final InputStreamReader reader = new InputStreamReader(in)) {
            final JsonObject map = gson.fromJson(reader, JsonObject.class);
            for (final Map.Entry<String, JsonElement> entry : map.entrySet()) {
                final String name = entry.getKey().toLowerCase(Locale.ROOT);
                final JsonObject property = entry.getValue().getAsJsonObject();
                final String value = property.get("value").getAsString();
                final String signature = property.get("signature").getAsString();
                HardcodedSkins.SKINS.put(name, SkinProperty.of(value, signature));
            }
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
}
