package com.example.windmas;

import jade.core.Agent;
import jade.core.AID;
import jade.core.behaviours.TickerBehaviour;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;

import java.util.Random;

public class VentAgent extends Agent {

    private Random rand = new Random();
    private VentGUI gui;

    @Override
    protected void setup() {
        System.out.println(getLocalName() + " démarré.");

        gui = new VentGUI(this);

        // Envoie une mesure toutes les 5 secondes
        addBehaviour(new TickerBehaviour(this, 5000) {
            @Override
            protected void onTick() {
                double wind = generateWind();
                gui.updateWind(wind);
                sendToCalc(wind);
            }
        });

        // Réception résultat
        addBehaviour(new CyclicBehaviour(this) {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null && msg.getPerformative() == ACLMessage.INFORM) {
                    gui.updateResult(msg.getContent());
                } else {
                    block();
                }
            }
        });
    }

    private double generateWind() {
        return Math.round((3 + rand.nextDouble() * 20) * 10.0) / 10.0;
    }

    public void manualSend() {
        double wind = generateWind();
        gui.updateWind(wind);
        sendToCalc(wind);
    }

    private void sendToCalc(double windSpeed) {
        ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
        msg.addReceiver(new AID("CalcAgent", AID.ISLOCALNAME));
        msg.setContent(Double.toString(windSpeed));
        send(msg);

        System.out.println("VentAgent → vitesse envoyée : " + windSpeed);
    }

    @Override
    protected void takeDown() {
        gui.dispose();
        System.out.println(getLocalName() + " arrêté.");
    }
}
