// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.helper;

import java.security.NoSuchAlgorithmException;
import us.ajg0702.leaderboards.libs.slimjar.relocation.Relocator;
import java.io.IOException;
import java.net.URISyntaxException;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.downloader.verify.FileChecksumCalculator;
import us.ajg0702.leaderboards.libs.slimjar.relocation.meta.MetaMediatorFactory;
import us.ajg0702.leaderboards.libs.slimjar.downloader.strategy.FilePathStrategy;
import java.net.URL;

public class VerifyingRelocationHelperFactory implements RelocationHelperFactory
{
    private static final URL JAR_URL;
    private final FilePathStrategy relocationFilePathStrategy;
    private final MetaMediatorFactory mediatorFactory;
    private final String selfHash;
    
    public VerifyingRelocationHelperFactory(final String selfHash, final FilePathStrategy relocationFilePathStrategy, final MetaMediatorFactory mediatorFactory) {
        this.relocationFilePathStrategy = relocationFilePathStrategy;
        this.mediatorFactory = mediatorFactory;
        this.selfHash = selfHash;
    }
    
    public VerifyingRelocationHelperFactory(final FileChecksumCalculator calculator, final FilePathStrategy relocationFilePathStrategy, final MetaMediatorFactory mediatorFactory) throws URISyntaxException, IOException {
        this(calculator.calculate(new File(VerifyingRelocationHelperFactory.JAR_URL.toURI())), relocationFilePathStrategy, mediatorFactory);
    }
    
    @Override
    public RelocationHelper create(final Relocator relocator) throws URISyntaxException, IOException, NoSuchAlgorithmException {
        return new VerifyingRelocationHelper(this.selfHash, this.relocationFilePathStrategy, relocator, this.mediatorFactory);
    }
    
    static {
        JAR_URL = VerifyingRelocationHelperFactory.class.getProtectionDomain().getCodeSource().getLocation();
    }
}
