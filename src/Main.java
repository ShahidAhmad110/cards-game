import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.Random;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> totalCARDS = new HashMap<>();
        totalCARDS.put(Constants.CARDS_A , 4);
        totalCARDS.put(Constants.CARDS_2 , 4);
        totalCARDS.put(Constants.CARDS_3 , 4);
        totalCARDS.put(Constants.CARDS_4 , 4);
        totalCARDS.put(Constants.CARDS_5 , 4);
        totalCARDS.put(Constants.CARDS_6 , 4);
        totalCARDS.put(Constants.CARDS_7 , 4);
        totalCARDS.put(Constants.CARDS_8 , 4);
        totalCARDS.put(Constants.CARDS_9 , 4);
        totalCARDS.put(Constants.CARDS_10 , 4);
        totalCARDS.put(Constants.CARDS_K , 4);
        totalCARDS.put(Constants.CARDS_J , 4);
        totalCARDS.put(Constants.CARDS_Q , 4);

        ArrayList<String> allCardHistoryArrayList = new ArrayList<>();
        for (String key: totalCARDS.keySet() ){
            allCardHistoryArrayList.add(key);
        }

        Random random = new Random();

        HashMap<String , Integer>groundCardsHashMap = new HashMap<>();
        int randomNumber1 = random.nextInt(3);
        int randomNumber2 = random.nextInt(4) + 5;
        int randomNumber3 = random.nextInt(6) + 3;
        int randomNumber4 = random.nextInt(10) + 2;

        String randomKey1 = allCardHistoryArrayList.get(randomNumber1);
        String randomKey2 = allCardHistoryArrayList.get(randomNumber2);
        String randomKey3 = allCardHistoryArrayList.get(randomNumber3);
        String randomKey4 = allCardHistoryArrayList.get(randomNumber4);

        System.out.println("***************** Ground CARDS *******************");
        System.out.println("Ground Key 1: " + randomKey1);
        System.out.println("Ground Key 2: " + randomKey2);
        System.out.println("Ground Key 3: " + randomKey3);
        System.out.println("Ground Key 4: " + randomKey4);
        System.out.println("__________________________________________________");


        groundCardsHashMap.put(randomKey1,1);
        totalCARDS.put(randomKey1,totalCARDS.get(randomKey1) - 1);

        groundCardsHashMap.put(randomKey2,1);
        totalCARDS.put(randomKey2,totalCARDS.get(randomKey2) - 1);

        groundCardsHashMap.put(randomKey3,1);
        totalCARDS.put(randomKey3,totalCARDS.get(randomKey3) - 1);

        groundCardsHashMap.put(randomKey4,1);
        totalCARDS.put(randomKey4,totalCARDS.get(randomKey4) - 1);

        System.out.println("Ground CARDS " + groundCardsHashMap);
        System.out.println("Total CARDS " + totalCARDS);


        // Giving Cards For User 1        
        HashMap<String,Integer>user1totalCARDS = new HashMap<>();
        int user1RandomNumber1 = random.nextInt( allCardHistoryArrayList.size());
        int user1RandomNumber2 = random.nextInt(allCardHistoryArrayList.size());
        int user1RandomNumber3 = random.nextInt(allCardHistoryArrayList.size());
        int user1RandomNumber4 = random.nextInt(allCardHistoryArrayList.size());

        String user1RandomKey1 = allCardHistoryArrayList.get(user1RandomNumber1);
        String user1RandomKey2 = allCardHistoryArrayList.get(user1RandomNumber2);
        String user1RandomKey3 = allCardHistoryArrayList.get(user1RandomNumber3);
        String user1RandomKey4 = allCardHistoryArrayList.get(user1RandomNumber4);

        System.out.println("****************** User 1 CARDS *******************");
        System.out.println("User 1 Random Key 1: " + user1RandomKey1);
        System.out.println("User 1 Random Key 2: " + user1RandomKey2);
        System.out.println("User 1 Random Key 3: " + user1RandomKey3);
        System.out.println("User 1 Random Key 4: " + user1RandomKey4);
        System.out.println("___________________________________________________");

        user1totalCARDS.put(user1RandomKey1,1);
        totalCARDS.put(user1RandomKey1,totalCARDS.get(user1RandomKey1) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user1RandomKey1, allCardHistoryArrayList);

        user1totalCARDS.put(user1RandomKey2,1);
        totalCARDS.put(user1RandomKey2,totalCARDS.get(user1RandomKey2) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user1RandomKey2, allCardHistoryArrayList);

        user1totalCARDS.put(user1RandomKey3,1);
        totalCARDS.put(user1RandomKey3,totalCARDS.get(user1RandomKey3) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user1RandomKey3, allCardHistoryArrayList);
        
        user1totalCARDS.put(user1RandomKey4,1);
        totalCARDS.put(user1RandomKey4,totalCARDS.get(user1RandomKey4) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user1RandomKey4, allCardHistoryArrayList);

        System.out.println("User 1 CARDS: " + user1totalCARDS);
        System.out.println("Total CARDS " + totalCARDS);

        // Giving Cards For User 2 
        HashMap<String,Integer> user2totalCARDS = new HashMap<>();
        int user2RandomNumber1 = random.nextInt(allCardHistoryArrayList.size());
        int user2RandomNumber2 = random.nextInt(allCardHistoryArrayList.size());
        int user2RandomNumber3 = random.nextInt(allCardHistoryArrayList.size());
        int user2RandomNumber4 = random.nextInt(allCardHistoryArrayList.size());

        String user2RandomKey1 = allCardHistoryArrayList.get(user2RandomNumber1);
        String user2RandomKey2 = allCardHistoryArrayList.get(user2RandomNumber2);
        String user2RandomKey3 = allCardHistoryArrayList.get(user2RandomNumber3);
        String user2RandomKey4 = allCardHistoryArrayList.get(user2RandomNumber4);

        System.out.println("**************** User 2 CARDS ***************");
        System.out.println("User 2 Random Key 1: " + user2RandomKey1);
        System.out.println("User 2 Random Key 2: " + user2RandomKey2);
        System.out.println("User 2 Random Key 3: " + user2RandomKey3);
        System.out.println("User 2 Random Key 4: " + user2RandomKey4);
        System.out.println("_____________________________________________");

        user2totalCARDS.put(user2RandomKey1,1);
        totalCARDS.put(user2RandomKey1,totalCARDS.get(user2RandomKey1) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user2RandomKey1, allCardHistoryArrayList);

        user2totalCARDS.put(user2RandomKey2,1);
        totalCARDS.put(user2RandomKey2,totalCARDS.get(user2RandomKey2) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user2RandomKey2, allCardHistoryArrayList);
        
        user2totalCARDS.put(user2RandomKey3,1);
        totalCARDS.put(user2RandomKey3,totalCARDS.get(user2RandomKey3) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user2RandomKey3, allCardHistoryArrayList);
        
        user2totalCARDS.put(user2RandomKey4,1);
        totalCARDS.put(user2RandomKey4,totalCARDS.get(user2RandomKey4) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user2RandomKey4, allCardHistoryArrayList);
        
        System.out.println("User 2 CARDS " + user2totalCARDS);
        System.out.println("Total CARDS " + totalCARDS);

        // Giving Cards For User 3 
        HashMap<String,Integer> user3totalCARDS = new HashMap<>();
        int user3RandomNumber1 = random.nextInt(allCardHistoryArrayList.size());
        int user3RandomNumber2 = random.nextInt(allCardHistoryArrayList.size());
        int user3RandomNumber3 = random.nextInt(allCardHistoryArrayList.size());
        int user3RandomNumber4 = random.nextInt(allCardHistoryArrayList.size());

        String user3RandomKey1 = allCardHistoryArrayList.get(user3RandomNumber1);
        String user3RandomKey2 = allCardHistoryArrayList.get(user3RandomNumber2);
        String user3RandomKey3 = allCardHistoryArrayList.get(user3RandomNumber3);
        String user3RandomKey4 = allCardHistoryArrayList.get(user3RandomNumber4);

        System.out.println("*************** User 3 CARDS *****************");
        System.out.println("User 3 Random Key 1: " + user3RandomKey1);
        System.out.println("User 3 Random Key 2: " + user3RandomKey2);
        System.out.println("User 3 Random Key 3: " + user3RandomKey3);
        System.out.println("User 3 Random Key 4: " + user3RandomKey4);
        System.out.println("______________________________________________");

        user3totalCARDS.put(user3RandomKey1,1);
        totalCARDS.put(user3RandomKey1,totalCARDS.get(user1RandomKey1) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user3RandomKey1, allCardHistoryArrayList);
        
        user3totalCARDS.put(user3RandomKey2,1);
        totalCARDS.put(user3RandomKey2,totalCARDS.get(user1RandomKey2) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user3RandomKey2, allCardHistoryArrayList);
        
        user3totalCARDS.put(user3RandomKey3,1);
        totalCARDS.put(user3RandomKey3,totalCARDS.get(user1RandomKey3) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user3RandomKey3, allCardHistoryArrayList);
        
        user3totalCARDS.put(user3RandomKey4,1);
        totalCARDS.put(user3RandomKey4,totalCARDS.get(user1RandomKey4) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user3RandomKey4, allCardHistoryArrayList);
        
        System.out.println("User 3 CARDS " + user3totalCARDS);
        System.out.println("Total CARDS " + totalCARDS);

        // Giving Cards For User 4 
        HashMap<String , Integer > user4totaCARDS = new HashMap<>();
        int user4RandomNumber1 = random.nextInt(allCardHistoryArrayList.size());
        int user4RandomNumber2 = random.nextInt(allCardHistoryArrayList.size());
        int user4RandomNumber3 = random.nextInt(allCardHistoryArrayList.size());
        int user4RandomNumber4 = random.nextInt(allCardHistoryArrayList.size());

        String user4RandomKey1 = allCardHistoryArrayList.get(user4RandomNumber1);
        String user4RandomKey2 = allCardHistoryArrayList.get(user4RandomNumber2);
        String user4RandomKey3 = allCardHistoryArrayList.get(user4RandomNumber3);
        String user4RandomKey4 = allCardHistoryArrayList.get(user4RandomNumber4);

        System.out.println("*************** User 4 CARDS ********************");
        System.out.println("User 4 Random Key 1: " + user4RandomKey1);
        System.out.println("User 4 Random Key 2: " + user4RandomKey2);
        System.out.println("User 4 Random Key 3: " + user4RandomKey3);
        System.out.println("User 4 Random Key 4: " + user4RandomKey4);
        System.out.println("___________________    ______________________________");

        user4totaCARDS.put(user4RandomKey1,1);
        totalCARDS.put(user4RandomKey1,totalCARDS.get(user4RandomKey1) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user4RandomKey1, allCardHistoryArrayList);
        
        user4totaCARDS.put(user4RandomKey2,1);
        totalCARDS.put(user4RandomKey2,totalCARDS.get(user4RandomKey2) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user4RandomKey2, allCardHistoryArrayList);
        
        user4totaCARDS.put(user4RandomKey3,1);
        totalCARDS.put(user4RandomKey3,totalCARDS.get(user4RandomKey3) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user4RandomKey3, allCardHistoryArrayList);
        
        user4totaCARDS.put(user4RandomKey4,1);
        totalCARDS.put(user4RandomKey4,totalCARDS.get(user4RandomKey4) - 1);
        deleteCardFromHistoryArrayList(totalCARDS, user4RandomKey4, allCardHistoryArrayList);
        
        System.out.println("User 4 CARDS " + user4totaCARDS);
        System.out.println("Total CARDS " + totalCARDS);
        
        ArrayList<HashMap<String, Integer>> allUsersHashMaps = new ArrayList<HashMap<String,Integer>>();
        allUsersHashMaps.add(user1totalCARDS);
        allUsersHashMaps.add(user2totalCARDS);
        allUsersHashMaps.add(user3totalCARDS);
        allUsersHashMaps.add(user4totaCARDS);
        
        System.out.println("_________________________Users Started Playing____________________________");

        
        Stack<HashMap<String, Integer>> user1AndUser3BundlesCards = new Stack();
        Stack<HashMap<String, Integer>> user2AndUser4BundlesCards = new Stack();
        
        int currentUserTurn = 1;
        for (HashMap<String, Integer> userCardHashMap : allUsersHashMaps) {
        	System.out.println("User " + currentUserTurn + " is playing...");
        	System.out.println("User's Cards: " + userCardHashMap);
        	System.out.println("Ground's Cards: " + groundCardsHashMap);

        	
        	//get card for user from  cards bundle
        	int randomCardFromBundle = new Random().nextInt(allCardHistoryArrayList.size());
        	String randomCardKey = allCardHistoryArrayList.get(randomCardFromBundle);
        	deleteCardFromHistoryArrayList(totalCARDS, randomCardKey, allCardHistoryArrayList);
        	

        	if(userCardHashMap.get(randomCardKey) != null) {
        		userCardHashMap.put(randomCardKey, userCardHashMap.get(randomCardKey) + 1);
        	}else {
        		userCardHashMap.put(randomCardKey, 1);
        	}
        	System.out.println("User " + currentUserTurn + " Updated Cards: " + userCardHashMap);
        	
        	
        	for(String userCardName: userCardHashMap.keySet()) {
//        		if(totalCARDS.get(userCardName) == 0) {
//    				return;
//    			}
        		if(groundCardsHashMap.get(userCardName) != null) {
        			System.out.println(userCardName + " Matched ...");
        			
        			HashMap<String, Integer> hashMapToBeAddedToUsersBundle =  new HashMap<String, Integer>();
        			hashMapToBeAddedToUsersBundle.put(userCardName, 2);
        		
        			totalCARDS.put(userCardName, totalCARDS.get(userCardName) - 1);
        			deleteCardFromHistoryArrayList(totalCARDS, userCardName, allCardHistoryArrayList);
        			
        			if(currentUserTurn == 1 || currentUserTurn == 3) {
        				user1AndUser3BundlesCards.push(hashMapToBeAddedToUsersBundle);
        			}else {
        				user2AndUser4BundlesCards.push(hashMapToBeAddedToUsersBundle);
        			}
        		}
        	}
        	
        	System.out.println("******************************");
        	System.out.println("User 1 and User 3 Bundle: " + user1AndUser3BundlesCards);
        	System.out.println("User 2 and User 4 Bundle: " + user2AndUser4BundlesCards);
        	currentUserTurn++;
        	System.out.println("--------------------------------------------------");
<<<<<<< HEAD
        	
=======
            System.out.println("All Cards History Arraylist: " + allCardHistoryArrayList);
            System.out.println("All Cards HashMap: " + totalCARDS);
            System.out.println("--------------------------------------------------");
            System.out.println("_______________________________________________________");
>>>>>>> cd8ee0bcd1ed7fba8f14f85546b2618b09551736
		}
        
        

    }
    
    static void deleteCardFromHistoryArrayList(HashMap<String, Integer> totalCARDS, String cardName, ArrayList<String> allCardHistoryArrayList) {
        if(totalCARDS.get(cardName) == 0) {
        	allCardHistoryArrayList.remove(cardName);
        }
    }
}