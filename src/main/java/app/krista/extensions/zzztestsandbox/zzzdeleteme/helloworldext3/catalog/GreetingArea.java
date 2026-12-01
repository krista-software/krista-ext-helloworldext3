package app.krista.extensions.zzztestsandbox.zzzdeleteme.helloworldext3.catalog;

import app.krista.extension.executor.ExtensionResponse;
import app.krista.extension.executor.ExtensionResponseBuilder;
import app.krista.extension.impl.anno.CatalogRequest;
import app.krista.extension.impl.anno.Domain;
import app.krista.extension.impl.anno.Field;
import app.krista.extensions.zzztestsandbox.zzzdeleteme.helloworldext3.service.GreetingService;

import javax.inject.Inject;
import java.util.LinkedHashMap;
import java.util.Map;

@Domain(id = "catEntryDomain_a11bb761-5f94-4d6f-86d5-d77e9cb47046",
        name = "ZZZ Delete Me",
        ecosystemId = "catEntryEcosystem_7b848154-eb50-4796-a8c3-4fa51c868c61",
        ecosystemName = "ZZZ Test Sandbox",
        ecosystemVersion = "07e30e5e-4647-4f2f-aafb-9db0cf67f795")
public class GreetingArea {

    private final GreetingService service;

    @Inject
    public GreetingArea(GreetingService service) {
        this.service = service;
    }

    @CatalogRequest(
            id = "localDomainRequest_8c1b5d40-803c-4c9c-bd5f-a14e3f607c8d",
            name = "Say Hello",
            description = "Return a fixed greeting message",
            area = "Greeting",
            type = CatalogRequest.Type.QUERY_SYSTEM)
    @Field.Text(name = "Message", required = false)
    public ExtensionResponse sayHello() {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("Message", service.getGreeting());
        return new ExtensionResponseBuilder().success(out).build();
    }
}
