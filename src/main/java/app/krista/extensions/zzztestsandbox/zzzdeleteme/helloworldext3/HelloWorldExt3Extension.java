package app.krista.extensions.zzztestsandbox.zzzdeleteme.helloworldext3;

import app.krista.extension.impl.anno.ChangeLog;
import app.krista.extension.impl.anno.Extension;
import app.krista.extension.impl.anno.InvokerRequest;
import app.krista.extension.impl.anno.Java;
import app.krista.extension.impl.anno.StaticResource;

import javax.inject.Inject;
import java.util.Map;

/**
 * HelloWorldExt3 extension entry point.
 *
 * This is a self-contained sample extension: it calls no external system, so it declares no
 * connection {@code @Field}s and no Setup-tab lifecycle hooks beyond the Documentation tab.
 */
@Extension(name = "HelloWorldExt3", version = "1.0.0")
@StaticResource(path = "docs", file = "docs")
@ChangeLog(file = "docs/pages/ReleaseNotes.md")
@Java(version = Java.Version.JAVA_21)
public final class HelloWorldExt3Extension {

    @Inject
    public HelloWorldExt3Extension() {
    }

    @InvokerRequest(InvokerRequest.Type.CUSTOM_TABS)
    public Map<String, String> customTabs() {
        return Map.of("Documentation", "static/docs");
    }
}
