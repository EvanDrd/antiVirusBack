package com.example.resources;

import com.example.service.PaymentService;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Map;

@Path("/api/payment")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PaymentResource {

    @Inject
    PaymentService paymentService;

    public static class PaymentRequest {
        public double amount;
    }

    @POST
    @Path("/create-checkout-session")
    public Response createCheckoutSession(PaymentRequest request) {
        try {
            String successUrl = "http://localhost:4200/payment-success";
            String cancelUrl = "http://localhost:4200/payment-cancel";

            Session session = paymentService.createCheckoutSession(request.amount, successUrl, cancelUrl);

            // Retourne seulement l'ID de la session
            return Response.ok(Map.of("id", session.getId())).build();

        } catch (StripeException e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Erreur lors de la création de la session Stripe : " + e.getMessage())
                    .build();
        }
    }


}
