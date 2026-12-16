// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.image;

import java.net.URL;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.awt.image.BufferedImage;
import java.nio.file.Path;

public class ImageReader
{
    public static BufferedImage readImage(final Path file) throws ImageReadException, IOException {
        final BufferedImage image = ImageIO.read(Files.newInputStream(file, new OpenOption[0]));
        if (image == null) {
            throw new ImageReadException();
        }
        return image;
    }
    
    public static BufferedImage readImage(final URL url) throws ImageReadException, IOException {
        final BufferedImage image = ImageIO.read(url);
        if (image == null) {
            throw new ImageReadException();
        }
        return image;
    }
}
