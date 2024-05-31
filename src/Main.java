import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		HashMap<String, Integer> totalCards = new  HashMap();
		totalCards.put(Constants.CARDS_A, 4);
		totalCards.put(Constants.CARDS_2, 4);
		totalCards.put(Constants.CARDS_3, 4);
		totalCards.put(Constants.CARDS_4, 4);
		totalCards.put(Constants.CARDS_5, 4);
		totalCards.put(Constants.CARDS_6, 4);
		totalCards.put(Constants.CARDS_7, 4);
		totalCards.put(Constants.CARDS_8, 4);
		totalCards.put(Constants.CARDS_9, 4);
		totalCards.put(Constants.CARDS_10, 4);
		totalCards.put(Constants.CARDS_J, 4);
		totalCards.put(Constants.CARDS_K, 4);
		totalCards.put(Constants.CARDS_Q, 4);
		
		// add cards to array list
		ArrayList<String> cardsArrayListHistory = new ArrayList<String>();
		for(String key: totalCards.keySet()) {
			cardsArrayListHistory.add(key);
		}
		
		
		// random numbers for ground cards
		Random random =  new Random();
		int groundRandomNumber1 = random.nextInt(3);
		int groundRandomNumber2 = random.nextInt(4) + 5;
		int groundRandomNumber3 = random.nextInt(8) + 2;
		int groundRandomNumber4 = random.nextInt(10) + 2;
		
		System.out.println("Random Number1: " + groundRandomNumber1);
		System.out.println("Random Number2: " + groundRandomNumber2);
		System.out.println("Random Number3: " + groundRandomNumber3);
		System.out.println("Random Number4: " + groundRandomNumber4);
		
		String randomKey1 = cardsArrayListHistory.get(groundRandomNumber1);
		String randomKey2 = cardsArrayListHistory.get(groundRandomNumber2);
		String randomKey3 = cardsArrayListHistory.get(groundRandomNumber3);
		String randomKey4 = cardsArrayListHistory.get(groundRandomNumber4);
		
		System.out.println("************************Ground Cards*****************************");
		System.out.println("Random  Key 1: " + randomKey1);
		System.out.println("Random Key 2: " + randomKey2);
		System.out.println("Random Key 3: " + randomKey3);
		System.out.println("Random Key 4: " + randomKey4);
		System.out.println("________________________________________________");
		
		// add random numbers to ground cards hashmap
		HashMap<String, Integer> groundCards = new HashMap<String, Integer>();
		groundCards.put(randomKey1, 1);
		totalCards.put(randomKey1, 3);  // totalCards.get(randomKey1) - 1
		
		groundCards.put(randomKey2, 1);
		totalCards.put(randomKey2, 3);  // totalCards.get(randomKey2) - 1
		
		groundCards.put(randomKey3, 1);
		totalCards.put(randomKey3, 3); // totalCards.get(randomKey3) - 1
		
		groundCards.put(randomKey4, 1);
		totalCards.put(randomKey4, 3); // totalCards.get(randomKey4) - 1
		System.out.println("Grounds Cards: " + groundCards);
		System.out.println("Total Cards: " + totalCards);
		
		
		// user1 hash map
		HashMap<String, Integer> user1TotalCards = new HashMap<String, Integer>();
		int user1RandomNumber1 = random.nextInt(12);
		int user1RandomNumber2 = random.nextInt(12);
		int user1RandomNumber3 = random.nextInt(12);
		int user1RandomNumber4 = random.nextInt(12);

		String user1RandomKey1 = cardsArrayListHistory.get(user1RandomNumber1);
		String user1RandomKey2 = cardsArrayListHistory.get(user1RandomNumber2);
		String user1RandomKey3 = cardsArrayListHistory.get(user1RandomNumber3);
		String user1RandomKey4 = cardsArrayListHistory.get(user1RandomNumber4);
		
		System.out.println("***************** User 1 Cards **********************************");
		System.out.println("User1 Random Key 1: " + user1RandomKey1);
		System.out.println("User1 Random Key 2: " + user1RandomKey2);
		System.out.println("User1 Random Key 3: " + user1RandomKey3);
		System.out.println("User1 Random Key 4: " + user1RandomKey4);
		System.out.println("__________________________________________________________");
		System.out.println("*************************************************************");
		
		// add cards to user1 hash map and subtract from total cards
		user1TotalCards.put(user1RandomKey1, 1);
		totalCards.put(user1RandomKey1, totalCards.get(user1RandomKey1) - 1);
		
		user1TotalCards.put(user1RandomKey2, 1);
		totalCards.put(user1RandomKey2, totalCards.get(user1RandomKey2) - 1);
		
		user1TotalCards.put(user1RandomKey3, 1);
		totalCards.put(user1RandomKey3, totalCards.get(user1RandomKey3) - 1);
		
		user1TotalCards.put(user1RandomKey4, 1);
		totalCards.put(user1RandomKey4, totalCards.get(user1RandomKey4) - 1);
		
		System.out.println("User1 Cards: " + user1TotalCards);
		System.out.println("Total Cards: " + totalCards);

		
		// user2
		HashMap<String, Integer> user2Cards = new HashMap<String, Integer>();
		
		
		// user3
		HashMap<String, Integer> user3Cards = new HashMap<String, Integer>();
		
		//user3
		HashMap<String, Integer> user4Cards = new HashMap<String, Integer>();


	}

}
