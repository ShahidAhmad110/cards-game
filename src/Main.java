import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        HashMap<String, Integer> totalCard = new HashMap<>();
        totalCard.put(ShConstants.CARD_A , 4);
        totalCard.put(ShConstants.CARD_2 , 4);
        totalCard.put(ShConstants.CARD_3 , 4);
        totalCard.put(ShConstants.CARD_4 , 4);
        totalCard.put(ShConstants.CARD_5 , 4);
        totalCard.put(ShConstants.CARD_6 , 4);
        totalCard.put(ShConstants.CARD_7 , 4);
        totalCard.put(ShConstants.CARD_8 , 4);
        totalCard.put(ShConstants.CARD_9 , 4);
        totalCard.put(ShConstants.CARD_10 , 4);
        totalCard.put(ShConstants.CARD_K , 4);
        totalCard.put(ShConstants.CARD_J , 4);
        totalCard.put(ShConstants.CARD_Q , 4);

        ArrayList<String>cardArrayList = new ArrayList<>();
        for (String key: totalCard.keySet() ){
            cardArrayList.add(key);
        }

        Random random = new Random();

        HashMap<String , Integer>grondHashMap = new HashMap<>();
        int randomNumber1 = random.nextInt(3);
        int randomNumber2 = random.nextInt(4) + 5;
        int randomNumber3 = random.nextInt(6) + 9;
        int randomNumber4 = random.nextInt(10) + 2;

        String randomKey1 = cardArrayList.get(randomNumber1);
        String randomKey2 = cardArrayList.get(randomNumber2);
        String randomKey3 = cardArrayList.get(randomNumber3);
        String randomKey4 = cardArrayList.get(randomNumber4);

        System.out.println("***************** Ground Card *******************");
        System.out.println("Ground Key 1: " + randomKey1);
        System.out.println("Ground Key 2: " + randomKey2);
        System.out.println("Ground Key 3: " + randomKey3);
        System.out.println("Ground Key 4: " + randomKey4);
        System.out.println("__________________________________________________");


        grondHashMap.put(randomKey1,1);
        totalCard.put(randomKey1,totalCard.get(randomKey1) - 1);

        grondHashMap.put(randomKey2,1);
        totalCard.put(randomKey2,totalCard.get(randomKey2) - 1);

        grondHashMap.put(randomKey3,1);
        totalCard.put(randomKey3,totalCard.get(randomKey3) - 1);

        grondHashMap.put(randomKey4,1);
        totalCard.put(randomKey4,totalCard.get(randomKey4) - 1);

        System.out.println("Ground Card " + grondHashMap);
        System.out.println("Total Card " + totalCard);


        HashMap<String,Integer>user1totalCard = new HashMap<>();
        int user1RandomNumber1 = random.nextInt(12);
        int user1RandomNumber2 = random.nextInt(12);
        int user1RandomNumber3 = random.nextInt(12);
        int user1RandomNumber4 = random.nextInt(12);

        String user1RandomKey1 = cardArrayList.get(user1RandomNumber1);
        String user1RandomKey2 = cardArrayList.get(user1RandomNumber2);
        String user1RandomKey3 = cardArrayList.get(user1RandomNumber3);
        String user1RandomKey4 = cardArrayList.get(user1RandomNumber4);

        System.out.println("****************** User 1 Card *******************");
        System.out.println("User 1 Random Key 1: " + user1RandomKey1);
        System.out.println("User 1 Random Key 2: " + user1RandomKey2);
        System.out.println("User 1 Random Key 3: " + user1RandomKey3);
        System.out.println("User 1 Random Key 4: " + user1RandomKey4);
        System.out.println("___________________________________________________");

        user1totalCard.put(user1RandomKey1,1);
        totalCard.put(user1RandomKey1,totalCard.get(user1RandomKey1) - 1);

        user1totalCard.put(user1RandomKey2,1);
        totalCard.put(user1RandomKey2,totalCard.get(user1RandomKey2) - 1);

        user1totalCard.put(user1RandomKey3,1);
        totalCard.put(user1RandomKey3,totalCard.get(user1RandomKey3) - 1);

        user1totalCard.put(user1RandomKey4,1);
        totalCard.put(user1RandomKey4,totalCard.get(user1RandomKey4) - 1);

        System.out.println("User 1 Card: " + user1totalCard);
        System.out.println("Total Card " + totalCard);

        HashMap<String,Integer> user2totalCard = new HashMap<>();
        int user2RandomNumber1 = random.nextInt(12);
        int user2RandomNumber2 = random.nextInt(12);
        int user2RandomNumber3 = random.nextInt(12);
        int user2RandomNumber4 = random.nextInt(12);

        String user2RandomKey1 = cardArrayList.get(user2RandomNumber1);
        String user2RandomKey2 = cardArrayList.get(user2RandomNumber2);
        String user2RandomKey3 = cardArrayList.get(user2RandomNumber3);
        String user2RandomKey4 = cardArrayList.get(user2RandomNumber4);

        System.out.println("**************** User 2 Card ***************");
        System.out.println("User 2 Random Key 1: " + user2RandomKey1);
        System.out.println("User 2 Random Key 2: " + user2RandomKey2);
        System.out.println("User 2 Random Key 3: " + user2RandomKey3);
        System.out.println("User 2 Random Key 4: " + user2RandomKey4);
        System.out.println("_____________________________________________");

        user2totalCard.put(user2RandomKey1,1);
        totalCard.put(user2RandomKey1,totalCard.get(user2RandomKey1) - 1);

        user2totalCard.put(user2RandomKey2,1);
        totalCard.put(user2RandomKey2,totalCard.get(user2RandomKey2) - 1);

        user2totalCard.put(user2RandomKey3,1);
        totalCard.put(user2RandomKey3,totalCard.get(user2RandomKey3) - 1);

        user2totalCard.put(user2RandomKey4,1);
        totalCard.put(user2RandomKey4,totalCard.get(user2RandomKey4) - 1);

        System.out.println("User 2 Card " + user2totalCard);
        System.out.println("Total Card " + totalCard);

        HashMap<String,Integer> user3totalCard = new HashMap<>();
        int user3RandomNumber1 = random.nextInt(12);
        int user3RandomNumber2 = random.nextInt(12);
        int user3RandomNumber3 = random.nextInt(12);
        int user3RandomNumber4 = random.nextInt(12);

        String user3RandomKey1 = cardArrayList.get(user3RandomNumber1);
        String user3RandomKey2 = cardArrayList.get(user3RandomNumber2);
        String user3RandomKey3 = cardArrayList.get(user3RandomNumber3);
        String user3RandomKey4 = cardArrayList.get(user3RandomNumber4);

        System.out.println("*************** User 3 Card *****************");
        System.out.println("User 3 Random Key 1: " + user3RandomKey1);
        System.out.println("User 3 Random Key 2: " + user3RandomKey2);
        System.out.println("User 3 Random Key 3: " + user3RandomKey3);
        System.out.println("User 3 Random Key 4: " + user3RandomKey4);
        System.out.println("______________________________________________");

        user3totalCard.put(user3RandomKey1,1);
        totalCard.put(user3RandomKey1,totalCard.get(user1RandomKey1) - 1);

        user3totalCard.put(user3RandomKey2,1);
        totalCard.put(user3RandomKey2,totalCard.get(user1RandomKey2) - 1);

        user3totalCard.put(user3RandomKey3,1);
        totalCard.put(user3RandomKey3,totalCard.get(user1RandomKey3) - 1);

        user3totalCard.put(user3RandomKey4,1);
        totalCard.put(user3RandomKey4,totalCard.get(user1RandomKey4) - 1);

        System.out.println("User 3 Card " + user3totalCard);
        System.out.println("Total Card " + totalCard);

        HashMap<String , Integer > user4totaCard = new HashMap<>();

        int user4RandomNumber1 = random.nextInt(12);
        int user4RandomNumber2 = random.nextInt(12);
        int user4RandomNumber3 = random.nextInt(12);
        int user4RandomNumber4 = random.nextInt(12);

        String user4RandomKey1 = cardArrayList.get(user4RandomNumber1);
        String user4RandomKey2 = cardArrayList.get(user4RandomNumber2);
        String user4RandomKey3 = cardArrayList.get(user4RandomNumber3);
        String user4RandomKey4 = cardArrayList.get(user4RandomNumber4);

        System.out.println("*************** User 4 Card ********************");
        System.out.println("User 4 Random Key 1: " + user4RandomKey1);
        System.out.println("User 4 Random Key 2: " + user4RandomKey2);
        System.out.println("User 4 Random Key 3: " + user4RandomKey3);
        System.out.println("User 4 Random Key 4: " + user4RandomKey4);
        System.out.println("_________________________________________________");
        System.out.println("******************************8888888888888888888888888888888");

        user4totaCard.put(user4RandomKey1,1);
        totalCard.put(user4RandomKey1,totalCard.get(user4RandomKey1) - 1);

        user4totaCard.put(user4RandomKey2,1);
        totalCard.put(user4RandomKey2,totalCard.get(user4RandomKey2) - 1);

        user4totaCard.put(user4RandomKey3,1);
        totalCard.put(user4RandomKey3,totalCard.get(user4RandomKey3) - 1);

        user4totaCard.put(user4RandomKey4,1);
        totalCard.put(user4RandomKey4,totalCard.get(user4RandomKey4) - 1);

        System.out.println("User 4 Card " + user4totaCard);
        System.out.println("Total Card " + totalCard);

    }
}