package com.example.windmas;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;

public class Main {
    public static void main(String[] args) {
        try {
            Runtime rt = Runtime.instance();
            Profile p = new ProfileImpl();
            AgentContainer container = rt.createMainContainer(p);

            AgentController calc = container.createNewAgent("CalcAgent", CalcAgent.class.getName(), null);
            AgentController vent = container.createNewAgent("VentAgent", VentAgent.class.getName(), null);

            calc.start();
            vent.start();

            System.out.println("Plateforme JADE lancée.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
