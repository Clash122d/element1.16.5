// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.helper;

import us.ajg0702.leaderboards.libs.slimjar.relocation.meta.MetaMediator;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.net.URISyntaxException;
import us.ajg0702.leaderboards.libs.slimjar.relocation.meta.MetaMediatorFactory;
import us.ajg0702.leaderboards.libs.slimjar.relocation.Relocator;
import us.ajg0702.leaderboards.libs.slimjar.downloader.strategy.FilePathStrategy;

public final class VerifyingRelocationHelper implements RelocationHelper
{
    private final FilePathStrategy outputFilePathStrategy;
    private final Relocator relocator;
    private final String selfHash;
    private final MetaMediatorFactory mediatorFactory;
    
    public VerifyingRelocationHelper(final String selfHash, final FilePathStrategy outputFilePathStrategy, final Relocator relocator, final MetaMediatorFactory mediatorFactory) throws URISyntaxException, NoSuchAlgorithmException, IOException {
        this.mediatorFactory = mediatorFactory;
        this.outputFilePathStrategy = outputFilePathStrategy;
        this.relocator = relocator;
        this.selfHash = selfHash;
    }
    
    @Override
    public File relocate(final Dependency dependency, final File file) throws IOException, ReflectiveOperationException {
        final File relocatedFile = this.outputFilePathStrategy.selectFileFor(dependency);
        final MetaMediator metaMediator = this.mediatorFactory.create(relocatedFile.toPath());
        if (relocatedFile.exists()) {
            try {
                final String ownerHash = metaMediator.readAttribute("slimjar.owner");
                if (this.selfHash != null && ownerHash != null && this.selfHash.trim().equals(ownerHash.trim())) {
                    return relocatedFile;
                }
            }
            catch (final Exception exception) {
                relocatedFile.delete();
            }
        }
        this.relocator.relocate(file, relocatedFile);
        metaMediator.writeAttribute("slimjar.owner", this.selfHash);
        return relocatedFile;
    }
}
