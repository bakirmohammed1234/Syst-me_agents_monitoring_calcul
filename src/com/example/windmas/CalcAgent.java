package com.example.windmas;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

public class CalcAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println(getLocalName() + " démarré.");

        addBehaviour(new CyclicBehaviour(this) {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null && msg.getPerformative() == ACLMessage.REQUEST) {

                    double wind = Double.parseDouble(msg.getContent());
                    String result = compute(wind);

                    ACLMessage reply = msg.createReply();
                    reply.setPerformative(ACLMessage.INFORM);
                    reply.setContent(result);
                    send(reply);

                    System.out.println("CalcAgent → renvoyé : " + result);
                } else {
                    block();
                }
            }
        });
    }

    private String compute(double wind) {
        if (wind < 5) return "Vent faible — pas d’action.";
        if (wind < 15) return "Ajuster angle à " + (wind * 3) + "°.";
        return "ALERTE : Arrêt d’urgence ! Vent = " + wind + " m/s";
    }
}
