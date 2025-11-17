package org.acme;

import io.quarkus.oidc.OidcSession;
import io.quarkus.oidc.UserInfo;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static java.util.Objects.requireNonNull;

import java.net.URI;


@Path("/some-page")
@Authenticated
public class SomePage {
    @Inject
    OidcSession oidcSession;
    @Inject
    private UserInfo userInfo;
    private final Template page;

    public SomePage(Template page) {
        this.page = requireNonNull(page, "page is required");
    }

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance get(@QueryParam("name") String name) {
        return page.data("name", userInfo.getSubject());
    }

    @GET
    @Path("/logout")
    public Response logout() {
        oidcSession.logout().await().indefinitely();
        return Response.seeOther(URI.create("http://vgib-02.in.htwg-konstanz.de/index.php/apps/oidc/logout")).build();
    }

}
