// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.player;

import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.util.concurrent.CompletableFuture;
import ru.cwcode.cwutils.files.FileUtils;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.TextComponent;
import java.util.ArrayList;
import net.kyori.adventure.text.Component;
import java.util.List;
import org.bukkit.plugin.java.JavaPlugin;

public class PlayerFaceResolver
{
    private final JavaPlugin plugin;
    private String filler;
    
    public PlayerFaceResolver(final JavaPlugin plugin) {
        this.filler = "\u2b1b";
        this.plugin = plugin;
    }
    
    public void setFiller(final String filler) {
        this.filler = filler;
    }
    
    public List<Component> getHeadLines(final String name) {
        final ArrayList<Component> list = new ArrayList<Component>();
        final BufferedImage img = this.getPlayerFace(name);
        for (int h = 0; h < img.getHeight(); ++h) {
            TextComponent text = Component.empty();
            for (int w = 0; w < img.getWidth(); ++w) {
                text = (TextComponent)text.append(Component.text(this.filler, TextColor.color(img.getRGB(w, h))));
            }
            list.add(text);
        }
        return list;
    }
    
    public BufferedImage getPlayerFace(final String name) {
        final File file = this.resolveFile(name);
        try {
            if (file.exists()) {
                return ImageIO.read(file);
            }
            this.downloadHead(name);
            return ImageIO.read(file);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void downloadHead(final String name) throws IOException {
        FileUtils.downloadFileTo("https://minotar.net/helm/" + name + "/8", this.resolvePath(name));
    }
    
    public CompletableFuture<List<Component>> getHeadLinesCompletable(final String name) {
        return CompletableFuture.supplyAsync(() -> this.getHeadLines(name));
    }
    
    public CompletableFuture<BufferedImage> getPlayerFaceCompletable(final String name) {
        return CompletableFuture.supplyAsync(() -> this.getPlayerFace(name));
    }
    
    String resolvePath(final String name) {
        return this.plugin.getDataFolder().toPath().resolve("heads").resolve(name + ".png").toAbsolutePath().toString();
    }
    
    File resolveFile(final String name) {
        final Path path = this.plugin.getDataFolder().toPath().resolve("heads").resolve(name + ".png");
        if (!Files.exists(path, new LinkOption[0])) {
            try {
                com.google.common.io.Files.createParentDirs(path.toFile());
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        return path.toFile();
    }
}
