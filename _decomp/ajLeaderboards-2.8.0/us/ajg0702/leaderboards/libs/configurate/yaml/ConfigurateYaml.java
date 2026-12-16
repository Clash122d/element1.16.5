// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate.yaml;

import us.ajg0702.leaderboards.libs.snakeyaml.parser.Parser;
import us.ajg0702.leaderboards.libs.snakeyaml.composer.Composer;
import us.ajg0702.leaderboards.libs.snakeyaml.scanner.Scanner;
import us.ajg0702.leaderboards.libs.snakeyaml.parser.ParserImpl;
import us.ajg0702.leaderboards.libs.snakeyaml.reader.StreamReader;
import java.io.Reader;
import us.ajg0702.leaderboards.libs.snakeyaml.DumperOptions;
import us.ajg0702.leaderboards.libs.snakeyaml.Yaml;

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
