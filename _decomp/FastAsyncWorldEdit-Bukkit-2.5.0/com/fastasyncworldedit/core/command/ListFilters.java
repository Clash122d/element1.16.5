// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command;

import java.util.regex.PatternSyntaxException;
import java.util.regex.Pattern;
import com.fastasyncworldedit.core.util.StringMan;
import java.util.UUID;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.exception.StopExecutionException;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.Fawe;
import java.util.Locale;
import java.io.File;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.annotation.Command;

public class ListFilters
{
    @Command(name = "all", desc = "List both public and private schematics")
    public Filter all() {
        return new Filter() {
            @Override
            public boolean listPublic() {
                return true;
            }
        };
    }
    
    @Command(name = "local", aliases = { "me", "mine", "private" }, desc = "List your personal schematics")
    public Filter local() {
        return new Filter();
    }
    
    @Command(name = "global", aliases = { "public" }, desc = "List public schematics")
    public Filter global() {
        return new Filter() {
            @Override
            public boolean listPrivate() {
                return false;
            }
            
            @Override
            public boolean listPublic() {
                return true;
            }
        };
    }
    
    @Command(name = "*", desc = "wildcard")
    public Filter wildcard(final Actor actor, final File root, String arg) {
        arg = arg.replace("/", File.separator);
        final String argLower = arg.toLowerCase(Locale.ROOT);
        if (arg.endsWith(File.separator)) {
            final String finalArg = arg;
            return new Filter() {
                @Override
                public File getPath(final File root) {
                    File newRoot = new File(root, finalArg);
                    if (newRoot.exists()) {
                        return newRoot;
                    }
                    final String firstArg = finalArg.substring(0, finalArg.length() - File.separator.length());
                    if (firstArg.length() > 3 && firstArg.length() <= 16) {
                        final UUID fromName = Fawe.platform().getUUID(finalArg);
                        if (fromName != null) {
                            newRoot = new File(root, finalArg);
                            if (newRoot.exists()) {
                                return newRoot;
                            }
                        }
                    }
                    throw new StopExecutionException(TextComponent.of("Cannot find path: " + finalArg));
                }
            };
        }
        if (StringMan.containsAny(arg, "\\^$.|?+(){}<>~$!%^&*+-/")) {
            Pattern pattern;
            try {
                pattern = Pattern.compile(argLower);
            }
            catch (final PatternSyntaxException ignored) {
                pattern = Pattern.compile(Pattern.quote(argLower));
            }
            final Pattern finalPattern = pattern;
            return new Filter() {
                @Override
                public boolean applies(final File file) {
                    final String path = file.getPath().toLowerCase(Locale.ROOT);
                    return finalPattern.matcher(path).find();
                }
            };
        }
        return new Filter() {
            @Override
            public boolean applies(final File file) {
                return StringMan.containsIgnoreCase(file.getPath(), argLower);
            }
        };
    }
    
    public class Filter
    {
        public boolean listPrivate() {
            return true;
        }
        
        public boolean listPublic() {
            return false;
        }
        
        public File getPath(final File root) {
            return null;
        }
        
        public boolean applies(final File file) {
            return true;
        }
    }
}
