package ares;

import static org.junit.jupiter.api.Assertions.assertEquals;
import  org.junit.jupiter.api.Test;

import ares.buildingAres.Army;
import ares.buildingAres.Camp;

import util.*;

import org.junit.jupiter.api.BeforeEach;

public class PlayerAresTest {
    private PlayerAres player;
    private PlayerAres opponent;


    @BeforeEach
    public void setUp() {
        player = new PlayerAres("Pride", 30);
        opponent = new PlayerAres("Doppelganger", 30);
    }

    @Test
    public void testGetName() {
        assertEquals("Pride", player.getName());
        assertEquals("Doppelganger", opponent.getName());
    }

    @Test
    public void GetNumbersOfWarriors() {
        assertEquals(30,player.getWarrior());
        assertEquals(30,opponent.getWarrior());
    }


    @Test
    public void testGetRessources() {
        assertEquals(0, player.getNumberOfRessources(Ressources.WHEAT));
        assertEquals(0, player.getNumberOfRessources(Ressources.ORE));
        assertEquals(0, player.getNumberOfRessources(Ressources.SHEEP));
        assertEquals(0, player.getNumberOfRessources(Ressources.WOOD));
    }


    @Test
    public void testAddRessource() {
        player.addRessource(Ressources.WHEAT, 5);
        player.addRessource(Ressources.ORE, 3);
        player.addRessource(Ressources.SHEEP, 2);
        player.addRessource(Ressources.WOOD, 1);

        assertEquals(5, player.getNumberOfRessources(Ressources.WHEAT));
        assertEquals(3, player.getNumberOfRessources(Ressources.ORE));
        assertEquals(2, player.getNumberOfRessources(Ressources.SHEEP));
        assertEquals(1, player.getNumberOfRessources(Ressources.WOOD));
    }


    @Test
    public void testRemoveRessource() {
        player.addRessource(Ressources.WHEAT, 5);
        player.addRessource(Ressources.ORE, 3);
        player.addRessource(Ressources.SHEEP, 2);
        player.addRessource(Ressources.WOOD, 1);

        player.removeResource(Ressources.WHEAT, 2);
        player.removeResource(Ressources.ORE, 1);
        player.removeResource(Ressources.SHEEP, 0);
        player.removeResource(Ressources.WOOD, 0);

        assertEquals(3, player.getNumberOfRessources(Ressources.WHEAT));
        assertEquals(2, player.getNumberOfRessources(Ressources.ORE));
        assertEquals(2, player.getNumberOfRessources(Ressources.SHEEP));
        assertEquals(1, player.getNumberOfRessources(Ressources.WOOD));
    }

    @Test
    public void testGetBuildings() {
        assertEquals(0, player.getBuildings().size());
        assertEquals(0, opponent.getBuildings().size());
    }

    @Test
    public void testAddBuilding() throws WarriorMinimumException {
        Army building = new Army(6);
        player.addBuilding(building);

        assertEquals(1, player.getBuildings().size());
        assertEquals(building, player.getBuildings().get(0));
    }


    @Test
    public void testRemoveBuilding() throws WarriorMinimumException {
        Army building = new Army(6);
        Position pos = new Position(0, 0);
        building.setPosition(pos);
        building.setOwner(player);
        player.addBuilding(building);
        player.removeBuilding(building);

        assertEquals(0, player.getBuildings().size());
    }


    @Test
    public void AddWarrior() {
        player.addWarrior(5);
        assertEquals(35, player.getWarrior());
    }

    @Test
    public void RemoveWarrior() {
        player.removeWarrior(5);
        assertEquals(25, player.getWarrior());
    }

    @Test
    public void addWarriorinBuilding() {
        Camp building = new Camp(6);
        Position pos = new Position(0, 0);
        building.setPosition(pos);
        building.setOwner(player);
        player.addBuilding(building);
        player.addWarriorToBuilding(pos, 5);
        assertEquals(11, building.getDimension());
    }


    @Test
    public void hasSecretweapon() {
        assertEquals(false, player.getHasSecretWeapon());
        player.setSecretWeaponValueto(true);
        assertEquals(true, player.getHasSecretWeapon());
    }

    




    
}
