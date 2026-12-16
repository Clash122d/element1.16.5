// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.c;

import javax.annotation.Nullable;
import eu.nononitas.plhidepro.PlHidePro;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.TextComponent;
import java.io.InputStream;
import java.io.OutputStream;
import com.google.common.io.ByteStreams;
import java.io.FileOutputStream;
import java.io.IOException;
import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import ninja.leaping.configurate.ConfigurationNode;
import ninja.leaping.configurate.yaml.YAMLConfigurationLoader;
import java.io.File;

public class a
{
    private final File a;
    private YAMLConfigurationLoader b;
    private ConfigurationNode c;
    
    public a(String string) {
        if (!PlHideProVelocity.d().exists()) {
            PlHideProVelocity.d().mkdirs();
        }
        if (!string.endsWith(".yml")) {
            string += ".yml";
        }
        this.a = new File(PlHideProVelocity.d(), string);
    }
    
    public void a() {
        try {
            if (!this.a.exists()) {
                this.a.createNewFile();
            }
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public void a(final String name) {
        this.a();
        try (final InputStream resourceAsStream = this.getClass().getClassLoader().getResourceAsStream(name);
             final FileOutputStream fileOutputStream = new FileOutputStream(this.a)) {
            ByteStreams.copy(resourceAsStream, (OutputStream)fileOutputStream);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public boolean b() {
        return PlHideProVelocity.d().exists() && this.a.exists();
    }
    
    public void c() {
        try {
            this.b.save(this.c);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public void d() {
        try {
            this.b = ((YAMLConfigurationLoader.Builder)YAMLConfigurationLoader.builder().setPath(this.a.toPath())).build();
            this.c = this.b.load();
        }
        catch (final IOException ex) {
            ex.printStackTrace();
        }
    }
    
    @Nullable
    public TextComponent a(final String... array) {
        final String string = this.c.getNode((Object[])array).getString();
        if (string == null) {
            return null;
        }
        return LegacyComponentSerializer.legacySection().deserialize(PlHidePro.a(string));
    }
    
    public ConfigurationNode e() {
        return this.c;
    }
}
