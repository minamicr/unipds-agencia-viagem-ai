package com.minami;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/travel")
public class TravelAgentResource {

    @Inject
    TravelAgentAssistant assistant;

    @Inject
    PackageExpert expert;

    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String ask(String question, @HeaderParam("X-User-Name") String userName) {
        if (userName !=null && !userName.isEmpty()) {
            try {
                SecurityContext.setCurrentUser(userName);
                return assistant.chat(userName, question);
            } finally {
                SecurityContext.clear();
            }
        } else {
            //return assistant.chat(question);
            return "User needs to be authenticated";
        }
    }
}
