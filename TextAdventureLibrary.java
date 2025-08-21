/* 
This is a class with some basic functions for making a text adventure game. 
You can use it to help make a game with credit to tayrallion/UltraWyatt

Here's what variables are needed to be passed and what they do:

Example
type VariableName - Description

 -- dialogue --
String dialogue - used for characters speaking.
String characterName - specifies the character speaking.
int waitTime - how long it waits before continuing after dialogue (set to zero for no wait)

 -- combatSystemOne --
String enemyTurnStartMessage - message to display at start of enemies turn
String winMessage - Message to display upon winning fight
boolean earnXPFromSparing - pretty self explanatory, can you earn xp from sparing
boolean isTrulyDetermined - decides if enemy is truly determined ;)
boolean canBeSpared - Can you spare enemy
boolean skipGameOverScreen - does the game over screen show?
boolean allowAct - can you act in this fight
boolean allowRun - can you run from the fight
int enemyHealth - enemy health at start of fight
int enemyStrength - enemy attack power
*/
import java.util.*;
import java.io.*;



public class TextAdventureLibrary
{
        public int playerHealth = 0;
        public int playerStrength = 0;
        public int playerHeals = 0;
        public String playerName ="";
        public int XP = 0;
        public int lvl = 1;
        public int playerMaxHealth = 0;
        public boolean gameOverRecieved = false;
        public static final String ANSI_RESET = "\u001B[0m";
        public static final String ANSI_RED = "\u001B[31m";
        public static final String ANSI_GREEN = "\u001B[32m";
        public static final String ANSI_YELLOW = "\u001B[33m";
        public static final String ANSI_BLUE = "\u001B[34m";
    

    public TextAdventureLibrary(int health, int strength, int heals, String name, int xP, int lvls, int maxHealth)
    {
        playerHealth = health;
        playerStrength = strength;
        playerHeals = heals;
        playerName =name;
        XP = xP;
        lvl = lvls;
        playerMaxHealth = maxHealth;
        System.out.println("\n   $$$$$\\                              \r\n" + //
                        "   \\__$$ |                             \r\n" + //
                        "      $$ | $$$$$$\\ $$\\    $$\\ $$$$$$\\  \r\n" + //
                        "      $$ | \\____$$\\\\$$\\  $$  |\\____$$\\ \r\n" + //
                        "$$\\   $$ | $$$$$$$ |\\$$\\$$  / $$$$$$$ |\r\n" + //
                        "$$ |  $$ |$$  __$$ | \\$$$  / $$  __$$ |\r\n" + //
                        "\\$$$$$$  |\\$$$$$$$ |  \\$  /  \\$$$$$$$ |\r\n" + //
                        " \\______/  \\_______|   \\_/    \\_______|\r\n" + //
                        "                                       \r\n" + //
                        "                                       " + //
                        "                                       ");
                        System.out.println("   ____                   ___       __                 __                \r\n" + //
                                                        "  / __ \\____  ___  ____  /   | ____/ /   _____  ____  / /___  __________ \r\n" + //
                                                        " / / / / __ \\/ _ \\/ __ \\/ /| |/ __  / | / / _ \\/ __ \\/ __/ / / / ___/ _ \\\r\n" + //
                                                        "/ /_/ / /_/ /  __/ / / / ___ / /_/ /| |/ /  __/ / / / /_/ /_/ / /  /  __/\r\n" + //
                                                        "\\____/ .___/\\___/_/ /_/_/  |_\\__,_/ |___/\\___/_/ /_/\\__/\\__,_/_/   \\___/ \r\n" + //
                                                        "    /_/                                                                  ");
                System.out.println("This game uses OpenAdventure! https://github.com/tayrallion/Java-OpenAdventure");
        try {
            Thread.sleep(5000);
        } catch(InterruptedException e){
            System.err.print(e);
        }
        System.out.print("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }

    public void dialogue(String dialogue, String characterName, int waitTime)
    {
        // Says dialogue under characterName and then waits for waitTime
        System.out.println(characterName);
        System.out.println("=-----------+-----------=");
        System.out.println(dialogue);
        System.out.println("=-----------+-----------=\n\n");
        try {
            Thread.sleep(waitTime);
        } catch(InterruptedException e){
            System.err.print(e);
        }
    }

    public void combatStyleOne( String enemyTurnStartMessage, String winMessage, boolean earnXPFromSparing, boolean isTrulyDetermined, boolean canBeSpared, boolean skipGameOverScreen, boolean allowAct, boolean allowRun, String enemyName, int enemyHealth, int enemyStrength)
    {
        int xpEarned = 0;
        boolean spareHealthCheck;
        int enemyMaxHealth = enemyHealth;
        System.err.println("Debug:\nplayerHealth="+playerHealth+"\nenemyHealth="+enemyHealth);
        while (playerHealth > 0 && enemyHealth > 0)
        {
            int tempXPCheck =  enemyHealth/playerStrength+10;
            if(tempXPCheck<=0)
            {
                xpEarned+=10;
            }
            else
            {
                xpEarned +=tempXPCheck;
            } 

            Scanner kb = new Scanner(System.in);
            
            System.out.println(enemyName+" attacks!\n");
            System.out.println(playerName+" - Stats: Health = "+playerHealth+" | Strength = "+playerStrength);
            System.out.println("Enemy "+enemyName+" is at "+enemyHealth+" health.");
            System.out.println("=-----------+-----------=");
            System.out.println("Choose an action!");
            System.out.println("1. Fight\n2. Act\n3. Run");
            System.out.print("Your Action:");
            int choice = kb.nextInt();
            if(choice == 1)
            {
                double damageDealt = Math.abs(Math.random()*10+(playerStrength-10)); 
                if(isTrulyDetermined)
                {
                    damageDealt = damageDealt*0.9;
                    System.out.println("The enemy is truly "+ANSI_RED+"determined."+ANSI_RESET);
                }
                System.out.println("You attack "+enemyName+"!");
                System.out.println("It deals "+(int)damageDealt+" damage!");
                enemyHealth -= (int)damageDealt;
            }
            else if(choice == 2)
            {
                System.out.println("You chose to act...");
                if(!allowAct | isTrulyDetermined)
                {
                    System.out.println("But your enemy is too "+ANSI_RED+"determined"+ANSI_RESET+"!");
                }
                else
                {
                    System.out.println("You find an opportunity to act.");
                    System.out.println("You can do the following:\n1. Heal ("+playerHeals+" left)\n2. Spare");
                    System.out.print("Your choice:");
                    int choice2 = kb.nextInt();
                    if(choice2 == 1)
                    {
                        if(playerHeals>0)
                        {
                            int healPotential = playerHealth/5;
                            double healthGained = Math.random()*(healPotential-10)-healPotential;
                            playerHealth +=healthGained;
                            System.out.println("You healed yourself and gained "+healthGained+" HP!");
                        }
                        else
                        {
                            System.out.println("You can't heal yourself!");
                        }
                    }
                    else if(choice2 == 2)
                    {
                        System.out.println("You tried to spare "+enemyName+"...");
                        try {
                                Thread.sleep(3);
                            } catch(InterruptedException e){
                                System.err.print(e);
                            }
                        if(canBeSpared && !isTrulyDetermined)
                        {
                            System.out.println("You attempt to spare "+enemyName+" by calming them down.");
                            double calmDown = Math.random();
                            if((enemyHealth*10)/(enemyMaxHealth)>=9)
                            {
                                spareHealthCheck = false;
                            }
                            else
                            {
                                spareHealthCheck = true;
                            }
                            if(calmDown>0.7 && spareHealthCheck)
                            {
                                System.out.print("You successfully calmed down "+enemyName+". ");
                                if(earnXPFromSparing)
                                {
                                    System.out.println("You earned "+xpEarned);
                                    XP+=xpEarned;
                                }
                            }
                        }
                    }
                    else
                    {
                        System.out.println("Invalid Choice! Enemy gets free turn.");
                    }
                }
            }
            else if(choice == 3)
            {
                System.out.println("You tried to run...");
                if(!allowRun | isTrulyDetermined)
                {
                    System.out.println(enemyName+" was on high alert!\nYou couldn't get away!");
                }
                else
                {
                    double runCheck = Math.random()*9+1;
                    if(runCheck>7)
                    {
                        System.out.println("You escaped sucessfully! (You cannot earn XP from running in this fight)");
                    }
                    else
                    {
                        System.out.println("You couldn't find an out!");
                    }
                }
            }
            else
            {
                System.out.println("Invalid Choice! Enemy gets free turn.");
            }
            try {
               Thread.sleep(5000);
            } catch(InterruptedException e){
                System.err.print(e);
            }
            dialogue(enemyTurnStartMessage, enemyName, 0);
            double enemyDamageDealt = Math.abs((Math.random()*10+(enemyStrength-10))+5); 
                if(isTrulyDetermined)
                {
                    enemyDamageDealt = enemyDamageDealt*1.1;
                    System.out.println("The enemy is truly "+ANSI_RED+"determined."+ANSI_RESET);
                }
                System.out.println(enemyName+" attacks you!");
                System.out.println("It deals "+(int)enemyDamageDealt+" damage!");
                playerHealth -= (int)enemyDamageDealt;
                try {
                   Thread.sleep(5000);
                } catch(InterruptedException e){
                    System.err.print(e);
                }
        }

        if(enemyHealth <= 0)
        {
            System.out.println(winMessage);
        }
        else if(!skipGameOverScreen)
        {
            gameOverRecieved = true;
        }
        XP+=xpEarned;
    }

    public void GameOver(String message)
    {
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n-- Game Over --");
        System.out.println(message);
    }
    
    public void StatsDisplay()
    {
        System.out.println(playerName);
        System.out.println("=-----------+-----------=");
        System.out.println("Health - "+playerHealth+"\nStrength - "+playerStrength+"\nHeals - "+playerHeals+"\nXP - "+XP+"\nLevel - "+lvl);
    }
}