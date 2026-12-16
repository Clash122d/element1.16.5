// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.registry;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import xyz.jpenilla.announcerplus.lib.org.koin.core.error.NoPropertyFileFoundException;
import xyz.jpenilla.announcerplus.lib.kotlin.text.Charsets;
import xyz.jpenilla.announcerplus.lib.kotlin.io.TextStreamsKt;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import java.util.Iterator;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Properties;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003\u001a\u0012\u0010\t\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\n\u001a\u00020\u0001¨\u0006\u000b" }, d2 = { "readDataFromFile", "Ljava/util/Properties;", "content", "", "loadEnvironmentProperties", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/PropertyRegistry;", "loadPropertiesFromFile", "fileName", "saveProperties", "properties", "koin-core" })
@SourceDebugExtension({ "SMAP\nPropertyRegistryExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PropertyRegistryExt.kt\norg/koin/core/registry/PropertyRegistryExtKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,58:1\n215#2,2:59\n*S KotlinDebug\n*F\n+ 1 PropertyRegistryExt.kt\norg/koin/core/registry/PropertyRegistryExtKt\n*L\n18#1:59,2\n*E\n" })
public final class PropertyRegistryExtKt
{
    public static final void saveProperties(@NotNull final PropertyRegistry $this$saveProperties, @NotNull final Properties properties) {
        Intrinsics.checkNotNullParameter($this$saveProperties, "<this>");
        Intrinsics.checkNotNullParameter(properties, "properties");
        $this$saveProperties.get_koin$koin_core().getLogger().debug("load " + properties.size() + " properties");
        final Map<Object, Object> map = MapsKt__MapsKt.toMap((Map<?, ?>)properties);
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        final Map $this$forEach$iv;
        final Map propertiesMapValues = $this$forEach$iv = map;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final String k = (String)entry.getKey();
            final String v = (String)entry.getValue();
            $this$saveProperties.saveProperty$koin_core(k, v);
        }
    }
    
    public static final void loadPropertiesFromFile(@NotNull final PropertyRegistry $this$loadPropertiesFromFile, @NotNull final String fileName) {
        Intrinsics.checkNotNullParameter($this$loadPropertiesFromFile, "<this>");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        $this$loadPropertiesFromFile.get_koin$koin_core().getLogger().debug("load properties from " + fileName);
        final URL resource = Koin.class.getResource(fileName);
        final String content = (resource != null) ? new String(TextStreamsKt.readBytes(resource), Charsets.UTF_8) : null;
        if (content != null) {
            $this$loadPropertiesFromFile.get_koin$koin_core().getLogger().info("loaded properties from file:'" + fileName + '\'');
            final Properties properties = readDataFromFile(content);
            saveProperties($this$loadPropertiesFromFile, properties);
            return;
        }
        throw new NoPropertyFileFoundException("No properties found for file '" + fileName + '\'');
    }
    
    private static final Properties readDataFromFile(final String content) {
        final Properties properties2;
        final Properties properties = properties2 = new Properties();
        final byte[] bytes = content.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        properties2.load(new ByteArrayInputStream(bytes));
        return properties;
    }
    
    public static final void loadEnvironmentProperties(@NotNull final PropertyRegistry $this$loadEnvironmentProperties) {
        Intrinsics.checkNotNullParameter($this$loadEnvironmentProperties, "<this>");
        $this$loadEnvironmentProperties.get_koin$koin_core().getLogger().debug("load properties from environment");
        final Properties sysProperties = System.getProperties();
        Intrinsics.checkNotNull(sysProperties);
        saveProperties($this$loadEnvironmentProperties, sysProperties);
        final Map<String, String> getenv = System.getenv();
        Intrinsics.checkNotNullExpressionValue(getenv, "getenv(...)");
        final Map<String, String> t = getenv;
        final Properties properties = new Properties();
        properties.putAll(t);
        final Properties sysEnvProperties = properties;
        saveProperties($this$loadEnvironmentProperties, sysEnvProperties);
    }
}
