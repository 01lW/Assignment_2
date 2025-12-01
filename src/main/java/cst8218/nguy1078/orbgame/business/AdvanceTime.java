/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SingletonEjbClass.java to edit this template
 */

/**
 * This class is a Singleton EJB that automatically advances the game state 
 * for all Orb objects. It runs a scheduled task every second to update each 
 * Orb’s position and save the new state to the database using the OrbFacade. 
 * 
 * The class starts when the application is deployed and acts as the main 
 * background process that keeps the Orb simulation running over time.
 */
package cst8218.nguy1078.orbgame.business;

import cst8218.nguy1078.orbgame.entity.Orb;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Singleton
@Startup
public class AdvanceTime {

    @EJB
    private OrbFacade orbFacade;  // Used to find and update Orb entities in the DB

    private static final Logger logger = Logger.getLogger(AdvanceTime.class.getName());

    /** Called automatically after the bean is created. */
    @PostConstruct
    public void init() {
        logger.info("AdvanceTime bean started. Simulation timer initialized.");
    }

    /**
     * This scheduled method runs once every second.
     * It retrieves all Orbs from the database, advances their position,
     * and saves their updated state back to the database.
     */
    @Schedule(hour = "*", minute = "*", second = "*/1", persistent = false)
    public void simulateTimeStep() {
        try {
            // Retrieve all orbs
            List<Orb> orbs = orbFacade.findAll();

            // Update each orb's position and save
            for (Orb orb : orbs) {
                orb.timeStep();
                orbFacade.edit(orb);
            }

            logger.log(Level.FINE, "Simulated timestep: {0} orbs updated.", orbs.size());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error during time step simulation", e);
        }
    }
}
