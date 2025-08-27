import java.util.ArrayList;
import java.util.List;

public class saveFileTester {
    public static void main(String[] args) throws Exception {
        TextAdventureLibrary a = new TextAdventureLibrary(0, 11, 11, "TestS222ave", 21, 21, 21);
        List<Integer> amts = new ArrayList<>();
        List<String> itms = new ArrayList<>();
        a.StatsDisplay();
        a.inventoryPrint();
        a.loadSaveData();
        a.StatsDisplay();
        a.inventoryPrint();
    }
}
