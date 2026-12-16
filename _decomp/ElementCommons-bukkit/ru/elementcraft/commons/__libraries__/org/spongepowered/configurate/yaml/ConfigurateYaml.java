// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.yaml;

import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.parser.Parser;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.composer.Composer;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.scanner.Scanner;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.parser.ParserImpl;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.reader.StreamReader;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.DumperOptions;
import ru.elementcraft.commons.__libraries__.org.yaml.snakeyaml.Yaml;

final class ConfigurateYaml extends Yaml
{
    ConfigurateYaml(final DumperOptions options) {
        super(options);
    }
    
    public Object loadConfigurate(final Reader yaml) {
        final StreamReader reader = new StreamReader(yaml);
        final ParserImpl parser = new ParserImpl(new ConfigurateScanner(reader));
        final Composer compose = new Composer(parser, this.resolver, this.loadingConfig);
        this.constructor.setComposer(compose);
        return this.constructor.getSingleData(Object.class);
    }
}
