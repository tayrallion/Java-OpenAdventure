class TextAdventureTestDemo
{
    public static void main(String[] args)
    {
        TextAdventureLibrary a = new TextAdventureLibrary(100, 1, 3, "(This is the spot where I would get input first.)", 0, 1, 100);
        a.StatsDisplay();
        System.out.println("\n\nHello! This file is meant to serve as an example of how to use my text adventure library!\n This library is in development and will be updated, though I am unsure if I will update the demo.");
        a.dialogue("Welcome to the world of Java Game Development! Let\'s battle!", "Wyatt, The Developer", 5000);
        a.combatStyleOne( "Wyatt prepares a few lines of code...", "You beat the Dev? You must've modified the game...", true, false, true, false, true, true,  "Wyatt, The Developer", 10000, 5);
    }
}