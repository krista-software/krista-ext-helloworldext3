package app.krista.extensions.zzztestsandbox.zzzdeleteme.helloworldext3.catalog;

import app.krista.extension.executor.ExtensionResponse;
import app.krista.extension.executor.ExtensionResponseBuilder;
import app.krista.extension.impl.anno.Attribute;
import app.krista.extension.impl.anno.CatalogRequest;
import app.krista.extension.impl.anno.Domain;
import app.krista.extension.impl.anno.Field;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Setup area — the standard Test Connection + Health Check requests. This extension has no external
 * system to reach, so both requests are no-op checks of the extension itself.
 */
@Domain(id = "catEntryDomain_a11bb761-5f94-4d6f-86d5-d77e9cb47046",
        name = "ZZZ Delete Me",
        ecosystemId = "catEntryEcosystem_7b848154-eb50-4796-a8c3-4fa51c868c61",
        ecosystemName = "ZZZ Test Sandbox",
        ecosystemVersion = "07e30e5e-4647-4f2f-aafb-9db0cf67f795")
public class SetupArea {

    @CatalogRequest(
            id = "localDomainRequest_6a9f3b2e-6e1a-4a7a-9b3d-8f2c1d4e5a6b",
            name = "Test Connection",
            description = "Validate the extension is reachable (no external system to connect to)",
            area = "SetUp",
            type = CatalogRequest.Type.QUERY_SYSTEM)
    @Field.Boolean(name = "Success", required = false)
    @Field.Text(name = "Message", required = false)
    public ExtensionResponse testConnection() {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("Success", true);
        out.put("Message", "No external system to connect to; this extension is self-contained.");
        return new ExtensionResponseBuilder().success(out).build();
    }

    @CatalogRequest(
            id = "localDomainRequest_7b0a4c3f-7f2b-4b8b-ac4e-903d2e5f6b7c",
            name = "Health Check",
            description = "Check extension health",
            area = "SetUp",
            type = CatalogRequest.Type.CHANGE_SYSTEM)
    @Field.Boolean(name = "Is Healthy", required = false)
    @Field(name = "Heap Used MB", type = "Number", required = false,
            attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field.Text(name = "Details", required = false)
    public ExtensionResponse healthCheck() {
        MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();
        long heapUsedMb = memBean.getHeapMemoryUsage().getUsed() / (1024 * 1024);
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("Is Healthy", true);
        out.put("Heap Used MB", (double) heapUsedMb);
        out.put("Details", "OK");
        return new ExtensionResponseBuilder().success(out).build();
    }
}
