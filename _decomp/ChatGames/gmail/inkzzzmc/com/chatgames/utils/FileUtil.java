// 
// Decompiled by Procyon v0.6.0
// 

package gmail.inkzzzmc.com.chatgames.utils;

import java.io.File;
import java.io.IOException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.configuration.file.FileConfiguration;

public class FileUtil
{
    private static final String DIRECTORY = "plugins/ChatGames/";
    
    public static FileConfiguration getFile(final String fileName) {
        try {
            return (FileConfiguration)YamlConfiguration.loadConfiguration(getFile(fileName, true));
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static File getFile(final String fileName, final boolean createIfNotExist) throws IOException {
        final File file = new File("plugins/ChatGames/", fileName);
        if (createIfNotExist && !file.exists()) {
            final boolean success = file.createNewFile();
            if (!success) {
                throw new IOException("File couldn't be created");
            }
        }
        return file;
    }
    
    public static void saveFile(final FileConfiguration file, final String name) {
        try {
            file.save(getFile(name, false));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
}
