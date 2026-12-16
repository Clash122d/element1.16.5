// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

import java.util.HashMap;
import java.util.Iterator;
import java.io.InputStream;
import org.xml.sax.InputSource;
import javax.xml.xpath.XPathFactory;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.StringUtils;
import java.util.Objects;
import java.nio.file.Path;
import java.util.Map;

final class XmlStringLookup extends AbstractPathFencedLookup
{
    static final Map<String, Boolean> DEFAULT_FEATURES;
    static final XmlStringLookup INSTANCE;
    private final Map<String, Boolean> xPathFactoryFeatures;
    
    XmlStringLookup(final Map<String, Boolean> xPathFactoryFeatures, final Path... fences) {
        super(fences);
        this.xPathFactoryFeatures = Objects.requireNonNull(xPathFactoryFeatures, "xPathFfactoryFeatures");
    }
    
    @Override
    public String lookup(final String key) {
        if (key == null) {
            return null;
        }
        final String[] keys = key.split(XmlStringLookup.SPLIT_STR);
        final int keyLen = keys.length;
        if (keyLen != 2) {
            throw IllegalArgumentExceptions.format("Bad XML key format [%s]; expected format is DocumentPath:XPath.", key);
        }
        final String documentPath = keys[0];
        final String xpath = StringUtils.substringAfter(key, 58);
        try (final InputStream inputStream = Files.newInputStream(this.getPath(documentPath), new OpenOption[0])) {
            final XPathFactory factory = XPathFactory.newInstance();
            for (final Map.Entry<String, Boolean> p : this.xPathFactoryFeatures.entrySet()) {
                factory.setFeature(p.getKey(), p.getValue());
            }
            return factory.newXPath().evaluate(xpath, new InputSource(inputStream));
        }
        catch (final Exception e) {
            throw IllegalArgumentExceptions.format(e, "Error looking up XML document [%s] and XPath [%s].", documentPath, xpath);
        }
    }
    
    static {
        (DEFAULT_FEATURES = new HashMap<String, Boolean>(1)).put("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
        INSTANCE = new XmlStringLookup(XmlStringLookup.DEFAULT_FEATURES, (Path[])null);
    }
}
